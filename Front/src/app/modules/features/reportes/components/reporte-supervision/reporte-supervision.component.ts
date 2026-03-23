import { Component, Input, OnInit } from '@angular/core';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { ReportePrincipalService } from '../../services/reporte-principal.service';
import { Reportes } from '../../models/reportes.model'
import { EntidadotService } from 'app/modules/features/entidadot/services/entidadot.service';
import { UserService } from 'app/core/user/user.service';
import { Router } from '@angular/router';
import { Entidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { FilterController, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';

@Component({
    selector: 'app-reporte-supervision',
    templateUrl: './reporte-supervision.component.html',
})
export class ReporteSupervisionComponent extends Base implements OnInit {
    dataIndicador: any[]=new Array();
    dataAbiertoTaller: any[]=new Array();
    dataAbiertoMes: any[]=new Array();
    dataPresuEntidad:any[]=new Array();
    dataPresuTaller:any[]=new Array();
    dataPresuContrato:any[]=new Array();
    view: any[] = [250, 350];

    colorScheme = {
        domain: [
            '#40BFB4',
            '#009CD7',
            '#014976',
            '#9CB92D',
            '#637724',
            '#EE202E',
        ],
    };
    colorScheme2 = {
        domain: [
            '#00FF60',
            '#FFFF00',
            '#FF0C00',
            
        ],
    };
    cardColor: string = '#111827';

    // options
    showXAxis: boolean = true;
    showYAxis: boolean = true;
    gradient: boolean = true;
    showLegend: boolean = true;
    showXAxisLabel: boolean = true;
    xAxisLabel: string = '';
    xAxisLabelPatio: string = '';
    showYAxisLabel: boolean = true;
    yAxisLabel: string = 'Cantidad';
    legendTitle: string = 'Series';
    tipoDatos: string;
    datosReporte: Reportes;    
    datosDash: any;
    fechaInicio: string;
    fechaFin: string;
    alarmas:any

    parametrosI={
        'tipoDatos':'INDICADORES',
        
        'entidadId':null
      }

    parametrosT={
        'tipoDatos':'ABIERTOS_POR_TALLER',
        
        'entidadId':null
      }

    parametrosPT={
        'tipoDatos':'PRESUPUESTO_POR_TALLER',
        
        'entidadId':null
      }

    parametrosPE={
        'tipoDatos':'PRESUPUESTO_POR_ENTIDAD',
        
        'entidadId':null
      }

    parametrosC={
        'tipoDatos':'PRESUPUESTO_POR_CONTRATO',
        
        'entidadId':null
      }

    parametrosOTmes={
        'tipoDatos':'ABIERTOS_POR_MES',
        'fechaInicio':'2022-01-01',
        'fechaFin':new Date(new Date().setDate(30)),
        'entidadId':null
      }
     /** Lista de usuarios segun paginacion */
    entidadList: Entidadot[] = new Array();
    /** Contendra la configuracion de los campos por los que se van a realizar la busqueda avanzada */
    filters = new Array<FilterController>();
  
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

    constructor(private reporte: ReportePrincipalService,
        private reporteService:ReportePrincipalService,
        private entidadOtService:EntidadotService,
        public userService: UserService,
        private router: Router) {
        super();
    }

    ngOnInit(): void {
        this.search();
        this.getReporteIndicadores(this.parametrosI);
        this.getReporteAbiertoxTaller(this.parametrosT);
        this.getReporteAbiertoxMes(this.parametrosOTmes);
        this.getReportePresupuestoxEntidad(this.parametrosPE);
        this.getReportePresupuestoxTaller(this.parametrosPT);
        this.getReportePresupuestoxContratao(this.parametrosC);
    }

    search() {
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

        this.entidadOtService.findEntriesEntidad(listPageParameter).subscribe({
            next: (data: Entidadot[]) => {
                // console.log('data consultada '+ JSON.stringify(data));
                this.entidadList = data;
               
            },
            error: (err) => {
                this.entidadList = [];                
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
       
    } 

    getReporteAbiertoxMes(parametros) {
    
        console.log ("Entra a los reportes principal GRAFICO ! BARRAS ABIERTOS_POR_MES :: ");
             
        this.reporteService.reportePrincipal(parametros).subscribe({
            next: (dataReporte: any ) => {
              this.datosGrafica(dataReporte,'abiertosPorMes')
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            }
          });
  
  
    }
  
    getReporteAbiertoxTaller(parametros) {
      
          console.log ("Entra a los reportes principal GRAFICO ! BARRAS :: ");
         
          this.reporteService.reportePrincipal(parametros).subscribe({
              next: (dataReporte: any ) => {
                this.datosGrafica(dataReporte,'abiertosPorTaller')
              },
              error: (err) => {
                  this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                  this.message(`${err.errorDescription}`, 'error');
              }
            });
  
      }

     
      getReportePresupuestoxTaller(parametros) {
      
        console.log ("Entra a los reportes principal GRAFICO ! BARRAS ::presupuestoTaller ");
       
        this.reporteService.reportePrincipal(parametros).subscribe({
            next: (dataReporte: any ) => {
                //console.log("presupuestoTaller dataReporte",dataReporte)
              this.datosGrafica(dataReporte,'presupuestoTaller')
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            }
          });

    }

    getReportePresupuestoxContratao(parametros) {
      
        console.log ("Entra a los reportes principal GRAFICO ! BARRAS ::presupuestoContrato ");
       
        this.reporteService.reportePrincipal(parametros).subscribe({
            next: (dataReporte: any ) => {
                //console.log("presupuestoTaller dataReporte",dataReporte)
              this.datosGrafica(dataReporte,'presupuestoContrato')
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            }
          });

    }


    getReportePresupuestoxEntidad(parametros) {
      
        console.log ("Entra a los reportes principal GRAFICO ! BARRAS :: ");
       
        this.reporteService.reportePrincipal(parametros).subscribe({
            next: (dataReporte: any ) => {
              this.datosGrafica(dataReporte,'presupuestoEntidad')
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            }
          });

    }
  
      getReporteIndicadores(parametros) {
    
          console.log ("Entra a los reportes principal INDICADORES :: ");
          
          this.reporteService.reportePrincipal(parametros).subscribe({
              next: (dataReporte: any ) => {
            console.log ("data respuesta:: "+JSON.stringify(dataReporte));
              
              this.datosDash=dataReporte;
              let entry=this.datosDash.data.values;
              let xxx:any[]=new Array();
                  for (var key in entry) {
                  
                  let nombre=key;
                  let valor=entry[key];
                  this.datosReporte={
                      
                      'name':nombre,
                      'value':valor
                  }
                 
                  xxx.push(this.datosReporte);
                  }
                  
                  this.alarmas=this.getReporteAlarmas(xxx)
                 
              },
              error: (err) => {
                  this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                  this.message(`${err.errorDescription}`, 'error');
              }
            });
           
  
            
      }
      getReporteAlarmas(dataind): any  {
        console.log ("Entra a los reportes principal Alarmas :: ");
           let parametros={
               'tipoDatos':'TOTAL_ALARMA',
               'fechaInicio':null,
               'fechaFin':null
             }
          
           this.reporteService.reportePrincipal(parametros).subscribe({
               next: (dataReporteAlarma: any ) => {
               
               console.log ("data respuesta alarma:: "+JSON.stringify(dataReporteAlarma));
               
               this.datosDash=dataReporteAlarma;
               let entry=this.datosDash.data.values;

               if(JSON.stringify(entry)!== '{}'){
               let alarma:any;
                   for (var key in entry) {
                   console.log("Nombre de la KEY:: "+key);
                   console.log("VALUE de la KEY:: "+entry[key]);
                   let nombre=key;
                   let valor=entry[key];
                   this.datosReporte={
                       
                       'name':'OT con Alarma',
                       'value':valor
                   }
                  
                   }
                   alarma= this.datosReporte;
                   this.dataIndicador=dataind;
                   this.dataIndicador.push(alarma)
                   console.log ("data respuesta JSON alarma --:: "+JSON.stringify(this.dataIndicador));
               }else{
                this.datosReporte={
                       
                    'name':'OT con Alarma',
                    'value':0
                }
                let alarma:any;
                console.log ("No hay OT con ALARMAS");
                alarma= this.datosReporte;
                this.dataIndicador=dataind;
                this.dataIndicador.push(alarma)
                }                  
               },
               error: (err) => {
                   this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                   this.message(`${err.errorDescription}`, 'error');
               }
             });
      
       }
/** funcion para normalizar datos de graficos de barras */
datosGrafica(dataReporte,clase): any  {

    //this.xAxisLabel=dataReporte.data.chartData.chartTitle;
    let entry;
    if (clase==='abiertosPorTaller'){
         entry=dataReporte.data.chartData.chartMultiMap.abiertosPorTaller;
    }else 
    if(clase==='abiertosPorMes'){ 
         entry=dataReporte.data.chartData.chartMultiMap.abiertosPorMes;
    }else 
    if(clase==='presupuestoEntidad'){ 
         entry=dataReporte.data.chartData.chartMultiMap.presupuestoEntidad;
    }else 
    if(clase==='presupuestoTaller'){ 
         entry=dataReporte.data.chartData.chartMultiMap.presupuestoTaller;
    }else 
    if(clase==='presupuestoContrato'){ 
         entry=dataReporte.data.chartData.chartMultiMap.presupuestoContrato;
    }else{ 
        console.log("Error no se encuentra el tipo de clase para la grafica de barras")
    }
    let datosBarra:any[]=new Array();
    let seriesx:any[]=new Array();
     for (var key in entry) {
        let nombre=key;
        let valor=entry[key];
        if (nombre==='xItems'){
            valor.forEach(element => {
                seriesx.push(element);
                
             });
             if (clase==='abiertosPorMes'){
                let seriesxmes:any[]=new Array(); 
                seriesx.forEach(element =>{
                    let mes = new Intl.DateTimeFormat('es-ES', { month: 'long'}).format(new Date(element));
                    seriesxmes.push(mes);
                   
                });
                seriesx=seriesxmes;                   
            }
          }else if(nombre==='yItems') {
            if (clase==='abiertosPorMes'){
                for (var yname in valor) {
                    let ejex=new Array();
                    let ejey=new Array();
                    let yyy=new Array();
                    ejex.push(yname);
                    valor[yname].forEach(element =>{
                        ejey.push(element);
                    });
                    for (var i=0; i<seriesx.length;i++){
                    this.datosReporte={
                        'name':seriesx[i],
                         'series': [
                         {  
                            'name':yname,
                            'value':ejey[i] 
                         }
                        ]
                       }
                       datosBarra.push(this.datosReporte);
                    }
                      
                    }
                    console.log(" ARREGLO BARRA POR TIEMPO::: "+JSON.stringify(datosBarra))
            }
            else{  
            for (var yname in valor) {
                let ejex=new Array();
                let ejey=new Array();
                let yyy=new Array();
                ejex.push(yname);
                valor[yname].forEach(element =>{
                    ejey.push(element);
                });
               
                for (var i=0; i<seriesx.length;i++){
                  let serieTotal ={ 
                        'name':seriesx[i],
                        'value':ejey[i]
                    }
                    yyy.push(serieTotal);
                    
                }
                this.datosReporte={
                    'name':yname,
                     series:yyy
                   }

                   datosBarra.push(this.datosReporte);
                }
            }
        }
            
        else{

            console.log("Error no se identifica etiqueta de eje");
        }
    }
    if (clase==='abiertosPorTaller'){
        
        this.dataAbiertoTaller=datosBarra;
   }else 
   if(clase==='abiertosPorMes'){ 
       
        this.dataAbiertoMes=datosBarra;
   }else 
   if(clase==='presupuestoEntidad'){ 
       
        this.dataPresuEntidad=datosBarra;
   }else 
   if(clase==='presupuestoTaller'){ 
       
        this.dataPresuTaller=datosBarra;
   }else 
   if(clase==='presupuestoContrato'){ 
       
        this.dataPresuContrato=datosBarra;
   }else{ 
       console.log("Error no se puede graficar los datos")
   }
    

}

SeleccionEntidad(e){

    console.log("recibe de la seleccion: "+JSON.stringify(e.value))
    this.parametrosI={
            'tipoDatos':'INDICADORES_ENTIDAD',
            'entidadId': e.value.id
      }
      this.parametrosT={
        'tipoDatos':'ABIERTOS_POR_TALLER_ENTIDAD',
        'entidadId': e.value.id
    }
    this.parametrosOTmes={
        'tipoDatos':'ABIERTOS_POR_MES_ENTIDAD',
        'fechaInicio':'2022-01-01',
        'fechaFin':new Date(new Date().setDate(30)),
        'entidadId': e.value.id
    }
       this.getReporteIndicadores(this.parametrosI);
       this.getReporteAbiertoxTaller(this.parametrosT);
       this.getReporteAbiertoxMes(this.parametrosOTmes);
    
    }
/** seleccion de cada tarjeta lleva al link de la vista del estado de la ot */
onSelectCard(event) {
console.log(event);

switch(event.name) { 
    case "CREACION": { 
        this.router.navigate(['/ordentrabajo/ordentrabajonuevas']);
       break; 
    } 
    case "ASIGNADA": { 
        this.router.navigate(['/ordentrabajo/ordentrabajoasignadas']);
       break; 
    } 
    case "DIAGNOSTICO": { 
        this.router.navigate(['/ordentrabajo/ordentrabajodiagnostico']);
        break; 
     }
     case "PENDIENTE_APROBAR": { 
        this.router.navigate(['/ordentrabajo/ordentrabajopendienteaprobar']);
        break; 
     }
     case "APROBADO": { 
        this.router.navigate(['/ordentrabajo/ordentrabajoaprobado']);
        break; 
     }
     case "EN_PROCESO": { 
        this.router.navigate(['/ordentrabajo/ordentrabajoproceso']);
        break; 
     }
     case "LISTO_PARA_ENTREGA": { 
        this.router.navigate(['/ordentrabajo/ordentrabajolistaentrega']); 
        break; 
     }
     case "CERRADA": { 
        //statements; 
        break; 
     }
     case "CANCELADA": { 
        //statements; 
        break; 
     }
    default: { 
       //statements; 
       break; 
    } 
 } 


}

}
