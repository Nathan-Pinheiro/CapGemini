import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Box } from '../models/box.model';

@Injectable({
  providedIn: 'root'
})
export class BoxService {
  private readonly baseUrl = 'http://localhost:8081/box';
  private readonly bookBaseUrl = 'http://localhost:8081/books';

  constructor(private http: HttpClient) {}

  /**
   * Get all boxes from the API
   * @returns Observable<Box[]>
   */
  getAllBoxes(): Observable<Box[]> {
    return this.http.get<Box[]>(`${this.baseUrl}/all`);
  }

  /**
   * Get a specific box by ID
   * @param id - Box ID
   * @returns Observable<Box>
   */
  getBoxById(id: number): Observable<Box> {
    return this.http.get<Box>(`${this.baseUrl}/${id}`);
  }

  /**
   * Add a new box
   * @param box - Box object to add
   * @returns Observable<any>
   */
  addBox(box: Box): Observable<any> {
    return this.http.post(this.baseUrl, box);
  }

  /**
   * Update an existing box
   * @param id - Box ID
   * @param box - Updated box object
   * @returns Observable<any>
   */
  updateBox(id: number, box: Box): Observable<any> {
    return this.http.put(`${this.baseUrl}/${id}`, box);
  }

  /**
   * Delete a box
   * @param id - Box ID
   * @returns Observable<any>
   */
  deleteBox(id: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/${id}`);
  }
}