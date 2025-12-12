import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { Box } from '../../../models/box.model';
import { BoxService } from '../../../services/box.service';

@Component({
  selector: 'app-boxes',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './boxes.component.html',
  styleUrl: './boxes.component.css'
})
export class BoxesComponent implements OnInit {
  boxes: Box[] = [];
  loading = true;
  error = '';

  constructor(
    private boxService: BoxService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadBoxes();
  }

  loadBoxes(): void {
    this.loading = true;
    this.boxService.getAllBoxes().subscribe({
      next: (data) => {
        this.boxes = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Failed to load boxes: ' + err.message;
        this.loading = false;
        console.error('Error fetching boxes:', err);
      }
    });
  }

  deleteBox(id: number): void {
    if (confirm('Are you sure you want to delete this box?')) {
      this.boxService.deleteBox(id).subscribe({
        next: (response) => {
          console.log('Box deleted successfully:', response);
          this.loadBoxes(); // Reload the list after deletion
        },
        error: (err: any) => {
          console.error('Error deleting box:', err);
          
          // Check if it's actually a success but with different response format
          if (err.status === 200 || err.status === 204) {
            this.loadBoxes(); // Reload the list after successful deletion
          } else {
            this.error = 'Failed to delete box: ' + (err.error?.message || err.message || 'Unknown error');
          }
        }
      });
    }
  }

  viewBoxDetails(id: number): void {
    this.router.navigate(['/box', id]);
  }

  addNewBox(): void {
    this.router.navigate(['/box/add']);
  }
}