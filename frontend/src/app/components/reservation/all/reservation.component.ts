import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { Reservation } from '../../../models/reservation.model';
import { BoxService } from '../../../services/box.service';
import { ReservationService } from '../../../services/reservation.service';

@Component({
  selector: 'app-reservations',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './reservation.component.html',
  styleUrl: './reservation.component.css'
})
export class ReservationComponent implements OnInit {
  reservations: Reservation[] = [];
  loading = true;
  error = '';

  constructor(
    private reservationService: ReservationService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadReservations();
  }

  loadReservations(): void {
    this.loading = true;
    this.reservationService.getAllReservations().subscribe({
      next: (data) => {
        this.reservations = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Failed to load boxes: ' + err.message;
        this.loading = false;
        console.error('Error fetching boxes:', err);
      }
    });
  }

  deleteReservation(userId: number, boxId: number): void {
    if (confirm('Are you sure you want to delete this reservation?')) {
      this.reservationService.deleteReservation(userId, boxId).subscribe({
        next: (response) => {
          console.log('Box deleted successfully:', response);
          this.loadReservations(); // Reload the list after deletion
        },
        error: (err: any) => {
          console.error('Error deleting box:', err);
          
          // Check if it's actually a success but with different response format
          if (err.status === 200 || err.status === 204) {
            this.loadReservations(); // Reload the list after successful deletion
          } else {
            this.error = 'Failed to delete box: ' + (err.error?.message || err.message || 'Unknown error');
          }
        }
      });
    }
  }

  editReservation(userId: number, boxId: number): void {
    this.router.navigate(['/reservation/edit', userId, boxId]);
  }

  viewBoxDetails(id: number): void {
    this.router.navigate(['/box', id]);
  }

  addNewBox(): void {
    this.router.navigate(['/reservation/add']);
  }
}