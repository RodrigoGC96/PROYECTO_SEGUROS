import { FormGroup, ValidationErrors } from "@angular/forms";


export class FormUtils {

  //Expresion regular para el email
  static emailPattern = '^[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,}$';



  static isInvalidField(form:FormGroup, fieldName: string): boolean | null {
    //Mostramos solo cuando el formulario ha sido tocado
    return (
      !!form.controls[fieldName].errors && form.controls[fieldName].touched
    );
  }

  static getFieldError(form:FormGroup, fieldName: string): string | null {
    if(!form.controls[fieldName]) return null;
    const errors = form.controls[fieldName].errors ?? {}

    return FormUtils.getTextError(errors);

  }

  static getTextError(errors: ValidationErrors) {

    for(const key of Object.keys(errors)) {
      switch(key){
        case "required":
          return "Este campo es requerido";
        case "minlength":
          return `Mínimo de ${errors['minlength'].requiredLength} caracteres`;
        case "min":
          return `Valor mínimo de ${errors['min'].min}`;
        case "email":
          return `El coreo introducido no es válido`;
        case "pattern":
          if(errors['pattern'].requiredPattern === FormUtils.emailPattern) {
            return "El correo electrónico no tiene un formato válido";
          }
          return "Error de patrón contra expresión regular";
      }
    }
    return null;

  }


}
