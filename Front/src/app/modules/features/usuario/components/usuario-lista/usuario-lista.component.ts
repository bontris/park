import { Component, OnInit, ViewChild } from '@angular/core';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import {
    DataFilterTypeOptionInterface,
    FilterController,
    FilterTypeOptions,
    SmPagination,
} from 'app/shared/lazydatamodel/models/filter.model';
// import { LoggerService } from 'app/shared/services/logger.service';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { DownloadPdfUsuario, Usuario } from '../../models/usuario.model';
import { UsuarioService } from '../../services/usuarioOriginal.service';
import {
    Logger as logger,
    LoggingLevel,
    Base,
} from 'app/shared/common/common-service.common';
import { UserService } from 'app/core/user/user.service';
import { Router } from '@angular/router';

@Component({
    selector: 'app-usuario-lista',
    templateUrl: './usuario-lista.component.html',
    styleUrls: ['./usuario-lista.component.scss'],
})
export class UsuarioListaComponent extends Base implements OnInit {
    /**
     * Constructor de la clase
     * @param exportService   Servicio encargado de exportar los archivos a excel o pdf
     * @param lazydatamodelService  Servicio encargado de consultar los datos de la tabla filtros
     */
    constructor(
        public userService: UserService,
        private usuarioService: UsuarioService,
        private router: Router,
    ) {
        super();
        // userService
    }

    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
        // Inicializa los filtros de configuracion
        this.filtersSetting();

        //Obtiene la cantidad total de registros
        this.totalRecords = String(this.getTotalData());

        //Se consulta la data inicial
        this.search();
    }

    /************************************************************************************************
     *                               Propiedades para el filtro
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

    /** Valor del  filtro de busqueda este corresponde al input */
    valueFilter: string = null;

    title: string = 'Usuarios';

     /** Indica si aparece o no el botón para crear un registro de la tabla */
     isCAnBeCreated: boolean = true;


    /************************************************************************************************
     *                              PROPIEDADES PARA LA TABLA DE LA VISTA
     * ***********************************************************************************************/

    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<Usuario>();

    /** Muestra las columnas que tendra la tabla */
    displayedColumns: string[] = [
        'id',
        'email',
        'nombre',
        'rol',
        'habilitar',
        'action',
    ];

    /** Indica el orden de los datos por direccion y por campo */
    sortColumn: { direction: string; active: string } = {
        direction: 'DESC',
        active: 'id',
    };

    /** Hereda componente para realizar ordenamiento de la tabla por campos */
    @ViewChild(MatSort, { static: true }) sort: MatSort;

    /** Etiquetas para el dialogo de eliminar un registro */
    labelDialogConfirm: string = 'Aceptar';
    labelDialogCancel: string = 'Cancelar';
    labelTableDelete: string = 'Eliminar';

    /** Lista de usuarios segun paginacion */
    dataList: Usuario[] = new Array();

    /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/

    /** Metodo encargado de exportar la data a excel */
    exportAsExcel(): void {
        this.exportToExcel(this.dataList, 'Datos Usuarios');
    }

    /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    exportAsPdf() {
        let data: Array<DownloadPdfUsuario> = new Array();

        this.dataList.forEach((element) => {
            data.push({
                email: element.email,
            });
        });
        let content = [
            { text: 'TABLA' },
            {
                table: {
                    headerRows: 1,
                    widths: [100, 100, 100, 100],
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
                background: 'red',
            },
        };

        this.exportToPdf(content, styles, null, null, 'Datos Usuarios');
    }

    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable() {
        let row = [];

        row.push(['Correo electronico']);
        for (let i = 0; i < this.dataList.length; i++) {
            row.push([this.dataList[i].email]);
        }
        return row;
    }

    /** Metodo de eliminar un registro */
    delete(usuario: Usuario) {
        Swal.fire({
            title: this.labelTableDelete,
            text: `¿Desea eliminar ${usuario.email}?`,
            icon: 'question',
            showCancelButton: true,
            showConfirmButton: true,
            cancelButtonColor: '',
            confirmButtonText: this.labelDialogConfirm,
            confirmButtonColor: '#d33',
            cancelButtonText: this.labelDialogCancel,
            reverseButtons: true,
        }).then((result) => {
            if (result.value) {
                this.usuarioService.deleteUsuario(usuario.id).subscribe({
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
        this.router.navigate(['/add']);
    }

    /***************************************************************************************************************
     *              METODOS PARA EL FILTRO PARA EL FUNCIONAMIENTO DEL COMPONENTE DEL ROL DEL USUARIO
     **************************************************************************************************************/

    /** METODO ENCARGADO DE BUSCAR, FILTRAR BUSQUEDA AVANZADA  */
    search() {
        this.log('Metodo search');
        let listPageParameter = this.searchData(
            this.filters,
            this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
            this.userService.getHeader(),
            this.valueFilter
        );

        this.usuarioService.findEntriesUsuario(listPageParameter).subscribe({
            next: (data: Usuario[]) => {
                this.log('Data ' + JSON.stringify(data));
                // console.log('data consultada '+ JSON.stringify(data));
                this.dataList = data;
                //Se inicializa el dataSource
                this.dataSource = new MatTableDataSource<Usuario>(data);
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.dataList = [];
                this.dataSource = new MatTableDataSource<Usuario>([]);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    /** Configuracion inicial para el filtro dinamico */
    statusOptions: Array<DataFilterTypeOptionInterface> = [];
    filtersSetting(): void {
        let stringOptions = this.getStringSelector();
        let booleanOptions = this.getBooleanSelector();
        let arrayOptions = this.getArraySelector();

        // this.statusOptions.push({ code: 'true', message: 'Si' });
        // this.statusOptions.push({ code: 'false', message: 'No' });

        this.filters = new Array<FilterController>();
        this.filters.push(
            new FilterController(
                'Correo',
                stringOptions,
                null,
                FilterTypeOptions.INPUT,
                this.QuerySelectorFilter.email,
                false
            )
        );
        this.filters.push(
            new FilterController(
                'Nombre',
                stringOptions,
                null,
                FilterTypeOptions.INPUT,
                this.QuerySelectorFilter.nombre,
                false
            )
        );
        // this.filters.push(new FilterController('Rol', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.rol, false));
        // this.filters.push(new FilterController('habilitar', arrayOptions, this.statusOptions, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.habilitar, true));
    }

    /** Cantidad de datos total */
    getTotalData() {
        let listPageParameter = this.searchData(
            this.filters,
            null,
            this.userService.getHeader()
        );
        this.usuarioService.countUsuario(listPageParameter).subscribe({
            next: (data: string) => {
                this.totalRecords = data;
                console.log('total de registros ' + JSON.stringify(data));
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.totalRecords = '0';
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

    /** Filtros de la consulta de los selectores */
    QuerySelectorFilter = {
        email: 'email',
        nombre: 'nombre',
        rol: 'rolId',
        habilitar: 'habilitar',
    };
}
