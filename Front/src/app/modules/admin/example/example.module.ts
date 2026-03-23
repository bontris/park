import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { MatExpansionModule } from '@angular/material/expansion';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatTooltipModule } from '@angular/material/tooltip';
import { Route, RouterModule } from '@angular/router';
import { ExampleComponent } from 'app/modules/admin/example/example.component';
import { RecaptchaComponent } from 'app/shared/recaptcha/recaptcha.component';
import { SharedModule } from 'app/shared/shared.module';

import { RecaptchaFormsModule, RecaptchaModule, RecaptchaSettings, RECAPTCHA_SETTINGS } from 'ng-recaptcha';
import { Example1Component } from '../example1/example1.component';

const exampleRoutes: Route[] = [
    {
        path     : '',
        component: ExampleComponent

    },
    {
        path     : 'add',
        // canActivate: [RolesGuardGuard],
        component: Example1Component
    }
];

@NgModule({
    declarations: [
        ExampleComponent,
        Example1Component
    ],
    imports     : [
        RouterModule.forChild(exampleRoutes),
        FormsModule,
        SharedModule,
        RecaptchaModule,
        
    MatFormFieldModule,
    MatInputModule,
    MatExpansionModule,
    MatProgressSpinnerModule,
    MatTooltipModule,


    ]
})
export class ExampleModule
{
}
