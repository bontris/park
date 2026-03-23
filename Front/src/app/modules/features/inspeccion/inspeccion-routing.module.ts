import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { InspeccionWizardComponent } from './components/inspeccion-wizard/inspeccion-wizard.component';

const routes: Routes = [
  {
    path: 'inspeccion',
    canActivate: [RolesGuardGuard],
    component: InspeccionWizardComponent
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class InspeccionRoutingModule { }
