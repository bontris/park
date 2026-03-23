import { Component, OnInit, ViewChild } from '@angular/core';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import {
    DataFilterTypeOptionInterface,
    FilterController,
    FilterTypeOptions,
    SmnetDefaultSelector,
    SmPagination,
} from 'app/shared/lazydatamodel/models/filter.model';
import {
    Base,
    LoggingLevel,
} from 'app/shared/common/common-service.common';
import { Router } from '@angular/router';
import { UserService } from 'app/core/user/user.service';

import { MatDialog } from '@angular/material/dialog';
import { TallerService } from 'app/modules/features/taller/services/taller.service';
import { Taller } from 'app/modules/features/taller/models/taller.model';
import { ClaseVehiculo } from 'app/modules/features/tipovehiculo/models/tipovehiculo.model';
import { OrdenTrabajoService } from 'app/modules/features/ordentrabajo/services/ordentrabajo.service';
import {
    DownloadPdfOrdenTrabajo,
    EstadoOt,
    OrdenTrabajo,
} from 'app/modules/features/ordentrabajo/models/ordentrabajo.model';
import { CookieService } from 'ngx-cookie-service';
import { Entidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { PresupuestoService } from 'app/modules/features/presupuesto/services/presupuesto.service';


@Component({
    selector: 'app-ordentrabajo-report',
    templateUrl: './ordentrabajo-report.component.html',
})
export class OrdenTrabajoReportComponent extends Base implements OnInit {
    /**
     * Constructor de la clase
     */
    constructor(
        public userService: UserService,
        private ordenTrabajoService: OrdenTrabajoService,
        private router: Router,
        public dialog: MatDialog,
        private tallerService: TallerService,
        private cookieService: CookieService,
        private presupuestoService: PresupuestoService,

    ) {
        super();
    }

    /** Objeto para guardar el ENUM EstadoOt del campoestado. Se utiliza para mostrar etiqueta de ENUM */
    estadoOtEnum = EstadoOt;

    /** Lista de estados a filtrar */
    estadosList: DataFilterTypeOptionInterface[] = [];

    /** Lista de talleres a filtrar */
    tallerFilterList: DataFilterTypeOptionInterface[] = [];

    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
        this.log('ngOnInit del componente ' + this.constructor.name);

        // Inicializa los filtros de configuracion
        this.filtersSetting();

        //Obtiene la cantidad total de registros
        this.totalRecords = String(this.getTotalData());

        //** Inicia los cookies */
        this.cookieServiceIni();

        //Se consulta la data inicial
        this.search();

        for (let item in EstadoOt) {
            this.estadosList.push({
                code: item,
                message: item.replace(/_/g, ' '),
            });
        }

        for (let item in ClaseVehiculo) {
            this.claseVehiculoList.push({
                code: item,
                message: item.replace(/_/g, ' '),
            });
        }

        // console.log('DATA ESTADO -> ' + JSON.stringify(this.estadosList));
        if (this.getRoleCategory() === 'ADMINISTRADOR') {
            this.findAllTaller();
        }

        if (this.getRoleCategory() != 'ENTIDAD') {
            this.findAllEntidad();
        }
        
    }

    /**
     * Datos almacenados en el localStorage
     * */

    getRoleCategory() {
        return JSON.parse(localStorage.getItem('authenticatedData'))
            .roleCategory;
    }

    getUserId() {
        return JSON.parse(localStorage.getItem('authenticatedData')).userId;
    }

    getEntidadIdEnCoreOt() {
        return JSON.parse(localStorage.getItem('authenticatedData'))
            .entidadIdEnCoreOT;
    }

    getTallerIdEnCoreOT() {
        return JSON.parse(localStorage.getItem('authenticatedData'))
            .tallerIdEnCoreOT;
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
    title: string = 'Histórico Órdenes de Trabajo';

    /** Indica si aparece o no el botón para crear un registro de la tabla */
    isCAnBeCreated: boolean = false;

    /** Lista de talleres */
    tallerList: Taller[] = [];

    entidadList: Entidadot[];
    entidadFilterList: DataFilterTypeOptionInterface[] = [];

    /** Lista de clase de vehiculos */
    claseVehiculoList: DataFilterTypeOptionInterface[] = [];

    /** Muestra el botón para exportar Excel y PDF */
    isExportData: boolean = true;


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
    dataList: OrdenTrabajo[] = new Array();

    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<OrdenTrabajo>();

    /** Indica el orden de los datos por direccion y por campo */
    sortColumn: { direction: string; active: string } = {
        direction: 'DESC',
        active: 'id',
    };

    /** Muestra las columnas que tendra la tabla */

    displayedColumns: string[] = [
        'id',
        'placa',
        'creacion',
        'estado',
        'taller',
        'entidad',
        'marca',
        'claseVehiculo',
        'action',
    ];
    /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/

    /** Metodo encargado de exportar la data a excel */
    async exportAsExcel() {
        let totalRecordsExporter: number = Number(this.totalRecords);

        this.exportToExcel(
            await this.ordenTrabajoService.getExportAll(totalRecordsExporter, this.sortColumn, this.getFilterByRole()),
            'Datos de Orden Trabajo Historico'
        );
    }

     /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    async exportAsPdf() {
      let data: Array<DownloadPdfOrdenTrabajo> = new Array();
      let totalRecordsExporter: number = Number(this.totalRecords);
      data = await this.ordenTrabajoService.getExportAll(totalRecordsExporter, this.sortColumn, this.getFilterByRole());

    
      let content = [
            { text: 'Orden Trabajo Historico' },
            {
                table: {
                    headerRows: 1,
                    widths: [100, 100, 100, 100, 100],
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
                background: 'red',
            },
        };

        this.exportToPdf(
            content,
            styles,
            null,
            null,
            'Datos Orden Trabajo Historico'
        );
    }

    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable( dataList: Array<DownloadPdfOrdenTrabajo> ) {
        let row = [];

      row.push([
         'Placa'
        ,'Entidad'
        ,'Creacion'
        ,'Estado'
        ,'Taller'
    ]);
      for (let i = 0; i < dataList.length; i++) {
        row.push([
         dataList[i].placa
        ,dataList[i].entidad?.nombre == null ? '' : dataList[i].entidad?.nombre
        ,dataList[i].creacion
        ,dataList[i].estado
        ,dataList[i].taller?.nombre == null ? '' : dataList[i].taller?.nombre

        ]);
      }
      return row;
    }

    
    findAllTaller() {
        this.tallerService.findAllTaller().subscribe({
            next: (data: Taller[]) => {
                // console.log('findAllTaller ', JSON.stringify(data));
                this.tallerList = data;

                for (let item of this.tallerList) {
                    this.tallerFilterList.push({
                        code: item.id.toString(),
                        message: item.nombre,
                    });
                }
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    findTaller(id: number) {
        if (id) {
            this.tallerService.findTaller(id).subscribe({
                next: (data: Taller) => {
                    // console.log('findTaller ', JSON.stringify(data));
                    this.tallerFilterList.push({
                        code: data.id.toString(),
                        message: data.nombre,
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
        }
    }

    //entidad busqueda
    findAllEntidad() {
        this.presupuestoService.findAllEntidad().subscribe({
            next: (data: Entidadot[]) => {
               this.entidadList = data;
                console.log('lista entidad : '+JSON.stringify(this.entidadList));
                for (let item of this.entidadList) {
                    this.entidadFilterList.push({
                        code: item.id.toString(),
                        message: item.nombre,
                    });
                }
            },
            error: (err) => {
                this.entidadList = [];
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });

    }


    create() {
        this.router.navigate(['/ordentrabajo/ordentrabajo/add']);
    }

    
    onProcesoOrdenTrabajo(id: number) {
        console.log('onProcesoOrdenTrabajo ' + id);
        this.router.navigate([`/ordentrabajo/ordentrabajo/proceso/${id}`]);
    }

    onActualizarOrdenTrabajo(id: number) {
        console.log('onActualizarOrdenTrabajo ' + id);
        this.router.navigate([`/ordentrabajo/ordentrabajo/actualizarot/${id}`]);
    }

    /***************************************************************************************************************
     * METODOS PARA EL FILTRO PARA EL FUNCIONAMIENTO DEL COMPONENTE
     **************************************************************************************************************/

    getFilterByRole() {
        let filtersInt = new Array<FilterController>();
        let arrayOptions = this.getArraySelector();

        //Se consulta todos los talleres (este es para los filtros)
        if (this.getRoleCategory() === 'TALLER') {
            // this.findTaller(this.getTallerIdEnCoreOT());
            filtersInt.push(
                new FilterController(
                    'Taller',
                    arrayOptions,
                    this.tallerFilterList,
                    FilterTypeOptions.MULTIPLESELECT,
                    'tallerId',
                    false,
                    [this.getTallerIdEnCoreOT()],
                    SmnetDefaultSelector.EQUALS
                )
            );
        } else if (this.getRoleCategory() === 'ENTIDAD') {
            filtersInt.push(
                new FilterController(
                    'Entidad',
                    arrayOptions,
                    null,
                    FilterTypeOptions.MULTIPLESELECT,
                    'entidadId',
                    false,
                    [this.getEntidadIdEnCoreOt()],
                    SmnetDefaultSelector.EQUALS
                )
            );
        }

        //Se copia los valores del this.filters al filtersInt
        this.filters.forEach((element) => {
            filtersInt.push(element);
        });
        console.log('search filtersInt ', JSON.stringify(filtersInt));
        return filtersInt;
    }

    /** METODO ENCARGADO DE BUSCAR, FILTRAR BUSQUEDA AVANZADA  */
    search(searchButton:boolean = false) {
        this.setCookies(searchButton);
        let listPageParameter = this.searchData(
            this.getFilterByRole(),
            this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
            this.userService.getHeader(),
            this.valueFilter
        );
        console.log(
            'search listPageParameter ',
            JSON.stringify(listPageParameter)
        );
        this.ordenTrabajoService
            .findEntriesOrdenTrabajo(listPageParameter)
            .subscribe({
                next: (data: OrdenTrabajo[]) => {
                     console.log('data consultada '+ JSON.stringify(data));
                    this.dataList = data;
                    //Se inicializa el dataSource
                    this.dataSource = new MatTableDataSource<OrdenTrabajo>(
                        data
                    );
                },
                error: (err) => {
                    this.dataList = [];
                    this.dataSource = new MatTableDataSource<OrdenTrabajo>([]);
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
        this.getTotalData();
        this.setCookies(searchButton);
    }

    /** Cantidad de datos total */
    getTotalData() {
        let listPageParameter = this.searchData(
            this.getFilterByRole(),
            null,
            this.userService.getHeader(),
            this.valueFilter
        );
        this.ordenTrabajoService
            .countOrdenTrabajo(listPageParameter)
            .subscribe({
                next: (data: string) => {
                    this.totalRecords = data;
                },
                error: (err) => {
                    this.totalRecords = '0';
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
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
        let inputOptions = this.getInputSelector();
        let stringOptions = this.getStringSelector();
        let arrayOptions = this.getArraySelector();
        let dateOptions = this.getDateSelector();
        this.filters = new Array<FilterController>();

        this.filters.push(
            new FilterController(
                'Placa',
                inputOptions,
                null,
                FilterTypeOptions.INPUT,
                'placa',
                false
            )
        );

        this.filters.push(
            new FilterController(
                'Estado',
                arrayOptions,
                this.estadosList,
                FilterTypeOptions.MULTIPLESELECT,
                'estado',
                false
            )
        );

        this.filters.push(
            new FilterController(
                'Fecha Creación',
                dateOptions,
                null,
                FilterTypeOptions.CALENDAR,
                'creacion',
                false
            )
        );

        this.filters.push(
            new FilterController(
                'Fecha Cierre',
                dateOptions,
                null,
                FilterTypeOptions.CALENDAR,
                'cierre',
                false
            )
        );

        this.filters.push(
            new FilterController(
                'Marca',
                stringOptions,
                null,
                FilterTypeOptions.INPUT,
                'marca',
                false
            )
        );

        this.filters.push(
            new FilterController(
                'Nombre',
                stringOptions,
                null,
                FilterTypeOptions.INPUT,
                'nombre',
                false
            )
        );

        this.filters.push(
            new FilterController(
                'Clase Vehiculo',
                stringOptions,
                this.claseVehiculoList,
                FilterTypeOptions.INPUT,
                'claseVehiculo',
                false
            )
        );

        if (this.getRoleCategory() === 'ADMINISTRADOR') {
            this.filters.push(
                new FilterController(
                    'Taller',
                    arrayOptions,
                    this.tallerFilterList,
                    FilterTypeOptions.MULTIPLESELECT,
                    'tallerId',
                    false
                )
            );
        }

        if (this.getRoleCategory() != 'ENTIDAD') {
            this.filters.push(
                new FilterController(
                    'Organismo',
                    arrayOptions,
                    this.entidadFilterList,
                    FilterTypeOptions.MULTIPLESELECT,
                    'entidadId',
                    false
                )
            );
        }
        
    }

    /** Permite inicializar las cookies */
    cookieServiceIni() {
        console.log('cookieServiceIni ')
        let cookie_pageIndex=this.cookieService.get('othistorico_pageIndex'); 
        let cookie_pageSize=this.cookieService.get('othistorico_pageSize'); 
        let cookie_totalRecords=this.cookieService.get('othistorico_totalRecords'); 
        let cookie_valueFilter=this.cookieService.get('othistorico_valueFilter'); 

        
        if(cookie_pageIndex!== '' && cookie_pageSize!== '' && cookie_totalRecords!== '' && cookie_valueFilter!== ''){
            console.log('cookieServiceIni---ya existe el cookie');
            this.pageIndex=this.cookieService.get('othistorico_pageIndex');
            this.pageSize=this.cookieService.get('othistorico_pageSize'); 
            this.totalRecords=this.cookieService.get('othistorico_totalRecords');
            if(this.cookieService.get('othistorico_valueFilter')==='null' || this.cookieService.get('othistorico_valueFilter')===''){ 
            this.valueFilter=null;
            }else{
                
                this.valueFilter=this.cookieService.get('othistorico_valueFilter');
            } 

        }else{
        console.log('cookieServiceIni---no existe el cookie-- se crean');
        this.cookieService.set('othistorico_pageIndex', this.pageIndex);
        this.cookieService.set('othistorico_pageSize', this.pageSize);
        this.cookieService.set('othistorico_totalRecords', this.totalRecords);
        this.cookieService.set('othistorico_valueFilter', this.valueFilter);
        }


    }
    /** Permite setear las cookies con los valores */
    setCookies(searchButton:boolean) {
        console.log('setCookies ::::')
        if( searchButton ) {
            this.cookieService.set('othistorico_pageIndex', '0');
            this.pageIndex = '0';
        }else {
            this.cookieService.set('othistorico_pageIndex', this.pageIndex);
        }
       
        this.cookieService.set('othistorico_pageSize', this.pageSize);
        this.cookieService.set('othistorico_totalRecords', this.totalRecords);
        //if(this.valueFilter===null || this.valueFilter===''){ 
            this.cookieService.set('othistorico_valueFilter', 'null')
           // }else{
           // this.cookieService.set('othistorico_pageIndex', '0'); 
           // this.cookieService.set('othistorico_valueFilter', this.valueFilter);
            //this.pageIndex='0';
            //} 
        
    }



}
