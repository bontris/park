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
import Swal from 'sweetalert2';
import {
    Base,
    LoggingLevel,
} from 'app/shared/common/common-service.common';
import { Router } from '@angular/router';
import { UserService } from 'app/core/user/user.service';

import { DownloadPdfRepuesto, Repuesto } from '../../models/repuesto.model';
import { RepuestoService } from '../../services/repuesto.service';
import { CurrencyPipe} from '@angular/common';
import { CookieService } from 'ngx-cookie-service';
import { Sistema } from 'app/modules/features/sistema/models/sistema.model';
import { SistemaService } from 'app/modules/features/sistema/services/sistema.service';
import { Unidades } from '../../models/repuesto.model';
import { TipoRepuesto } from 'app/modules/features/tiporepuesto/models/tiporepuesto.model';
import { TipoRepuestoService } from 'app/modules/features/tiporepuesto/services/tiporepuesto.service';
import { Contratos } from 'app/modules/features/contratos/models/contratos.model';
import { ContratosService } from 'app/modules/features/contratos/services/contratos.service';
import { Categoriataller } from 'app/modules/features/categoriataller/models/categoriataller.model';
import { CategoriatallerService } from 'app/modules/features/categoriataller/services/categoriataller.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-repuesto-list',
  templateUrl: './repuesto-list.component.html'
})

export class RepuestoListComponent extends Base implements OnInit {

    /**
   * Constructor de la clase
   */
   constructor(
        public userService: UserService,
        private repuestoService: RepuestoService,
        private sistemaService: SistemaService,
        private router: Router,
        //private datePipe: DatePipe,
        private currencyPipe: CurrencyPipe,
        private cookieService: CookieService,
        private tipoRepuestoService: TipoRepuestoService,
        private categoriatallerrepService:CategoriatallerService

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
        // inicializa lista sistema
        this.findAllSistema();

        // inicializa lista TipoRepuesto
        this.findAllTipoRepuesto();

        // inicaliza lista categoria taller
        this.findAllCategoriataller();


        // Inicializa los filtros de configuracion
        this.filtersSetting();

        //Obtiene la cantidad total de registros
        this.totalRecords = String(this.getTotalData());

        //** Inicia los cookies */
        this.cookieServiceIni();

        //Se consulta la data inicial
        this.search();

        for (let item in Unidades) {
            this.tipounidadFilterList.push( { code: item, message: item.replace(/_/g, ' ') } );
        }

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
    title: string = 'Repuestos';

    /** Indica si aparece o no el botón para crear un registro de la tabla */
    isCAnBeCreated: boolean = true;

    /** Lista de talleres a filtrar */
    sistemaFilterList: DataFilterTypeOptionInterface[] = [];

    tiporepuestoFilterList: DataFilterTypeOptionInterface[] = [];

    tipounidadFilterList: DataFilterTypeOptionInterface[] = [];

    categoriaTallerFilter: DataFilterTypeOptionInterface[] = [];

    categoriaTallerlist: Categoriataller[] = [];


	/** Lista de Sistema */
    sistemaList: Sistema[] = [];

    /** Lista de Sistema */
    tipoRepuestoList: TipoRepuesto[] = [];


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
    dataList: Repuesto[] = new Array();

    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<Repuesto>();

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
        ,'tipo'
        ,'unidad'
        ,'sistema'
        ,'subsistema'
        ,'precioUnidad'
        , 'action'
      ];
   /************************************************************************************************
     *                            METODOS PARA EXPORTAR A EXCEL O PDF
     * ***********************************************************************************************/

    /** Metodo encargado de exportar la data a CSV */
	 async exportAsCsv() {
        this.log('exportAsCsv');
        let totalRecordsExporter: number = Number(this.totalRecords);
        await this.repuestoService.getExportAllCsv(totalRecordsExporter, this.sortColumn, new Array<FilterController>());

    }

    /** Metodo encargado de exportar la data a excel */
    async exportAsExcel() {
        let totalRecordsExporter: number = Number(this.totalRecords);

        this.exportToExcel(
            await this.repuestoService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>()),
            'Datos Repuestos',
        );
    }


     /** METODO ENCARGADO DE EXPORTAR LA DATA A PDF */
    async exportAsPdf() {
      let data: Array<DownloadPdfRepuesto> = new Array();
      let totalRecordsExporter: number = Number(this.totalRecords);
      data = await this.repuestoService.getExportAll(totalRecordsExporter, this.sortColumn, new Array<FilterController>());


    //   this.dataList.forEach((element) => {
    //     data.push({
    //      codigo: element.codigo
    //     ,nombre: element?.nombre
    //     ,tipo: element.tipo
    //     ,unidad: element.unidad
    //     ,precioUnidad: element.precioUnidad

    //     });
    //   });
      let content = [
            { text: 'TABLA' },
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
            'Datos Repuestos'
        );
    }

    /** Se forma el cuerpo de la tabla para descargar el archivo en PDF */
    generateTable( dataList: Array<DownloadPdfRepuesto> ) {
        let row = [];

      row.push([
         'Codigo'
        ,'Nombre'
        ,'Tipo'
        ,'Tipo Unidad'
        ,'Precio Unidad'
    ]);
      for (let i = 0; i < dataList.length; i++) {
        row.push([
         dataList[i].codigo
        ,dataList[i].nombre
        ,dataList[i].tipo.nombre
        ,dataList[i].unidad
        ,this.currencyPipe.transform(dataList[i].precioUnidad,'USD')

        ]);
      }
      return row;
    }

    /** Metodo de eliminar un registro */
    delete( repuesto: Repuesto) {
      Swal.fire({
        title: this.labelTableDelete,
        text: `¿Desea eliminar Registro ${repuesto.id}?`,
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
          this.repuestoService.deleteRepuesto(repuesto.id).subscribe({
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
        this.router.navigate(['/repuesto/repuesto/add']);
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

        this.repuestoService.findEntriesRepuesto(listPageParameter).subscribe({
            next: (data: Repuesto[]) => {
                console.log('data consultada '+ JSON.stringify(data));
                this.dataList = data;
                //Se inicializa el dataSource
                this.dataSource = new MatTableDataSource<Repuesto>(data);
            },
            error: (err) => {
                this.dataList = [];
                this.dataSource = new MatTableDataSource<Repuesto>([]);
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
        this.repuestoService.countRepuesto(listPageParameter).subscribe({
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

findAllSistema(){
    this.sistemaService.findAllSistema().subscribe({
        next: (data: Sistema[]) => {
           // console.log('findAllSistema ...', JSON.stringify(data));
            this.sistemaList = data;

            for (let item of this.sistemaList) {
                this.sistemaFilterList.push( { code: item.id.toString(), message: item.nombre } );
            }
             console.log('findAllSistema ...',  this.sistemaFilterList.length);

        },
        error: (err) => {
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });

}

 //Buscar tiporepuetso
 findAllTipoRepuesto() {
    this.tipoRepuestoService.findAllTipoRepuesto().subscribe({
        next: (data: TipoRepuesto[]) => {
          //console.log('data consultada findAllMarcas: '+ JSON.stringify(data));
            this.tipoRepuestoList = data;
            for (let item of this.tipoRepuestoList) {
                this.tiporepuestoFilterList.push({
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
      this.filters.push(new FilterController('Codigo', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.codigo, false));
      this.filters.push(new FilterController('Nombre', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.nombre, false));
      this.filters.push(new FilterController('Tipo Repuesto', arrayOptions, this.tiporepuestoFilterList, FilterTypeOptions.MULTIPLESELECT,'tipoId' , false));
      this.filters.push(new FilterController('Tipo Unidad', arrayOptions, this.tipounidadFilterList, FilterTypeOptions.MULTIPLESELECT,'unidad', false));
      this.filters.push(new FilterController('Sistema', arrayOptions, this.sistemaFilterList, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.sistema, false));
      this.filters.push(new FilterController('Categoria Taller', stringOptions, this.categoriaTallerFilter, FilterTypeOptions.MULTIPLESELECT, 'categoriaTallerId', false));
      // this.filters.push(new FilterController('Rol', stringOptions, null, FilterTypeOptions.INPUT, this.QuerySelectorFilter.rol, false));
      // this.filters.push(new FilterController('habilitar', arrayOptions, this.statusOptions, FilterTypeOptions.MULTIPLESELECT, this.QuerySelectorFilter.habilitar, true));
      this.filters.push(
        new FilterController('aprobado', booleanOptions, null, FilterTypeOptions.INPUT, 'aprobado', false,
            ['true'], SmnetDefaultSelector.EQUALS)
    );
    }

    //TODO
    /** Filtros de la consulta de los selectores */
    QuerySelectorFilter = {
      codigo: "codigo",
      nombre: "nombre",
      sistema:"sistemaId"
      //rol: "rolId",
      //habilitar: "habilitar",
    };



//*** SM-APPBUILDER:USER-CONTENT:END ***

/** Permite inicializar las cookies */
cookieServiceIni() {
    console.log('cookieServiceIni ')
    let cookie_pageIndex=this.cookieService.get('repuesto_pageIndex');
    let cookie_pageSize=this.cookieService.get('repuesto_pageSize');
    let cookie_totalRecords=this.cookieService.get('repuesto_totalRecords');
    let cookie_valueFilter=this.cookieService.get('repuesto_valueFilter');

    console.log('cookieServiceIni---el cookie-- '+cookie_pageIndex)
    console.log('cookieServiceIni---el cookie2-- '+cookie_pageSize)
    console.log('cookieServiceIni---el cookie3-- '+cookie_totalRecords)
    console.log('cookieServiceIni--- el cookie4-- '+cookie_valueFilter)


    if(cookie_pageIndex!== '' && cookie_pageSize!== '' && cookie_totalRecords!== '' && cookie_valueFilter!== ''){
        console.log('cookieServiceIni---ya existe el cookie');
        this.pageIndex=this.cookieService.get('repuesto_pageIndex');
        this.pageSize=this.cookieService.get('repuesto_pageSize');
        this.totalRecords=this.cookieService.get('repuesto_totalRecords');
        if(this.cookieService.get('repuesto_valueFilter')==='null' || this.cookieService.get('repuesto_valueFilter')===''){
        this.valueFilter=null;
        }else{

            this.valueFilter=this.cookieService.get('repuesto_valueFilter');
        }

    }else{
    console.log('cookieServiceIni---no existe el cookie-- se crean');
    this.cookieService.set('repuesto_pageIndex', this.pageIndex);
    this.cookieService.set('repuesto_pageSize', this.pageSize);
    this.cookieService.set('repuesto_totalRecords', this.totalRecords);
    this.cookieService.set('repuesto_valueFilter', this.valueFilter);
    }


}
/** Permite setear las cookies con los valores */
setCookies(searchButton:boolean) {
    console.log('setCookies ::::')
    if( searchButton ) {
        this.cookieService.set('repuesto_pageIndex', '0');
        this.pageIndex = '0';
    }else {
        this.cookieService.set('repuesto_pageIndex', this.pageIndex);
    }

    this.cookieService.set('repuesto_pageSize', this.pageSize);
    this.cookieService.set('repuesto_totalRecords', this.totalRecords);
    //if(this.valueFilter===null || this.valueFilter===''){
        this.cookieService.set('repuesto_valueFilter', 'null')
       // }else{
        //this.cookieService.set('repuesto_pageIndex', '0');
        //this.cookieService.set('repuesto_valueFilter', this.valueFilter);
        //this.pageIndex='0';
        //}

}

findAllCategoriataller() {
    this.categoriatallerrepService.findAllCategoriaTallerList().subscribe({
        next: (data: Categoriataller[]) => {
            // console.log('data consultada '+ JSON.stringify(data));
            this.categoriaTallerlist = data;
            //Se inicializa el dataSource

            for (let item of this.categoriaTallerlist) {
                this.categoriaTallerFilter.push( { code: item.id.toString(), message: item.codigo } );
            }

        },
        error: (err) => {
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });
}

}
