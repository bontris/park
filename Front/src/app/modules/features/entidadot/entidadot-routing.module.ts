import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { EntidadotDetailComponent } from './components/entidadot-detail/entidadot-detail.component';
import { EntidadotFormComponent } from './components/entidadot-form/entidadot-form.component';
import { EntidadotListComponent } from './components/entidadot-list/entidadot-list.component';


const routes: Routes = [
  {
    path: 'entidadot',
    canActivate: [RolesGuardGuard],
    // component: EntidadotListaComponent,
    children : [
      {
        path: '',
        component: EntidadotListComponent,
        // canActivate: [RolesGuardGuard],
      },
      {
        path: 'add',
        component: EntidadotFormComponent,
        canActivate: [RolesGuardGuard],
      },
      {
        path: 'edit/:id',
        canActivate: [RolesGuardGuard],
        component: EntidadotFormComponent
      },
      {
        path: 'show/:id',
        component: EntidadotDetailComponent,
        canActivate: [RolesGuardGuard],
      }
    ]
  }

];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class EntidadotRoutingModule { }
