import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule, DatePipe } from '@angular/common';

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


import { RolRoutingModule } from './rol-routing.module';
import { RolDetailComponent } from './components/rol-detail/rol-detail.component';
import { RolFormComponent } from './components/rol-form/rol-form.component';
import { RolListComponent } from './components/rol-list/rol-list.component';
import { EnumsPipePipe } from 'app/shared/models/enums-pipe.pipe';
import { MatSelectModule } from '@angular/material/select';

import { CookieService } from 'ngx-cookie-service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@NgModule({
  declarations: [
    RolListComponent,
    RolFormComponent,
    RolDetailComponent,
  ],
  imports: [
    CommonModule,
    RolRoutingModule,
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
    MatSelectModule
  ],
  providers: [
    DatePipe,
    CookieService
    // LoggerService
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class RolModule { }
