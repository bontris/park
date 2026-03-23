import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { patternValidator } from '../../models/custom-validator-password.validator';
import { Role } from '../../models/role.model';
import { Usuario } from '../../models/usuario.model';
import { UsuarioService } from '../../services/usuarioOriginal.service';

@Component({
    selector: 'app-usuario-crear-editar',
    templateUrl: './usuario-crear-editar.component.html',
    styleUrls: ['./usuario-crear-editar.component.scss'],
})
export class UsuarioCrearEditarComponent extends Base implements OnInit {
    constructor(
        private formBuilder: FormBuilder,
        private usuarioService: UsuarioService,
        private router: Router,
        private route: ActivatedRoute
    ) {
        super();
    }
    //Obtiene el id de la ruta
    id!: number;

    // Indica si el formulario es de creación o de edición
    isAddMode!: boolean;

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    /** Lista de roles */
    roleList: Role[] = [];

    /** Rol seleccionado */
    roleSelectValue: Role;

    ngOnInit(): void {
        this.id = this.route.snapshot.params['id'];
        this.isAddMode = !this.id;
        // Consulta los datos necesarios para el formulario
        this.initForm();
        //Se inicializa el formulario
        this.createForm();
    }

    /** Realiza las consultas iniciales al cargar el componente */
    initForm() {
        //Buscar los roles
        this.findAllRol();

        //Busca el usuario
        this.findUsuario();
    }

    /** Creación de campos en el formulario */
    createForm() {
        this.dataForm = this.formBuilder.group({
            id: [],
            email: ['', [Validators.required, Validators.email]],
            nombre: ['', Validators.required],
            apellidos: [''],
            celular: [
                null,
                [Validators.maxLength(10), Validators.pattern('^[0-9]{10}$')],
            ],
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
            rol: [{}, Validators.required],
            habilitar: [true],
            // forcePassword: [false],
        });
    }

    /** Encargado de enviar los datos al servidor verifica si el formulario es válido */
    onSubmit() {
        if (this.dataForm.invalid) {
            this.message('Formulario invalido', 'error');
            return;
        }
        this.saveData();
    }

    /** Consulta la data del componente */
    findUsuario() {
        if (this.id) {
            this.usuarioService.findUsuario(this.id).subscribe({
                next: (data) => {
                    /** Mapea los datos en el formulario */
                    this.dataForm.patchValue({ ...data });

                    /** Mapea el combo de rol */
                    const rolSelect = this.roleList.find(
                        (item) => item.id == data.rol.id
                    );
                    this.dataForm.get('rol').setValue(rolSelect);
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
        console.log('getAllRol');
        this.usuarioService.findAllRol().subscribe({
            next: (data: Role[]) => {
                this.roleList = data;
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    /** Guarda o actualiza los datos  */
    saveData() {
        console.log('saveData user **************');
        if (this.isAddMode) {
            this.usuarioService.saveUsuario(this.dataForm.value).subscribe({
                next: (data: Usuario) => {
                    this.router.navigate(['/user/user']);
                    this.message('Usuario creado con éxito');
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
                        this.message('Usuario actualizado con éxito');
                        this.router.navigate(['/user/user']);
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

    /** Regresa a la vista anterior */
    goBack() {
        this.router.navigate(['/user/user']);
    }
}
