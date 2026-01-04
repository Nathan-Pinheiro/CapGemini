import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, HttpClientModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  loginForm: FormGroup;
  private loginUrl = 'http://localhost:8081/api/auth/login';

  successMessage = '';
  errorMessage = '';


  constructor(private fb: FormBuilder, private http: HttpClient) {
    this.loginForm = this.fb.group({
      mail: [''],
      password: ['']
    });
  }

  onSubmit(): void {
    console.log('SUBMIT déclenché ✅')
    this.successMessage = '';
    this.errorMessage = '';

    const payload = this.loginForm.value;

    this.http.post(this.loginUrl, payload).subscribe({
      next: () => {
        this.successMessage = 'Connexion réussie ';
      },
      error: () => {
        this.errorMessage = 'Identifiants incorrects ';
      }
    });
}

}
