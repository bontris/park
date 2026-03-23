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

import { DownloadPdfOrganizacion, Organizacion } from '../../models/organizacion.model';
import { OrganizacionService } from '../../services/organizacion.service';

import { CookieService } from 'ngx-cookie-service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-organizacion-list',
  templateUrl: './organizacion-list.component.html'
})

export class OrganizacionListComponent extends Base implements OnInit {

    /**
   * Constructor de la clase
   */
   constructor(
        public userService: UserService,
        private organizacionService: OrganizacionService,
        private router: Router,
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
    title: string = 'Organizacion';  
    
    /** Indica si aparece o no el botón para crear un registro de la tabla */
    isCAnBeCreated: boolean = true;
  
  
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
    dataList: Organizacion[] = new Array();
    
    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<Organizacion>();     
    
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
        'codigo'
        ,'nombre'
        ,'logo'
        ,'categoria'
        ,'email'
        ,'action'
      ];
   /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/
  
    /** Metodo encargado de exportar la data a CSV */
    async exportAsCsv() { 
        this.log('exportAsCsv');
        let totalRecordsExporter: number = Number(this.totalRecords);
        await this.organizacionService.getExportAllCsv(totalRecordsExporter, this.sortColumn, new Array<FilterController>());
    }

    /** Metodo encargado de exportar la data a excel */
    async exportAsExcel() {
        let totalRecordsExporter: number = Number(this.totalRecords);
        
        this.exportToExcel(
            await this.organizacionService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>()),
            'Datos Organización'
        );
    }
  
     /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    async exportAsPdf() {
      let data: Array<DownloadPdfOrganizacion> = new Array();
      let totalRecordsExporter: number = Number(this.totalRecords);
      data = await this.organizacionService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>());

  
    //   this.dataList.forEach((element) => {
    //     data.push({
    //      codigo: element.codigo
    //     ,nombre: element.nombre
    //     ,logo: element.logo
    //     ,categoria: element.categoria
    //     ,email: element.email
    //     ,direccion: element.direccion
    //     ,nit: element.nit
    //     ,observaciones: element.observaciones

    //     });
    //   });
      let content = [
            { text: 'TABLA' },
            {
                table: {
                    headerRows: 1,
                    widths: [100, 100, 100, 100, 100, 100, 100,100],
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
            'Datos Organizacion', 
            pageOrientation
        );
    }      
  
    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable( dataList: Array<DownloadPdfOrganizacion> ) {
        let row = [];
  
      row.push([
         'Codigo'
        ,'Nombre'
        ,'Logo'
        ,'Categoria'
        ,'Email contacto'
        ,'Direccion'
        ,'NIT'
        ,'Observaciones'
    ]);
      for (let i = 0; i < dataList.length; i++) {
        row.push([
         dataList[i].codigo
        ,dataList[i].nombre
        ,dataList[i].logo
        ,dataList[i].categoria
        ,dataList[i].email
        ,dataList[i].direccion
        ,dataList[i].nit
        ,dataList[i].observaciones

        ]);
      }
      return row;
    }

    /** Metodo de eliminar un registro */
    delete( organizacion: Organizacion) {
      Swal.fire({
        title: this.labelTableDelete,
        text: `¿Desea eliminar Registro ${organizacion.id}?`,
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
          this.organizacionService.deleteOrganizacion(organizacion.id).subscribe({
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
        this.router.navigate(['/organizacion/organizacion/add']);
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

        this.organizacionService.findEntriesOrganizacion(listPageParameter).subscribe({
            next: (data: Organizacion[]) => {
                // console.log('data consultada '+ JSON.stringify(data));
                this.dataList = data;
                //Se inicializa el dataSource
                this.dataSource = new MatTableDataSource<Organizacion>(data);
            },
            error: (err) => {
                this.dataList = [];
                this.dataSource = new MatTableDataSource<Organizacion>([]);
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
        this.organizacionService.countOrganizacion(listPageParameter).subscribe({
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
        let numberOptions = this.getNumericSelector();


        let statusCategoriaOptions = new Array<DataFilterTypeOptionInterface>();
        statusCategoriaOptions.push({ code: 'ADMIN_DOMINIO', message: 'Administrador Dominio' });
        statusCategoriaOptions.push({ code: 'ADMINISTRADOR', message: 'Administrador' });
        statusCategoriaOptions.push({ code: 'SUPERVISOR', message: 'Supervisor' });
        statusCategoriaOptions.push({ code: 'ENTIDAD', message: 'Entidad' });
        statusCategoriaOptions.push({ code: 'TALLER', message: 'Taller' });
       //  this.statusOptions.push({ code: 'true', message: 'Si' });
      // this.statusOptions.push({ code: 'false', message: 'No' });


      this.filters = new Array<FilterController>();
      this.filters.push(new FilterController('Codigo', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.codigo, false));
      this.filters.push(new FilterController('Nombre', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.nombre, false));
      this.filters.push(new FilterController('Categoria', arrayOptions, statusCategoriaOptions, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.categoria, false));
      // this.filters.push(new FilterController('habilitar', arrayOptions, this.statusOptions, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.habilitar, true));
    }
  
    //TODO
    /** Filtros de la consulta de los selectores */
    QuerySelectorFilter = {
      codigo: "codigo",
      nombre: "nombre",
      categoria: "categoria",
      //habilitar: "habilitar",
    };

//*** SM-APPBUILDER:USER-CONTENT:END ***

    /** Permite inicializar las cookies */
    cookieServiceIni() {
        console.log('cookieServiceIni ')
        let cookie_pageIndex=this.cookieService.get('organizacion_pageIndex'); 
        let cookie_pageSize=this.cookieService.get('organizacion_pageSize'); 
        let cookie_totalRecords=this.cookieService.get('organizacion_totalRecords'); 
        let cookie_valueFilter=this.cookieService.get('organizacion_valueFilter'); 

        console.log('cookieServiceIni---el cookie-- '+cookie_pageIndex)
        console.log('cookieServiceIni---el cookie2-- '+cookie_pageSize)
        console.log('cookieServiceIni---el cookie3-- '+cookie_totalRecords)
        console.log('cookieServiceIni--- el cookie4-- '+cookie_valueFilter)


        if(cookie_pageIndex!== '' && cookie_pageSize!== '' && cookie_totalRecords!== '' && cookie_valueFilter!== ''){
            console.log('cookieServiceIni---ya existe el cookie');
            this.pageIndex=this.cookieService.get('organizacion_pageIndex');
            this.pageSize=this.cookieService.get('organizacion_pageSize'); 
            this.totalRecords=this.cookieService.get('organizacion_totalRecords');
            if(this.cookieService.get('organizacion_valueFilter')==='null' || this.cookieService.get('organizacion_valueFilter')===''){ 
            this.valueFilter=null;
            }else{
                
                this.valueFilter=this.cookieService.get('organizacion_valueFilter');
            } 

        }else{
        console.log('cookieServiceIni---no existe el cookie-- se crean');
        this.cookieService.set('organizacion_pageIndex', this.pageIndex);
        this.cookieService.set('organizacion_pageSize', this.pageSize);
        this.cookieService.set('organizacion_totalRecords', this.totalRecords);
        this.cookieService.set('organizacion_valueFilter', this.valueFilter);
        }


    }
    /** Permite setear las cookies con los valores */
    setCookies(searchButton) {
        console.log('setCookies ::::')
        if( searchButton ) {
            this.cookieService.set('organizacion_pageIndex', '0');
            this.pageIndex = '0';
        }else {
            this.cookieService.set('organizacion_pageIndex', this.pageIndex);
        }
        
        this.cookieService.set('organizacion_pageSize', this.pageSize);
        this.cookieService.set('organizacion_totalRecords', this.totalRecords);
        //if(this.valueFilter===null || this.valueFilter===''){ 
            this.cookieService.set('organizacion_valueFilter', 'null')
            //}else{
           //this.cookieService.set('organizacion_pageIndex', '0'); 
            //this.cookieService.set('organizacion_valueFilter', this.valueFilter);
            //this.pageIndex='0';
            //} 
        
    }


}
