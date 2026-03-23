import { Component, OnInit } from '@angular/core';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { DiasfestivosService } from '../../services/diasfestivos.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { Categoriatallerrep } from 'app/modules/features/categoriatallerrep/models/categoriatallerrep.model';
import { Diasfestivos } from '../../models/diasfestivos.model';

@Component({
  selector: 'app-diasfestivos-form',
  templateUrl: './diasfestivos-form.component.html',
  styleUrls: ['./diasfestivos-form.component.scss']
})
export class DiasfestivosFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private diasfestivoService: DiasfestivosService,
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
            descripcion: ['',Validators.required],
            fecha: [Date(), Validators.required],
            codigo:[null]
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findFestivos();
    
  }

  goBack() {
    this.router.navigate(['/diasfestivos/diasfestivos']);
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
  findFestivos() {
    if (this.id) {
      this.diasfestivoService.findFestivos(this.id).subscribe({
        next: (data: Diasfestivos) => {
          this.dataForm.patchValue({ 
            ...data,
          });
      console.log(data)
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
    console.log('saveData tipomantenimiento **************');
    if( this.isAddMode ) {
      
      this.diasfestivoService.saveFestivos(this.dataForm.value)
      .subscribe( {
        next: (data: Diasfestivos) => {
          this.router.navigate(['/diasfestivos/diasfestivos']);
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
            console.log(this.dataForm.value)
            this.diasfestivoService.updateDiasFestivos(this.id, this.dataForm.value).subscribe({
                next: (data: Diasfestivos) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/diasfestivos/diasfestivos']);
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
