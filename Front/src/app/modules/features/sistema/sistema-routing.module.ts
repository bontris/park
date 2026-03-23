import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { SistemaDetailComponent } from './components/sistema-detail/sistema-detail.component';
import { SistemaFormComponent } from './components/sistema-form/sistema-form.component';
import { SistemaListComponent } from './components/sistema-list/sistema-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'sistema',
            children: [
                {
                    path: '',
                    component: SistemaListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: SistemaFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: SistemaFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: SistemaDetailComponent,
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
export class SistemaRoutingModule { }
