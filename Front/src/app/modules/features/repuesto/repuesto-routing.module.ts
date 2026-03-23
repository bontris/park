import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { RepuestoDetailComponent } from './components/repuesto-detail/repuesto-detail.component';
import { RepuestoFormComponent } from './components/repuesto-form/repuesto-form.component';
import { RepuestoListComponent } from './components/repuesto-list/repuesto-list.component';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

const routes: Routes = [
    {
        path: '',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: 'repuesto',
                children: [
                    {
                        path: '',
                        component: RepuestoListComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'add',
                        component: RepuestoFormComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'edit/:id',
                        component: RepuestoFormComponent,
                        canActivate: [RolesGuardGuard],
                    },
                    {
                        path: 'show/:id',
                        component: RepuestoDetailComponent,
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
export class RepuestoRoutingModule { }
