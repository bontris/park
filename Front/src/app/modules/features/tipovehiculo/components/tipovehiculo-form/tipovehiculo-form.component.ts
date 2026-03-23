import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { Serie } from '../../../serie/models/serie.model';
import { SerieService } from 'app/modules/features/serie/services/serie.service';
import { Marca } from '../../../marca/models/marca.model';
import { MarcaService } from 'app/modules/features/marca/services/marca.service';

import { TipoCombustible, ClaseVehiculo, TipoVehiculo, ShowDtoTipoVehiculo } from '../../models/tipovehiculo.model';
import { TipoVehiculoService } from '../../services/tipovehiculo.service';
import { UserService } from 'app/core/user/user.service';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-tipovehiculo-form',
  templateUrl: './tipovehiculo-form.component.html'
})
export class TipoVehiculoFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private tipoVehiculoService: TipoVehiculoService,
    private router: Router,
    private route: ActivatedRoute,
    private serieService: SerieService,
    private marcaService: MarcaService,
    public userService: UserService,
  ) { 
  	super();
  }

/**temporal  */
/** Contendra la configuracion de los campos por los que se van a realizar la busqueda avanzada */

filters = new Array<FilterController>();

filtersAll = new Array<FilterController>();
  
/** Realiza la paginacion de la tabla */
pagination: SmPagination;

/** Indice de la pagina */
pageIndex: string = '0';

/** Numero de registros por pagina */
pageSize: string = '150';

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

  /** Lista de Serie */
  serieList: Serie[] = [];

  /** Serie seleccionado */
  serieSelectValue: Serie;

  /** Lista de marcas */
  marcaList: Marca[] = [];

  /** Marca seleccionado */
  marcaSelectValue: Marca;

  /** Objeto para guardar el ENUM ClaseVehiculo del campoclase. Se utiliza para cargar COMBO */
  claseVehiculoEnum = ClaseVehiculo;
  /** Objeto para guardar el ENUM TipoCombustible del campotipoCombustible. Se utiliza para cargar COMBO */
  tipoCombustibleEnum = TipoCombustible;
  
    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
	    this.id = this.route.snapshot.params['id'];
	    
	    this.isAddMode = !this.id;
	
	    
	    //Se inicializa el formulario
	    this.createForm();  
      
      // Consulta los datos necesarios para el formulario
	    this.initForm();
    }
    
  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
            codigo: [null],
            marca: [null],
            serie: [null],
            modelo: [null],
            clase: [null],
            tipoCombustible: [null],
            cilindraje: [null],

    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  async initForm() {
    //Busca todas las marcas
    await this.findAllMarca();
    //Busca todas las series
    await this.findAllSerie();
  

    this.delay(350).then(any=>{
      ///Busca el registro
      this.findTipoVehiculo();
      });
    
    
  }

  goBack() {
    this.router.navigate(['/tipovehiculo/tipovehiculo']);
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
  findTipoVehiculo() {
    if (this.id) {
      this.tipoVehiculoService.findTipoVehiculo(this.id).subscribe({
        next: (data: ShowDtoTipoVehiculo) => {
          this.dataForm.patchValue({ 
            ...data,
          });
          const marcaSelect = this.marcaList.find(
            (item2) => item2.id == data.marca?.id
            );
          this.dataForm.get('marca').setValue(marcaSelect);
          const serieSelect = this.serieList.find(
            (item) => item.id == data.serie?.id
            );
          this.dataForm.get('serie').setValue(serieSelect);
        
          console.log("valores Id combo MarcaId="+marcaSelect?.id+" SerieId="+serieSelect?.id)
      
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
    console.log('saveData TipoVehiculo **************');
    if( this.isAddMode ) {
      this.tipoVehiculoService.saveTipoVehiculo(this.dataForm.value)
      .subscribe( {
        next: (data: TipoVehiculo) => {
          this.router.navigate(['/tipovehiculo/tipovehiculo']);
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
            this.tipoVehiculoService.updateTipoVehiculo(this.id, this.dataForm.value).subscribe({
                next: (data: TipoVehiculo) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/tipovehiculo/tipovehiculo']);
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
  /** Busca todos las series */
  findSerie() {
    console.log('findAllSerie..');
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

  this.serieService.findEntriesSerie(listPageParameter).subscribe({
      next: (data: Serie[]) => {
          // console.log('data consultada '+ JSON.stringify(data));
          this.serieList = data;
          //Se inicializa el dataSource
       
      },
      error: (err) => {
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
      },
  });
}
/** Busca todos las series */
findAllSerie() {
  console.log('findAllSerie..');
  let listPageParameter = this.searchData(
    this.filtersAll,
    this.getPagination(
        this.pageIndex,
        this.pageSize,
        this.sortColumn
    ),
    this.userService.getHeader(),
    this.valueFilter
);
 this.serieService.findEntriesSerie(listPageParameter).subscribe({
    next: (data: Serie[]) => {
        // console.log('data consultada '+ JSON.stringify(data));
        this.serieList = data;
        //Se inicializa el dataSource
     
    },
    error: (err) => {
        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
        this.message(`${err.errorDescription}`, 'error');
    },
});
}
/** Busca todos las marcas */
findAllMarca() {
  console.log('findAllMarca..');
  this.marcaService.findAllMarca().subscribe({
      next: (data: Marca[]) => {
          this.marcaList = data;
      },
      error: (err) => {
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
      },
  });
}

selectItem(item:Marca) {
  console.log('selectItem..'+JSON.stringify(item));
  let filtrox= new Map();
  let idmarca=item.id.toString();
   filtrox.set(SmnetDefaultSelector.EQUALS, 'equals')
  this.filters = [{
  filterName:"marcaId",
  filterOptions: filtrox,  
  typeOptions: null,
  filterType: FilterTypeOptions.MULTIPLESELECT,
  querySelector:"marcaId",
  selectorIsEnum: false,
  filterValue:[idmarca],
  filterOptionValue:"first_one_or_more"
    }]
    /*let data=new Array<string>();
    data.push(item.id.toString())
    let arrayOptions=this.getArraySelector();
  this.filters.push(
      new FilterController('Marca', arrayOptions, null, FilterTypeOptions.MULTIPLESELECT, 'marcaId', false,
          [data.toString()], SmnetDefaultSelector.EQUALS)
  ); */

    this.findAllSerie();  
}

async delay(ms: number) {
  await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("Delay "+ms+"ms"));
}

   

}
