export interface Coordinate {
  latitude: number;
  longitude: number;
}

export interface ReservationId {
  userId?: number;
  boxId?: number;
}

export interface Reservation {
  id?: ReservationId;
  quantityReserved?: number;
  user?: { id: number; firstName?: string; surName?: string; username?: string };
  box?: { id: number; name?: string };
}