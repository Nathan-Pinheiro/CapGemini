import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { UserService } from '../../services/user.service';
import { AuthService } from '../../services/auth.service';
import { User } from '../../models/user.model';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.css']  
})
export class ProfileComponent implements OnInit {
  user: User = {
    username: '',
    firstName: '',
    surName: '',
    mail: ''
  };
  editMode = false;

  constructor(
    private userService: UserService,
    private authService: AuthService
  ) {}
  
  ngOnInit() {
    this.authService.getCurrentUser().subscribe({
      next: (userData) => {
        console.log('Données reçues:', userData);
        if (userData) {
            this.user = { ...userData };
        }
      },
      error: (err) => {
        console.error('Erreur:', err);
      }
    });
  }

  save() {
    if (!this.user.id) return;
    
    this.userService.updateUser(this.user.id, {
      username: this.user.username,
      mail: this.user.mail,
      firstName: this.user.firstName,
      surName: this.user.surName
    }).subscribe(() => {
      this.editMode = false;
      alert('Profil mis à jour');
    });
  }
}