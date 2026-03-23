import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { map, Observable, ReplaySubject, tap } from 'rxjs';
import { User } from 'app/core/user/user.types';
import { AuthService } from '../auth/auth.service';

@Injectable({
    providedIn: 'root'
})
export class UserService
{
    private _user: ReplaySubject<User> = new ReplaySubject<User>(1);

    /**
     * Constructor
     */
    constructor(
        private _httpClient: HttpClient
        )
    {
    }

    // -----------------------------------------------------------------------------------------------------
    // @ Accessors
    // -----------------------------------------------------------------------------------------------------

    /**
     * Setter & getter for user
     *
     * @param value
     */
    set user(value: User)
    {
        // Store the value
        this._user.next(value);
    }

    get user$(): Observable<User>
    {
        return this._user.asObservable();
    }

    // -----------------------------------------------------------------------------------------------------
    // @ Public methods
    // -----------------------------------------------------------------------------------------------------

    /**
     * Get the current logged in user data
     */
    get(): Observable<User>
    {
        // debugger
        console.log('get user----> ' + JSON.stringify(this.user));
        console.log('get user1----> ' + JSON.stringify(this.user$));

        let authenticatedData = JSON.stringify(localStorage.getItem('authenticatedData'));
        console.log('get user2----> ' + authenticatedData);
        this._user.next(JSON.parse(authenticatedData));
        // this.user$.subscribe(user => {
        //     console.log('USUARIO GUARDADO ' + JSON.stringify(user));  
        //     this._user.next(user);
        // });
        // user = {
            //     id: '1',
            //     name: 'Duvan',
            //     email: 'duvanmejiaocm@gmail.com',
            //     avatar: 'https://lh3.googleusercontent.com/ogw/ADea4I74lF5uTQN6zVj5ZUR3XD_n0Q1HtFbL3GrukwjPhw=s83-c-mo',
            //     role: 'ADMIN'
            // };
            // this._user.next(user);
        return this._httpClient.get<User>('api/common/user').pipe(
            tap((user) => {
              
            })
        );
    }

    /**
     * Update the user
     *
     * @param user
     */
    update(user: User): Observable<any>
    {
        return this._httpClient.patch<User>('api/common/user', {user}).pipe(
            map((response) => {
                this._user.next(response);
            })
        );
    }

    /**
     * Get Header Sm 
     * @returns ApiHeader
     */
    getHeader(): ApiHeader {
        let userId: number | null = null; 
        let tenantId: string | null = null;
        let authenticatedData: User = JSON.parse(localStorage.getItem('authenticatedData'));

        let header: ApiHeader = null;
        if (authenticatedData) {
            userId = authenticatedData.userId;
            tenantId = authenticatedData.tenantId;
            header = {
                userId       :  userId,
                source       : 'Angular',
                apiTraceId   : 'f9ad513d-2a62-4ea7-b04b-73ac8d88afce',
                tenantId     : tenantId,
            };
        }
        // console.log('getHeader ' + JSON.stringify(header));
      
        return header;
    }


}

/**
 * API Header Interface
 */
interface ApiHeader {
    userId:             number;
    token?:             string;
    source:             string;
    apiTraceId:         string;
    tenantId:           string;
}