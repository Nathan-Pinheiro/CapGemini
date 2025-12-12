import { Component, OnInit, AfterViewInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { Box } from '../../models/box.model';
import { BoxService } from '../../services/box.service';
import * as L from 'leaflet';

delete (L.Icon.Default.prototype as any)._getIconUrl;
L.Icon.Default.mergeOptions({
  iconRetinaUrl: 'https://cdnjs.cloudflare.com/ajax/libs/leaflet/1.9.4/images/marker-icon-2x.png',
  iconUrl: 'https://cdnjs.cloudflare.com/ajax/libs/leaflet/1.9.4/images/marker-icon.png',
  shadowUrl: 'https://cdnjs.cloudflare.com/ajax/libs/leaflet/1.9.4/images/marker-shadow.png',
});

@Component({
  selector: 'app-map',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './map.component.html',
  styleUrl: './map.component.css'
})
export class MapComponent implements OnInit, AfterViewInit, OnDestroy {
  private map: L.Map | null = null;
  private boxes: Box[] = [];

  constructor(private boxService: BoxService, private router: Router) {}

  ngOnInit(): void {
    this.loadBoxes();
  }

  ngAfterViewInit(): void {
    this.initMap();
  }

  ngOnDestroy(): void {
    if (this.map) {
      this.map.remove();
    }
  }

  private initMap(): void {
    setTimeout(() => {
      this.map = L.map('map', {
        center: [46.2276, 2.2137],
        zoom: 6,
        zoomControl: true,
        attributionControl: true,
        preferCanvas: false
      });

      L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
        attribution: '© OpenStreetMap contributors',
        maxZoom: 19,
        tileSize: 256,
        zoomOffset: 0,
        noWrap: false
      }).addTo(this.map);

      setTimeout(() => {
        if (this.map) {
          this.map.invalidateSize(true);
          this.map.panBy([0, 0]);
        }
      }, 100);

      setTimeout(() => {
        if (this.map) {
          this.map.invalidateSize(true);
          this.map.panBy([0, 0]);
        }
      }, 300);

      if (this.boxes.length > 0) {
        setTimeout(() => this.addMarkers(), 400);
      }
    }, 100);
  }

  private loadBoxes(): void {
    this.boxService.getAllBoxes().subscribe({
      next: (data) => {
        this.boxes = data;
        if (this.map) {
          this.addMarkers();
        }
      },
      error: (err) => {
        console.error('Error loading boxes:', err);
      }
    });
  }

  private addMarkers(): void {
    if (!this.map) return;

    this.boxes.forEach(box => {
      const popupContent = `
        <div style="font-family: Arial, sans-serif; min-width: 200px; text-align: center;">
          <h4 style="margin: 0 0 10px 0; color: #333;">${box.name}</h4>
          <p style="margin: 5px 0; color: #666;">${box.description}</p>
          <p style="margin: 5px 0; color: #666;"><strong>Quantity:</strong> ${box.quantity}</p>
          <button onclick="window.navigateToBox(${box.id})" 
                  style="
                    background-color: #007bff; 
                    color: white; 
                    border: none; 
                    padding: 8px 16px; 
                    border-radius: 4px; 
                    cursor: pointer; 
                    margin-top: 10px;
                    font-size: 14px;
                  ">
            View Details
          </button>
        </div>
      `;

      const marker = L.marker([box.coordinate.latitude, box.coordinate.longitude])
        .bindPopup(popupContent)
        .addTo(this.map!);
    });

    // Set up global navigation function
    (window as any).navigateToBox = (boxId: number) => {
      this.router.navigate(['/box', boxId]);
    };

    if (this.boxes.length > 0) {
      const group = new L.FeatureGroup(
        this.boxes.map(box => L.marker([box.coordinate.latitude, box.coordinate.longitude]))
      );
      this.map.fitBounds(group.getBounds());
    }
  }
}