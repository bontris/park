import { Component, OnInit, ViewChild } from '@angular/core';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { ExportService } from 'app/shared/export-file/export.service';
import {
    DataFilterTypeOptionInterface,
    FilterController,
    FilterTypeOptions,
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

import { DownloadPdfServiciosPorTipoVehiculo, ServiciosPorTipoVehiculo } from '../../models/serviciosportipovehiculo.model';
import { ServiciosPorTipoVehiculoService } from '../../services/serviciosportipovehiculo.service';

import { CookieService } from 'ngx-cookie-service';
import { ClaseVehiculo, TipoCombustible, TipoVehiculo } from 'app/modules/features/tipovehiculo/models/tipovehiculo.model';
import { MarcaService } from 'app/modules/features/marca/services/marca.service';
import { SistemaService } from 'app/modules/features/sistema/services/sistema.service';
import { Marca } from 'app/modules/features/marca/models/marca.model';
import { Sistema } from 'app/modules/features/sistema/models/sistema.model';
import { TipoVehiculoService } from 'app/modules/features/tipovehiculo/services/tipovehiculo.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-serviciosportipovehiculo-list',
  templateUrl: './serviciosportipovehiculo-list.component.html'
})

export class ServiciosPorTipoVehiculoListComponent extends Base implements OnInit {

    /**
   * Constructor de la clase
   */
   constructor(
        public userService: UserService,
        private serviciosPorTipoVehiculoService: ServiciosPorTipoVehiculoService,
        private router: Router,
        private cookieService: CookieService,
        private marcaService: MarcaService,
        private sistemaService: SistemaService,
        private tipoVehiculoService: TipoVehiculoService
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
        for (let item in TipoCombustible) {
            this.combustibleFilterList.push( { code: item, message: item.replace(/_/g, ' ') } );
        }
        this.findAllMarcas();
        this.findAllSistemas();
        this.findAllTipoVehiculo();
      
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
    title: string = 'Servicios Por Tipo Vehiculo';  
    
    /** Indica si aparece o no el botón para crear un registro de la tabla */
    isCAnBeCreated: boolean = true;

    marcaList: Marca[] = new Array();
    sistemaList: Sistema[] = new Array();
    marcaFilterList: DataFilterTypeOptionInterface[] = []; 
    sistemaFilterList: DataFilterTypeOptionInterface[] = []; 
    claseFilterList: DataFilterTypeOptionInterface[] = [];
    combustibleFilterList: DataFilterTypeOptionInterface[] = [];
    tipoVehiculoFilterList: DataFilterTypeOptionInterface[] = [];
    tipoVehiculoList:TipoVehiculo[] =  new Array();
  
  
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
    dataList: ServiciosPorTipoVehiculo[] = new Array();
    
    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<ServiciosPorTipoVehiculo>();     
    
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
        
displayedColumns: string[] = [         'tipoVehiculo'
        ,'servicioNombre'
        ,'servicioCodigo'
        ,'marca'
        ,'serie'
        ,'precio'
        , 'action'
      ];
   /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/
  
    /** Metodo encargado de exportar la data a CSV */
	 async exportAsCsv() { 
        this.log('exportAsCsv');
        let totalRecordsExporter: number = Number(this.totalRecords);
        await this.serviciosPorTipoVehiculoService.getExportAllCsv(totalRecordsExporter, this.sortColumn, new Array<FilterController>());
    }

    /** Metodo encargado de exportar la data a excel */
    async exportAsExcel() {
        let totalRecordsExporter: number = Number(this.totalRecords);
        
        this.exportToExcel(
            await this.serviciosPorTipoVehiculoService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>()),
            'Datos de Servicios Por Tipo Vehiculo'
        );
    }
  
     /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    async exportAsPdf() {
      let data: Array<DownloadPdfServiciosPorTipoVehiculo> = new Array();
      let totalRecordsExporter: number = Number(this.totalRecords);
      data = await this.serviciosPorTipoVehiculoService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>());
  
    //   this.dataList.forEach((element) => {
    //     data.push({
    //      tipoVehiculo: element.tipoVehiculo
    //     ,servicio: element.servicio

    //     });
    //   });
      let content = [
            { text: 'TABLA' },
            {
                table: {
                    headerRows: 1,
                    widths: [100, 100],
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
            'Datos Repuestos', 
            pageOrientation
        );
    }      
  
    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable( dataList: Array<DownloadPdfServiciosPorTipoVehiculo> ) {
        let row = [];
  
      row.push([
         'Tipo Vehiculo'
        ,'Servicio Nombre'
        ,'Servicio Código'
        ,'Marca'
        ,'Serie'
        ,'Precio'
    ]);
      for (let i = 0; i < dataList.length; i++) {
        row.push([
         dataList[i].tipoVehiculo
        ,dataList[i].servicio?.nombre
        ,dataList[i].servicio?.codigo
        ,dataList[i].tipoVehiculo?.marca?.nombre
        ,dataList[i].tipoVehiculo?.serie?.nombre
        ,dataList[i].servicio?.precio
        ]);
      }
      return row;
    }

    /** Metodo de eliminar un registro */
    delete( serviciosPorTipoVehiculo: ServiciosPorTipoVehiculo) {
      Swal.fire({
        title: this.labelTableDelete,
        text: `¿Desea eliminar Registro ${serviciosPorTipoVehiculo.id}?`,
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
          this.serviciosPorTipoVehiculoService.deleteServiciosPorTipoVehiculo(serviciosPorTipoVehiculo.id).subscribe({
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
        this.router.navigate(['/serviciosportipovehiculo/serviciosportipovehiculo/add']);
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
  
    /** METODO ENCARGADO DE BUSCAR, FILTRAR BUSQUEDA AVANZADA  */
    search(searchButton:boolean = false) {
        this.setCookies(searchButton);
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

        this.serviciosPorTipoVehiculoService.findEntriesServiciosPorTipoVehiculo(listPageParameter).subscribe({
            next: (data: ServiciosPorTipoVehiculo[]) => {
                // console.log('data consultada K ::'+ JSON.stringify(data));
                this.dataList = data;
                //Se inicializa el dataSource
                this.dataSource = new MatTableDataSource<ServiciosPorTipoVehiculo>(data);
            },
            error: (err) => {
                this.dataList = [];
                this.dataSource = new MatTableDataSource<ServiciosPorTipoVehiculo>([]);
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
            this.filters,
            null,
            this.userService.getHeader(),
            this.valueFilter
        );
        this.serviciosPorTipoVehiculoService.countServiciosPorTipoVehiculo(listPageParameter).subscribe({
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

 //Buscar findAllSistemas
 findAllSistemas() {
    this.sistemaService.findAllSistema().subscribe({
        next: (data: Sistema[]) => {
          //console.log('data consultada findAllMarcas: '+ JSON.stringify(data));
            this.sistemaList = data;   
            for (let item of this.sistemaList) {
                this.sistemaFilterList.push({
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

//Buscar FindAllTipovehiculo
findAllTipoVehiculo() {
    /*let listPageParameter = this.searchData(
            this.filters,
            this.getPagination(
                this.pageIndex,
                '100',
                this.sortColumn
            ),
            this.userService.getHeader(),
            this.valueFilter
    );*/
    this.tipoVehiculoService.findAllTipoVehiculo().subscribe({
        next: (data: TipoVehiculo[]) => {
          //console.log('data consultada findAllMarcas: '+ JSON.stringify(data));
            this.tipoVehiculoList = data;   
            for (let item of this.tipoVehiculoList) {
                this.tipoVehiculoFilterList.push({
                    code: item.id.toString(),
                    message: item.codigo,
                });
            }     
        },
        error: (err) => {
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });
}
    
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:filtros: ***


    filtersSetting(): void {
        let stringOptions = this.getStringSelector();
        let booleanOptions = this.getBooleanSelector();
        let arrayOptions = this.getArraySelector();

      // this.statusOptions.push({ code: 'true', message: 'Si' });
      // this.statusOptions.push({ code: 'false', message: 'No' });

      this.filters = new Array<FilterController>();
      this.filters.push(new FilterController('Tipo Vehiculo', arrayOptions, this.tipoVehiculoFilterList, FilterTypeOptions.SIMPLESELECT, 'tipoVehiculo.id', false));
      this.filters.push(new FilterController('Servicio Nombre', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.ServicioNombre, false));
      this.filters.push(new FilterController('Servicio Codigo', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.ServicioCodigo, false));
      this.filters.push(new FilterController('Marca',arrayOptions,this.marcaFilterList,FilterTypeOptions.MULTIPLESELECT,'tipoVehiculo.marcaId',false));
      this.filters.push(new FilterController('Sistema',arrayOptions,this.sistemaFilterList,FilterTypeOptions.MULTIPLESELECT,'repuesto.sistemaId',false));
      this.filters.push(new FilterController('Tipo Combustible',arrayOptions,this.combustibleFilterList,FilterTypeOptions.MULTIPLESELECT,'tipoVehiculo.tipoCombustible',false));
      this.filters.push(new FilterController('Clase Vehiculo',arrayOptions,this.claseFilterList,FilterTypeOptions.MULTIPLESELECT,'tipoVehiculo.clase',false));
      
      // this.filters.push(new FilterController('Rol', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.rol, false));
      // this.filters.push(new FilterController('habilitar', arrayOptions, this.statusOptions, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.habilitar, true));
    }
  
    //TODO
    /** Filtros de la consulta de los selectores */
    QuerySelectorFilter = {
        TipoVehiculo: "tipoVehiculo.codigo",
        ServicioNombre: "servicio.nombre",
        ServicioCodigo: "servicio.codigo",
      //rol: "rolId",
      //habilitar: "habilitar",
    };

//*** SM-APPBUILDER:USER-CONTENT:END ***

/** Permite inicializar las cookies */
cookieServiceIni() {
    console.log('cookieServiceIni ')
    let cookie_pageIndex=this.cookieService.get('servicioTipVeh_pageIndex'); 
    let cookie_pageSize=this.cookieService.get('servicioTipVeh_pageSize'); 
    let cookie_totalRecords=this.cookieService.get('servicioTipVeh_totalRecords'); 
    let cookie_valueFilter=this.cookieService.get('servicioTipVeh_valueFilter'); 

    console.log('cookieServiceIni---el cookie-- '+cookie_pageIndex)
    console.log('cookieServiceIni---el cookie2-- '+cookie_pageSize)
    console.log('cookieServiceIni---el cookie3-- '+cookie_totalRecords)
    console.log('cookieServiceIni--- el cookie4-- '+cookie_valueFilter)


    if(cookie_pageIndex!== '' && cookie_pageSize!== '' && cookie_totalRecords!== '' && cookie_valueFilter!== ''){
        console.log('cookieServiceIni---ya existe el cookie');
        this.pageIndex=this.cookieService.get('servicioTipVeh_pageIndex');
        this.pageSize=this.cookieService.get('servicioTipVeh_pageSize'); 
        this.totalRecords=this.cookieService.get('servicioTipVeh_totalRecords');
        if(this.cookieService.get('servicioTipVeh_valueFilter')==='null' || this.cookieService.get('servicioTipVeh_valueFilter')===''){ 
        this.valueFilter=null;
        }else{
            
            this.valueFilter=this.cookieService.get('servicioTipVeh_valueFilter');
        } 

    }else{
    console.log('cookieServiceIni---no existe el cookie-- se crean');
    this.cookieService.set('servicioTipVeh_pageIndex', this.pageIndex);
    this.cookieService.set('servicioTipVeh_pageSize', this.pageSize);
    this.cookieService.set('servicioTipVeh_totalRecords', this.totalRecords);
    this.cookieService.set('servicioTipVeh_valueFilter', this.valueFilter);
    }


}
/** Permite setear las cookies con los valores */
setCookies(searchButton) {
    console.log('setCookies ::::')
    if( searchButton ) {
        this.cookieService.set('servicioTipVeh_pageIndex', '0');
        this.pageIndex = '0';
    }else {
        this.cookieService.set('servicioTipVeh_pageIndex', this.pageIndex);
    }
    
    this.cookieService.set('servicioTipVeh_pageSize', this.pageSize);
    this.cookieService.set('servicioTipVeh_totalRecords', this.totalRecords);
    //if(this.valueFilter===null || this.valueFilter===''){ 
        this.cookieService.set('servicioTipVeh_valueFilter', 'null')
       // }else{
       //this.cookieService.set('servicioTipVeh_pageIndex', '0'); 
        //this.cookieService.set('servicioTipVeh_valueFilter', this.valueFilter);
        //this.pageIndex='0';
        //} 
    
}


}
