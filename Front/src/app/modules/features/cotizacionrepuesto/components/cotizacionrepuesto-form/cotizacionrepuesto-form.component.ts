import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { TipoRepuesto } from '../../../tiporepuesto/models/tiporepuesto.model';
import { TipoRepuestoService } from 'app/modules/features/tiporepuesto/services/tiporepuesto.service';
import { Sistema } from '../../../sistema/models/sistema.model';
import { SistemaService } from 'app/modules/features/sistema/services/sistema.service';
import { Subsistema } from '../../../subsistema/models/subsistema.model';
import { SubsistemaService } from 'app/modules/features/subsistema/services/subsistema.service';
import { TipoVehiculo } from '../../../tipovehiculo/models/tipovehiculo.model';
import { TipoVehiculoService } from '../../../tipovehiculo/services/tipovehiculo.service';

import {Unidades, Cotizacionrepuesto, ShowDtoRepuesto } from '../../models/cotizacionrepuesto.model';
import { RepuestoService } from 'app/modules/features/repuesto/services/repuesto.service';
import { UserService } from 'app/core/user/user.service';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
import { RepuestosPorTipoVehiculoService } from 'app/modules/features/repuestosportipovehiculo/services/repuestosportipovehiculo.service';
import { RepuestosPorTipoVehiculo, ShowDtoRepuestosPorTipoVehiculo } from 'app/modules/features/repuestosportipovehiculo/models/repuestosportipovehiculo.model';
import { Repuesto } from 'app/modules/features/repuesto/models/repuesto.model';


@Component({
  selector: 'app-cotizacionrepuesto-form',
  templateUrl: './cotizacionrepuesto-form.component.html',
 })
export class CotizacionrepuestoFormComponent extends Base implements OnInit {

  constructor(

    private formBuilder: FormBuilder,
    private repuestoService: RepuestoService,
    private router: Router,
    private route: ActivatedRoute,
    private tipoRepuestoService: TipoRepuestoService,
    private sistemaService: SistemaService,
    private subsistemaService: SubsistemaService,
    public userService: UserService,
    private tipovehiculoService: TipoVehiculoService,
    private repuestosportipovehiculoService:RepuestosPorTipoVehiculoService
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

  /** boolean can aprobar */
    canAprobar:boolean

    /** Lista de TipoVehiculo */
  tipoVehiculoList: TipoVehiculo[] = [];

  /** TipoVehiculo seleccionado */
  tipoVehiculoSelectValue: TipoVehiculo;

  /**filtro para el combo de seleccion */
  public filteredList = this.tipoVehiculoList.slice();
    
    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
  ngOnInit(): void {
    this.id = this.route.snapshot.params['id'];
	    
    this.isAddMode = !this.id;
    /** puede aprobar */

    this.validarAprobar();

    // Consulta los datos necesarios para el formulario
    this.initForm();

    //Se inicializa el formulario
    this.createForm();   

  }

   /** Realiza las consultas iniciales al cargar el componente */
   async initForm() {
    //Busca todos los sistemas
    await this.findAlltipoRepuesto();
   //Busca todos los sistemas
   await this.findAllSistema();
   //Busca todos los Subsistemas
   await this.findAllSubsistema();

   //Busca todos los Subsistemas
   await this.findAllTipoVehiculo();


   /** await 250 */
   this.delay(250).then(any=>{
    //Busca el registro
    this.findRepuesto();
}   );
   
   
   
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
            tipoVehiculo:[null],
            notas:[null],
            aprobado:false,
    });
  }

  goBack() {
    this.router.navigate(['/cotizacionrepuesto/cotizacionrepuesto']);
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
        this.dataForm.get('sistema').setValue(sistemaSelect);
        this.dataForm.get('subsistema').setValue(subsistemaSelect);
        this.dataForm.get('tipo').setValue(tipoSelect);

        /**Buscar el repuesto por tipo de vehiculo */
        /*this.repuestosportipovehiculoService.findRepuestosPorTipoVehiculo(this.id).subscribe({
          next: (dataRtv: ShowDtoRepuestosPorTipoVehiculo) => {
            this.dataForm.patchValue({ 
              ...dataRtv,
            });
            const tipoVehiculoSelectValue = this.tipoVehiculoList.find(
              (itemx) => itemx.id == dataRtv.tipoVehiculo.id
              );
          this.dataForm.get('tipoVehiculo').setValue(tipoVehiculoSelectValue);
          
  
                 
          },
          error: (err) => {
              this.log(
                  `Error ${JSON.stringify(err)}`,
                  LoggingLevel.error
              );
              this.message(`${err.errorDescription}`, 'error');
          },
        });*/

        /**Fin */
       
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
    console.log('saveData Repuesto **************');
    if( this.isAddMode ) {
      this.repuestoService.saveRepuesto(this.dataForm.value)
      .subscribe( {
        next: (data: Cotizacionrepuesto) => {
          
         /** guardar el repuesto tipo vehiculo */
         let idrepuesto:number=parseInt(JSON.stringify(data));
         console.log('******* Cotizacionrepuesto **************  '+JSON.stringify(data));
         let validaTipovehiculo=null
         validaTipovehiculo=this.dataForm.value.tipoVehiculo;
         console.log('validaTipovehiculo.....' +JSON.stringify(validaTipovehiculo));
        if(validaTipovehiculo != null || validaTipovehiculo != undefined){
         this.repuestoService.findRepuesto(idrepuesto).subscribe({
          next: (dataR: Repuesto) => {

          let repuesto:Repuesto=dataR;
          let tipoVehiculoForm=this.dataForm.value;
          let tvehiculo:TipoVehiculo=tipoVehiculoForm.tipoVehiculo;
          let idtv:number;
          //console.log('tipoVehiculoForm.....' +JSON.stringify(tipoVehiculoForm));

          let dataFormRepTipVeh= {
            id: idtv,
            tipoVehiculo: tvehiculo,
            repuesto: repuesto,
          };          
          console.log('saveData saveRepuestosPorTipoVehiculo **************' +JSON.stringify(dataFormRepTipVeh));
          this.repuestosportipovehiculoService.saveRepuestosPorTipoVehiculo(dataFormRepTipVeh).subscribe( {
            next: (data: RepuestosPorTipoVehiculo) => {
              this.router.navigate(['/cotizacionrepuesto/cotizacionrepuesto']);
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


          },
          error: (err) => {

            this.log(
                `Error ${JSON.stringify(err)}`,
                LoggingLevel.error
            );
                this.message(`${err.errorDescription}`, 'error');
          },
        });
        }else{
           this.router.navigate(['/cotizacionrepuesto/cotizacionrepuesto']);
           this.message('Registro creado con éxito');
          /**Fin */}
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
                next: (data: Cotizacionrepuesto) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/cotizacionrepuesto/cotizacionrepuesto']);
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

findAllTipoVehiculo() {
  console.log('findAllTipoVehiculo..');
  
this.tipovehiculoService.findAllTipoVehiculo().subscribe({
    next: (data: TipoVehiculo[]) => {
        // console.log('data consultada '+ JSON.stringify(data));
        this.tipoVehiculoList = data;
        this.filteredList=this.tipoVehiculoList;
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

async delay(ms: number) {
  await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("fired"));
}

validarAprobar(){
  
 let rol= JSON.parse(localStorage.getItem('authenticatedData')).roleCategory
 console.log("ROL PARA APROBAR:: "+rol+" isAddMode::"+this.isAddMode);
 if(!this.isAddMode && (rol==='ADMINISTRADOR' || rol==='SUPERVISOR')){
  this.canAprobar=true
 }else{
  this.canAprobar=false
 }

}

}
