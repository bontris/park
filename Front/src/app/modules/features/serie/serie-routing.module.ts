import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { SerieDetailComponent } from './components/serie-detail/serie-detail.component';
import { SerieFormComponent } from './components/serie-form/serie-form.component';
import { SerieListComponent } from './components/serie-list/serie-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'serie',
            children: [
                {
                    path: '',
                    component: SerieListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: SerieFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: SerieFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: SerieDetailComponent,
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
export class SerieRoutingModule { }
