import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { Repuesto, ShowDtoRepuesto } from '../../models/repuesto.model';
import { RepuestoModule } from '../../repuesto.module';
import { RepuestoService } from '../../services/repuesto.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-repuesto-detail',
  templateUrl: './repuesto-detail.component.html'
})
export class RepuestoDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private repuestoService: RepuestoService,
    private router: Router,
    private route: ActivatedRoute
  ) { }


  id!: number;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  repuesto: Repuesto;
  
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
      tipo: [null],
      unidad: [null],
      precioUnidad: [null],
      sistema: [null],
      subsistema: [null],
      porcentajeIva:[],
      periodoGarantia:[null],
      notas:[null],
      aprobado:[],
      categoriaTaller:[null]

    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findRepuesto();
    
  }
 
  /** Consulta la data del componente */
  findRepuesto() {
    if (this.id) {
      this.repuestoService.findRepuesto(this.id).subscribe({
        next: (data: Repuesto) => {
          this.dataForm.patchValue({ 
            ...data,
            tipo: data.tipo?.nombre,
            unidad: data.unidad,
            sistema: data.sistema?.nombre,
            subsistema: data.subsistema?.nombre,
            categoriaTaller:data.categoriaTaller?.codigo
          });
          this.repuesto = data;
          if(data.aprobado==true){
            this.dataForm.get('aprobado').setValue('Aprobado');
          }else{
            this.dataForm.get('aprobado').setValue('No Aprobado');
          }
          console.log("detalle repuesto",this.dataForm.value)

        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/repuesto/repuesto']);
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
