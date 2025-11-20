import { HttpHandlerFn, HttpRequest } from "@angular/common/http";
import { inject } from "@angular/core";
import { AuthService } from "../services/authService.service";

/**
 * Intercepta las peticiones HTTP para incluir la cabecera Authorization con el token extraido del AuthService.
 * Esta función es llamada desde el archivo app.config.ts, dentro de providers -> provideHttpClient
 * @param req
 * @param next
 * @returns
 */
export function loggingInterceptor(req: HttpRequest<unknown>, next: HttpHandlerFn) {

  //No poner token en auth/login
  if(req.url.includes("/auth/login")){
    return next(req);
  }

  //Inyectamos servicio
  const authService = inject(AuthService);
  const token = authService.getToken();

  if(token) {
    const newReq = req.clone({
      setHeaders: { Authorization: `Bearer ${token}`}
    });

    return next(newReq);

  }

  //Siempre hay que devolver next(req) si no hay token
  return next(req);



}
