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

import { DownloadPdfVehiculo, Vehiculo } from '../../models/vehiculo.model';
import { VehiculoService } from '../../services/vehiculo.service';
import Swal from 'sweetalert2';
import { UserService } from 'app/core/user/user.service';
import { Router } from '@angular/router';
import { EntidadotService } from 'app/modules/features/entidadot/services/entidadot.service';
import { Entidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { CookieService } from 'ngx-cookie-service';
import { environment } from 'environments/environment';
import { Entidad } from 'app/modules/features/entidad/models/entidad.model';
import { EntidadService } from 'app/modules/features/entidad/services/entidad.service';
import { Marca } from 'app/modules/features/marca/models/marca.model';
import { ClaseVehiculo } from 'app/modules/features/tipovehiculo/models/tipovehiculo.model';
import { MarcaService } from 'app/modules/features/marca/services/marca.service';
import { filter } from 'lodash';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-vehiculo-list',
  templateUrl: './vehiculo-list.component.html'
})

export class VehiculoListComponent extends Base implements OnInit {

    /**
     * Constructor de la clase
     */
    constructor(
        public userService: UserService,
        private vehiculoService: VehiculoService,
        private router: Router,
        private entidadotService: EntidadotService,
        private cookieService: CookieService,
        private entidadService: EntidadService,
        private marcaService: MarcaService
    ) {
        super();
        this.url = this.router.url;
    }

    url: string;

    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
        this.log('ngOnInit del componente ' + this.constructor.name);
        //lista entidad para filtro
        this.findAllEntidad();

         //lista entidad para filtro
         this.findAllMarcas();

        // Inicializa los filtros de configuracion
        this.filtersSetting();

        //Obtiene la cantidad total de registros
        this.totalRecords = String(this.getTotalData());

        //** Inicia los cookies */
        this.cookieServiceIni();

        //Se consulta la data inicial
        this.search();

        for (let item in ClaseVehiculo) {
            this.claseFilterList.push( { code: item, message: item.replace(/_/g, ' ') } );
        }
    }

    getRoleCategory() {
        return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
    }

    getUserId() {
        return JSON.parse(localStorage.getItem('authenticatedData')).userId;
    }

    getEntidadIdEnCoreEntidad() {
        return JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreEntidad;
    }


    getFilterByRole() {
        let filtersInt = new Array<FilterController>();
        let arrayOptions = this.getArraySelector();

        //Se consulta todos los talleres (este es para los filtros)
        // if (this.getRoleCategory() === 'TALLER') {
        //     // this.findTaller(this.getTallerIdEnCoreOT());
        //     filtersInt.push(
        //         new FilterController('taller', arrayOptions, null, FilterTypeOptions.MULTIPLESELECT, 'tallerId', false,
        //             [this.getTallerIdEnCoreOT()], SmnetDefaultSelector.EQUALS)
        //     );
        // } else
        if( this.getRoleCategory() === 'ENTIDAD' ) {
            filtersInt.push(
                new FilterController('entidad', arrayOptions, null, FilterTypeOptions.MULTIPLESELECT, 'entidadId', false,
                    [this.getEntidadIdEnCoreEntidad()], SmnetDefaultSelector.EQUALS)
            );
        }

        //Se copia los valores del this.filters al filtersInt
        this.filters.forEach(element => {
            filtersInt.push(element);
        });
        //console.log('search filtersInt ', JSON.stringify(filtersInt));
        return filtersInt;

    }

      /** Consulta la data del componente */
    //   findEntidad() {
    //       this.entidadotService
    //           .findEntidad(this.getEntidadIdEnCoreOt())
    //           .subscribe({
    //               next: (data: Entidadot) => {
    //                   console.log('data ' + JSON.stringify(data));
    //                   this.dataForm.get('entidad').setValue(data);
    //               },
    //               error: (err) => {
    //                   this.log(
    //                       `Error ${JSON.stringify(err)}`,
    //                       LoggingLevel.error
    //                   );
    //                   this.message(`${err.errorDescription}`, 'error');
    //               },
    //           });
    //   }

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
    //filterIsVisible: boolean = false;

    /** Valor del  filtro de busqueda este corresponde al input */
    valueFilter: string = null;

    /** Titulo del encabezado de la tabla */
    title: string = 'Vehículos';

    /** Indica si aparece o no el bot�n para crear un registro de la tabla */
    isCAnBeCreated: boolean = true;

    /** Lista de talleres a filtrar */
    entidadFilterList: DataFilterTypeOptionInterface[] = [];


	/** Lista de talleres */
    EntidadList: Entidad[] = [];

    marcaList: Marca[] = [];
    marcaFilterList: DataFilterTypeOptionInterface[] = [];

    claseFilterList: DataFilterTypeOptionInterface[] = [];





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
    dataList: Vehiculo[] = new Array();

    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<Vehiculo>();

    /** Indica el orden de los datos por direccion y por campo */
    sortColumn: { direction: string; active: string } = {
        direction: 'DESC',
        active: 'id',
    };

    /** Cantidad máxima de datos para mostrar el botón para exportar el Excel y PDF */
    maxixumRecordsExport: number = environment.maxixumRecordsExport;

    /** Muestra el botón para exportar Excel y PDF */
    isExportData: boolean = false;

    /** Muestra las columnas que tendra la tabla */

displayedColumns: string[] = [
        'placa'
        ,'alias'
        ,'entidad'
        ,'marca'
        ,'serie'
        ,'modelo'
        ,'claseVehiculo'
        ,'tipoCombustible'
        ,'activo'
        //,'creacion'
        //,'inicioServicio'
        //,'finServicio'
        , 'action'
      ];
   /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/

    /** Metodo encargado de exportar la data a CSV */
	 async exportAsCsv() {
        this.log('exportAsCsv');
        let totalRecordsExporter: number = Number(this.totalRecords);
        await this.vehiculoService.getExportAllCsv(totalRecordsExporter, this.sortColumn, new Array<FilterController>());

    }

    /** Metodo encargado de exportar la data a excel */
    async exportAsExcel() {
        let totalRecordsExporter: number = Number(this.totalRecords);

        this.exportToExcel(
            await this.vehiculoService.getExportAll(totalRecordsExporter, this.sortColumn, this.filters),
            'Datos de Vehículos'
        );
    }

     /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    async exportAsPdf() {
      let data: Array<DownloadPdfVehiculo> = new Array();
      let totalRecordsExporter: number = Number(this.totalRecords);
      data = await this.vehiculoService.getExportAll(totalRecordsExporter, this.sortColumn, this.filters);

    //   this.dataList.forEach((element) => {
    //     data.push({
    //      placa: element.placa
    //     ,entidad: element.entidad
    //     ,marca: element.marca
    //     ,serie: element.serie
    //     ,modelo: element.modelo

    //     });
    //   });
      let content = [
            { text: 'VEHICULOS' },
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
            'Datos Vehiculos'
        );
    }

    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable( dataList: Array<DownloadPdfVehiculo> ) {
        let row = [];

      row.push([
         'Placa'
        ,'Entidad'
        ,'Marca'
        ,'Serie'
        ,'modelo'
    ]);
      for (let i = 0; i < dataList.length; i++) {
        row.push([
         dataList[i].placa
        ,dataList[i].entidad?.nombre == null ? '' : dataList[i].entidad?.nombre
        ,dataList[i].marca
        ,dataList[i].serie
        ,dataList[i].modelo

        ]);
      }
      return row;
    }

    /** Metodo de eliminar un registro */
    delete( vehiculo: Vehiculo) {
      Swal.fire({
        title: this.labelTableDelete,
        text: `�Desea eliminar Registro ${vehiculo.id}?`,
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
          this.vehiculoService.deleteVehiculo(vehiculo.id).subscribe({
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
        if(this.isVisible('/vehiculo/vehiculo/add'))
            this.router.navigate(['/vehiculo/vehiculo/add']);
    }

    isVisible(permission: string) {
        const user = JSON.parse(localStorage.getItem('listaPermisos'));
        //console.log('user ::> '+user);
        if (user != null && user != undefined) {
            return user.includes(permission);
        }
        return false;
    }


    /***************************************************************************************************************
     * METODOS PARA EL FILTRO PARA EL FUNCIONAMIENTO DEL COMPONENTE
     **************************************************************************************************************/

    /** METODO ENCARGADO DE BUSCAR, FILTRAR BUSQUEDA AVANZADA  */
    search(searchButton:boolean = false) {
        this.setCookies(searchButton);
        this.log('Metodo search');
        let listPageParameter = this.searchData(
            this.getFilterByRole(),
            this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
            this.userService.getHeader(),
            this.valueFilter
        );

        this.vehiculoService.findEntriesVehiculo(listPageParameter).subscribe({
            next: (data: Vehiculo[]) => {
                // console.log('data consultada '+ JSON.stringify(data));
                this.dataList = data;
                //Se inicializa el dataSource
                this.dataSource = new MatTableDataSource<Vehiculo>(data);
            },
            error: (err) => {
                this.dataList = [];
                this.dataSource = new MatTableDataSource<Vehiculo>([]);
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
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
        this.vehiculoService.countVehiculo(listPageParameter).subscribe({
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

    //*** SM-APPBUILDER:USER-CONTENT:START:BODY:filtros: ***
/** Permite obtener la data del componente hijo al componentes padre del filtro */
onFilterValue(event) {
    this.valueFilter = event;
}

findAllEntidad() {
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
    this.entidadService.findEntriesEntidad(listPageParameter).subscribe({
        next: (data: Entidad[]) => {
            // console.log('findAllTaller ', JSON.stringify(data));
            this.EntidadList = data;

            for (let item of this.EntidadList) {
                this.entidadFilterList.push( { code: item.id.toString(), message: item.nombre } );
            }

        },
        error: (err) => {
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });
}
//Buscar Marcas
findAllMarcas() {
    this.marcaService.findAllMarca().subscribe({
        next: (data: Marca[]) => {
          //console.log('data consultada findAllMarcas: '+ JSON.stringify(data));
            this.marcaList = data;
            for (let item of this.marcaList) {
                this.marcaFilterList.push({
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
    filtersSetting(): void {
        let stringOptions = this.getStringSelector();
        let booleanOptions = this.getBooleanSelector();
        let arrayOptions = this.getArraySelector();

        // this.statusOptions.push({ code: 'true', message: 'Si' });
        // this.statusOptions.push({ code: 'false', message: 'No' });

      this.filters = new Array<FilterController>();
      this.filters.push(new FilterController('Placa', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.placa, false));
      this.filters.push(new FilterController('Marca',stringOptions,null,FilterTypeOptions.INPUT,'marca',false));
      this.filters.push(new FilterController('Serie', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.serie, false));
      this.filters.push(new FilterController('Modelo', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.modelo, false));
      this.filters.push(new FilterController('Clase Vehiculo',stringOptions,null,FilterTypeOptions.INPUT,'claseVehiculo',false));
      if(this.getRoleCategory()!=='ENTIDAD')
      this.filters.push(new FilterController('Entidad', arrayOptions, this.entidadFilterList, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.entidad, false));
      // this.filters.push(new FilterController('Rol', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.rol, false));
      // this.filters.push(new FilterController('habilitar', arrayOptions, this.statusOptions, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.habilitar, true));
    }

    //TODO
    /** Filtros de la consulta de los selectores */
    QuerySelectorFilter = {
        placa: 'placa',
        marca: 'marcaId',
        serie: 'serie',
        modelo: 'modelo',
        claseVehiculo: 'claseVehiculoId',
        entidad: 'entidadId',
    };

    /** Permite inicializar las cookies */
    cookieServiceIni() {
        console.log('cookieServiceIni ')
        let cookie_pageIndex=this.cookieService.get('vehiculo_pageIndex');
        let cookie_pageSize=this.cookieService.get('vehiculo_pageSize');
        let cookie_totalRecords=this.cookieService.get('vehiculo_totalRecords');
        let cookie_valueFilter=this.cookieService.get('vehiculo_valueFilter');


        if(cookie_pageIndex!== '' && cookie_pageSize!== '' && cookie_totalRecords!== '' && cookie_valueFilter!== ''){
            console.log('cookieServiceIni---ya existe el cookie');
            this.pageIndex=this.cookieService.get('vehiculo_pageIndex');
            this.pageSize=this.cookieService.get('vehiculo_pageSize');
            this.totalRecords=this.cookieService.get('vehiculo_totalRecords');
            if(this.cookieService.get('vehiculo_valueFilter')==='null' || this.cookieService.get('vehiculo_valueFilter')===''){
            this.valueFilter=null;
            }else{

                this.valueFilter=this.cookieService.get('vehiculo_valueFilter');
            }

        }else{
        console.log('cookieServiceIni---no existe el cookie-- se crean');
        this.cookieService.set('vehiculo_pageIndex', this.pageIndex);
        this.cookieService.set('vehiculo_pageSize', this.pageSize);
        this.cookieService.set('vehiculo_totalRecords', this.totalRecords);
        this.cookieService.set('vehiculo_valueFilter', this.valueFilter);
        }


    }
    /** Permite setear las cookies con los valores */
    setCookies(searchButton: boolean) {
        console.log('setCookies ::::')
        if( searchButton ) {
            this.cookieService.set('vehiculo_pageIndex', '0');
            this.pageIndex = '0';
        }else {
            this.cookieService.set('vehiculo_pageIndex', this.pageIndex);
        }
        this.cookieService.set('vehiculo_pageSize', this.pageSize);
        this.cookieService.set('vehiculo_totalRecords', this.totalRecords);
        //if(this.valueFilter===null || this.valueFilter===''){
            this.cookieService.set('vehiculo_valueFilter', 'null')
            //}else{
            //this.cookieService.set('vehiculo_pageIndex', '0');
            //this.cookieService.set('vehiculo_valueFilter', this.valueFilter);
           //this.pageIndex='0';
           // }

    }


    //*** SM-APPBUILDER:USER-CONTENT:END ***
}
