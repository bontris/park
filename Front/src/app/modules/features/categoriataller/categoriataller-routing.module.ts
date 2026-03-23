import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { MarcaDetailComponent } from '../marca/components/marca-detail/marca-detail.component';
import { MarcaFormComponent } from '../marca/components/marca-form/marca-form.component';
import { MarcaListComponent } from '../marca/components/marca-list/marca-list.component';
import { CategoriatallerDetailComponent } from './components/categoriataller-detail/categoriataller-detail.component';
import { CategoriatallerFormComponent } from './components/categoriataller-form/categoriataller-form.component';
import { CategoriatallerListComponent } from './components/categoriataller-list/categoriataller-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'categoriataller',
            children: [
                {
                    path: '',
                    component: CategoriatallerListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: CategoriatallerFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: CategoriatallerFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: CategoriatallerDetailComponent,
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
export class CategoriatallerRoutingModule { }
