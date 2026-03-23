import { Component, OnInit } from '@angular/core';
import { TipomantenimientoService } from '../../services/tipomantenimiento.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { Categoriatallerrep } from 'app/modules/features/categoriatallerrep/models/categoriatallerrep.model';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';

@Component({
  selector: 'app-tipomantenimiento-form',
  templateUrl: './tipomantenimiento-form.component.html',
  styleUrls: ['./tipomantenimiento-form.component.scss']
})
export class TipomantenimientoFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private tipomanteniemintoService: TipomantenimientoService,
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
            nombre: ['', Validators.required],
            ansEnProceso:['',Validators.required]
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findTipoMantenimiento();
    
  }

  goBack() {
    this.router.navigate(['/tipomantenimiento/tipomantenimiento']);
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
  findTipoMantenimiento() {
    if (this.id) {
      this.tipomanteniemintoService.findTipoMantenimiento(this.id).subscribe({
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
    console.log('saveData tipomantenimiento **************');
    if( this.isAddMode ) {
      this.tipomanteniemintoService.saveTipoMantenimiento(this.dataForm.value)
      .subscribe( {
        next: (data: Categoriatallerrep) => {
          this.router.navigate(['/tipomantenimiento/tipomantenimiento']);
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
            this.tipomanteniemintoService.updateCategoriaTaller(this.id, this.dataForm.value).subscribe({
                next: (data: Categoriatallerrep) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/tipomantenimiento/tipomantenimiento']);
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
