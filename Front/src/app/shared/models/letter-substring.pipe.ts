import { Pipe, PipeTransform } from '@angular/core';
import { DomSanitizer } from '@angular/platform-browser';

@Pipe({
    name: 'letterSubstring',
})
export class letterSubstring implements PipeTransform {
    transform(value: any, ...args: unknown[]): unknown {
       
        if ( args[0] != undefined && args[1] != undefined  ) {
            return value.substring(args[0], args[1]) + '...';
        } else if ( args[0] != undefined ) {
            return value.substring(0, args[0]) + '...';
        } else {
            return value;
        }
    }
}
