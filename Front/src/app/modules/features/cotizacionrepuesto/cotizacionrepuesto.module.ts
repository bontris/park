import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule, CurrencyPipe } from '@angular/common';

import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule } from '@angular/material/paginator';
import { MatSortModule } from '@angular/material/sort';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatFormFieldModule, MAT_FORM_FIELD_DEFAULT_OPTIONS } from '@angular/material/form-field';
import { MatExpansionModule } from '@angular/material/expansion';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatTooltipModule } from '@angular/material/tooltip';
import { SharedModule } from 'app/shared/shared.module';
import { MatSelectModule } from '@angular/material/select';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { FilterComponent } from 'app/shared/lazydatamodel/filter/filter.component';
import { CotizacionrepuestoDetailComponent } from './components/cotizacionrepuesto-detail/cotizacionrepuesto-detail.component';
import { CotizacionrepuestoFormComponent } from './components/cotizacionrepuesto-form/cotizacionrepuesto-form.component';
import { CotizacionrepuestoListComponent } from './components/cotizacionrepuesto-list/cotizacionrepuesto-list.component';
import {MatDatepickerModule} from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatMomentDateModule } from '@angular/material-moment-adapter';
import { CookieService } from 'ngx-cookie-service';
import { CotizacionrepuestoRoutingModule } from './cotizacionrepuesto-routing.module';
import { MatSelectFilterModule } from 'mat-select-filter';


@NgModule({
  declarations: [
   CotizacionrepuestoListComponent,
   CotizacionrepuestoFormComponent,
   CotizacionrepuestoDetailComponent,
  ],
  imports: [
    CommonModule,
    CotizacionrepuestoRoutingModule,
    CommonModule,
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
    MatSelectModule,
    MatCheckboxModule,
    MatDatepickerModule,
    MatMomentDateModule,
    MatSelectFilterModule
    
  ],

  providers: [
    CurrencyPipe,
    CookieService
    // LoggerService
  ],
})
export class CotizacionrepuestoModule { }
