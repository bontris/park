/**
 * Servicio para entidad Tema
 */

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { ListPageParameter } from 'app/shared/lazydatamodel/models/filter.model';
import { DataReponse, DataResponseCount } from 'app/shared/models/data-response.model';
import { environment } from 'environments/environment';
import { map,  catchError, retry } from 'rxjs/operators';
import { UserService } from 'app/core/user/user.service';
import { Base, CustomError, LoggingLevel } from 'app/shared/common/common-service.common';
import { CambiarEstadoNotificacionParameter, ConsultaSuscripcionesNotificacionParameter, Notificacion } from '../models/notificacion.model';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Injectable({
  providedIn: 'root'
})

export class NotificacionService extends Base {

  constructor(
    private _httpClient: HttpClient,
    private _userService : UserService
  ) { 
	  super();  
  }

  private apiUrl = environment.API_URL_SMPAREPORTES;
  
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

      /** Consulta todos los datos de la entidad y los exporta en un archivo CSV */
	  async getExportAllCsv(totalRecords: number, sortColumn, filters) {
        this.log(
            'getExportAllCsv: ' +
                totalRecords +
                ' sortColumn: ' +
                sortColumn +
                ' filters: ' +
                filters
        );
    }

    /** Consulta todos los datos de la entidad y los exporta en un archivo  */
    async getExportAll(
        totalRecords: number,
        sortColumn,
        filters
    ): Promise<Notificacion[]> {
        this.log(
            'getExportAll: ' +
                totalRecords +
                ' sortColumn: ' +
                sortColumn +
                ' filters: ' +
                filters
        );

        let limitExporter: string = '100';
        let dataExporter: Notificacion[] = [];

        if (totalRecords > Number(limitExporter)) {
            let maxRecordPerPage: number = Math.ceil(
                totalRecords / Number(limitExporter)
            );
            for (let index = 0; index < maxRecordPerPage; index++) {
                let resp = await this.findEntriesNotificacionAsync(
                    String(index),
                    limitExporter,
                    sortColumn,
                    filters
                );
                resp.forEach((element) => {
                    dataExporter.push(element);
                });
            }
        } else {
            let resp = await this.findEntriesNotificacionAsync(
                String(0),
                limitExporter,
                sortColumn,
                filters
            );
            resp.forEach((element) => {
                dataExporter.push(element);
            });
        }
        return dataExporter;
    }

    async findEntriesNotificacionAsync(
        pageIndex: string,
        pageSize: string,
        sortColumn,
        filters
    ) {
        let listPageParameter = this.searchData(
            filters,
            this.getPagination(String(pageIndex), String(pageSize), sortColumn),
            this._userService.getHeader(),
            null
        );

        let response = await this._httpClient
            .post(
                `${this.apiUrl}/findEntriesNotificacion`,
                listPageParameter
            )
            .pipe(
                map((response: DataReponse) => {
                    return response.data;
                })
            )
            .toPromise();
        return response;
    }

//*** SM-APPBUILDER:USER-CONTENT:END ***
			
	/* **********************************************************************
	 * Metodos CRUD Notificacion
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Notificacion
	 * parameter Parametro API de entrada con el id del registro a consultar
	 */
	findNotificacion(id: number){
	    return this._httpClient.post<Notificacion>(`${this.apiUrl}/findNotificacion`, { 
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
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Notificacion. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 */
	countNotificacion(listPageParameter: ListPageParameter){
	    return this._httpClient.post(`${this.apiUrl}/countNotificacion`, listPageParameter)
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
            	})       
	    );	
	}
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Notificacion. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 */
	findEntriesNotificacion(listPageParameter: ListPageParameter){
	    console.log(JSON.stringify(listPageParameter) + 'listPageParameter' + 'paginacion' + JSON.stringify(listPageParameter.pagination)) ;
	    return this._httpClient.post(`${this.apiUrl}/findEntriesNotificacion`, listPageParameter)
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
		 * Consulta las suscripciones de Notificacion 
		 * parameter Parametro API de entrada con los datos del registro a crear
		 * */
		consultaSuscripcionesNotificaciones(parameter: ConsultaSuscripcionesNotificacionParameter){
			console.log(JSON.stringify(parameter) + 'consultaSuscripcionesNotificaciones' ) ;
			return this._httpClient.post(`${this.apiUrl}/consultaSuscripcionesNotificaciones`, parameter)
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
		 * Consulta las suscripciones de Notificacion 
		 * parameter Parametro API de entrada con los datos del registro a crear
		 * */
		 actualizarSuscripciones(parameter){
			console.log(JSON.stringify(parameter) + 'actualizarSuscripciones' ) ;
			return this._httpClient.post(`${this.apiUrl}/actualizarSuscripciones`, parameter)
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
	 * Elimina (a traves del API) un registro de la Entidad Notificacion
	 */
	deleteNotificacion( id: number ) {
	    return this._httpClient.post(`${this.apiUrl}/deleteNotificacion`, {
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
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:otherMethods: ***

	cambiarEstadoNotificaciones(parameter: CambiarEstadoNotificacionParameter){ 
		console.log(JSON.stringify(parameter) + 'cambiarEstadoNotificaciones' ) ;
		return this._httpClient.post(`${this.apiUrl}/cambiarEstadoNotificaciones`, parameter)	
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
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
