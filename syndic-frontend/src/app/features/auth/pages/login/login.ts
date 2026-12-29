
import { Component, inject, ChangeDetectorRef } from '@angular/core';
import {
  FormBuilder,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';

import { Router } from '@angular/router';
import { Auth } from '../../../../core/auth/services/auth';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {

  private dr = inject(ChangeDetectorRef);
  private fb = inject(FormBuilder);
  private auth = inject(Auth);
  private router = inject(Router);

  isLoading = false;
  errorMessage = '';

  loginForm = this.fb.group({
    email: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required , Validators.minLength(8)]],
  });

onSubmit(): void {
  this.errorMessage = '';

  if (this.loginForm.invalid) {
    this.loginForm.markAllAsTouched();
    return;
  }

  this.isLoading = true;

  const credentials = this.loginForm.getRawValue();

  this.auth.login({
    email: credentials.email!,
    password: credentials.password!,
  }).subscribe({
    next: (user) => {
      console.log('LOGIN SUCCESS:', user);

      this.isLoading = false;
      this.router.navigate(['/success']);
    },

    error: (error) => {
      this.isLoading = false;
      console.log('LOGIN ERROR:',this.isLoading , error.status, error );

      this.errorMessage =
        error.status == 401
          ? 'Identifiants incorrects.'
          : 'Une erreur est survenue.';
      this.dr.detectChanges() ;
    },

    complete: () => {
      console.log('LOGIN REQUEST COMPLETED');
    }
  });
}
}
