import { Component, /* inject */ } from '@angular/core';
import { RouterModule } from '@angular/router';
/* import { NxWelcome } from './nx-welcome'; */
import { MatToolbarModule } from '@angular/material/toolbar'
import { MatButtonModule } from '@angular/material/button'
/* import { AuthService } from './auth/services/authService.service'; */


@Component({
  //imports: [NxWelcome, RouterModule],
  imports: [RouterModule, MatToolbarModule, MatButtonModule],
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrl: './app.scss',
})
export class App {
  protected title = 'project';

/*   authService = inject(AuthService);
  constructor() {
    (window as any).authService = this.authService;
  } */

}
