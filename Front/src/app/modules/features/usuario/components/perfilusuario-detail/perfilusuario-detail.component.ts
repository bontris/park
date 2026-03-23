import { Component, OnInit, ViewChild } from '@angular/core';
import { Injectable } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { RolService } from 'app/modules/features/rol/services/rol.service';
import { Base, CustomError, LoggingLevel } from 'app/shared/common/common-service.common';
import { Role } from '../../models/role.model';
import { Organizacione } from '../../models/organizacione.model';

import { ShowDtoUsuario, Usuario } from '../../models/usuario.model';
import { UsuarioService } from '../../services/usuario.service';
import { DatePipe } from '@angular/common';
import { OrganizacionService } from 'app/modules/features/organizacion/services/organizacion.service';
import { ConsultaSuscripcionesNotificacionParameter, SuscripcionesNotification } from 'app/modules/features/notificacion/models/notificacion.model';
import { MatTableDataSource } from '@angular/material/table';
import { MatSort } from '@angular/material/sort';
import Swal from 'sweetalert2';
import { UserService } from 'app/core/user/user.service';
import { NotificacionService } from 'app/modules/features/notificacion/services/notificacion.service';
import { DataReponse } from 'app/shared/models/data-response.model';
import { catchError, map, retry } from 'rxjs';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
    selector: 'app-perfilusuario-detail',
    templateUrl: './perfilusuario-detail.component.html',
    providers: [DatePipe],
})
export class PerfilusuarioDetailComponent extends Base implements OnInit {
    constructor(
        private formBuilder: FormBuilder,
        private formBuilder2: FormBuilder,
        private usuarioService: UsuarioService,
        private router: Router,
        private route: ActivatedRoute,
        private rolService: RolService,
        private datePipe: DatePipe,
        private organizacionService: OrganizacionService,
        public userService: UserService,
        private notificacionService: NotificacionService,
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

    organizacioneSelectValue: Organizacione;
    organizacioneList: Organizacione[] = [];

    usuario: Usuario;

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
        this.searchSuscriptionsNotifications();
    }

    displayedNotificactionColumns: string[] = ['nombre', 'action'];

    /** Lista de suscripcion de notificaciones */
    suscripcionList: SuscripcionesNotification[] = [];

    /** Fuente de datos para la tabla de datos para las suscripciones notificaciones */
    dataNotificactionSource = new MatTableDataSource<SuscripcionesNotification>();

    @ViewChild(MatSort) sort: MatSort;

    // eslint-disable-next-line @angular-eslint/use-lifecycle-interface
    ngAfterViewInit() {
        console.log("entra a realizar la paginacion");
        this.dataNotificactionSource.sort = this.sort;


    }

    createForm() {
        this.dataForm = this.formBuilder.group({
            id: [],
            email: [null],
            habilitar: [null],
            password: [null],
            nombre: [null],
            celular: [null],
            rol: [null],
            dominio: [null],
            organizacion: [null],
            apellidos: [null],
            area: [null],
            fechaActualizacion: [null],
            expiraPassword: [null],
            fechaCreacion: [null],
        });
    }

    /** Realiza las consultas iniciales al cargar el componente */
    async initForm() {
        //Buscar los roles
        await this.findAllRol();

        await this.findAllOrganizacion();

        //Busca el registro
        this.findUsuario();
    }

    /** Consulta la data del componente */
    /*findUsuario() {
        if (this.id) {
            this.usuarioService.findUsuario(this.id).subscribe({
                next: (data: Usuario) => {
                    this.dataForm.patchValue({
                        ...data,
                        rol: data.rol?.nombre,
                        organizacion: data.organizacion?.nombre,
                        dominio: data.dominio.nombre,
                    });
                    this.usuario = data;
                },
                error: (err) => {
                    this.message('null', 'error');
                },
            });
        }
    }*/
    findUsuario() {
        if (this.id) {
            this.usuarioService.findUsuario(this.id).subscribe({
                next: (data: Usuario) => {
                    this.dataForm.patchValue({
                        ...data,
                        rol: data.rol?.nombre,
                        organizacion: data.organizacion?.nombre,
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
                    this.dataForm
                        .get('organizacion')
                        .setValue(organizacionSelect);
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

        let Rol = JSON.parse(localStorage.getItem('authenticatedData'));
        if(Rol.roleCategory=='ADMINISTRDOR'){
        this.router.navigate(['dashboard/supervisor']);
        }
        if(Rol.roleCategory=='SUPERVISOR'){
        this.router.navigate(['dashboard/supervisor']);
        }
        if(Rol.roleCategory=='ENTIDAD'){
        this.router.navigate(['dashboard/entidad']);
        }
        if(Rol.roleCategory=='TALLER'){
        this.router.navigate(['dashboard/taller']);
        }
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
        console.log('usuario id : '+this.id);
        console.log('this.dataForm.value : '+JSON.stringify(this.dataForm.value));
            this.usuarioService
                .updateUsuario(this.id, this.dataForm.value)
                .subscribe({
                    next: (data: Usuario) => {
                        this.router.navigate(['/usuario/usuario/perfilUsuario/'+this.id]);
                        this.message('Registro actualizado con éxito');

                    },
                    error: (err) => {
                        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                        this.message(`${err.errorDescription}`, 'error');
                    },
                });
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


    /**
     * cambiar password
     */
     cambiarClave(): void
     {
         let UsuarioRolId = JSON.parse(localStorage.getItem('authenticatedData'));
         this.router.navigate(['/usuario/usuario/change-password/'+UsuarioRolId.userId]);
     }



    applySuscriptionNotificationFilter(event: Event) {
        const filterValue = (event.target as HTMLInputElement).value;
        this.dataNotificactionSource.filter = filterValue.trim().toLowerCase();

        if (this.dataNotificactionSource.paginator) {
            this.dataNotificactionSource.paginator.firstPage();
        }
    }

    searchSuscriptionsNotifications() {
        let parameter: ConsultaSuscripcionesNotificacionParameter = {
            data: this.getRoleCategory(),
            header: this.userService.getHeader(),
        };
        console.log(parameter);

        this.notificacionService
            .consultaSuscripcionesNotificaciones(parameter)
            .subscribe({
                next: (data: any) => {
                    console.log(
                        'searchSuscriptionsNotifications -> ' +
                            JSON.stringify(data)
                    );
                    this.suscripcionList = data.listaSuscripciones;
                    //Se inicializa el dataSource
                    this.dataNotificactionSource =
                        new MatTableDataSource<SuscripcionesNotification>(
                            data.listaSuscripciones
                        );
                },
                error: (err) => {
                    this.suscripcionList = [];
                    this.dataNotificactionSource =
                        new MatTableDataSource<SuscripcionesNotification>([]);
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
    }

    /** Cambiar de estado de tema un registro */
    cambiarEstadoNotificacion(suscripcion: SuscripcionesNotification) {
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
            reverseButtons: true,
        }).then((result) => {
            if (result.value) {
                //Buscar el objeto en la lista y le cambia el estado
                this.suscripcionList.forEach((element) => {
                    if (
                        element.idTema === suscripcion.idTema &&
                        element.nombre === suscripcion.nombre
                    ) {
                        element.activa = !element.activa;
                    }
                });
                console.log('::: guardar :::');
                let parameter = {
                    listaSuscripciones: this.suscripcionList,
                    header: this.userService.getHeader(),
                };
                console.log('parameter::: ' + JSON.stringify(parameter));
                this.notificacionService
                    .actualizarSuscripciones(parameter)
                    .subscribe({
                        next: (data) => {
                            this.message('Suscripción agregada con éxito');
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
        return JSON.parse(localStorage.getItem('authenticatedData'))
            .roleCategory;
    }

}
