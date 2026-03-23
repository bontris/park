import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { InspeccionRoutingModule } from './inspeccion-routing.module';
import { SharedModule } from 'app/shared/shared.module';

import {MatStepperModule} from '@angular/material/stepper';
import { InspeccionWizardComponent } from './components/inspeccion-wizard/inspeccion-wizard.component';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatSelectModule } from '@angular/material/select';
import { MatProgressBarModule } from '@angular/material/progress-bar';


@NgModule({
  declarations: [
    InspeccionWizardComponent,
  ],
  imports: [
    CommonModule,
    InspeccionRoutingModule,
    SharedModule,

    MatStepperModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatSelectModule,

    MatProgressBarModule,

    // MatIconModule,
    // MatFormFieldModule,
    // MatInputModule,
    // MatExpansionModule,
    // MatProgressSpinnerModule,
    // MatTooltipModule,
    // MatSelectModule,
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class InspeccionModule { }
