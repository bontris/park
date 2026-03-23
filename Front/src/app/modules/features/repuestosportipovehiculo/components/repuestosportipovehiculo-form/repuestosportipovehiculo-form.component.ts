import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { Repuesto, ShowDtoRepuesto} from '../../../repuesto/models/repuesto.model';
import { RepuestoService } from '../../../repuesto/services/repuesto.service';
import { TipoVehiculo } from '../../../tipovehiculo/models/tipovehiculo.model';
import { TipoVehiculoService } from '../../../tipovehiculo/services/tipovehiculo.service';
import { UserService } from 'app/core/user/user.service';
import { FilterController, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';

import { RepuestosPorTipoVehiculo, ShowDtoRepuestosPorTipoVehiculo } from '../../models/repuestosportipovehiculo.model';
import { RepuestosPorTipoVehiculoService } from '../../services/repuestosportipovehiculo.service';
import { DatePipe } from '@angular/common';
import { MatDialog } from '@angular/material/dialog';
import { RepuestosDialogComponent } from '../repuestos-dialog/repuestos-dialog.component';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-repuestosportipovehiculo-form',
  templateUrl: './repuestosportipovehiculo-form.component.html',
    providers: [DatePipe]
})
export class RepuestosPorTipoVehiculoFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private repuestosportipovehiculoService: RepuestosPorTipoVehiculoService,
    private router: Router,
    private route: ActivatedRoute,
    private tipoVehiculo: TipoVehiculoService,
    private repuesto: RepuestoService,
    public userService: UserService,
    public dialog: MatDialog,
    private repuestoService: RepuestoService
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

  /** Lista de TipoVehiculo */
  tipoVehiculoList: TipoVehiculo[] = [];

  /** TipoVehiculo seleccionado */
  tipoVehiculoSelectValue: TipoVehiculo;

  /** Lista de Repuesto */
  repuestoList: Repuesto[] = [];

  /** Repuesto seleccionado */
  repuestoSelectValue: Repuesto;

  /**filtro para el combo de seleccion */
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
            tipoVehiculo: [{}, Validators.required],
            repuesto: [null, Validators.required],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  async initForm() {
    //Busca el registro
  await  this.findAllTipoVehiculo();
    //Busca el registro
  //await this.findAllRepuesto();

  /** await 250 */
  this.delay(250).then(any=>{
    //Busca el registro
    this.findRepuestosPorTipoVehiculo();
}   );
   
   
    
  }

  goBack() {
    this.router.navigate(['/repuestosportipovehiculo/repuestosportipovehiculo']);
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
  findRepuestosPorTipoVehiculo() {
    if (this.id) {
      this.repuestosportipovehiculoService.findRepuestosPorTipoVehiculo(this.id).subscribe({
        next: (data: ShowDtoRepuestosPorTipoVehiculo) => {
          this.dataForm.patchValue({ 
            ...data,
          });
        const tipoVehiculoSelect = this.tipoVehiculoList.find(
          (item) => item.id == data.tipoVehiculo.id
          );
        this.repuestoSelectValue=data.repuesto;
        this.dataForm.get('tipoVehiculo').setValue(tipoVehiculoSelect);
        this.dataForm.get('repuesto').setValue(this.repuestoSelectValue);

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
    console.log('saveData RepuestosPorTipoVehiculo **************');
    if( this.isAddMode ) {
      this.repuestosportipovehiculoService.saveRepuestosPorTipoVehiculo(this.dataForm.value)
      .subscribe( {
        next: (data: RepuestosPorTipoVehiculo) => {
          this.router.navigate(['/repuestosportipovehiculo/repuestosportipovehiculo']);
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
            this.repuestosportipovehiculoService.updateRepuestosPorTipoVehiculo(this.id, this.dataForm.value).subscribe({
                next: (data: RepuestosPorTipoVehiculo) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/repuestosportipovehiculo/repuestosportipovehiculo']);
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
  /** Busca todos las series */
  findAllTipoVehiculo() {
    console.log('findAllTipoVehiculo..');
    

  this.tipoVehiculo.findAllTipoVehiculo().subscribe({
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
/** Busca todos las series */
findAllRepuesto() {
  console.log('findAllRepuesto..');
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

this.repuesto.findEntriesRepuesto(listPageParameter).subscribe({
    next: (data: Repuesto[]) => {
        // console.log('data consultada '+ JSON.stringify(data));
        this.repuestoList = data;
        //Se inicializa el dataSource
     
    },
    error: (err) => {
        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
        this.message(`${err.errorDescription}`, 'error');
    },
});
} 

element: any;
listRepuestos() {
    const dialogRef = this.dialog.open(RepuestosDialogComponent, {
      width: '70%', minWidth: '70vw', maxHeight: '95vh'
    });

    dialogRef.afterClosed().subscribe((result) => {
        console.log('The dialog was closed '+result);
        this.element = result;
        if(result !=null || result !=undefined)
        this.dataForm.get('repuesto').setValue(this.element);
        
    });
}

setearCampos(data:any) {
  console.log('The setearCampos');
  const tipoVehiculoSelect = this.tipoVehiculoList.find(
    (item) => item.id == data.tipoVehiculo.id
    );
  this.dataForm.get('tipoVehiculo').setValue(tipoVehiculoSelect);
  const repuestoSelect = this.repuestoList.find(
  (item2) => item2.id == data.repuesto.id
  );
  this.dataForm.get('repuesto').setValue(repuestoSelect);
  console.log('tipoVehiculoSelect:::'+ tipoVehiculoSelect);
  console.log('repuestoSelect::'+ repuestoSelect);
}

  async delay(ms: number) {
    await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("Delay 250ms"));
  }

}
