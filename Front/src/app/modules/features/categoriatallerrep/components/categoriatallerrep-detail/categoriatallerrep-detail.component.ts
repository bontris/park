import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { Base } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { Categoriatallerrep } from '../../models/categoriatallerrep.model';
import { CategoriatallerrepService } from '../../services/categoriatallerrep.service';

@Component({
  selector: 'app-categoriatallerrep-detail',
  templateUrl: './categoriatallerrep-detail.component.html',
  styleUrls: ['./categoriatallerrep-detail.component.scss']
})
export class CategoriatallerrepDetailComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private categoriatallerrepService: CategoriatallerrepService,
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
      descripcion: [null],
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findCategoriaTaller();
    
  }
 
  /** Consulta la data del componente */
  findCategoriaTaller() {
    if (this.id) {
      this.categoriatallerrepService.findCategoriaTaller(this.id).subscribe({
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
    this.router.navigate(['/categoriatallerrep/categoriatallerrep']);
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
