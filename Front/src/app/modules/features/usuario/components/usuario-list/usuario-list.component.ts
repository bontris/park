import { Component, OnInit, ViewChild } from '@angular/core';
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
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';

import { DownloadPdfUsuario, Usuario } from '../../models/usuario.model';
import { UsuarioService } from '../../services/usuarioOriginal.service';
import Swal from 'sweetalert2';
import { UserService } from 'app/core/user/user.service';
import { Router } from '@angular/router';
import { CookieService } from 'ngx-cookie-service';
import { Dominio } from 'app/modules/features/dominio/models/dominio.model';
import { DominioService } from 'app/modules/features/dominio/services/dominio.service';
import { environment } from 'environments/environment';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
    selector: 'app-usuario-list',
    templateUrl: './usuario-list.component.html',
    styleUrls: ['./usuario-list.component.scss'],
})
export class UsuarioListComponent extends Base implements OnInit {
    /**
     * Constructor de la clase
     */
    constructor(
        public userService: UserService,
        private usuarioService: UsuarioService,
        private router: Router,
        private dominioService: DominioService,
        private cookieService: CookieService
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

        //** Inicia los cookies */
        this.cookieServiceIni();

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
    
    dominioId: string;
    dominioList: Dominio[] = [];
    usuario2List: Usuario[] = [];

   /** Cantidad máxima de datos para mostrar el botón para exportar el Excel y PDF */
   maxixumRecordsExport: number = environment.maxixumRecordsExport;

   /** Muestra el botón para exportar Excel y PDF */
   isExportData: boolean = false;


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
    dataList: Usuario[] = new Array();

    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<Usuario>();

    /** Indica el orden de los datos por direccion y por campo */
    sortColumn: { direction: string; active: string } = {
        direction: 'DESC',
        active: 'id',
    };

    /** Muestra las columnas que tendra la tabla */

    displayedColumns: string[] = [
        'email',
        'nombre',
        'apellidos',
        'rol',
        'organizacion',
        'habilitar',
        'fechaCreacion',
        'action',
    ];
    /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/

    
  /** Se consulta los usuarios y se exportan en Excel con Async/Await */
    // async exportExcel() {
    //     this.log('exportExcel');
    //     this.showLoading();
    //     let data = await this.usuarioService.getExportAllUsuarios().toPromise();
    //     this.hideLoading();
    //     this.exportService.exportExcel(data, this.title);
    // }
    
    async exportAsCsv() { 
        this.log('exportAsCsv');
        let totalRecordsExporter: number = Number(this.totalRecords);
        await this.usuarioService.getExportAllCsvUsuarios(totalRecordsExporter, this.sortColumn, new Array<FilterController>());
    }

    /** Metodo encargado de exportar la data a excel */
    async exportAsExcel() {
        let totalRecordsExporter: number = Number(this.totalRecords);
        
        this.exportToExcel(
            await this.usuarioService.getExportAllUsuarios(totalRecordsExporter, this.sortColumn, new Array<FilterController>()),
            'Datos Seguridad'
        );
    }

    // /** Metodo encargado de exportar la data a excel */
    // exportAsExcel(): void {

    //     let totalRecordsExporter: number = Number(this.totalRecords);
    //     this.usuarioService.getExportAllUsuarios(totalRecordsExporter, this.sortColumn, this.filters);
        
    //     // let pageIndexExporter: number = 1;
    //     // let limitExporter: string = '10';
    //     // let dataRecorderExporterList: Usuario[] = [];
    //     // debugger
    //     // if (totalRecordsExporter > Number(limitExporter)) {
    //     //    let maxRecordPerPage: number = Math.ceil(totalRecordsExporter / Number(limitExporter));
    //     //       for (let index = 1; index < maxRecordPerPage; index++) {
    //     //         pageIndexExporter = index;
    //     //         this.exportExcel(String(pageIndexExporter), limitExporter);
    //     //       }
    //     //       this.exportToExcel(this.dataExporter, 'Datos Usuarios');
    //     // } else {
    //     //     this.exportExcel(String(pageIndexExporter), limitExporter,);
    //     //     this.exportToExcel(this.dataExporter, 'Datos Usuarios');
    //     // }
    //     // while (pageIndexExporter < limitExporter.length



    //     // let dataExporter = new Array();

    //     // //Se consulta todos los usuarios por paginacion
    //     // let listPageParameter = this.searchData(
    //     //     this.filters,
    //     //     this.getPagination(this.pageIndex, limitExporter, this.sortColumn),
    //     //     this.userService.getHeader(),
    //     //     this.valueFilter
    //     // );

    //     // this.usuarioService.findEntriesUsuario(listPageParameter).subscribe({
    //     //     next: (data: Usuario[]) => {
    //     //         // console.log('data consultada '+ JSON.stringify(data));
    //     //         dataRecorderExporterList = data;

    //     //         dataRecorderExporterList.forEach((element) => {
    //     //             dataExporter.push({
    //     //                 email: element.email,
    //     //                 rol:element.rol.nombre,
    //     //                 habilitar:element.habilitar,
    //     //                 nombre:element.nombre,
    //     //                 apellidos:element.apellidos,
    //     //                 celular:element.celular,
    //     //                 organizacion:element.organizacion.codigo,
    //     //                 dominio:element.dominio.codigo,
    //     //                 fechaActualizacion:element.fechaActualizacion,
    //     //                 expiraPassword:element.expiraPassword,
    //     //                 fechaCreacion:element.fechaCreacion,
    //     //                 id:element.id
                        
    //     //                 //TODO
    //     //             });
    //     //         });
    //     //         this.exportToExcel(dataExporter, 'Datos Usuarios');

    //     //     },
    //     //     error: (err) => {
    //     //         this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
    //     //         this.dataList = [];
    //     //         this.dataSource = new MatTableDataSource<Usuario>([]);
    //     //         this.message(`${err.errorDescription}`, 'error');
    //     //     },
    //     // });
    // }

    private dataExporter = new Array();

    /** Se consulta los usuarios y se exportan en Excel */
    exportExcel(pageIndex: string, limitExporter: string) {
        this.dataExporter = new Array();
        let dataRecorderExporterList: Usuario[] = [];

        //Se consulta todos los usuarios por paginacion
        let listPageParameter = this.searchData(
            this.filters,
            this.getPagination(pageIndex, limitExporter, this.sortColumn),
            this.userService.getHeader(),
            this.valueFilter
        );

        this.usuarioService.findEntriesUsuario(listPageParameter).subscribe({
            next: (data: Usuario[]) => {
                // console.log('data consultada '+ JSON.stringify(data));
                dataRecorderExporterList = data;

                dataRecorderExporterList.forEach((element) => {
                    this.dataExporter.push({
                        email: element.email,
                        rol:element.rol.nombre,
                        habilitar:element.habilitar,
                        nombre:element.nombre,
                        apellidos:element.apellidos,
                        celular:element.celular,
                        organizacion:element.organizacion.codigo,
                        dominio:element.dominio.codigo,
                        fechaActualizacion:element.fechaActualizacion,
                        expiraPassword:element.expiraPassword,
                        fechaCreacion:element.fechaCreacion,
                        id:element.id
                        
                        //TODO
                    });
                });
                

            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.dataList = [];
                this.dataSource = new MatTableDataSource<Usuario>([]);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }


    /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    async exportAsPdf() {
        let data: Array<DownloadPdfUsuario> = new Array();
        let totalRecordsExporter: number = Number(this.totalRecords);
        data = await this.usuarioService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>());

        // this.dataList.forEach((element) => {
        //     data.push({
        //         email: element.email,
        //         habilitar:element.habilitar,
        //         nombre:element.nombre,
        //         celular:element.celular,
        //         rol:element.rol,
        //         area:element.area,
        //         apellidos:element.apellidos,
        //          //TODO
        //     });
        // });
        let content = [
            { text: 'Usuarios' },
            {
                table: {
                    headerRows: 1,
                    widths: [100, 100, 100, 100, 100, 100, 100, 100, 100, 100],
                    body: this.generateTable( data ),
                },
                layout: {
                    fillColor: function (rowIndex, node, columnIndex) {
                        return rowIndex % 2 === 0 ? '#CCCCCC' : null;
                    },
                },
            },

        ];
        let pageOrientation =  'landscape' ;

        let styles = {
            header: {
                fontSize: 22,
                bold: true,
                background: 'red'
            },
        };

        this.exportToPdf(content, styles, null, null, 'Datos Usuarios',pageOrientation);
    }

    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable( dataList: Array<DownloadPdfUsuario> ) {
        let row = [];

        row.push([
            'Correo Electronico',
            'habilitar',
            'Nombre',
            'Celular',
            'Rol',
            'Area',
            'Apellidos',
        ]);
        for (let i = 0; i < dataList.length; i++) {
            row.push([
                dataList[i].email,
                dataList[i].habilitar,
                dataList[i].nombre,
                dataList[i].celular,
                dataList[i].rol.nombre,
                dataList[i].area,
                dataList[i].apellidos,
            ]);
        }
        return row;
    }

    create() {
        this.router.navigate(['/usuario/usuario/add']);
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
                        this.valueFilter = result.value;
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

    /***************************************************************************************************************
     * METODOS PARA EL FILTRO PARA EL FUNCIONAMIENTO DEL COMPONENTE
     **************************************************************************************************************/

    getRoleCategory(){
        return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
    }

    getFilterByCode() {
        let filtersInt = new Array<FilterController>();
        let arrayOptions = this.getArraySelector();
        let stringOptions = this.getStringSelector();

        filtersInt.push(
            new FilterController(
                'Dominio',
                stringOptions,
                null,
                FilterTypeOptions.INPUT,
                'codigo',
                false,
                [JSON.parse(localStorage.getItem('authenticatedData')).tenantId],
                SmnetDefaultSelector.EQUALS
            )
        );
        
        //Se copia los valores del this.filters al filtersInt
        this.filters.forEach((element) => {
            filtersInt.push(element);
        });
        return filtersInt;
    }


    getFilterById(id: string) {
        let filtersInt = new Array<FilterController>();
        let arrayOptions = this.getArraySelector();
        let stringOptions = this.getStringSelector();
        
        filtersInt.push(
            new FilterController(
                'Usuario',
                arrayOptions,
                this.dominioList,
                FilterTypeOptions.MULTIPLESELECT,
                'dominioId',
                false,
                [id],
                SmnetDefaultSelector.EQUALS
            )
        );
        
        //Se copia los valores del this.filters al filtersInt
        this.filters.forEach((element) => {
            filtersInt.push(element);
        });
        return filtersInt;
    }

    /** METODO ENCARGADO DE BUSCAR, FILTRAR BUSQUEDA AVANZADA  */
    search(searchButton:boolean = false) {
        this.log('Metodo search ');
        this.setCookies(searchButton);
        let listPageParameter;
        
        if(this.getRoleCategory() === 'ADMIN_DOMINIO'){
            listPageParameter = this.searchData(
                this.filters,
                this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
                this.userService.getHeader(),
                this.valueFilter
            );
        }else{
            listPageParameter = this.searchData(
                this.getFilterByCode(),
                this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
                this.userService.getHeader(),
                this.valueFilter
            );
        }
        

        this.dominioService.findEntriesDominio(listPageParameter).subscribe({
            next: (data: Dominio[]) => {
                 console.log(':: Dominio data consultada = '+ JSON.stringify(data));
                 if(data!=null && data.length>0){
                 this.dominioList = data;
                 this.dominioId = (this.dominioList[0]?.id).toString();}

                 let listPageParameter2;

                if(this.getRoleCategory() === 'ADMIN_DOMINIO'){
                    listPageParameter2 = this.searchData(
                        this.filters,
                        this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
                        this.userService.getHeader(),
                        this.valueFilter
                    );
                }else{
                    listPageParameter2 = this.searchData(
                        this.getFilterById(this.dominioId),
                        this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
                        this.userService.getHeader(),
                        this.valueFilter
                    );
                }

                 this.usuarioService.findEntriesUsuario(listPageParameter2 ).subscribe({
                    next: (data: Usuario[]) => {
                        console.log('data consultada findEntriesUsuario: '+ JSON.stringify(data).length);
                        this.dataList = data;
                        this.dataSource = new MatTableDataSource<Usuario>(data);
                        this.getTotalData();
                    },
                    error: (err) => {
                        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                        this.dataList = [];
                        this.dataSource = new MatTableDataSource<Usuario>([]);
                        this.message(`${err.errorDescription}`, 'error');
                    },
                });

            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });

        //this.getTotalData();
        this.setCookies(searchButton);
    }

    /** Cantidad de datos total */
    getTotalData() {
        let listPageParameter;
        if(this.getRoleCategory() === 'ADMIN_DOMINIO'){
            listPageParameter = this.searchData(
                this.filters,
                this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
                this.userService.getHeader(),
                this.valueFilter
            );
        }else{
            listPageParameter = this.searchData(
                this.getFilterById(this.dominioId),
                this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
                this.userService.getHeader(),
                this.valueFilter
            );
        }
        //console.log('listPageParameter ' + JSON.stringify(listPageParameter));
        this.usuarioService.countUsuario(listPageParameter).subscribe({
            next: (data: string) => {
                //console.log('data consultada ' + JSON.stringify(data));
                this.totalRecords = data;
                if ( Number(data) < this.maxixumRecordsExport ) {
                    this.isExportData = true;
                }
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
        console.log('sortColumn ' + JSON.stringify($event));
        this.totalRecords = String(this.getTotalData());
        this.search();
    }

    /** Configuracion inicial para el filtro dinamico */
    statusOptions: Array<DataFilterTypeOptionInterface> = [];

    //*** SM-APPBUILDER:USER-CONTENT:START:BODY:filtros: ***

    filtersSetting(): void {
        let stringOptions = this.getStringSelector();
        let booleanOptions = this.getBooleanSelector();
        let arrayOptions = this.getArraySelector();

        // this.statusOptions.push({ code: 'true', message: 'Si' });
        // this.statusOptions.push({ code: 'false', message: 'No' });

        this.filters = new Array<FilterController>();
        this.filters.push(new FilterController('Correo', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.email, false));
        this.filters.push(new FilterController('Nombre', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.nombre, false));
        this.filters.push(new FilterController('Area', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.area, false));
        // this.filters.push(new FilterController('Rol', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.rol, false));
        // this.filters.push(new FilterController('habilitar', arrayOptions, this.statusOptions, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.habilitar, true));
    }

    /** Permite obtener la data del componente hijo al componentes padre del filtro */
    onFilterValue(event) {
        this.valueFilter = event;
    }

    //TODO
    /** Filtros de la consulta de los selectores */
    QuerySelectorFilter = {
        email: "email",
        nombre: "nombre",
        area: "area",
        dominio:"dominioId",
        //rol: "rolId",
        //habilitar: "habilitar",
    };

    //*** SM-APPBUILDER:USER-CONTENT:END ***

    /** Permite inicializar las cookies */
    cookieServiceIni() {
        console.log('cookieServiceIni ')
        let cookie_pageIndex=this.cookieService.get('usuario_pageIndex'); 
        let cookie_pageSize=this.cookieService.get('usuario_pageSize'); 
        let cookie_totalRecords=this.cookieService.get('usuario_totalRecords'); 
        let cookie_valueFilter=this.cookieService.get('usuario_valueFilter'); 

        console.log('cookieServiceIni---el cookie-- '+cookie_pageIndex)
        console.log('cookieServiceIni---el cookie2-- '+cookie_pageSize)
        console.log('cookieServiceIni---el cookie3-- '+cookie_totalRecords)
        console.log('cookieServiceIni--- el cookie4-- '+cookie_valueFilter)


        if(cookie_pageIndex!== '' && cookie_pageSize!== '' && cookie_totalRecords!== '' && cookie_valueFilter!== ''){
            console.log('cookieServiceIni---ya existe el cookie');
            this.pageIndex=this.cookieService.get('usuario_pageIndex');
            this.pageSize=this.cookieService.get('usuario_pageSize'); 
            this.totalRecords=this.cookieService.get('usuario_totalRecords');
            if(this.cookieService.get('usuario_valueFilter')==='null' || this.cookieService.get('usuario_valueFilter')===''){ 
            this.valueFilter=null;
            }else{
                
                this.valueFilter=this.cookieService.get('usuario_valueFilter');
            } 

        }else{
        console.log('cookieServiceIni---no existe el cookie-- se crean');
        this.cookieService.set('usuario_pageIndex', this.pageIndex);
        this.cookieService.set('usuario_pageSize', this.pageSize);
        this.cookieService.set('usuario_totalRecords', this.totalRecords);
        this.cookieService.set('usuario_valueFilter', this.valueFilter);
        }


    }
    /** Permite setear las cookies con los valores */
    setCookies(searchButton) {
        console.log('setCookies ::::')
        if( searchButton ) {
            this.cookieService.set('usuario_pageIndex', '0');
            this.pageIndex = '0';
        }else {
            this.cookieService.set('usuario_pageIndex', this.pageIndex);
        } 
        
        this.cookieService.set('usuario_pageSize', this.pageSize);
        this.cookieService.set('usuario_totalRecords', this.totalRecords);
        //if(this.valueFilter===null || this.valueFilter===''){ 
            this.cookieService.set('usuario_valueFilter', 'null')
            //}else{
            //this.cookieService.set('usuario_pageIndex', '0'); 
            //this.cookieService.set('usuario_valueFilter', this.valueFilter);
            //this.pageIndex='0';
            //} 
        
    }


}
