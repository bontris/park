import { Component, OnInit } from '@angular/core';
import { TipomantenimientoService } from '../../services/tipomantenimiento.service';
import { Base } from 'app/shared/common/common-service.common';
import { FormBuilder, FormGroup } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { Categoriatallerrep } from 'app/modules/features/categoriatallerrep/models/categoriatallerrep.model';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-tipomantenimiento-detail',
  templateUrl: './tipomantenimiento-detail.component.html',
  styleUrls: ['./tipomantenimiento-detail.component.scss']
})
export class TipomantenimientoDetailComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private tipomantemientoService: TipomantenimientoService,
    private router: Router,
    private route: ActivatedRoute
  ) { 
    super();
  }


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
      nombre: [null],
      ansEnProceso:[null]
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findTipoMantenimiento();
    
  }
 
  /** Consulta la data del componente */
  findTipoMantenimiento() {
    if (this.id) {
      this.tipomantemientoService.findTipoMantenimiento(this.id).subscribe({
        next: (data: Categoriatallerrep) => {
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
    this.router.navigate(['/tipomantenimiento/tipomantenimiento']);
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
