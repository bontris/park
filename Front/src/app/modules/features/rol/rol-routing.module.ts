import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { RolDetailComponent } from './components/rol-detail/rol-detail.component';
import { RolFormComponent } from './components/rol-form/rol-form.component';
import { RolListComponent } from './components/rol-list/rol-list.component';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

const routes: Routes = [
    {
        path: '',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: 'rol',
                children: [
                    {
                        path: '',
                        component: RolListComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'add',
                        component: RolFormComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'edit/:id',
                        component: RolFormComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'show/:id',
                        component: RolDetailComponent,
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
export class RolRoutingModule {}
