import { Injectable } from '@angular/core';
import { Observable, of } from 'rxjs';
import { User } from '../models/user.model';

@Injectable({
  providedIn: 'root'
})
export class UserService {
  getCurrentUser(): Observable<User | null> {
    // pour l'instant tu peux simuler :
    return of(null);
  }
}
