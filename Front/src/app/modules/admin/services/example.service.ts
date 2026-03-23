import {
    HttpClient,
    HttpErrorResponse,
    HttpHeaders,
} from '@angular/common/http';
import { Injectable } from '@angular/core';
import { UserService } from 'app/core/user/user.service';
import { environment } from 'environments/environment';
import { catchError, map } from 'rxjs/operators';

@Injectable({
    providedIn: 'root',
})
export class ExampleService {
    /**URL API EntryPoint */
    private apiUrl = `${environment.apiUrlSmUser}`;

    constructor(
        private _httpClient: HttpClient,
        private _userService: UserService
    ) {}

    private httpHeaderOptions = () => {
        return new HttpHeaders({
            //  'Authorization': `Basic ${btoa( `${email}:${password}` )}`,
            'Content-Type': 'text/plain;charset=UTF-8',
        });
    };

    getData() {
        return this._httpClient.get(`${this.apiUrl}/smManagerGet`).pipe(
            catchError((error): any => {
                // console.error('no' + JSON.stringify(error));
                let data = error.error.text;
                console.error(data);

                return data;
                // return throwError(error);
            })
        );
    }

    getAllUser() {
        // console.log('getAllUser' + this._userService.user$.subscribe(user => {
        //   console.log('user' + JSON.stringify(user));
        //   return user.id
        // }

        // ));
        let headerData = {
            userId: this._userService.user$,
            source: 'Angular',
            apiTraceId: 'f9ad513d-2a62-4ea7-b04b-73ac8d88afce',
            tenantId: 'sm',
        };

        return this._httpClient
            .post(`${this.apiUrl}/findAllUser`, {
                header: this._userService.getHeader(),
            })
            .pipe(
                catchError((error): any => {
                    console.error('no' + JSON.stringify(error));
                    //  let data = error.error.text;
                    //  console.error(data);

                    //  return data;
                    // return throwError(error);
                })
            );
    }
}
