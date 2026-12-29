import { Injectable, inject } from '@angular/core';
import { Observable, tap } from 'rxjs';
import { HttpClient } from '@angular/common/http';

import { AuthState, User } from './auth-state';

export interface LoginRequest {
  email: string;
  password: string;
}

@Injectable({
  providedIn: 'root',
})
export class Auth {

  private http = inject(HttpClient);
  private authState = inject(AuthState);

  private apiUrl = 'http://localhost:8080/api/auth';

login(credentials: LoginRequest): Observable<User> {
  return this.http.post<User>(
    `${this.apiUrl}/login`,
    credentials
  ).pipe(
    tap(user => this.authState.setUser(user))
  );
}

  logout(): Observable<void> {

    return this.http.post<void>(
      `${this.apiUrl}/logout`,
      {}
    ).pipe(
      tap(() => this.authState.clearUser())
    );
  }
}