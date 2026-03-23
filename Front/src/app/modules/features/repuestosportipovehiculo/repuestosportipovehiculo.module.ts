import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { RepuestosportipovehiculoRoutingModule } from './repuestosportipovehiculo-routing.module';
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
import { RepuestosPorTipoVehiculoDetailComponent } from './components/repuestosportipovehiculo-detail/repuestosportipovehiculo-detail.component';
import { RepuestosPorTipoVehiculoFormComponent } from './components/repuestosportipovehiculo-form/repuestosportipovehiculo-form.component';
import { RepuestosPorTipoVehiculoListComponent } from './components/repuestosportipovehiculo-list/repuestosportipovehiculo-list.component';
import { MatSelectModule } from '@angular/material/select';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { FilterComponent } from 'app/shared/lazydatamodel/filter/filter.component';
import {MatDatepickerModule} from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatMomentDateModule } from '@angular/material-moment-adapter';
import { RepuestosDialogComponent } from './components/repuestos-dialog/repuestos-dialog.component';
import { CookieService } from 'ngx-cookie-service';

import { MatSelectFilterModule } from 'mat-select-filter';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@NgModule({
  declarations: [
    RepuestosPorTipoVehiculoListComponent,
    RepuestosPorTipoVehiculoFormComponent,
    RepuestosPorTipoVehiculoDetailComponent,
    RepuestosDialogComponent,
  ],
  imports: [
    CommonModule,
    RepuestosportipovehiculoRoutingModule,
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
    // LoggerService
    CookieService
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class RepuestosportipovehiculoModule { }
