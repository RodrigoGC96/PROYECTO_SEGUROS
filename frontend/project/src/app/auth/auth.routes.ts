import { Route } from "@angular/router";
import { LoginPage } from "./pages/login-page/login-page";


export const authRoutes: Route[] = [

  {
    path: '',
    children: [
      //Login
      {
        path: 'login',
        component:LoginPage
      },
      {
        path: '**',
        redirectTo: 'login'
      }
    ]
  }
]
