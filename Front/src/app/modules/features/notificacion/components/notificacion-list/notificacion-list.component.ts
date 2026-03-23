import { ChangeDetectionStrategy, ChangeDetectorRef, Component, OnInit, ViewChild } from '@angular/core';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { ExportService } from 'app/shared/export-file/export.service';
import {
    DataFilterTypeOptionInterface,
    FilterController,
    FilterTypeOptions,
    SmnetDefaultSelector,
    SmPagination,
} from 'app/shared/lazydatamodel/models/filter.model';
import { LazydatamodelService } from 'app/shared/lazydatamodel/service/lazydatamodel.service';
import {
    DataReponse,
    DataResponseCount,
} from 'app/shared/models/data-response.model';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import {
    Base,
    Logger as logger,
    LoggingLevel,
} from 'app/shared/common/common-service.common';
import { Router } from '@angular/router';
import { UserService } from 'app/core/user/user.service';

import { CambiarEstadoNotificacionParameter, DownloadPdfNotificacion, Notificacion } from '../../models/notificacion.model';
import { NotificacionService } from '../../services/notificacion.service';
import { NotificationsComponent } from 'app/layout/common/notifications/notifications.component';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-notificacion-list',
  templateUrl: './notificacion-list.component.html',
//   changeDetection: ChangeDetectionStrategy.OnPush,
})

export class NotificacionListComponent extends Base implements OnInit {

    /**
   * Constructor de la clase
   */
   constructor(
        public userService: UserService,
        private notificacionService: NotificacionService,
        private router: Router,
        // private _changeDetectorRef: ChangeDetectorRef,
        // private notificationComponent: NotificationsComponent
    ) {
        super();
    }
    
    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
        this.log('ngOnInit del componente ' + this.constructor.name);
        // Inicializa los filtros de configuracion
        this.filtersSetting();

        //Obtiene la cantidad total de registros
        this.totalRecords = String(this.getTotalData());

        //Se consulta la data inicial
        this.search();
      
    }
  
    /************************************************************************************************
    *                               Atributos para el filtro
    *************************************************************************************************/
  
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
    
    /** Titulo del encabezado de la tabla */
    title: string = 'Notificacion';  
    
    /** Indica si aparece o no el botón para crear un registro de la tabla */
    isCAnBeCreated: boolean = false;

    notificationsComponent: NotificationsComponent;
  
  
    /************************************************************************************************
     *                              PROPIEDADES PARA LA TABLA DE LA VISTA
     * ***********************************************************************************************/
    
    /** Hereda componente para realizar ordenamiento de la tabla por campos */
    @ViewChild(MatSort, { static: true }) sort: MatSort;
    
    /** Etiquetas para el dialogo de eliminar un registro */
    labelDialogConfirm: string = 'Aceptar';
    labelDialogCancel: string = 'Cancelar';
    labelTableDelete: string = 'Eliminar';
  
    /** Lista de usuarios segun paginacion */
    dataList: Notificacion[] = new Array();
    
    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<Notificacion>();     
    
    /** Indica el orden de los datos por direccion y por campo */
    sortColumn: { direction: string; active: string } = {
        direction: 'DESC',
        active: 'fecha',
    };   

    /** Cantidad máxima de datos para mostrar el botón para exportar el Excel y PDF */
    maxixumRecordsExport: number = environment.maxixumRecordsExport;

    /** Muestra el botón para exportar Excel y PDF */
    isExportData: boolean = false;
    
    /** Muestra las columnas que tendra la tabla */
        
displayedColumns: string[] = [  
        'asunto',      
         'mensaje'
        // ,'log'
        // ,'usuarioId'
        ,'fecha'
        // ,'entregado'
        // ,'fechaEntregado'
        ,'leido'
        // ,'fechaLeido'
        , 'action'
      ];
   /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/
  
    async exportAsCsv() { 
        this.log('exportAsCsv');
        let totalRecordsExporter: number = Number(this.totalRecords);
        await this.notificacionService.getExportAllCsv(totalRecordsExporter, this.sortColumn, this.getFilterByRole());
    }

    /** Metodo encargado de exportar la data a excel */
    async exportAsExcel() {
        let totalRecordsExporter: number = Number(this.totalRecords);
        
        this.exportToExcel(
            await this.notificacionService.getExportAll(totalRecordsExporter, this.sortColumn, this.getFilterByRole()),
            'Datos de Notificaciones',
        );
    }
  
     /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    async exportAsPdf() {
      let data: Array<DownloadPdfNotificacion> = new Array();
      let totalRecordsExporter: number = Number(this.totalRecords);
      data = await this.notificacionService.getExportAll(totalRecordsExporter, this.sortColumn, this.getFilterByRole());

    //   this.dataList.forEach((element) => {
    //     data.push({
    //      mensaje: element.mensaje
    //     ,usuarioId: element.usuarioId
    //     ,fecha: element.fecha
    //     ,entregado: element.entregado
    //     ,fechaEntregado: element.fechaEntregado
    //     ,leido: element.leido
    //     ,fechaLeido: element.fechaLeido

    //     });
    //   });
      let content = [
            { text: 'TABLA' },
            {
                table: {
                    headerRows: 1,
                    widths: [100, 100, 100, 100, 100, 100, 100, 100],
                    body: this.generateTable( data ),
                },
                layout: {
                    fillColor: function (rowIndex, node, columnIndex) {
                        return rowIndex % 2 === 0 ? '#CCCCCC' : null;
                    },
                },
            },
        ];

        let styles = {
            header: {
                fontSize: 22,
                bold: true,
                background: 'black',
            },
        };
        let pageOrientation =  'landscape' ;

        this.exportToPdf(
            content,
            styles,
            null,
            null,
            'Datos Reportes', 
            pageOrientation
        );
    }      
  
    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable( dataList: Array<DownloadPdfNotificacion> ) {
        let row = [];
  
      row.push([
         'Asunto'
        ,'Contenido'
        ,'Fecha'
        ,'Entregado'
        ,'Fecha Entregado'
        ,'Leido'
        ,'Fecha Leido'
    ]);
    // this.log('generateTable ' + JSON.stringify(dataList));
      for (let i = 0; i < dataList.length; i++) {
        row.push([
         dataList[i].mensaje?.asunto
        ,dataList[i].mensaje?.contenido
        ,dataList[i].fecha
        ,dataList[i].entregado
        ,dataList[i].fechaEntregado
        ,dataList[i].leido
        ,dataList[i].fechaLeido

        ]);
      }
      return row;
    }

    /** Metodo de eliminar un registro */
    delete( notificacion: Notificacion) {
      Swal.fire({
        title: this.labelTableDelete,
        text: `¿Desea eliminar Registro ${notificacion.id}?`,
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
          this.notificacionService.deleteNotificacion(notificacion.id).subscribe({
                    next: (data) => {
                        this.search();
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

    create() {
        this.router.navigate(['/notificacion/notificacion/add']);
    }
    

    changeStateNotification( parameter ) {
        let cambiarEstadoParameter: CambiarEstadoNotificacionParameter = {
            notificationId: parameter.id,
            entregado: null,
            leido: !parameter.leido,
            header: this.userService.getHeader()
        }
        this.notificacionService.cambiarEstadoNotificaciones(cambiarEstadoParameter).subscribe({
            next: (data) => {
                this.search();
                // this.notificationsComponent.countNotificacion();
                // this.notificationsComponent.unreadCount = Number(data);
                

                // this._changeDetectorRef.markForCheck();
                //this.message('Se ha realizado el cambio de estado correctamente!!');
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

    /***************************************************************************************************************
     * METODOS PARA EL FILTRO PARA EL FUNCIONAMIENTO DEL COMPONENTE 
     **************************************************************************************************************/
  
    getUserId() {
        return JSON.parse(localStorage.getItem('authenticatedData')).userId;
    }

    getFilterByRole() {
        let filtersInt = new Array<FilterController>();
        let stringOptions = this.getStringSelector();
        let numberOptions = this.getNumericSelector();

        filtersInt.push(
            new FilterController('Usuario', stringOptions, null, FilterTypeOptions.INPUT, 'usuarioId', false,
                [this.getUserId()], SmnetDefaultSelector.EQUALS)
        );
    
        //Se copia los valores del this.filters al filtersInt
        this.filters.forEach(element => {
            filtersInt.push(element);
        });
        return filtersInt;

    }


     getFilterByRoleCountNotification() {
        let filtersInt = new Array<FilterController>();
        let stringOptions = this.getStringSelector();
        let booleanOptions = this.getBooleanSelector();

        /** Usuario */
        filtersInt.push(
            new FilterController('Usuario', stringOptions, null, FilterTypeOptions.INPUT, 'usuarioId', false,
                [this.getUserId()], SmnetDefaultSelector.EQUALS)
        );

        /**Leido */
        filtersInt.push(
            new FilterController('Leido', booleanOptions, null, FilterTypeOptions.INPUT, 'leido', false, ['false'], SmnetDefaultSelector.EQUALS)
        );
        return filtersInt;

    }

     countNotificacion() {
         console.log('countNotificacion*******');
        let listPageParameter = this.searchData(
            this.getFilterByRole(),
            null,
            this.userService.getHeader(),
            null
        );
        this.notificacionService.countNotificacion(listPageParameter).subscribe({
            next: (data: string) => {
                console.log('countNotificacion******* RESULT' + data);
                // this.notificationsComponent.countNotificacion();

                // this.notificationComponent.unreadCount = Number(data);
                // this.unreadCount = Number(data);

                // this._changeDetectorRef.markForCheck();
            },
            error: (err) => {
                console.log(err);   
            },
        });
     }


    /** METODO ENCARGADO DE BUSCAR, FILTRAR BUSQUEDA AVANZADA  */
    search() {
        let listPageParameter = this.searchData(
            this.getFilterByRole(),
            this.getPagination(
                this.pageIndex,
                this.pageSize,
                this.sortColumn
            ),
            this.userService.getHeader(),
            this.valueFilter
        );

        this.notificacionService.findEntriesNotificacion(listPageParameter).subscribe({
            next: (data: Notificacion[]) => {
                // console.log('data consultada '+ JSON.stringify(data));
                this.dataList = data;
                //Se inicializa el dataSource
                this.dataSource = new MatTableDataSource<Notificacion>(data);
            },
            error: (err) => {
                this.dataList = [];
                this.dataSource = new MatTableDataSource<Notificacion>([]);
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
        this.getTotalData();
    }

    /** Cantidad de datos total */
    getTotalData() {
        let listPageParameter = this.searchData(
            this.getFilterByRole(),
            null,
            this.userService.getHeader(),
            this.valueFilter
        );
        this.notificacionService.countNotificacion(listPageParameter).subscribe({
            next: (data: string) => {
                this.totalRecords = data;
                if ( Number(data) < this.maxixumRecordsExport ) {
                    this.isExportData = true;
                }
            },
            error: (err) => {
                this.totalRecords = '0';
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    /** METODO QUE SE EJECUTA AL CAMBIAR DE PAGINA */
    pageChange($event) {
        this.pageIndex = $event.pageIndex;
        this.pageSize = $event.pageSize;
        this.totalRecords = String(this.getTotalData());
        this.search();
    }

    /** Metodo encargado de ordenar por el campo seleccionado */
    handleSort($event) {
        this.sortColumn = $event;
        this.totalRecords = String(this.getTotalData());
        this.search();
    }

    /** Configuracion inicial para el filtro dinamico */
    statusOptions: Array<DataFilterTypeOptionInterface> = [];
    
 	/** Permite obtener la data del componente hijo al componentes padre del filtro */
    onFilterValue(event) {
        this.valueFilter = event;
    }
    
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:filtros: ***


    filtersSetting(): void {
        let stringOptions = this.getStringSelector();
        let booleanOptions = this.getBooleanSelector();
        let arrayOptions = this.getArraySelector();
        let dateOptions = this.getDateSelector();


        /** Fecha */
        this.filters.push(
            new FilterController('Fecha', dateOptions, null, FilterTypeOptions.CALENDAR, 'fecha', false)
        );

        let leidos = new Array<DataFilterTypeOptionInterface>();
        leidos.push( { message: 'Si', code: '1' } );
        leidos.push( { message: 'No', code: '0' } );

        /**Leido */
        this.filters.push(
            new FilterController('Leido', booleanOptions, null, FilterTypeOptions.INPUT, 'leido', false)
        );

        /** Asunto */
        // this.filters.push(
        //     new FilterController('Asunto', stringOptions, null, FilterTypeOptions.INPUT, 'asunto', false)
        // );



      // this.statusOptions.push({ code: 'true', message: 'Si' });
      // this.statusOptions.push({ code: 'false', message: 'No' });

    //   this.filters = new Array<FilterController>();
       //this.filters.push(new FilterController('Usuario', stringOptions, null, FilterTypeOptions.INPUT, 'usuarioId', false, 'value', ));
      //this.filters.push(new FilterController('Nombre', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.nombre, false));
      // this.filters.push(new FilterController('Rol', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.rol, false));
      // this.filters.push(new FilterController('habilitar', arrayOptions, this.statusOptions, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.habilitar, true));
    }
  
    //TODO
    /** Filtros de la consulta de los selectores */
    QuerySelectorFilter = {
      //email: "email",
      //nombre: "nombre",
      //rol: "rolId",
      //habilitar: "habilitar",
    };

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
