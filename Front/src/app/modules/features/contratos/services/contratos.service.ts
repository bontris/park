import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { UserService } from 'app/core/user/user.service';
import { Base, CustomError, LoggingLevel } from 'app/shared/common/common-service.common';
import { ListPageParameter } from 'app/shared/lazydatamodel/models/filter.model';
import { DataReponse, DataResponseCount } from 'app/shared/models/data-response.model';
import { environment } from 'environments/environment';
import { map, catchError, retry } from 'rxjs';
import { Contratos } from '../../contratos/models/contratos.model';

@Injectable({
  providedIn: 'root'
})
export class ContratosService extends Base{

  constructor(
    private _httpClient: HttpClient,
    private _userService : UserService
  ) {
	  super();
  }

  private apiUrl = environment.API_URL_SMPAOT;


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
    ): Promise<Contratos[]> {
        this.log(
            'getExportAll: ' +
                totalRecords +
                ' sortColumn: ' +
                sortColumn +
                ' filters: ' +
                filters
        );

        let limitExporter: string = '100';
        let dataExporter: Contratos[] = [];

        if (totalRecords > Number(limitExporter)) {
            let maxRecordPerPage: number = Math.ceil(
                totalRecords / Number(limitExporter)
            );
            for (let index = 0; index < maxRecordPerPage; index++) {
                let resp = await this.findEntriesContratosAsync(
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
            let resp = await this.findEntriesContratosAsync(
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

    async findEntriesContratosAsync(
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
                `${this.apiUrl}/findEntriesContrato`,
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
	 * Metodos CRUD Contratos
	 * ******************************************************************* */

	/**
	 * Busca (a traves del API) un registro de la Entidad Contratos
	 * parameter Parametro API de entrada con el id del registro a consultar
	 */
	findContrato(id: number){
	    return this._httpClient.post<Contratos>(`${this.apiUrl}/findContrato`, {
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
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Contratos. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 */
	countContrato(listPageParameter: ListPageParameter){
	    return this._httpClient.post(`${this.apiUrl}/countContrato`, listPageParameter)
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
	 * Busca (a traves del API) una lista de registros de la entidad Contratos. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 */
	findEntriesContrato(listPageParameter: ListPageParameter){
	    console.log(JSON.stringify(listPageParameter) + 'listPageParameter' + 'paginacion' + JSON.stringify(listPageParameter.pagination)) ;
	    return this._httpClient.post(`${this.apiUrl}/findEntriesContrato`, listPageParameter)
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
	 * Guarda (INSERT O UPDATE) un registro de la Entidad Contratos.
	 */
	saveContrato( parameter: Contratos){
	    return this._httpClient.post(`${this.apiUrl}/saveContrato`, {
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

	 updateContratos(id: number, Contratos: Contratos) {
      Contratos.id = id;
        return this.saveContrato(Contratos);
    }

	/**
	 * Elimina (a traves del API) un registro de la Entidad Contratos
	 */
	deleteContratos( id: number ) {
	    return this._httpClient.post(`${this.apiUrl}/deleteContrato`, {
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
	 * Busca  todos los registros de la entidad ContratosApi
	 */
	findAllContratoList(){
	    return this._httpClient.post<Contratos[]>(`${this.apiUrl}/findAllContrato`, {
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

consultarContratos( ){
  return this._httpClient.post(`${this.apiUrl}/consultarContratos`, {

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
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
