import { Component, inject } from '@angular/core';
import { MatCard } from "@angular/material/card";
import { MatFormField, MatLabel, MatSuffix, MatError } from "@angular/material/form-field";
import { MatAnchor, MatButton } from "@angular/material/button";
import { MatIcon } from "@angular/material/icon";
import { MatInput } from '@angular/material/input';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { FormUtils } from '../../../utils/form-utils';
import { AuthService } from '../../services/authService.service';
import { MatSnackBar } from '@angular/material/snack-bar'

@Component({
  selector: 'app-login-page',
  imports: [MatCard, MatFormField, MatLabel, MatAnchor, MatIcon, MatSuffix, MatInput, MatButton, ReactiveFormsModule, MatError, RouterLink],
  templateUrl: './login-page.html',
  styleUrls: ['./login-page.scss']
})
export class LoginPage {

  //Inyectamos authService
  private authService = inject(AuthService);

  formBuilder = inject(FormBuilder);
  router = inject(Router);
  formUtils = FormUtils;
  snackBar = inject(MatSnackBar);

  form:FormGroup = this.formBuilder.group({
    email: ['', [Validators.required, Validators.pattern(this.formUtils.emailPattern)]],
    password: ['', [Validators.required, Validators.minLength(4)]]
  });

  //Método que realiza el submit
  onSubmit() {
    if(!this.form.valid){
      this.form.markAllAsTouched();
      return;
    }

    console.log(this.form.value);

    //utilizamos el servicio para hacer el login
    this.authService.login(this.form.value).subscribe({
      next: () => {
        //Mostramos mensaje y redirijimos a los 2,5 segundos
        this.snackBar.open("Credenciales correctas, Bienvenido", "Cerrar", {duration: 2500});
        this.router.navigate(['/dashboard']);
      },
      error: () => {
        //Mostramos mensaje de error
        this.snackBar.open("Credenciales incorrectas, inténtalo de nuevo", "Cerrar", {duration: 2500});
      }
    });

  }

  //Método para logout
  loggingOut(){
    if(this.authService.isLogged()){
      this.authService.logout(); //eliminamos token del localStorage si hay sesión iniciada
      this.snackBar.open("Sesión cerrada", "Cerrar", {duration:2000});

    }
    //Redirigimos a la vista Home
    this.router.navigate(["/home"]);

  }

}
