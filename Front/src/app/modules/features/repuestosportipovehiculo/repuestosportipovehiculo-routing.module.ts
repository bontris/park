import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { RepuestosPorTipoVehiculoDetailComponent } from './components/repuestosportipovehiculo-detail/repuestosportipovehiculo-detail.component';
import { RepuestosPorTipoVehiculoFormComponent } from './components/repuestosportipovehiculo-form/repuestosportipovehiculo-form.component';
import { RepuestosPorTipoVehiculoListComponent } from './components/repuestosportipovehiculo-list/repuestosportipovehiculo-list.component';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

const routes: Routes = [
    {
        path: '',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: 'repuestosportipovehiculo',
                children: [
                    {
                        path: '',
                        component: RepuestosPorTipoVehiculoListComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'add',
                        component: RepuestosPorTipoVehiculoFormComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'edit/:id',
                        component: RepuestosPorTipoVehiculoFormComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'show/:id',
                        component: RepuestosPorTipoVehiculoDetailComponent,
                        canActivate: [RolesGuardGuard],
                    },
                ],
            },
        ],
    },
];

@NgModule({
    imports: [RouterModule.forChild(routes)],
    exports: [RouterModule],
})
export class RepuestosportipovehiculoRoutingModule { }
