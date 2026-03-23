import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { Tallerot, ShowDtoTallerot } from '../../models/tallerot.model';
import { TallerotService } from '../../services/tallerot.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-tallerot-form',
  templateUrl: './tallerot-form.component.html',
})
export class TallerotFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private tallerotService: TallerotService,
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
            codigo: [null],
            nombre: [null],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findTaller();
    
    //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
    // Agregar async al metodo:      async initForm() {
    // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
  }

  goBack() {
    this.router.navigate(['/tallerot/tallerot']);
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
  findTaller() {
    if (this.id) {
      this.tallerotService.findTaller(this.id).subscribe({
        next: (data: ShowDtoTallerot) => {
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
    console.log('saveData Taller **************');
    if( this.isAddMode ) {
      this.tallerotService.saveTaller(this.dataForm.value)
      .subscribe( {
        next: (data: Tallerot) => {
          this.router.navigate(['/tallerot/tallerot']);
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
            this.tallerotService.updateTaller(this.id, this.dataForm.value).subscribe({
                next: (data: Tallerot) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/tallerot/tallerot']);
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
