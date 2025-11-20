import { Component, inject } from '@angular/core';
import FormComponent from "../../components/form.component/form.component";
import UserService from '../../services/userService.service';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { User } from '../../interfaces/user.interface';

@Component({
  selector: 'app-users-form',
  imports: [FormComponent],
  templateUrl: './usersForm.html',
})
export default class UsersForm {

  //Inyectamos servicio
  private userService = inject(UserService);
  private fb = inject(FormBuilder);
  private router = inject(Router);
  private route = inject(ActivatedRoute);


  user?:User
  isEdit = false;
  userId?:number;

  constructor() {
    const id = this.route.snapshot.paramMap.get("userId"); //recuperamos parámetro del path
    if(id) {
      this.isEdit = true;
      this.userId = parseInt(id);
      //Guardamos en parametro
      this.userService.getUserById(this.userId).subscribe({
        next: u => this.user = u,
        error: e => console.error("Error al cargar el usuario", e)
      });
    }
  }

  submitUser(user:User) {

    if(this.isEdit && this.userId){
      //UPDATE
      this.userService.updateUser(this.userId, user).subscribe({
        next: (userDB) => {
          console.log("Usuario actualizado: ", userDB);
          //Volvemos a la lista
          this.router.navigate(['./dashboard/users/list']);
        },
        error: e => console.error("Error al actualizar usuario: ", e)
      });

    }else{
      //INSERT
      this.userService.createUser(user).subscribe({
        next: (userDB) => {
          console.log("Usuario creado: ", userDB);
          this.router.navigate(['/dashboard/users/list']);
        },
        error: e => console.error("Error al insertar usuario: ", e)
      });

    }

  }


}
