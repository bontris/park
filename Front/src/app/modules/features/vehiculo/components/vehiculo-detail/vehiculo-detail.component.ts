import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { ShowDtoVehiculo } from '../../models/vehiculo.model';
import { VehiculoService } from '../../services/vehiculo.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-vehiculo-detail',
  templateUrl: './vehiculo-detail.component.html'
})
export class VehiculoDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private vehiculoService: VehiculoService,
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
      placa: [null],
      entidad: [null],
      alias: [null],
      marca: [null],
      serie: [null],
      modelo: [null],
      claseVehiculo: [null],
      tipoCombustible: [null],
      activo: [null],
      //creacion: [null],
      inicioServicio: [null],
      finServicio: [null],
      observaciones: [null],
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findVehiculo();
    
  }
 
  /** Consulta la data del componente */
  findVehiculo() {
    if (this.id) {
      this.vehiculoService.findVehiculo(this.id).subscribe({
        next: (data: ShowDtoVehiculo) => {
          this.dataForm.patchValue({ 
            ...data,
            entidad: data.entidad?.nombre,
          });

        },
        error: (err) => {
          this.getMessageError(err);
        },
      });
    }
  }

  goBack() {
    this.router.navigate(['/vehiculo/vehiculo']);
  }


  /***************************************************************************************************************
   *                                          METODOS PARA LOS MENSAJES
   **************************************************************************************************************/

  /** Mensaje para los errores */
  getMessageError(message: string) {
    Swal.fire({
      title: message,
      icon: 'error',
      timer: environment.timer,
      timerProgressBar: environment.timerProgressBar,
      showCancelButton: environment.showCancelButton,
      showConfirmButton: environment.showConfirmButton
    });
  }

}
