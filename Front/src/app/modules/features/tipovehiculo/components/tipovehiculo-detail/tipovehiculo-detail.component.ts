import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import { values } from 'lodash';
import Swal from 'sweetalert2';

import { ShowDtoTipoVehiculo } from '../../models/tipovehiculo.model';
import { TipoVehiculoService } from '../../services/tipovehiculo.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-tipovehiculo-detail',
  templateUrl: './tipovehiculo-detail.component.html'
})
export class TipoVehiculoDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private tipoVehiculoService: TipoVehiculoService,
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
      codigo: [null],
      marca: [null],
      serie: [null],
      modelo: [null],
      clase: [null],
      tipoCombustible: [null],
      cilindraje: [null],
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findTipoVehiculo();
    
  }
 
  /** Consulta la data del componente */
  findTipoVehiculo() {
    if (this.id) {
      this.tipoVehiculoService.findTipoVehiculo(this.id).subscribe({
        next: (data: ShowDtoTipoVehiculo) => {
          this.dataForm.patchValue({ 
            ...data,
            serie: data.serie?.nombre,
            marca: data.marca?.nombre,
            tipoCombustible: data.tipoCombustible,
            clase: data.clase
            
          });

        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/tipovehiculo/tipovehiculo']);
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
