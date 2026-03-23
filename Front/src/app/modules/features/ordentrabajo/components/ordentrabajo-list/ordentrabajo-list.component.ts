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
import { environment } from 'environments/environment';
import {
    Base,
    LoggingLevel,
} from 'app/shared/common/common-service.common';
import { Router } from '@angular/router';
import { UserService } from 'app/core/user/user.service';

import { DownloadPdfOrdenTrabajo, EstadoOt, OrdenTrabajo } from '../../models/ordentrabajo.model';
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import { MatDialog } from '@angular/material/dialog';
import { TallerService } from 'app/modules/features/taller/services/taller.service';
import { Taller } from 'app/modules/features/taller/models/taller.model';
import { ClaseVehiculo } from 'app/modules/features/tipovehiculo/models/tipovehiculo.model';
import { CookieService } from 'ngx-cookie-service';
import { Entidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { PresupuestoService } from 'app/modules/features/presupuesto/services/presupuesto.service';
import { ExportCsvDialog } from '../export-csv-dialog/dialog-export-csv.component';
import { MediaService } from 'app/shared/media/media.service';
import { saveAs } from 'file-saver';
import { ContratosService } from 'app/modules/features/contratos/services/contratos.service';
import { Contratos } from 'app/modules/features/contratos/models/contratos.model';
import { TipomantenimientoService } from 'app/modules/features/tipomantenimiento/services/tipomantenimiento.service';
import { Tipomantenimiento } from 'app/modules/features/tipomantenimiento/models/tipomantenimiento.model';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-ordentrabajo-list',
  templateUrl: './ordentrabajo-list.component.html'
})

export class OrdenTrabajoListComponent extends Base implements OnInit {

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
        private mediaService: MediaService,
        private contratosService:ContratosService,
        private tipomantenimientoService:TipomantenimientoService

    ) {
        super();
    }

  /** Objeto para guardar el ENUM EstadoOt del campoestado. Se utiliza para mostrar etiqueta de ENUM */
    estadoOtEnum = EstadoOt;

    /** Lista de estados a filtrar */
    estadosList: DataFilterTypeOptionInterface[] = [];

    /** Lista de talleres a filtrar */
    tallerFilterList: DataFilterTypeOptionInterface[] = [];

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
        this.search(false);

        for (let item in EstadoOt) {
            this.estadosList.push( { code: item, message: item.replace(/_/g, ' ') } );
        }

        for (let item in ClaseVehiculo) {
            this.claseVehiculoList.push( { code: item, message: item.replace(/_/g, ' ') } );
        }

        // console.log('DATA ESTADO -> ' + JSON.stringify(this.estadosList));
        if (this.getRoleCategory() === 'ADMINISTRADOR') {
            this.findAllTaller();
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
            return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
        }

        getUserId() {
            return JSON.parse(localStorage.getItem('authenticatedData')).userId;
        }

        getEntidadIdEnCoreOt() {
            return JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreOT;
        }

        getTallerIdEnCoreOT() {
            return JSON.parse(localStorage.getItem('authenticatedData')).tallerIdEnCoreOT;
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
    title: string = 'Orden de Trabajo';

    /** Indica si aparece o no el botón para crear un registro de la tabla */
    isCAnBeCreated: boolean = true;

    isImport: boolean = true;

    /** Lista de talleres */
    tallerList: Taller[] = [];

    /** Indica que puede mostrar la opción para exportar archivos en CSV */
    isExportCsv: boolean = true;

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

    /** Cantidad máxima de datos para mostrar el botón para exportar el Excel y PDF */
    maxixumRecordsExport: number = environment.maxixumRecordsExport;

    /** Muestra el botón para exportar Excel y PDF */
    isExportData: boolean = false;

    /** Muestra las columnas que tendra la tabla */

displayedColumns: string[] = [
        'id',
        'placa'
        ,'creacion'
        ,'estado'
        ,'taller'
        ,'entidad'
        ,'marca'
        ,'claseVehiculo'
        // ,'formularioIngreso'
        // ,'formularioSalida'
        , 'action'
      ];

    isVisible(permission: string) {
        const user = JSON.parse(localStorage.getItem('listaPermisos'));
        if (user != null && user != undefined) {
            return user.includes(permission);
        }
        return false;
    }


   /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/

    async exportAsCsv() {
        this.log('exportAsCsv');
        let totalRecordsExporter: number = Number(this.totalRecords);

        const dialogRef = this.dialog.open(ExportCsvDialog, { width: '90%', minWidth: '90vw', maxHeight: '85vh' });

        dialogRef.afterClosed().subscribe(result => {
            console.log('The dialog was closed' + result);
            console.log(result);
            if(result) {
                this.ordenTrabajoService.getExportAllCsv(totalRecordsExporter, this.sortColumn, this.getFilterByRole());
            }
        });

    }



    download(archivoCode: string) {
        this.mediaService.descargaArchivo(archivoCode).subscribe((response: any)=> {
           // next: (data: Archivo[]) => {
            let blob:any = new Blob([response], { type: 'text/json; charset=utf-8' });
			let url = window.URL.createObjectURL(blob);
            //url= url.replace("blob:","");
			//window.open(url);
			saveAs(blob, archivoCode);
            console.log('Se ha descargado correctamente!! '+url);	}),
          //  },
          /*  error: (err) => {
                this.message(`${err.errorDescription}`, 'error');
            },*/
            (error: any) => console.log('Error downloading the file'),
			() => console.info('File downloaded successfully');
       // });
    }

    descargaArchivo(parameter: string, type: string) {
        return (
            this.mediaService
                .descargaArchivo(parameter)
                .subscribe((response: any) => {
                    this.log(`Descargado ${response}`);
                    let blob: any = new Blob([response], {
                        type: 'image/png;',
                    });
                    let url = window.URL.createObjectURL(blob);

                }),
            (error: any) => {
                this.log(`Error ${JSON.stringify(error)}`, LoggingLevel.error);
                this.message(`Error descargando archivo. ${error}`, 'error');
            }
        );
    }


    /** Metodo encargado de exportar la data a excel */
    async exportAsExcel() {
        let totalRecordsExporter: number = Number(this.totalRecords);

        this.exportToExcel(
            await this.ordenTrabajoService.getExportExcelAll(totalRecordsExporter, this.sortColumn, this.getFilterByRole()),
            'Datos de Orden de Trabajo'
        );
    }

     /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    async exportAsPdf() {
      let data: Array<DownloadPdfOrdenTrabajo> = new Array();
      let totalRecordsExporter: number = Number(this.totalRecords);
      data = await this.ordenTrabajoService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>());


    //   this.dataList.forEach((element) => {
    //     data.push({
    //      placa: element?.placa
    //     ,creacion: element?.creacion
    //     ,usuarioCreacion: element?.usuarioCreacion
    //     ,estado: element?.estado
    //     ,descripcion: element?.descripcion
    //     ,taller: element?.taller
    //     // ,formularioIngreso: element.formularioIngreso
    //     // ,formularioSalida: element.formularioSalida
    //     ,cierre: element?.cierre
    //     ,notas: element?.notas
    //     ,totalCotizado: element?.totalCotizado
    //     ,totalCerrado: element?.totalCerrado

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
            'Listado Órdenes de Trabajo',
            pageOrientation
        );
    }

    findAllTaller() {
        this.tallerService.findAllTaller().subscribe({
            next: (data: Taller[]) => {
                // console.log('findAllTaller ', JSON.stringify(data));
                this.tallerList = data;

                for (let item of this.tallerList) {
                    this.tallerFilterList.push( { code: item.id.toString(), message: item.nombre } );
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
                this.tallerFilterList.push( { code: data.id.toString(), message: data.nombre } );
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

    crearIngreso(ordenTrabajo: OrdenTrabajo) {
        if ( ordenTrabajo.formularioIngresoId == null || ordenTrabajo.formularioIngresoId == undefined ) {
            this.ordenTrabajoService.crearIngreso( ordenTrabajo.id )
            .subscribe( {
              next: (dataIngreso: OrdenTrabajo) => {
                // this.message('Registro guardado con orden trabajo: ' + dataIngreso.id);
                //   this.message('Orden de trabajo creado con éxito');
                  this.router.navigate([`/ordentrabajo/ordentrabajo/ingreso_formulario/${dataIngreso.id}`]);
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
                    this.router.navigate([`/ordentrabajo/ordentrabajo/salida_formulario/${data.id}`]);
                },
                error: (err) => {
                    this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
        } else {
            this.router.navigate([`/ordentrabajo/ordentrabajo/salida_formulario/${idFormularioSalida}`]);
        }
    }

    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable( dataList: DownloadPdfOrdenTrabajo[] ) {
        let row = [];

      row.push([
         'Placa'
        ,'Estado'
        // ,'Creacion'
        ,'Usurio Creación'
        // ,'Descripción'
        ,'Taller'
        ,'Entidad'
        // ,'Notas'
        // ,'Cierre'
        ,'Total Cerrado'
        ,'Total Cotizado'

    ]);
      for (let i = 0; i < dataList.length; i++) {
        row.push([
         dataList[i].placa
        ,dataList[i].estado
        // ,dataList[i].creacion
        ,dataList[i].usuarioCreacion
        // ,dataList[i].descripcion
        ,dataList[i].taller?.nombre == null ? 'ND' : dataList[i].taller?.nombre
        ,dataList[i].entidad?.nombre == null ? 'ND' : dataList[i].entidad?.nombre
        // ,dataList[i].formularioIngreso
        // ,dataList[i].formularioSalida
        // ,dataList[i].notas
        // ,dataList[i].cierre
        ,dataList[i].totalCerrado
        ,dataList[i].totalCotizado

        ]);
      }
      return row;
    }

    onProcesoOrdenTrabajo(id: number) {
        console.log('onProcesoOrdenTrabajo ' + id);
        this.router.navigate([`/ordentrabajo/ordentrabajo/proceso/${id}` ]);
    }

    onActualizarOrdenTrabajo(id: number) {
        console.log('onActualizarOrdenTrabajo ' + id);
        this.router.navigate([`/ordentrabajo/ordentrabajo/actualizarot/${id}` ]);
    }

    /***************************************************************************************************************
     * METODOS PARA EL FILTRO PARA EL FUNCIONAMIENTO DEL COMPONENTE
     **************************************************************************************************************/

    getFilterByRole() {
        let filtersInt = new Array<FilterController>();
        let arrayOptions = this.getArraySelector();

        //Se consulta todos los talleres (este es para los filtros)
        // if (this.getRoleCategory() === 'ADMINISTRADOR') {
        //     // this.findAllTaller();
        // } else
        if (this.getRoleCategory() === 'TALLER') {
            // this.findTaller(this.getTallerIdEnCoreOT());
            filtersInt.push(
                new FilterController('Taller', arrayOptions, this.tallerFilterList, FilterTypeOptions.MULTIPLESELECT, 'tallerId', false,
                    [this.getTallerIdEnCoreOT()], SmnetDefaultSelector.EQUALS)
            );
        } else if( this.getRoleCategory() === 'ENTIDAD' ) {
            filtersInt.push(
                new FilterController('Entidad', arrayOptions, null, FilterTypeOptions.MULTIPLESELECT, 'entidadId', false,
                    [this.getEntidadIdEnCoreOt()], SmnetDefaultSelector.EQUALS)
            );
        }

        //Se copia los valores del this.filters al filtersInt
        this.filters.forEach(element => {
            filtersInt.push(element);
        });
        // console.log('search filtersInt ', JSON.stringify(filtersInt));
        return filtersInt;

    }


    /** METODO ENCARGADO DE BUSCAR, FILTRAR BUSQUEDA AVANZADA  */
    search( searchButton:boolean = false ) {
        this.setCookies(searchButton);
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
            // console.log('search listPageParameter ', JSON.stringify(listPageParameter));
        this.ordenTrabajoService.findEntriesOrdenTrabajo(listPageParameter).subscribe({
            next: (data: OrdenTrabajo[]) => {
                console.log('data consultada '+ JSON.stringify(data));
                this.dataList = data;
                //Se inicializa el dataSource
                this.dataSource = new MatTableDataSource<OrdenTrabajo>(data);
            },
            error: (err) => {
                this.dataList = [];
                this.dataSource = new MatTableDataSource<OrdenTrabajo>([]);
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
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
        this.ordenTrabajoService.countOrdenTrabajo(listPageParameter).subscribe({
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
        this.search(false);
    }

    /** Metodo encargado de ordenar por el campo seleccionado */
    handleSort($event) {
        this.sortColumn = $event;
        this.totalRecords = String(this.getTotalData());
        this.search(false);
    }

    /** Configuracion inicial para el filtro dinamico */
    statusOptions: Array<DataFilterTypeOptionInterface> = [];

 	/** Permite obtener la data del componente hijo al componentes padre del filtro */
    onFilterValue(event) {
        console.log('onFilterValue...' + event);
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

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:filtros: ***


    filtersSetting(): void {
        let inputOptions = this.getInputSelector();
        let stringOptions = this.getStringSelector();
        let arrayOptions = this.getArraySelector();
        let dateOptions = this.getDateSelector();
        this.filters = new Array<FilterController>();
        let booleanOptions = this.getBooleanSelector();

        this.filters.push(
            new FilterController('Id', inputOptions, null, FilterTypeOptions.INPUT, 'id', false)
        );

        this.filters.push(
            new FilterController('Placa', inputOptions, null, FilterTypeOptions.INPUT, 'placa', false)
        );

        this.filters.push(
            new FilterController('Estado', arrayOptions, this.estadosList, FilterTypeOptions.MULTIPLESELECT, 'estado', false)
        );

        this.filters.push(
            new FilterController('Fecha Creación', dateOptions, null, FilterTypeOptions.CALENDAR, 'creacion', false)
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
            new FilterController('Clase Vehiculo', stringOptions, this.claseVehiculoList, FilterTypeOptions.INPUT, 'claseVehiculo', false)
        );

        if (this.getRoleCategory() === 'ADMINISTRADOR') {
            this.filters.push(
                new FilterController('Taller', arrayOptions, this.tallerFilterList, FilterTypeOptions.MULTIPLESELECT, 'tallerId', false)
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

      // this.statusOptions.push({ code: 'true', message: 'Si' });
      // this.statusOptions.push({ code: 'false', message: 'No' });

      //this.filters = new Array<FilterController>();
      //this.filters.push(new FilterController('Correo', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.email, false));
      //this.filters.push(new FilterController('Nombre', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.nombre, false));
      // this.filters.push(new FilterController('Rol', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.rol, false));
      // this.filters.push(new FilterController('habilitar', arrayOptions, this.statusOptions, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.habilitar, true));
    }

    /** Permite inicializar las cookies */
    cookieServiceIni() {
        console.log('cookieServiceIni ')
        let cookie_pageIndex=this.cookieService.get('ot_pageIndex');
        let cookie_pageSize=this.cookieService.get('ot_pageSize');
        let cookie_totalRecords=this.cookieService.get('ot_totalRecords');
        let cookie_valueFilter=this.cookieService.get('ot_valueFilter');

        console.log('cookieServiceIni---el cookie-- '+cookie_pageIndex)
        console.log('cookieServiceIni---el cookie2-- '+cookie_pageSize)
        console.log('cookieServiceIni---el cookie3-- '+cookie_totalRecords)
        console.log('cookieServiceIni--- el cookie4-- '+cookie_valueFilter)


        if(cookie_pageIndex!== '' && cookie_pageSize!== '' && cookie_totalRecords!== '' && cookie_valueFilter!== ''){
            console.log('cookieServiceIni---ya existe el cookie');
            this.pageIndex=this.cookieService.get('ot_pageIndex');
            this.pageSize=this.cookieService.get('ot_pageSize');
            this.totalRecords=this.cookieService.get('ot_totalRecords');
            // if( cookie_valueFilter == '' ){
            // this.valueFilter=null;
            // }else{
            //     this.valueFilter= cookie_valueFilter;
            // }

        }else{
        console.log('cookieServiceIni---no existe el cookie-- se crean');
        this.cookieService.set('ot_pageIndex', this.pageIndex);
        this.cookieService.set('ot_pageSize', this.pageSize);
        this.cookieService.set('ot_totalRecords', this.totalRecords);
        this.cookieService.set('ot_valueFilter', this.valueFilter);
        }


    }
    /** Permite setear las cookies con los valores */
    setCookies( searchButton: boolean ) {
        console.log('setCookies ::::')
        if( searchButton ) {
            this.cookieService.set('ot_pageIndex', '0');
            this.pageIndex = '0';
        }else {
            this.cookieService.set('ot_pageIndex', this.pageIndex);
        }
        this.cookieService.set('ot_pageSize', this.pageSize);
        this.cookieService.set('ot_totalRecords', this.totalRecords);
        // if(this.valueFilter===null || this.valueFilter===''){
            this.cookieService.set('ot_valueFilter', 'null')
        //     }else{
        //     //this.cookieService.set('ot_pageIndex', '0');
        //     this.cookieService.set('ot_valueFilter', this.valueFilter);
        //     //this.pageIndex='0';
        //     }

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
