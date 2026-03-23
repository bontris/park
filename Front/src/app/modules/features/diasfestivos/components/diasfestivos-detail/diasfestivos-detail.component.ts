import { Component, OnInit } from '@angular/core';
import { DiasfestivosService } from '../../services/diasfestivos.service';
import { FormBuilder, FormGroup } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { Categoriatallerrep } from 'app/modules/features/categoriatallerrep/models/categoriatallerrep.model';
import { Base } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { Diasfestivos } from '../../models/diasfestivos.model';

@Component({
  selector: 'app-diasfestivos-detail',
  templateUrl: './diasfestivos-detail.component.html',
  styleUrls: ['./diasfestivos-detail.component.scss']
})
export class DiasfestivosDetailComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private diasfestivosService: DiasfestivosService,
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
      descripcion: [null],
      fecha: [null],
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findFestivos();
    
  }
 
  /** Consulta la data del componente */
  findFestivos() {
    if (this.id) {
      this.diasfestivosService.findFestivos(this.id).subscribe({
        next: (data: Diasfestivos) => {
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
    this.router.navigate(['/diasfestivos/diasfestivos']);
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
