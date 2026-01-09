import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css'],
})
export class RegisterComponent {
  registerForm: FormGroup;
  successMessage = '';
  errorMessage = '';

  constructor(
    private fb: FormBuilder, 
    private authService: AuthService,
    private router: Router
  ) {
    this.registerForm = this.fb.group({
      firstName: ['', [Validators.required, Validators.minLength(3)]],
      surName: ['', [Validators.required, Validators.minLength(3)]],
      username: ['', [Validators.required, Validators.minLength(3)]],
      mail: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]],
    });
  }

  onSubmit(): void {
    if (this.registerForm.invalid) 
    {
      const fieldLabels: { [key: string]: string } = {
        firstName: 'Prénom',
        surName: 'Nom',
        username: "Nom d'utilisateur",
        mail: 'Email',
        password: 'Mot de passe'
      };

      const invalidFields = Object.keys(this.registerForm.controls)
        .filter(key => this.registerForm.controls[key].invalid)
        .map(key => fieldLabels[key] || key);

      this.errorMessage = `Veuillez corriger les champs suivants : ${invalidFields.join(', ')}`;
      return;
    }

    this.successMessage = '';
    this.errorMessage = '';

    this.authService.register(this.registerForm.value).subscribe({
      next: () => {
        this.successMessage = 'Inscription réussie ! Redirection vers la connexion...';
        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 2000);
      },
      error: (err) => {
        console.error('Erreur inscription:', err);
        if (err.status === 0) this.errorMessage = "Impossible de contacter le serveur. Vérifiez qu'il est bien démarré.";
        else if (typeof err.error === 'string') this.errorMessage = err.error;
        else if (err.error && err.error.message) this.errorMessage = err.error.message;
        else this.errorMessage = "Erreur lors de l'inscription. Vérifiez vos informations.";
      },
    });
  }
}
