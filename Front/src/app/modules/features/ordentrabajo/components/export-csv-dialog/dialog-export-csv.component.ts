import { SelectionModel } from '@angular/cdk/collections';
import { Component, OnInit, ViewChild } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';
import { MatDialogRef } from '@angular/material/dialog';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { UserService } from 'app/core/user/user.service';
import { Entidad } from 'app/modules/features/entidad/models/entidad.model';
import { ShowDtoEntidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { EntidadotService } from 'app/modules/features/entidadot/services/entidadot.service';
import { PresupuestoService } from 'app/modules/features/presupuesto/services/presupuesto.service';
import { CategoriaRol, CategoriaRolApi } from 'app/modules/features/rol/models/rol.model';
import { ShowDtoUsuario, Usuario } from 'app/modules/features/usuario/models/usuario.model';
import { UsuarioService } from 'app/modules/features/usuario/services/usuario.service';
import { Vehiculo } from 'app/modules/features/vehiculo/models/vehiculo.model';
import { VehiculoService } from 'app/modules/features/vehiculo/services/vehiculo.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { DataFilterTypeOptionInterface, FilterController, FilterItem, FilterTypeOptions, SmnetDefaultSelector } from 'app/shared/lazydatamodel/models/filter.model';
import { environment } from 'environments/environment';
import moment from 'moment';
import { EstadoOTReporteCsvEnum, GenerarReporteParameter, TipoReporteEnum } from '../../models/tiporeporte.model';
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import { MediaService } from 'app/shared/media/media.service';
import { saveAs } from 'file-saver';

// import { Observable } from 'rxjs/internal/Observable';

// import { Observable } from 'rxjs/internal/Observable';
// import 'rxjs/add/observable/forkJoin';
// import { forkJoin } from 'rxjs/internal/observable/forkJoin';
// import { of } from 'rxjs';


@Component({
    selector: 'app-dialog-export-csv-form',
    templateUrl: 'dialog-export-csv.component.html',
})
export class ExportCsvDialog extends Base implements OnInit {
    constructor(
        public dialogRef: MatDialogRef<ExportCsvDialog>,
        public userService: UserService,
        private formBuilder: FormBuilder,
        private presupuestoService: PresupuestoService,
        private ordenTrabajoService: OrdenTrabajoService,
        private mediaService: MediaService,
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

    tipoReporteEnum = TipoReporteEnum;

    tipo: TipoReporteEnum = null;

    estadoReporteOTEnum = EstadoOTReporteCsvEnum;

    estadoReporte: EstadoOTReporteCsvEnum = null

    /** Lista de usuarios segun paginacion */
    dataList: Vehiculo[] = new Array();

    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<Vehiculo>();

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    userApp: Usuario;

    entidadFilterList: DataFilterTypeOptionInterface[] = [];

    startDate = new FormControl(new Date())
    endDate = new FormControl(new Date());

    maxDate: Date;
    minDate: Date;

    selectEntidad = new Array<number>();
 
    getRoleCategory() {
        return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
    }

    getUserId() {
        return JSON.parse(localStorage.getItem('authenticatedData')).userId;
    }

    getEntidadIdEnCoreOt() {
        return JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreOT;
    }

    getEntidadIdEnCoreEntidad() {
        return JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreEntidad;
    }

    getTallerIdEnCoreOT() {
        return JSON.parse(localStorage.getItem('authenticatedData')).tallerIdEnCoreOT;
    }

    /**   FIN BLOQUE DE LISTA DE PERMISOS */
    //Se inicializa lista de permisos
    ngOnInit(): void {
        
        this.initForm();
    }

    initForm() {
        //Fecha final actual menos un dia
        let currentYear = new Date();
        // this.ejemploList.push('Prueba');
        this.dataForm = this.formBuilder.group({
            estadoReporte: [null, Validators.required],
            entidad: [null, Validators.required],
            fechaInicio: [new Date( new Date().getDate() - 15 ), Validators.required],
            fechaFin: [new Date( new Date().setDate(new Date().getDate()-1) ), Validators.required],
            sobreescribir: [false]
        });
        this.dataForm.get('fechaFin').setValue(new Date( new Date().setDate(new Date().getDate()-1) ));
        this.dataForm.get('fechaInicio').setValue(new Date( new Date().setDate(new Date().getDate()-15) ));

        //Restar un dia a la fecha actual en el dataForm del campo de fecha fin
        this.maxDate = new Date(new Date().setDate(new Date().getDate()-1));

        //Fecha inicial desde 2000
        this.minDate = new Date(2000, 0, 1);
        this.findAllEntidad();
    }


    findAllEntidad() {
        this.presupuestoService.findAllEntidad().subscribe({
            next: (data: Entidad[]) => {
                console.log('lista entidad : '+JSON.stringify(data));
                for (let item of data) {
                    this.entidadFilterList.push({
                        code: item.id.toString(),
                        message: item.nombre,
                    });
                }
                this.entidadFilterList.unshift({
                    code: "TODAS",
                    message: "Todas",
                });
                //
            },
            error: (err) => {
                this.entidadFilterList = [];
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });

    }

    onChange($event: String){
        console.log('cambioCategoria :'+$event);
      
        
      }

    async search() {
        if (this.dataForm.valid) {
            console.log('tipo : '+this.tipo);
            let inputOptions = this.getInputSelector();
            let dateOptions = this.getDateSelector();
            let arrayOptions = this.getArraySelector();
            //Variables del formulario
            let estadoReporte = this.dataForm.get('estadoReporte').value;
            let entidad = this.dataForm.get('entidad').value;
            let fechaInicio = this.convertDate( this.dataForm.get('fechaInicio').value );
            let fechaFin = this.convertDate( this.dataForm.get('fechaFin').value );
            let sobreescribir = this.dataForm.get('sobreescribir').value;
            let tipo: string = '';
            let filterList = new Array<FilterItem>();
            let filter: FilterItem;


            if(estadoReporte == 'ABIERTAS'){
                tipo = 'ABIERTAS';
                this.filters.push(
                    new FilterController('Fecha Creación', dateOptions, null, FilterTypeOptions.CALENDAR, 'creacion', false, 
                    [fechaInicio, fechaFin], SmnetDefaultSelector.BETWEEN)
                );
                // filter.condition = SmnetDefaultSelector.BETWEEN;
                // filter.value = [fechaInicio, fechaFin].toString();
                // filter.field = 'creacion';
                filterList.push( { condition: SmnetDefaultSelector.BETWEEN, value: [fechaInicio, fechaFin].toString(), field: 'creacion' } );
            } else if(estadoReporte == 'CERRADAS'){
                tipo = 'CERRADAS';
                this.filters.push(
                    new FilterController('Fecha Cierre', dateOptions, null, FilterTypeOptions.CALENDAR, 'cierre', false,
                    [fechaInicio, fechaFin], SmnetDefaultSelector.BETWEEN)
                );
                filterList.push( { condition: SmnetDefaultSelector.BETWEEN, value: [fechaInicio, fechaFin].toString(), field: 'cierre'} );
                // filter.condition = SmnetDefaultSelector.BETWEEN;
                // filter.value = [fechaInicio, fechaFin].toString();
                // filter.field = 'cierre';
                // filterList.push( filter );
            }
            //Filtro de entidad
            this.filters.push(
                new FilterController('Entidad', arrayOptions, this.entidadFilterList, FilterTypeOptions.MULTIPLESELECT, 'entidadId', false,
                [entidad], SmnetDefaultSelector.EQUAL)
            );
            // filter.condition = SmnetDefaultSelector.EQUAL;
            // filter.value = entidad;
            // filter.field = 'entidad';
            filterList.push( { condition: SmnetDefaultSelector.EQUALS, value: [this.selectEntidad].toString(), field: 'entidadId' } );
            // console.log('filtros : '+JSON.stringify(this.filters));
            console.log('filtros : '+JSON.stringify(filterList));
    
            let parameter: GenerarReporteParameter = {
                tipoReporte: tipo,
                entidad: entidad,
                filterList: filterList,
                fechaInicio: fechaInicio,
                fechaFin: fechaFin,
                sobreescribir: sobreescribir
            }

            let data = await this.ordenTrabajoService.generarReporte(parameter)
                .subscribe({
                    next: (data: any) => {
                        this.log(`${data.message}`, LoggingLevel.debug);
                        // this.log("DATA.....")
                        // this.log(`${JSON.stringify(data)}`);
                        if( data == null ) {
                            this.message('No se pudo generar el reporte', 'error');
                        } else if( data.reporteOK == false ) {
                            this.message(data.error, 'error');
                        } else {
                            if( data.avance == null) {
                                this.message('Esperando... Avance nulo', 'error');
                            } else 
                                if( data.avance < 100 ) {
                                    this.message(`El reporte se está generando, avance: ${data.avance}%`, 'info');
                                } else {
                                    this.message('Reporte generado correctamente', 'success');
                                    this.download(data.reporteCodigoMedia);
                                }
                        }
                    }, error: (err) => {
                        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                        this.message(`${err.errorDescription}`, 'error');
                    }
                });

           this.message(`Por favor espere mientras procesa la información`, 'info');
            this.onCerrar();
        //    .subscribe({
        //         next: (data: any) => {
        //             console.log('data : '+JSON.stringify(data));
        //         },
        //         error: (err) => {
        //             this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
        //             this.message(`${err.errorDescription}`, 'error');
        //         }
        //     });
                // this.log(`data : ${JSON.stringify(data)}`, LoggingLevel.info);


        } else {
            this.message('Formulario inválido', 'error');
        }
    }

    convertDate( date: Date) {
        return moment( date ).format(`YYYY-MM-DDTHH:mm:ss`);
    }

    download(archivoCode: string) {
        this.mediaService.descargaArchivoCode(archivoCode).subscribe((response: any)=> {
           // next: (data: Archivo[]) => {
            let blob:any = new Blob([response], { type: 'text/csv; charset=utf-8' });
			let url = window.URL.createObjectURL(blob);
            //url= url.replace("blob:","");
			//window.open(url);
			saveAs(blob, archivoCode + ".csv");
            console.log('Se ha descargado correctamente!! '+url);	}),
          //  },
          /*  error: (err) => {
                this.message(`${err.errorDescription}`, 'error');
            },*/
            (error: any) => console.log('Error downloading the file'),
			() => console.info('File downloaded successfully');
       // });
    }

    onCerrar(): void {
        this.dialogRef.close();
    }
}
