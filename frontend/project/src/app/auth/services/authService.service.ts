import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { environment } from '../../../environments/environment';
import { catchError, Observable, tap, throwError } from 'rxjs';
//Libreria jwt-decode (decodifica el JWT recibido del backend)
import { jwtDecode } from 'jwt-decode';

@Injectable({providedIn: 'root'})
export class AuthService {

  private http = inject(HttpClient);
  private URL = environment.API_AUTH + "/login";

  //Método que envia las credenciales y recibe JWT si son correctas
  login(credenciales:string):Observable<string> {
    return this.http.post(this.URL, credenciales, {responseType: "text"}).pipe(
      //Almacenamos el token en el localStorage
      tap( (token) => localStorage.setItem("token", token)),
      catchError( (e) => throwError(() => e))
    );
  }

  //Método que realiza el logout
  logout():void {
    //Eliminamos token del localStorage
    localStorage.removeItem("token");
  }

  //Método que evalúa si el usuario está logueado
  isLogged(): boolean {
    return (localStorage.getItem("token")) ? true : false;
  }

  //Método para obtener el token
  getToken():string {
    return localStorage.getItem("token") ?? ""
  }

  //Método para obtener el payload completo del token
  getDecodedToken(): any {
    const token = this.getToken();
    if(!token) return null;

    try{

      return jwtDecode(token);

    }catch(error) {
      console.log("Token inválido: ", error);
      return null;
    }

  }

  //Método para obtener el rol
  getRole(): string | null {
    const tokenDecoded = this.getDecodedToken();
    return tokenDecoded?.role ?? null;
  }

  //Métodos para averiguar si es admin o user
  isAdmin(): boolean {
    return this.getRole() === "ADMIN";
  }

  isUser(): boolean {
    return this.getRole() === "USER";
  }


}
