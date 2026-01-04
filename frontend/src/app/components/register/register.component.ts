import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, HttpClientModule],
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css'],
})
export class RegisterComponent {
  registerForm: FormGroup;
  private registerUrl = 'http://localhost:8081/api/auth/register';

  successMessage = '';
  errorMessage = '';

  constructor(private fb: FormBuilder, private http: HttpClient) {
    this.registerForm = this.fb.group({
      mail: [''],
      password: [''],
    });
  }

  onSubmit(): void {
    console.log('SUBMIT ✅', this.registerForm.value);

    this.successMessage = '';
    this.errorMessage = '';

    this.http.post(this.registerUrl, this.registerForm.value).subscribe({
      next: () => (this.successMessage = 'Inscription réussie ✅'),
      error: (err) => {
        console.error('REGISTER ERROR ❌', err);
        this.errorMessage = "Erreur d'inscription ❌";
      },
    });
  }
}
