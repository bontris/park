import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { DiasfestivosRoutingModule } from './diasfestivos-routing.module';
import { DiasfestivosFormComponent } from './components/diasfestivos-form/diasfestivos-form.component';
import { DiasfestivosListComponent } from './components/diasfestivos-list/diasfestivos-list.component';
import { DiasfestivosDetailComponent } from './components/diasfestivos-detail/diasfestivos-detail.component';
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
import { MatDateRangeInput, MatDatepickerModule, matDatepickerAnimations } from '@angular/material/datepicker';
import { MatMomentDateModule } from '@angular/material-moment-adapter';


@NgModule({
  declarations: [
  DiasfestivosFormComponent,
  DiasfestivosListComponent,
  DiasfestivosDetailComponent

  ],
  imports: [
    CommonModule,
    DiasfestivosRoutingModule,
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
    MatDatepickerModule,
    MatMomentDateModule
  ]
})
export class DiasfestivosModule { }
