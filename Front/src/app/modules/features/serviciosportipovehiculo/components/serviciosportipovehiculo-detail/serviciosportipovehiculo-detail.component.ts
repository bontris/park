import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { ShowDtoServiciosPorTipoVehiculo } from '../../models/serviciosportipovehiculo.model';
import { ServiciosPorTipoVehiculoService } from '../../services/serviciosportipovehiculo.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-serviciosportipovehiculo-detail',
  templateUrl: './serviciosportipovehiculo-detail.component.html'
})
export class ServiciosPorTipoVehiculoDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private serviciosPorTipoVehiculoService: ServiciosPorTipoVehiculoService,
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
      tipoVehiculo: [null],
      servicioNombre: [null],
      servicioCodigo: [null],
      marca: [null],
      serie: [null],
      precio: [null],
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findServiciosPorTipoVehiculo();
    
  }
 
  /** Consulta la data del componente */
  findServiciosPorTipoVehiculo() {
    if (this.id) {
      this.serviciosPorTipoVehiculoService.findServiciosPorTipoVehiculo(this.id).subscribe({
        next: (data: ShowDtoServiciosPorTipoVehiculo) => {
          this.dataForm.patchValue({ 
            ...data,
            servicioNombre: data.servicio?.nombre,
            servicioCodigo: data.servicio?.codigo,
            precio: data.servicio?.precio,
            tipoVehiculo: data.tipoVehiculo?.codigo,
            marca: data.tipoVehiculo?.marca?.nombre,
            serie: data.tipoVehiculo?.serie?.nombre,
          });

        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/serviciosportipovehiculo/serviciosportipovehiculo']);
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
