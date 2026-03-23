import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatDialog } from '@angular/material/dialog';
import { MatTableDataSource } from '@angular/material/table';
import { Router, ActivatedRoute } from '@angular/router';
import { UserService } from 'app/core/user/user.service';
import { Categoriataller } from 'app/modules/features/categoriataller/models/categoriataller.model';
import { Entidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { OrdenTrabajoService } from 'app/modules/features/ordentrabajo/services/ordentrabajo.service';
import { CategoriaPresupuesto, EstadoPresupuesto, Presupuesto } from 'app/modules/features/presupuesto/models/presupuesto.model';
import { PresupuestoService } from 'app/modules/features/presupuesto/services/presupuesto.service';
import { ReportePrincipalService } from 'app/modules/features/reportes/services/reporte-principal.service';
import { Tallerot } from 'app/modules/features/tallerot/models/tallerot.model';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
import { delay } from 'lodash';
import Swal from 'sweetalert2';
import { Contratos } from '../../models/contratos.model';
import { ContratosService } from '../../services/contratos.service';
import { DetailPresupuestoDialogComponent } from '../detail-presupuesto-dialog/detail-presupuesto-dialog.component';
import { FormPresupuestoDialogComponent } from '../form-presupuesto-dialog/form-presupuesto-dialog.component';

@Component({
  selector: 'app-contratos-form',
  templateUrl: './contratos-form.component.html',
  styleUrls: ['./contratos-form.component.scss']
})
export class ContratosFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private contratoService: ContratosService,
    private presupuestoService: PresupuestoService,
    private router: Router,
    private route: ActivatedRoute,
    private userService:UserService,
    public dialog: MatDialog,
    private reporteService:ReportePrincipalService,
    private ordenTrabajoService: OrdenTrabajoService,
  ) {
  	super();
  }


  id!: number;

  isAddMode!: boolean;

  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  dataFormpresuesto!: FormGroup;



  /** Objeto para guardar el ENUM CategoriaPresupuesto del campocategoria. Se utiliza para cargar COMBO */
  categoriaPresupuestoEnum = CategoriaPresupuesto;

  /** Objeto para guardar el ENUM EstadoPresupuesto del campoestado. Se utiliza para cargar COMBO */
  estadoPresupuestoEnum = EstadoPresupuesto;

  entidadList: Entidadot[];
  tallerList: Tallerot[];
  contratoActual:Contratos;


  isEntidad: boolean=false;
  isTaller: boolean=false;
  presupuesto: boolean=false;
  presupuestoactual:Presupuesto=null


  totalPresu:number
  totalReservado:number
  totalCerrado:number

   /** Etiquetas para el dialogo de eliminar un registro */
   labelDialogConfirm: string = 'Aceptar';
   labelDialogCancel: string = 'Cancelar';
   labelTableDelete: string = 'Eliminar';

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
pageSize: string = '250';

/** Total de registros */
totalRecords: string = '0';

/** Mostrar el contenedor del filtro dinamico */
filterIsVisible: boolean = false;

/** Valor del  filtro de busqueda este corresponde al input */
valueFilter: string = null;

/** Titulo del encabezado de la tabla */
title: string = 'Contrato';

/** Indica si aparece o no el botón para crear un registro de la tabla */
isCAnBeCreated: boolean = false;

/** Lista de usuarios segun paginacion */
dataList: Presupuesto[] = new Array();

dataSourcePre=new MatTableDataSource<Presupuesto>();



/** Indica el orden de los datos por direccion y por campo */
sortColumn: { direction: string; active: string } = {
    direction: 'DESC',
    active: 'id',
};

displayedColumnsPre: string[] = [
  'categoria'
  ,'taller'
  ,'entidad'
  ,'valorPresupuesto'
 // ,'estado'
  , 'action'
];


    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {

	    this.id = this.route.snapshot.params['id'];

	    this.isAddMode = !this.id;

      console.log("isAddMode",this.isAddMode)
      if(this.isAddMode){
        this.presupuesto=false
      }else{
        this.presupuesto=true
      }

	    // Consulta los datos necesarios para el formulario
	    this.initForm();

	    //Se inicializa el formulario
	    this.createForm();


    }

  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
            codigo: ['',Validators.required],
            descripcion: ['', Validators.required],
            fechaInicio:[],
            fechaFin:[],
            activo:[null],
            correosNotificacion:[null, Validators.required,Validators.email]

    });

  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findContrato();

  }

  goBack() {
    this.router.navigate(['/contratos/contratos']);
  }

  onSubmit() {
    if (this.dataForm.invalid) {
      this.message('Formulario invalido', 'error');
      return;
    }
    this.saveData();
  }

  /***************************************************************************************************************
   *                                          Consultas
   **************************************************************************************************************/

  /** Consulta la data del componente */
  findContrato() {
    if (this.id) {
      this.contratoService.findContrato(this.id).subscribe({
        next: (data: Contratos) => {
          this.dataForm.patchValue({
            ...data,
          });
          this.contratoActual=data
          this.findPresupuesto();

          this.getPresupuestosTotales();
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

  saveData() {
    console.log('saveData Categoriataller **************');
    if( this.isAddMode ) {
      this.contratoService.saveContrato(this.dataForm.value)
      .subscribe( {
        next: (data: Contratos) => {
          this.router.navigate(['/contratos/contratos']);
          this.message('Registro creado con éxito');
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
            this.contratoService.updateContratos(this.id, this.dataForm.value).subscribe({
                next: (data: Contratos) => {

                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/contratos/contratos']);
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


  /** Consulta la data del componente editar */
  findPresupuesto() {
    this.filtersSetting()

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

        this.presupuestoService.findEntriesPresupuesto(listPageParameter).subscribe({
            next: (data: Presupuesto[]) => {
                 console.log('data consultada ',data);
                  this.dataList = data;
                  this.dataSourcePre = new MatTableDataSource<Presupuesto>(data)
            },
            error: (err) => {
                this.dataList = [];

                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });

    }
/** Permite obtener la data del componente hijo al componentes padre del filtro */
onFilterValue(event) {
  this.valueFilter = event;
  }

  searchPre() {
      //this.filtersSetting()
    console.log('entra a buscar presupuestos con el texto:::'+this.valueFilter)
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
  
          this.presupuestoService.findEntriesPresupuesto(listPageParameter).subscribe({
              next: (data: Presupuesto[]) => {
                   console.log('data consultada '+ JSON.stringify(data));
                    this.dataList = data;
                    this.dataSourcePre = new MatTableDataSource<Presupuesto>(data)
  
              },
              error: (err) => {
                  this.dataList = [];
  
                  this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                  this.message(`${err.errorDescription}`, 'error');
              },
          });
  
    }

  filtersSetting(): void {
    let stringOptions = this.getStringSelector();

    console.log(' filtersSetting --presupuesto ' +this.id );
    this.filters.push(
      new FilterController('contratoId', stringOptions, null, FilterTypeOptions.MULTIPLESELECT, 'contratoId', false,
      [this.id.toString()], SmnetDefaultSelector.EQUALS)
      );

}

addPresupuesto(){

  const dialogRef = this.dialog.open(FormPresupuestoDialogComponent, { data:[this.contratoActual], width: '90%', minWidth: '90vw', maxHeight: '85vh' });
            dialogRef.afterClosed().subscribe(result => {
            if(result) {
                console.log("Dialog elemento que llega ..: "+ JSON.stringify(result));
                    this.findPresupuesto();
        }
    });


}
/** Metodo de eliminar un registro */
delete( presupuesto: Presupuesto) {
  Swal.fire({
    title: this.labelTableDelete,
    text: `¿Desea eliminar Registro ${presupuesto.id}?`,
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
      this.presupuestoService.deletePresupuesto(presupuesto.id).subscribe({
                next: (data) => {
                    this.findPresupuesto();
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

editarPresupuesto( presupuesto: Presupuesto) {

  const dialogRef = this.dialog.open(FormPresupuestoDialogComponent, { data:[this.contratoActual,presupuesto], width: '90%', minWidth: '90vw', maxHeight: '85vh' });
            dialogRef.afterClosed().subscribe(result => {
            if(result) {
                console.log("Dialog elemento que llega ..: "+ JSON.stringify(result));
                this.findPresupuesto();
        }
    });

}

mostrarPresupuesto( presupuesto: Presupuesto) {

  const dialogRef = this.dialog.open(DetailPresupuestoDialogComponent, { data:presupuesto.id, width: '90%', minWidth: '90vw', maxHeight: '85vh' });
            dialogRef.afterClosed().subscribe(result => {
            if(result) {
                console.log("Dialog elemento que llega ..: "+ JSON.stringify(result));
                this.findPresupuesto();
        }
    });

}

/** Metodo encargado de exportar la data a excel */
async exportAsExcel() {
  let totalRecordsExporter: number = Number(this.totalRecords);

  this.exportToExcel(
      await this.presupuestoService.getExportAll(totalRecordsExporter, this.sortColumn, this.filters),
      'Datos Presupuesto',
  );
}

irDetalle(){
  console.log("irDetalle  "+this.router.url)
  if( this.id !== null && this.id !== undefined ){

      this.router.navigate([`contratos/contratos/show/${this.id}`]);

  }

}

getPresupuestosTotales() {
  let parametrosC={
    'tipoDatos':'PRESUPUESTO_POR_CONTRATOID',

    'contratoId':this.id
  }

  console.log ("Entra a los reportes principal GRAFICO ! BARRAS ::presupuestoContrato ",parametrosC);

  this.reporteService.reportePrincipal(parametrosC).subscribe({
      next: (dataReporte: any ) => {
          //console.log("presupuestoTaller dataReporte",dataReporte)
          let entry=dataReporte.data.chartData.chartMultiMap.presupuestoContratoId
          console.log("entry getPresupuetsotoal::",entry)
          let yitems=entry.yItems;
          let valoresPre=new Array();
          console.log(yitems)
          for (var key in yitems) {
            let nombre=key;
            let valor=yitems[key];

            valor.forEach(element =>{
              valoresPre.push(element);
            });

          }
          console.log("valorepre",valoresPre)
          this.totalPresu=valoresPre[0]
          this.totalReservado=valoresPre[1]
          this.totalCerrado=valoresPre[2]
      },
      error: (err) => {
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
      }
    });

}

recalcularPresupuesto(){
  let parametro={
    contratoId:this.id
  }
  this.ordenTrabajoService.actualizaPresupuesto(parametro).subscribe({
    next: (data: any ) => {
        console.log("actualizaPresupuesto ",data)

    },
    error: (err) => {
        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
        this.message(`${err.errorDescription}`, 'error');
    }
  });
  this.message('Se Inició el recálculo de presupuesto para el contrato, espere un momento y vuelva a actualizar la página.');

  this.delay(30000).then(any=>{
    //Busca el registro
   this.getPresupuestosTotales();
     });

}

async delay(ms: number) {
  await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("Delay 250ms"));
}

}
