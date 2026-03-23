import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { UserService } from 'app/core/user/user.service';
import { Role } from 'app/modules/features/usuario/models/role.model';
import { ListPageParameter } from 'app/shared/lazydatamodel/models/filter.model';
import {
    DataReponse,
    DataResponseCount,
} from 'app/shared/models/data-response.model';
import { environment } from 'environments/environment';
import { map, catchError, retry } from 'rxjs/operators';
import { Usuario } from '../models/usuario.model';
import { Base, CustomError, LoggingLevel } from 'app/shared/common/common-service.common';
import * as XLSX from 'xlsx';
import { lastValueFrom } from 'rxjs';
// import * as fs from "file-system';


@Injectable({
    providedIn: 'root',
})
export class UsuarioService extends Base{
    constructor(
        private _httpClient: HttpClient,
        private _userService: UserService
    ) {
        super();
    }

    private apiUrl = environment.apiUrlSmpaSeguridad;

    findEntriesRole(listPageParameter: ListPageParameter) {
        this.log(
            JSON.stringify(listPageParameter) +
                'listPageParameter' +
                'paginacion' +
                JSON.stringify(listPageParameter.pagination)
        );
      
        let response: Role[] = [];
        this._httpClient
            .post(`${this.apiUrl}/findEntriesRole`, listPageParameter)
            .subscribe({
                next: (data: DataReponse) => {
                    console.log(data);
                    // response = data.response;
                },
                error: (err) => {
                    console.log(err);
                },
            });

        return response;
    }

    countRol(listPageParameter: ListPageParameter) {
        this._httpClient
            .post(`${this.apiUrl}/countRol`, listPageParameter)
            .subscribe({
                next: (data: DataResponseCount) => {
                    if (data.response === 'OK') {
                        return data.count;
                    }
                },
                error: (err) => {
                    console.log(err);
                    return catchError(err.data);
                },
            });
    }

    findAllRol() {
        return this._httpClient
            .post<Role[]>(`${this.apiUrl}/findAllRol`, {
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

    getRole(id: number) {
        return null;
    }

    saveRole(rol: Role) {
        return null;
    }

    updateRole(rol: Role) {
        return null;
    }

    deleteRole(id: number) {
        // return this.data.splice(id, 1);
        return null;
    }

    /********************************************************************************************************************
     *                                                 SERVICIO DE USUARIOS
     ********************************************************************************************************************/
    
	/** Consulta todos los datos de la entidad y los exporta en un archivo CSV */
	async getExportAllCsvUsuarios(totalRecords: number, sortColumn, filters): Promise<Usuario[]> {
        this.log('getExportAllUsuarios: ' + totalRecords + ' sortColumn: ' + sortColumn + ' filters: ' + filters);
    
        let limitExporter: string = '5';
        let dataExporter: Usuario[] = [];
        const wb: XLSX.WorkBook = XLSX.utils.book_new();
        XLSX.utils.book_append_sheet(wb, null, 'Usuarios pruebas.csv');
        let elementHTL = document.createElement('prueba');

        // let stream = fs.createWriteStream("nuevo.txt");
    
        if (totalRecords > Number(limitExporter)) {
            let maxRecordPerPage: number = Math.ceil(totalRecords / Number(limitExporter));
                for (let index = 0; index < maxRecordPerPage; index++) {
                    let resp = await this.findEntriesUsuarioAsync(String(index), limitExporter, sortColumn, filters)   
                    resp.forEach(element => {
                        // stream.once('open', function(fd) {
                        //     stream.write(`${element}\n`);
                           
                        //   });
                        elementHTL.innerHTML += `${element}\n`;
                        
                    });
                    
                }
                this.exportToScv(elementHTL, 'usuario.scv');
                // stream.end();
            } else {
            let resp = await this.findEntriesUsuarioAsync(String(0), limitExporter, sortColumn, filters);
            resp.forEach(element => {
                // dataExporter.push(element);
                    // this.exportToScv(wb, 'Usuarios pruebas.csv');
            });
            }
            return dataExporter;
        }

    /** Consulta todos los datos de la entidad y los exporta en un archivo  */
    async getExportAll(
        totalRecords: number,
        sortColumn,
        filters
    ): Promise<Usuario[]> {
        this.log(
            'getExportAll: ' +
                totalRecords +
                ' sortColumn: ' +
                sortColumn +
                ' filters: ' +
                filters
        );

        let limitExporter: string = '100';
        let dataExporter: Usuario[] = [];

        if (totalRecords > Number(limitExporter)) {
            let maxRecordPerPage: number = Math.ceil(
                totalRecords / Number(limitExporter)
            );
            for (let index = 0; index < maxRecordPerPage; index++) {
                let resp = await this.findEntriesArchivoAsync(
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
            let resp = await this.findEntriesArchivoAsync(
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

    async findEntriesArchivoAsync(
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
                `${this.apiUrl}/findEntriesArchivo`,
                listPageParameter
            )
            .pipe(
                map((response: DataReponse) => {
                    return response.data;
                })
            )
            

        const responseData = await lastValueFrom(response);
        return responseData;
    }
    
    private dataExporter = new Array();
    /** Consulta todos los datos de la entidad y los exporta en un archivo  */
     async getExportAllUsuarios(totalRecords: number, sortColumn, filters) {
        let pageIndexExporter: number = 0;
        let limitExporter: string = '100';
        if (totalRecords > Number(limitExporter)) {
            let maxRecordPerPage: number = Math.ceil(totalRecords / Number(limitExporter));
            // let countRow: number = 0;
               for (let index = 0; index < maxRecordPerPage; index++) {
                 pageIndexExporter = index;
                // debugger
                   let resp = await this.findEntriesUsuarioAsync(String(pageIndexExporter), limitExporter, sortColumn, filters)
                    // .then((data) => {
                    //     console.log(data);

                    //     // if (index === maxRecordPerPage - 1) {
                    //     //     this.exportToExcel(this.dataExporter);
                    //     // }
                    // })
                    // .catch((error) => {
                    //     this.log(`Error: ${JSON.stringify(error)}`, LoggingLevel.error);
                    // });
                  
                    for (let indexE = 0; indexE < resp.length; indexE++) {
                        
                        resp[indexE]['rol']=resp[indexE].rol?.nombre== null ? 'ND' :resp[indexE].rol?.nombre;
                        resp[indexE]['organizacion']=resp[indexE].organizacion?.nombre== null ? 'ND' :resp[indexE].organizacion?.nombre;

                        this.dataExporter.push(resp[indexE]);

                    }
                    // this.dataExporter.push(resp);
                    // console.log('RESPUESTA ****** ' + JSON.stringify(resp));
                    // if(index === 1){
                    //     index = 0;
                    // }
                    // countRow = countRow + 1;
                    // if(countRow === 500) {
                    //     index = 3;
                    // }


                //  this.exportExcel(String(pageIndexExporter), limitExporter);
               }
            //    console.log('DATA ---> ' + JSON.stringify(this.dataExporter));
                /* generate workbook and add the worksheet */
                const wb: XLSX.WorkBook = XLSX.utils.book_new();
                XLSX.utils.book_append_sheet(wb, null, 'Usuarios.csv');
                // this.exportToScv(wb,  'Usuarios.csv');
               this.exportToExcel(this.dataExporter, 'Datos Usuarios');
         } else {
            //  this.exportExcel(String(pageIndexExporter), limitExporter,);
            this.findEntriesUsuarioAsync(String(pageIndexExporter), limitExporter, sortColumn, filters);
            
         }
     }


     async findEntriesUsuarioAsync(pageIndex: string, pageSize: string, sortColumn, filters) {
        let listPageParameter = this.searchData(
            filters,
            this.getPagination(String(pageIndex), String(pageSize), sortColumn),
            this._userService.getHeader(),
            null
        );
        
        let response= await this._httpClient
            .post(`${this.apiUrl}/findEntriesUsuario`, listPageParameter)
            .pipe(
                map( (response: DataReponse) => {
                    console.log(response);
                    
                    response.data.forEach(element => {
                        element['rol']=element.rol?.nombre== null ? 'ND' :element.rol?.nombre;
                        element['organizacion']=element.organizacion?.nombre== null ? 'ND' :element.organizacion?.nombre;
                        this.dataExporter.push(element);

                    });

                    this.exportToExcel(this.dataExporter, 'Datos Usuarios');
                    return response.data
                } )
            )
            const responseData = await lastValueFrom(response);
            return responseData;
     }
   
   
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

    
    countUsuario(listPageParameter: ListPageParameter) {
        this.log('countUsuario');
        return this._httpClient
            .post(`${this.apiUrl}/countUsuario`, listPageParameter)
            .pipe(
                retry(3),
                catchError((error) => {
                    this.log(`Error: ${JSON.stringify(error)}`, LoggingLevel.error);
                    if (error.status === 200) return error.errorDescription;
                    throw new CustomError(error.status, error.message);
                }),
                map((data: DataResponseCount) => {
                    this.log(data);
                    if (data.response === 'OK') return String(data.count);
                    throw new CustomError( data.errorCode, data.errorDescription );
              }));
    }

    findUsuario(id: number) {
        return this._httpClient
            .post<Usuario>(`${this.apiUrl}/findUsuario`, {
                data: id,
                header: this._userService.getHeader(),
            })
            .pipe(
                retry(3),
                catchError((error) => {
                    this.log(`Error: ${JSON.stringify(error)}`, LoggingLevel.error);
                    this.error(error.message)
                    if (error.status === 200) return error.errorDescription;
                    throw new CustomError(error.status, error.message);
                }),
                map((data: DataReponse) => {
                    this.log(data);
                    if (data.response === 'OK') return data.data;
                    throw new CustomError( data.errorCode, data.errorDescription );
              }));

               
    }

    saveUsuario(user: Usuario) {
        console.log('Service saveUser ********** ' + JSON.stringify(user));

        return this._httpClient
            .post(`${this.apiUrl}/saveUsuario`, {
                data: user,
                header: this._userService.getHeader(),
                
            })
            .pipe(
                retry(3),
                catchError((error) => {
                    this.log(`Error: ${JSON.stringify(error)}`, LoggingLevel.error);
                    this.error(error.message)
                    if (error.status === 200) return error.errorDescription;
                    throw new CustomError(error.status, error.message);
                }),
                map((data: DataReponse) => {
                    this.log(data);
                    if (data.response === 'OK') return data.data;
                    throw new CustomError( data.errorCode, data.errorDescription );
              }));
    }

    updateUsuario(id: number, user: Usuario) {
        user.id = id;
        return this.saveUsuario(user);
    }

    deleteUsuario(id: number) {
        return this._httpClient
            .post(`${this.apiUrl}/deleteUsuario`, {
                data: id,
                header: this._userService.getHeader(),
            })
            .pipe(
                retry(3),
                catchError((error) => {
                    this.log(`Error: ${JSON.stringify(error)}`, LoggingLevel.error);
                    this.error(error.message)
                    if (error.status === 200) return error.errorDescription;
                    throw new CustomError(error.status, error.message);
                }),
                map((data: DataReponse) => {
                    this.log(data);
                    if (data.response === 'OK') return data.data;
                    throw new CustomError( data.errorCode, data.errorDescription );
              }));
    }
}


