export interface Coordinate {
  latitude: number;
  longitude: number;
}

export interface Box {
  id?: number;
  name: string;
  quantity: number;
  description: string;
  coordinate: Coordinate;
}