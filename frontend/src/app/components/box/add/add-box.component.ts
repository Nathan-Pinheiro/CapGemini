import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { BoxService } from '../../../services/box.service';

@Component({
  selector: 'app-add-box',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './add-box.component.html',
  styleUrl: './add-box.component.css'
})
export class AddBoxComponent {
  box = {
    name: '',
    quantity: 0,
    description: '',
    coordinate: {
      latitude: 0,
      longitude: 0
    }
  };

  loading = false;
  error = '';

  constructor(
    private boxService: BoxService,
    private router: Router
  ) {}

  onSubmit(): void {
    if (this.validateForm()) {
      this.loading = true;
      this.error = '';
      
      this.boxService.addBox(this.box).subscribe({
        next: (response) => {
          console.log('Box added successfully:', response);
          this.loading = false;
          this.router.navigate(['/box/all']);
        },
        error: (err: any) => {
          console.error('Error creating box:', err);
          this.loading = false;
          
          // Check if it's actually a success but with different response format
          if (err.status === 200 || err.status === 201) {
            this.router.navigate(['/box/all']);
          } else {
            this.error = 'Failed to create box: ' + (err.error?.message || err.message || 'Unknown error');
          }
        }
      });
    }
  }

  validateForm(): boolean {
    if (!this.box.name.trim()) {
      this.error = 'Box name is required';
      return false;
    }
    if (this.box.quantity < 0) {
      this.error = 'Quantity must be 0 or greater';
      return false;
    }
    if (!this.box.description.trim()) {
      this.error = 'Description is required';
      return false;
    }
    return true;
  }

  goBack(): void {
    this.router.navigate(['/box/all']);
  }
}