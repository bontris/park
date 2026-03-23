import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { ParametrouserRoutingModule } from './parametrouser-routing.module';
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
import { ParametrouserListComponent } from './components/parametrouser-list/parametrouser-list.component';
import { ParametrouserDetailComponent } from './components/parametrouser-detail/parametrouser-detail.component';

import { CookieService } from 'ngx-cookie-service';


@NgModule({
  declarations: [

    ParametrouserListComponent,
    ParametrouserDetailComponent,
  ],
  imports: [
    CommonModule,
    ParametrouserRoutingModule,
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
    CookieService
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class ParametrouserModule { }
