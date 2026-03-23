import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { Sistema } from '../../../sistema/models/sistema.model';
import { SistemaService } from 'app/modules/features/sistema/services/sistema.service';

import { Subsistema, ShowDtoSubsistema } from '../../models/subsistema.model';
import { SubsistemaService } from '../../services/subsistema.service';
import { UserService } from 'app/core/user/user.service';
import { FilterController, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-subsistema-form',
  templateUrl: './subsistema-form.component.html'
})
export class SubsistemaFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private subsistemaService: SubsistemaService,
    private router: Router,
    private route: ActivatedRoute,
    private sistemaService: SistemaService,
    public userService: UserService,
  ) { 
  	super();
  }
/**temporal  */
/** Contendra la configuracion de los campos por los que se van a realizar la busqueda avanzada */
filters = new Array<FilterController>();
  
/** Realiza la paginacion de la tabla */
pagination: SmPagination;

/** Indice de la pagina */
pageIndex: string = '0';

/** Numero de registros por pagina */
pageSize: string = '50';

/** Total de registros */
totalRecords: string = '0';
/** Indica el orden de los datos por direccion y por campo */
sortColumn: { direction: string; active: string } = {
  direction: 'DESC',
  active: 'id',
}; 

valueFilter: string = null;


/**---- */

  id!: number;
  
  isAddMode!: boolean;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

   /** Lista de sistemas */
   sistemaList: Sistema[] = [];

   /** sistema seleccionado */
   sistemaSelectValue: Sistema;
  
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
            sistema: [null],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca todos los sistemas
    this.findAllSistema();

    this.delay(200).then(any=>{
      //Busca el registro
      this.findSubsistema();
      });
    
    
  }

  goBack() {
    this.router.navigate(['/subsistema/subsistema']);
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
  findSubsistema() {
    if (this.id) {
      this.subsistemaService.findSubsistema(this.id).subscribe({
        next: (data: ShowDtoSubsistema) => {
          this.dataForm.patchValue({ 
            ...data,
          });
          const sistemaSelect = this.sistemaList.find(
            (item) => item.id == data.sistema.id
        );
        this.dataForm.get('sistema').setValue(sistemaSelect);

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
    console.log('saveData Subsistema **************');
    if( this.isAddMode ) {
      this.subsistemaService.saveSubsistema(this.dataForm.value)
      .subscribe( {
        next: (data: Subsistema) => {
          this.router.navigate(['/subsistema/subsistema']);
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
            this.subsistemaService.updateSubsistema(this.id, this.dataForm.value).subscribe({
                next: (data: Subsistema) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/subsistema/subsistema']);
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
  /** Busca todos los Sistemas */
  findAllSistema() {

    this.sistemaService.findAllSistema().subscribe({
      next: (data: Sistema[]) => {
          this.sistemaList = data;
      },
      error: (err) => {
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
      },
  });

}

async delay(ms: number) {
  await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("Delay 250ms"));
}

}
