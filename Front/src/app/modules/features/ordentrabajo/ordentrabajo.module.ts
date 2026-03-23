import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule } from '@angular/material/paginator';
import { MatSortModule } from '@angular/material/sort';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatExpansionModule } from '@angular/material/expansion';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatTooltipModule } from '@angular/material/tooltip';
import { SharedModule } from 'app/shared/shared.module';
import { OrdenTrabajoListComponent } from './components/ordentrabajo-list/ordentrabajo-list.component';
import { OrdenTrabajoCerradaListComponent} from './components/ordentrabajocerrada-list/ordentrabajocerrada-list.component';
import { OrdenTrabajoCanceladaListComponent} from './components/ordentrabajocancelada-list/ordentrabajocancelada-list.component';
import { OrdenTrabajoRoutingModule } from './ordentrabajo-routing.module';
import { DialogSeleccionarVehiculoDialog } from './components/seleccion-vehiculo-dialog/dialog-ordentrabajo-create.component';
import { OrdenTrabajoFormComponent } from './components/ordentrabajo-form/ordentrabajo-form.component';
import { OrdentrabajoProcesoWizardComponent } from './components/ordentrabajo-proceso/ordentrabajo-proceso.component';
import { MatStepperModule } from '@angular/material/stepper';
import { FormularioIngresoComponent } from './components/formulario-ingreso/formulario-ingreso.component';
import { OrdentrabajoEditarComponent } from './components/ordentrabajo-editar/ordentrabajo-editar.component';
import { DialogSeleccionarRepuestoDialog } from './components/seleccion-repuesto-dialog/dialog-list-repuesto.component';
import { DialogSeleccionarServicioDialog } from './components/seleccion-servicio-dialog/dialog-list-servicio.component';
import { DialogTrazabilidadDialog } from './components/detalle-trazabilidad-dialog/dialog-trazabilidad-create.component';

import { ActualizarOrdenTrabajoComponent } from './components/actualizar-ordentrabajo/actualizar-ordentrabajo';
import { MatSelectModule } from '@angular/material/select';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { OrdenTrabajoDetailComponent } from './components/ordentrabajo-detail/ordentrabajo-detail.component';
import { OrdenTrabajoNuevasListComponent } from './components/ordentrabajonuevas-list/ordentrabajonuevas-list.component';
import { OrdenTrabajoEnProcesoListComponent } from './components/ordentrabajoenproceso-list/ordentrabajoenproceso-list.component';
import { FormularioIngresoDetailComponent } from './components/formulario-ingreso-detail/formulario-ingreso-detail.component';
import { OrdenTrabajoAsignadasListComponent } from './components/ordentrabajoasignadas-list/ordentrabajoasignadas-list.component';
import { OrdenTrabajoPendienteAprobacionListComponent } from './components/ordentrabajopendienteaprobracion-list/ordentrabajopendienteaprobracion-list.component';
import { OrdenTrabajoListaEntregaListComponent } from './components/ordentrabajolistaentrega-list/ordentrabajolistaentrega-list.component';
import { FormularioSalidaDetailComponent } from './components/formulario-salida-detail/formulario-salida-detail.component';
import {IvyCarouselModule} from 'angular-responsive-carousel';
import { FormularioSalidaComponent } from './components/formulario-salida/formulario-salida.component';
import { OrdenTrabajoAprobadoListComponent } from './components/ordentrabajoaprobado-list/ordentrabajoaprobado-list.component';
import { OrdenTrabajoDiagnosticoListComponent } from './components/ordentrabajodiagnostico-list/ordentrabajodiagnostico-list.component';
import { EditarRepuestoOTDialogComponent } from './components/editar-repuesto-ot-dialog/editar-repuesto-ot-dialog.component';
import { DetailRepuestoOTDialogComponent } from './components/detail-repuesto-ot-dialog/detail-repuesto-ot-dialog.component';
import { EditarServicioOTDialogComponent } from './components/editar-servicio-ot-dialog/editar-servicio-ot-dialog.component';
import { DetailServicioOTDialogComponent } from './components/detail-servicio-ot-dialog/detail-servicio-ot-dialog.component';
import { CamaraOtDialogComponent } from './components/camara-ot-dialog/camara-ot-dialog.component';
import { FacturaOrdenTrabajoComponent } from './components/factura-ordentrabajo/factura-ordentrabajo';
import { ArchivoFacturaUploadDialog } from '../archivo/components/archivo-upload/archivoFactura-upload-dialog.component';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatProgressBarModule } from '@angular/material/progress-bar';
import { MatToolbarModule } from '@angular/material/toolbar';
import { CookieService } from 'ngx-cookie-service';
import { ExportCsvDialog } from './components/export-csv-dialog/dialog-export-csv.component';
import { MatMomentDateModule } from '@angular/material-moment-adapter';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { OrdentrabajopendienteaprobacionentidadListComponent } from './components/ordentrabajopendienteaprobacionentidad-list/ordentrabajopendienteaprobacionentidad-list.component';

@NgModule({
  declarations: [
    OrdenTrabajoListComponent,
    OrdenTrabajoFormComponent,
    DialogSeleccionarVehiculoDialog,
    OrdentrabajoProcesoWizardComponent,
    FormularioIngresoComponent,
    FormularioSalidaComponent,
    OrdentrabajoEditarComponent,
    DialogSeleccionarRepuestoDialog,
    DialogSeleccionarServicioDialog,
    DialogTrazabilidadDialog,
    OrdenTrabajoAsignadasListComponent,
    ActualizarOrdenTrabajoComponent,
    OrdenTrabajoDetailComponent,
    OrdenTrabajoCerradaListComponent,
    OrdenTrabajoCanceladaListComponent,
    OrdenTrabajoNuevasListComponent,
    OrdenTrabajoAprobadoListComponent,
    OrdenTrabajoDiagnosticoListComponent,
    OrdentrabajopendienteaprobacionentidadListComponent,
   
    OrdenTrabajoEnProcesoListComponent,
    FormularioIngresoDetailComponent,
    OrdenTrabajoPendienteAprobacionListComponent,
    OrdenTrabajoListaEntregaListComponent,
    FormularioSalidaDetailComponent,
    EditarRepuestoOTDialogComponent,
    DetailRepuestoOTDialogComponent,
    EditarServicioOTDialogComponent,
    DetailServicioOTDialogComponent,
    CamaraOtDialogComponent,

    FacturaOrdenTrabajoComponent,
    ArchivoFacturaUploadDialog,

    ExportCsvDialog,
      OrdentrabajopendienteaprobacionentidadListComponent,
    
  
  ],
  imports: [
    CommonModule,
    OrdenTrabajoRoutingModule,
    SharedModule,

    MatIconModule,
    MatStepperModule,

    MatCheckboxModule,
    MatTableModule,
    MatPaginatorModule,
    MatSortModule,
    MatIconModule,
    MatFormFieldModule,
    MatInputModule,
    MatExpansionModule,
    MatProgressSpinnerModule,
    MatTooltipModule,
    MatSelectModule,
    IvyCarouselModule,

    MatProgressBarModule,
    MatToolbarModule,
    MatCardModule,
    MatButtonModule,
    MatDatepickerModule,
    MatMomentDateModule,
  ],
  exports: [
  
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule
 
  ],
   providers: [
    // LoggerService
    CookieService
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class OrdenTrabajoModule { }
