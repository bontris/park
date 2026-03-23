import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { VehiculoDetailComponent } from './components/vehiculo-detail/vehiculo-detail.component';
import { VehiculoFormComponent } from './components/vehiculo-form/vehiculo-form.component';
import { VehiculoListComponent } from './components/vehiculo-list/vehiculo-list.component';


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

const routes: Routes = [
    {
      path: 'vehiculo',
      canActivate: [RolesGuardGuard],
        children : [
          {
            path: '',
            component: VehiculoListComponent,
            canActivate: [RolesGuardGuard],
          },
          {
            path: 'add',
            component: VehiculoFormComponent,
            canActivate: [RolesGuardGuard],
          },
          {
            path: 'edit/:id',
            canActivate: [RolesGuardGuard],
            component: VehiculoFormComponent
          },
          {
            path: 'show/:id',
            component: VehiculoDetailComponent,
            canActivate: [RolesGuardGuard],
          },
      ],
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule],
})
export class VehiculoRoutingModule { }
