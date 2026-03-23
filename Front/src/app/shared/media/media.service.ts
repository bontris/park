import { HttpClient, HttpHeaders, HttpStatusCode } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { ListPageParameter } from 'app/shared/lazydatamodel/models/filter.model';
import {
    DataReponse,
    DataResponseCount,
} from 'app/shared/models/data-response.model';
import { environment } from 'environments/environment';
import { map, catchError, retry } from 'rxjs/operators';
import { throwError } from 'rxjs';
import {
    Base,
    CustomError,
    LoggingLevel,
} from 'app/shared/common/common-service.common';
import { UserService } from 'app/core/user/user.service';

@Injectable({
    providedIn: 'root',
})
export class MediaService extends Base {
    constructor(
        private _httpClient: HttpClient,
        private _userService: UserService
    ) {
        super();
    }

    private apiUrl = environment.API_URL_SMPAMEDIA;

    crearArchivo(parameter) {
		console.log('parameter createArchivo', parameter);
        return this._httpClient
            .post(`${this.apiUrl}/crearArchivo`, {
                nombre : parameter.nombre,
				publico: parameter.publico,
				descripcion: parameter.descripcion,
				usuario: parameter.usuario,
                header: this._userService.getHeader(),
            })
            .pipe(
                catchError((error) => {
                    console.error('error', error);
                    if (error.status === 200) {
                        return error.errorDescription;
                    }
                    throw new CustomError(error.status, error.message);
                }),
                retry(3),
                map((data: DataReponse) => {
                    if (data.response === 'OK') {
                        return data.data;
                    }
                    throw new CustomError(
                        data.errorCode,
                        data.errorDescription
                    );
                })
            );
    }

    getTenantId() {
        return JSON.parse(localStorage.getItem('authenticatedData')).tenantId;
    }

    getUserId() {
        return JSON.parse(localStorage.getItem('authenticatedData')).userId;
    }

    getSource() {
        return 'Angular';
    }

    getApiTraceId() {
        return 'f9ad513d-2a62-4ea7-b04b-73ac8d88afce';
    }

    descargaArchivo(parameter):any {
        // {{URL}}/api/v1/media/descargaArchivo/id/3?tenantId=sm&userId=4&source=test-postman&apiTraceId=f9ad513d-2a62-4ea7-b04b-73ac8d88afce
        console.log('parameter descargaArchivo', parameter);
        return this._httpClient
            .get(`${this.apiUrl}/descargaArchivo/id/${parameter}?tenantId=${this.getTenantId()}&userId=${this.getUserId()}&source=${this.getSource()}&apiTraceId=${this.getApiTraceId()}`,{responseType: 'blob'});
          /*  .pipe(
                catchError((error) => {
                    console.error('error', error);
                    if (error.status === 200) {
                        return error.errorDescription;
                    }
                    throw new CustomError(error.status, error.message);
                }),
                //retry(3),
                map((data: DataReponse) => {
                    if (data.response === 'OK') {
                        return data.data;
                    }
                    throw new CustomError(
                        data.errorCode,
                        data.errorDescription
                    );
                })
            );*/
    }
                    
    descargaArchivoCode(parameter):any {
        // {{URL}}/api/v1/media/descargaArchivo/id/3?tenantId=sm&userId=4&source=test-postman&apiTraceId=f9ad513d-2a62-4ea7-b04b-73ac8d88afce
        console.log('parameter descargaArchivoCode', parameter);
        return this._httpClient
            .get(`${this.apiUrl}/descargaArchivo/cod/${parameter}?tenantId=${this.getTenantId()}&userId=${this.getUserId()}&source=${this.getSource()}&apiTraceId=${this.getApiTraceId()}`,{responseType: 'blob'});
    }


    cargaArchivo(parameter: FormData) {
		console.log('parameter cargaArchivo', parameter);

		const httpOptions = {
			headers: new HttpHeaders({
				  'Content-Type':  'multipart/form-data',
                //   'Accept-Encoding': 'gzip, deflate, br',
                    // 'Accept': '*/*',
			})
	  };

        return this._httpClient
            .post(`${this.apiUrl}/cargaArchivo`, parameter)
           
            .pipe(
                catchError((error) => {
                    console.error('error', error);
                    if (error.status === 200) {
                        return error.errorDescription;
                    }
                    throw new CustomError(error.status, error.message);
                }),
                retry(3),
                map((data: any) => {
                    if (data.response === 'OK') {
                        return data.data;
                    }
                    throw new CustomError(
                        data.errorCode,
                        data.errorDescription
                    );
                })
            );
    }

    FindArchivo(parameter) {
		console.log('parameter findArchivo', parameter);
        return this._httpClient
            .post(`${this.apiUrl}/findArchivo`, {
                
                data : parameter,
                header: this._userService.getHeader(),
            })
            .pipe(
                catchError((error) => {
                    console.error('error', error);
                    if (error.status === 200) {
                        return error.errorDescription;
                    }
                    throw new CustomError(error.status, error.message);
                }),
                retry(3),
                map((data: DataReponse) => {
                    if (data.response === 'OK') {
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
