import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap, BehaviorSubject } from 'rxjs';

export interface LoginRequest {
  mail: string;
  password: string;
}

export interface RegisterRequest {
  firstName: string;
  surName: string;
  username: string;
  mail: string;
  password: string;
}

export interface LoginResponse {
  token: string;
  type: string;
  id: number | null;
  username: string | null;
  email: string | null;
}

import { User } from '../models/user.model';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = 'http://localhost:8081/api/auth';
  
  private currentUserSubject = new BehaviorSubject<string | null>(null);
  public currentUser$ = this.currentUserSubject.asObservable();

  constructor(private http: HttpClient) {
    if (this.isAuthenticated()) {
      this.getCurrentUser().subscribe({
        next: (user: any) => {
          // If the API returns a User object, we might want to store username or just keep it as is.
          // The previous code expected string or object? 
          // Previous code: this.currentUserSubject.next(user)
          // ProfileComponent expects full user object.
          if (user && user.username) {
             this.currentUserSubject.next(user.username);
          }
        },
        error: () => this.logout()
      });
    }
  }


  login(credentials: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.apiUrl}/login`, credentials).pipe(
      tap(response => {
        if (response.token) {
          localStorage.setItem('authToken', response.token);
          if (response.username) {
            this.currentUserSubject.next(response.username);
          }
        }
      })
    );
  }

  register(data: RegisterRequest): Observable<any> {
    return this.http.post(`${this.apiUrl}/register`, data, { responseType: 'text' });
  }

  getCurrentUser(): Observable<User> {
    return this.http.get<User>(`${this.apiUrl}/me`);
  }

  logout(): void {
    localStorage.removeItem('authToken');
    this.currentUserSubject.next(null);
  }

  getToken(): string | null {
    return localStorage.getItem('authToken');
  }

  isAuthenticated(): boolean {
    const token = localStorage.getItem('authToken'); 
    return !!token;
  }
}