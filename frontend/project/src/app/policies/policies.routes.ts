import { Route } from "@angular/router";
import { Policies } from "./policies";
import { PoliciesList } from "./pages/policiesList/policiesList";
import { PoliciesForm } from "./pages/policiesForm/policiesForm";
import { adminGuard } from "../auth/guards/adminGuard.guard";


export const policiesRoutes: Route[] = [

  {
    path: '',
    component: Policies,
    children: [
      //Tabla
      {
        path: 'list',
        component: PoliciesList
      },
      //Formulario
      {
        path: 'form',
        component: PoliciesForm,
        canActivate: [adminGuard] //Sólo rol ADMIN
      },
      //Formulario recibe el id de Policy
      {
        path: 'form/:policyNumber',
        component: PoliciesForm,
        canActivate: [adminGuard] //Sólo rol ADMIN
      },
      {
        path: '**',
        redirectTo: 'list'
      }
    ]
  }
]
