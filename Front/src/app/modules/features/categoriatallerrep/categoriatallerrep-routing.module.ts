import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { CategoriatallerrepDetailComponent } from './components/categoriatallerrep-detail/categoriatallerrep-detail.component';
import { CategoriatallerrepFormComponent } from './components/categoriatallerrep-form/categoriatallerrep-form.component';
import { CategoriatallerrepListComponent } from './components/categoriatallerrep-list/categoriatallerrep-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'categoriatallerrep',
            children: [
                {
                    path: '',
                    component: CategoriatallerrepListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: CategoriatallerrepFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: CategoriatallerrepFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: CategoriatallerrepDetailComponent,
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
export class CategoriatallerrepRoutingModule { }
