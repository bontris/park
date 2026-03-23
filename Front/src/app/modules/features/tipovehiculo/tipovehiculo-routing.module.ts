import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { TipoVehiculoDetailComponent } from './components/tipovehiculo-detail/tipovehiculo-detail.component';
import { TipoVehiculoFormComponent } from './components/tipovehiculo-form/tipovehiculo-form.component';
import { TipoVehiculoListComponent } from './components/tipovehiculo-list/tipovehiculo-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'tipovehiculo',
            children: [
                {
                    path: '',
                    component: TipoVehiculoListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: TipoVehiculoFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: TipoVehiculoFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: TipoVehiculoDetailComponent,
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
export class TipovehiculoRoutingModule { }
