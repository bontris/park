import { newArray } from '@angular/compiler/src/util';
import { Component, OnInit, ViewChild } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatDialog } from '@angular/material/dialog';
import {  ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { EditarDescripcionOrdenTrabajo, OrdenTrabajo, ShowDtoOrdenTrabajo } from '../../models/ordentrabajo.model';
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import { DialogSeleccionarVehiculoDialog } from '../seleccion-vehiculo-dialog/dialog-ordentrabajo-create.component';
import { DialogSeleccionarRepuestoDialog } from '../seleccion-repuesto-dialog/dialog-list-repuesto.component';
import { DialogSeleccionarServicioDialog } from '../seleccion-servicio-dialog/dialog-list-servicio.component';
import { MatTableDataSource } from '@angular/material/table';
import { Repuesto } from 'app/modules/features/repuesto/models/repuesto.model';
import { Servicio } from 'app/modules/features/servicio/models/servicio.model';
import { RepuestosOt } from '../../models/repuestosot.model';
import { ServiciosOt } from '../../models/serviciosot.model';
import { RepuestosOtService } from '../../services/repuestosot.service';
import { ServiciosOtService } from '../../services/serviciosot.service';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
import { UserService } from 'app/core/user/user.service';
import { delay, filter, forEach, map } from 'lodash';
import {SelectionModel} from '@angular/cdk/collections';
import { Location } from '@angular/common';
import { EditarRepuestoOTDialogComponent } from '../editar-repuesto-ot-dialog/editar-repuesto-ot-dialog.component';
import { DetailRepuestoOTDialogComponent } from '../detail-repuesto-ot-dialog/detail-repuesto-ot-dialog.component';
import { EditarServicioOTDialogComponent } from '../editar-servicio-ot-dialog/editar-servicio-ot-dialog.component';
import { DetailServicioOTDialogComponent } from '../detail-servicio-ot-dialog/detail-servicio-ot-dialog.component';
import { MediaService } from 'app/shared/media/media.service';
import { Archivo } from 'app/modules/features/archivo/models/archivo.model';
import { saveAs } from 'file-saver';
import { TipomantenimientoService } from 'app/modules/features/tipomantenimiento/services/tipomantenimiento.service';
import { Tipomantenimiento } from 'app/modules/features/tipomantenimiento/models/tipomantenimiento.model';
import { CountdowntimerComponent } from 'app/shared/countdown/countdowntimer/countdowntimer.component';


@Component({
  selector: 'app-ordentrabajo-editar',
  templateUrl: './ordentrabajo-editar.component.html',

})
export class OrdentrabajoEditarComponent  extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private ordenTrabajoService: OrdenTrabajoService,
    private router: Router,
    private route: ActivatedRoute,
    public dialog: MatDialog,
    private repuestosOtService: RepuestosOtService,
    private serviciosOtService: ServiciosOtService,
    public userService: UserService,
    private location: Location,
    private mediaService: MediaService,
    private tipoMantenimientoService:TipomantenimientoService
    
    ) 
    { 
      super();
      this.url = this.router.url.substring(0, this.router.url.indexOf('/edit'));
    }

    url: string;

    id!: number;
  
    isAddMode!: boolean;
    
    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;
    
    /** Objeto para guardar el ENUM EstadoOt del campoestado. Se utiliza para cargar COMBO */
    // estadoOtEnum = EstadoOt;

    /** Fuente de datos para la tabla de datos Repuestos*/
    dataSourceR = new MatTableDataSource<RepuestosOt>();
    /** Fuente de datos para la tabla de datos */
    dataSourceS = new MatTableDataSource<ServiciosOt>();

    ordenTrabajo: OrdenTrabajo;

    filters = new Array<FilterController>();

    filtrox= new Map();
    
    /** Etiquetas para el dialogo de eliminar un registro */
    labelDialogConfirm: string = 'Aceptar';
    labelDialogCancel: string = 'Cancelar';
    labelTableDelete: string = 'Eliminar';



    /** Objeto para guardar el ENUM CategoriaRol del campocategoria. Se utiliza para cargar COMBO */
    filtertype = SmnetDefaultSelector;
    
    totalRecordsR:string= '0';
    totalRecordsS:string= '0';
    dataR:RepuestosOt[]=[];
    dataS:ServiciosOt[]=[];
    FilterListR: any = new Array();
    FilterListS: any = new Array();

    isEditableOT: boolean = false;
    verCambiarEstado: boolean=false;
    verDetalle: boolean=true;
  
    /** Realiza la paginacion de la tabla */
    pagination: SmPagination;
  
    /** Indice de la pagina */
    pageIndex: string = '0';
  
    /** Numero de registros por pagina */
    pageSize: string = '10';
  
    /** Total de registros */
    totalRecords: string = '0';
  
    /** Mostrar el contenedor del filtro dinamico */
    filterIsVisible: boolean = false;
  
    /** Valor del  filtro de busqueda este corresponde al input */
    valueFilter: string = null;

    /** Indica el orden de los datos por direccion y por campo */
    sortColumn: { direction: string; active: string } = {
      direction: 'DESC',
      active: 'id',
  };   

    displayedColumnsR: string[] = [         
      'repuesto'      
      ,'cantidad'
      ,'valor'
      ,'aprobado'
      , 'action'
    ];

    displayedColumnsS: string[] = [         
      'servicio'
      ,'cantidad'
      ,'valor'
      ,'aprobadoSer'
      ,'action'
    ];

    idRepuesto=null;

    elementold: any;

    aprobar:boolean;
    otestadoboton: boolean;
    
    checkAllRep: boolean;

    checkAllSer: boolean;

    aprobadoxRol: boolean;

    tipoMantenimientoList:Tipomantenimiento[];

    tipoMantenimiento:Tipomantenimiento;
    
    @ViewChild(CountdowntimerComponent) countdowntimer:CountdowntimerComponent
    fechaI:string
    fechaAns:string
    contadorini:boolean=false
    hasErrorRepuestoAdd:boolean=false
    



/** Metodo encargado de ordenar por el campo seleccionado */
handleSort($event) {
  this.sortColumn = $event;
  //this.totalRecords = String(this.getTotalData());
  //this.search();
}

  /** selecion del aprobado */  

  selection = new SelectionModel<RepuestosOt>(true, []);
  selectionServicio = new SelectionModel<ServiciosOt>(true, []);

  /** Whether the number of selected elements matches the total number of rows. */
  isAllSelected() {
    const numSelected = this.selection.selected.length;
    const numRows = this.dataSourceR.data.length;
    //console.log("numSelected::"+numSelected+" numRows:: "+numRows +" Result =="+(numSelected === numRows));
    return numSelected === numRows;

  }

  /** Whether the number of selected elements matches the total number of rows. */
  isAllSelectedSer() {
    const numSelected2 = this.selectionServicio.selected.length;
    const numRows2 = this.dataSourceS.data.length;
    return numSelected2 === numRows2;

  }

  /** Selects all rows if they are not all selected; otherwise clear selection. */
  masterToggle() {
    if (this.isAllSelected()) {
      this.selection.clear();
      return;
    }

    this.selection.select(...this.dataSourceR.data);
    console.log("numSelected::"+JSON.stringify(this.selection) )
  }

   /** Selects all rows if they are not all selected; otherwise clear selection. */
   masterToggleSer() {
    if (this.isAllSelectedSer()) {
      this.selectionServicio.clear();
      return;
    }
    this.selectionServicio.select(...this.dataSourceS.data);
  }

  /** The label for the checkbox on the passed row */
  checkboxLabel(row?: RepuestosOt): string {
    if (!row) {
      return `${this.isAllSelected() ? 'deselect' : 'select'} all`;
    }
    return `${this.selection.isSelected(row) ? 'deselect' : 'select'} row ${row.id + 1}`;
  }

  /** The label for the checkbox on the passed row */
  checkboxLabelSer(row?: ServiciosOt): string {
    if (!row) {
      return `${this.isAllSelectedSer() ? 'deselect' : 'select'} all`;
    }
    return `${this.selectionServicio.isSelected(row) ? 'deselect' : 'select'} row ${row.id + 1}`;
  }

      /**
       * Metodo que se ejecuta al iniciar el componente se consulta la data
       */
      ngOnInit(): void {
        console.log("log init::"+this.dataSourceR.data.length);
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
              placa: [null],
              marca: [null],
              modelo: [null],
              creacion: [null],
              usuarioCreacion: [null],
              estado: [null],
              descripcion: [null],
              taller: [null],
              formularioIngreso: [null],
              formularioSalida: [null],
              cierre: [null],
              notas: [null],
              totalCotizado: [null],
              totalCerrado: [null],
              tipoMantenimiento:[null]
      });
    }
  
    /** Realiza las consultas iniciales al cargar el componente */
    initForm() {
      //busca tipos de mantenimiento
      this.findAllTipoMantenimiento()
      this.delay(200).then(any=>{
      //Busca el registro
      this.findOrdenTrabajo();
        });
      
      //Busca el registro
      this.findRepuestosOT();
      //Busca el registro
      this.findServiciosOT();
      
      //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
      // Agregar async al metodo:      async initForm() {
      // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
      
      //habilitar editar descripcion
      this.siEditarDescripcion();
    }
  
    goBack() {
      this.location.back();
      // this.router.navigate(['/ordentrabajo/ordentrabajo']);
    }
    
    irDetalle(){
      if( this.id !== null && this.id !== undefined ){
        if( this.url !== null && this.url !== undefined && this.url !== '' ){
          this.router.navigate([`${this.url}/show/${this.id}`]);
        } else {
          this.message(`URL ${this.url} no existe`, 'error')
        }
    
      } else {
        this.message('No se puede mostrar la orden de trabajo no existe id', 'error');
      }

    }
    
    getRoleCategory() {
      return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
    }

    irActualizarOT(){
      if( this.id !== null && this.id !== undefined ){
        if( this.url !== null && this.url !== undefined && this.url !== '' ){
          this.router.navigate([`${this.url}/actualizarot/${this.id}`]);
        } else {
          this.message(`URL ${this.url} no existe`, 'error')
        }
    
      } else {
        this.message('No se puede mostrar la orden de trabajo no existe id', 'error');
      }
    }

    siEditarDescripcion(){
      if (this.getRoleCategory() === 'ADMINISTRADOR' || this.getRoleCategory() === 'ENTIDAD' || this.getRoleCategory() === 'SUPERVISOR') {
        this.isEditableOT = true;
      }
    }
    
    /***************************************************************************************************************
     *                                          Consultas
     **************************************************************************************************************/ 
    
    isVisible(permission: string) {
      const user = JSON.parse(localStorage.getItem('listaPermisos'));
      if (user != null && user != undefined) {
        return user.includes(permission);
      }
      return false;
    } 


    /** Consulta la data del componente */
    findOrdenTrabajo() {
      if (this.id)  if (this.id) {
        this.ordenTrabajoService.findOrdenTrabajo(this.id).subscribe({
            next: (data: OrdenTrabajo) => {
                this.dataForm.patchValue({
                    ...data,
                });
                this.dataForm.get('tipoMantenimiento').setValue(data.tipoMantenimiento)
                const tipoMantenimientoSelect = this.tipoMantenimientoList.find(
                  (item) => item.id == data.tipoMantenimiento?.id
              );
              this.dataForm.get('tipoMantenimiento').setValue(tipoMantenimientoSelect);
              this.fechaI=new Date().toString();
              if(data.fechaAnsEstado)
              this.fechaAns=data.fechaAnsEstado.toString();
              this.contadorini=true;
             
              console.log("las fechas a enviar fechaIncial="+ this.fechaI+" fechaANS="+this.fechaAns)
              

                this.ordenTrabajo = data;
                console.log('findOrdenTrabajo ', JSON.stringify(data));
                 //permisos para aprobar y editar//
                this.permisosAprobarEditar();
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

    guardarDescripcion(){
      let parameter: EditarDescripcionOrdenTrabajo = {
        otId: this.id,
        descripcion: this.dataForm.get('descripcion').value,
      };
      this.ordenTrabajoService.editarOt(parameter).subscribe({
        next: (data) => {
          this.log(`Data ${JSON.stringify(data)}`);
          this.isEditableOT = false;
          this.message(`Se actualizo la descripcion`, 'success');
        },
        error: (err) => {
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
        },
      });
    }

    editarDescripcionOT(){
      this.isEditableOT = !this.isEditableOT;
    }

     
    addRepuestos() {
      const dialogRef = this.dialog.open(DialogSeleccionarRepuestoDialog, { data:this.ordenTrabajo, width: '90%', minWidth: '90vw', maxHeight: '85vh' });
            dialogRef.afterClosed().subscribe(result => {
            if(result) {
                this.hasErrorRepuestoAdd=false;
                console.log("Dialog elemento que llega ..: "+ JSON.stringify(result));
                /**Nuevo procedimiento para el manejo del array */
                result.forEach(repuesto => {
                 
                  let parametros=null;
                  parametros = {
                    otId: this.id,	
                    idRepuesto: repuesto.idRepuesto,	
                    codigoRepuesto: repuesto.codigoRepuesto,	
                    nombreRepuesto: repuesto.nombreRepuesto,	
                    unidades: repuesto.unidades,	
                    notas: null,	
                    adicional: repuesto.adicional,
                    aprobado:false
                }
                console.log("parametro a enviar al service de OT ..: "+ JSON.stringify(parametros));
                this.ordenTrabajoService.agregarRepuesto(parametros).subscribe({
                    next: (data: Repuesto) => {
                     console.log("se creo el repuesto en la ot ::"+data.id)
                     
                    },
                    error: (err) => {
                        this.log(
                            `Error ${JSON.stringify(err)}`,
                            LoggingLevel.error
                        );
                        this.hasErrorRepuestoAdd=true
                        this.message(`${err.errorDescription}`, 'error');
                    },
                });  
                  
                });
                
                setTimeout(()=>{ 
                  this.findOrdenTrabajo();
                  this.findRepuestosOT();
                  if(this.hasErrorRepuestoAdd){                   
                    this.message('Algunos repuestos no se pudieron incluir porque no pertenecen al tipo de vehiculo','info');
                  }else{
                    this.message('Registro creado con éxito');
                  }
                }, 1000)
                 /** */
                /** */
               /* let parametros = {
                    otId: this.id,	
                    idRepuesto: result.id,	
                    codigoRepuesto: result.codigo,	
                    nombreRepuesto: result.nombre,	
                    unidades: result.cantidad,	
                    notas: null,	
                    adicional: result.adicional,
                    aprobado:false
                }
                console.log("parametro a enviar al service de OT ..: "+ JSON.stringify(parametros));
                this.ordenTrabajoService.agregarRepuesto(parametros).subscribe({
                    next: (data: Repuesto) => {
                      this.findOrdenTrabajo();
                      this.findRepuestosOT();
                      this.message('Registro creado con éxito');
                    },
                    error: (err) => {
                        this.log(
                            `Error ${JSON.stringify(err)}`,
                            LoggingLevel.error
                        );
                        this.message(`${err.errorDescription}`, 'error');
                    },
                });   */
        }
    });
    }
addServicios() {
      const dialogRef = this.dialog.open(DialogSeleccionarServicioDialog, { data:this.ordenTrabajo, width: '90%', minWidth: '90vw', maxHeight: '85vh' });
      dialogRef.afterClosed().subscribe(result => {
        if(result) {
            console.log("elemnto que llega de dialog ..: "+ JSON.stringify(result));

            /**Nuevo procedimiento para el manejo del array */
            result.forEach(servicio => {
                 
              let parametros=null;
              parametros = {
                otId: this.id,	
                idServicio: servicio.idServicio,	
                codigoServicio: servicio.codigoServicio,	
                nombreServicio: servicio.nombreServicio,	
                unidades: servicio.unidades,	
                notas: null,	
                adicional: servicio.adicional,
                aprobado:false
            }
            console.log("parametro a enviar al service de OT ..: "+ JSON.stringify(parametros));
            this.ordenTrabajoService.agregarServicio(parametros).subscribe({
                next: (data: Repuesto) => {
                 console.log("se creo el servicio en la ot ::"+data.id)
                },
                error: (err) => {
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });  
              
            });
            
            setTimeout(()=>{ 
              this.findOrdenTrabajo();
              this.findServiciosOT();
              this.message('Registro creado con éxito');}, 1000)
             /** */
           /* let parametros = {
                otId: this.id,	
                idServicio: result.id,	
                codigoServicio: result.codigo,	
                nombreServicio: result.nombre,	
                notas: null,	
                adicional: result.adicional,
                unidades: result.cantidad,
                aprobado:false
                
            }
            console.log(":.parametro a enviar al service de OT ..::: "+ JSON.stringify(parametros));
            this.ordenTrabajoService.agregarServicio(parametros).subscribe({
              next: (data: Servicio) => {
                this.findOrdenTrabajo();
                this.findServiciosOT();
                this.message('Registro creado con éxito');
              },
              error: (err) => {
                  this.log(
                      `Error ${JSON.stringify(err)}`,
                      LoggingLevel.error
                  );
                  this.message(`${err.errorDescription}`, 'error');
              },
          });   */
         
        }
    })
}

/** Consulta la data del componente 
findRepuestosOT() {
let ids=this.id.toString();
this.filtrox.set(SmnetDefaultSelector.EQUALS, 'Igual')
 this.filters = [{
filterName:"otId",
filterOptions: this.filtrox,  
typeOptions: null,
filterType: FilterTypeOptions.INPUT,
querySelector:"otId",
selectorIsEnum: false,
filterValue:[ids],
filterOptionValue:"first_equals"
  }]
console.log('Entra al filtro... '+ JSON.stringify(this.filters));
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
    this.repuestosOtService.findEntriesRepuestosOt(listPageParameter).subscribe({
      next: (data: RepuestosOt[]) => {
        console.log("data para formulario..."+JSON.stringify(data))
        //Se inicializa el dataSource
        this.dataSourceR = new MatTableDataSource<RepuestosOt>(data);
      },
      error: (err) => {
         // this.dataList = [];
          this.dataSourceR = new MatTableDataSource<RepuestosOt>([]);
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
      },
        });
}    */

/** Consulta la data del componente 
findServiciosOT() {
  if (this.id) {
let ids=this.id.toString();
this.filtrox.set(SmnetDefaultSelector.EQUALS, 'Igual')
this.filters = [{
filterName:"otId",
filterOptions: this.filtrox,  
typeOptions: null,
filterType: FilterTypeOptions.INPUT,
querySelector:"otId",
selectorIsEnum: false,
filterValue:[ids],
filterOptionValue:"first_equals"
  }]
console.log('Entra al filtro... '+ JSON.stringify(this.filters));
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
    this.serviciosOtService.findEntriesServiciosOt(listPageParameter).subscribe({
      next: (data: ServiciosOt[]) => {
        console.log("data para formulario..."+JSON.stringify(data))
        //Se inicializa el dataSource
        this.dataSourceS = new MatTableDataSource<ServiciosOt>(data);
      },
      error: (err) => {
         // this.dataList = [];
          this.dataSourceS = new MatTableDataSource<ServiciosOt>([]);
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
      },
    });
  }
}*/
findRepuestosOT() {
  if (this.id) {
    this.ordenTrabajoService.getRepuestosOT(this.id).subscribe({
      next: (data: RepuestosOt[]) => {
        console.log("data para formulario..."+JSON.stringify(data))
        //Se inicializa el dataSource
        this.dataR=data;
        this.dataSourceR = new MatTableDataSource<RepuestosOt>(data);
        //verficar checks//
      this.checksAprobadosR();
      this.verAprobadoxRol();
      },
      error: (err) => {
         // this.dataList = [];
          this.dataSourceR = new MatTableDataSource<RepuestosOt>([]);
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
      },
        });

  }
}
findServiciosOT() {
  if (this.id) {
  this.ordenTrabajoService.getServiciosOT(this.id).subscribe({
    next: (data: ServiciosOt[]) => {
      console.log("data para formulario..."+JSON.stringify(data))
      //Se inicializa el dataSource
      this.dataS=data;
      this.dataSourceS = new MatTableDataSource<ServiciosOt>(data);
      //verficar checks//
      this.checksAprobadosS();
    },
    error: (err) => {
       // this.dataList = [];
        this.dataSourceS = new MatTableDataSource<ServiciosOt>([]);
        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
        this.message(`${err.errorDescription}`, 'error');
    },
  });
}
}



/** Metodo de eliminar un registro */
deleteRepuestoOT( repuestosOt: RepuestosOt) {
  Swal.fire({
    title: this.labelTableDelete,
    text: `¿Desea eliminar Registro ${repuestosOt.id}?`,
    icon: 'question',
    showCancelButton: true,
    showConfirmButton: true,
    cancelButtonColor: '',
    confirmButtonText: this.labelDialogConfirm,
    confirmButtonColor: '#d33',
    cancelButtonText: this.labelDialogCancel,
    reverseButtons: true
  }).then((result) => {
    if (result.value) {
      this.repuestosOtService.deleteRepuestosOt(repuestosOt.id).subscribe({
                next: (data) => {
                  this.findOrdenTrabajo();
                    this.findRepuestosOT();
                    this.message('Se ha eliminado correctamente!!');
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
    });
}

/** Metodo de eliminar un registro */
deleteServicioOT( servicioOt: ServiciosOt) {
  Swal.fire({
    title: this.labelTableDelete,
    text: `¿Desea eliminar Registro ${servicioOt.id}?`,
    icon: 'question',
    showCancelButton: true,
    showConfirmButton: true,
    cancelButtonColor: '',
    confirmButtonText: this.labelDialogConfirm,
    confirmButtonColor: '#d33',
    cancelButtonText: this.labelDialogCancel,
    reverseButtons: true
  }).then((result) => {
    if (result.value) {
      this.serviciosOtService.deleteServiciosOt(servicioOt.id).subscribe({
                next: (data) => {
                  this.findOrdenTrabajo();
                    this.findServiciosOT();
                    this.message('Se ha eliminado correctamente!!');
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
    });
}

editarRepuestOT(e: any) {
  console.log("ELEMENT que llega ..: "+ JSON.stringify(e));
  console.log("Comparando ... ID que LLEga:"+e.id+" IDREPUESTO="+this.idRepuesto)
  if (this.idRepuesto===e.id || this.idRepuesto===null){
      if(!e.editable){
      e.editable = !e.editable;
      this.idRepuesto=e.id;
      this.elementold=e;
      e.isDisabled=false;
      console.log("element queda LLEga:"+JSON.stringify(e))
      //this.isDisabled=false;
  }
  }else{
      if(!e.editable){
      this.idRepuesto=e.id;
      this.elementold.cantidad="";
      this.elementold.editable=false;
      e.editable = !e.editable;
      //this.isDisabled=true;
      this.elementold=e;
      console.log("element queda ELSE:"+JSON.stringify(e))
  }
  }
 
}

editarRepuestOTDialog(e: any) {
  console.log("editarRepuestOTDialog que llega ..: "+ JSON.stringify(e));
  const dialogRef = this.dialog.open(EditarRepuestoOTDialogComponent,  {  data: e, width: '90%', minWidth: '90vw', maxHeight: '95vh' });
      dialogRef.afterClosed().subscribe(result => {
        if(result) {
          
                this.findOrdenTrabajo();
                this.findRepuestosOT();
                
              }
             
          });   
         
}

showRepuestoOTDialog(e: any) {
  console.log("showRepuestoOTDialog que llega ..: "+ JSON.stringify(e));
  const dialogRef = this.dialog.open(DetailRepuestoOTDialogComponent,  {  data: e, width: '90%', minWidth: '90vw', maxHeight: '95vh' });
             
}

editarServiciOTDialog(e: any) {
  console.log("editarServiciOTDialog que llega ..: "+ JSON.stringify(e));
  const dialogRef = this.dialog.open(EditarServicioOTDialogComponent,  {  data: e, width: '90%', minWidth: '90vw', maxHeight: '95vh' });
      dialogRef.afterClosed().subscribe(result => {
        if(result) {
          
                this.findOrdenTrabajo();
                this.findServiciosOT();
                
              }
             
          });   
         
}

showServicioOTDialog(e: any) {
  console.log("showServicioOTDialog que llega ..: "+ JSON.stringify(e));
  const dialogRef = this.dialog.open(DetailServicioOTDialogComponent,  {  data: e, width: '90%', minWidth: '90vw', maxHeight: '95vh' });
             
}
        
selectAprobar(e){
  let result : RepuestosOt = e;    
  let txt: string='';  
 // console.log('LLEGA AL selectAprobar:::::.. ' + JSON.stringify(e));
 
  if(result){
    if(result.aprobado){
      result.aprobado=false;
      txt='Se ha Desaprobado correctamente!!'
    }else{
      result.aprobado=true;
      txt='Se ha Aprobado correctamente!!'
    }
    //console.log('LLEGA AL selectAprobar:::::.. Result ' +result.aprobado);
  }
    this.repuestosOtService.saveRepuestosOt(result).subscribe({
      next: (data) => {
        this.findOrdenTrabajo();
          this.findRepuestosOT();
          this.message(txt);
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

  selectAprobarSer(e){
    let result : ServiciosOt = e;  
    let txt: string='';  
    //console.log('LLEGA AL selectAprobarSer:::::.. ' + JSON.stringify(e));
    if(result){
      if(result.aprobado){
        result.aprobado=false;
         txt='Se ha Desaprobado correctamente!!'
      }else{
        result.aprobado=true;
         txt='Se ha Aprobado correctamente!!'
      }
     // console.log('LLEGA AL selectAprobar:::::.. Result ' +result.aprobado);
    }
      this.serviciosOtService.saveServiciosOt(result).subscribe({
        next: (data) => {
          this.findOrdenTrabajo();
            this.findServiciosOT();
            this.message(txt);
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

  async selectAprobarTodos(){
  //let result : RepuestosOt = e;    
  //console.log('LLEGA AL selectAprobarTodos:::::.. '+this.dataR.length);
  let allRepuestos=this.dataR
 if(allRepuestos && !this.checkAllRep){

  allRepuestos.forEach(element => {
    element.aprobado=true;
  
    this.repuestosOtService.saveRepuestosOt(element).subscribe({
      next: (data) => {
        this.findOrdenTrabajo();
        this.findRepuestosOT();
        this.message('Se ha Aprobado Todos correctamente!!');
      },
      
      error: (err) => {
          this.log(
              `Error ${JSON.stringify(err)}`,
              LoggingLevel.error
          );
          this.message(`${err.errorDescription}`, 'error');
      },      
     });
    });
     
        
    } else if(allRepuestos && this.checkAllRep){
      allRepuestos.forEach(element => {
        element.aprobado=false;
      
        this.repuestosOtService.saveRepuestosOt(element).subscribe({
          next: (data) => {
            this.findOrdenTrabajo();
            this.findRepuestosOT();
            this.message('Se ha Desaprobado Todos correctamente!!');
          },
          error: (err) => {
              this.log(
                  `Error ${JSON.stringify(err)}`,
                  LoggingLevel.error
              );
              this.message(`${err.errorDescription}`, 'error');
          },
          
         });
        });
        
    }
    
  }

  selectAprobarSerTodos(){
    //let result : RepuestosOt = e;    
    //console.log('LLEGA AL selectAprobarSerTodos:::::.. '+this.dataS.length);
    let allServicios=this.dataS
   if(allServicios && !this.checkAllSer){
  
    allServicios.forEach(element => {
      element.aprobado=true;
    
      this.serviciosOtService.saveServiciosOt(element).subscribe({
        next: (data) => {
          this.findOrdenTrabajo();
            this.findServiciosOT();
            this.message('Se ha Aprobado Todos correctamente!!');
        },
        error: (err) => {
            this.log(
                `Error ${JSON.stringify(err)}`,
                LoggingLevel.error
            );
            this.message(`${err.errorDescription}`, 'error');
        },
       });
      });
      } else if( allServicios && this.checkAllSer){
        allServicios.forEach(element => {
          element.aprobado=false;
        
          this.serviciosOtService.saveServiciosOt(element).subscribe({
            next: (data) => {
              this.findOrdenTrabajo();
                this.findServiciosOT();
                this.message('Se ha Desaprobado Todos correctamente!!');
            },
            error: (err) => {
                this.log(
                    `Error ${JSON.stringify(err)}`,
                    LoggingLevel.error
                );
                this.message(`${err.errorDescription}`, 'error');
            },
           });
          });

      }
    }

    permisosAprobarEditar(){
      const otestado = ['PENDIENTE_APROBAR', 'EN_PROCESO','PENDIENTE_APROBAR_ENTIDAD'];
      let roleUsuario=JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
      let permisoEstado=false;
      this.otestadoboton=false;
      let ordentrabajoestado='';
      if(otestado.includes(this.ordenTrabajo.estado)){
        permisoEstado=true;
      }
      if((roleUsuario==='ADMINISTRADOR' || roleUsuario==='SUPERVISOR') && (permisoEstado))
      {
       console.log("log init aprobar::true");
      this.aprobar=true;
      }else{
        console.log("log init aprobar::false");
        this.aprobar=false;
      }
      ordentrabajoestado=this.ordenTrabajo.estado.toString();
      console.log("log init ordentrabajoestado=="+ordentrabajoestado);
      if(ordentrabajoestado==='DIAGNOSTICO' || ordentrabajoestado==='EN_PROCESO'){
        this.otestadoboton=true;
        console.log("log init otestadoboton=="+this.otestadoboton);
      }
    }

    checksAprobadosR(){
      let listRepuestos=this.dataR;
      let contaR=0;
      listRepuestos.forEach(element => {
        if(element.aprobado==true){
        contaR++;}
      })    
      
      const numRows = this.dataSourceR.data.length;
      console.log("numRows=="+numRows+" contaR :."+contaR );
     
      if (contaR === numRows){
          this.checkAllRep=true;
      }else{
        this.checkAllRep=false;
      }
      

    }
    checksAprobadosS(){
      let listServicios=this.dataS;
      let contaS=0;
      
      listServicios.forEach(element2 => {
        if(element2.aprobado==true){
        contaS++;}
      }) 
      const numRows2 = this.dataSourceS.data.length;
      console.log("numRows2=="+numRows2+" contaS :."+contaS );
      
      if (contaS === numRows2){
        this.checkAllSer=true;
      }else{
        this.checkAllSer=false;}

    }
  verAprobadoxRol(){
    let roleUsuario=JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
    if(roleUsuario==='ADMINISTRADOR' || roleUsuario==='SUPERVISOR'){
      this.aprobadoxRol=true;
    }else{
      this.aprobadoxRol=false;
    }
    

  }

  download(archivo: string) {
    let id= archivo.split('/')
    console.log("id para el descarga"+ JSON.stringify(id));
    return this.mediaService
    .FindArchivo(id[2])
    .subscribe((data: Archivo) => {
      this.mediaService.descargaArchivo(data.id).subscribe((response: any)=> {
        let blob:any = new Blob([response], { type: 'text/json; charset=utf-8' });
        let url = window.URL.createObjectURL(blob);
        let nombre=
        saveAs(blob, data.nombre);
        console.log('Se ha descargado correctamente!! '+url);	}),
           (error: any) => console.log('Error downloading the file'),
        () => console.info('File downloaded successfully');
     
    }),
    (error: any) => {
        this.log(`Error ${JSON.stringify(error)}`, LoggingLevel.error);
        this.message(`Error descargando archivo. ${error}`, 'error');
    };
    
  }


  findAllTipoMantenimiento() {
    this.tipoMantenimientoService.findAllTipoMantenimiento().subscribe({
        next: (data: Tipomantenimiento[]) => {
            console.log('findAllTipoMantenimiento ', JSON.stringify(data));
            this.tipoMantenimientoList = data;
            this.tipoMantenimiento=data[0]
        },
        error: (err) => {
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });

    
}

onSelectTipo(event){

  console.log("seelccion tipo mantenimiento:::",event)
  //**se hace la peticion para el editarOt para que haga el cambio de tipo de mantenimiento */
  this.dataForm.get('tipoMantenimiento').setValue(event.value)

  let parameter:EditarDescripcionOrdenTrabajo = {
    otId: this.id,
    tipoMantenimientoId: event.value.id,
    descripcion:this.ordenTrabajo.descripcion
  };

  this.ordenTrabajoService.editarOt(parameter).subscribe({
    next: (data) => {
      this.log(`Data ${JSON.stringify(data)}`);
      this.isEditableOT = false;
      this.message(`Se actualizo el tipo mantenimiento`, 'success');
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


