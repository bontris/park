import { Pipe, PipeTransform } from '@angular/core';
import { DomSanitizer } from '@angular/platform-browser';

@Pipe({
    name: 'safeUrl',
})
export class safeUrl implements PipeTransform {
    constructor(private domSanitizer: DomSanitizer) {}
    transform(value: any, ...args: unknown[]): unknown {
        return this.domSanitizer.bypassSecurityTrustResourceUrl(value);
    }
}
