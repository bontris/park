import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { SubsistemaDetailComponent } from './components/subsistema-detail/subsistema-detail.component';
import { SubsistemaFormComponent } from './components/subsistema-form/subsistema-form.component';
import { SubsistemaListComponent } from './components/subsistema-list/subsistema-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'subsistema',
            children: [
                {
                    path: '',
                    component: SubsistemaListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: SubsistemaFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: SubsistemaFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: SubsistemaDetailComponent,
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
export class SubsistemaRoutingModule { }
