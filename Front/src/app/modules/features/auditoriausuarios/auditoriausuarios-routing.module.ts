import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { AuditoriaUsuariosDetailComponent } from './components/auditoriausuarios-detail/auditoriausuarios-detail.component';
import { AuditoriaUsuariosFormComponent } from './components/auditoriausuarios-form/auditoriausuarios-form.component';
import { AuditoriaUsuariosListComponent } from './components/auditoriausuarios-list/auditoriausuarios-list.component';


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

const routes: Routes = [
    {
        path: '',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: 'auditoriausuarios',
                canActivate: [RolesGuardGuard],
                children: [
                    {
                        path: '',
                        component: AuditoriaUsuariosListComponent,
                    },
                    {
                        path: 'add',
                        component: AuditoriaUsuariosFormComponent,
                    },
                    {
                        path: 'edit/:id',
                        component: AuditoriaUsuariosFormComponent,
                    },
                    {
                        path: 'show/:id',
                        component: AuditoriaUsuariosDetailComponent,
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
export class AuditoriaUsuariosRoutingModule {}
