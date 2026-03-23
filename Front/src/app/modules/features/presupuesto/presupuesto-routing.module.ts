import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { PresupuestoDetailComponent } from './components/presupuesto-detail/presupuesto-detail.component';
import { PresupuestoFormComponent } from './components/presupuesto-form/presupuesto-form.component';
import { PresupuestoListComponent } from './components/presupuesto-list/presupuesto-list.component';


const routes: Routes = [
  {
    path: 'presupuesto',
    canActivate: [RolesGuardGuard],
    // component: PresupuestoListaComponent,
    children : [
      {
        path: '',
        component: PresupuestoListComponent,
        // canActivate: [RolesGuardGuard],
      },
      {
        path: 'add',
        component: PresupuestoFormComponent,
        canActivate: [RolesGuardGuard],
      },
      {
        path: 'edit/:id',
        canActivate: [RolesGuardGuard],
        component: PresupuestoFormComponent
      },
      {
        path: 'show/:id',
        component: PresupuestoDetailComponent,
        canActivate: [RolesGuardGuard],
      }
    ]
  }

];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class PresupuestoRoutingModule { }
