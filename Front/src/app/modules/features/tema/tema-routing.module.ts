import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { TemaDetailComponent } from './components/tema-detail/tema-detail.component';
import { TemaFormComponent } from './components/tema-form/tema-form.component';
import { TemaListComponent } from './components/tema-list/tema-list.component';



const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'tema',
            children: [
                {
                    path: '',
                    component: TemaListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: TemaFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: TemaFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: TemaDetailComponent,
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
export class TemaRoutingModule { }
