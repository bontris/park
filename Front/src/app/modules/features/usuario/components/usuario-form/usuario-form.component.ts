import { Component, OnInit, ViewChild } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { RolService } from 'app/modules/features/rol/services/rol.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { Role } from '../../models/role.model';
import { Organizacione } from '../../models/organizacione.model';

import { ShowDtoUsuario, Usuario } from '../../models/usuario.model';
import { UsuarioService } from '../../services/usuarioOriginal.service';
import { DatePipe } from '@angular/common';
import { patternValidator } from '../../models/custom-validator-password.validator';
import { OrganizacionService } from 'app/modules/features/organizacion/services/organizacion.service';
import { ConsultaSuscripcionesNotificacionParameter, SuscripcionesNotification } from 'app/modules/features/notificacion/models/notificacion.model';
import { MatTableDataSource } from '@angular/material/table';
import { MatSort } from '@angular/material/sort';
import { NotificacionService } from 'app/modules/features/notificacion/services/notificacion.service';
import { UserService } from 'app/core/user/user.service';
import Swal from 'sweetalert2';
import { DominioService } from 'app/modules/features/dominio/services/dominio.service';
import { Dominio } from 'app/modules/features/dominio/models/dominio.model';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
    selector: 'app-usuario-form',
    templateUrl: './usuario-form.component.html',
    providers: [DatePipe],
})
export class UsuarioFormComponent extends Base implements OnInit {
    constructor(
        private formBuilder: FormBuilder,
        private usuarioService: UsuarioService,
        private router: Router,
        private route: ActivatedRoute,
        private rolService: RolService,
        private datePipe: DatePipe,
        private organizacionService: OrganizacionService,
        public userService: UserService,
        private notificacionService: NotificacionService,
        private dominioService: DominioService,
    ) {
        super();
    }

    id!: number;

    isAddMode!: boolean;

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    /** Lista de roles */
    roleList: Role[] = [];

    /** Rol seleccionado */
    roleSelectValue: Role;

    usuario: ShowDtoUsuario;

    organizacioneSelectValue: Organizacione;
    organizacioneList: Organizacione[] = [];

    displayedNotificactionColumns: string[] = ['nombre', 'action'];

    /** Lista de suscripcion de notificaciones */
    suscripcionList: SuscripcionesNotification[] = [];

    /** Fuente de datos para la tabla de datos para las suscripciones notificaciones */
    dataNotificactionSource = new MatTableDataSource<SuscripcionesNotification>();

    dominioList: Dominio[] = [];

    @ViewChild(MatSort) sort: MatSort;

    ngAfterViewInit() {
        console.log("entra a realizar la paginacion");
        this.dataNotificactionSource.sort = this.sort;
    }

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

        //Se inicializa lista de suscripción notificaciones
        // this.searchSuscriptionsNotifications();
    }

    createForm() {
        this.dataForm = this.formBuilder.group({
            id: [],
            email: ['', [Validators.required, Validators.email]],
            nombre: ['', Validators.required],
            apellidos: [null],
            area: [null],
            rol: [null, Validators.required],
            organizacion: [null,Validators.required],
            habilitar: [true],
            password: [
                '',
                this.isAddMode
                    ? Validators.compose([
                          Validators.required,
                          Validators.minLength(8),
                          patternValidator(/\d/, { hasNumberT: true }), //Contiene al menos 1 numero
                          patternValidator(/[A-Z]/, { hasCapitalCase: true }), //Contiene al menos 1 mayuscula
                          patternValidator(/[a-z]/, { hasSmallCase: true }), //Contiene al menos 1 minuscula
                          patternValidator(
                              /[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/,
                              { hasSpecialCharacters: true }
                              ), //Contiene al menos 1 caracter especial
                            ])
                            : Validators.nullValidator,
                        ],
            celular: [
                null,
                [Validators.maxLength(10), Validators.pattern('^[0-9]{10}$')],
            ],
            dominio: [null],
            fechaActualizacion: [null],
            expiraPassword: [Date(), Validators.required],
            pushKey: [null],
            fechaCreacion: [null],
        });
    }

    /** Realiza las consultas iniciales al cargar el componente */
    async initForm() {
        //Buscar los roles
        await this.findAllRol();

        await this.findAllOrganizacion();

        await this.findAllDominio();

        //Busca el registro
        this.findUsuario();
    }

    /** Consulta la data del componente */
    findUsuario() {
        if (this.id) {
            this.usuarioService.findUsuario(this.id).subscribe({
                next: (data: ShowDtoUsuario) => {
                    this.dataForm.patchValue({
                        ...data,
                    });
                    this.usuario = data;
                    const rolSelect = this.roleList.find((item) => {
                        return item.id === data.rol.id;
                    });
                    this.dataForm.get('rol').setValue(rolSelect);

                    const organizacionSelect = this.organizacioneList.find(
                        (item2) => {
                            return item2.id === data.organizacion.id;
                        }
                    );

                    const dominioSelect = this.dominioList.find(
                        (item2) => {
                            return item2.id === data.dominio.id;    
                        }
                    );
                    this.dataForm
                        .get('organizacion')
                        .setValue(organizacionSelect);

                    this.dataForm.get('dominio').setValue(dominioSelect);

                        console.log ("entra a buscar las suscripciones: " + JSON.stringify(data));
                        let parameter: ConsultaSuscripcionesNotificacionParameter = {
                            data: data.rol?.categoria, 
                            header: this.userService.getHeader()
                          };
                          console.log(parameter);
                      
                          this.notificacionService.consultaSuscripcionesNotificaciones(parameter).subscribe({
                              next: (data: any) => {
                                  console.log('searchSuscriptionsNotifications -> ' + JSON.stringify(data));
                                  this.suscripcionList = data.listaSuscripciones;
                                  //Se inicializa el dataSource
                                  this.dataNotificactionSource = new MatTableDataSource<SuscripcionesNotification>(data.listaSuscripciones);
                              },
                              error: (err) => {
                                  this.suscripcionList = [];
                                  this.dataNotificactionSource = new MatTableDataSource<SuscripcionesNotification>([]);
                                  this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                                  this.message(`${err.errorDescription}`, 'error');
                              },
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

    goBack() {
        this.router.navigate(['/usuario/usuario']);
    }

    onSubmit() {
        if (this.dataForm.invalid) {
            this.message('Formulario invalido', 'error');
            return;
        }
        this.saveData();
    }

    saveData() {
        console.log('saveData Usuario **************');
        //Pone en minuscula y borra los espacios del corrreo 
        this.dataForm.get('email').setValue(this.dataForm.get('email').value.toLowerCase().trim());
        if (this.isAddMode) {
            this.usuarioService.saveUsuario(this.dataForm.value).subscribe({
                next: (data: Usuario) => {
                    this.router.navigate(['/usuario/usuario']);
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
            this.usuarioService
                .updateUsuario(this.id, this.dataForm.value)
                .subscribe({
                    next: (data: Usuario) => {
                        this.message('Registro actualizado con éxito');
                        this.router.navigate(['/usuario/usuario']);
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

    /** Busca todos los roles */
    findAllRol() {
        this.rolService.findAllRol().subscribe({
            next: (data: Role[]) => {
                this.roleList = data;
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    /** Busca todss las organizaciones */
    findAllOrganizacion() {
        this.organizacionService.findAllOrganizacion().subscribe({
            next: (data: Organizacione[]) => {
                console.log('::> org ::> ' + data);
                this.organizacioneList = data;
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    /** Busca todos los dominios */
    findAllDominio() {
        this.dominioService.findAllDominio().subscribe({
            next: (data: Dominio[]) => {
                this.dominioList = data;
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    applySuscriptionNotificationFilter(event: Event) {
        const filterValue = (event.target as HTMLInputElement).value;
        this.dataNotificactionSource.filter = filterValue.trim().toLowerCase();

        if (this.dataNotificactionSource.paginator) {
            this.dataNotificactionSource.paginator.firstPage();
        }
    }

    searchSuscriptionsNotifications() {
        console.log('searchSuscriptionsNotifications: ' + this.dataForm.get('rol').value);
        let parameter: ConsultaSuscripcionesNotificacionParameter = {
          data: this.usuario.rol?.categoria, 
          header: this.userService.getHeader()
        };
        console.log(parameter);
    
        this.notificacionService.consultaSuscripcionesNotificaciones(parameter).subscribe({
            next: (data: any) => {
                console.log('searchSuscriptionsNotifications -> ' + JSON.stringify(data));
                this.suscripcionList = data.listaSuscripciones;
                //Se inicializa el dataSource
                this.dataNotificactionSource = new MatTableDataSource<SuscripcionesNotification>(data.listaSuscripciones);
            },
            error: (err) => {
                this.suscripcionList = [];
                this.dataNotificactionSource = new MatTableDataSource<SuscripcionesNotification>([]);
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
      }

         /** Cambiar de estado de tema un registro */
    cambiarEstadoNotificacion( suscripcion: SuscripcionesNotification) {
        Swal.fire({
          title: 'Cambiar Suscripción',
          text: `¿Desea Cambiar el estado de suscripción de notificación?`,
          icon: 'question',
          showCancelButton: true,
          showConfirmButton: true,
          cancelButtonColor: '',
          confirmButtonText: 'Aceptar',
          confirmButtonColor: '#d33',
          cancelButtonText: 'Cancelar',
          reverseButtons: true
        }).then((result) => {
            if (result.value) {
                 //Buscar el objeto en la lista y le cambia el estado
                  this.suscripcionList.forEach(element => { 
                    if(element.idTema === suscripcion.idTema && element.nombre === suscripcion.nombre){
                      element.activa = !element.activa;
                    }
                  });
                console.log('::: guardar :::');
                let parameter = {
                  listaSuscripciones: this.suscripcionList,
                  header: this.userService.getHeader()
                }
                console.log("parameter::: "+JSON.stringify(parameter));
                this.notificacionService.actualizarSuscripciones(parameter).subscribe({
                    next: (data) => {
                        this.message('El estado de la suscripción se ha cambiado con éxito');
                        this.searchSuscriptionsNotifications();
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
          });
      }

      getRoleCategory() {
        return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
      }
    
  
}
