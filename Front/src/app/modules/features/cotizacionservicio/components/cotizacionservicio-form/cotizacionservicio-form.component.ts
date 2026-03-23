import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { Sistema } from '../../../sistema/models/sistema.model';
import { Subsistema } from '../../../subsistema/models/subsistema.model';

import { Cotizacionservicio, ShowDtoCotizacionservicio } from '../../models/cotizacionservicio.model';
import { CotizacionservicioService } from '../../services/cotizacionservicio.service';
import { SistemaService } from '../../../sistema/services/sistema.service';
import { SubsistemaService } from '../../../subsistema/services/subsistema.service';
import { UserService } from 'app/core/user/user.service';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
import { TipoVehiculoService } from 'app/modules/features/tipovehiculo/services/tipovehiculo.service';
import { TipoVehiculo } from 'app/modules/features/tipovehiculo/models/tipovehiculo.model';
import { ServiciosPorTipoVehiculoService } from 'app/modules/features/serviciosportipovehiculo/services/serviciosportipovehiculo.service';
import { ServiciosPorTipoVehiculo } from 'app/modules/features/serviciosportipovehiculo/models/serviciosportipovehiculo.model';
import { ServicioService } from 'app/modules/features/servicio/services/servicio.service';
import { Servicio } from 'app/modules/features/servicio/models/servicio.model';


@Component({
  selector: 'app-cotizacionservicio-form',
  templateUrl: './cotizacionservicio-form.component.html',
  styleUrls: ['./cotizacionservicio-form.component.scss']
})
export class CotizacionservicioFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private cotizacionservicioService: CotizacionservicioService,
    private router: Router,
    private route: ActivatedRoute,
    private sistemaService: SistemaService,
    private subsistemaService: SubsistemaService,
    public userService: UserService,
    private tipovehiculoService: TipoVehiculoService,
    private serviciosportipovehiculoService: ServiciosPorTipoVehiculoService,
    private serviciosService: ServicioService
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

  /** boolean can aprobar */
  canAprobar:boolean
  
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
    
  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
            codigo: [null],
            nombre: [null],
            sistema: [null],
            subsistema: [null],
            precio: [null],
            porcentajeIva: [null],
            tipoVehiculo:[null],
            notas: [null],
            aprobado: false
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  async initForm() {

    await this.findAllSistema();
    //Busca todos los Subsistemas
    await this.findAllSubsistema();

    //Busca todos los Subsistemas
    await this.findAllTipoVehiculo();

    /** await 250 */
   this.delay(250).then(any=>{
    //Busca el registro
    this.findServicio();
}   );
    
    
    //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
    // Agregar async al metodo:      async initForm() {
    // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
  }

  goBack() {
    this.router.navigate(['/cotizacionservicio/cotizacionservicio']);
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
      this.cotizacionservicioService.findServicio(this.id).subscribe({
        next: (data: ShowDtoCotizacionservicio) => {
          this.dataForm.patchValue({ 
            ...data,
          });
          const subsistemaSelect = this.subsistemaList.find(
            (item2) => item2.id == data.subsistema?.id
          );
          const sistemaSelect = this.sistemaList.find(
            (item) => item.id == data.sistema?.id
          );
          this.dataForm.get('sistema').setValue(sistemaSelect);
          this.dataForm.get('subsistema').setValue(subsistemaSelect);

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
    console.log('saveData Cotizacionservicio **************');
    if( this.isAddMode ) {
      this.cotizacionservicioService.saveServicio(this.dataForm.value)
      .subscribe( {
        next: (data: Cotizacionservicio) => {
          
          /** guardar el repuesto tipo vehiculo */
         let idServicio:number=parseInt(JSON.stringify(data));
         console.log('******* Cotizacionservicio **************  '+JSON.stringify(data));
         let validaTipovehiculo=null
         validaTipovehiculo=this.dataForm.value.tipoVehiculo;
         console.log('validaTipovehiculo.....' +JSON.stringify(validaTipovehiculo));
          if(validaTipovehiculo != null || validaTipovehiculo != undefined){
         this.serviciosService.findServicio(idServicio).subscribe({
          next: (dataS: Servicio) => {

          let servicio:Servicio=dataS;
          let tipoVehiculoForm=this.dataForm.value;
          let tvehiculo:TipoVehiculo=tipoVehiculoForm.tipoVehiculo;
          let idtv:number;
          //console.log('tipoVehiculoForm.....' +JSON.stringify(tipoVehiculoForm));

          let dataFormRepTipVeh= {
            id: idtv,
            tipoVehiculo: tvehiculo,
            servicio: servicio,
          };          
          console.log('saveData saveRepuestosPorTipoVehiculo **************' +JSON.stringify(dataFormRepTipVeh));
          this.serviciosportipovehiculoService.saveServiciosPorTipoVehiculo(dataFormRepTipVeh).subscribe( {
            next: (data: ServiciosPorTipoVehiculo) => {
              this.router.navigate(['/cotizacionservicio/cotizacionservicio']);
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
            this.cotizacionservicioService.updateServicio(this.id, this.dataForm.value).subscribe({
                next: (data: Cotizacionservicio) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/cotizacionservicio/cotizacionservicio']);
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

  validarAprobar(){
  
    let rol= JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
    console.log("ROL PARA APROBAR:: "+rol+" isAddMode::"+this.isAddMode);
    if(!this.isAddMode && (rol==='ADMINISTRADOR' || rol==='SUPERVISOR')){
     this.canAprobar=true
    }else{
     this.canAprobar=false
    }
   
   }

   async delay(ms: number) {
    await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("fired"));
  }

}
