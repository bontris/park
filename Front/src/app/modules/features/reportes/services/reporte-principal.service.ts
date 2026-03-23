import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { UserService } from 'app/core/user/user.service';
import { CustomError } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import { catchError, map, retry } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class ReportePrincipalService {

  constructor(
    private _httpClient: HttpClient,
    private _userService : UserService
  ) { }

  private apiUrl = environment.API_URL_SMPASEGURIDAD;
  private apiUrlOT = environment.API_URL_SMPAOT;

    getReporteBar(){
      return this._httpClient.post<any>(`${this.apiUrl}/getReportePrincipalBar`, {
        header: this._userService.getHeader(),
      })
      .pipe(
        catchError((error) => {
          console.error('error', error);
          if (error.status === 200) return error.errorDescription;
          throw new CustomError( error.status, error.message );
        }),
        retry(3),
        map((response) => {
          return response;
        })
      );
    }

  getReportePrincipal() {
    return this._httpClient.post<any>(`${this.apiUrl}/getReportePrincipal`, {
      header: this._userService.getHeader(),
    })
    .pipe(
      catchError((error) => {
        console.error('error', error);
        if (error.status === 200) return error.errorDescription;
        throw new CustomError( error.status, error.message );
      }),
      retry(3),
      map((response) => {
        return response;
      })
    );
  }

  reportePrincipal(data:any) {

    return this._httpClient.post<any>(`${this.apiUrlOT}/getDataTableroControl`, {
      tipoDatos: data.tipoDatos,
      inicio: data.fechaInicio,
      fin: data.fechaFin,
      entidadId:data.entidadId,
      tallerId:data.tallerId,
      contratoId:data.contratoId,

      header: this._userService.getHeader(),
    })
    .pipe(
      catchError((error) => {
        console.error('error', error);
        if (error.status === 200) return error.errorDescription;
        throw new CustomError( error.status, error.message );
      }),
      retry(3),
      map((response) => {
        return response;
      })
    );
  }

  

}
