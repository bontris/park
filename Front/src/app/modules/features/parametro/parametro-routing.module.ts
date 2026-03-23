import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { ParametroDetailComponent } from './components/parametro-detail/parametro-detail.component';
import { ParametroFormComponent } from './components/parametro-form/parametro-form.component';
import { ParametroListComponent } from './components/parametro-list/parametro-list.component';


const routes: Routes = [
  {
    path: 'parametro',
    canActivate: [RolesGuardGuard],
    // component: ParametroListaComponent,
    children : [
      {
        path: '',
        component: ParametroListComponent,
        // canActivate: [RolesGuardGuard],
      },
      {
        path: 'add',
        component: ParametroFormComponent,
        canActivate: [RolesGuardGuard],
      },
      {
        path: 'edit/:id',
        canActivate: [RolesGuardGuard],
        component: ParametroFormComponent
      },
      {
        path: 'show/:id',
        component: ParametroDetailComponent,
        canActivate: [RolesGuardGuard],
      }
    ]
  }

];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class ParametroRoutingModule { }
