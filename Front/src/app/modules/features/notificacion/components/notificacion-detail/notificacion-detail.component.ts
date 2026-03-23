import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { UserService } from 'app/core/user/user.service';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { CambiarEstadoNotificacionParameter, ShowDtoNotificacion } from '../../models/notificacion.model';
import { NotificacionService } from '../../services/notificacion.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-notificacion-detail',
  templateUrl: './notificacion-detail.component.html'
})
export class NotificacionDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private notificacionService: NotificacionService,
    private router: Router,
    private route: ActivatedRoute,
    private _userService: UserService,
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
      mensaje: [null],
      usuarioId: [null],
      fecha: [null],
      entregado: [null],
      fechaEntregado: [null],
      leido: [null],
      fechaLeido: [null],
      asunto: [null],
      tema: [null],
      fechaEnvio: [null],
      usuarioCreacion: [null],
      log:[null]
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findNotificacion();
    
  }
 
  /** Consulta la data del componente */
  findNotificacion() {
    if (this.id) {
      this.notificacionService.findNotificacion(this.id).subscribe({
        next: (data: ShowDtoNotificacion) => {
          this.dataForm.patchValue({ 
            ...data

          });

          if (!data.leido) {
            let parameter: CambiarEstadoNotificacionParameter = {
              notificationId: this.id,
              leido: true,
              entregado: null,
              header: this._userService.getHeader()
            };
            this.notificacionService.cambiarEstadoNotificaciones( parameter ).subscribe({
              next: (data: any) => {
                this.dataForm.patchValue({ 
                  leido: true,
                  fechaLeido: new Date()
                });
              },  
              error: (err) => {
                this.getMessageError(err.error.message);
              }
            });
          }

        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/notificacion/notificacion']);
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
