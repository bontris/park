import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { Entidad, ShowDtoEntidad } from '../../models/entidad.model';
import { EntidadService } from '../../services/entidad.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-entidad-form',
  templateUrl: './entidad-form.component.html'
})
export class EntidadFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private entidadService: EntidadService,
    private router: Router,
    private route: ActivatedRoute
  ) { 
  	super();
  }


  id!: number;
  
  isAddMode!: boolean;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;
  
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
            codigo: ['', Validators.required],
            nombre: ['', Validators.required],
            
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findEntidad();
    
  }

  goBack() {
    this.router.navigate(['/entidad/entidad']);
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
  findEntidad() {
    if (this.id) {
      this.entidadService.findEntidad(this.id).subscribe({
        next: (data: ShowDtoEntidad) => {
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
    console.log('saveData Entidad **************');
    if( this.isAddMode ) {
      this.entidadService.saveEntidad(this.dataForm.value)
      .subscribe( {
        next: (data: Entidad) => {
          this.router.navigate(['/entidad/entidad']);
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
            this.entidadService.updateEntidad(this.id, this.dataForm.value).subscribe({
                next: (data: Entidad) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/entidad/entidad']);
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
   

}
