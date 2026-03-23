import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { TrazabilidadOt, ShowDtoTrazabilidadOt } from '../../models/trazabilidadot.model';
import { TrazabilidadOtService } from '../../services/trazabilidadot.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-trazabilidadot-form',
  templateUrl: './trazabilidadot-form.component.html'
})
export class TrazabilidadOtFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private trazabilidadotService: TrazabilidadOtService,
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
            ot: [null],
            fecha: [null],
            usuario: [null],
            descripcion: [null],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findTrazabilidadOt();
    
    //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
    // Agregar async al metodo:      async initForm() {
    // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
  }

  goBack() {
    this.router.navigate(['/trazabilidadot/trazabilidadot']);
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
  findTrazabilidadOt() {
    if (this.id) {
      this.trazabilidadOtService.findTrazabilidadOt(this.id).subscribe({
        next: (data: ShowDtoTrazabilidadOt) => {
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
    console.log('saveData TrazabilidadOt **************');
    if( this.isAddMode ) {
      this.trazabilidadOtService.saveTrazabilidadOt(this.dataForm.value)
      .subscribe( {
        next: (data: TrazabilidadOt) => {
          this.router.navigate(['/trazabilidadot/trazabilidadot']);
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
            this.trazabilidadOtService.updateTrazabilidadOt(this.id, this.dataForm.value).subscribe({
                next: (data: TrazabilidadOt) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/trazabilidadot/trazabilidadot']);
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
