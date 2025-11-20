import { Route } from '@angular/router';
import Users from './users';
import UsersList from './pages/usersList/usersList';
import UsersForm from './pages/usersForm/usersForm';
import { adminGuard } from '../auth/guards/adminGuard.guard';


export const usersRoutes: Route[] = [
  {
    path: '',
    component: Users,
    children: [
      //Vista de la tabla
      {
        path: 'list',
        component: UsersList
      },
      //Vista del formulario
      {
        path: 'form',
        component: UsersForm,
        canActivate: [adminGuard] //Sólo rol ADMIN
      },
      //Ruta para actualizar usuario en el form
      {
        path:'form/:userId',
        component: UsersForm,
        canActivate: [adminGuard] //Sólo rol ADMIN
      },
      /* {
        path: 'form/:userId',
        loadComponent: () => import("./components/form.component/form.component")
      }, */
      //Por defecto
      {
        path: '**',
        redirectTo: 'list'
      }
    ]
  }
];

export default usersRoutes;
