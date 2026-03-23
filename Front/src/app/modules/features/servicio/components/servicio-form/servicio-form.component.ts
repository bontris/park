import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { Sistema } from '../../../sistema/models/sistema.model';
import { Subsistema } from '../../../subsistema/models/subsistema.model';

import { Servicio, ShowDtoServicio } from '../../models/servicio.model';
import { ServicioService } from '../../services/servicio.service';
import { SistemaService } from '../../../sistema/services/sistema.service';
import { SubsistemaService } from '../../../subsistema/services/subsistema.service';
import { UserService } from 'app/core/user/user.service';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
import { CategoriatallerrepService } from 'app/modules/features/categoriatallerrep/services/categoriatallerrep.service';
import { Categoriataller } from 'app/modules/features/categoriataller/models/categoriataller.model';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-servicio-form',
  templateUrl: './servicio-form.component.html'
})
export class ServicioFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private servicioService: ServicioService,
    private router: Router,
    private route: ActivatedRoute,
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

     /** Lista de sistemas */
   sistemaList: Sistema[] = [];

   /** sistema seleccionado */
   sistemaSelectValue: Sistema;

    /** Lista de subsistemas */
    subsistemaList: Subsistema[] = [];

    /** subsistema seleccionado */
    subsistemaSelectValue: Subsistema;

    public filteredList = this.sistemaList.slice();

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
            sistema: [null],
            subsistema: [null],
            precio: [null],
            porcentajeIva: [null],
            notas:[null],
            aprobado:true,
            categoriaTaller:[null]
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  async initForm() {

    await this.findAllSistema();
    //Busca todos los Subsistemas
    await this.findAllSubsistema();
    //Busca todos los CategoriaTaller
    await this.findAllCategoriaTaller();

    this.delay(200).then(any=>{
      //Busca el registro
      this.findServicio();
      });


    //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
    // Agregar async al metodo:      async initForm() {
    // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
  }

  goBack() {
    this.router.navigate(['/servicio/servicio']);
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
  findServicio() {
    if (this.id) {
      this.servicioService.findServicio(this.id).subscribe({
        next: (data: ShowDtoServicio) => {
          this.dataForm.patchValue({
            ...data,
          });
          const subsistemaSelect = this.subsistemaList.find(
            (item2) => item2.id == data.subsistema?.id
          );
          const sistemaSelect = this.sistemaList.find(
            (item) => item.id == data.sistema?.id
          );
          const categoriatallerSelect = this.categoriaTallerlist.find(
            (item2) => item2.id == data.categoriaTaller?.id
          );
          this.dataForm.get('sistema').setValue(sistemaSelect);
          this.dataForm.get('subsistema').setValue(subsistemaSelect);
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
    console.log('saveData Servicio **************');
    if( this.isAddMode ) {
      this.servicioService.saveServicio(this.dataForm.value)
      .subscribe( {
        next: (data: Servicio) => {
          this.router.navigate(['/servicio/servicio']);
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
            this.servicioService.updateServicio(this.id, this.dataForm.value).subscribe({
                next: (data: Servicio) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/servicio/servicio']);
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
      console.log('findAllSistema..');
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

    this.sistemaService.findAllSistema().subscribe({
        next: (data: Sistema[]) => {
            // console.log('data consultada '+ JSON.stringify(data));
            this.sistemaList = data;
            this.filteredList=this.sistemaList;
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
