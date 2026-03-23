import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
    name: 'enumsPipe',
})
export class EnumsPipePipe implements PipeTransform {
    transform(value: any, ...args: unknown[]): unknown {
        let keys = [];
        if (args.length > 0) {
            //Busca en arg el valor que se desea obtener
            if (args[0] == undefined) {
                return '';
            }
            args.filter((arg) => {
                if (arg[value] == undefined) {
                    return '';
                }
                keys.push(arg[value]);
            });
            return keys;
        }

        for (var enumMember in value) {
            keys.push({ key: enumMember, value: value[enumMember] });
            console.log(value[enumMember]);
        }

        return keys;
    }
}
