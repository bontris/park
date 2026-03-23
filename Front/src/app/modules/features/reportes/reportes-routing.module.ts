import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { OrdenTrabajoDetailComponent } from '../ordentrabajo/components/ordentrabajo-detail/ordentrabajo-detail.component';
import { OrdenTrabajoReportComponent } from './components/ordentrabajo-report/ordentrabajo-report.component';
import { ReporteEntidadComponent } from './components/reporte-entidad/reporte-entidad.component';
import { ReportePrincipalComponent } from './components/reporte-principal/reporte-principal.component';
import { ReporteSupervisionComponent } from './components/reporte-supervision/reporte-supervision.component';
import { ReporteTallerComponent } from './components/reporte-taller/reporte-taller.component';
import { VehiculoReportComponent } from './components/vehiculo-report/vehiculo-report.component';

const routes: Routes = [
  {
    path: '',
    component: ReportePrincipalComponent,
    // canActivate: [RolesGuardGuard],
  },
  {
    path: 'supervision',
    component: ReporteSupervisionComponent,
  },
  {
    path: 'entidad',
    component: ReporteEntidadComponent,
  },
  {
    path: 'taller',
    component: ReporteTallerComponent,
  },
  {
    path: 'ordentrabajohistorico',
    // component: OrdenTrabajoReportComponent,
    // canActivate: [RolesGuardGuard],
    children: [
      { path: '',
        component: OrdenTrabajoReportComponent 
      },
      {
        path: 'show/:id',
        component: OrdenTrabajoDetailComponent,
      },
      {
        path: 'vehiculo/:placa',
        component: VehiculoReportComponent,
      },
    ]
  },
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class ReportesRoutingModule { }
