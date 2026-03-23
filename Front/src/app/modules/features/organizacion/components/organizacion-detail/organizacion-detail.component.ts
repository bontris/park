import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { CategoriaRol, ShowDtoOrganizacion } from '../../models/organizacion.model';
import { OrganizacionService } from '../../services/organizacion.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-organizacion-detail',
  templateUrl: './organizacion-detail.component.html'
})
export class OrganizacionDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private organizacionService: OrganizacionService,
    private router: Router,
    private route: ActivatedRoute
  ) { }


  id!: number;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  /** Objeto para guardar el ENUM CategoriaRol del campocategoria. Se utiliza para mostrar etiqueta de ENUM */
  categoriaRolEnum = CategoriaRol;

  mostrarCategoriaTaller:boolean=false
  
    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
	    this.id = this.route.snapshot.params['id'];
	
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
      categoria: [null],
      logo: [null],
      email: [null],
      direccion: [null],
      nit: [null],
      observaciones: [null],
      categoriaTaller:[null],
      correosNotificacion:[null]
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findOrganizacion();
    
  }
 
  /** Consulta la data del componente */
  findOrganizacion() {
    if (this.id) {
      this.organizacionService.findOrganizacion(this.id).subscribe({
        next: (data: ShowDtoOrganizacion) => {
          this.dataForm.patchValue({ 
            ...data
          });
          if(data.categoria.toString()=="TALLER"){
            this.mostrarCategoriaTaller=true
            this.dataForm.get('categoriaTaller').setValue(data.categoriaTaller.codigo);
          }

        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/organizacion/organizacion']);
  }


  /***************************************************************************************************************
   *                                          METODOS PARA LOS MENSAJES
   **************************************************************************************************************/

  /** Mensaje para los errores */
  getMessageError(message: string) {
    Swal.fire({
      title: message,
      icon: "error",
      timer: environment.timer,
      timerProgressBar: environment.timerProgressBar,
      showCancelButton: environment.showCancelButton,
      showConfirmButton: environment.showConfirmButton
    });
  }

}
