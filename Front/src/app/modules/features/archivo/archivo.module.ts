import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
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
import { ArchivoListComponent } from './components/archivo-list/archivo-list.component';
import { ArchivoFormComponent } from './components/archivo-form/archivo-form.component';
import { ArchivoDetailComponent } from './components/archivo-detail/archivo-detail.component';
import {MatDatepickerModule} from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatMomentDateModule } from '@angular/material-moment-adapter';
import {MatDialogModule} from '@angular/material/dialog';
import { MatProgressBarModule } from '@angular/material/progress-bar';
import { MatToolbarModule } from '@angular/material/toolbar';
//import { NoopAnimationsModule } from '@angular/platform-browser/animations';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { ArchivoUploadDialog } from './components/archivo-upload/archivo-upload-dialog.component';


import { ArchivoRoutingModule } from './archivo-routing.module';


@NgModule({
  declarations: [
    ArchivoListComponent,
    ArchivoFormComponent,
    ArchivoDetailComponent,
    ArchivoUploadDialog,

  ],
  imports: [
    CommonModule,
    ArchivoRoutingModule,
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
    MatDialogModule,
    MatProgressBarModule,
    MatToolbarModule,
    //NoopAnimationsModule,
    MatCardModule,
    MatButtonModule
  ],
  providers: [
    // LoggerService
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class ArchivoModule { }
