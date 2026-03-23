import { HttpClient, HttpStatusCode } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { ListPageParameter } from 'app/shared/lazydatamodel/models/filter.model';
import { DataReponse, DataResponseCount } from 'app/shared/models/data-response.model';
import { environment } from 'environments/environment';
import { map,  catchError, retry } from 'rxjs/operators';
import { throwError } from 'rxjs';
import { Base, CustomError, LoggingLevel } from 'app/shared/common/common-service.common';
import { UserService } from 'app/core/user/user.service';
import { Permisorol, PermisorolIdPermisoId } from '../models/permisorol.model';

@Injectable({
  providedIn: 'root'
})

export class PermisorolService extends Base {

  constructor(
    private _httpClient: HttpClient,
    private _userService : UserService
  ) { 
	  super();  
  }

	private apiUrl = environment.API_URL_SMPASEGURIDAD;

  /**
	 * Guarda (INSERT O UPDATE) un registro. 
	 */
   savePermisoRol( parameter: Permisorol){
    return this._httpClient.post(`${this.apiUrl}/savePermisoRol`, { 
        data: parameter,
      header: this._userService.getHeader() })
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
   * obtiene la lista de permiso-rol
   * */
  getPermisosRol(id: number){
    return this._httpClient.post<Permisorol>(`${this.apiUrl}/getPermisosRol`, { 
        rolId: id,
        header: this._userService.getHeader()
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

/***
 * obtiene id de permisoRol con un rolId + permisoId
 */
 findPermisoIdRolId(parameter: PermisorolIdPermisoId){
  return this._httpClient.post<Permisorol>(`${this.apiUrl}/getPermisoRol`, { 
      rolId: parameter.rolId,
      permisoId: parameter.permisoId,
      header: this._userService.getHeader()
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
 * Elimina (a traves del API) un registro
*/
	deletePermisoRol( id: number ) {
    console.log("id eliminar : "+id);
    return this._httpClient.post(`${this.apiUrl}/deletePermisoRol`, {
      data: id,
      header: this._userService.getHeader()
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

}


