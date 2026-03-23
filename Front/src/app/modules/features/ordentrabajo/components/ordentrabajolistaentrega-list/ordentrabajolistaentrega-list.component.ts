import { Location } from '@angular/common';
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
    Logger as logger,
    LoggingLevel,
} from 'app/shared/common/common-service.common';
import { Router } from '@angular/router';
import { UserService } from 'app/core/user/user.service';

import {
    DownloadPdfOrdenTrabajo,
    EstadoOt,
    EstadoOtApi,
    OrdenTrabajo,
} from '../../models/ordentrabajo.model';
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import { MatDialog } from '@angular/material/dialog';
import { Taller } from 'app/modules/features/taller/models/taller.model';
import { TallerService } from 'app/modules/features/taller/services/taller.service';
import { CookieService } from 'ngx-cookie-service';
import { PresupuestoService } from 'app/modules/features/presupuesto/services/presupuesto.service';
import { Entidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { environment } from 'environments/environment';
import { Contratos } from 'app/modules/features/contratos/models/contratos.model';
import { ContratosService } from 'app/modules/features/contratos/services/contratos.service';
import { Tipomantenimiento } from 'app/modules/features/tipomantenimiento/models/tipomantenimiento.model';
import { TipomantenimientoService } from 'app/modules/features/tipomantenimiento/services/tipomantenimiento.service';


@Component({
    selector: 'app-ordentrabajolistaentrega-list',
    templateUrl: './ordentrabajolistaentrega-list.component.html',
})
export class OrdenTrabajoListaEntregaListComponent
    extends Base
    implements OnInit
{
    /**
     * Constructor de la clase
     */
    constructor(
        public userService: UserService,
        private ordenTrabajoService: OrdenTrabajoService,
        private router: Router,
        public dialog: MatDialog,
        private tallerService: TallerService,
        private location: Location,
        private cookieService: CookieService,
        private presupuestoService: PresupuestoService,
        private contratosService:ContratosService,
        private tipomantenimientoService:TipomantenimientoService

    ) {
        super();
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
    title: string = 'OT Lista Entrega';

    /** Objeto para guardar el ENUM EstadoOt del campoestado. Se utiliza para mostrar etiqueta de ENUM */
    estadoOtEnum = EstadoOt;

    /** Lista de talleres */
    tallerList: Taller[] = [];

    /** Lista de talleres a filtrar */
    tallerFilterList: DataFilterTypeOptionInterface[] = [];

    /** Indica si aparece o no el botón para crear un registro de la tabla */
    isCAnBeCreated: boolean = false;

    crearFSalida: boolean=false;

    entidadList: Entidadot[];
    entidadFilterList: DataFilterTypeOptionInterface[] = [];

    estadosAlarmaList: DataFilterTypeOptionInterface[] = [];

    contratosList: Contratos[] = [];

     contratosFilterList: DataFilterTypeOptionInterface[] = [];

     tipoMantenimientoList: Tipomantenimiento[] = [];

     tipoMantenimientoFilterList: DataFilterTypeOptionInterface[] = [];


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
        this.search( false );

        if (this.getRoleCategory() === 'ADMINISTRADOR') {
            this.findAllTaller();
            this.crearFSalida = true;
        }else if(this.getRoleCategory() === 'TALLER'){
            this.crearFSalida = true;
        }

        if (this.getRoleCategory() != 'ENTIDAD') {
            this.findAllEntidad();
        }

        this.estadosAlarmaList.push( {code: 'false', message: 'false'} );
        this.estadosAlarmaList.push( { code: 'true', message: 'true' } );
        this.findAllContratos();
        this.findAllTipoMantenimiento();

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

    /** Cantidad máxima de datos para mostrar el botón para exportar el Excel y PDF */
    maxixumRecordsExport: number = environment.maxixumRecordsExport;

    /** Muestra el botón para exportar Excel y PDF */
    isExportData: boolean = false;

    estadosList: DataFilterTypeOptionInterface[] = [];

    /** Muestra las columnas que tendra la tabla */

    displayedColumns: string[] = [
        'id',
        'placa',
        'creacion',
        'estado',
        'taller',
        'entidad'
        ,'marca',
        'claseVehiculo',
        'action',
    ];
    /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/

     async exportAsCsv() {
        this.log('exportAsCsv');
        let totalRecordsExporter: number = Number(this.totalRecords);
        await this.ordenTrabajoService.getExportAllCsv(totalRecordsExporter, this.sortColumn, this.getFilterByRole());
    }

    /** Metodo encargado de exportar la data a excel */
    async exportAsExcel() {
        let totalRecordsExporter: number = Number(this.totalRecords);

        this.exportToExcel(
            await this.ordenTrabajoService.getExportExcelAll(totalRecordsExporter, this.sortColumn, this.getFilterByRole()),
            'Datos de Orden de Trabajo Lista Entrega'
        );
    }

    /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    async exportAsPdf() {
        let data: Array<DownloadPdfOrdenTrabajo> = new Array();
        let totalRecordsExporter: number = Number(this.totalRecords);
        data = await this.ordenTrabajoService.getExportAll(totalRecordsExporter, this.sortColumn, this.getFilterByRole());

        // this.dataList.forEach((element) => {
        //     data.push({
        //         placa: element.placa,
        //         creacion: element.creacion,
        //         usuarioCreacion: element.usuarioCreacion,
        //         estado: element.estado,
        //         descripcion: element.descripcion,
        //         taller: element.taller,
        //         cierre: element.cierre,
        //         notas: element.notas,
        //         totalCotizado: element.totalCotizado,
        //         totalCerrado: element.totalCerrado,
        //     });
        // });
        let content = [
            { text: 'TABLA' },
            {
                table: {
                    headerRows: 1,
                    widths: [
                        100, 100, 100, 100, 100, 100, 100, 100
                    ],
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
        let pageOrientation = 'landscape';

        this.exportToPdf(
            content,
            styles,
            null,
            null,
            'Datos Órdenes de Trabajo',
            pageOrientation
        );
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
        this.router.navigate(['/ordentrabajo/ordentrabajolistaentrega/add']);
    }

    crearIngreso(ordenTrabajo: OrdenTrabajo) {
        if ( ordenTrabajo.formularioIngresoId != null && ordenTrabajo.formularioIngresoId != undefined ) {
            this.ordenTrabajoService.crearIngreso( ordenTrabajo.id )
            .subscribe( {
              next: (dataIngreso: OrdenTrabajo) => {
                  this.router.navigate([`/ordentrabajo/ordentrabajolistaentrega/ingreso_formulario/${dataIngreso.id}`]);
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
            this.router.navigate([`/ordentrabajo/ordentrabajo/ingreso_formulario/${ordenTrabajo.formularioIngresoId}`]);
        }
    }

    crearSalida(id: number, idFormularioSalida: number) {
        console.log('idFormularioSalida ', idFormularioSalida);
        if (idFormularioSalida === undefined || idFormularioSalida === null) {
            console.log('crearSalida ');
            this.ordenTrabajoService.crearSalida(id).subscribe({
                next: (data) => {
                    console.log('crearSalida ', JSON.stringify(data));
                    //this.router.navigate([`/ordentrabajo/ordentrabajo/salida_formulario/${data.id}`]);
                    this.location.back();
                },
                error: (err) => {
                    this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
        } else {
            this.router.navigate([`/ordentrabajo/ordentrabajolistaentrega/salida_formulario/${idFormularioSalida}`]);
        }
    }

    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable( dataList: Array<DownloadPdfOrdenTrabajo> ) {
        let row = [];

        row.push([
            'Placa',
            // 'Creación',
            'Usuario Creación',
            'Estado',
            // 'Descripción',
            'Taller',
            'Entidad',
            // 'Cierre',
            // 'Notas',
            'Total Cotizado',
            'Total Cerrado',
            // 'Formulario Ingreso',
            // 'Formulario Salida',
        ]);
        for (let i = 0; i < dataList.length; i++) {
            row.push([
                dataList[i].placa,
                // dataList[i].creacion,
                dataList[i].usuarioCreacion,
                dataList[i].estado,
                // dataList[i].descripcion
                dataList[i].taller?.nombre == null ? 'ND' : dataList[i].taller?.nombre
                ,dataList[i].entidad?.nombre == null ? 'ND' : dataList[i].entidad?.nombre
                // ,dataList[i].cierre,
                // dataList[i].notas,
                ,dataList[i].totalCotizado,
                dataList[i].totalCerrado,
            ]);
        }
        return row;
    }

    onProcesoOrdenTrabajo(id: number) {
        console.log('onProcesoOrdenTrabajo ' + id);
        this.router.navigate([`/ordentrabajo/ordentrabajolistaentrega/proceso/${id}`]);
    }

    onActualizarOrdenTrabajo(id: number) {
        console.log('onActualizarOrdenTrabajo ' + id);
        this.router.navigate([`/ordentrabajo/ordentrabajolistaentrega/actualizarot/${id}`]);
    }

    //Verifica si el rol del usuario tiene permiso para editar
    permissionIsVisibleBotton(typeEvent:  string) {
        if ( this.getRoleCategory() === 'ENTIDAD' ) {
            if (typeEvent === 'actualizar') {
                return false;
            }
            if (typeEvent === 'ingreso') {
                return false;
            }
        } else if ( this.getRoleCategory() === 'SUPERVISOR' ) {
            if (typeEvent === 'actualizar') {
                return false;
            }
            if (typeEvent === 'ingreso') {
                return false;
            }
        }
        return true;
    }

    isVisible(permission: string) {
        const user = JSON.parse(localStorage.getItem('listaPermisos'));
        if (user != null && user != undefined) {
            return user.includes(permission);
        }
        return false;
    }


    /***************************************************************************************************************
     * METODOS PARA EL FILTRO PARA EL FUNCIONAMIENTO DEL COMPONENTE
     **************************************************************************************************************/

    getFilterByRole() {
        let filtersInt = new Array<FilterController>();
        let arrayOptions = this.getArraySelector();

        //Se consulta todos los talleres (este es para los filtros)
        filtersInt.push(
            new FilterController(
                'Estado',
                arrayOptions,
                null,
                FilterTypeOptions.MULTIPLESELECT,
                'estado',
                false,
                [EstadoOtApi.LISTO_PARA_ENTREGA],
                SmnetDefaultSelector.ONEORMORE
            )
        );
        if (this.getRoleCategory() === 'TALLER') {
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
        return filtersInt;
    }

    /** METODO ENCARGADO DE BUSCAR, FILTRAR BUSQUEDA AVANZADA  */
    search( searchButton:boolean = false ) {
        this.setCookies( searchButton );
        let listPageParameter = this.searchData(
            this.getFilterByRole(),
            this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
            this.userService.getHeader(),
            this.valueFilter
        );

        this.ordenTrabajoService
            .findEntriesOrdenTrabajo(listPageParameter)
            .subscribe({
                next: (data: OrdenTrabajo[]) => {
                    console.log('data consultada ' + JSON.stringify(data));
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
        this.setCookies( searchButton );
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
                    if ( Number(data) < this.maxixumRecordsExport ) {
                        this.isExportData = true;
                    }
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
        this.search( false );
    }

    /** Metodo encargado de ordenar por el campo seleccionado */
    handleSort($event) {
        this.sortColumn = $event;
        this.totalRecords = String(this.getTotalData());
        this.search( false );
    }


    /** Configuracion inicial para el filtro dinamico */
    statusOptions: Array<DataFilterTypeOptionInterface> = [];

    /** Permite obtener la data del componente hijo al componentes padre del filtro */
    onFilterValue(event) {
        this.valueFilter = event;
    }

    onFilterValueKey(event) {
        if((event.target as HTMLInputElement).value.length > 2){
            const filterValue = (event.target as HTMLInputElement).value;
            //console.log('onFilterValueKey...' + filterValue);
            this.valueFilter = filterValue;
            this.search();
        }else if((event.target as HTMLInputElement).value.length == 0){
            this.search();
        }
    }


    filtersSetting(): void {
        let inputOptions = this.getInputSelector();
        let dateOptions = this.getDateSelector();
        let stringOptions = this.getStringSelector();
        let booleanOptions = this.getBooleanSelector();
        let arrayOptions = this.getArraySelector();

        this.filters = new Array<FilterController>();

        this.filters.push(
            new FilterController('Id', inputOptions, null, FilterTypeOptions.INPUT, 'id', false)
        );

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
                'Fecha Creación',
                dateOptions,
                null,
                FilterTypeOptions.CALENDAR,
                'creacion',
                false
            )
        );

        this.filters.push(
            new FilterController('Fecha Cierre', dateOptions, null, FilterTypeOptions.CALENDAR, 'cierre', false)
        );

        this.filters.push(
            new FilterController('Marca', stringOptions, null, FilterTypeOptions.INPUT, 'marca', false)
        );

        this.filters.push(
            new FilterController('Nombre', stringOptions, null, FilterTypeOptions.INPUT, 'nombre', false)
        );

        this.filters.push(
            new FilterController('Clase Vehiculo', stringOptions, null, FilterTypeOptions.INPUT, 'claseVehiculo', false)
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

        this.filters.push(
            new FilterController('Alarma',  booleanOptions, this.estadosAlarmaList, FilterTypeOptions.SIMPLESELECT, 'alarma',  false)
        );

        this.filters.push(
            new FilterController('Reincidente', stringOptions, null, FilterTypeOptions.INPUT, 'reincidente', false)
        );

        this.filters.push(
            new FilterController('Contrato', stringOptions, this.contratosFilterList, FilterTypeOptions.MULTIPLESELECT, 'contratoId', false)
        );

        this.filters.push(
            new FilterController('Tipo Mantenimiento', arrayOptions, this.tipoMantenimientoFilterList, FilterTypeOptions.MULTIPLESELECT, 'tipoMantenimientoId', false)
        );

    }

    /** Permite inicializar las cookies */
    cookieServiceIni() {
        console.log('cookieServiceIni ')
        let cookie_pageIndex=this.cookieService.get('otlistaentrega_pageIndex');
        let cookie_pageSize=this.cookieService.get('otlistaentrega_pageSize');
        let cookie_totalRecords=this.cookieService.get('otlistaentrega_totalRecords');
        let cookie_valueFilter=this.cookieService.get('otlistaentrega_valueFilter');


        if(cookie_pageIndex!== '' && cookie_pageSize!== '' && cookie_totalRecords!== '' && cookie_valueFilter!== ''){
            console.log('cookieServiceIni---ya existe el cookie');
            this.pageIndex=this.cookieService.get('otlistaentrega_pageIndex');
            this.pageSize=this.cookieService.get('otlistaentrega_pageSize');
            this.totalRecords=this.cookieService.get('otlistaentrega_totalRecords');
            // if(this.cookieService.get('otlistaentrega_valueFilter')==='null' || this.cookieService.get('otlistaentrega_valueFilter')===''){
            // this.valueFilter=null;
            // }else{

            //     this.valueFilter=this.cookieService.get('otlistaentrega_valueFilter');
            // }

        }else{
        console.log('cookieServiceIni---no existe el cookie-- se crean');
        this.cookieService.set('otlistaentrega_pageIndex', this.pageIndex);
        this.cookieService.set('otlistaentrega_pageSize', this.pageSize);
        this.cookieService.set('otlistaentrega_totalRecords', this.totalRecords);
        this.cookieService.set('otlistaentrega_valueFilter', this.valueFilter);
        }


    }
    /** Permite setear las cookies con los valores */
    setCookies( searchButton:boolean ) {
        console.log('setCookies ::::')
        if( searchButton ) {
            this.cookieService.set('otlistaentrega_pageIndex', '0');
            this.pageIndex = '0';
        }else {
            this.cookieService.set('otlistaentrega_pageIndex', this.pageIndex);
        }
        this.cookieService.set('otlistaentrega_pageSize', this.pageSize);
        this.cookieService.set('otlistaentrega_totalRecords', this.totalRecords);
        //if(this.valueFilter===null || this.valueFilter===''){
            this.cookieService.set('otlistaentrega_valueFilter', 'null')
           // }else{
            //this.cookieService.set('otlistaentrega_pageIndex', '0');
            //this.cookieService.set('otlistaentrega_valueFilter', this.valueFilter);
            //this.pageIndex='0';
           // }

    }

    findAllContratos() {
        this.contratosService.consultarContratos().subscribe({
            next: (data: Contratos[]) => {
                // console.log('findAllTaller ', JSON.stringify(data));
                this.contratosList = data;

                for (let item of this.contratosList) {
                    this.contratosFilterList.push( { code: item.id.toString(), message: item.codigo } );
                }

            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    findAllTipoMantenimiento() {
        this.tipomantenimientoService.findAllTipoMantenimiento().subscribe({
            next: (data: Tipomantenimiento[]) => {
                this.tipoMantenimientoList= data;

                for (let item of this.tipoMantenimientoList) {
                    this.tipoMantenimientoFilterList.push( { code: item.id.toString(), message: item.codigo } );
                }

            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

}
