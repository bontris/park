import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { ListPageParameter } from 'app/shared/lazydatamodel/models/filter.model';
import { DataReponse, DataResponseCount } from 'app/shared/models/data-response.model';
import { environment } from 'environments/environment';
import { map,  catchError, retry } from 'rxjs/operators';
import { UserService } from 'app/core/user/user.service';
import { Base, CustomError, LoggingLevel } from 'app/shared/common/common-service.common';
import { OrdenTrabajo } from '../models/ordentrabajo.model';


@Injectable({
  providedIn: 'root'
})

export class FormularioIngresoService extends Base {

  constructor(
    private _httpClient: HttpClient,
    private _userService : UserService
  ) { 
	  super();  
  }

  	private apiUrl = environment.API_URL_SMPAOT;
  
	crearIngreso(ordenTrabajoId: number){
		return this._httpClient.post(`${this.apiUrl}/crearIngreso`, {
			otId: ordenTrabajoId,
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

	saveOrdenTrabajo(parameter ) {
		return this._httpClient.post(`${this.apiUrl}/crearOT`, {
	        placa: parameter.placa,
			descripcion: parameter.descripcion,
	      	header: this._userService.getHeader() })
	    .pipe(
			catchError((error) => {
				console.error('error', error);
				if (error.status === 200){
					 return error.errorDescription;
				}
				throw new CustomError( error.status, error.message );
			}),
			retry(3),
			map((data: DataReponse) => {
				if (data.response === 'OK'){
					 return data.data;
				}
				throw new CustomError( data.errorCode, data.errorDescription );
			})
	    );
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
