import {
    CUSTOM_ELEMENTS_SCHEMA,
    NgModule,
} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import {
    RecaptchaSettings,
    RECAPTCHA_SETTINGS,
} from 'ng-recaptcha';

import { environment } from '../../environments/environment';
import { RecaptchaComponent } from './recaptcha/recaptcha.component';

/** IMPORTS FOR FILTER BASE */
import { FilterbaseComponent } from './lazydatamodel/filterbase/filterbase.component';
import { FilterinputComponent } from './lazydatamodel/filterinput/filterinput.component';
import { FiltercalendarComponent } from './lazydatamodel/filtercalendar/filtercalendar.component';
import { FiltersimpleselectComponent } from './lazydatamodel/filtersimpleselect/filtersimpleselect.component';
import { FiltermultiselectComponent } from './lazydatamodel/filtermultiselect/filtermultiselect.component';
import { MatInputModule } from '@angular/material/input';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatSelectModule } from '@angular/material/select';
import {
    TranslocoConfig,
    TranslocoModule,
    TRANSLOCO_CONFIG,
} from '@ngneat/transloco';
import { httpLoader } from 'app/http-loader';
import { MatIconModule } from '@angular/material/icon';
import { FilterComponent } from './lazydatamodel/filter/filter.component';
import { MatTooltipModule } from '@angular/material/tooltip';
import { EnumsPipePipe } from './models/enums-pipe.pipe';
import { SignatureComponent } from './signature/signature.component';
import { WebcamSnapshotComponent } from './webcam-snapshot/webcam-snapshot.component';
import { safeUrl } from './models/sanitize-url.pipe';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatMomentDateModule } from '@angular/material-moment-adapter';
import { letterSubstring } from './models/letter-substring.pipe';
// import SignaturePad from 'signature_pad';
import { MatSelectFilterModule } from 'mat-select-filter';
import { CountdowntimerComponent } from './countdown/countdowntimer/countdowntimer.component';

@NgModule({
    declarations: [
        /** Componentes reutilizables */
        RecaptchaComponent,
        SignatureComponent,
        WebcamSnapshotComponent,

        /** FILTROS DINAMICOS BASE */
        FilterComponent,
        FilterbaseComponent,
        FilterinputComponent,
        FiltercalendarComponent,
        FiltersimpleselectComponent,
        FiltermultiselectComponent,

        /** Pipes */
        EnumsPipePipe,
        safeUrl,
        letterSubstring,
        CountdowntimerComponent,
    ],
    imports: [
        CommonModule,
        FormsModule,
        ReactiveFormsModule,
        // RecaptchaModule,
        // RecaptchaFormsModule,

        MatFormFieldModule,
        MatInputModule,
        MatSelectModule,
        MatIconModule,
        MatTooltipModule,
        MatDatepickerModule,
        MatMomentDateModule,
        TranslocoModule,
        MatSelectFilterModule

        
    ],
    exports: [
        CommonModule,
        FormsModule,
        ReactiveFormsModule,

        /** Módulo de Internacionalización */
        TranslocoModule,

        /** FILTROS DINAMICOS BASE */
        FilterComponent,
        FilterbaseComponent,
        FilterinputComponent,
        FiltercalendarComponent,
        FiltersimpleselectComponent,
        FiltermultiselectComponent,

        /** Firma y webcam */
        SignatureComponent,
        WebcamSnapshotComponent,
        
        
        /** Pipes */
        EnumsPipePipe,
        safeUrl,
        letterSubstring,

        CountdowntimerComponent
        // RecaptchaComponent
    ],
    providers: [
        /** Recaptcha */
        {
            provide: RECAPTCHA_SETTINGS,
            useValue: {
                siteKey: environment.recaptcha.siteKey,
            } as RecaptchaSettings,
        },

        /** Internacionalización */
        httpLoader,
        {
            provide: TRANSLOCO_CONFIG,
            useValue: {
                availableLangs: ['es'],
                reRenderOnLangChange: true,
                fallbackLang: 'es',
                defaultLang: 'es',
            } as TranslocoConfig,
        },
    ],
    schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class SharedModule {}
