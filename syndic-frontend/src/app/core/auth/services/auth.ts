
import { Injectable, inject } from '@angular/core';
import { Observable, of, throwError } from 'rxjs';
import { delay, tap } from 'rxjs/operators';

import { AuthState, User } from './auth-state';

export interface LoginRequest {
  email: string;
  password: string;
}

@Injectable({
  providedIn: 'root',
})
export class Auth {

  private authState = inject(AuthState);

  // Temporary mock authentication
  login(credentials: LoginRequest): Observable<User> {

    const mockUser: User = {
      id: 1,
      email: 'admin@example.com',
      firstName: 'Admin',
      lastName: 'User',
    };

    if (
      credentials.email !== 'admin@example.com' ||
      credentials.password !== 'password123'
    ) {
      return throwError(() => new Error('Invalid email or password'));
    }

    return of(mockUser).pipe(
      delay(1000),
      tap(user => this.authState.setUser(user))
    );
  }

  logout(): void {
    this.authState.clearUser();
  }
}
