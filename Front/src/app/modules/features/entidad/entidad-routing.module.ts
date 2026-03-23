import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { EntidadDetailComponent } from './components/entidad-detail/entidad-detail.component';
import { EntidadFormComponent } from './components/entidad-form/entidad-form.component';
import { EntidadListComponent } from './components/entidad-list/entidad-list.component';
const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'entidad',
            children: [
                {
                    path: '',
                    component: EntidadListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: EntidadFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: EntidadFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: EntidadDetailComponent,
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
export class EntidadRoutingModule { }
