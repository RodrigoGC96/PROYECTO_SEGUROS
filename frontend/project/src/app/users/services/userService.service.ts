import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { inject } from '@angular/core';
import { environment } from '../../../environments/environment';
import { Observable } from 'rxjs';
import { User } from '../interfaces/user.interface';

@Injectable({
  providedIn: 'root'
})
export default class UserService {

  //Inyectamos objeto HttpClient
  private http = inject(HttpClient);

  //Almacenamos la URL proveniente del environment
  private URL = environment.API_REST_URL + '/users';

  //Obtenemos los usuarios
  getUsers():Observable<User[]> {
    return this.http.get<User[]>(this.URL);
  }

  //Obtenemos usuario por ID
  getUserById(id:number): Observable<User> {
    return this.http.get<User>(`${this.URL}/${id}`);
  }

  //Crear nuevo usuario
  createUser(user: User): Observable<User> {
    return this.http.post<User>(this.URL, user);
  }

  //Actualizar un usuario
  updateUser(id:number, user:User): Observable<User> {
    return this.http.put<User>(`${this.URL}/${id}`, user);
  }

  //Eliminar un usuario
  deleteUser(id:number): Observable<void> {
    return this.http.delete<void>(`${this.URL}/${id}`);
  }

}
