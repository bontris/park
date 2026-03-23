import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { UsuarioRoutingModule } from './usuario-routing.module';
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
import { UsuarioListaComponent } from './components/usuario-lista/usuario-lista.component';
import { UsuarioCrearEditarComponent } from './components/usuario-crear-editar/usuario-crear-editar.component';
import { UsuarioDetalleComponent } from './components/usuario-detalle/usuario-detalle.component';
import { MatSelectModule } from '@angular/material/select';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { CambiarPasswordComponent } from './components/cambiar-password/cambiar-password.component';
import { FilterComponent } from 'app/shared/lazydatamodel/filter/filter.component';
import { UsuarioListComponent } from './components/usuario-list/usuario-list.component';
import { UsuarioFormComponent } from './components/usuario-form/usuario-form.component';
import { UsuarioDetailComponent } from './components/usuario-detail/usuario-detail.component';
import {MatDatepickerModule} from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatMomentDateModule } from '@angular/material-moment-adapter';
import { PerfilusuarioDetailComponent } from './components/perfilusuario-detail/perfilusuario-detail.component';

import { CookieService } from 'ngx-cookie-service';
// import { LoggerService } from 'app/shared/services/logger.service';


@NgModule({
  declarations: [
    //Estos no van
    UsuarioListaComponent,
    UsuarioCrearEditarComponent,
    UsuarioDetalleComponent,
    //Hasta aquí
    //Nuevo
    UsuarioListComponent,
    UsuarioFormComponent,
    UsuarioDetailComponent,
    CambiarPasswordComponent,
    PerfilusuarioDetailComponent
  ],
  imports: [
    CommonModule,
    UsuarioRoutingModule,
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
    MatCheckboxModule,
    MatDatepickerModule,
    MatMomentDateModule
  ],
  exports: [
  
    MatFormFieldModule,
    MatInputModule,
 
  ],
  providers: [
    // LoggerService
    CookieService
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class UsuarioModule { }
