import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { UserService } from 'app/core/user/user.service';
import { environment } from 'environments/environment';
import { catchError, map, retry } from 'rxjs/operators';
import { CustomError } from '../common/common-service.common';
import { ListPageParameter } from '../lazydatamodel/models/filter.model';
import { DataReponse } from '../models/data-response.model';

@Injectable({
    providedIn: 'root',
})
export class Usuariopermiso {
    constructor(
        private userService: UserService,
        private httpClient: HttpClient
    ) {}

    /*************************************************  METODOS ****************************************************/

    private appiUrl = environment.API_URL_SMPASEGURIDAD;
    listaPermisoRol(listPageParameter: ListPageParameter) {

        return this.httpClient.post(`${this.appiUrl}/findEntriesPermisoRol`,listPageParameter)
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