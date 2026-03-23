import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { TipomantenimientoFormComponent } from './components/tipomantenimiento-form/tipomantenimiento-form.component';
import { TipomantenimientoDetailComponent } from './components/tipomantenimiento-detail/tipomantenimiento-detail.component';
import { TipomantenimientoListComponent } from './components/tipomantenimiento-list/tipomantenimiento-list.component';

const routes: Routes = [

  {
    path: '',
    canActivate: [RolesGuardGuard],
    children: [
        {
            path: 'tipomantenimiento',
            children: [
                {
                    path: '',
                    component: TipomantenimientoListComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'add',
                    component: TipomantenimientoFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'edit/:id',
                    component: TipomantenimientoFormComponent,
                    canActivate: [RolesGuardGuard],
                },
                {
                    path: 'show/:id',
                    component: TipomantenimientoDetailComponent,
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
export class TipomantenimientoRoutingModule { }
