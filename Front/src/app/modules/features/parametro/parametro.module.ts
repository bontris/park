import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { ParametroRoutingModule } from './parametro-routing.module';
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
import { ParametroListComponent } from './components/parametro-list/parametro-list.component';
import { ParametroFormComponent } from './components/parametro-form/parametro-form.component';
import { ParametroDetailComponent } from './components/parametro-detail/parametro-detail.component';


@NgModule({
  declarations: [

    ParametroListComponent,
    ParametroFormComponent,
    ParametroDetailComponent,
  ],
  imports: [
    CommonModule,
    ParametroRoutingModule,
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
export class ParametroModule { }
