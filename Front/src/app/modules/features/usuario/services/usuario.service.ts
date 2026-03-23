/**
 * Servicio para entidad Permiso
 */

import { HttpClient, HttpStatusCode } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { ListPageParameter } from 'app/shared/lazydatamodel/models/filter.model';
import { DataReponse, DataResponseCount } from 'app/shared/models/data-response.model';
import { environment } from 'environments/environment';
import { map,  catchError, retry } from 'rxjs/operators';
import { throwError } from 'rxjs';
import { Base, CustomError, LoggingLevel } from 'app/shared/common/common-service.common';
import { UserService } from 'app/core/user/user.service';
import { Usuario } from '../models/usuario.model';


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Injectable({
  providedIn: 'root'
})

export class UsuarioService extends Base {

  constructor(
    private _httpClient: HttpClient,
    private _userService : UserService
  ) {
	  super();
   }

  private apiUrl = environment.API_URL_SMPASEGURIDAD;
  

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			
	/* **********************************************************************
	 * Metodos CRUD Usuario
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Usuario
	 * parameter Parametro API de entrada con el id del registro a consultar
	 */
	 findUsuario(id: number) {
        return this._httpClient
            .post<Usuario>(`${this.apiUrl}/findUsuario`, {
                data: id,
                header: this._userService.getHeader(),
            })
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
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Usuario. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 */
	 countUsuario(listPageParameter: ListPageParameter) {
        this.log('countUsuario');
        return this._httpClient
            .post(`${this.apiUrl}/countUsuario`, listPageParameter)
            .pipe(
                retry(3),
                catchError((error) => {
                    this.log(`Error: ${JSON.stringify(error)}`, LoggingLevel.error);
                    this.error(error.message)
                    if (error.status === 200) return error.errorDescription;
                    throw new CustomError(error.status, error.message);
                }),
                map((data: DataResponseCount) => {
                    this.log(data);
                    if (data.response === 'OK') return String(data.count);
                    throw new CustomError( data.errorCode, data.errorDescription );
              }));
    }
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Usuario. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 */
	 findEntriesUsuario(listPageParameter: ListPageParameter) {
        console.log(
            JSON.stringify(listPageParameter) +
                'listPageParameter' +
                'paginacion' +
                JSON.stringify(listPageParameter.pagination)
        );
        return this._httpClient
            .post(`${this.apiUrl}/findEntriesUsuario`, listPageParameter)
            .pipe(
                catchError((error) => {
                    if (error.status === 200) return error.errorDescription;
                    throw new CustomError(error.status, error.message);
                }),
                retry(3),
                map((data: DataReponse) => {
                    if (data.response === 'OK') return data.data;
                    throw new CustomError( data.errorCode, data.errorDescription );
                })
            );
    }
	
	

	/**
	 * Guarda (INSERT O UPDATE) un registro de la Entidad Usuario. 
	 */
	 saveUsuario(parameter: Usuario) {
        console.log('Service saveUser ********** ' + JSON.stringify(parameter));

        return this._httpClient
            .post(`${this.apiUrl}/saveUsuario`, {
                data: parameter,
                header: this._userService.getHeader(),
            })
            .pipe(
                catchError((error): any => {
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
	  
	updateUsuario(id: number, user: Usuario) {
        user.id = id;
        return this.saveUsuario(user);
    }

	/**
	 * Elimina (a traves del API) un registro de la Entidad Usuario
	 */
	 deleteUsuario(id: number) {
        return this._httpClient
            .post(`${this.apiUrl}/deleteUsuario`, {
                data: id,
                header: this._userService.getHeader(),
            })
            .pipe(
                catchError((error) => {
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

    cambiarPassword(id: number, password: string, passwordOld: string) {
        return this._httpClient
            .post(`${this.apiUrl}/cambiarPassword`, {
                userId: id,
                password: password,
                passwordOld: passwordOld,
                rolUsuario: this.getRoleCategory(),
                header: this._userService.getHeader(),
            })
            .pipe(
                catchError((error) => {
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

    getRoleCategory() {
        return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
    }

}
