import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { CategoriatallerDetailComponent } from '../categoriataller/components/categoriataller-detail/categoriataller-detail.component';
import { CategoriatallerFormComponent } from '../categoriataller/components/categoriataller-form/categoriataller-form.component';
import { CategoriatallerListComponent } from '../categoriataller/components/categoriataller-list/categoriataller-list.component';
import { ContratosDetailComponent } from './components/contratos-detail/contratos-detail.component';
import { ContratosFormComponent } from './components/contratos-form/contratos-form.component';
import { ContratosListComponent } from './components/contratos-list/contratos-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'contratos',
            children: [
                {
                    path: '',
                    component: ContratosListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: ContratosFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: ContratosFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: ContratosDetailComponent,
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
export class ContratosRoutingModule { }
