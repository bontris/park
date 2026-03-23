import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { EntidadotRoutingModule } from './entidadot-routing.module';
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
import { EntidadotListComponent } from './components/entidadot-list/entidadot-list.component';
import { EntidadotFormComponent } from './components/entidadot-form/entidadot-form.component';
import { EntidadotDetailComponent } from './components/entidadot-detail/entidadot-detail.component';


@NgModule({
  declarations: [

    EntidadotListComponent,
    EntidadotFormComponent,
    EntidadotDetailComponent,
  ],
  imports: [
    CommonModule,
    EntidadotRoutingModule,
SharedModule,
    // FilterComponent,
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
    MatCheckboxModule
  ],
  providers: [
    // LoggerService
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class EntidadotModule { }
