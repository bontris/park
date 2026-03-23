import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Categoriataller } from 'app/modules/features/categoriataller/models/categoriataller.model';
import { CategoriatallerService } from 'app/modules/features/categoriataller/services/categoriataller.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { CategoriaRol, Organizacion, ShowDtoOrganizacion } from '../../models/organizacion.model';
import { OrganizacionService } from '../../services/organizacion.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-organizacion-form',
  templateUrl: './organizacion-form.component.html'
})
export class OrganizacionFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private organizacionService: OrganizacionService,
    private router: Router,
    private route: ActivatedRoute,
    private categoriatallerService: CategoriatallerService,
  ) {
  	super();
  }


  id!: number;

  isAddMode!: boolean;

  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  /** Objeto para guardar el ENUM CategoriaRol del campocategoria. Se utiliza para cargar COMBO */
  categoriaRolEnum = CategoriaRol;

  mostrarCategoriaTaller:boolean=false

  categoriaTaller:Categoriataller[]=new Array()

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
            nombre: [null,Validators.required],
            categoria: [null,Validators.required],
            logo: [null],
            email: [null],
            direccion: [null],
            nit: [null],
            observaciones: [null],
            categoriaTaller:[null],
            correosNotificacion:[null]
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {

     //Busca todos los registros de categoriataller
     this.findAllCategoriaTaller();
     this.delay(250).then(any=>{
        //Busca el registro
    this.findOrganizacion();

      });



    //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
    // Agregar async al metodo:      async initForm() {
    // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
  }

  goBack() {
    this.router.navigate(['/organizacion/organizacion']);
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
  findOrganizacion() {
    if (this.id) {
      this.organizacionService.findOrganizacion(this.id).subscribe({
        next: (data: ShowDtoOrganizacion) => {
          this.dataForm.patchValue({
            ...data,
          });

          if(data.categoria.toString()=="TALLER"){
              this.mostrarCategoriaTaller=true
              const CategoriaTallerSelect = this.categoriaTaller.find((item) => {
                return item.id === data.categoriaTaller.id;
            });
            this.dataForm.get('categoriaTaller').setValue(CategoriaTallerSelect);
          }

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
    console.log('saveData Organizacion **************');
    if( this.isAddMode ) {
      this.organizacionService.saveOrganizacion(this.dataForm.value)
      .subscribe( {
        next: (data: Organizacion) => {
          this.router.navigate(['/organizacion/organizacion']);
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
            this.organizacionService.updateOrganizacion(this.id, this.dataForm.value).subscribe({
                next: (data: Organizacion) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/organizacion/organizacion']);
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

  /** Consulta la data del componente */
  findAllCategoriaTaller() {

      this.categoriatallerService.findAllCategoriaTallerList().subscribe({
        next: (data: Categoriataller[]) => {
          this.categoriaTaller=data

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


  selectItem(e:any){

    console.log("lo que llega de la seleccion:",e)
    if(e=="TALLER"){
      this.mostrarCategoriaTaller=true
    }else{
      this.mostrarCategoriaTaller=false
    }
  }

  async delay(ms: number) {
    await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("Delay 250ms"));
  }
}
