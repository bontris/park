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
import { MatListModule} from '@angular/material/list';
import {MatCheckboxModule} from '@angular/material/checkbox';
import {MatSelectModule} from '@angular/material/select';

import { TipovehiculoRoutingModule } from './tipovehiculo-routing.module';
import { TipoVehiculoDetailComponent } from './components/tipovehiculo-detail/tipovehiculo-detail.component';
import { TipoVehiculoFormComponent } from './components/tipovehiculo-form/tipovehiculo-form.component';
import { TipoVehiculoListComponent } from './components/tipovehiculo-list/tipovehiculo-list.component';

import { CookieService } from 'ngx-cookie-service';

@NgModule({
  declarations: [
    TipoVehiculoDetailComponent,
    TipoVehiculoFormComponent,
    TipoVehiculoListComponent
  ],
  imports: [
    CommonModule,
    TipovehiculoRoutingModule,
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
    MatSelectModule
  ],
  providers: [
    // LoggerService
    CookieService
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class TipovehiculoModule { }
