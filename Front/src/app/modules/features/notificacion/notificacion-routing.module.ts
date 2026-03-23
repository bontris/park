import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { NotificacionDetailComponent } from './components/notificacion-detail/notificacion-detail.component';
import { NotificacionFormComponent } from './components/notificacion-form/notificacion-form.component';
import { NotificacionListComponent } from './components/notificacion-list/notificacion-list.component';


const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'notificacion',
            children: [
                {
                    path: '',
                    component: NotificacionListComponent,
                    canActivate: [RolesGuardGuard],
                },
                // {
                //     path: 'add',
                //     component: NotificacionFormComponent,
                //     canActivate: [RolesGuardGuard],
                // },
                // {
                //     path: 'edit/:id',
                //     component: NotificacionFormComponent,
                //     canActivate: [RolesGuardGuard],
                // },
                {
                    path: 'show/:id',
                    component: NotificacionDetailComponent,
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
export class NotificacionRoutingModule { }
