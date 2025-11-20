import { Component, inject, input, OnChanges, output, SimpleChanges } from '@angular/core';
import { MatCard, MatCardTitle } from "@angular/material/card";
import { MatFormField, MatLabel } from "@angular/material/form-field";
import { MatInput } from "@angular/material/input";
import { MatIcon } from "@angular/material/icon";
import { RouterLink } from "@angular/router";
import { MatSelectModule } from '@angular/material/select'
import { MatOptionModule } from '@angular/material/core';
import { MatButtonModule } from '@angular/material/button';
import { FormUtils } from '../../../utils/form-utils';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Policy } from '../../interfaces/policy.interface';

@Component({
  selector: 'app-policies-form-component',
  imports: [MatCard, MatCardTitle, MatFormField, MatLabel, MatInput, MatIcon, MatSelectModule, MatOptionModule, MatButtonModule, RouterLink, ReactiveFormsModule],
  templateUrl: './form.component.html',
  styleUrls: ['./form.component.scss'],
})
export default class FormPoliciesComponent implements OnChanges{

  //Valores recibidos desde policiesForm
  policy = input<Policy | null>();
  isEdit = input<boolean>(false);

  //Valor a enviar a policiesForm
  submitForm = output<Policy>();

  //Completa el formulario con el valor de policy recibido
  ngOnChanges(changes: SimpleChanges): void {
    if(changes['policy']?.currentValue){
      const policyValue = changes['policy']?.currentValue;
      this.form.patchValue(policyValue);
    }
  }

  //Validaciones y mensajes personalizados
  formUtils = FormUtils;

  formBuilder = inject(FormBuilder);

  //Propidad que almacena el formulario
  form:FormGroup = this.formBuilder.group({
    policyType: ['', [Validators.required, Validators.minLength(3)]],
    premium:[1, [Validators.required, Validators.min(1)]],
    userId: [0, [Validators.required, Validators.min(0)]]
  });


  //Método que envia los datos validados
  onSubmit() {
    if(!this.form.valid){
      this.form.markAllAsTouched();
      return;
    }

    //Emitimos valor del formulario
    this.submitForm.emit(this.form.value);


  }



}
