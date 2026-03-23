import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { ParametrouserDetailComponent } from './components/parametrouser-detail/parametrouser-detail.component';
import { ParametrouserListComponent } from './components/parametrouser-list/parametrouser-list.component';


const routes: Routes = [
  {
    path: 'parametrouser',
    canActivate: [RolesGuardGuard],
    // component: ParametroListaComponent,
    children : [
      {
        path: '',
        component: ParametrouserListComponent,
        // canActivate: [RolesGuardGuard],
      },
      {
        path: 'show/:id',
        component: ParametrouserDetailComponent,
        canActivate: [RolesGuardGuard],
      }
    ]
  }

];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class ParametrouserRoutingModule { }
