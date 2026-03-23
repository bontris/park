import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { CotizacionservicioDetailComponent } from './components/cotizacionservicio-detail/cotizacionservicio-detail.component';
import { CotizacionservicioFormComponent } from './components/cotizacionservicio-form/cotizacionservicio-form.component';
import { CotizacionservicioListComponent } from './components/cotizacionservicio-list/cotizacionservicio-list.component';

const routes: Routes = [
  {
    path: '',
    //canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'cotizacionservicio',
            children: [
                {
                    path: '',
                    component: CotizacionservicioListComponent,
                    //canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: CotizacionservicioFormComponent,
                    //canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: CotizacionservicioFormComponent,
                    //canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: CotizacionservicioDetailComponent,
                    //canActivate: [RolesGuardGuard],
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
export class CotizacionservicioRoutingModule { }
