import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { AuthService } from 'app/core/auth/auth.service';
import { UserService } from 'app/core/user/user.service';
import { environment } from 'environments/environment';
import { Subject } from 'rxjs';
import { catchError, map, retry, tap } from 'rxjs/operators';
import { Base, CustomError } from '../common/common-service.common';
import { DataReponse } from '../models/data-response.model';

@Injectable({
    providedIn: 'root',
})
export class WebPushNotificationsService extends Base {
    private swRegistration;
    private isSubscribed: boolean;

    private _refresh$ = new Subject<void>();

    private applicationServerPublicKey: string;
    constructor(
        private httpClient: HttpClient,
        private _userService: UserService,
        // private authService: AuthService
    ) {
        super();
        this.applicationServerPublicKey =
            'BNUpJpHSbpddSTpEbdZQM3q4xI8DhR_RprZKME2zUGMNZ9mbmjkCH2ozULYfYKJxefNFJ7O2IGmnQ7X6Ur6087Q';
    }

    get refresh$() {
        return this.refresh$;
    }

    mandaAllamarElObservable() {
        // .pipe(
        //   tap(() => {
        this._refresh$.next();
        //   }),
        // );
    }

    consultarNotificaciones() {
        console.log('consultarNotificaciones');

        let authenticatedData = JSON.parse(
            localStorage.getItem('authenticatedData')
        );
        console.log('authenticatedData::: ', authenticatedData);
        if (authenticatedData) {
            return this.httpClient
                .post(
                    `${environment.API_URL_SMPAREPORTES}/consultarNotificaciones`,
                    {
                        header: this._userService.getHeader(),
                    }
                )
                .pipe(
                    catchError((error) => {
                        console.error('error', error);
                        if (error.status === 200) return error.errorDescription;
                        throw new CustomError(error.status, error.message);
                    }),
                    retry(3),
                    map((data: DataReponse) => {
                        if (data.response === 'OK') {
                            // console.log(
                            //     'LA DATA ES' + JSON.stringify(data.data)
                            // );
                            for (const message of data.data) {
                                console.log(
                                    'Mensaje: ' + JSON.stringify(message)
                                );
                                new Notification(
                                    `${message?.mensaje?.asunto}`,
                                    {
                                        body: message?.mensaje?.contenido,
                                        icon: 'assets/images/esu/logo_esu.png',
                                        vibrate: [
                                            200, 100, 200, 100, 200, 100, 200,
                                        ],
                                    }
                                );
                            }

                            return data.data;
                        }
                        throw new CustomError(
                            data.errorCode,
                            data.errorDescription
                        );
                    })
                );
        } else {
            const header = {
                userId: 1,
                source: 'Angular',
                apiTraceId: 'f9ad513d-2a62-4ea7-b04b-73ac8d88afce',
                tenantId: 'sm',
            };

            return this.httpClient
                .post(
                    `${environment.API_URL_AUTH_SMPAREPORTES}/consultarNotificaciones`,
                    {header},
                    aut
                )
                .pipe(
                    catchError((error) => {
                        console.error('error', error);
                        if (error.status === 200) return error.errorDescription;
                        throw new CustomError(error.status, error.message);
                    }),
                    retry(3),
                    map((data: DataReponse) => {
                        if (data.response === 'OK') {
                            console.log(
                                'LA DATA ES' + JSON.stringify(data.data)
                            );
                            for (const message of data.data) {
                                // console.log(
                                //     'Mensaje: ' + JSON.stringify(message)
                                // );
                                new Notification(
                                    `${message?.mensaje?.asunto}`,
                                    {
                                        body: message?.mensaje?.contenido,
                                        icon: 'assets/images/esu/logo_esu.png',
                                        vibrate: [
                                            200, 100, 200, 100, 200, 100, 200,
                                        ],
                                    }
                                );
                            }

                            return data.data;
                        }
                        throw new CustomError(
                            data.errorCode,
                            data.errorDescription
                        );
                    })
                );
        }
    }

    /**
     * requestPermission
     *
     * Solicitar permiso para mostrar las notificaciones web.
     * @returns boolean
     */
    public requestPermission() {
        if (this.checkServiceWorkerPushEnabled()) {
            // prueba();
            this.enableServiceWorker();
            this.mandaAllamarElObservable();
        } else {
            this.message(
                'El navegador no soporta las notificaciones web',
                'error'
            );
            console.warn(
                'Las notificaciones web no están soportadas por el navegador'
            );
        }
    }

    /**
     * Comprueba si el navegador soporta la funcionalidad de serviceWorkers y notificaciones web.
     * @returns boolean
     */
    private checkServiceWorkerPushEnabled(): boolean {
        return 'serviceWorker' in navigator && 'PushManager' in window;
    }

    /**
     * Habilita el service worker para recibir las notificaciones.
     */
    private enableServiceWorker(): void {
        navigator.serviceWorker
            .register('/assets/service-worker.js')
            .then((swReg) => {
                console.log('Service Worker esta registrado', swReg);
                this.swRegistration = swReg;
                this.initialiseUI();
            })
            .catch(function (error) {
                console.error('Error Service Worker', error);
                // this.message(`Error al registrar el Service Worker. ${error}` , 'error');
            });
    }

    /**
     * initialiseUI
     *
     * Check if user allow web notifications or asked to user to allow it
     * @returns void
     */
    private initialiseUI(): void {
        // Set the initial subscription value
        this.swRegistration.pushManager
            .getSubscription()
            .then((subscription) => {
                this.isSubscribed = !(subscription === null);
                console.log('Subscripción inicial: ', this.isSubscribed);
                if (this.isSubscribed) {
                    // this.sendSubcriptionObject(subscription);
                } else {
                    console.log('Usuario NO esta suscrito');
                    // this.message('Usuario NO esta suscrito', 'error');
                    this.subscribeUser();
                }
            });
    }

    /**
     * sendSubcriptionObject
     *
     * Send subscription object to backend to send notifications to customer
     * @param {} subscription
     * @returns void
     */
    private sendSubcriptionObject(subscription): void {
        console.log('Enviando subcripción al servidor: ', subscription);

        this.consultarNotificaciones();
        // const apiUrl = `${environment.API_URL_SMPASEGURIDAD}/findAllRol`;
        // // this.httpClient.post(apiUrl, subscription).subscribe();

        // this.httpClient.post(`${apiUrl}/findAllRol`, {
        //   header: this._userService.getHeader()
        // }).subscribe();
        // .pipe(
        // catchError((error) => {
        //   console.error('error', error);
        //   if (error.status === 200) return error.errorDescription;
        //   throw new CustomError( error.status, error.message );
        // }),
        // retry(3),
        // map((data: DataReponse) => {
        //   console.log('data', JSON.stringify(data));
        //   if (data.response === 'OK') return data.data;
        //   throw new CustomError( data.errorCode, data.errorDescription );
        // })
        // );
    }

    /**
     * subscribeUser
     *
     * Create subscription object
     * @returns void
     */
    private subscribeUser(): void {
        const applicationServerKey = this.urlB64ToUint8Array(
            this.applicationServerPublicKey
        );
        this.swRegistration.pushManager
            .subscribe({
                userVisibleOnly: true,
                applicationServerKey: applicationServerKey,
            })
            .then((subscription) => {
                console.log('Usuario suscritó: ', subscription);
                this.sendSubcriptionObject(subscription);
                this.isSubscribed = true;
            })
            .catch(function (err) {
                console.log('Fallo al realizar la subcripción: ', err);
                // this.message(`Fallo al realizar la subcripción. ${err}` , 'error');
            });
    }

    /**
     * urlB64ToUint8Array
     *
     * Convierto la clave pública del servidor a un UintArray
     * @param {} base64String
     * @returns Uint8Array
     */
    private urlB64ToUint8Array(base64String): Uint8Array {
        const padding = '='.repeat((4 - (base64String.length % 4)) % 4);
        const base64 = (base64String + padding)
            .replace(/\-/g, '+')
            .replace(/_/g, '/');

        const rawData = window.atob(base64);
        const outputArray = new Uint8Array(rawData.length);

        for (let i = 0; i < rawData.length; ++i) {
            outputArray[i] = rawData.charCodeAt(i);
        }
        return outputArray;
    }
}

const aut = {
  headers : new HttpHeaders({
      'Authorization': `Basic ${btoa(unescape(encodeURIComponent(`${environment.smpa_apigateway_core_user}:${environment.smpa_apigateway_core_pwd}`)))}`,
  })
}