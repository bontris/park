import { Component, OnInit, ViewChild } from '@angular/core';
import { Location } from '@angular/common';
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
import { ActivatedRoute, Router } from '@angular/router';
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
import { PresupuestoService } from 'app/modules/features/presupuesto/services/presupuesto.service';
import { Entidadot } from 'app/modules/features/entidadot/models/entidadot.model';

@Component({
    selector: 'app-vehiculo-report',
    templateUrl: './vehiculo-report.component.html',
})
export class VehiculoReportComponent extends Base implements OnInit {
    /**
     * Constructor de la clase
     */
    constructor(
        public userService: UserService,
        private ordenTrabajoService: OrdenTrabajoService,
        private router: Router,
        private route: ActivatedRoute,
        public dialog: MatDialog,
        private tallerService: TallerService,
        private location: Location,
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

    placa!: string;
    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
        //this.log('ngOnInit del componente ' + this.constructor.name);
        this.placa = this.route.snapshot.params['placa'];
        console.log('placa ::> '+this.placa);
        // Inicializa los filtros de configuracion
        this.filtersSetting();

        //Obtiene la cantidad total de registros
        this.totalRecords = String(this.getTotalData());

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
    title: string = 'Histórico Vehículos';

    /** Indica si aparece o no el botón para crear un registro de la tabla */
    isCAnBeCreated: boolean = false;

    /** Lista de talleres */
    tallerList: Taller[] = [];

    /** Lista de clase de vehiculos */
    claseVehiculoList: DataFilterTypeOptionInterface[] = [];

    entidadList: Entidadot[];
    entidadFilterList: DataFilterTypeOptionInterface[] = [];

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
        'descripcion'
        //'marca',
        //'claseVehiculo',
        //'action',
    ];
    /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/

    /** Metodo encargado de exportar la data a excel */
    exportAsExcel(): void {
        this.exportToExcel(this.dataList, 'Histórico Vehículos');
    }

    /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    exportAsPdf() {
        let data: Array<DownloadPdfOrdenTrabajo> = new Array();

        this.dataList.forEach((element) => {
            data.push({
                placa: element.placa,
                creacion: element.creacion,
                usuarioCreacion: element.usuarioCreacion,
                estado: element.estado,
                descripcion: element.descripcion,
                taller: element.taller,
                cierre: element.cierre,
                notas: element.notas,
                totalCotizado: element.totalCotizado,
                totalCerrado: element.totalCerrado,
            });
        });
        let content = [
            { text: 'TABLA' },
            {
                table: {
                    headerRows: 1,
                    widths: [
                        100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100,
                        100,
                    ],
                    body: this.generateTable(),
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

    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable() {
        let row = [];

        row.push([
            'Placa',
            'Estado',
            'Formulario Ingreso',
            'Formulario Salida',
        ]);
        for (let i = 0; i < this.dataList.length; i++) {
            row.push([
                this.dataList[i].placa,
                this.dataList[i].creacion,
                this.dataList[i].usuarioCreacion,
                this.dataList[i].estado,
                this.dataList[i].descripcion,
                this.dataList[i].taller,
                this.dataList[i].cierre,
                this.dataList[i].notas,
                this.dataList[i].totalCotizado,
                this.dataList[i].totalCerrado,
            ]);
        }
        return row;
    }

    onProcesoOrdenTrabajo(id: number) {
        console.log('onProcesoOrdenTrabajo ' + id);
        this.router.navigate([`/ordentrabajo/ordentrabajo/proceso/${id}`]);
    }

    onActualizarOrdenTrabajo(id: number) {
        console.log('onActualizarOrdenTrabajo ' + id);
        this.router.navigate([`/ordentrabajo/ordentrabajo/actualizarot/${id}`]);
    }

    goBack() {
        this.location.back();
      }

    /***************************************************************************************************************
     * METODOS PARA EL FILTRO PARA EL FUNCIONAMIENTO DEL COMPONENTE
     **************************************************************************************************************/

    getFilterByRole() {
        let filtersInt = new Array<FilterController>();
        let arrayOptions = this.getArraySelector();
        let stringOptions = this.getStringSelector();

            filtersInt.push(
                new FilterController(
                    'Placa',
                    stringOptions,
                    null,
                    FilterTypeOptions.INPUT,
                    'placa',
                    false,
                    [this.placa],
                    SmnetDefaultSelector.EQUALS
                )
                
            );

        //Se copia los valores del this.filters al filtersInt
        this.filters.forEach((element) => {
            filtersInt.push(element);
        });
        //console.log('search filtersInt ', JSON.stringify(filtersInt));
        return filtersInt;
    }

    /** METODO ENCARGADO DE BUSCAR, FILTRAR BUSQUEDA AVANZADA  */
    search() {
        let listPageParameter = this.searchData(
            this.getFilterByRole(),
            this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
            this.userService.getHeader(),
            this.valueFilter
        );
        //console.log( 'search listPageParameter ',  JSON.stringify(listPageParameter) );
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

       /* this.filters.push(
            new FilterController(
                'Placa',
                inputOptions,
                null,
                FilterTypeOptions.INPUT,
                'placa',
                false
            )
        );*/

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
}
