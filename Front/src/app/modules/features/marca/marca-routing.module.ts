import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { MarcaDetailComponent } from './components/marca-detail/marca-detail.component';
import { MarcaFormComponent } from './components/marca-form/marca-form.component';
import { MarcaListComponent } from './components/marca-list/marca-list.component';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'marca',
            children: [
                {
                    path: '',
                    component: MarcaListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: MarcaFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: MarcaFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: MarcaDetailComponent,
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
export class MarcaRoutingModule { }
