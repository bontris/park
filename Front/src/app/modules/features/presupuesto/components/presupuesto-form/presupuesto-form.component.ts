import { DatePipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Entidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { Tallerot } from 'app/modules/features/tallerot/models/tallerot.model';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { CategoriaPresupuesto, EstadoPresupuesto, Presupuesto, ShowDtoPresupuesto } from '../../models/presupuesto.model';
import { PresupuestoService } from '../../services/presupuesto.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-presupuesto-form',
  templateUrl: './presupuesto-form.component.html',
  providers: [DatePipe],
})
export class PresupuestoFormComponent extends Base implements OnInit {
  

  constructor(
    private formBuilder: FormBuilder,
    private presupuestoService: PresupuestoService,
    private router: Router,
    private route: ActivatedRoute
  ) { 
  	super();
  }


  id!: number;
  
  isAddMode!: boolean;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;
  
  /** Objeto para guardar el ENUM CategoriaPresupuesto del campocategoria. Se utiliza para cargar COMBO */
  categoriaPresupuestoEnum = CategoriaPresupuesto;

  /** Objeto para guardar el ENUM EstadoPresupuesto del campoestado. Se utiliza para cargar COMBO */
  estadoPresupuestoEnum = EstadoPresupuesto;

  entidadList: Entidadot[];
  tallerList: Tallerot[];

  isEntidad: boolean=false;
  isTaller: boolean=false;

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

      this.searchEntidadOT();
      this.searchTallerOT();
    }
    
  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
            categoria: [null, Validators.required],
            estado: [null],
            entidad: [null],
            taller: [null],
            valorPresupuesto: [null],
            fechaInicio: [Date(), Validators.required],
            fechaFin: [Date(), Validators.required],
            notas: [null],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findPresupuesto();
    
    //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
    // Agregar async al metodo:      async initForm() {
    // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
  }

  goBack() {
    this.router.navigate(['/presupuesto/presupuesto']);
  }
  
  onSubmit() {
    if (this.dataForm.invalid) {
      this.message('Formulario invalido');
      return;
    }
    this.saveData();
  }
  
  /***************************************************************************************************************
   *                                          Consultas
   **************************************************************************************************************/ 
   
  /** Consulta la data del componente */
  findPresupuesto() {
    if (this.id) {
      this.presupuestoService.findPresupuesto(this.id).subscribe({
        next: (data: ShowDtoPresupuesto) => {
          this.dataForm.patchValue({ 
            ...data,
          });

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
    console.log('saveData Presupuesto **************');
    if( this.isAddMode ) {
      this.presupuestoService.savePresupuesto(this.dataForm.value)
      .subscribe( {
        next: (data: Presupuesto) => {
          this.router.navigate(['/presupuesto/presupuesto']);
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
            this.presupuestoService.updatePresupuesto(this.id, this.dataForm.value).subscribe({
                next: (data: Presupuesto) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/presupuesto/presupuesto']);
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
   
  searchEntidadOT() {
    this.presupuestoService.findAllEntidad().subscribe({
        next: (data: Entidadot[]) => {
           // console.log('data consultada searchEntidadOT: '+ JSON.stringify(data));
            this.entidadList = data;
            console.log('lista entidad : '+JSON.stringify(this.entidadList));
        },
        error: (err) => {
            this.entidadList = [];
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });
  }

  searchTallerOT() {
    this.presupuestoService.findAllTaller().subscribe({
        next: (data: Entidadot[]) => {
             console.log('data consultada searchTallerOT: '+ JSON.stringify(data));
            this.tallerList = data;
        },
        error: (err) => {
            this.tallerList = [];
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });
  }

  onChange($event: String){
    console.log('cambioCategoria :'+$event);
    if( this.isAddMode ) {
      if($event == 'ENTIDAD'){
      this.isEntidad = true;
      this.isTaller = false;
      }else if($event == 'TALLER'){
        this.isEntidad = false;
        this.isTaller = true;
      } else if($event == 'TALLER_ENTIDAD'){
        this.isEntidad = true;
        this.isTaller = true;
      } else {
        this.isEntidad = false;
        this.isTaller = false;
      }
    }
    
  }

}
