/**
 * Servicio para entidad TrazabilidadOt
 */

import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { ListPageParameter } from 'app/shared/lazydatamodel/models/filter.model';
import { DataReponse, DataResponseCount } from 'app/shared/models/data-response.model';
import { environment } from 'environments/environment';
import { map,  catchError, retry } from 'rxjs/operators';
import { UserService } from 'app/core/user/user.service';
import { Base, CustomError, LoggingLevel } from 'app/shared/common/common-service.common';
import { ActualizarOrdenTrabajo, EditarDescripcionOrdenTrabajo, OrdenTrabajo, OrdenTrabajoExport, Trazabilidad } from '../models/ordentrabajo.model';
import { RepuestosOt } from '../models/repuestosot.model';
import { ServiciosOt } from '../models/serviciosot.model';
import { RepuestosOtService } from '../services/repuestosot.service';
import { ServiciosOtService } from '../services/serviciosot.service';
import { GenerarReporteParameter } from '../models/tiporeporte.model';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Injectable({
  providedIn: 'root'
})

export class OrdenTrabajoService extends Base {

  constructor(
    private _httpClient: HttpClient,
    private _userService : UserService,
	private repuestosOtService: RepuestosOtService,
    private serviciosOtService: ServiciosOtService,
  ) {
	  super();
  }

  private apiUrl = environment.API_URL_SMPAOT;
  private apiReporteUrl = environment.API_URL_SMPAREPORTES;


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
	 async getExportExcelAll(
        totalRecords: number,
        sortColumn,
        filters
    ): Promise<OrdenTrabajoExport[]> {
        this.log(
            'getExportAll: ' +
                totalRecords +
                ' sortColumn: ' +
                sortColumn +
                ' filters: ' +
                filters
        );

        let limitExporter: string = '100';
        let dataExporter: OrdenTrabajoExport[] = [];

        if (totalRecords > Number(limitExporter)) {
            let maxRecordPerPage: number = Math.ceil(
                totalRecords / Number(limitExporter)
            );
            for (let index = 0; index < maxRecordPerPage; index++) {
                let resp = await this.findEntriesOrdenTrabajoAsync(
                    String(index),
                    limitExporter,
                    sortColumn,
                    filters
                );
                resp.forEach((element) => {
					element['entidad'] = element.entidad?.nombre == null ? 'ND' : element.entidad?.nombre;
					element['taller'] = element.taller?.nombre == null ? 'ND' : element.taller?.nombre;
					element['contrato'] = element.contrato?.codigo == null ? 'ND' : element.contrato?.codigo;
                    element['tipoMantenimiento'] = element.tipoMantenimiento?.nombre == null ? 'ND' : element.tipoMantenimiento?.nombre ;
					dataExporter.push(element);
                });
            }
        } else {
            let resp = await this.findEntriesOrdenTrabajoAsync(
                String(0),
                limitExporter,
                sortColumn,
                filters
            );
            resp.forEach((element) => {
				element['entidad'] = element.entidad?.nombre == null ? 'ND' : element.entidad?.nombre;
				element['taller'] = element.taller?.nombre == null ? 'ND' : element.taller?.nombre;
                element['contrato'] = element.contrato?.codigo == null ? 'ND' : element.contrato?.codigo;
				element['tipoMantenimiento'] = element.tipoMantenimiento?.nombre == null ? 'ND' : element.tipoMantenimiento?.nombre ;
					
				dataExporter.push(element);
            });
        }
        return dataExporter;
    }

    /** Consulta todos los datos de la entidad y los exporta en un archivo  */
    async getExportAll(
        totalRecords: number,
        sortColumn,
        filters
    ): Promise<OrdenTrabajo[]> {
        this.log(
            'getExportAll: ' +
                totalRecords +
                ' sortColumn: ' +
                sortColumn +
                ' filters: ' +
                filters
        );

        let limitExporter: string = '100';
        let dataExporter: OrdenTrabajo[] = [];

        if (totalRecords > Number(limitExporter)) {
            let maxRecordPerPage: number = Math.ceil(
                totalRecords / Number(limitExporter)
            );
            for (let index = 0; index < maxRecordPerPage; index++) {
                let resp = await this.findEntriesOrdenTrabajoAsync(
                    String(index),
                    limitExporter,
                    sortColumn,
                    filters
                );
                resp.forEach((element) => {
                    let ordentrabajoelemnt={

                        'id': element?.id,
                        'placa': element?.placa,
                        'alias': element?.alias,
                        'marca': element?.marca,
                        'serie': element?.serie,
                        'claseVehiculo': element?.placa,
                        'datosExtraVehiculo': element.datosExtraVehiculo,
                        'entidad': element.entidad?.nombre,
                        'creacion': element?.creacion,
                        'usuarioCreacion': element?.usuarioCreacion,
                        'prioridad':element?.prioridad,
                        'estado': element?.estado,
                        'descripcion': element?.descripcion,
                        'taller': element.taller?.nombre,
                        'formularioIngresoId': element?.formularioIngresoId,
                        'formularioSalidaId': element?.formularioSalidaId,
                        'cierre': element?.cierre,
                        'notas': element?.notas,
                        'alarma':element?.alarma,
                        'subtotalRepuestos':element?.subtotalRepuestos,
                        'subtotalServicios':element?.subtotalServicios,
                        'totalCotizado': element?.totalCotizado,
                        'totalCerrado': element?.totalCerrado,
                        'facturaRepuestos': element?.facturaRepuestos,
                        'facturaServicios': element?.facturaServicios,
                        'reincidente': element?.reincidente,
                        'contrato':element?.contrato?.codigo,
						'tipoMantenimiento':element?.tipoMantenimiento?.nombre
					

                    }
                    dataExporter.push(ordentrabajoelemnt);
                });
            }
        } else {
            let resp = await this.findEntriesOrdenTrabajoAsync(
                String(0),
                limitExporter,
                sortColumn,
                filters
            );
            resp.forEach((element) => {
				let ordentrabajoelemnt={

					'id': element?.id,
					'placa': element?.placa,
					'alias': element?.alias,
					'marca': element?.marca,
					'serie': element?.serie,
					'claseVehiculo': element?.placa,
					'datosExtraVehiculo': element.datosExtraVehiculo,
					'entidad': element.entidad?.nombre,
					'creacion': element?.creacion,
					'usuarioCreacion': element?.usuarioCreacion,
					'prioridad':element?.prioridad,
					'estado': element?.estado,
					'descripcion': element?.descripcion,
					'taller': element.taller?.nombre,
					'formularioIngresoId': element?.formularioIngresoId,
					'formularioSalidaId': element?.formularioSalidaId,
					'cierre': element?.cierre,
					'notas': element?.notas,
					'alarma':element?.alarma,
					'subtotalRepuestos':element?.subtotalRepuestos,
					'subtotalServicios':element?.subtotalServicios,
					'totalCotizado': element?.totalCotizado,
					'totalCerrado': element?.totalCerrado,
					'facturaRepuestos': element?.facturaRepuestos,
					'facturaServicios': element?.facturaServicios,
					'reincidente': element?.reincidente,
					'contrato':element?.contrato?.codigo,
					'tipoMantenimiento':element?.tipoMantenimiento?.nombre
				}

                dataExporter.push(ordentrabajoelemnt);
            });
        }
        return dataExporter;
    }

    async findEntriesOrdenTrabajoAsync(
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
                `${this.apiUrl}/findEntriesOrdenTrabajo`,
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

	generarReporte(generarReporteParameter: GenerarReporteParameter) {
		return this._httpClient
			.post(
				`${this.apiReporteUrl}/generarReporte`,
				{
					header: this._userService.getHeader(),
					tipo: generarReporteParameter.tipoReporte,
					parametros: generarReporteParameter.parametros,
					filterList: generarReporteParameter.filterList,
					override: generarReporteParameter.sobreescribir
				}
			)
			.pipe(
				map((response: DataReponse) => {
					return response.data;
				})
			)
	}

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos CRUD OrdenTrabajo
	 * ******************************************************************* */

	/**
	 * Busca (a traves del API) un registro de la Entidad OrdenTrabajo
	 * parameter Parametro API de entrada con el id del registro a consultar
	 */
	findOrdenTrabajo(id: number){
	    return this._httpClient.post<OrdenTrabajo>(`${this.apiUrl}/findOrdenTrabajo`, {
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


	findFormularioIngreso(id: number){
	    return this._httpClient.post<OrdenTrabajo>(`${this.apiUrl}/findFormularioIngreso`, {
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
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad OrdenTrabajo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 */
	countOrdenTrabajo(listPageParameter: ListPageParameter){
	    return this._httpClient.post(`${this.apiUrl}/countOrdenTrabajo`, listPageParameter)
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
	 * Busca (a traves del API) una lista de registros de la entidad OrdenTrabajo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 */
	findEntriesOrdenTrabajo(listPageParameter: ListPageParameter){
	    console.log(JSON.stringify(listPageParameter) + 'listPageParameter' + 'paginacion' + JSON.stringify(listPageParameter.pagination)) ;
	    return this._httpClient.post(`${this.apiUrl}/findEntriesOrdenTrabajo`, listPageParameter)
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

	getNuevosEstadoValidos( id: number ) {
		console.log(`/getNuevosEstadoValidos`);
		return this._httpClient.post(`${this.apiUrl}/getNuevosEstadoValidos`, {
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


	crearSalida(ordenTrabajoId: number){
		return this._httpClient.post(`${this.apiUrl}/crearSalida`, {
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


	saveFormularioIngreso(parameter) {
		console.log(`/saveFormularioIngreso ` + JSON.stringify(parameter));
		return this._httpClient.post(`${this.apiUrl}/saveFormularioIngreso`, {
			data : parameter,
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

	saveFormularioSalida(parameter) {
		console.log(`/saveFormularioSalida ` + JSON.stringify(parameter));
		return this._httpClient.post(`${this.apiUrl}/saveFormularioSalida`, {
			data : parameter,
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

	actualizarOT(parameter: ActualizarOrdenTrabajo) {
		return this._httpClient.post(`${this.apiUrl}/actualizarOT`, {
			otId: parameter.otId,
            nuevoEstado: parameter.nuevoEstado,
            notas: parameter.notas,
            parametros: parameter.parametros,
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

	editarOt(parameter: EditarDescripcionOrdenTrabajo) {
		return this._httpClient.post(`${this.apiUrl}/editarOt`, {
			otId: parameter.otId,
			descripcion: parameter.descripcion,
			tipoMantenimientoId:parameter.tipoMantenimientoId,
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
	 * Agrega respuesto a una OT
	*/
	agregarRepuesto(parameter){
		console.log("agregarRepuesto service:: "+JSON.stringify(parameter));
	    return this._httpClient.post(`${this.apiUrl}/agregarRepuesto`, {
			otId: parameter.otId,
			idRepuesto: parameter.idRepuesto,
			codigoRepuesto: parameter.codigoRepuesto,
			nombreRepuesto: parameter.nombreRepuesto,
			unidades: parameter.unidades,
			notas: null,
			adicional: parameter.adicional,
	      header: this._userService.getHeader()
	    })
	    .pipe(
	      catchError((error) => {
	        if(error.status === 200){
	          return error.errorDescription;
	        }
			throw new CustomError( error.status, error.message );
	      }),
	      retry(3),
	      map((data: DataReponse) => {

	        if(data.response === 'OK')
	          return data.data
			  throw new CustomError( data.errorCode, data.errorDescription );
	      })
	    );
	}

	/**
	 * Agregar Servicio
	*/
	agregarServicio( parameter){
	    return this._httpClient.post(`${this.apiUrl}/agregarServicio`, {
			otId: parameter.otId,
			idServicio: parameter.idServicio,
			codigoServicio: parameter.codigoServicio,
			nombreServicio: parameter.nombreServicio,
			notas: null,
			adicional: parameter.adicional,
			unidades: parameter.unidades,
	        header: this._userService.getHeader()
	    })
	    .pipe(
	      catchError((error) => {
	        if(error.status === 200){
				return error.errorDescription;
			  }
			  throw new CustomError( error.status, error.message );
	      }),
	      retry(3),
	      map((data: DataReponse) => {
	        //debugger;
	        if(data.response === 'OK')
	          return data.data
			  throw new CustomError( data.errorCode, data.errorDescription );
	      })
	    );
	}

	/**
	 * Consulta lista repuestos de la  OT
	*/
	getRepuestosOT( id: number){
	    return this._httpClient.post<RepuestosOt>(`${this.apiUrl}/getRepuestosOT`, {
		  otId: id,
	      header: this._userService.getHeader()
	    })
	    .pipe(
			catchError((error) => {
				if(error.status === 200){
					return error.errorDescription;
				  }
				  throw new CustomError( error.status, error.message );
	      }),
	      retry(3),
	      map((data: DataReponse) => {
	        //debugger;
			//console.log('data repuesto :::> '+JSON.stringify(data));
	        if(data.response === 'OK')
	          return data.data
			  throw new CustomError( data.errorCode, data.errorDescription );
	      })
	    );
	}

	/**
	 * Consulta lista servicios de la  OT
	*/
	getServiciosOT( id: number){
		return this._httpClient.post<ServiciosOt>(`${this.apiUrl}/getServiciosOT`, {
		  otId: id,
	      header: this._userService.getHeader()
	    })
	    .pipe(
			catchError((error) => {
				if(error.status === 200){
					return error.errorDescription;
				  }
				  throw new CustomError( error.status, error.message );
	      }),
	      retry(3),
	      map((data: DataReponse) => {
	        //debugger;
			//console.log('data Servicio :::> '+JSON.stringify(data));
	        if(data.response === 'OK')
	          return data.data
			  throw new CustomError( data.errorCode, data.errorDescription );
	      })
	    );
	}

	getTrazabilidadOt(id: number){
		return this._httpClient.post<Trazabilidad>(`${this.apiUrl}/getTrazabilidadOt`, {
	        otId: id,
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

	findFormularioSalida(id: number){
	    return this._httpClient.post<OrdenTrabajo>(`${this.apiUrl}/findFormularioSalida`, {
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

	/*** subir archivo factura masiva */
	subirFactura( parameter: string){
		//console.log('subir factura: parameter: '+parameter);
	    return this._httpClient.post(`${this.apiUrl}/cargaMasivaFacturas`, {
	        fileCode: parameter,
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
	 * Agrega respuesto a una OT
	*/
	validateFieldOrdenTrabajo(parameter){
		console.log("validateFieldOrdenTrabajo service:: "+JSON.stringify(parameter));
	    return this._httpClient.post(`${this.apiUrl}/validateFieldOrdenTrabajo`, {
			field: parameter.field,
			value: parameter.value,

	      header: this._userService.getHeader()
	    })
	    .pipe(
	      catchError((error) => {
	        if(error.status === 200){
	          return error.errorDescription;
	        }
			throw new CustomError( error.status, error.message );
	      }),
	      retry(3),
	      map((data: DataReponse) => {

	        if(data.response === 'OK')
	          return data.data
			  throw new CustomError( data.errorCode, data.errorDescription );
	      })
	    );
	}
/**
	 * Agrega respuesto a una OT
	*/
	actualizaPresupuesto(parameter){
		console.log("actualizaPresupuesto service:: "+JSON.stringify(parameter));
	    return this._httpClient.post(`${this.apiUrl}/actualizaPresupuesto`, {
			contratoId: parameter.contratoId,

	      header: this._userService.getHeader()
	    })
	    .pipe(
	      catchError((error) => {
	        if(error.status === 200){
	          return error.errorDescription;
	        }
			throw new CustomError( error.status, error.message );
	      }),
	      retry(3),
	      map((data: DataReponse) => {

	        if(data.response === 'OK')
	          return data.data
			  throw new CustomError( data.errorCode, data.errorDescription );
	      })
	    );
	}



//*** SM-APPBUILDER:USER-CONTENT:END ***

}
