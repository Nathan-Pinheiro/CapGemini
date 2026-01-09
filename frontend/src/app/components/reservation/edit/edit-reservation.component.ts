import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { BoxService } from '../../../services/box.service';
import { ReservationService } from '../../../services/reservation.service';
import { HttpClient } from '@angular/common/http';
import { Box } from '../../../models/box.model';

interface User {
  id: number;
  name?: string;
  username?: string;
  firstName?: string;
  surName?: string;
}

@Component({
  selector: 'app-edit-reservation',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './edit-reservation.component.html',
  styleUrl: './edit-reservation.component.css'
})
export class EditReservationComponent implements OnInit {
  boxes: Box[] = [];
  users: User[] = [];

  reservation: { idBox?: number | null; idUser?: number | null; quantity: number } = {
    idBox: null,
    idUser: null,
    quantity: 1
  };

  loading = false;
  error = '';
  userId: number = 0;
  boxId: number = 0;

  constructor(
    private boxService: BoxService,
    private reservationService: ReservationService,
    private http: HttpClient,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    // Get userId and boxId from route params
    this.userId = +(this.route.snapshot.paramMap.get('userId') || 0);
    this.boxId = +(this.route.snapshot.paramMap.get('boxId') || 0);

    if (!this.userId || !this.boxId) {
      this.error = 'Invalid reservation ID';
      return;
    }

    this.loadBoxes();
    this.loadUsers();
    this.loadReservationDetails();
  }

  loadBoxes(): void {
    this.boxService.getAllBoxes().subscribe({
      next: (data) => (this.boxes = data),
      error: (err) => console.error('Failed to load boxes', err)
    });
  }

  loadUsers(): void {
    this.http.get<User[]>('http://localhost:8081/api/users').subscribe({
      next: (data) => (this.users = data),
      error: (err) => {
        console.error('Failed to load users', err);
        this.error = 'Could not load users: ' + (err.error?.message || err.message);
      }
    });
  }

  loadReservationDetails(): void {
    this.reservationService.getReservation(this.userId, this.boxId).subscribe({
      next: (data) => {
        this.reservation.idBox = data.id?.boxId;
        this.reservation.idUser = data.id?.userId;
        this.reservation.quantity = data.quantityReserved || 1;
      },
      error: (err) => {
        console.error('Failed to load reservation', err);
        this.error = 'Could not load reservation details';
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

    const payload = {
      id: {
        userId: this.reservation.idUser,
        boxId: this.reservation.idBox
      },
      quantityReserved: this.reservation.quantity,
      // include nested objects so backend can set relations correctly
      user: { id: this.reservation.idUser },
      box: { id: this.reservation.idBox }
    };

    console.log(`Updating reservation ${this.userId}/${this.boxId} with payload:`, payload);

    this.reservationService.updateReservation(this.userId, this.boxId, payload as any).subscribe({
      next: (res) => {
        console.log('Success response:', res);
        this.loading = false;
        this.router.navigate(['/reservation']);
      },
      error: (err: any) => {
        console.error('Error updating reservation', err);
        console.error('Error status:', err.status);
        console.error('Error statusText:', err.statusText);
        console.error('Full error:', err);
        this.loading = false;
        
        if (err.status === 200 || (err.status === 500 && err.error && typeof err.error === 'string' && err.error.includes('successfully'))) {
          console.log('Reservation updated successfully despite error status');
          this.router.navigate(['/reservation']);
        } else if (err.status === 0) {
          this.error = 'Could not connect to server. Make sure the backend is running on http://localhost:8081';
        } else {
          this.error = 'Failed to update reservation: ' + (err.error?.message || err.message || 'Unknown error');
        }
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/reservation']);
  }
}
