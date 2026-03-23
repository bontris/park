import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { DiasfestivosListComponent } from './components/diasfestivos-list/diasfestivos-list.component';
import { DiasfestivosFormComponent } from './components/diasfestivos-form/diasfestivos-form.component';
import { DiasfestivosDetailComponent } from './components/diasfestivos-detail/diasfestivos-detail.component';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';

const routes: Routes = [
  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'diasfestivos',
            children: [
                {
                    path: '',
                    component: DiasfestivosListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: DiasfestivosFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: DiasfestivosFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: DiasfestivosDetailComponent,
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
export class DiasfestivosRoutingModule { }
