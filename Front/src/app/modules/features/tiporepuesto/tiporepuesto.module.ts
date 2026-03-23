import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { TiporepuestoRoutingModule } from './tiporepuesto-routing.module';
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
import { TipoRepuestoDetailComponent } from './components/tiporepuesto-detail/tiporepuesto-detail.component';
import { TipoRepuestoFormComponent } from './components/tiporepuesto-form/tiporepuesto-form.component';
import { TipoRepuestoListComponent } from './components/tiporepuesto-list/tiporepuesto-list.component';
import {MatDatepickerModule} from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatMomentDateModule } from '@angular/material-moment-adapter';

import { CookieService } from 'ngx-cookie-service';



//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@NgModule({
  declarations: [
    TipoRepuestoListComponent,
    TipoRepuestoFormComponent,
    TipoRepuestoDetailComponent,
  ],
  imports: [
    CommonModule,
    TiporepuestoRoutingModule,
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
    MatMomentDateModule
  ],
  providers: [
    // LoggerService
    CookieService
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class TiporepuestoModule { }
