import { Component, OnInit, ViewChild, ViewEncapsulation } from '@angular/core';
import { FormBuilder, FormGroup, NgForm, Validators } from '@angular/forms';
import { finalize } from 'rxjs';
import { fuseAnimations } from '@fuse/animations';
import { FuseAlertType } from '@fuse/components/alert';
import { AuthService } from 'app/core/auth/auth.service';
import { Router } from '@angular/router';
import { patternValidator } from 'app/modules/features/usuario/models/custom-validator-password.validator';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { DataReponse } from 'app/shared/models/data-response.model';

@Component({
    selector: 'auth-change-password',
    templateUrl: './change-password.component.html',
    encapsulation: ViewEncapsulation.None,
    animations: fuseAnimations,
})
export class AuthChangePasswordComponent extends Base implements OnInit {
    @ViewChild('changePasswordNgForm') changePasswordNgForm: NgForm;

    alert: { type: FuseAlertType; message: string } = {
        type: 'success',
        message: '',
    };
    changePasswordForm: FormGroup;
    showAlert: boolean = false;

    /** Token */
    private _token: string;

    /** Indica si se puede visualizar el formulario */
    isTokenValid: boolean = false;

    /**
     * Constructor
     */
    constructor(
        private _authService: AuthService,
        private _formBuilder: FormBuilder,
        private router: Router
    ) {
        super();
        let urlTree = this.router.parseUrl(this.router.url);

        this._token = urlTree.queryParams['token'];
        console.log(this._token)
    }

    // -----------------------------------------------------------------------------------------------------
    // @ Lifecycle hooks
    // -----------------------------------------------------------------------------------------------------

    /**
     * On init
     */
    ngOnInit(): void {

        this.verificarToken();

        // Create the form
        this.changePasswordForm = this._formBuilder.group({
            email: '',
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
        });
    }

    // -----------------------------------------------------------------------------------------------------
    // @ Public methods
    // -----------------------------------------------------------------------------------------------------

    verificarToken() {
        this._authService.verificarToken(this._token).subscribe({
            next: (data) => {
                // debugger
                console.log("LA DATA ES " + JSON.stringify(data) );
                this.changePasswordForm.get('email').setValue(data.usuario);
                // if (data.response === 'OK') {
                //     console.log('Token valido');
                // }
                // else {
                //     console.log('Token invalido');
                //     this.message(`Token invalido`, 'error')
                // }
                this.isTokenValid = true;
            },
            error: (err) => {
                this.log(
                    `Error ${JSON.stringify(err)}`,
                    LoggingLevel.error,
                    err.errorDescription
                );
                this.router.navigate(['/']);
                if(err.errorDescription.includes('JWT expired')) {
                    this.message(`Token expirado`, 'error')
                } else {
                    this.message(`${err.errorDescription}`, 'error');
                }
            },
        });
    }
                

     /**
     * Verifica si las cadenas son iguales o no
     * @returns Devuelve el valor del campo booleano
     */
      ckeckMatchPassword(): boolean {
        return (
            this.changePasswordForm.hasError('noSonIguales') &&
            this.changePasswordForm.get('password').dirty &&
            this.changePasswordForm.get('confirmPassword').dirty
        );
    }

    /**
     * Send the reset link
     */
    sendResetLink(): void {
        console.log('sendResetLink::' + this.changePasswordForm.get('password').value);
        // Retorna si el formulario es invalido
        if (this.changePasswordForm.invalid) {
            return;
        }

        // Deshabilita el formulario
        this.changePasswordForm.disable();

        // Oculta la alerta
        this.showAlert = false;

        // Reestablece la contraseña
        this._authService
            .cambiarPassword(this.changePasswordForm.get('email').value, this.changePasswordForm.get('password').value, this._token)
            .subscribe({
                next: (data) => {
                    this.router.navigate(['/']);
                    this.message('La contraseña se ha cambiado con éxito');
                },
                error: (err) => {
                    this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                    this.message(`${err.errorDescription}`, 'error');
                }
            // .pipe(
            //     finalize(() => {
            //         // Re-enable the form
            //         this.changePasswordForm.enable();

            //         // Reset the form
            //         this.changePasswordNgForm.resetForm();

            //         // Show the alert
            //         this.showAlert = true;
            //     })
            // )
            // .subscribe( 
            //     (response) => {
            //         console.log('DATA A MOSTRAR ' + response);
            //         if (response.response === 'OK') {
            //             this.message(`Contraseña cambiada con éxito`, 'success');
            //             this.router.navigate(['/']);
            //         }
            //         // if (response.response === 'ERROR') {
            //         //     // Set the alert
            //         //     this.alert = {
            //         //         type: 'error',
            //         //         message: response.description,
            //         //     };
            //         // } else if(response === 'OK') {
            //         //     this.alert = {
            //         //         type: 'success',
            //         //         message: '¡Restablecimiento de contraseña enviado! Recibirá un correo electronico con instrucciones para restablecer su contraseña.',
            //         //     };
            //         // }

            //     },
            //     (error) => {
            //         console.log(error);
            //         // Set the alert
            //         this.alert = {
            //             type: 'error',
            //             message: error.errorDescription,
            //         };
               }
            );
    }
}
