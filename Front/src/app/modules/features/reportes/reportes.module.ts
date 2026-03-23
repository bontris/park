import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule, CurrencyPipe } from '@angular/common';

import { ReportesRoutingModule } from './reportes-routing.module';
import { ReportePrincipalComponent } from './components/reporte-principal/reporte-principal.component';
import { NgxChartsModule } from '@swimlane/ngx-charts';
import { OrdenTrabajoReportComponent } from './components/ordentrabajo-report/ordentrabajo-report.component';
import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule } from '@angular/material/paginator';
import { MatSortModule } from '@angular/material/sort';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatTooltipModule } from '@angular/material/tooltip';
import { SharedModule } from 'app/shared/shared.module';
import { ReporteSupervisionComponent } from './components/reporte-supervision/reporte-supervision.component';
import { ReporteEntidadComponent } from './components/reporte-entidad/reporte-entidad.component';
import { ReporteTallerComponent } from './components/reporte-taller/reporte-taller.component';
import { MatSelectModule } from '@angular/material/select';
import { VehiculoReportComponent } from './components/vehiculo-report/vehiculo-report.component';


@NgModule({
  declarations: [
    ReportePrincipalComponent, 
    ReporteSupervisionComponent,
    ReporteEntidadComponent,
    ReporteTallerComponent,
    OrdenTrabajoReportComponent,
    VehiculoReportComponent,
    
  ],
  imports: [
    CommonModule,
    ReportesRoutingModule,
    SharedModule,

    MatTableModule,
    MatPaginatorModule,
    MatSortModule,
    MatIconModule,
    MatProgressSpinnerModule,
    MatTooltipModule,

    NgxChartsModule,
    MatSelectModule,
    
  ],
  providers:[CurrencyPipe],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class ReportesModule { }
