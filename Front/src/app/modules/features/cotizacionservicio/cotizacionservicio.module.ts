import { NgModule ,CUSTOM_ELEMENTS_SCHEMA} from '@angular/core';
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
import { MatListModule} from '@angular/material/list';
import {MatCheckboxModule} from '@angular/material/checkbox';
import {MatSelectModule} from '@angular/material/select';

import { CotizacionservicioRoutingModule } from './cotizacionservicio-routing.module';

import { CookieService } from 'ngx-cookie-service';
import { CotizacionservicioDetailComponent } from './components/cotizacionservicio-detail/cotizacionservicio-detail.component';
import { CotizacionservicioListComponent } from './components/cotizacionservicio-list/cotizacionservicio-list.component';
import { CotizacionservicioFormComponent } from './components/cotizacionservicio-form/cotizacionservicio-form.component';

import { MatSelectFilterModule } from 'mat-select-filter';

@NgModule({
  declarations: [
    CotizacionservicioDetailComponent,
    CotizacionservicioListComponent,
    CotizacionservicioFormComponent
    ],
  imports: [
    CommonModule,
    CotizacionservicioRoutingModule,
    SharedModule,

    MatTableModule,
    MatPaginatorModule,
    MatSortModule,
    MatIconModule,
    MatFormFieldModule,
    MatInputModule,
    MatExpansionModule,
    MatProgressSpinnerModule,
    MatTooltipModule,
    MatListModule,
    MatCheckboxModule,
    MatSelectModule,
    MatSelectFilterModule
  ],
  providers: [
    // LoggerService
    CookieService
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class CotizacionservicioModule { }
