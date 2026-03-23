import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { CategoriaPresupuesto, EstadoPresupuesto, Presupuesto, ShowDtoPresupuesto } from '../../models/presupuesto.model';
import { PresupuestoService } from '../../services/presupuesto.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-presupuesto-detail',
  templateUrl: './presupuesto-detail.component.html'
})
export class PresupuestoDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private presupuestoService: PresupuestoService,
    private router: Router,
    private route: ActivatedRoute
  ) { }


  id!: number;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;
  
  /** Objeto para guardar el ENUM CategoriaPresupuesto del campocategoria. Se utiliza para mostrar etiqueta de ENUM */
  categoriaPresupuestoEnum = CategoriaPresupuesto;

  /** Objeto para guardar el ENUM EstadoPresupuesto del campoestado. Se utiliza para mostrar etiqueta de ENUM */
  estadoPresupuestoEnum = EstadoPresupuesto;

  presupuesto: Presupuesto;
  isEntidad: boolean=false;
  isTaller: boolean=false;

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
      categoria: [null],
      entidad: [null],
      taller: [null],
      valorPresupuesto: [null],
      fechaInicio: [null],
      fechaFin: [null],
      estado: [null],
      notas: [null],
      ultimaActualizacion: [null],
      valorCerrado: [null],
      valorReservado: [null],
      mensajesSistema: [null],
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findPresupuesto();
  }
 
  /** Consulta la data del componente */
  findPresupuesto() {
    if (this.id) {
      this.presupuestoService.findPresupuesto(this.id).subscribe({
        next: (data: Presupuesto) => {
          this.dataForm.patchValue({ 
            ...data,
            entidad: data.entidad?.nombre,
            taller: data.taller?.nombre,
          });
          this.presupuesto = data;
          console.log('presupuesto: '+JSON.stringify(this.presupuesto));
          this.consultarCategoria(this.presupuesto.categoria);
        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/presupuesto/presupuesto']);
  }

  consultarCategoria(categoria: String){
    console.log('consultarCategoria:::> '+categoria);
    if(categoria === 'ENTIDAD'){
      this.isEntidad = true;
      this.isTaller = false;
    }else if(categoria === 'TALLER'){
      this.isEntidad = false;
      this.isTaller = true;
    }else{
      this.isEntidad = false;
      this.isTaller = false;
    }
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
