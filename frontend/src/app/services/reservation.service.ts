import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Box } from '../models/box.model';
import { Reservation } from '../models/reservation.model';

@Injectable({
  providedIn: 'root'
})
export class ReservationService {
  private readonly baseUrl = 'http://localhost:8081/reservation';

  constructor(private http: HttpClient) {}


  /**
   * Get all boxes from the API
   * @returns Observable<Reservation[]>
   */
  getAllReservations(): Observable<Reservation[]> {
    return this.http.get<Reservation[]>(`${this.baseUrl}`);
  }


  /**
   * Reserve a box
   * @param id - Box ID
   * @returns Observable<any>
   */
  reserveBox(box: Box): Observable<any> {
    return this.http.post(this.baseUrl, box);
  }

  /**
   * Delete a reservation
   * @param userId - User ID
   * @param boxId - Box ID
   * @returns Observable<any>
   */
  deleteReservation(userId: number, boxId: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/${userId}/${boxId}`);
  }

  /**
   * Add a new box
   * @param box - Box object to add
   * @returns Observable<any>
   */
  addReservation(reservation: Reservation): Observable<any> {
    return this.http.post(this.baseUrl, reservation);
  }

  /**
   * Get a specific reservation by userId and boxId
   * @param userId - User ID
   * @param boxId - Box ID
   * @returns Observable<Reservation>
   */
  getReservation(userId: number, boxId: number): Observable<Reservation> {
    return this.http.get<Reservation>(`${this.baseUrl}/${userId}/${boxId}`);
  }

  /**
   * Update a reservation
   * @param userId - User ID
   * @param boxId - Box ID
   * @param reservation - Updated reservation object
   * @returns Observable<any>
   */
  updateReservation(userId: number, boxId: number, reservation: Reservation): Observable<any> {
    return this.http.put(`${this.baseUrl}/${userId}/${boxId}`, reservation);
  }
  
}