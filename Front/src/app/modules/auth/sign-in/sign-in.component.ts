import { CDK_CONNECTED_OVERLAY_SCROLL_STRATEGY_PROVIDER_FACTORY } from '@angular/cdk/overlay/overlay-directives';
import { Component, OnInit, ViewChild, ViewEncapsulation } from '@angular/core';
import { FormBuilder, FormGroup, NgForm, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { fuseAnimations } from '@fuse/animations';
import { FuseAlertType } from '@fuse/components/alert';
import { AuthService } from 'app/core/auth/auth.service';
import { WebPushNotificationsService } from 'app/shared/service/web-push-notifications.service';
import { environment } from 'environments/environment';
import { interval, Subscription } from 'rxjs';
import { delay, startWith, switchMap } from 'rxjs/operators';

import Swal from 'sweetalert2';

@Component({
    selector     : 'auth-sign-in',
    templateUrl  : './sign-in.component.html',
    encapsulation: ViewEncapsulation.None,
    animations   : fuseAnimations
})
export class AuthSignInComponent implements OnInit
{
    @ViewChild('signInNgForm') signInNgForm: NgForm;

    alert: { type: FuseAlertType; message: string } = {
        type   : 'success',
        message: ''
    };
    signInForm: FormGroup;
    showAlert: boolean = false;

    available: boolean = environment.recaptcha.available;
    version: string = environment.version;

    /**
     * Constructor
     */
    constructor(
        private _activatedRoute: ActivatedRoute,
        private _authService: AuthService,
        private _formBuilder: FormBuilder,
        private _router: Router,
        private _webPushNotificationsService: WebPushNotificationsService
    )
    {
    }

    timeInterval: Subscription;

    // -----------------------------------------------------------------------------------------------------
    // @ Lifecycle hooks
    // -----------------------------------------------------------------------------------------------------

    /**
     * On init
     */
    ngOnInit(): void
    {
        // Create the form
        this.signInForm = this._formBuilder.group({
            email     : ['', [Validators.required]],
            password  : ['', Validators.required],
            // email     : ['client', [Validators.required]],
            // password  : ['1234567890', Validators.required],
            rememberMe: [''],
            recaptcha : ['', [ this.available ? Validators.required : Validators.nullValidator ]]
        });
    }

    // -----------------------------------------------------------------------------------------------------
    // @ Public methods
    // -----------------------------------------------------------------------------------------------------

    /**
     * Sign in
     */
    signIn(): void
    {
        // Return if the form is invalid
        if ( this.signInForm.invalid )
        {
            return;
        }

        // Disable the form
        this.signInForm.disable();

        // Hide the alert
        this.showAlert = false;

        // Sign in
        this.signInForm.get('email').setValue(this.signInForm.get('email').value.toLowerCase().trim());
        this._authService.signIn(this.signInForm.value)
            .subscribe(
                (response) => {
                    console.log('Sign in success ' + JSON.stringify(response));
                    // if ( response.response === 'OK' )
                    // {

                    //     this._webPushNotificationsService.requestPermission();

                    //     this.timeInterval = interval( environment.timerPoll )
                    //     .pipe(
                    //     delay( environment.timerPoll ),
                    //     switchMap(() => this._webPushNotificationsService.consultarNotificaciones())
                    //     ).subscribe(res => console.log(res),
                    //     err => console.log('HTTP Error', err));
                    //     // interval( environment.timerPoll )
                    //     // .pipe(
                    //     //   delay( environment.timerPoll ),
                    //     //   switchMap(() => this._webPushNotificationsService.getDeliveryStatus())
                    //     // ).subscribe(res => console.log(res),
                    //     //   err => console.log('HTTP Error', err));
                    // }
                    // Set the redirect url.
                    // The '/signed-in-redirect' is a dummy url to catch the request and redirect the user
                    // to the correct page after a successful sign in. This way, that url can be set via
                    // routing file and we don't have to touch here.
                    const redirectURL = this._activatedRoute.snapshot.queryParamMap.get('redirectURL') || '/signed-in-redirect';
                   // console.log("redirectURL:::: "+redirectURL)
                    let redirectURLFinal  ='/signed-in-redirect';
                    if (response.roleCode==='ADMINISTRADOR'){                        
                         redirectURLFinal= '/signed-in-administrador'
                        console.log("redirectURLFinal:::: "+redirectURLFinal)
                    }else if(response.roleCode==='SUPERVISOR'){
                         redirectURLFinal= '/signed-in-supervisor'
                        console.log("redirectURLFinal:::: "+redirectURLFinal)
                    }else if(response.roleCode==='ENTIDAD'){
                         redirectURLFinal= '/signed-in-entidad'
                        console.log("redirectURLFinal:::: "+redirectURLFinal)
                    }else if(response.roleCode==='TALLER'){
                         redirectURLFinal= '/signed-in-taller'
                        console.log("redirectURLFinal:::: "+redirectURLFinal)
                    }else{
                         redirectURLFinal= '/signed-in-redirect'
                        console.log("redirectURLFinal:::: "+redirectURLFinal)
                    }

                    // Navigate to the redirect url
                    this._router.navigateByUrl(redirectURLFinal);
                    
                },
                (response) => {
                    console.log('LOGIN' + JSON.stringify(response));
                    // Re-enable the form
                    this.signInForm.enable();

                    // Reset the form
                    // this.signInNgForm.resetForm();

                    // Set the alert
                    this.alert = {
                        type   : 'error',
                        message: `${response}`
                    };

                    // Show the alert
                    Swal.fire({
                        title: 'Error!',
                        text: `${response}`,
                        icon: 'error',
                        showConfirmButton: false,
                        timer: 1500
                    });

                    // Show the alert
                    this.showAlert = true;
                }
            );
    }
}
