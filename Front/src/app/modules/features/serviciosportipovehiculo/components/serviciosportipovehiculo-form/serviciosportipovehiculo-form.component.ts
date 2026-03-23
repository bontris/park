import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { Servicio } from '../../../servicio/models/servicio.model';
import { TipoVehiculo } from '../../../tipovehiculo/models/tipovehiculo.model';

import { ServiciosPorTipoVehiculo, ShowDtoServiciosPorTipoVehiculo } from '../../models/serviciosportipovehiculo.model';
import { ServiciosPorTipoVehiculoService } from '../../services/serviciosportipovehiculo.service';
import { ServicioService } from '../../../servicio/services/servicio.service';
import { TipoVehiculoService } from 'app/modules/features/tipovehiculo/services/tipovehiculo.service';
import { UserService } from 'app/core/user/user.service';
import { FilterController, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
import { ServiciosDialogComponent } from '../servicios-dialog/servicios-dialog.component';
import { MatDialog } from '@angular/material/dialog';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-serviciosportipovehiculo-form',
  templateUrl: './serviciosportipovehiculo-form.component.html'
})
export class ServiciosPorTipoVehiculoFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private serviciosportipovehiculoService: ServiciosPorTipoVehiculoService,
    private router: Router,
    private route: ActivatedRoute,
    private servicioService: ServicioService,
    private tipovehiculoService: TipoVehiculoService,
    private userService: UserService,
    public dialog: MatDialog,
    private serviciosService:ServicioService,
    

  ) { 
  	super();
  }

  /**temporal  */
/** Contendra la configuracion de los campos por los que se van a realizar la busqueda avanzada */
filters = new Array<FilterController>();
  
/** Realiza la paginacion de la tabla */
pagination: SmPagination;

/** Indice de la pagina */
pageIndex: string = '0';

/** Numero de registros por pagina */
pageSize: string = '100';

/** Total de registros */
totalRecords: string = '0';
/** Indica el orden de los datos por direccion y por campo */
sortColumn: { direction: string; active: string } = {
  direction: 'DESC',
  active: 'id',
}; 

valueFilter: string = null;


/**---- */


  id!: number;
  
  isAddMode!: boolean;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  /** Lista de Servicio */
  servicioList: Servicio[] = [];

  /** Servicio seleccionado */
  servicioSelectValue: Servicio;

   /** Lista de TipoVehiculo */
   tipoVehiculoList: TipoVehiculo[] = [];

   /** TipoVehiculo seleccionado */
   tipoVehiculoSelectValue: TipoVehiculo;

   public filteredList = this.tipoVehiculoList.slice();
  
    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
	    this.id = this.route.snapshot.params['id'];
	    
	    this.isAddMode = !this.id;
	
	    // Consulta los datos necesarios para el formulario
	    this.initForm();
	
	    //Se inicializa el formulario
	    this.createForm();   
    }
    
  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
            tipoVehiculo: [null,Validators.required],
            servicio: [null,Validators.required],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  async initForm() {
    //Busca el registro
    //await this.findAllServicios();
    //Busca el registro
    await this.findAllTipoVehiculo();

    this.delay(250).then(any=>{
      //Busca el registro
      this.findServiciosPorTipoVehiculo();
      });
    
    
    //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
    // Agregar async al metodo:      async initForm() {
    // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
  }

  goBack() {
    this.router.navigate(['/serviciosportipovehiculo/serviciosportipovehiculo']);
  }
  
  onSubmit() {
    if (this.dataForm.invalid) {
      this.message('Formulario invalido. Debe llenar todos los campos','error');
      return;
    }
    this.saveData();
  }
  
  /***************************************************************************************************************
   *                                          Consultas
   **************************************************************************************************************/ 
   
  /** Consulta la data del componente */
  findServiciosPorTipoVehiculo() {
    if (this.id) {
      this.serviciosportipovehiculoService.findServiciosPorTipoVehiculo(this.id).subscribe({
        next: (data: ShowDtoServiciosPorTipoVehiculo) => {
          this.dataForm.patchValue({ 
            ...data,
          });
         
          const tipoVehiculoSelectValue = this.tipoVehiculoList.find(
            (item) => item.id == data.tipoVehiculo.id
          );          
          this.dataForm.get('tipoVehiculo').setValue(tipoVehiculoSelectValue);
          const servicioSelectValue=data.servicio;
          this.dataForm.get('servicio').setValue(servicioSelectValue);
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
    console.log('saveData ServiciosPorTipoVehiculo **************');
    if( this.isAddMode ) {
      this.serviciosportipovehiculoService.saveServiciosPorTipoVehiculo(this.dataForm.value)
      .subscribe( {
        next: (data: ServiciosPorTipoVehiculo) => {
          this.router.navigate(['/serviciosportipovehiculo/serviciosportipovehiculo']);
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
            this.serviciosportipovehiculoService.updateServiciosPorTipoVehiculo(this.id, this.dataForm.value).subscribe({
                next: (data: ServiciosPorTipoVehiculo) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/serviciosportipovehiculo/serviciosportipovehiculo']);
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
  /** Busca todos los Sistemas */
  findAllServicios() {
    console.log('findAllServicios..');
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

  this.servicioService.findEntriesServicio(listPageParameter).subscribe({
      next: (data: Servicio[]) => {
          // console.log('data consultada '+ JSON.stringify(data));
          this.servicioList = data;
          //Se inicializa el dataSource
       
      },
      error: (err) => {
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
      },
  });
}
/** Busca todos los SubSistemas */
findAllTipoVehiculo() {
  console.log('findAllTipoVehiculo..');
  this.tipovehiculoService.findAllTipoVehiculo().subscribe({
    next: (data: TipoVehiculo[]) => {
        // console.log('data consultada '+ JSON.stringify(data));
        this.tipoVehiculoList = data;
        this.filteredList=this.tipoVehiculoList;
        //Se inicializa el dataSource
     
    },
    error: (err) => {
        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
        this.message(`${err.errorDescription}`, 'error');
    },
});
}

element: any;
listServicios() {
    const dialogRef = this.dialog.open(ServiciosDialogComponent, {
      width: '70%', minWidth: '70vw', maxHeight: '95vh'
    });

    dialogRef.afterClosed().subscribe((result) => {
        console.log('The dialog was closed');
        this.element = result;
        if(result !=null || result !=undefined)
        this.dataForm.get('servicio').setValue(this.element);
        
    });
}
  
async delay(ms: number) {
  await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("Delay 250ms"));
}

}
