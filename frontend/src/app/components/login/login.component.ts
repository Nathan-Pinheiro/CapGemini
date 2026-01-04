import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  loginForm: FormGroup;

  successMessage = '';
  errorMessage = '';

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.loginForm = this.fb.group({
      mail: [''],
      password: ['']
    });
  }

  onSubmit(): void {

    this.successMessage = '';
    this.errorMessage = '';

    const payload = this.loginForm.value;

    this.authService.login(payload).subscribe({
      next: (response) => {
        this.successMessage = 'Connexion réussie ';
        this.router.navigate(['/home']);
      },
      error: (error) => {
        console.error('Erreur de connexion:', error);
        this.errorMessage = 'Identifiants incorrects ';
      }
    });
}

}
