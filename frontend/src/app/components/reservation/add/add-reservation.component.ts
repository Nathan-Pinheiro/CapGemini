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
    // Load users from the backend API
    this.http.get<User[]>('http://localhost:8081/api/users/list').subscribe({
      next: (data) => (this.users = data),
      error: (err) => {
        console.error('Failed to load users', err);
        this.error = 'Could not load users: ' + (err.error?.message || err.message);
      }
    });
  }

  onSubmit(): void {
    if (!this.reservation.idBox || !this.reservation.idUser || this.reservation.quantity <= 0) {
      this.error = 'Please select a box, a user and a valid quantity.';
      return;
    }

    this.loading = true;
    this.error = '';

    // Try a flat payload structure first
    const payload: any = {
      quantityReserved: this.reservation.quantity
    };
    
    // Add nested id object
    payload.id = {
      userId: this.reservation.idUser,
      boxId: this.reservation.idBox
    };

    console.log('Sending payload:', JSON.stringify(payload));

    this.reservationService.addReservation(payload).subscribe({
      next: (res) => {
        console.log('Success response:', res);
        this.loading = false;
        this.router.navigate(['/reservation']);
      },
      error: (err: any) => {
        console.error('Error creating reservation', err);
        console.error('Full error response:', err.error);
        this.loading = false;
        
        // Check if status is 201 (Created) or 500 with a message that suggests success
        if (err.status === 201 || (err.status === 500 && err.error && typeof err.error === 'string' && err.error.includes('successfully'))) {
          console.log('Reservation created successfully despite error status');
          this.router.navigate(['/reservation']);
        } else {
          this.error = 'Failed to create reservation: ' + (err.error?.message || err.message || 'Unknown error');
        }
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/reservation']);
  }
}