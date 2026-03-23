import { Component, Inject, OnInit, Optional, ViewChild } from '@angular/core';
import { MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { UserService } from 'app/core/user/user.service';
import { ClaseVehiculo, TipoCombustible, TipoVehiculo } from 'app/modules/features/tipovehiculo/models/tipovehiculo.model';
import { TipoVehiculoService } from 'app/modules/features/tipovehiculo/services/tipovehiculo.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector } from 'app/shared/lazydatamodel/models/filter.model';
import { ServicioService } from 'app/modules/features/servicio/services/servicio.service';
import { MatSelectChange } from '@angular/material/select';
import { FormBuilder, FormGroup } from '@angular/forms';
import { Servicio } from 'app/modules/features/servicio/models/servicio.model';
import { Subsistema } from 'app/modules/features/subsistema/models/subsistema.model';
import { Marca } from 'app/modules/features/marca/models/marca.model';
import { Serie } from 'app/modules/features/serie/models/serie.model';
import { Sistema } from 'app/modules/features/sistema/models/sistema.model';
import { MarcaService } from 'app/modules/features/marca/services/marca.service';
import { SerieService } from 'app/modules/features/serie/services/serie.service';
import { SistemaService } from 'app/modules/features/sistema/services/sistema.service';
import { SubsistemaService } from 'app/modules/features/subsistema/services/subsistema.service';
import { OrdenTrabajo } from '../../models/ordentrabajo.model';
import { VehiculoService } from 'app/modules/features/vehiculo/services/vehiculo.service';
import { Vehiculo } from 'app/modules/features/vehiculo/models/vehiculo.model';
@Component({
    selector: 'app-vehiculo-form',
    templateUrl: './dialog-list-servicio.component.html',
    styleUrls: ['./dialog-list-servicio.component.scss'],
})
export class DialogSeleccionarServicioDialog extends Base implements OnInit {
    constructor(
        public dialogRef: MatDialogRef<DialogSeleccionarServicioDialog>,
        @Optional() @Inject(MAT_DIALOG_DATA) public dataOt: OrdenTrabajo,
        public userService: UserService,
        private servicioService: ServicioService,
        private marcaService: MarcaService,
        private serieService: SerieService,
        private sistemaService: SistemaService,
        private subsistemaService: SubsistemaService,
        private vehiculoService: VehiculoService,
    ) {
        super();
    }
    /**   BLOQUE PARA TRAER LISTA DE PERMISOS */

    /** Indica el orden de los datos por direccion y por campo */
    @ViewChild(MatPaginator) paginator: MatPaginator;
    @ViewChild(MatSort) sort: MatSort;

    sortColumn: { direction: string; active: string } = {
        direction: 'DESC',
        active: 'id',
    };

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

    filters = new Array<FilterController>();
    filtersS = new Array<FilterController>();

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    /** Lista de usuarios segun paginacion */
    dataList: Servicio[] = new Array();

    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<Servicio>();

    /** Lista de usuarios segun paginacion */
    marcaList: Marca[] = new Array();
    serieList: Serie[] = new Array();
    sistemaList: Sistema[] = new Array();
    subsistemaList: Subsistema[] = new Array();
    selectSerie:Serie = null;
    selectMarca:Marca = null;
    selectSubSistema:Subsistema = null;
    selectSistema:Sistema = null;
    selectClase:ClaseVehiculo = null;
    selectCombustible:TipoCombustible = null;

    selecccionFiltro: any[]=[]

    /**isDisabled */
    isDisabled: boolean = true;

    idServicio=null;

    elementold: any;

    displayedColumns: string[] = ['nombre','precio','adicional','cantidad'];

    /** Objeto para guardar el ENUM ClaseVehiculo del campoclase. Se utiliza para cargar COMBO */
    claseVehiculoEnum = ClaseVehiculo;
    /** Objeto para guardar el ENUM TipoCombustible del campotipoCombustible. Se utiliza para cargar COMBO */
    tipoCombustibleEnum = TipoCombustible;

     /**vehiculo list */
    vehiculoList: Vehiculo[] = new Array();

    /**valor booleano para el filtro por defecto o por filtro avanzado */
    paginacionfiltroavanzado=false;

    /**valor booleano para el filtro por defecto marca y serie o por filtro avanzado */
    filtroxDefault=true;

    /** Lista de usuarios segun paginacion */
    dataListD: Servicio[] = new Array();

    /**total record filtro avanzado */
    totalRecordsFiltroAdvanzado='0'
    parametroFiltroxDefecto:any;

    adicional:boolean=false

    listServicioOt:any[]=new Array();

    /** METODO QUE SE EJECUTA AL CAMBIAR DE PAGINA */
    pageChange($event) {
        console.log('pageChange...' + this.paginacionfiltroavanzado);
        this.pageIndex = $event.pageIndex;
        this.pageSize = $event.pageSize;
        console.log('pageIndex...' + this.pageIndex);
        console.log('pageSize...' + this.pageSize);
        if(this.paginacionfiltroavanzado && !this.filtroxDefault){

            this.searchFilters();
        }else if(this.paginacionfiltroavanzado && this.filtroxDefault){
            this.searchFiltersDefault();
        }else{
            this.totalRecords = String(this.getTotalData());
            this.searchServicio();

        }

    }



    /** Whether the number of selected elements matches the total number of rows. */
    applyFilterNormal(event: Event) {
        const filterValue = (event.target as HTMLInputElement).value;
            console.log('applyFilterNormal...' + filterValue);
            this.valueFilter=filterValue;
            if(this.paginacionfiltroavanzado && this.filtroxDefault){
                this.searchFiltersDefault();
            }else{
            this.searchServicio();
            this.getTotalData();
        }
    }


    /**   FIN BLOQUE DE LISTA DE PERMISOS */
    //Se inicializa lista de permisos
    ngOnInit(): void {
       /**validacion para traer la lista de repuestos por defecto o no */
        // Inicializa los filtros de configuracion
        this.filtersSetting();

        if(this.filtroxDefault){
            this.searchInicia();
        }else{
            this.searchServicio();
        }


        //Obtiene la cantidad total de registros
        this.totalRecords = String(this.getTotalData());

        this.findAllMarcas();

        this.findAllSeries();

        this.findAllSistemas();

        this.findAllSubsistemas();
}


    selectRow(element) {
        console.log('selectRow:::::.. ' + JSON.stringify(element));
        this.isDisabled=true;
        element.editable = false
        element.adicional=this.adicional
        this.dialogRef.close(element);
    }

    saveServicioArray(element){

        console.log('saveServicioArray->selectRow:::::.. ' + JSON.stringify(element));
        this.isDisabled=true;
        element.editable = false
        element.adicional=this.adicional
        let servicioArrrayelement:any=null;
        servicioArrrayelement = {
           	
            idServicio: element.id,	
            codigoServicio: element.codigo,	
            nombreServicio: element.nombre,	
            unidades: element.cantidad,	
            notas: null,	
            adicional: element.adicional,
            aprobado:false
        }
       // console.log(':::::servicioArrrayelement->:::::.. ' + JSON.stringify(servicioArrrayelement));
        /***Verificar si es un elelmnto nuevo o ya existe y actualizar */
        const servicioFin = this.listServicioOt.find(
            (item) => item.idServicio == servicioArrrayelement.idServicio
          );

          if(servicioFin){
            console.log(" existe el servicio en el listado, se Actualiza");
            let indexx=this.listServicioOt.indexOf(servicioFin)
           // console.log(":::::Repuesto encontrado indexx->:::::.."+ JSON.stringify(indexx))
            if (indexx !== -1) {
            this.listServicioOt.splice(indexx,1,servicioArrrayelement);
                }

          }else{
            console.log("No existe el servicio en el listado, se añade");
            this.listServicioOt.push(servicioArrrayelement);
          }
        /** */

       // console.log("listado de repuestos::: " +JSON.stringify(this.listServicioOt));
        this.adicional=false;

        /** buscar y setar valor a listado */
       // console.log(":::::dataList->:::::.."+ this.dataSource.data.length)
        const servicioFidn = this.dataSource.data.find(
            (item) => item.id == servicioArrrayelement.idServicio
          );     
        //  console.log(":::::Servicio encontrado->:::::.."+ JSON.stringify(servicioFidn))
          let index=this.dataSource.data.indexOf(servicioFidn)
        //  console.log(":::::Servicio encontrado index->:::::.."+ JSON.stringify(index))
          let servicionuevoVal:any=servicioFidn;
          servicionuevoVal.cantidad=servicioArrrayelement.unidades;
          servicionuevoVal.adicional=servicioArrrayelement.adicional;

          if (index !== -1) {
            this.dataSource.data[index] = servicionuevoVal;
        }
       // console.log(":::::Nuevo Servicio en el index->:::::.."+ JSON.stringify(this.dataSource.data[index]));
          
    }

    deleteServicioArray(element){
       // console.log("listado de servicios::: " +JSON.stringify(this.listServicioOt));
        console.log("Recibe el elemento a borrar::::-"+JSON.stringify(element));
        const servicioFidn = this.listServicioOt.find(
            (item) => item.idServicio == element.id
          );
        //  console.log(":::::servicio encontrado->:::::.."+ JSON.stringify(servicioFidn))
          let index=this.listServicioOt.indexOf(servicioFidn)
        //  console.log(":::::servicio encontrado index->:::::.."+ JSON.stringify(index))
          if (index !== -1) {
            this.listServicioOt.splice(index,1);
           
            const servicioFidn2 = this.dataSource.data.find(
                (item) => item.id == element.id
              ); 
         //   console.log(":::::servicio encontrado2->:::::.."+ JSON.stringify(servicioFidn2))
          let index2=this.dataSource.data.indexOf(servicioFidn2)
        //  console.log(":::::servicio encontrado index2->:::::.."+ JSON.stringify(index2))
          let servicionuevoVal2:any=servicioFidn2;
          servicionuevoVal2.cantidad='';
          servicionuevoVal2.adicional=false;

          if (index !== -1) {
            this.dataSource.data[index] = servicionuevoVal2;
           element=null;

         }
        }
       // console.log("listado de repuestos lueg de borrar::: " +JSON.stringify(this.listServicioOt));
          
    }

    saveAllArrayServicio(){
        console.log("listado de repuestos::: " +JSON.stringify(this.listServicioOt));
        if(this.listServicioOt !=null && this.listServicioOt.length>0)
        this.dialogRef.close(this.listServicioOt);
    }

    searchServicio() {
        let listPageParameter = this.searchData(
            this.filtersS,
            this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
            this.userService.getHeader(),
            this.valueFilter
        );

        this.servicioService
            .findEntriesServicio(listPageParameter)
            .subscribe({
                next: (data: Servicio[]) => {
                    // console.log('data consultada '+ JSON.stringify(data));
                    this.dataList = data;
                    //Se inicializa el dataSource
                    this.dataSource = new MatTableDataSource<Servicio>(
                        data
                    );
                },
                error: (err) => {
                    this.dataList = [];
                    this.dataSource = new MatTableDataSource<Servicio>([]);
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
    }
    /** Cantidad de datos total */
    getTotalData() {
        let listPageParameter = this.searchData(
            this.filters,
            null,
            this.userService.getHeader(),
            this.valueFilter
        );
        this.servicioService
            .countServicio(listPageParameter)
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

/** Cantidad de datos total por filtro avanzado*/
getTotalDataFiltro(parametro) {

    if(parametro){
        this.servicioService
                .countBuscarServicio(parametro)
                .subscribe({
                    next: (data: string) => {
                        console.log('data consultada countBuscarServicio '+ (data));
                        this.totalRecords=data.toString();

                    },
                    error: (err) => {
                        this.totalRecords = '0';
                        this.log(
                            `Error ${JSON.stringify(err)}`,
                            LoggingLevel.error
                        );
                        this.message(`${err.errorDescription}`, 'error');
                    },
                })
            }


}

    onCerrar(): void {
        this.dialogRef.close();
    }

    /** Busca todos las marcas */
findAllMarcas() {
    console.log('findAllMarcas..');

    this.marcaService.findAllMarca().subscribe({
        next: (data: Marca[]) => {
          // console.log('data consultada '+ JSON.stringify(data));
            this.marcaList = data;
        },
        error: (err) => {
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });
}

findAllSeries() {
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
            this.serieList = data;

        },
        error: (err) => {
            this.dataList = [];
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });

}

findAllSistemas() {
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

    this.sistemaService.findAllSistema().subscribe({
        next: (data: Sistema[]) => {
            // console.log('data consultada '+ JSON.stringify(data));
            this.sistemaList = data;

        },
        error: (err) => {
            this.dataList = [];
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });

}

findAllSubsistemas() {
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

    this.subsistemaService.findEntriesSubsistema(listPageParameter).subscribe({
        next: (data: Subsistema[]) => {
            // console.log('data consultada '+ JSON.stringify(data));
            this.subsistemaList = data;

        },
        error: (err) => {
            this.dataList = [];
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });

}

   searchFilters(){
    let Serie=this.selectSerie;
    let Marca=this.selectMarca;
    let SubSistema=this.selectSubSistema;
    let Sistema=this.selectSistema;
    let Clase=this.selectClase;
    let TipoCombustible=this.selectCombustible;
    let parametro={
        filtro: this.valueFilter,
        paginacion:this.getPagination(
        this.pageIndex,
        this.pageSize,
        this.sortColumn
        ),
        marcaId:Marca?.id,
        serieId:Serie?.id,
        sistemaId:Sistema?.id,
        subsistemaId:SubSistema?.id,
        clase:Clase,
        tipoCombustible:TipoCombustible
    }
    if(!parametro.marcaId && !parametro.serieId && !parametro.sistemaId && !parametro.subsistemaId
        && !parametro.clase && !parametro.tipoCombustible){
        console.log("todos los filtro adicionales son nulos")

        this.pageIndex='0'
        this.pageSize='10'
        this.totalRecords = String(this.getTotalData());
        this.paginacionfiltroavanzado=false;
            this.searchServicio()
        }else{
            this.paginacionfiltroavanzado=true;

            this.servicioService.buscarServicio(parametro).subscribe({
                next: (data: Servicio[]) => {
            // console.log('data consultada '+ JSON.stringify(data));
                    this.dataList = data;
                    //Se inicializa el dataSource
                    this.dataSource = new MatTableDataSource<Servicio>(
                        data
                    );

        },
        error: (err) => {
            this.dataList = [];
            this.dataSource = new MatTableDataSource<Servicio>([]);
            this.log(
                `Error ${JSON.stringify(err)}`,
                LoggingLevel.error
            );
            this.message(`${err.errorDescription}`, 'error');
        },

    });
    this.totalRecords=String(this.getTotalDataFiltro(parametro));
    }
 }

 /**Incio filtrado por serie-marca */
 searchInicia(){
    console.log('searchInicial ---- valueFilterIni='+this.dataOt.placa);
    let valueFilterIni=this.dataOt.placa
    let listPageParameter = this.searchData(
        this.filters,
        this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
        this.userService.getHeader(),
        valueFilterIni
    );

    this.vehiculoService.findEntriesVehiculo(listPageParameter).subscribe({
        next: (data: Vehiculo[]) => {
            console.log('vehiculoService');
            this.vehiculoList = data;
            let stringOptions = this.getStringSelector();
            let filtersXDefectomarca = new Array<FilterController>();
            filtersXDefectomarca.push(
                new FilterController('codigo', stringOptions, null, FilterTypeOptions.INPUT, 'codigo', false,
                    [data[0].marca], SmnetDefaultSelector.EQUALS)
            );
                let listPageParameter2 = this.searchData(
                filtersXDefectomarca,
                this.getPagination(
                    this.pageIndex,
                    this.pageSize,
                    this.sortColumn
                ),
                this.userService.getHeader(),
                this.valueFilter
            );
    
            this.marcaService.findEntriesMarca(listPageParameter2).subscribe({
                next: (data2: Marca[]) => {
                     console.log('marcaService ');
                     let stringOptions = this.getStringSelector();
                     let filtersXDefectoserie= new Array<FilterController>();
                     filtersXDefectoserie.push(
                         new FilterController('codigo', stringOptions, null, FilterTypeOptions.INPUT, 'codigo', false,
                             [data[0].serie], SmnetDefaultSelector.EQUALS)
                     );
                     let listPageParameter3 = this.searchData(
                        filtersXDefectoserie,
                        this.getPagination(
                            this.pageIndex,
                            this.pageSize,
                            this.sortColumn
                        ),
                        this.userService.getHeader(),
                        this.valueFilter
                    );

                   this.serieService.findEntriesSerie(listPageParameter3).subscribe({
                        next: (data3: Serie[]) => {

                    let parametrof={
                        filtro: '',
                        paginacion:this.getPagination(
                        this.pageIndex,
                        this.pageSize,
                        this.sortColumn
                        ),
                        marcaId:data2[0]?.id ,
                        serieId:data3[0]?.id,
                        clase:data[0]?.claseVehiculo,
                        categoriaTallerId:JSON.parse(localStorage.getItem('authenticatedData')).catTallerIdRep
                        }
                   
                    this.paginacionfiltroavanzado=true;
                    this.parametroFiltroxDefecto=parametrof
                    this.servicioService.buscarServicio(parametrof).subscribe({
                        next: (data: Servicio[]) => {
                            // console.log('data consultada '+ JSON.stringify(data));
                                    this.dataListD = data;
                                    //Se inicializa el dataSource
                                    this.dataSource = new MatTableDataSource<Servicio>(
                                        data
                                    );
                                   
                        },
                        error: (err) => {
                            this.dataListD = [];
                            this.dataSource = new MatTableDataSource<Servicio>([]);
                            this.log(
                                `Error ${JSON.stringify(err)}`,
                                LoggingLevel.error
                            );
                            this.message(`${err.errorDescription}`, 'error');
                        },
                        
                    });
                    this.totalRecords=String(this.getTotalDataFiltro(parametrof));
                },

                });

        
                           
                },
                error: (err) => {
                    this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                    this.message(`${err.errorDescription}`, 'error');
                },
                
            });
        },
        error: (err) => {
            this.vehiculoList = [];
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });

    
 }
/**fin filtrado por serie-marca */

 searchFiltersDefault(){

    let SubSistema=this.selectSubSistema;
    let Sistema=this.selectSistema;

    let parametro={
        filtro: this.valueFilter,
        paginacion:this.getPagination(
        this.pageIndex,
        this.pageSize,
        this.sortColumn
        ),
        marcaId:this.parametroFiltroxDefecto.marcaId,
        serieId:this.parametroFiltroxDefecto.serieId,
        sistemaId:Sistema?.id,
        subsistemaId:SubSistema?.id,
        clase:this.parametroFiltroxDefecto.clase,
        tipoCombustible:null,
        categoriaTallerId:JSON.parse(localStorage.getItem('authenticatedData')).catTallerIdRep

    }

    this.paginacionfiltroavanzado=true;

    this.servicioService.buscarServicio(parametro).subscribe({
        next: (data: Servicio[]) => {
            // console.log('data consultada '+ JSON.stringify(data));
                    this.dataList = data;
                    //Se inicializa el dataSource
                    this.dataSource = new MatTableDataSource<Servicio>(
                        data
                    );

        },
        error: (err) => {
            this.dataList = [];
            this.dataSource = new MatTableDataSource<Servicio>([]);
            this.log(
                `Error ${JSON.stringify(err)}`,
                LoggingLevel.error
            );
            this.message(`${err.errorDescription}`, 'error');
        },

    });
    this.totalRecords=String(this.getTotalDataFiltro(parametro));

 }

 /** Permite obtener la data del componente hijo al componentes padre del filtro */
onFilterValue(event) {
    const filterValue = (event.target as HTMLInputElement).value;
    console.log('onFilterValue...' + filterValue);
    this.valueFilter = filterValue;
}

filtersSetting(): void {
    let booleanOptions = this.getBooleanSelector();
    this.filtersS = new Array<FilterController>();
    this.filtersS.push(
        new FilterController('aprobado', booleanOptions, null, FilterTypeOptions.INPUT, 'aprobado', false,
            ['true'], SmnetDefaultSelector.EQUALS)
    );

}

edit(e: any) {
    console.log("ELEMENT que llega ..: "+ JSON.stringify(e));
    console.log("Comparando ... ID que LLEga:"+e.id+" IDServicio="+this.idServicio)
    if (this.idServicio===e.id || this.idServicio===null){
        if(!e.editable){
        e.editable = !e.editable;
        this.idServicio=e.id;
        this.elementold=e;
        e.isDisabled=false;
        console.log("element queda LLEga:"+JSON.stringify(e))
        //this.isDisabled=false;
    }
    }else{
        if(!e.editable){
        this.idServicio=e.id;
        //this.elementold.cantidad="";
        this.elementold.editable=false;
        e.editable = !e.editable;
        this.isDisabled=true;
        this.elementold=e;
        console.log("element queda ELSE:"+JSON.stringify(e))
    }
    }

  }

  onChange(e) {
    // alert(e.checked);
      this.adicional=e.checked
    }


}
