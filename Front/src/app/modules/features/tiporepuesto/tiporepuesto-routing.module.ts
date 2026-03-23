import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { TipoRepuestoDetailComponent } from './components/tiporepuesto-detail/tiporepuesto-detail.component';
import { TipoRepuestoFormComponent } from './components/tiporepuesto-form/tiporepuesto-form.component';
import { TipoRepuestoListComponent } from './components/tiporepuesto-list/tiporepuesto-list.component';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

const routes: Routes = [
    {
        path: '',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: 'tiporepuesto',
                children: [
                    {
                        path: '',
                        component: TipoRepuestoListComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'add',
                        component: TipoRepuestoFormComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'edit/:id',
                        component: TipoRepuestoFormComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'show/:id',
                        component: TipoRepuestoDetailComponent,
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
export class TiporepuestoRoutingModule { }
