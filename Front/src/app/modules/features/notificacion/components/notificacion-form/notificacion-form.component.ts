import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { Notificacion, ShowDtoNotificacion } from '../../models/notificacion.model';
import { NotificacionService } from '../../services/notificacion.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-notificacion-form',
  templateUrl: './notificacion-form.component.html'
})
export class NotificacionFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private notificacionService: NotificacionService,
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
            mensaje: [null],
            usuarioId: [null],
            fecha: [null],
            entregado: [null],
            fechaEntregado: [null],
            leido: [null],
            fechaLeido: [null],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findNotificacion();
    
    //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
    // Agregar async al metodo:      async initForm() {
    // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
  }

  goBack() {
    this.router.navigate(['/notificacion/notificacion']);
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
  findNotificacion() {
    if (this.id) {
      this.notificacionService.findNotificacion(this.id).subscribe({
        next: (data: ShowDtoNotificacion) => {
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
    console.log('saveData Notificacion **************');
    // if( this.isAddMode ) {
    //   this.notificacionService.saveNotificacion(this.dataForm.value)
    //   .subscribe( {
    //     next: (data: Notificacion) => {
    //       this.router.navigate(['/notificacion/notificacion']);
    //       this.message('Registro creado con éxito');
    //     },
    //     error: (err) => {

    //                 this.log(
    //                     `Error ${JSON.stringify(err)}`,
    //                     LoggingLevel.error
    //                 );
    //                 this.message(`${err.errorDescription}`, 'error');
    //             },
    //         });
    //     } 
      //   else {
      //       this.notificacionService.updateNotificacion(this.id, this.dataForm.value).subscribe({
      //           next: (data: Notificacion) => {
      //               this.message('Registro actualizado con éxito');
      //               this.router.navigate(['/notificacion/notificacion']);
      //           },
      //           error: (err) => {
      //               this.log(
      //                   `Error ${JSON.stringify(err)}`,
      //                   LoggingLevel.error
      //               );
      //               this.message(`${err.errorDescription}`, 'error');
      //           },
      //       });
      // } 
  }  
   

}
