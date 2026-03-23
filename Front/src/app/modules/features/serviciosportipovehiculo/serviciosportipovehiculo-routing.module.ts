import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { ServiciosPorTipoVehiculoDetailComponent } from './components/serviciosportipovehiculo-detail/serviciosportipovehiculo-detail.component';
import { ServiciosPorTipoVehiculoFormComponent } from './components/serviciosportipovehiculo-form/serviciosportipovehiculo-form.component';
import { ServiciosPorTipoVehiculoListComponent } from './components/serviciosportipovehiculo-list/serviciosportipovehiculo-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'serviciosportipovehiculo',
            children: [
                {
                    path: '',
                    component: ServiciosPorTipoVehiculoListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: ServiciosPorTipoVehiculoFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: ServiciosPorTipoVehiculoFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: ServiciosPorTipoVehiculoDetailComponent,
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
export class ServiciosportipovehiculoRoutingModule { }
