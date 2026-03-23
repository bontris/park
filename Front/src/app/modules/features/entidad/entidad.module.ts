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

import { EntidadRoutingModule } from './entidad-routing.module';
import { EntidadDetailComponent } from './components/entidad-detail/entidad-detail.component';
import { EntidadFormComponent } from './components/entidad-form/entidad-form.component';
import { EntidadListComponent } from './components/entidad-list/entidad-list.component';


@NgModule({
  declarations: [
    EntidadDetailComponent,
    EntidadFormComponent,
    EntidadListComponent
  ],
  imports: [
    CommonModule,
    EntidadRoutingModule,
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
    ],
    schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class EntidadModule { }
