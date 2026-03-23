import { Component, OnInit, ViewChild } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { ActivatedRoute, Router } from '@angular/router';
import { UserService } from 'app/core/user/user.service';
import { ConsultaSuscripcionesNotificacionParameter, SuscripcionesNotification } from 'app/modules/features/notificacion/models/notificacion.model';
import { NotificacionService } from 'app/modules/features/notificacion/services/notificacion.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { ShowDtoUsuario } from '../../models/usuario.model';
import { UsuarioService } from '../../services/usuarioOriginal.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
    selector: 'app-usuario-detail',
    templateUrl: './usuario-detail.component.html',
})
export class UsuarioDetailComponent extends Base implements OnInit {
    constructor(
        private formBuilder: FormBuilder,
        private usuarioService: UsuarioService,
        private router: Router,
        private route: ActivatedRoute,
        public userService: UserService,
        private notificacionService: NotificacionService,
    ) {
        super();
    }

    id!: number;

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
        this.id = this.route.snapshot.params['id'];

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
    initForm() {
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
                        rol: data.rol?.nombre,
                        organizacion: data.organizacion?.nombre,
                        dominio: data.dominio.nombre
                    });
                },
                error: (err) => {
                    this.getMessageError(err);
                },
            });
        }
    }

    goBack() {
        this.router.navigate(['/usuario/usuario']);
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

      getRoleCategory() {
        return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
      }

    /***************************************************************************************************************
     *                                          METODOS PARA LOS MENSAJES
     **************************************************************************************************************/

    /** Mensaje para los errores */
    getMessageError(message: string) {
        Swal.fire({
            title: message,
            icon: 'error',
            timer: environment.timer,
            timerProgressBar: environment.timerProgressBar,
            showCancelButton: environment.showCancelButton,
            showConfirmButton: environment.showConfirmButton,
        });
    }
}
