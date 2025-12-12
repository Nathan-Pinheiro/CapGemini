import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { BoxService } from '../../../services/box.service';
import { ReservationService } from '../../../services/reservation.service';
import { HttpClient } from '@angular/common/http';
import { Box } from '../../../models/box.model';

interface User {
  id: number;
  name?: string;
  username?: string;
}

@Component({
  selector: 'app-add-reservation',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './add-reservation.component.html',
  styleUrl: './add-reservation.component.css'
})
export class AddReservationComponent implements OnInit {
  boxes: Box[] = [];
  users: User[] = [];

  reservation: { idBox?: number | null; idUser?: number | null; quantity: number } = {
    idBox: null,
    idUser: null,
    quantity: 1
  };

  loading = false;
  error = '';

  constructor(
    private boxService: BoxService,
    private reservationService: ReservationService,
    private http: HttpClient,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadBoxes();
    this.loadUsers();
  }

  loadBoxes(): void {
    this.boxService.getAllBoxes().subscribe({
      next: (data) => (this.boxes = data),
      error: (err) => console.error('Failed to load boxes', err)
    });
  }

  loadUsers(): void {
    // Try to load users from a typical endpoint. Adjust if your API differs.
    this.http.get<User[]>('http://localhost:8081/user').subscribe({
      next: (data) => (this.users = data),
      error: (err) => console.error('Failed to load users', err)
    });
  }

  onSubmit(): void {
    if (!this.reservation.idBox || !this.reservation.idUser || this.reservation.quantity <= 0) {
      this.error = 'Please select a box, a user and a valid quantity.';
      return;
    }

    this.loading = true;
    this.error = '';

    const payload = {
      idBox: this.reservation.idBox,
      idUser: this.reservation.idUser,
      quantity: this.reservation.quantity
    };

    this.reservationService.addReservation(payload as any).subscribe({
      next: (res) => {
        this.loading = false;
        this.router.navigate(['/reservation']);
      },
      error: (err: any) => {
        console.error('Error creating reservation', err);
        this.loading = false;
        this.error = 'Failed to create reservation: ' + (err.error?.message || err.message || 'Unknown error');
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/reservation']);
  }
}