import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { CategoriatallerrepRoutingModule } from './categoriatallerrep-routing.module';
import { CategoriatallerrepDetailComponent } from './components/categoriatallerrep-detail/categoriatallerrep-detail.component';
import { CategoriatallerrepListComponent } from './components/categoriatallerrep-list/categoriatallerrep-list.component';
import { CategoriatallerrepFormComponent } from './components/categoriatallerrep-form/categoriatallerrep-form.component';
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


@NgModule({
  declarations: [
    CategoriatallerrepDetailComponent,
    CategoriatallerrepListComponent,
    CategoriatallerrepFormComponent
  ],
  imports: [
    CommonModule,
    CategoriatallerrepRoutingModule,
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
export class CategoriatallerrepModule { }
