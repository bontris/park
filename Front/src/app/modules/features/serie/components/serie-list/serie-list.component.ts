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

import { DownloadPdfSerie, Serie } from '../../models/serie.model';
import { SerieService } from '../../services/serie.service';

import { CookieService } from 'ngx-cookie-service';
import { Marca } from 'app/modules/features/marca/models/marca.model';
import { MarcaService } from 'app/modules/features/marca/services/marca.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-serie-list',
  templateUrl: './serie-list.component.html'
})

export class SerieListComponent extends Base implements OnInit {

    /**
   * Constructor de la clase
   */
   constructor(
        public userService: UserService,
        private serieService: SerieService,
        private router: Router,
        private cookieService: CookieService,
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
        /** Find all marca */
        this.findAllMarcas();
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
    title: string = 'Serie';  
    
    /** Indica si aparece o no el botón para crear un registro de la tabla */
    isCAnBeCreated: boolean = true;

    marcaList: Marca[] = new Array();
    marcaFilterList: DataFilterTypeOptionInterface[] = [];
  
  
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
    dataList: Serie[] = new Array();
    
    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<Serie>();     
    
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
        
displayedColumns: string[] = [         'nombre'
        ,'codigo'
        ,'marca'
        , 'action'
      ];
   /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/
  
    /** Metodo encargado de exportar la data a CSV */
	 async exportAsCsv() { 
        this.log('exportAsCsv');
        let totalRecordsExporter: number = Number(this.totalRecords);
        await this.serieService.getExportAllCsv(totalRecordsExporter, this.sortColumn, new Array<FilterController>());
    
    }

    /** Metodo encargado de exportar la data a excel */
    async exportAsExcel() {
        let totalRecordsExporter: number = Number(this.totalRecords);
        
        this.exportToExcel(
            await this.serieService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>()),
            'Datos de la Serie',
        );
    }
  
     /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    async exportAsPdf() {
      let data: Array<DownloadPdfSerie> = new Array();
      let totalRecordsExporter: number = Number(this.totalRecords);
      data = await this.serieService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>());
  
    //   this.dataList.forEach((element) => {
    //     data.push({
    //      nombre: element.nombre
    //     ,codigo: element.codigo
    //     ,marca: element.marca

    //     });
    //   });
      let content = [
            { text: 'SERIE' },
            {
                table: {
                    headerRows: 1,
                    widths: [100, 100, 100, 100],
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
            'Datos Repuestos'
        );
    }      
  
    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable( dataList: Array<DownloadPdfSerie> ) {
        let row = [];
  
      row.push([
         'Nombre'
        ,'Código'
        ,'Marca'
    ]);
      for (let i = 0; i < dataList.length; i++) {
        row.push([
         dataList[i].nombre
        ,dataList[i].codigo
        ,dataList[i].marca.nombre

        ]);
      }
      return row;
    }

    /** Metodo de eliminar un registro */
    delete( serie: Serie) {
      Swal.fire({
        title: this.labelTableDelete,
        text: `¿Desea eliminar Registro ${serie.id}?`,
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
          this.serieService.deleteSerie(serie.id).subscribe({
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
        this.router.navigate(['/serie/serie/add']);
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

        this.serieService.findEntriesSerie(listPageParameter).subscribe({
            next: (data: Serie[]) => {
                // console.log('data consultada '+ JSON.stringify(data));
                this.dataList = data;
                //Se inicializa el dataSource
                this.dataSource = new MatTableDataSource<Serie>(data);
            },
            error: (err) => {
                this.dataList = [];
                this.dataSource = new MatTableDataSource<Serie>([]);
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
        this.serieService.countSerie(listPageParameter).subscribe({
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

    filtersSetting(): void {
        let stringOptions = this.getStringSelector();
        let booleanOptions = this.getBooleanSelector();
        let arrayOptions = this.getArraySelector();

      // this.statusOptions.push({ code: 'true', message: 'Si' });
      // this.statusOptions.push({ code: 'false', message: 'No' });

      this.filters = new Array<FilterController>();
      this.filters.push(new FilterController('Codigo', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.codigo, false));
      this.filters.push(new FilterController('Nombre', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.nombre, false));
      this.filters.push(
        new FilterController(
            'Marca',
            arrayOptions,
            this.marcaFilterList,
            FilterTypeOptions.MULTIPLESELECT,
            'marcaId',
            false
        )
    );
    // this.filters.push(new FilterController('habilitar', arrayOptions, this.statusOptions, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.habilitar, true));
    }
  
    //TODO
    /** Filtros de la consulta de los selectores */
    QuerySelectorFilter = {
      codigo: "codigo",
      nombre: "nombre",
      //rol: "rolId",
      //habilitar: "habilitar",
    };

//*** SM-APPBUILDER:USER-CONTENT:END ***

    /** Permite inicializar las cookies */
    cookieServiceIni() {
        console.log('cookieServiceIni ')
        let cookie_pageIndex=this.cookieService.get('serie_pageIndex'); 
        let cookie_pageSize=this.cookieService.get('serie_pageSize'); 
        let cookie_totalRecords=this.cookieService.get('serie_totalRecords'); 
        let cookie_valueFilter=this.cookieService.get('serie_valueFilter'); 

        console.log('cookieServiceIni---el cookie-- '+cookie_pageIndex)
        console.log('cookieServiceIni---el cookie2-- '+cookie_pageSize)
        console.log('cookieServiceIni---el cookie3-- '+cookie_totalRecords)
        console.log('cookieServiceIni--- el cookie4-- '+cookie_valueFilter)


        if(cookie_pageIndex!== '' && cookie_pageSize!== '' && cookie_totalRecords!== '' && cookie_valueFilter!== ''){
            console.log('cookieServiceIni---ya existe el cookie');
            this.pageIndex=this.cookieService.get('serie_pageIndex');
            this.pageSize=this.cookieService.get('serie_pageSize'); 
            this.totalRecords=this.cookieService.get('serie_totalRecords');
            if(this.cookieService.get('serie_valueFilter')==='null' || this.cookieService.get('serie_valueFilter')===''){ 
            this.valueFilter=null;
            }else{
                
                this.valueFilter=this.cookieService.get('serie_valueFilter');
            } 

        }else{
        console.log('cookieServiceIni---no existe el cookie-- se crean');
        this.cookieService.set('serie_pageIndex', this.pageIndex);
        this.cookieService.set('serie_pageSize', this.pageSize);
        this.cookieService.set('serie_totalRecords', this.totalRecords);
        this.cookieService.set('serie_valueFilter', this.valueFilter);
        }


    }
    /** Permite setear las cookies con los valores */
    setCookies(searchButton:boolean) {
        console.log('setCookies ::::')
        if( searchButton ) {
            this.cookieService.set('serie_pageIndex', '0');
            this.pageIndex = '0';
        }else {
            this.cookieService.set('serie_pageIndex', this.pageIndex);
        } 
        this.cookieService.set('serie_pageSize', this.pageSize);
        this.cookieService.set('serie_totalRecords', this.totalRecords);
        //if(this.valueFilter===null || this.valueFilter===''){ 
            this.cookieService.set('serie_valueFilter', 'null')
            //}else{
            //this.cookieService.set('serie_pageIndex', '0'); 
            //this.cookieService.set('serie_valueFilter', this.valueFilter);
            //this.pageIndex='0';
            //} 
        
    }


}
