import { Routes } from '@angular/router';
import { AUTH_ROUTES } from './features/auth/auth.routes';
import { authGuard } from './core/auth/guards/auth-guard';

export const routes: Routes = [

  {
    path: '',
    redirectTo: 'auth/login',
    pathMatch: 'full'
  },

  {
    path: 'auth',
    children: AUTH_ROUTES
  },

  {
    path: 'success',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/auth/pages/success/success/success')
        .then(m => m.Success)
  },

  {
    path: '**',
    redirectTo: 'auth/login'
  }

];