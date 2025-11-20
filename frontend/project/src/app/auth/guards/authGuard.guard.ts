import { inject } from "@angular/core";
import { ActivatedRouteSnapshot, CanActivateFn, Router, RouterStateSnapshot } from "@angular/router";
import { AuthService } from "../services/authService.service";


export const authGuard: CanActivateFn = (route: ActivatedRouteSnapshot, state: RouterStateSnapshot) => {

  const authService = inject(AuthService);
  const router = inject(Router);

  if(authService.isLogged()){
    //Si se encuentra logueado (tiene token) devovlemos true
    return true;
  }

  //Si no está logueado, redirigimos a /auth/login
  router.navigate(["/auth/login"]);

  return false;

}
