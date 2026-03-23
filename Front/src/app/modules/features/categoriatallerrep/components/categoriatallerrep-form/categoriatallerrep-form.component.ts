import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { Categoriatallerrep } from '../../models/categoriatallerrep.model';
import { CategoriatallerrepService } from '../../services/categoriatallerrep.service';

@Component({
  selector: 'app-categoriatallerrep-form',
  templateUrl: './categoriatallerrep-form.component.html',
  styleUrls: ['./categoriatallerrep-form.component.scss']
})
export class CategoriatallerrepFormComponent extends Base implements OnInit {

 
  constructor(
    private formBuilder: FormBuilder,
    private categoriatallerrepService: CategoriatallerrepService,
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
    this.router.navigate(['/categoriatallerrep/categoriatallerrep']);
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
      this.categoriatallerrepService.findCategoriaTaller(this.id).subscribe({
        next: (data: Categoriatallerrep) => {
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
      this.categoriatallerrepService.saveCategoriaTaller(this.dataForm.value)
      .subscribe( {
        next: (data: Categoriatallerrep) => {
          this.router.navigate(['/categoriatallerrep/categoriatallerrep']);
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
            this.categoriatallerrepService.updateCategoriaTaller(this.id, this.dataForm.value).subscribe({
                next: (data: Categoriatallerrep) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/categoriatallerrep/categoriatallerrep']);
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
