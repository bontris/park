import { Injectable } from '@angular/core';
import { ActivatedRouteSnapshot, CanActivate, Router, RouterStateSnapshot, UrlTree } from '@angular/router';

import { User } from 'app/core/user/user.types';
import { empty, Observable } from 'rxjs';

import Swal from 'sweetalert2';

@Injectable({
  providedIn: 'root'
})
export class RolesGuardGuard implements CanActivate {

  rol: string;
  user: any;

  idRol: number;
  keyCategoria: string;
  url1: string;
  permisos = new Map();
  habilitar: boolean;
  
  constructor( 
    private router: Router,
  ) {
    // console.log('RolesGuardGuard');
    this.listaPermisoRol();
    this.getFindUser();
   }

  canActivate(
    route: ActivatedRouteSnapshot,
    state: RouterStateSnapshot): Observable<boolean | UrlTree> | Promise<boolean | UrlTree> | boolean | UrlTree {
    return this.checkUser(route);
  }

  getFindUser() {
    //console.log('getFindUser() :::> ');
    let authenticatedData: User = JSON.parse(localStorage.getItem('authenticatedData'));
    this.user = authenticatedData;
    this.keyCategoria = authenticatedData.roleCode;
    //console.log('this.keyCategoria this.keyCategoria ::: '+this.keyCategoria);
    // this.userService.user$.subscribe( user => {
    //   console.log('this.user ' + JSON.stringify(user));

    //   this.user = user;
    //   this.rol = user.role;
    //   // this.rol = 'ADMINISTRADOR';
    //   console.log('this.user ' + JSON.stringify(this.user));
    // });
  }
  
  checkUser( route: ActivatedRouteSnapshot ): Observable<boolean | UrlTree> | Promise<boolean | UrlTree> | boolean | UrlTree {
    //console.log('checkUser');
    this.url1 = this.router.getCurrentNavigation().finalUrl.toString();
    this.listaPermisoRol();
    //Se comprueba que tiene en la ultima parte de la url un numero
    
    if( this.url1.match(/\d/) ){
      this.url1 = this.url1.substring(0, this.url1.lastIndexOf('/'));
    }
    
    if(!this.keyCategoria){
      this.getFindUser();
      return;
    }

    // console.log('test 1 : '+this.permisos.get(this.keyCategoria));
    // console.log('test 1.1 : '+typeof(this.permisos.get(this.keyCategoria)));
    for (let item of this.permisos.get(this.keyCategoria)){
      // console.log('test 1.2 : '+item);
      if(this.url1 == (item)){
        this.habilitar = true;
        return true;
      }else{
        this.habilitar = false;
      }   
    }
    
    if (!this.habilitar){
      Swal.fire({
          title: "No tiene permiso",
          icon: "error",
          timer: 5000,
          timerProgressBar: true,
          showCancelButton: true,
          showConfirmButton: true
        });
        return false;
    } else {
        return true;
    }

  }

  /*** obtener lista de permiso-rol */
  listaPermisoRol(){
    this.keyCategoria = JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
    this.permisos.set(this.keyCategoria,JSON.parse(localStorage.getItem('listaPermisos')));
  }

}
