import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { ShowDtoRepuestosPorTipoVehiculo } from '../../models/repuestosportipovehiculo.model';
import { RepuestosPorTipoVehiculoService } from '../../services/repuestosportipovehiculo.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-repuestosportipovehiculo-detail',
  templateUrl: './repuestosportipovehiculo-detail.component.html'
})
export class RepuestosPorTipoVehiculoDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private repuestosPorTipoVehiculoService: RepuestosPorTipoVehiculoService,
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
      tipoVehiculo: [{}],
      repuestoNombre: [{}],
      repuestoCodigo: [{}],
      marca: [{}],
      serie: [{}],
      precioUnidad: [{}],
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findRepuestosPorTipoVehiculo();
    
  }
 
  /** Consulta la data del componente */
  findRepuestosPorTipoVehiculo() {
    if (this.id) {
      this.repuestosPorTipoVehiculoService.findRepuestosPorTipoVehiculo(this.id).subscribe({
        next: (data: ShowDtoRepuestosPorTipoVehiculo) => {
          this.dataForm.patchValue({ 
            ...data,
            tipoVehiculo: data.tipoVehiculo?.codigo,
            repuestoNombre: data.repuesto?.nombre,
            repuestoCodigo: data.repuesto?.codigo,
            marca: data.tipoVehiculo?.marca?.nombre,
            serie: data.tipoVehiculo?.serie?.nombre,
            precioUnidad: data.repuesto?.precioUnidad,
          });

        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/repuestosportipovehiculo/repuestosportipovehiculo']);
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
