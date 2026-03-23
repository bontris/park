import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { CambiarPasswordComponent } from './components/cambiar-password/cambiar-password.component';
import { PerfilusuarioDetailComponent } from './components/perfilusuario-detail/perfilusuario-detail.component';
import { UsuarioCrearEditarComponent } from './components/usuario-crear-editar/usuario-crear-editar.component';
import { UsuarioDetailComponent } from './components/usuario-detail/usuario-detail.component';
import { UsuarioDetalleComponent } from './components/usuario-detalle/usuario-detalle.component';
import { UsuarioFormComponent } from './components/usuario-form/usuario-form.component';
import { UsuarioListComponent } from './components/usuario-list/usuario-list.component';
import { UsuarioListaComponent } from './components/usuario-lista/usuario-lista.component';


const routes: Routes = [
  {
    path: 'usuario',
    canActivate: [RolesGuardGuard],
    // component: UsuarioListaComponent,
    children : [
      {
        path: '',
        component: UsuarioListComponent,
        // canActivate: [RolesGuardGuard],
      },
      {
        path: 'add',
        component: UsuarioFormComponent,
        canActivate: [RolesGuardGuard],
      },
      {
        path: 'edit/:id',
        canActivate: [RolesGuardGuard],
        component: UsuarioFormComponent
      },
      {
        path: 'show/:id',
        component: UsuarioDetailComponent,
        canActivate: [RolesGuardGuard],
      },
      {
        path: 'change-password/:id',
        component: CambiarPasswordComponent,
        canActivate: [RolesGuardGuard],
      },
      {
        path: 'perfilusuario/:id',
        component: PerfilusuarioDetailComponent,
        canActivate: [RolesGuardGuard],
      }
    ]
  },
  {
    path: 'role',
    // canActivate: [RolesGuardGuard],
    // component: UserComponent,
    children : [
      {
        path: '',
        // component: ListRoleComponent
      },
      {
        path: 'add',
        // component: AddEditRoleComponent
      },
      {
        path: 'edit/:id',
        // component: AddEditRoleComponent
      },
      {
        path: 'show/:id',
        // component: AddEditRoleComponent
      },
    ]
  }

];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class UsuarioRoutingModule { }
