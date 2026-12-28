import { Component, inject } from '@angular/core';
import { AuthState } from '../../../../../core/auth/services/auth-state';
import { Auth } from '../../../../../core/auth/services/auth';
import { Router } from '@angular/router';

@Component({
  selector: 'app-success',
  standalone: true,
  templateUrl: './success.html',
  styleUrl: './success.css',
})
export class Success {

  private authState = inject(AuthState);
  private auth = inject(Auth);
  private router = inject(Router);

  user = this.authState.user;

  logout(): void {
    this.auth.logout();
    this.router.navigate(['/auth/login']);
  }
}