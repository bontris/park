import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { AuditoriaUsuarios, ShowDtoAuditoriaUsuarios } from '../../models/auditoriausuarios.model';
import { AuditoriaUsuariosService } from '../../services/auditoriausuarios.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-auditoriausuarios-form',
  templateUrl: './auditoriausuarios-form.component.html'
})
export class AuditoriaUsuariosFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private auditoriausuariosService: AuditoriaUsuariosService,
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
            accion: [null],
            fecha: [null],
            usuario: [null],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findAuditoriaUsuarios();
    
  }

  goBack() {
    this.router.navigate(['/auditoriausuarios/auditoriausuarios']);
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
  findAuditoriaUsuarios() {
    if (this.id) {
      this.auditoriausuariosService.findAuditoriaUsuarios(this.id).subscribe({
        next: (data: ShowDtoAuditoriaUsuarios) => {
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
    console.log('saveData AuditoriaUsuarios **************');
    if( this.isAddMode ) {
      this.auditoriausuariosService.saveAuditoriaUsuarios(this.dataForm.value)
      .subscribe( {
        next: (data: AuditoriaUsuarios) => {
          this.router.navigate(['/auditoriausuarios/auditoriausuarios']);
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
            this.auditoriausuariosService.updateAuditoriaUsuarios(this.id, this.dataForm.value).subscribe({
                next: (data: AuditoriaUsuarios) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/auditoriausuarios/auditoriausuarios']);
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
