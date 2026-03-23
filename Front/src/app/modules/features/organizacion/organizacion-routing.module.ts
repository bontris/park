import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { OrganizacionDetailComponent } from './components/organizacion-detail/organizacion-detail.component';
import { OrganizacionFormComponent } from './components/organizacion-form/organizacion-form.component';
import { OrganizacionListComponent } from './components/organizacion-list/organizacion-list.component';


const routes: Routes = [
  {
    path: 'organizacion',
    canActivate: [RolesGuardGuard],
    // component: OrganizacionListaComponent,
    children : [
      {
        path: '',
        component: OrganizacionListComponent,
        // canActivate: [RolesGuardGuard],
      },
      {
        path: 'add',
        component: OrganizacionFormComponent,
        canActivate: [RolesGuardGuard],
      },
      {
        path: 'edit/:id',
        canActivate: [RolesGuardGuard],
        component: OrganizacionFormComponent
      },
      {
        path: 'show/:id',
        component: OrganizacionDetailComponent,
        canActivate: [RolesGuardGuard],
      }
    ]
  }

];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class OrganizacionRoutingModule { }
