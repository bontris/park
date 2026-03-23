import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { Servicio, ShowDtoServicio } from '../../models/servicio.model';
import { ServicioService } from '../../services/servicio.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-servicio-detail',
  templateUrl: './servicio-detail.component.html'
})
export class ServicioDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private servicioService: ServicioService,
    private router: Router,
    private route: ActivatedRoute
  ) { }


  id!: number;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  servicio: Servicio;
  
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
      codigo: [null],
      nombre: [null],
      sistema: [null],
      subsistema: [null],
      precio: [null],
      porcentajeIva: [null],
      aprobado: [],
      notas: [null],
      categoriaTaller:[null]
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findServicio();
    
  }
 
  /** Consulta la data del componente */
  findServicio() {
    if (this.id) {
      this.servicioService.findServicio(this.id).subscribe({
        next: (data: Servicio) => {
          this.dataForm.patchValue({ 
            ...data,
            sistema: data.sistema?.nombre,
            subsistema: data.subsistema?.nombre,
            categoriaTaller:data.categoriaTaller?.codigo
          });
          this.servicio = data;
          if(data.aprobado==true){
            this.dataForm.get('aprobado').setValue('Aprobado');
          }else{
            this.dataForm.get('aprobado').setValue('No Aprobado');
          }
        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/servicio/servicio']);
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
