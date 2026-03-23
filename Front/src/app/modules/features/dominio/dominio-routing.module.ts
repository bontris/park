import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { DominioDetailComponent } from './components/dominio-detail/dominio-detail.component';
import { DominioFormComponent } from './components/dominio-form/dominio-form.component';
import { DominioListComponent } from './components/dominio-list/dominio-list.component';


const routes: Routes = [
  {
    path: 'dominio',
    canActivate: [RolesGuardGuard],
    // component: DominioListaComponent,
    children : [
      {
        path: '',
        component: DominioListComponent,
        // canActivate: [RolesGuardGuard],
      },
      {
        path: 'add',
        component: DominioFormComponent,
        canActivate: [RolesGuardGuard],
      },
      {
        path: 'edit/:id',
        canActivate: [RolesGuardGuard],
        component: DominioFormComponent
      },
      {
        path: 'show/:id',
        component: DominioDetailComponent,
        canActivate: [RolesGuardGuard],
      }
    ]
  }

];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class DominioRoutingModule { }
