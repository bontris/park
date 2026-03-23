import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { PermisoDetailComponent } from './components/permiso-detail/permiso-detail.component';
import { PermisoFormComponent } from './components/permiso-form/permiso-form.component';
import { PermisoListComponent } from './components/permiso-list/permiso-list.component';


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

const routes: Routes = [
    {
        path: '',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: 'permiso',
                children: [
                    {
                        path: '',
                        component: PermisoListComponent,
                    },
                    {
                        path: 'add',
                        component: PermisoFormComponent,
                    },
                    {
                        path: 'edit/:id',
                        component: PermisoFormComponent,
                    },
                    {
                        path: 'show/:id',
                        component: PermisoDetailComponent,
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
export class PermisoRoutingModule {}
