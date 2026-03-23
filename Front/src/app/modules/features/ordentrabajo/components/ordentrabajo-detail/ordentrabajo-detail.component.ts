/** */
import { Location } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatTableDataSource } from '@angular/material/table';
import { ActivatedRoute, Router } from '@angular/router';
import { NavigationService } from 'app/core/navigation/navigation.service';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { EstadoOt,  FormularioIngreso,  OrdenTrabajo,  Trazabilidad, FormularioSalida } from '../../models/ordentrabajo.model';
import { RepuestosOt } from '../../models/repuestosot.model';
import { ServiciosOt } from '../../models/serviciosot.model';
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import * as html2pdf from 'html2pdf.js';
import { DetailRepuestoOTDialogComponent } from '../detail-repuesto-ot-dialog/detail-repuesto-ot-dialog.component';
import { DetailServicioOTDialogComponent } from '../detail-servicio-ot-dialog/detail-servicio-ot-dialog.component';
import { MatDialog } from '@angular/material/dialog';
import { DialogTrazabilidadDialog } from '../detalle-trazabilidad-dialog/dialog-trazabilidad-create.component';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { MediaService } from 'app/shared/media/media.service';
import { Archivo } from 'app/modules/features/archivo/models/archivo.model';
import { saveAs } from 'file-saver';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-ordentrabajo-detail',
  templateUrl: './ordentrabajo-detail.component.html'
})
export class OrdenTrabajoDetailComponent extends Base implements OnInit {
  

  constructor(
    private formBuilder: FormBuilder,
    private ordenTrabajoService: OrdenTrabajoService,
    private router: Router,
    private route: ActivatedRoute,
    private location: Location,
    public dialog: MatDialog,
    private mediaService: MediaService,

  ) { 
    super();
    this.url = this.router.url;
    //Substring hasta encontrar la palabra show en la url
    this.url = this.url.substring(0, this.url.indexOf('/show'));
    console.log('Ejemplo de prueba ' + this.url);
  }

  url: string;

  id!: number;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;
  

  /** Objeto para guardar el ENUM EstadoOt del campoestado. Se utiliza para mostrar etiqueta de ENUM */
  estadoOtEnum = EstadoOt;

  ordenTrabajo: OrdenTrabajo;

  /** Fuente de datos para la tabla de datos Repuestos*/
  dataListR: RepuestosOt[] = new Array();
  dataSourceR = new MatTableDataSource<RepuestosOt>();
  dataSourceRA: MatTableDataSource<RepuestosOt>;
  /** Fuente de datos para la tabla de datos */
  dataListS: ServiciosOt[] = new Array();
  dataSourceS = new MatTableDataSource<ServiciosOt>();
  dataSourceSA = new MatTableDataSource<ServiciosOt>();

  dataListT: Trazabilidad[] = new Array();
  dataSourceT = new MatTableDataSource<Trazabilidad>();

  verEditar: Boolean=false;
  verCambiarEstado: Boolean=false;
  subtotalRep: number=0;
  subtotalServ: number=0;

  idTrazabilidad: number;
  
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
      ,'fechaFinGarantia'
      ,'action'
    ];

    displayedColumnsS: string[] = [         
      'servicio'
      ,'cantidad'
      ,'valor'
      ,'aprobado'
      ,'action'
    ];

    displayedColumnsT: string[] = [         
      'fecha'
      //,'usuario'
      ,'descripcion'
      //,'notas'
      , 'action'
    ];

    fechaI:string
    fechaAns:string
    contadorini:boolean=false

    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
	    this.id = this.route.snapshot.params['id'];
	
	    // Consulta los datos necesarios para el formulario
	    this.initForm();
	
	    //Se inicializa el formulario
	    this.createForm();  

      console.log('Ejemplo de prueba ' + this.router.url);

    }
    
  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
      placa: [null],
      creacion: [null],
      usuarioCreacion: [null],
      estado: [null],
      descripcion: [null],
      taller: [null],
      entidad: [null],
      formularioIngreso: [null],
      formularioSalida: [null],
      formularioIngresoId: [null],
      formularioSalidaId: [null],
      cierre: [null],
      notas: [null],
      totalCotizado: [null],
      totalCerrado: [null],
    }, );
  }



  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findOrdenTrabajo();
    
    this.getListaRepuestosOT();
    this.getListaServiciosOT();
    this.getTrazabilidad();
    
  }
 
  /** Consulta la data del componente */
  findOrdenTrabajo() {
    if (this.id) {
      this.ordenTrabajoService.findOrdenTrabajo(this.id).subscribe({
          next: (data: OrdenTrabajo) => {
              this.dataForm.patchValue({
                  ...data,
              });
              this.ordenTrabajo = data;
              this.fechaI=new Date().toString();
              if(data.fechaAnsEstado)
              this.fechaAns=data.fechaAnsEstado.toString();
              this.contadorini=true;
             
              console.log("las fechas a enviar fechaIncial="+ this.fechaI+" fechaANS="+this.fechaAns)
              //console.log('findOrdenTrabajo ', JSON.stringify(data));
          },
          error: (err) => {
              this.getMessageError(`${err.errorDescription}`);
          },
      });
    }
  }

  goBack() {
   this.location.back();
    // this.router.navigate(['/ordentrabajo/ordentrabajo']);
  }

  irEditar(){
    if( this.id !== null && this.id !== undefined ){
      if( this.url !== null && this.url !== undefined && this.url !== '' ){
        this.router.navigate([`${this.url}/edit/${this.id}`]);
      } else {
        this.message(`URL ${this.url} no existe`, 'error')
      }
  
    } else {
      this.message('No se puede mostrar la orden de trabajo no existe id', 'error');
    }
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

  IrDetalleFormularioRutasPorEstadoOT(data){
    let url =  this.router.url;
    
    if( data !== null && data !== undefined ){
      if( url.startsWith('/ordentrabajo/ordentrabajo/') ){
        this.router.navigate([`/ordentrabajo/ordentrabajo/detail_formulario/${data}`]);
      } else if( url.startsWith('/ordentrabajo/ordentrabajonuevas/') ){
        this.router.navigate([`/ordentrabajo/ordentrabajonuevas/detail_formulario/${data}`]);
      } else if( url.startsWith('/ordentrabajo/ordentrabajoasignadas/') ){
        this.router.navigate([`/ordentrabajo/ordentrabajoasignadas/detail_formulario/${data}`]);
      } else if( url.startsWith('/ordentrabajo/ordentrabajodiagnostico/') ){
        this.router.navigate([`/ordentrabajo/ordentrabajodiagnostico/detail_formulario/${data}`]);
      } else if( url.startsWith('/ordentrabajo/ordentrabajopendienteaprobar/') ){
        this.router.navigate([`/ordentrabajo/ordentrabajopendienteaprobar/detail_formulario/${data}`]);
      } else if( url.startsWith('/ordentrabajo/ordentrabajoaprobado/') ){
        this.router.navigate([`/ordentrabajo/ordentrabajoaprobado/detail_formulario/${data}`]);
      } else if( url.startsWith('/ordentrabajo/ordentrabajoproceso/') ){
        this.router.navigate([`/ordentrabajo/ordentrabajoproceso/detail_formulario/${data}`]);
      } else if( url.startsWith('/ordentrabajo/ordentrabajolistaentrega/') ){
        this.router.navigate([`/ordentrabajo/ordentrabajolistaentrega/detail_formulario/${data}`]);
      }


      // switch( url.startsWith ){
      //   case 'CREACION':
      //     this.router.navigate([`/ordentrabajo/ordentrabajonuevas/detail_formulario/${this.id}`]);
      //     break;
      //   case 'ASIGNADA':
      //     this.router.navigate([`/ordentrabajo/ordentrabajoasignadas/detail_formulario/${this.id}`]);
      //     break;
      //   case 'DIAGNOSTICO':
      //     this.router.navigate([`/ordentrabajo/ordentrabajodiagnostico/detail_formulario/${this.id}`]);
      //     break;
      //   case 'PENDIENTE_APROBAR':
      //     this.router.navigate([`/ordentrabajo/ordentrabajopendienteaprobar/detail_formulario/${this.id}`]);
      //     break;
      //   case 'APROBADO':
      //     this.router.navigate([`/ordentrabajo/ordentrabajoaprobado/detail_formulario/${this.id}`]);
      //     break;
      //   case 'EN_PROCESO':
      //     this.router.navigate([`/ordentrabajo/ordentrabajoproceso/detail_formulario/${this.id}`]);
      //     break;
      //   case 'LISTO_PARA_ENTREGA':
      //     this.router.navigate([`/ordentrabajo/ordentrabajolistaentrega/detail_formulario/${this.id}`]);
      //     break;
      //   default:
      //     this.router.navigate([`/ordentrabajo/ordentrabajo/detail_formulario/${this.id}`]);
      //     break;
      // }
      
    } else {
      this.message('No se puede visualizar el detalle de la orden de trabajo', 'error');
    }
  }


  isVisible(permission: string) {
    const user = JSON.parse(localStorage.getItem('listaPermisos'));
    if (user != null && user != undefined) {
      return user.includes(permission);
    }
    return false;
  }

  verTrazabilidad(e: any){
    this.idTrazabilidad = e.otId;
    const dialogRef = this.dialog.open(DialogTrazabilidadDialog,  { 
       data: e, 
       width: '90%', 
       minWidth: '90vw', 
       maxHeight: '95vh' 
      });
     
  }

  
  getRoleCategory() {
    return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
  }

  
  /***************************************************************************************************************
   *                                          METODOS PARA LOS MENSAJES
   **************************************************************************************************************/

  /** Mensaje para los errores */
  getMessageError(message: string) {
    Swal.fire({
      title: message,
      icon: "error",
      timer: environment.timer,
      timerProgressBar: environment.timerProgressBar,
      showCancelButton: environment.showCancelButton,
      showConfirmButton: environment.showConfirmButton
    });
  }

  /** lista de servicios ot */
  getListaServiciosOT() {
    if (this.id) {
      this.ordenTrabajoService.getServiciosOT(this.id).subscribe({
        next: (dataS: ServiciosOt[]) => {
          this.dataListS = dataS;
          let dataSAdd=new Array();
          let dataSe=new Array();

          let subTS = 0;
          for(let i=0;i<dataS.length;i++){
              subTS = subTS + dataS[i].valorIva + dataS[i].valorSinIva;
              console.log('subt Servicios .:::: '+subTS);
              this.subtotalServ = subTS;
              if(dataS[i].adicional){
                dataSAdd.push(dataS[i]);
              }else{
                dataSe.push(dataS[i]);
              }

          }
            //Se inicializa el dataSource
          this.dataSourceS = new MatTableDataSource<ServiciosOt>(dataSe);
          this.dataSourceSA = new MatTableDataSource<ServiciosOt>(dataSAdd);
      },
      error: (err) => {
          this.dataListS = [];
          this.dataSourceS = new MatTableDataSource<ServiciosOt>([]);
          this.getMessageError(`${err.errorDescription}`);
      },
      });
    }
  }

  /** lista de repuestos ot */
  getListaRepuestosOT() {
    if (this.id) {
      this.ordenTrabajoService.getRepuestosOT(this.id).subscribe({
        next: (dataR: RepuestosOt[]) => {
          this.dataListR = dataR;
          let dataRAdd=new Array();
          let dataRe=new Array();

          let subTR = 0;
          for(let i=0;i<dataR.length;i++){
            subTR = subTR + dataR[i].valorSinIva + dataR[i].valorIva;
              console.log(':: subTRepuestos :: '+subTR);
              this.subtotalRep = subTR;
              if(dataR[i].adicional){
                dataRAdd.push(dataR[i]);
              }else{
                dataRe.push(dataR[i]);
              }

          }

          this.dataSourceR = new MatTableDataSource<RepuestosOt>(dataRe);
          this.dataSourceRA = new MatTableDataSource<RepuestosOt>(dataRAdd);
      },
      error: (err) => {
          this.dataListR = [];
          this.dataSourceR = new MatTableDataSource<RepuestosOt>([]);
          this.getMessageError(`${err.errorDescription}`);
      },
      });
    }
  }

  /** Consulta trazabilidad OT */
  getTrazabilidad() {
    if (this.id) {
      this.ordenTrabajoService.getTrazabilidadOt(this.id).subscribe({
        next: (dataT: Trazabilidad[]) => {
          this.dataListT = dataT;
            //Se inicializa el dataSource
          this.dataSourceT = new MatTableDataSource<Trazabilidad>(dataT);
      },
      error: (err) => {
          this.dataListT = [];
          this.dataSourceT = new MatTableDataSource<Trazabilidad>([]);
          this.getMessageError(`${err.errorDescription}`);
      },
      });
    }
  }

  irDetalleFormularioRutasOT(id: number) {
    if( id !== null && id !== undefined ){
      if( this.url !== null && this.url !== undefined && this.url !== '' ){
        //Verifica si la url tiene show y lo quita
        if( this.url.includes('show') ){
          this.url = this.url.substring(0, this.url.indexOf('/show') );
        }

        this.router.navigate([`${this.url}/detail_formulario/${id}`]);
      } else {
        this.message(`URL ${this.url} no existe`, 'error')
      }
  
    } else {
      this.message('No se puede mostrar la orden de trabajo no existe id', 'error');
    }
  }

  findFormularioIngreso() {
    if(this.id) {
      console.log("parametro a enviar al service de OT ..: "+ this.ordenTrabajo.formularioIngresoId);
      this.ordenTrabajoService.findFormularioIngreso(this.ordenTrabajo.formularioIngresoId).subscribe({
        next: (data: FormularioIngreso[]) => {
          // this.IrDetalleFormularioRutasPorEstadoOT(this.ordenTrabajo.formularioIngresoId);
          this.irDetalleFormularioRutasOT(this.ordenTrabajo.formularioIngresoId);
          // this.router.navigate([`/ordentrabajo/ordentrabajo/detail_formulario/${this.ordenTrabajo.formularioIngresoId}`]);
        },
        error: (err) => {
          this.getMessageError(`${err.errorDescription}`);
        },
      });   
    }
  }

  findFormularioSalida() {
    if(this.id) {
      console.log("parametro a enviar al service de OT formularioSalidaId..: "+ this.ordenTrabajo.formularioSalidaId);
      this.ordenTrabajoService.findFormularioSalida(this.ordenTrabajo.formularioSalidaId).subscribe({
        next: (data: FormularioSalida[]) => {
          this.router.navigate([`/ordentrabajo/ordentrabajo/detail_formulario_salida/${this.ordenTrabajo.formularioSalidaId}`]);
        },
        error: (err) => {
          this.getMessageError(`${err.errorDescription}`);
        },
      });   
    }
  }

  printPDF() {
    let body = document.getElementById("pdf");
    let html = document.documentElement
    let height = Math.max(body.scrollHeight, body.offsetHeight
                    )
    let element = document.querySelector('#contentForm')
    let heightCM = height / 36
    let widthCM = (height / 25)/2

 console.log("ALTURA heightCM=="+heightCM+" Otra altura documento= "+height+" widthCM="+widthCM);
    const options={
      filename: 'Detalle Orden de Trabajo_'+this.id+'.pdf',
      margin: 0.5,
      image:{type:'png'},
      html2canvas:{},
      pagebreak: { mode:'avoid-all'},
      jsPDF:{ unit: 'cm', orientation:'portrait', format: [heightCM, widthCM ]}
    };
 
    const content: Element = document.getElementById("pdf");

    html2pdf().from(content).set(options).save();

  }

  showRepuestoOTDialog(e: any) {
    console.log("showRepuestoOTDialog que llega ..: "+ JSON.stringify(e));
    const dialogRef = this.dialog.open(DetailRepuestoOTDialogComponent,  {  data: e, width: '90%', minWidth: '90vw', maxHeight: '95vh' });
               
  }
     showServicioOTDialog(e: any) {
    console.log("showServicioOTDialog que llega ..: "+ JSON.stringify(e));
    const dialogRef = this.dialog.open(DetailServicioOTDialogComponent,  {  data: e, width: '90%', minWidth: '90vw', maxHeight: '95vh' });
               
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

}