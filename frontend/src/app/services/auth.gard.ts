// src/app/guards/auth.guard.ts
import { Injectable } from '@angular/core';
import { CanActivate, Router, UrlTree } from '@angular/router';
import { Observable } from 'rxjs';
import { AuthService } from '../services/auth.service'; // Assurez-vous d'avoir ce service

@Injectable({
  providedIn: 'root'
})
export class AuthGuard implements CanActivate {

    constructor(
        private authService: AuthService, 
        private router: Router
    ) {}

    canActivate(): Observable<boolean | UrlTree> | Promise<boolean | UrlTree> | boolean | UrlTree {
        
        // 1. Appelle une méthode de votre service qui vérifie le token
        if (this.authService.isAuthenticated()) {
            return true; // Laisse l'utilisateur accéder à la route
        } else {
            // 2. Si le token est absent ou non valide, log l'action et redirige
            console.warn('Accès non autorisé : Token manquant ou invalide.');
            
            // Redirige vers la page d'accueil (ou de connexion)
            // Assurez-vous que '/' est la route de votre page de connexion/home
            return this.router.createUrlTree(['/']); 
        }
    }
}