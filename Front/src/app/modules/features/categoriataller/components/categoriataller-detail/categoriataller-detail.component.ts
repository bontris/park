import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { Categoriataller } from '../../models/categoriataller.model';
import { CategoriatallerService } from '../../services/categoriataller.service';

@Component({
  selector: 'app-categoriataller-detail',
  templateUrl: './categoriataller-detail.component.html',
  styleUrls: ['./categoriataller-detail.component.scss']
})
export class CategoriatallerDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private categoriatallerService: CategoriatallerService,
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
      this.categoriatallerService.findCategoriaTaller(this.id).subscribe({
        next: (data: Categoriataller) => {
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
    this.router.navigate(['/categoriataller/categoriataller']);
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
