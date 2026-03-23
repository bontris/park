import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { CotizacionrepuestoDetailComponent } from './components/cotizacionrepuesto-detail/cotizacionrepuesto-detail.component';
import { CotizacionrepuestoFormComponent } from './components/cotizacionrepuesto-form/cotizacionrepuesto-form.component';
import { CotizacionrepuestoListComponent } from './components/cotizacionrepuesto-list/cotizacionrepuesto-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'cotizacionrepuesto',
            children: [
                {
                    path: '',
                    component: CotizacionrepuestoListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: CotizacionrepuestoFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: CotizacionrepuestoFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: CotizacionrepuestoDetailComponent,
                    canActivate: [RolesGuardGuard],
                },
            ],
        },
    ],
},
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class CotizacionrepuestoRoutingModule { }
