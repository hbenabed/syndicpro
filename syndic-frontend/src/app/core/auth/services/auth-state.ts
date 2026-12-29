
import { Injectable, signal } from '@angular/core';

export interface User {
  id: number;
  email: string;
  firstName: string;
  lastName: string;
}

@Injectable({
  providedIn: 'root',
})
export class AuthState {

  private readonly currentUser = signal<User | null>(null);

  readonly user = this.currentUser.asReadonly();

  readonly isAuthenticated = () => this.currentUser() !== null;

  setUser(user: User): void {
    this.currentUser.set(user);
  }

  clearUser(): void {
    this.currentUser.set(null);
  }
}
