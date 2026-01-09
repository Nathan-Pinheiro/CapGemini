import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { UserService } from '../../services/user.service';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.css']  
})
export class ProfileComponent implements OnInit {
  user: any = {};
  editMode = false;

  constructor(
    private userService: UserService,
    private authService: AuthService
  ) {}
  
ngOnInit() {
  this.authService.getCurrentUser().subscribe({
    next: (userData) => {
      console.log('Données reçues:', userData);
      this.user = userData;
    },
    error: (err) => {
      console.error('Erreur:', err);
    }
  });
}

  save() {
    this.userService.updateUser(this.user.id, {
      username: this.user.username,
      mail: this.user.mail
    }).subscribe(() => {
      this.editMode = false;
      alert('Profil mis à jour');
    });
  }
}