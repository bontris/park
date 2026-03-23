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

import { AuditoriaUsuariosRoutingModule } from './auditoriausuarios-routing.module';
import { AuditoriaUsuariosListComponent } from './components/auditoriausuarios-list/auditoriausuarios-list.component';
import { AuditoriaUsuariosFormComponent } from './components/auditoriausuarios-form/auditoriausuarios-form.component';
import { AuditoriaUsuariosDetailComponent } from './components/auditoriausuarios-detail/auditoriausuarios-detail.component';

import { CookieService } from 'ngx-cookie-service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@NgModule({
  declarations: [
    AuditoriaUsuariosListComponent,
    AuditoriaUsuariosFormComponent,
    AuditoriaUsuariosDetailComponent
  ],
  imports: [
    CommonModule,
    AuditoriaUsuariosRoutingModule,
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
  ],
  providers: [
   // LoggerService
   CookieService
 ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class AuditoriaUsuariosModule { }
