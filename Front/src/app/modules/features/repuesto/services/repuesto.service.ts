/**
 * Servicio para entidad RepuestosPorTipoVehiculo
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
import { Repuesto } from '../models/repuesto.model';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Injectable({
  providedIn: 'root'
})

export class RepuestoService extends Base {

  constructor(
    private _httpClient: HttpClient,
    private _userService : UserService
  ) { 
	  super();  
  }

  private apiUrl = environment.API_URL_REPUESTOS;
  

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
    ): Promise<Repuesto[]> {
        this.log(
            'getExportAll: ' +
                totalRecords +
                ' sortColumn: ' +
                sortColumn +
                ' filters: ' +
                filters
        );

        let limitExporter: string = '100';
        let dataExporter: Repuesto[] = [];

        if (totalRecords > Number(limitExporter)) {
            let maxRecordPerPage: number = Math.ceil(
                totalRecords / Number(limitExporter)
            );
            for (let index = 0; index < maxRecordPerPage; index++) {
                let resp = await this.findEntriesRepuestoAsync(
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
            let resp = await this.findEntriesRepuestoAsync(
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

    async findEntriesRepuestoAsync(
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
                `${this.apiUrl}/findEntriesRepuesto`,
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
	 * Metodos CRUD Repuesto
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Repuesto
	 * parameter Parametro API de entrada con el id del registro a consultar
	 */
	findRepuesto(id: number){
	    return this._httpClient.post<Repuesto>(`${this.apiUrl}/findRepuesto`, { 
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
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Repuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 */
	countRepuesto(listPageParameter: ListPageParameter){
	    return this._httpClient.post(`${this.apiUrl}/countRepuesto`, listPageParameter)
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
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Repuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 */
	 countRepuestosPorTipoVehiculo(listPageParameter: ListPageParameter){
	    return this._httpClient.post(`${this.apiUrl}/countRepuestosPorTipoVehiculo`, listPageParameter)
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
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Repuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 */
	 countBuscarRepuesto(parameter : any){
	    return this._httpClient.post(`${this.apiUrl}/countBuscarRepuesto`, {
			pagination:parameter.paginacion,
			filtro:parameter.filtro,
			sistemaId:parameter.sistemaId,
			subsistemaId:parameter.subsistemaId,
			marcaId:parameter.marcaId,
			serieId:parameter.serieId,
			clase:parameter.clase,
        	tipoCombustible:parameter.tipoCombustible ,   
			categoriaTallerId:parameter.categoriaTallerId,        
	      header: this._userService.getHeader()
	    })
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
					console.log('data  countBuscarRepuesto '+JSON.stringify(data));
                    if (data.response === 'OK') return String(data.data);
                    throw new CustomError( data.errorCode, data.errorDescription );
            	})       
	    );	
	}
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Repuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 */
	findEntriesRepuesto(listPageParameter: ListPageParameter){
	    console.log(JSON.stringify(listPageParameter) + 'listPageParameter' + 'paginacion' + JSON.stringify(listPageParameter.pagination)) ;
	    return this._httpClient.post(`${this.apiUrl}/findEntriesRepuesto`, listPageParameter)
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
	 * Guarda (INSERT O UPDATE) un registro de la Entidad Repuesto. 
	 */
	saveRepuesto( parameter: Repuesto){
	    return this._httpClient.post(`${this.apiUrl}/saveRepuesto`, { 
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
	  
	 updateRepuesto(id: number, repuesto: Repuesto) {
        repuesto.id = id;
        return this.saveRepuesto(repuesto);
    }

	/**
	 * Elimina (a traves del API) un registro de la Entidad Repuesto
	 */
	deleteRepuesto( id: number ) {
	    return this._httpClient.post(`${this.apiUrl}/deleteRepuesto`, {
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
	 * Buscar Repuestos	
	*/
	buscarRepuesto( parameter : any){
		console.log("lo que llega para enviar al core buscar repuesto... "+JSON.stringify(parameter));
	    return this._httpClient.post(`${this.apiUrl}/buscarRepuesto`, {
			pagination:parameter.paginacion,
			filtro:parameter.filtro,
			sistemaId:parameter.sistemaId,
			subsistemaId:parameter.subsistemaId,
			marcaId:parameter.marcaId,
			serieId:parameter.serieId,
			clase:parameter.clase,
        	tipoCombustible:parameter.tipoCombustible ,  
			categoriaTallerId:parameter.categoriaTallerId,        
	      header: this._userService.getHeader()
	    })
	    .pipe(
	      catchError((error) => {
	        if(error.status === 200)
	          return error.errorDescription;
			  throw new CustomError( error.status, error.message );  
	      }),
	      retry(3),
	      map((data: DataReponse) => {
	       // debugger;
	        if(data.response === 'OK')
	          return data.data
	        else
	          return catchError( () => data.errorDescription )
	      })
	    );	
	}

	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:otherMethods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
