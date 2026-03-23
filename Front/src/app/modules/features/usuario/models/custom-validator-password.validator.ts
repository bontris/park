import { AbstractControl, FormGroup, ValidationErrors, ValidatorFn } from "@angular/forms";



export const validarPassword: ValidatorFn = (control: FormGroup): ValidationErrors | null => {
    const password = control.get('password');
    const confirmarPassword = control.get('confirmPassword');
    return password.value === confirmarPassword.value ? null : { 'noSonIguales': true };
  };


  export function patternValidator(regex: RegExp, error: ValidationErrors): ValidatorFn  {
    return (control: AbstractControl): { [key: string]: any } => {
      if (!control.value) {
        // Si esta vacio el control del formulario se retorna null
        return null;
      }
      // Prueba el valor del control contra la expresión regular suministrada
      const valid = regex.test(control.value);
  
      // si true, no devuelve ningún error (sin error), de lo contrario, devuelve el error pasado en el segundo parámetro
      return valid ? null : error;
    };
  }
  
