import { Component, OnInit,ChangeDetectorRef, AfterContentChecked, ViewChild, Optional, Inject } from '@angular/core';
import { MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { UserService } from 'app/core/user/user.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector } from 'app/shared/lazydatamodel/models/filter.model';
import { Repuesto } from 'app/modules/features/repuesto/models/repuesto.model';
import { RepuestoService } from 'app/modules/features/repuesto/services/repuesto.service';
import { MatSelectChange } from '@angular/material/select';
import { FormBuilder, FormGroup } from '@angular/forms';
import { MatFormFieldModule } from "@angular/material/form-field";
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import { Router } from '@angular/router';
import { Subsistema } from 'app/modules/features/subsistema/models/subsistema.model';
import { Marca } from 'app/modules/features/marca/models/marca.model';
import { Serie } from 'app/modules/features/serie/models/serie.model';
import { Sistema } from 'app/modules/features/sistema/models/sistema.model';
import { MarcaService } from 'app/modules/features/marca/services/marca.service';
import { SerieService } from 'app/modules/features/serie/services/serie.service';
import { SistemaService } from 'app/modules/features/sistema/services/sistema.service';
import { SubsistemaService } from 'app/modules/features/subsistema/services/subsistema.service';
import { ClaseVehiculo, TipoCombustible } from 'app/modules/features/tipovehiculo/models/tipovehiculo.model';
import { OrdenTrabajo } from '../../models/ordentrabajo.model';
import { VehiculoService } from 'app/modules/features/vehiculo/services/vehiculo.service';
import { Vehiculo } from 'app/modules/features/vehiculo/models/vehiculo.model';

@Component({
    selector: 'app-vehiculo-form',
    templateUrl: './dialog-list-repuesto.component.html',
    styleUrls: ['./dialog-list-repuesto.component.scss'],
})
export class DialogSeleccionarRepuestoDialog extends Base implements OnInit, AfterContentChecked  {

    constructor(
        public dialogRef: MatDialogRef<DialogSeleccionarRepuestoDialog>,
        @Optional() @Inject(MAT_DIALOG_DATA) public dataOt: OrdenTrabajo,
        public userService: UserService,
        private repuestoService: RepuestoService,
        private changeDetector: ChangeDetectorRef,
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

    filtersR = new Array<FilterController>();

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    /** Lista de usuarios segun paginacion */
    dataList: Repuesto[] = new Array();
    /** Lista de usuarios segun paginacion */
    RepuestoList: Repuesto[] = new Array();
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

    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<Repuesto>();

    /**isDisabled */
    isDisabled: boolean = true;

    displayedColumns: string[] = ['nombre', 'unidad','preciounidad','adicional','cantidad'];

    idRepuesto=null;

    elementold: any;

    /** Objeto para guardar el ENUM ClaseVehiculo del campoclase. Se utiliza para cargar COMBO */
    claseVehiculoEnum = ClaseVehiculo;
    /** Objeto para guardar el ENUM TipoCombustible del campotipoCombustible. Se utiliza para cargar COMBO */
    tipoCombustibleEnum = TipoCombustible;

    /**vehiculo list */
    vehiculoList: Vehiculo[] = new Array();

    /**valor booleano para el filtro por defecto o por filtro avanzado */
    paginacionfiltroavanzado=false;

    /**valor booleano para el filtro por defecto marca y serie  o por filtro avanzado: si es
     * true: pone el filtro por defecto
     * false: muestra todos los combox de selección
     */
    filtroxDefault=true;

    /** Lista de usuarios segun paginacion */
    dataListD: Repuesto[] = new Array();

    /**total record filtro avanzado */
    totalRecordsFiltroAdvanzado='0'

    parametroFiltroxDefecto:any;

    //adicional:boolean;
    adicional1:boolean=false;

    listRepuestoOt:any[]=new Array();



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
            this.searchRepuesto();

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
        this.searchRepuesto();
        this.getTotalData();
    }
    }


    /**   FIN BLOQUE DE LISTA DE PERMISOS */
    //Se inicializa lista de permisos
    ngOnInit(): void {
        /**validacion para traer la lista de repuestos por defecto o no */
        if(this.filtroxDefault){
            this.searchInicia();
        }else{
            this.searchRepuesto();
        }
      //

        // Inicializa los filtros de configuracion
         this.filtersSetting();

        //Obtiene la cantidad total de registros
        this.totalRecords = String(this.getTotalData());

        this.findAllMarcas();

        this.findAllSeries();

        this.findAllSistemas();

        this.findAllSubsistemas();

    }
    ngAfterContentChecked(): void {
        //console.log("ngAfterContentChecked")
        this.changeDetector.detectChanges()
      }


    saveRepuestoOT(element) {
        console.log('selectRow:::::.. ' + JSON.stringify(element));
        this.isDisabled=true;
        element.editable = false
        element.adicional=this.adicional1
        this.dialogRef.close(element);
    }

    saveRepuestoArray(element){

        console.log('saveRepuestoArray->selectRow:::::.. ' + JSON.stringify(element));
        this.isDisabled=true;
        element.editable = false
        element.adicional=this.adicional1
        let repuestoArrrayelement:any=null;
        repuestoArrrayelement = {
           	
            idRepuesto: element.id,	
            codigoRepuesto: element.codigo,	
            nombreRepuesto: element.nombre,	
            unidades: element.cantidad,	
            notas: null,	
            adicional: element.adicional,
            aprobado:false
        }
        //console.log(':::::repuestoArrrayelement->:::::.. ' + JSON.stringify(repuestoArrrayelement));
        /***Verificar si es un elelmnto nuevo o ya existe y actualizar */
        const repuestoFin = this.listRepuestoOt.find(
            (item) => item.idRepuesto == repuestoArrrayelement.idRepuesto
          );

          if(repuestoFin){
            console.log(" existe el repuesto en el listado, se Actualiza");
            let indexx=this.listRepuestoOt.indexOf(repuestoFin)
            //console.log(":::::Repuesto encontrado indexx->:::::.."+ JSON.stringify(indexx))
            if (indexx !== -1) {
            this.listRepuestoOt.splice(indexx,1,repuestoArrrayelement);
                }

          }else{
            console.log("No existe el repuesto en el listado, se añade");
            this.listRepuestoOt.push(repuestoArrrayelement);
          }
        /** */

        //console.log("listado de repuestos::: " +JSON.stringify(this.listRepuestoOt));
        this.adicional1=false;

        /** buscar y setar valor a listado */
        //console.log(":::::dataList->:::::.."+ this.dataSource.data.length)
        const repuestoFidn = this.dataSource.data.find(
            (item) => item.id == repuestoArrrayelement.idRepuesto
          );     
         // console.log(":::::Repuesto encontrado->:::::.."+ JSON.stringify(repuestoFidn))
          let index=this.dataSource.data.indexOf(repuestoFidn)
         // console.log(":::::Repuesto encontrado index->:::::.."+ JSON.stringify(index))
          let repuestonuevoVal:any=repuestoFidn;
          repuestonuevoVal.cantidad=repuestoArrrayelement.unidades;
          repuestonuevoVal.adicional=repuestoArrrayelement.adicional;

          if (index !== -1) {
            this.dataSource.data[index] = repuestonuevoVal;
        }
       // console.log(":::::Nuevo Repuesto en el index->:::::.."+ JSON.stringify(this.dataSource.data[index]));
          
    }

    deleteRepuestoArray(element){
       // console.log("listado de repuestos::: " +JSON.stringify(this.listRepuestoOt));
        console.log("Recibe el elemento a borrar::::-"+JSON.stringify(element));
        const repuestoFidn = this.listRepuestoOt.find(
            (item) => item.idRepuesto == element.id
          );
         // console.log(":::::Repuesto encontrado->:::::.."+ JSON.stringify(repuestoFidn))
          let index=this.listRepuestoOt.indexOf(repuestoFidn)
         // console.log(":::::Repuesto encontrado index->:::::.."+ JSON.stringify(index))
          if (index !== -1) {
            this.listRepuestoOt.splice(index,1);
           
            const repuestoFidn2 = this.dataSource.data.find(
                (item) => item.id == element.id
              ); 
         //   console.log(":::::Repuesto encontrado2->:::::.."+ JSON.stringify(repuestoFidn2))
          let index2=this.dataSource.data.indexOf(repuestoFidn)
         // console.log(":::::Repuesto encontrado index2->:::::.."+ JSON.stringify(index2))
          let repuestonuevoVal2:any=repuestoFidn2;
          repuestonuevoVal2.cantidad='';
          repuestonuevoVal2.adicional=false;

          if (index !== -1) {
            this.dataSource.data[index] = repuestonuevoVal2;
           element=null;

         }
        }
       // console.log("listado de repuestos lueg de borrar::: " +JSON.stringify(this.listRepuestoOt));
          
    }

    saveAllArrayRepuesto(){
        console.log("listado de repuestos::: " +JSON.stringify(this.listRepuestoOt));
        if(this.listRepuestoOt !=null && this.listRepuestoOt.length>0)
        this.dialogRef.close(this.listRepuestoOt);
    }

    searchRepuesto() {
        let listPageParameter = this.searchData(
            this.filtersR,
            this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
            this.userService.getHeader(),
            this.valueFilter
        );

        this.repuestoService
            .findEntriesRepuesto(listPageParameter)
            .subscribe({
                next: (data: Repuesto[]) => {
                    // console.log('data consultada '+ JSON.stringify(data));
                    this.dataList = data;
                    //Se inicializa el dataSource
                    this.dataSource = new MatTableDataSource<Repuesto>(
                        data
                    );
                },
                error: (err) => {
                    this.dataList = [];
                    this.dataSource = new MatTableDataSource<Repuesto>([]);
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
        this.repuestoService
            .countRepuesto(listPageParameter)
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
    console.log('data parameter countRepuestosPorTipoVehiculo '+ JSON.stringify(parametro));
    if(parametro){
        this.repuestoService
                .countBuscarRepuesto(parametro)
                .subscribe({
                    next: (data: string) => {
                        console.log('data consultada countRepuestosPorTipoVehiculo '+(data));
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

    edit(e: any) {
        console.log("ELEMENT que llega ..: "+ JSON.stringify(e));
        console.log("Comparando ... ID que LLEga:"+e.id+" IDREPUESTO="+this.idRepuesto)
        if (this.idRepuesto===e.id || this.idRepuesto===null){
            if(!e.editable){
            e.editable = !e.editable;
            this.idRepuesto=e.id;
            this.elementold=e;
            e.isDisabled=false;
            console.log("element queda LLEga:"+JSON.stringify(e))
            //this.isDisabled=false;
        }
        }else{
            if(!e.editable){
            this.idRepuesto=e.id;
            //this.elementold.cantidad="";
            this.elementold.editable=false;
            e.editable = !e.editable;
            this.isDisabled=true;
            this.elementold=e;
            console.log("element queda ELSE:"+JSON.stringify(e))
        }
        }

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
        tipoCombustible:TipoCombustible,
        categoriaTallerId:JSON.parse(localStorage.getItem('authenticatedData')).catTallerIdRep
                       

    }

    if(!parametro.marcaId && !parametro.serieId && !parametro.sistemaId && !parametro.subsistemaId
        && !parametro.clase && !parametro.tipoCombustible){
    console.log("todos los filtro adicionales son nulos")

    this.pageIndex='0'
    this.pageSize='10'
    this.totalRecords = String(this.getTotalData());
    this.paginacionfiltroavanzado=false;
        this.searchRepuesto()
    }else{
    this.paginacionfiltroavanzado=true;
    this.repuestoService.buscarRepuesto(parametro).subscribe({
        next: (data: Repuesto[]) => {
            // console.log('data consultada '+ JSON.stringify(data));
                    this.dataList = data;
                    //Se inicializa el dataSource
                    this.dataSource = new MatTableDataSource<Repuesto>(
                        data
                    );

        },
        error: (err) => {
            this.dataList = [];
            this.dataSource = new MatTableDataSource<Repuesto>([]);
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
                        filtro:'',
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
                    this.repuestoService.buscarRepuesto(parametrof).subscribe({
                        next: (data: Repuesto[]) => {
                            // console.log('data consultada '+ JSON.stringify(data));
                                    this.dataListD = data;
                                    //Se inicializa el dataSource
                                    this.dataSource = new MatTableDataSource<Repuesto>(
                                        data
                                    );
                                   
                        },
                        error: (err) => {
                            this.dataListD = [];
                            this.dataSource = new MatTableDataSource<Repuesto>([]);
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

    this.repuestoService.buscarRepuesto(parametro).subscribe({
        next: (data: Repuesto[]) => {
            // console.log('data consultada '+ JSON.stringify(data));
                    this.dataList = data;
                    //Se inicializa el dataSource
                    this.dataSource = new MatTableDataSource<Repuesto>(
                        data
                    );

        },
        error: (err) => {
            this.dataList = [];
            this.dataSource = new MatTableDataSource<Repuesto>([]);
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
    this.filtersR = new Array<FilterController>();
    this.filtersR.push(
        new FilterController('aprobado', booleanOptions, null, FilterTypeOptions.INPUT, 'aprobado', false,
            ['true'], SmnetDefaultSelector.EQUALS)
    );

}

onChange(e) {
  // alert(e.checked);
    this.adicional1=e.checked
  }

}
