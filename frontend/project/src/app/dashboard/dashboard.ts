import { Component, inject } from '@angular/core';
import { MatSidenavModule } from '@angular/material/sidenav';
import { RouterLinkActive, RouterLink, RouterOutlet, Router } from "@angular/router";
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatListModule } from '@angular/material/list';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { RouterModule } from '@angular/router';
import { AuthService } from '../auth/services/authService.service';

@Component({
  selector: 'app-dashboard',
  imports: [
    RouterLinkActive,
    RouterLink,
    RouterOutlet,
    MatSidenavModule,
    MatToolbarModule,
    MatListModule,
    MatIconModule,
    MatButtonModule,
    RouterModule
],
  templateUrl: './dashboard.html',
  styleUrls: ['./dashboard.scss']
})
export default class Dashboard {

  //Inyectamos servicio de autenticación
  private authService = inject(AuthService);
  private router = inject(Router);

  //Función para el logout
  logout() {
    this.authService.logout(); //Eliminamos el token del localStorage
    this.router.navigate(['/home']); //redirigidmos al home
  }

 }
