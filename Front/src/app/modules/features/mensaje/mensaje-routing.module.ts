import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { MensajeDetailComponent } from './components/mensaje-detail/mensaje-detail.component';
import { MensajeFormComponent } from './components/mensaje-form/mensaje-form.component';
import { MensajeListComponent } from './components/mensaje-list/mensaje-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'mensaje',
            children: [
                {
                    path: '',
                    component: MensajeListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: MensajeFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: MensajeFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: MensajeDetailComponent,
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
export class MensajeRoutingModule { }
