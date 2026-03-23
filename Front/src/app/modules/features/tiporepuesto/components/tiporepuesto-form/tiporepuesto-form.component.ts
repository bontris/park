import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { TipoRepuesto, ShowDtoTipoRepuesto } from '../../models/tiporepuesto.model';
import { TipoRepuestoService } from '../../services/tiporepuesto.service';
import { DatePipe } from '@angular/common';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-tiporepuesto-form',
  templateUrl: './tiporepuesto-form.component.html',
  providers: [DatePipe]
})
export class TipoRepuestoFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private tiporepuestoService: TipoRepuestoService,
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
            nombre: [null],
            codigo: [null],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findTipoRepuesto();
    
  }

  goBack() {
    this.router.navigate(['/tiporepuesto/tiporepuesto']);
  }
  
  onSubmit() {
    if (this.dataForm.invalid) {
      this.message('Formulario invalido');
      return;
    }
    this.saveData();
  }
  
  /***************************************************************************************************************
   *                                          Consultas
   **************************************************************************************************************/ 
   
  /** Consulta la data del componente */
  findTipoRepuesto() {
    if (this.id) {
      this.tiporepuestoService.findTipoRepuesto(this.id).subscribe({
        next: (data: ShowDtoTipoRepuesto) => {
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
    console.log('saveData TipoRepuesto **************');
    if( this.isAddMode ) {
      this.tiporepuestoService.saveTipoRepuesto(this.dataForm.value)
      .subscribe( {
        next: (data: TipoRepuesto) => {
          this.router.navigate(['/tiporepuesto/tiporepuesto']);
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
            this.tiporepuestoService.updateTipoRepuesto(this.id, this.dataForm.value).subscribe({
                next: (data: TipoRepuesto) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/tiporepuesto/tiporepuesto']);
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
