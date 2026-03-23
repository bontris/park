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

import { DownloadPdfCotizacionservicio, Cotizacionservicio } from '../../models/cotizacionservicio.model';
import { CotizacionservicioService } from '../../services/cotizacionservicio.service';

import { CookieService } from 'ngx-cookie-service';
import { SistemaService } from 'app/modules/features/sistema/services/sistema.service';
import { Sistema } from 'app/modules/features/sistema/models/sistema.model';


@Component({
  selector: 'app-cotizacionservicio-list',
  templateUrl: './cotizacionservicio-list.component.html',
  styleUrls: ['./cotizacionservicio-list.component.scss']
})
export class CotizacionservicioListComponent extends Base implements OnInit {

  /**
 * Constructor de la clase
 */
 constructor(
      public userService: UserService,
      private cotizacionservicioService: CotizacionservicioService,
      private router: Router,
      private cookieService: CookieService,
      private sistemaService: SistemaService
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

      this.findAllSistemas()
    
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
  title: string = 'Cotización Servicio';  
  
  /** Indica si aparece o no el botón para crear un registro de la tabla */
  isCAnBeCreated: boolean = true;

  /** */
  sistemaList: Sistema[] = new Array();
  sistemaFilterList: DataFilterTypeOptionInterface[] = [];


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
  dataList: Cotizacionservicio[] = new Array();
  
  /** Fuente de datos para la tabla de datos */
  dataSource = new MatTableDataSource<Cotizacionservicio>();     
  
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
      
displayedColumns: string[] = [         'codigo'
      ,'nombre'
      ,'sistema'
      ,'subsistema'
      ,'precio'
      ,'porcentajeIva'
      , 'action'
    ];
 /************************************************************************************************
   *                            METODOS PARA EXPORTAR A EXCEL O PDF
   * ***********************************************************************************************/

  /** Metodo encargado de exportar la data a CSV */
 async exportAsCsv() { 
      this.log('exportAsCsv');
      let totalRecordsExporter: number = Number(this.totalRecords);
      await this.cotizacionservicioService.getExportAllCsv(totalRecordsExporter, this.sortColumn, new Array<FilterController>());
  }

  /** Metodo encargado de exportar la data a excel */
  async exportAsExcel() {
      let totalRecordsExporter: number = Number(this.totalRecords);
      
      this.exportToExcel(
          await this.cotizacionservicioService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>()),
          'Datos de Cotizacion Servicios'
      );
  }

   /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
  async exportAsPdf() {
    let data: Array<DownloadPdfCotizacionservicio> = new Array();
    let totalRecordsExporter: number = Number(this.totalRecords);
    data = await this.cotizacionservicioService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>());

  //   this.dataList.forEach((element) => {
  //     data.push({
  //      codigo: element.codigo
  //     ,nombre: element.nombre
  //     ,sistema: element.sistema
  //     ,subsistema: element.subsistema
  //     ,precio: element.precio
  //     ,porcentajeIva: element.porcentajeIva

  //     });
  //   });
    let content = [
          { text: 'COTIZACIONSERVICIO' },
          {
              table: {
                  headerRows: 1,
                  widths: [100, 100, 100, 100, 100, 100],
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
          'Datos Cotizacion Servicio', 
          pageOrientation
      );
  }      

  /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
  generateTable( dataList: Array<DownloadPdfCotizacionservicio> ) {
      let row = [];

    row.push([
       'Código'
      ,'Nombre'
      ,'Sistema'
      ,'Subsistema'
      ,'Precio'
      ,'Porcentaje IVA'
  ]);
    for (let i = 0; i < dataList.length; i++) {
      row.push([
       dataList[i].codigo
      ,dataList[i].nombre
      ,dataList[i].sistema.nombre
      ,dataList[i].subsistema.nombre
      ,dataList[i].precio
      ,dataList[i].porcentajeIva

      ]);
    }
    return row;
  }

  /** Metodo de eliminar un registro */
  delete( servicio: Cotizacionservicio) {
    Swal.fire({
      title: this.labelTableDelete,
      text: `¿Desea eliminar Registro ${servicio.id}?`,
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
        this.cotizacionservicioService.deleteServicio(servicio.id).subscribe({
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
      this.router.navigate(['/cotizacionservicio/cotizacionservicio/add']);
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

      this.cotizacionservicioService.findEntriesServicio(listPageParameter).subscribe({
          next: (data: Cotizacionservicio[]) => {
              // console.log('data consultada '+ JSON.stringify(data));
              this.dataList = data;
              //Se inicializa el dataSource
              this.dataSource = new MatTableDataSource<Cotizacionservicio>(data);
          },
          error: (err) => {
              this.dataList = [];
              this.dataSource = new MatTableDataSource<Cotizacionservicio>([]);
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
      this.cotizacionservicioService.countServicio(listPageParameter).subscribe({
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
  
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:filtros: ***


  filtersSetting(): void {
      let stringOptions = this.getStringSelector();
      let booleanOptions = this.getBooleanSelector();
      let arrayOptions = this.getArraySelector();
      this.filters = new Array<FilterController>();
      this.filters.push(new FilterController('Código', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.codigo, false));
      this.filters.push(new FilterController('Nombre', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.nombre, false));
      this.filters.push(new FilterController('Sistema',arrayOptions,this.sistemaFilterList,FilterTypeOptions.MULTIPLESELECT,'sistemaId',false));
      this.filters.push(
        new FilterController(
            'aprobado', 
            booleanOptions, 
            null, 
            FilterTypeOptions.INPUT, 
            'aprobado', 
            false,
            ['false'], 
            SmnetDefaultSelector.EQUALS
        ));
    
  }

  //TODO
  /** Filtros de la consulta de los selectores */
  QuerySelectorFilter = {
    codigo: "codigo",
    nombre: "nombre",
  };

//*** SM-APPBUILDER:USER-CONTENT:END ***

  /** Permite inicializar las cookies */
  cookieServiceIni() {
      console.log('cookieServiceIni ')
      let cookie_pageIndex=this.cookieService.get('cotizacionservicio_pageIndex'); 
      let cookie_pageSize=this.cookieService.get('cotizacionservicio_pageSize'); 
      let cookie_totalRecords=this.cookieService.get('cotizacionservicio_totalRecords'); 
      let cookie_valueFilter=this.cookieService.get('cotizacionservicio_valueFilter'); 

      console.log('cookieServiceIni---el cookie-- '+cookie_pageIndex)
      console.log('cookieServiceIni---el cookie2-- '+cookie_pageSize)
      console.log('cookieServiceIni---el cookie3-- '+cookie_totalRecords)
      console.log('cookieServiceIni--- el cookie4-- '+cookie_valueFilter)


      if(cookie_pageIndex!== '' && cookie_pageSize!== '' && cookie_totalRecords!== '' && cookie_valueFilter!== ''){
          console.log('cookieServiceIni---ya existe el cookie');
          this.pageIndex=this.cookieService.get('cotizacionservicio_pageIndex');
          this.pageSize=this.cookieService.get('cotizacionservicio_pageSize'); 
          this.totalRecords=this.cookieService.get('cotizacionservicio_totalRecords');
          if(this.cookieService.get('cotizacionservicio_valueFilter')==='null' || this.cookieService.get('cotizacionservicio_valueFilter')===''){ 
          this.valueFilter=null;
          }else{
              
              this.valueFilter=this.cookieService.get('cotizacionservicio_valueFilter');
          } 

      }else{
      console.log('cookieServiceIni---no existe el cookie-- se crean');
      this.cookieService.set('cotizacionservicio_pageIndex', this.pageIndex);
      this.cookieService.set('cotizacionservicio_pageSize', this.pageSize);
      this.cookieService.set('cotizacionservicio_totalRecords', this.totalRecords);
      this.cookieService.set('cotizacionservicio_valueFilter', this.valueFilter);
      }


  }
  /** Permite setear las cookies con los valores */
  setCookies(searchButton) {
      console.log('setCookies ::::')
      if( searchButton ) {
          this.cookieService.set('cotizacionservicio_pageIndex', '0');
          this.pageIndex = '0';
      }else {
          this.cookieService.set('cotizacionservicio_pageIndex', this.pageIndex);
      }
      
      this.cookieService.set('cotizacionservicio_pageSize', this.pageSize);
      this.cookieService.set('cotizacionservicio_totalRecords', this.totalRecords);
      //if(this.valueFilter===null || this.valueFilter===''){ 
          this.cookieService.set('cotizacionservicio_valueFilter', 'null')
          //}else{
          //this.cookieService.set('servicio_pageIndex', '0'); 
          //this.cookieService.set('servicio_valueFilter', this.valueFilter);
          //this.pageIndex='0';
          //} 
      
  }


}
