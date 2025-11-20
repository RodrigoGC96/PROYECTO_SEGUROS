import { Route } from '@angular/router';
import Home from './shared/components/home/home';
import Dashboard from './dashboard/dashboard';
import { authGuard } from './auth/guards/authGuard.guard';


export const appRoutes: Route[] = [
  //La vista Home será la principal
  {
    path: 'home',
    component: Home
  },
  {
    path: 'auth',
    loadChildren: () => import('./auth/auth.routes').then(m => m.authRoutes)
  },
  //Vista del Dashboard
  {
    path: 'dashboard',
    component: Dashboard,
    canActivate: [authGuard], //activa el guard cuando quiero acceder a /dashboard o a cualquiera de sus rutas hijas (users y policies)
    children: [
      //Carga la vista users y sus paths hijos
      {path: 'users',
        loadChildren: () => import("./users/users.routes").then(m => m.usersRoutes)
      },
      //carga la vista policies y sus paths hijos
      {
        path: 'policies',
        loadChildren: () => import('./policies/policies.routes').then(m => m.policiesRoutes)
      }
    ]

  },
  //Por defecto redigirimos al Home
  {
    path: '**',
    redirectTo: 'home'
  }
];
