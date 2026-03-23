import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { UserService } from 'app/core/user/user.service';
import { Tema } from 'app/modules/features/tema/models/tema.model';
import { TemaService } from 'app/modules/features/tema/services/tema.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { ListPageParameter } from 'app/shared/lazydatamodel/models/filter.model';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { Mensaje, ShowDtoMensaje } from '../../models/mensaje.model';
import { MensajeService } from '../../services/mensaje.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-mensaje-form',
  templateUrl: './mensaje-form.component.html'
})
export class MensajeFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private mensajeService: MensajeService,
    private router: Router,
    private route: ActivatedRoute,
    private temaService: TemaService,
    private userService: UserService,
  ) { 
  	super();
  }


  id!: number;
  
  isAddMode!: boolean;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  /** Lista de temas */
  temaList: Tema[] = [];
  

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
            tema: [null, Validators.required],
            asunto: ['', Validators.required],
            contenido: ['', Validators.required],
            fechaEnvio: [null],
            creacion: [null],
            usuarioCreacion: [null],
            procesado: false,
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {

    //Busca los temas
    this.findAllTema();

    //Busca el registro
    this.findMensaje();
    
    //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
    // Agregar async al metodo:      async initForm() {
    // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
  }

  getUserName() {
    return JSON.parse(localStorage.getItem('authenticatedData')).userName;
  }

  findAllTema() {

    const listPageParameter: ListPageParameter = {
      filterList: [],
      pagination: { 
        offset: 0,
        pageSize: 250,
        pageNumber: 0,
        sortField: ["id"],
        sortOrder: "ASC",
      },
      header: this.userService.getHeader(),
    };
    this.temaService.findEntriesTema(listPageParameter).subscribe({
      next: (data: Tema[]) => {
          // console.log('data consultada '+ JSON.stringify(data));
          this.temaList = data;
      },
      error: (err) => {
          this.temaList = [];
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
      },
  });
  }

  goBack() {
    this.router.navigate(['/mensaje/mensaje']);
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
  findMensaje() {
    if (this.id) {
      this.mensajeService.findMensaje(this.id).subscribe({
        next: (data: ShowDtoMensaje) => {
          this.dataForm.patchValue({ 
            ...data,
          });
          const temaSelect = this.temaList.find((item) => {
            return item.id === data.tema.id;
          });
          this.dataForm.get('tema').setValue(temaSelect);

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
    console.log('saveData Mensaje **************');
    if( this.isAddMode ) {
      this.dataForm.get('usuarioCreacion').setValue( this.getUserName() );
      this.mensajeService.saveMensaje(this.dataForm.value)
      .subscribe( {
        next: (data: Mensaje) => {
          this.router.navigate(['/mensaje/mensaje']);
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
            this.mensajeService.updateMensaje(this.id, this.dataForm.value).subscribe({
                next: (data: Mensaje) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/mensaje/mensaje']);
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
