import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { catchError, map, Observable, of, retry, switchMap, throwError } from 'rxjs';
import { AuthUtils } from 'app/core/auth/auth.utils';
import { UserService } from 'app/core/user/user.service';

/** VARIABLES DE ENTORNO */
import { environment } from '../../../environments/environment';
import { User } from '../user/user.types';
import { RolService } from 'app/modules/features/rol/services/rol.service';
import { PermisorolService } from 'app/modules/features/rol/services/permisorol.service';
import { Rol } from 'app/modules/features/rol/models/rol.model';
import { PermisorolPermiso } from 'app/modules/features/rol/models/permisorol.model';
import { CustomError } from 'app/shared/common/common-service.common';
import { DataReponse } from 'app/shared/models/data-response.model';

@Injectable()
export class AuthService{
    private _authenticated: boolean = false;

    /**URL API EntryPoint */
    private apiUrl = `${environment.apiUrlSmSecurtity}`;
    private apiUrlRefresh=`${environment.apiUrlSmpaSeguridad}`;

    idRol: number;
    keyCategoria: string;
    tenantId: string;
    listaPermisos= new Map;
    formdatau=new FormData()

    /**
     * Constructor
     */
    constructor(
        private _httpClient: HttpClient,
        private _userService: UserService,
        private rolService: RolService,
        private permisorolService: PermisorolService,
    ){ }

    // -----------------------------------------------------------------------------------------------------
    // @ Accessors
    // -----------------------------------------------------------------------------------------------------


    /**
     * Setter & getter for access token
     */
    set accessToken(token: string)
    {
        localStorage.setItem('accessToken', token);
    }

    get accessToken(): string
    {
        return localStorage.getItem('accessToken') ?? '';
    }

    set refreshToken(token: string)
    {
        localStorage.setItem('refreshToken', token);
    }

    get refreshToken(): string
    {
        return localStorage.getItem('refreshToken') ?? '';
    }

    set accessTenantId(tenantId: string)
    {
        localStorage.setItem('tenantId', tenantId);
    }

    get accessTenantId(): string
    {
        return localStorage.getItem('tenantId') ?? '';
    }

    /**
     * Setter & getter for authenticated
     */
    set authenticatedData(authenticated: User) {
        console.log('set authenticatedData ' + JSON.stringify(authenticated));
        localStorage.setItem('authenticatedData', JSON.stringify(authenticated).toString());
        this.listaPermisoRol();
    }

    get authenticatedData(): User {
        return JSON.parse(localStorage.getItem('authenticatedData'));
    }


    // -----------------------------------------------------------------------------------------------------
    // @ Public methods
    // -----------------------------------------------------------------------------------------------------

    /**
     * Forgot password
     *
     * @param email
     */
     forgotPassword(email: string): Observable<any>
    {
        return this._httpClient.post(`${this.apiUrl}/resetPassword`,
            {
                "email": email,
                "header" : {
                    "userId" : "1",
                    "token" : null,
                    "source" : "test",
                    "externalUser" : null,
                    "apiTraceId" : "Angular-Test",
                    "tenantId":  "sm"
                }
            }, aut).
         pipe(
             catchError(err => {
                 console.log(err);
                    throw new CustomError( err, err.message );
                }),
                retry(3),
			map((data: DataReponse) => {
                if(data.response == 'ERROR'){
                    throw new CustomError( data.errorCode, data.errorDescription );
                } else {
                    return data.response;
                }
				// if (data.response === 'OK') return data.data;
			})
            );

    }


    verificarToken(token: string){
	    return this._httpClient.post(`${this.apiUrl}/validarToken`, {
            "token": token,
            "header" : {
                "userId" : "1",
                "token" : null,
                "source" : "test",
                "externalUser" : null,
                "apiTraceId" : "Angular-Test",
                "tenantId":  "sm"
            }
        }, aut)
	    .pipe(
			catchError((error) => {
				console.error('error', error);
				if (error.status === 200) return error.errorDescription;
				throw new CustomError( error.status, error.message );
			}),
			retry(3),
			map((data: DataReponse) => {
				if (data.response === 'OK') return data.data;
				throw new CustomError( data.errorCode, data.errorDescription );
			})
	    );
	}


    cambiarPassword(email: string, password: string, token: string) {
        return this._httpClient
            .post(`${this.apiUrl}/cambiarPassword`, {
                userEmail: email,
                token: token,
                password: password,
                header : {
                    "userId" : "1",
                    "token" : null,
                    "source" : "test",
                    "externalUser" : null,
                    "apiTraceId" : "Angular-Test",
                    "tenantId":  "sm"
                }
            }, aut)
            .pipe(
                catchError((error) => {
                    if (error.status === 200) return error.errorDescription;
                    throw new CustomError( error.status, error.message );
                }),
                retry(3),
                map((data: DataReponse) => {
                    console.log('data', data);
                    if (data.response === 'OK') return data.data;
                    throw new CustomError( data.errorCode, data.errorDescription );
                })
            );
    }

    /**
     * Reset password
     *
     * @param password
     */
     resetPassword(token: string, password: string): Observable<any>
     {
         return this._httpClient.post(`${this.apiUrl}/validarToken`,
         {
             "token": token,
             "password": password,
             "header" : {
                 "userId" : "1",
                 "token" : null,
                 "source" : "test",
                 "externalUser" : null,
                 "apiTraceId" : "Angular-Test",
                 "tenantId":  "sm"
             }
         }, aut).
      pipe(
          catchError(err => {
              console.log(err);
                 throw new CustomError( err, err.message );
             }),
             retry(3),
         map((data: DataReponse) => {
             if(data.response == 'ERROR'){
                 throw new CustomError( data.errorCode, data.errorDescription );
             } else {
                 return data.response;
             }
             // if (data.response === 'OK') return data.data;
         })
         );
     }



    /**
     * Sign in
     *
     * @param credentials
     */
    signIn(credentials: { email: string; password: string }): Observable<any>
    {
        // Throw error, if the user is already logged in
        if ( this._authenticated )
        {
            return throwError('User is already logged in.');
        }

        //Implement the connection to the API to smsecurity
        const formData = new FormData();
        formData.append('username', credentials.email.toLowerCase().trim());
        formData.append('password', credentials.password);
        formData.append('grant_type', environment.grantType);


        
        // NUEVO

        console.log('aut' + JSON.stringify(aut));
        return this._httpClient.post(`${this.apiUrl}/tokauth`, formData, aut ).pipe(
            switchMap((response: any) => {
                catchError(error => {
                    console.log('error' + JSON.stringify(error));
                    return throwError(error);
                })
                console.log('response:::' + JSON.stringify(response));
                if (response.response === 'ERROR') {
                    return throwError(response.errordescription);
                }
                //Validate the response from the API in the token
                if(response.token == '' || response.token == null || response.token == undefined) {
                    return throwError('El token no es valido');
                }

                // Store the access token in the local storage
                this.accessToken = response.token;

                // Store the refresh token in the local storage
                this.refreshToken = response.refreshToken;

                // Store the tenantId in the local storage
                this.accessTenantId = response.tenantId;

                // Set the authenticated flag to true
                this._authenticated = true;

                // Store the user on the user service
                this._userService.user = response.userName;

                //Store the access authentication
                this.authenticatedData = response;

                // Return a new observable with the response
                return of(response);
            })
        );
        //FIN NUEVO

        // tokauth
        // /oauth/token
        // return this._httpClient.post(`${this.apiUrl}/oauth/token`, formData,
        //     { headers: this.httpHeaderOptions(credentials.email, credentials.password) } ).pipe(
        //     switchMap((response: any) => {

        //         //Validate the response from the API in the token
        //         if(response.access_token == '' || response.access_token == null || response.access_token == undefined) {
        //             return throwError('El token no es valido');
        //         }

        //         // Store the access token in the local storage
        //         this.accessToken = response.access_token;


        //         // Set the authenticated flag to true
        //         this._authenticated = true;

        //         // Store the user on the user service
        //         this._userService.user = response.user;

        //         // Return a new observable with the response
        //         return of(response);
        //     })
        // );
    }

    /**
     * Sign in using the access token
     */
    signInUsingToken(): Observable<any>
    {
       /** Nuevo*/
        console.log('signInUsingToken');

        //New while for the token exist in the session currently
        if(this.accessToken == '' || this.accessToken == null || this.accessToken == undefined) {
            localStorage.removeItem('accessToken');
            return of(false);
        } else {
            return of(true);
        }
        /** Nuevo fin */

        // Renew token
        return this._httpClient.post('api/auth/refresh-access-token', {
            accessToken: this.accessToken
        }).pipe(
            catchError(() => {

            //clean local storage
            if(this.accessToken == '' || this.accessToken == null || this.accessToken == undefined) {
                localStorage.removeItem('accessToken');
                return of(false);
            }
                // Return false
                of(false)
            } ),
            switchMap((response: any) => {

                //clean local storage
                if(response.accessToken == '' || response.accessToken == null || response.accessToken == undefined) {
                    localStorage.removeItem('accessToken');
                    return of(false);
                }

                // Store the access token in the local storage
                this.accessToken = response.accessToken;

                // Set the authenticated flag to true
                this._authenticated = true;

                // Store the user on the user service
                this._userService.user = response.user;

                // Return true
                return of(true);
            })
        );
    }

    /**
     * Sign out
     */
    signOut(): Observable<any>
    {
        // Remove the access token from the local storage
        localStorage.removeItem('accessToken');
        // Remove the access token from the local storage
        localStorage.removeItem('refreshToken');

        // Remove the authenticated Data from the local storage
        localStorage.removeItem('authenticatedData');

        localStorage.removeItem('listaPermisos');

        // Set the authenticated flag to false
        this._authenticated = false;

        // Return the observable
        return of(true);
    }

    /**
     * Sign up
     *
     * @param user
     */
    signUp(user: { name: string; email: string; password: string; company: string }): Observable<any>
    {
        return this._httpClient.post('api/auth/sign-up', user);
    }

    /**
     * Unlock session
     *
     * @param credentials
     */
    unlockSession(credentials: { email: string; password: string }): Observable<any>
    {
        return this._httpClient.post('api/auth/unlock-session', credentials);
    }

    /**
     * Check the authentication status
     */
    check(): Observable<boolean>
    {
        /** Nuevo */
        //console.log('check');

        //Check the access token validity
        // console.log('check token' + this.accessToken);
        if(this.accessToken == '' || this.accessToken == null || this.accessToken == undefined) {
           localStorage.removeItem('accessToken');
           localStorage.removeItem('authenticatedData');
           localStorage.removeItem('listaPermisos');
          // console.log('check token nulo o vacio '+this.accessToken);
           return of(false);
       }
       /** Nuevo fin  */

        // Check if the user is logged in
        if ( this._authenticated &&  !AuthUtils.isTokenExpired(this.accessToken) )
        {
            //console.log('check _authenticated '+this._authenticated);
            return of(true);
        }/**Inicio refreshtoken */
        else if(!AuthUtils.isTokenExpired(this.refreshToken)) {
            console.log('check _authenticated::'+this._authenticated+ ' ==>expiro el accessToken Se procede a refrescartokens ');
            /** LLamada a refrescar el token */
            return  this.refrescartokenAuth();

         }
         else{
            console.log('check _authenticated::'+this._authenticated+ ' ==> expiro el accessToken y refreshToken, se procede a salir del sistema');
            // Set the authenticated flag to false
             this._authenticated = false;
            return of(false);
         }/**Fin */
        
        // Check the access token availability
        if ( !this.accessToken )
        {
            //console.log('check _token availability '+this.accessToken);
            // this.signOut();
            return of(false);
        }

        // Check the access token expire date
        if ( AuthUtils.isTokenExpired(this.accessToken) )
        {
            // this.signOut();
              return of(false);
            /** refrescar token */
            //console.log('check isTokenExpired ==expiro el token');
            /** LLamada a refrescar el token */
            //this.refrescartokenAuth();
            /** Fin*/

        }

        // If the access token exists and it didn't expire, sign in using it
        return this.signInUsingToken();
    }

    /*** obtener lista de permiso-rol */
  listaPermisoRol(){
    let UsuarioRolId = JSON.parse(localStorage.getItem('authenticatedData'));
    if (UsuarioRolId.roleId) {
      this.rolService.findRol(UsuarioRolId.roleId).subscribe({
        next: (data: Rol) => {
          this.idRol = data.id;
          this.keyCategoria = data.categoria;
          this.permisorolService.getPermisosRol(this.idRol).subscribe({
            next: (data2: PermisorolPermiso[]) => {
              if(data2){
                //console.log('permisososososos :::> '+JSON.stringify(data2[0].permisos));
                localStorage.setItem('listaPermisos', JSON.stringify(data2[0].permisos));
              }
          },
          error: (err) => {
            this.getMessage(err);
          },
          });
        },
        error: (err) => {
          this.getMessage(err);
        }
      });
    }
  }
  getMessage(err: any) {
    throw new Error('Method not implemented.');
  }

  /** Funcion para llamar el actualizar el token */
refrescartokenAuth(){
         
        // Renew token
        const tokenre = {

            headers : new HttpHeaders({
                'Authenticate': `Bearer ${this.refreshToken}`,
            })
        }

        console.log('tokenre:::' + JSON.stringify(tokenre));

        return this._httpClient.get(`${this.apiUrlRefresh}/refreshtoken`, tokenre ).pipe(
           switchMap((response: any) => {
               catchError(error => {
                   console.log('error' + JSON.stringify(error));
                   return throwError(error);
               })
               console.log('response refrescartokenAuth:::');
               if (response.response === 'ERROR') {
                   return throwError(response.errordescription);
               }
               //Validate the response from the API in the token
               if(response.token == '' || response.token == null || response.token == undefined) {
                   return throwError('El token no es valido');
               }

               // Store the access token in the local storage
               this.accessToken = response.token;

               // Store the refresh token in the local storage
               this.refreshToken = response.refreshToken;

               // Store the tenantId in the local storage
               this.accessTenantId = response.tenantId;

               // Set the authenticated flag to true
               this._authenticated = true;

               // Store the user on the user service
               this._userService.user = response.userName;

               //Store the access authentication
               this.authenticatedData = response;

               // Return a new observable with the response
               return of(true);
           })
       );        
    }
  
    
}

const aut = {

    headers : new HttpHeaders({
        'Authorization': `Basic ${btoa(unescape(encodeURIComponent(`${environment.smpa_apigateway_core_user}:${environment.smpa_apigateway_core_pwd}`)))}`,
    })
}

