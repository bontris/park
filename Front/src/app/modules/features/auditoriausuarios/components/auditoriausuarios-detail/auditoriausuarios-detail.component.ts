import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { ShowDtoAuditoriaUsuarios } from '../../models/auditoriausuarios.model';
import { AuditoriaUsuariosService } from '../../services/auditoriausuarios.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-auditoriausuarios-detail',
  templateUrl: './auditoriausuarios-detail.component.html'
})
export class AuditoriaUsuariosDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private auditoriaUsuariosService: AuditoriaUsuariosService,
    private router: Router,
    private route: ActivatedRoute
  ) { }


  id!: number;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;
  
    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
	    this.id = this.route.snapshot.params['id'];
	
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
      detalle: [null],
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findAuditoriaUsuarios();
    
  }
 
  /** Consulta la data del componente */
  findAuditoriaUsuarios() {
    if (this.id) {
      this.auditoriaUsuariosService.findAuditoriaUsuarios(this.id).subscribe({
        next: (data: ShowDtoAuditoriaUsuarios) => {
          this.dataForm.patchValue({ 
            ...data
          });

        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/auditoriausuarios/auditoriausuarios']);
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

}
