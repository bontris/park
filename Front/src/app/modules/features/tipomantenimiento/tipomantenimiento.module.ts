import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { TipomantenimientoRoutingModule } from './tipomantenimiento-routing.module';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatExpansionModule } from '@angular/material/expansion';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatListModule } from '@angular/material/list';
import { MatPaginatorModule } from '@angular/material/paginator';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatSortModule } from '@angular/material/sort';
import { MatTableModule } from '@angular/material/table';
import { MatTooltipModule } from '@angular/material/tooltip';
import { SharedModule } from 'app/shared/shared.module';
import { CookieService } from 'ngx-cookie-service';
import { TipomantenimientoFormComponent } from './components/tipomantenimiento-form/tipomantenimiento-form.component';
import { TipomantenimientoDetailComponent } from './components/tipomantenimiento-detail/tipomantenimiento-detail.component';
import { TipomantenimientoListComponent } from './components/tipomantenimiento-list/tipomantenimiento-list.component';


@NgModule({
  declarations: [
    TipomantenimientoFormComponent,
    TipomantenimientoDetailComponent,
    TipomantenimientoListComponent
  ],
  imports: [
    CommonModule,
    TipomantenimientoRoutingModule,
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
  ],
  providers: [
    // LoggerService
    CookieService
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
  
})
export class TipomantenimientoModule { }
