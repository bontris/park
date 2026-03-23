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

import { MensajeRoutingModule } from './mensaje-routing.module';
import { MensajeDetailComponent } from './components/mensaje-detail/mensaje-detail.component';
import { MensajeFormComponent } from './components/mensaje-form/mensaje-form.component';
import { MensajeListComponent } from './components/mensaje-list/mensaje-list.component';
import { MatSelectModule } from '@angular/material/select';
import { MatDatepickerModule } from '@angular/material/datepicker';


@NgModule({
  declarations: [
    MensajeDetailComponent,
    MensajeFormComponent,
    MensajeListComponent
  ],
  imports: [
    CommonModule,
    MensajeRoutingModule,
    SharedModule,

    MatSelectModule,
    MatDatepickerModule,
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
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class MensajeModule { }
