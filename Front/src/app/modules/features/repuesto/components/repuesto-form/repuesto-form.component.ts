import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { TipoRepuesto } from '../../../tiporepuesto/models/tiporepuesto.model';
import { TipoRepuestoService } from 'app/modules/features/tiporepuesto/services/tiporepuesto.service';
import { Sistema } from '../../../sistema/models/sistema.model';
import { SistemaService } from 'app/modules/features/sistema/services/sistema.service';
import { Subsistema } from '../../../subsistema/models/subsistema.model';
import { SubsistemaService } from 'app/modules/features/subsistema/services/subsistema.service';

import {Unidades, Repuesto, ShowDtoRepuesto } from '../../models/repuesto.model';
import { RepuestoService } from '../../services/repuesto.service';
import { UserService } from 'app/core/user/user.service';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
import { CategoriatallerrepService } from 'app/modules/features/categoriatallerrep/services/categoriatallerrep.service';
import { Categoriataller } from 'app/modules/features/categoriataller/models/categoriataller.model';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-repuesto-form',
  templateUrl: './repuesto-form.component.html'
})
export class RepuestoFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private repuestoService: RepuestoService,
    private router: Router,
    private route: ActivatedRoute,
    private tipoRepuestoService: TipoRepuestoService,
    private sistemaService: SistemaService,
    private subsistemaService: SubsistemaService,
    public userService: UserService,
    private categoriatallerrepService:CategoriatallerrepService
  ) {
  	super();
  }

  /**temporal  */
/** Contendra la configuracion de los campos por los que se van a realizar la busqueda avanzada */
filters = new Array<FilterController>();

/** Realiza la paginacion de la tabla */
pagination: SmPagination;

/** Indice de la pagina */
pageIndex: string = '0';

/** Numero de registros por pagina */
pageSize: string = '100';

/** Total de registros */
totalRecords: string = '0';
/** Indica el orden de los datos por direccion y por campo */
sortColumn: { direction: string; active: string } = {
  direction: 'DESC',
  active: 'id',
};

valueFilter: string = null;


/**---- */


  id!: number;

  isAddMode!: boolean;

  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;
  /** Lista de tiporepuesto */
  tipoList: TipoRepuesto[] = [];

  /** tiporepuesto seleccionado */
  tipoSelectValue: TipoRepuesto;

   /** Lista de sistemas */
   sistemaList: Sistema[] = [];

   /** sistema seleccionado */
   sistemaSelectValue: Sistema;

    /** Lista de subsistemas */
    subsistemaList: Subsistema[] = [];

    /** subsistema seleccionado */
    subsistemaSelectValue: Subsistema;

     /** Objeto para guardar el ENUM Unidades del campounidad. Se utiliza para cargar COMBO */
  unidadesEnum = Unidades;

  categoriaTallerlist:Categoriataller[]=new Array();

    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
	    this.id = this.route.snapshot.params['id'];

	    this.isAddMode = !this.id;

	    // Consulta los datos necesarios para el formulario
	    this.initForm();

	    //Se inicializa el formulario
	    this.createForm();
    }

  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
            codigo: [null],
            nombre: [null],
            tipo: [null],
            unidad: [null],
            precioUnidad: [null],
            sistema: [null],
            subsistema: [null],
            porcentajeIva:[null],
            periodoGarantia:[null],
            notas:[null],
            aprobado:true,
            categoriaTaller:[null]
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  async initForm() {
     //Busca todos los sistemas
     await this.findAlltipoRepuesto();
    //Busca todos los sistemas
    await this.findAllSistema();
    //Busca todos los Subsistemas
    await this.findAllSubsistema();

    //Busca todos los CategoriaTaller
    await this.findAllCategoriaTaller();

    this.delay(200).then(any=>{
      //Busca el registro
      this.findRepuesto();
      });


  }

  goBack() {
    this.router.navigate(['/repuesto/repuesto']);
  }

  onSubmit() {
    if (this.dataForm.invalid) {
      this.message('Formulario invalido');
      return;
    }
    this.saveData();
  }

  /***************************************************************************************************************
   *                                          Consultas
   **************************************************************************************************************/

  /** Consulta la data del componente */
  findRepuesto() {
    if (this.id) {
      this.repuestoService.findRepuesto(this.id).subscribe({
        next: (data: ShowDtoRepuesto) => {
          this.dataForm.patchValue({
            ...data,
          });
         const tipoSelect = this.tipoList.find(
            (item3) => item3.id == data.tipo?.id
        );
          const sistemaSelect = this.sistemaList.find(
            (item) => item.id == data.sistema?.id
        );
        const subsistemaSelect = this.subsistemaList.find(
          (item2) => item2.id == data.subsistema?.id
        );

        const categoriatallerSelect = this.categoriaTallerlist.find(
          (item2) => item2.id == data.categoriaTaller?.id
        );

        this.dataForm.get('sistema').setValue(sistemaSelect);
        this.dataForm.get('subsistema').setValue(subsistemaSelect);
        this.dataForm.get('tipo').setValue(tipoSelect);
        this.dataForm.get('categoriaTaller').setValue(categoriatallerSelect);


        },
        error: (err) => {
            this.log(
                `Error ${JSON.stringify(err)}`,
                LoggingLevel.error
            );
            this.message(`${err.errorDescription}`, 'error');
        },
      });
    }
  }

  saveData() {
    console.log('saveData Repuesto **************',this.dataForm.value);
    if( this.isAddMode ) {
      this.repuestoService.saveRepuesto(this.dataForm.value)
      .subscribe( {
        next: (data: Repuesto) => {
          this.router.navigate(['/repuesto/repuesto']);
          this.message('Registro creado con éxito');
        },
        error: (err) => {

                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
        } else {
            this.repuestoService.updateRepuesto(this.id, this.dataForm.value).subscribe({
                next: (data: Repuesto) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/repuesto/repuesto']);
                },
                error: (err) => {
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
      }
  }
  /** Busca todos los Sistemas */
  findAllSistema() {
    /*console.log('findAllSistema..');
    let listPageParameter = this.searchData(
      this.filters,
      this.getPagination(
          this.pageIndex,
          this.pageSize,
          this.sortColumn
      ),
      this.userService.getHeader(),
      this.valueFilter
  );*/

  this.sistemaService.findAllSistema().subscribe({
      next: (data: Sistema[]) => {
          // console.log('data consultada '+ JSON.stringify(data));
          this.sistemaList = data;
          //Se inicializa el dataSource

      },
      error: (err) => {
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
      },
  });
}
/** Busca todos los SubSistemas */
findAllSubsistema() {
  console.log('findAllSubsistema..');
  let listPageParameter = this.searchData(
    this.filters,
    this.getPagination(
        this.pageIndex,
        this.pageSize,
        this.sortColumn
    ),
    this.userService.getHeader(),
    this.valueFilter
);

this.subsistemaService.findEntriesSubsistema(listPageParameter).subscribe({
    next: (data: Subsistema[]) => {
        // console.log('data consultada '+ JSON.stringify(data));
        this.subsistemaList = data;
        //Se inicializa el dataSource

    },
    error: (err) => {
        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
        this.message(`${err.errorDescription}`, 'error');
    },
});
}
/** Busca todos los tipoRepuestos */
findAlltipoRepuesto() {
  console.log('findAlltipoRepuesto..');
  let listPageParameter = this.searchData(
    this.filters,
    this.getPagination(
        this.pageIndex,
        this.pageSize,
        this.sortColumn
    ),
    this.userService.getHeader(),
    this.valueFilter
);

this.tipoRepuestoService.findEntriesTipoRepuesto(listPageParameter).subscribe({
    next: (data: TipoRepuesto[]) => {
        // console.log('data consultada '+ JSON.stringify(data));
        this.tipoList = data;
        //Se inicializa el dataSource

    },
    error: (err) => {
        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
        this.message(`${err.errorDescription}`, 'error');
    },
});
}
selectItem(item:any) {
  console.log('selectItem..'+JSON.stringify(item));
  let filtrox= new Map();
  let id=item.id.toString();
   filtrox.set(SmnetDefaultSelector.EQUALS, 'equals')
  this.filters = [{
  filterName:"sistemaId",
  filterOptions: filtrox,
  typeOptions: null,
  filterType: FilterTypeOptions.MULTIPLESELECT,
  querySelector:"sistemaId",
  selectorIsEnum: false,
  filterValue:[id],
  filterOptionValue:"first_one_or_more"
    }]

    this.findAllSubsistema();
}

findAllCategoriaTaller(){
  console.log('findAllCategoriaTaller..');

this.categoriatallerrepService.findAllCategoriaTallerList().subscribe({
    next: (data: Categoriataller[]) => {
        // console.log('data consultada '+ JSON.stringify(data));
        this.categoriaTallerlist = data;
        //Se inicializa el dataSource

    },
    error: (err) => {
        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
        this.message(`${err.errorDescription}`, 'error');
    },
});
}

async delay(ms: number) {
  await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("Delay 250ms"));
}

}
