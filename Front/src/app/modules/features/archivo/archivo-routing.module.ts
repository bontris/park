import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { ArchivoDetailComponent } from './components/archivo-detail/archivo-detail.component';
import { ArchivoFormComponent } from './components/archivo-form/archivo-form.component';
import { ArchivoListComponent } from './components/archivo-list/archivo-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'archivo',
            children: [
                {
                    path: '',
                    component: ArchivoListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: ArchivoFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: ArchivoFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: ArchivoDetailComponent,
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
export class ArchivoRoutingModule { }
