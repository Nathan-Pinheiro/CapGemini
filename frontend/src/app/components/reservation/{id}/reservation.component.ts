import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { Box } from '../../../models/box.model';
import { BoxService } from '../../../services/box.service';
import { ReservationService } from '../../../services/reservation.service';

@Component({
  selector: 'app-box-detail',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './reservation.component.html',
  styleUrl: './reservation.component.css'
})
export class BoxDetailComponent implements OnInit {
  box: Box | null = null;
  boxId: number = 0;
  loading = true;
  error = '';

  constructor(
    private boxService: BoxService,
    private reservationService: ReservationService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.boxId = +id;
      this.loadReservationDetails();
    } else {
      this.error = 'Invalid box ID';
      this.loading = false;
    }
  }

  loadReservationDetails(): void {
    this.loading = true;
    this.boxService.getBoxById(this.boxId).subscribe({
      next: (data) => {
        this.box = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Failed to load box details: ' + err.message;
        this.loading = false;
        console.error('Error fetching box:', err);
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/reservation/all']);
  }

  deleteBox(): void {
    if (this.box?.id && confirm('Are you sure you want to delete this box?')) {
      this.boxService.deleteBox(this.box.id).subscribe({
        next: (response) => {
          console.log('Reservation deleted successfully:', response);
          this.router.navigate(['/reservation/all']);
        },
        error: (err: any) => {
          console.error('Error deleting reservation:', err);
          
          // Check if it's actually a success but with different response format
          if (err.status === 200 || err.status === 204) {
            this.router.navigate(['/box/all']);
          } else {
            this.error = 'Failed to delete reservation: ' + (err.error?.message || err.message || 'Unknown error');
          }
        }
      });
    }
  }
  reserveBox(): void {
    if (this.box?.id && confirm('Are you sure you want to reserve this box?')) {
      this.reservationService.reserveBox(this.box).subscribe({
        next: (response) => {
          console.log('Box reserved successfully:', response);
          this.router.navigate(['/box/all']);
        },
        error: (err: any) => {
          console.error('Error reserving box:', err);
          
          // Check if it's actually a success but with different response format
          if (err.status === 200 || err.status === 204) {
            this.router.navigate(['/box/all']);
          } else {
            this.error = 'Failed to reserve box: ' + (err.error?.message || err.message || 'Unknown error');
          }
        }
      });
    }
  }
}