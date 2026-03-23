import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { ShowDtoTipoRepuesto } from '../../models/tiporepuesto.model';
import { TipoRepuestoService } from '../../services/tiporepuesto.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-tiporepuesto-detail',
  templateUrl: './tiporepuesto-detail.component.html'
})
export class TipoRepuestoDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private tipoRepuestoService: TipoRepuestoService,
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
      nombre: [null],
      codigo: [null],
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findTipoRepuesto();
    
  }
 
  /** Consulta la data del componente */
  findTipoRepuesto() {
    if (this.id) {
      this.tipoRepuestoService.findTipoRepuesto(this.id).subscribe({
        next: (data: ShowDtoTipoRepuesto) => {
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
    this.router.navigate(['/tiporepuesto/tiporepuesto']);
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
