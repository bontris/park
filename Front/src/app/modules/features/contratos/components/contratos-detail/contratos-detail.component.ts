import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { MatTableDataSource } from '@angular/material/table';
import { Router, ActivatedRoute } from '@angular/router';
import { UserService } from 'app/core/user/user.service';
import { OrdenTrabajoService } from 'app/modules/features/ordentrabajo/services/ordentrabajo.service';
import { CategoriaPresupuesto, EstadoPresupuesto, Presupuesto } from 'app/modules/features/presupuesto/models/presupuesto.model';
import { PresupuestoService } from 'app/modules/features/presupuesto/services/presupuesto.service';
import { ReportePrincipalService } from 'app/modules/features/reportes/services/reporte-principal.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
import { environment } from 'environments/environment';
import { first } from 'rxjs';
import Swal from 'sweetalert2';
import { Contratos } from '../../models/contratos.model';
import { ContratosService } from '../../services/contratos.service';

@Component({
  selector: 'app-contratos-detail',
  templateUrl: './contratos-detail.component.html',
  styleUrls: ['./contratos-detail.component.scss']
})
export class ContratosDetailComponent extends Base implements OnInit {


  constructor(
    private formBuilder: FormBuilder,
    private contratoService: ContratosService,
    private presupuestoService: PresupuestoService,
    private router: Router,
    private route: ActivatedRoute,
    public userService: UserService,
    private reporteService:ReportePrincipalService,
    private ordenTrabajoService: OrdenTrabajoService,
  ) {
    super();
   }


  id!: number;

  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;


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
  ,'valorReservado'
  ,'valorCerrado'
  //,'estado'

];



isEntidad:boolean = false;
isTaller:boolean = false;

totalPresu:number
totalReservado:number
totalCerrado:number

  /** Objeto para guardar el ENUM CategoriaPresupuesto del campocategoria. Se utiliza para mostrar etiqueta de ENUM */
  categoriaPresupuestoEnum = CategoriaPresupuesto;

  /** Objeto para guardar el ENUM EstadoPresupuesto del campoestado. Se utiliza para mostrar etiqueta de ENUM */
  estadoPresupuestoEnum = EstadoPresupuesto;

    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
	    this.id = this.route.snapshot.params['id'];

      // busca registro presupuesto
      this.findPresupuesto()

	    // Consulta los datos necesarios para el formulario
	    this.initForm();

	    //Se inicializa el formulario
	    this.createForm();
    }

  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
            codigo: [''],
            descripcion: [''],
            fechaInicio:[],
            fechaFin:[],
            categoria: [null],
            estado: [null],
            entidad: [null],
            taller: [null],
            valorPresupuesto: [null],
            notas: [null],
            presupuesto:[null],
            activo:[null],
            correosNotificacion:[null]


    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findContrato();



  }

  /** Consulta la data del componente */
  findContrato() {
    if (this.id) {
      this.contratoService.findContrato(this.id).subscribe({
        next: (data: Contratos) => {
          this.dataForm.patchValue({
            ...data
          });
          this.getPresupuestosTotales();

        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/contratos/contratos']);
  }

  /** Consulta la data del componente */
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

    search(flag:boolean) {
      //this.filtersSetting()
    if(flag==true){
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
    }



  filtersSetting(): void {
    let stringOptions = this.getStringSelector();

    console.log(' filtersSetting --presupuesto ' +this.id );
    this.filters.push(
      new FilterController('contratoId', stringOptions, null, FilterTypeOptions.MULTIPLESELECT, 'contratoId', false,
      [this.id.toString()], SmnetDefaultSelector.EQUALS)
      );

}

consultarCategoria(categoria: String){
  console.log('consultarCategoria:::> '+categoria);
  if(categoria === 'ENTIDAD'){
    this.isEntidad = true;
    this.isTaller = false;
  }else if(categoria === 'TALLER'){
    this.isEntidad = false;
    this.isTaller = true;
  }else{
    this.isEntidad = false;
    this.isTaller = false;
  }
}

/** Metodo encargado de exportar la data a excel */
async exportAsExcel() {
  let totalRecordsExporter: number = Number(this.totalRecords);

  this.exportToExcel(
      await this.presupuestoService.getExportAll(totalRecordsExporter, this.sortColumn, this.filters),
      'Datos Presupuesto',
  );
}

irEditar(){
  console.log("irEditar  "+this.router.url)
  if( this.id !== null && this.id !== undefined ){

      this.router.navigate([`contratos/contratos/edit/${this.id}`]);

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

  /***************************************************************************************************************
   *                                          METODOS PARA LOS MENSAJES
   **************************************************************************************************************/

  /** Mensaje para los errores */
  getMessageError(message: string) {
    Swal.fire({
      title: message,
      icon: "error",
      timer: environment.timer,
      timerProgressBar: environment.timerProgressBar,
      showCancelButton: environment.showCancelButton,
      showConfirmButton: environment.showConfirmButton
    });
  }

  /** Permite obtener la data del componente hijo al componentes padre del filtro */
onFilterValue(event) {
  this.valueFilter = event;
  }

}
