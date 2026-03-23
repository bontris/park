import { Component, Input, OnInit } from '@angular/core';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { ReportePrincipalService } from '../../services/reporte-principal.service';
import { Reportes } from '../../models/reportes.model'
import { Router } from '@angular/router';
import { Entidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { EntidadotService } from 'app/modules/features/entidadot/services/entidadot.service';
import { UserService } from 'app/core/user/user.service';
import { FilterController, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
import { CurrencyPipe } from '@angular/common';

@Component({
    selector: 'app-reporte-entidad',
    templateUrl: './reporte-entidad.component.html',
})
export class ReporteEntidadComponent extends Base implements OnInit {
    dataIndicador: any[]=new Array();
    dataIndicadorPresupuesto: any[]=new Array();
    dataAbiertoTaller: any[]=new Array();
    dataAbiertoMes: any[]=new Array();
    dataPresuEntidad:any[]=new Array();
    view: any[] = [250, 350];

    colorScheme = {
        domain: [
            '#40BFB4',
            '#009CD7',
            '#014976',
            '#9CB92D',
            '#CB1802',
            '#CB3F02',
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

    /** Lista de usuarios segun paginacion */
    entidadList: Entidadot[] = new Array();


    parametrosI={
        'tipoDatos':'INDICADORES_ENTIDAD',

        'entidadId':this.getEntidadIdEnCoreOt()
      }

    parametrosT={
        'tipoDatos':'ABIERTOS_POR_TALLER_ENTIDAD',

        'entidadId':this.getEntidadIdEnCoreOt()
      }

    parametrosPE={
        'tipoDatos':'PRESUPUESTO_POR_ENTIDADID',

        'entidadId':this.getEntidadIdEnCoreOt()
      }

    parametrosOTmes={
        'tipoDatos':'ABIERTOS_POR_MES_ENTIDAD',
        'fechaInicio':'2022-01-01',
        'fechaFin':new Date(new Date().setDate(30)),
        'entidadId':this.getEntidadIdEnCoreOt(),
      }
    roleUser=JSON.parse(localStorage.getItem('authenticatedData')).roleCategory

    constructor(private reporte: ReportePrincipalService,
        private reporteService:ReportePrincipalService,
        private router: Router,
        private userService: UserService,
        private entidadOtService: EntidadotService,
        private currencyPipe:CurrencyPipe) {
        super();
    }

    seleccionEntidad!: boolean;

    ngOnInit(): void {

        this.seleccionEntidad = false;

        this.search();
        this.getEntidadIdEnCoreOt()
        this.getReporteIndicadores(this.parametrosI);
        this.getReporteAbiertoxTaller(this.parametrosT);
        this.getReporteAbiertoxMes(this.parametrosOTmes);
        this.getReportePresupuestoxEntidad(this.parametrosPE);

    }

    // onResize(event) {
    //     this.view = [event.target.innerWidth / 1.35, 400];
    // }

    search() {
            this.entidadOtService.findAllEntidad().subscribe({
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

    getReporteAbiertoxMes(parametrosOTmes) {

        console.log ("Entra a los reportes principal GRAFICO ! BARRAS ABIERTOS_POR_MES :: ");
       /* let parametros={
          'tipoDatos':'ABIERTOS_POR_MES_ENTIDAD',
          'fechaInicio':'2022-01-01',
          'fechaFin':new Date(new Date().setDate(30)),
          'entidadId':JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreOT
        }*/

        this.reporteService.reportePrincipal(parametrosOTmes).subscribe({
            next: (dataReporte: any ) => {
              this.datosGrafica(dataReporte,'abiertosPorMes')
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            }
          });


    }

    getReporteAbiertoxTaller(parametrosT) {

          console.log ("Entra a los reportes principal GRAFICO ! BARRAS ABIERTOS_POR_TALLER_ENTIDAD :: ");
         /* let parametros={
              'tipoDatos':'ABIERTOS_POR_TALLER_ENTIDAD',
              'fechaInicio':null,
              'fechaFin':null,
              'entidadId':JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreOT
            }*/

          this.reporteService.reportePrincipal(parametrosT).subscribe({
              next: (dataReporte: any ) => {
                this.datosGrafica(dataReporte,'abiertosPorTaller')
              },
              error: (err) => {
                  this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                  this.message(`${err.errorDescription}`, 'error');
              }
            });

      }
      getReportePresupuestoxEntidad(parametros) {

        console.log ("Entra a los reportes principal GRAFICO ! BARRAS :: ID");

        this.reporteService.reportePrincipal(parametros).subscribe({
            next: (dataReporte: any ) => {
              this.datosGrafica(dataReporte,'presupuestoEntidadId')
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            }
          });

    }

      getReporteIndicadores(parametrosI) {

          console.log ("Entra a los reportes principal INDICADORES_ENTIDAD :: ");
         /* let parametros={
              'tipoDatos':'INDICADORES_ENTIDAD',
              'fechaInicio':'2022-01-01',
              'fechaFin':new Date(new Date().setDate(30)),
              'entidadId':JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreOT
            }*/

            console.log ("data respuesta JSON -- valor:: "+JSON.stringify(this.alarmas));
          this.reporteService.reportePrincipal(parametrosI).subscribe({
              next: (dataReporte: any ) => {
              console.log ("data respuesta dataReporte11:: "+JSON.stringify(dataReporte));

              this.datosDash=dataReporte;
              let entry=this.datosDash.data.values;
              let xxx:any[]=new Array();
              let yyy:any[]=new Array();
              const keyPresupuesto = ['VALOR_PRESUPUESTO', 'VALOR_CERRADO', 'VALOR_RESERVADO', 'VALOR DISPONIBLE'];
                  for (var key in entry) {
                    if(!keyPresupuesto.includes(key)){
                        let nombre=key;
                        let valor=entry[key];
                        this.datosReporte={
                            'name':nombre,
                            'value':valor
                        }

                        xxx.push(this.datosReporte);
                    } else{
                        let nombre=key;
                        let valor=entry[key];
                        if(valor==null){
                            valor="N/A"
                        }else{
                            valor=this.currencyPipe.transform(entry[key],'USD',true,'1.0-0')

                        }
                        this.datosReporte={

                            'name':nombre,
                            'value':valor
                        }
                        console.log("datosReporte:"+JSON.stringify(this.datosReporte))
                        yyy.push(this.datosReporte);

                    }
                }
                  this.alarmas=this.getReporteAlarmas(xxx);
                  this.dataIndicadorPresupuesto=yyy;
              },
              error: (err) => {
                  this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                  this.message(`${err.errorDescription}`, 'error');
              }
            });



      }
      getReporteAlarmas(dataind): any  {
        console.log ("Entra a los reportes principal TOTAL_ALARMA_ENTIDAD :: ");
           let parametros={
               'tipoDatos':'TOTAL_ALARMA_ENTIDAD',
               'fechaInicio':null,
               'fechaFin':null,
               'entidadId':JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreOT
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

   // this.xAxisLabel=dataReporte.data.chartData.chartTitle;
    let entry;
    if (clase==='abiertosPorTaller'){
         entry=dataReporte.data.chartData.chartMultiMap.abiertosPorTaller;
    }else
    if(clase==='abiertosPorMes'){
         entry=dataReporte.data.chartData.chartMultiMap.abiertosPorMes;
    }else
    if(clase==='presupuestoEntidadId'){
         entry=dataReporte.data.chartData.chartMultiMap.presupuestoEntidadId;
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
   if(clase==='presupuestoEntidadId'){

        this.dataPresuEntidad=datosBarra;
   }else{
       console.log("Error no se puede graficar los datos")
   }


}
getEntidadIdEnCoreOt() {
    let entidadot= JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreOT;
    console.log("entidadot::getEntidadIdEnCoreOt:: "+JSON.stringify(entidadot));
    return JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreOT;
}

SeleccionEntidad(e){
    this.seleccionEntidad = true;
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

    this.parametrosPE={
        'tipoDatos':'PRESUPUESTO_POR_ENTIDADID',

        'entidadId':e.value.id
      }
       this.getReporteIndicadores(this.parametrosI);
       this.getReporteAbiertoxTaller(this.parametrosT);
       this.getReporteAbiertoxMes(this.parametrosOTmes);
       this.getReportePresupuestoxEntidad(this.parametrosPE);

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
