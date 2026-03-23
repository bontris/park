import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { TallerotDetailComponent } from './components/tallerot-detail/tallerot-detail.component';
import { TallerotFormComponent } from './components/tallerot-form/tallerot-form.component';
import { TallerotListComponent } from './components/tallerot-list/tallerot-list.component';


const routes: Routes = [
  {
    path: 'tallerot',
    canActivate: [RolesGuardGuard],
    // component: TallerotListaComponent,
    children : [
      {
        path: '',
        component: TallerotListComponent,
        // canActivate: [RolesGuardGuard],
      },
      {
        path: 'add',
        component: TallerotFormComponent,
        canActivate: [RolesGuardGuard],
      },
      {
        path: 'edit/:id',
        canActivate: [RolesGuardGuard],
        component: TallerotFormComponent
      },
      {
        path: 'show/:id',
        component: TallerotDetailComponent,
        canActivate: [RolesGuardGuard],
      }
    ]
  }

];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class TallerotRoutingModule { }
