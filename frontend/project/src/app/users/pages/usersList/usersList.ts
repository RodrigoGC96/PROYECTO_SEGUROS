import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatTooltipModule } from '@angular/material/tooltip';
import { User } from '../../interfaces/user.interface';
import UserService from '../../services/userService.service';
import { AuthService } from '../../../auth/services/authService.service';

@Component({
  selector: 'app-users-list',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink,
    MatCardModule,
    MatTableModule,
    MatButtonModule,
    MatIconModule,
    MatTooltipModule],
  templateUrl: './usersList.html',
  styleUrls: ['./usersList.scss']
})
export default class UsersList {

  //Inyectamos el service
  private userService = inject(UserService);
  //Inyectamos objeto router para utilizar en el update
  private router = inject(Router);
  //Inyectamos el service de autenticación
  authService = inject(AuthService);

  constructor(){
    this.loadUsers();
  }

  //Datos de prueba. Array del tipo de la interfaz User (coincide con datos devueltos por el API)
  /* users: User[] = [
    {
      user_id: 1,
      first_name: "Rodrigo",
      last_name: "García Carreño",
      email: "rgcarreno@minsait.com",
      created_at: '2025-10-25 10:00:00',
      last_access: '2025-10-25 10:00:00'
    },
    {
      user_id: 2,
      first_name: "Raúl",
      last_name: "Tébar Molina",
      email: "rtebar@minsait.com",
      created_at: '2025-10-21 10:00:00',
      last_access: '2025-10-25 10:00:00'
    },
    {
      user_id: 3,
      first_name: "Ana",
      last_name: "López Mota",
      email: "analm@gmail.com",
      created_at: '2025-10-28 10:00:00',
      last_access: null,
    }
  ]; */

  users: User[] = [];

  loadUsers() {
    this.userService.getUsers().subscribe({
      next: (data) => (this.users = data),
      error: (e) => console.error("Error al obtener los usuarios de la Base de Datos", e)
    });
  }

  //Función editar
  editUser(user: User) {
    if(!user.userId) return;
    //Nos desplazamos a la ruta /dashboard/users/form/:userId
    this.router.navigate(["/dashboard/users/form", user.userId]);
  }

  deleteUser(user: User){
    if(!user.userId) return;

    console.log("Usuario a eliminar: ", user);

    if(!confirm(`¿Quieres eliminar al usuario "${user.firstName} ${user.lastName}" ?`)) return;

    this.userService.deleteUser(user.userId).subscribe({
      next: () => {
        console.log("Usuario eliminado correctamente: ", user);
        //Utilizamos método filter para actualizar los usuarios del array
        this.users = this.users.filter( u => u.userId !== user.userId);
      },
      error: (e) => {
        console.error("Error al eliminar al usuario", e);
        alert("No se ha podido eliminar al usuario");
      }
    });
  }

}
