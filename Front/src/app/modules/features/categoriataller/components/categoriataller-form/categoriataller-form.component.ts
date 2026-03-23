import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { ShowDtoMarca, Marca } from 'app/modules/features/marca/models/marca.model';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { Categoriataller } from '../../models/categoriataller.model';
import { CategoriatallerService } from '../../services/categoriataller.service';

@Component({
  selector: 'app-categoriataller-form',
  templateUrl: './categoriataller-form.component.html',
  styleUrls: ['./categoriataller-form.component.scss']
})
export class CategoriatallerFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private categoriatallerService: CategoriatallerService,
    private router: Router,
    private route: ActivatedRoute
  ) {
  	super();
  }


  id!: number;

  isAddMode!: boolean;

  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
	    this.id = this.route.snapshot.params['id'];

	    this.isAddMode = !this.id;

	    // Consulta los datos necesarios para el formulario
	    this.initForm();

	    //Se inicializa el formulario
	    this.createForm();
    }

  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
            codigo: ['',Validators.required],
            descripcion: ['', Validators.required],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findCategoriaTaller();

  }

  goBack() {
    this.router.navigate(['/categoriataller/categoriataller']);
  }

  onSubmit() {
    if (this.dataForm.invalid) {
      this.message('Formulario invalido', 'error');
      return;
    }
    this.saveData();
  }

  /***************************************************************************************************************
   *                                          Consultas
   **************************************************************************************************************/

  /** Consulta la data del componente */
  findCategoriaTaller() {
    if (this.id) {
      this.categoriatallerService.findCategoriaTaller(this.id).subscribe({
        next: (data: Categoriataller) => {
          this.dataForm.patchValue({
            ...data,
          });

        },
        error: (err) => {
            this.log(
                `Error ${JSON.stringify(err)}`,
                LoggingLevel.error
            );
            this.message(`${err.errorDescription}`, 'error');
        },
      });
    }
  }

  saveData() {
    console.log('saveData Categoriataller **************');
    if( this.isAddMode ) {
      this.categoriatallerService.saveCategoriaTaller(this.dataForm.value)
      .subscribe( {
        next: (data: Categoriataller) => {
          this.router.navigate(['/categoriataller/categoriataller']);
          this.message('Registro creado con éxito');
        },
        error: (err) => {

                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
        } else {
            this.categoriatallerService.updateCategoriaTaller(this.id, this.dataForm.value).subscribe({
                next: (data: Categoriataller) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/categoriataller/categoriataller']);
                },
                error: (err) => {
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
      }
  }


}
