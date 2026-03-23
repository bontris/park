import { Location } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import {
    AbstractControlOptions,
    FormBuilder,
    FormGroup,
    Validators,
} from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import {
    patternValidator,
    validarPassword,
} from '../../models/custom-validator-password.validator';
import { UsuarioService } from '../../services/usuario.service';

@Component({
    selector: 'app-cambiar-password',
    templateUrl: './cambiar-password.component.html',
})
export class CambiarPasswordComponent extends Base implements OnInit {
    constructor(
        private formBuilder: FormBuilder,
        private usuarioService: UsuarioService,
        private router: Router,
        private route: ActivatedRoute,
        private location: Location
    ) {
        super();
    }

    ngOnInit(): void {
        this.id = this.route.snapshot.params['id'];

        //Se inicializa el formulario
        this.createForm();
    
    }

    /*********************************************************
     *                  VARIABLES DEL FORMULARIO
     *********************************************************/
    /** Id del usuario */
    id!: string;

    /** Indica como se abre el modal si es para guardar, para editar o para mostrar */
    createMode: string = 'create';

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    isAdmin: boolean=false;

    /**
     * Crea los campos del formulario
     */
    createForm() {
        // const formOptions: AbstractControlOptions = { validators: MustMatch('password', 'confirmPassword') };
        this.dataForm = this.formBuilder.group(
            {
                passwordOld: [],
                password: [
                    '',
                    Validators.compose([
                        Validators.required,
                        Validators.minLength(8),
                        patternValidator(/\d/, { hasNumberT: true }), //Contiene al menos 1 numero
                        patternValidator(/[A-Z]/, { hasCapitalCase: true }), //Contiene al menos 1 mayuscula
                        patternValidator(/[a-z]/, { hasSmallCase: true }), //Contiene al menos 1 minuscula
                        patternValidator(
                            /[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/,
                            { hasSpecialCharacters: true }
                        ), //Contiene al menos 1 caracter especial
                    ]),
                ],
                confirmPassword: [
                    '',
                    [Validators.required, Validators.minLength(8)],
                ],
            },
            {
                validators: validarPassword,
            }
        );

        if(this.getRoleCategory() === 'ADMINISTRADOR'){
            this.isAdmin = true;
        }

    }

    /**
     * Verifica si puede guardar el formulario
     */
    onSubmit() {
        if (this.dataForm.invalid) {
            this.getMessageError('Formulario invalido');
            return;
        }
        this.saveData();
    }

    getRoleCategory() {
        return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
    }

    /**
     * Guarda los datos del formulario
     */
    saveData() {
        console.log('saveData user ************** ' + this.id + ":" + this.dataForm.get('password').value);
        let claveold;
        if(this.getRoleCategory() === 'ADMINISTRADOR'){
            if(this.dataForm.get('passwordOld').value == null || this.dataForm.get('passwordOld').value == ''){
                claveold = 'ADMINISTRADOR'
            }
        }else{
            claveold = this.dataForm.get('passwordOld').value;
        }
        this.usuarioService.cambiarPassword(
            Number(this.id), this.dataForm.get('password').value, claveold
            ).subscribe({
            next: (data) => {
                this.router.navigate(['/usuario/usuario']);
                this.message('Registro creado con éxito');
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });

    }

    /**
     * Redirecciona a la pagina de editar usuario
     */
    goBack() {
        //this.router.navigate([`/usuario/usuario/edit/${this.id}`]);
        this.location.back(); 
    }

    /**
     * Verifica si las cadenas son iguales o no
     * @returns Devuelve el valor del campo booleano
     */
    ckeckMatchPassword(): boolean {
        return (
            this.dataForm.hasError('noSonIguales') &&
            this.dataForm.get('password').dirty &&
            this.dataForm.get('confirmPassword').dirty
        );
    }

    /**
     * Mensaje de error
     * @param message Mensaje de error a mostrar
     */
    getMessageError(message: string) {
        Swal.fire({
            title: message,
            timer: environment.timer,
            timerProgressBar: environment.timerProgressBar,
            showCancelButton: environment.showCancelButton,
            icon: 'error',
            showConfirmButton: environment.showConfirmButton,
        });
    }
}
