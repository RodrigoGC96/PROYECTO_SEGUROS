import { CommonModule } from '@angular/common';
import { Component, inject, input, OnChanges, output, SimpleChanges } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { RouterLink } from "@angular/router";
import { User } from '../../interfaces/user.interface';
import { FormUtils } from '../../../utils/form-utils';

@Component({
  selector: 'app-form-component',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatCardModule,
    MatIconModule,
    RouterLink
],
  templateUrl: './form.component.html',
  styleUrls: ['./form.component.scss']
})
export default class FormComponent implements OnChanges{

  //Valores recibidos desde usersForm
  user = input<User | null>();
  isEdit = input<boolean>(false);
  //Valor a enviar a usersForm
  submitForm = output<User>();

  //Completa el formulario con el valor del user recibido
  ngOnChanges(changes:SimpleChanges){
    if(changes['user']?.currentValue){
      const userValue = changes['user']?.currentValue;
      this.form.patchValue(userValue);
    }
  }

  //Validaciones y mensajes personalizados
  formUtils = FormUtils;

  formBuilder = inject(FormBuilder);

  //Propiedad que almacena el formulario
  form: FormGroup = this.formBuilder.group({
    firstName: ['', Validators.required],
    lastName: ['', Validators.required],
    email: ['', [Validators.required, Validators.pattern(this.formUtils.emailPattern)]],
    userPassword: ['', Validators.required]
  });


  //Método que realizará envio
  onSubmit() {
    if(!this.form.valid){
      this.form.markAllAsTouched();
      return;
    }

    this.submitForm.emit(this.form.value); //Emitimos valor del formulario (User)

  }

}
