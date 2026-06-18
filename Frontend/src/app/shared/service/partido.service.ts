import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Partido } from '../models/partido.model';

@Injectable({ providedIn: 'root' })
export class PartidoService {
  private url = 'http://localhost:8080/elecciones2026/partidos';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Partido[]> {
    return this.http.get<Partido[]>(this.url);
  }

  create(partido: Partido): Observable<Partido> {
    return this.http.post<Partido>(this.url, partido);
  }

  update(id: number, partido: Partido): Observable<Partido> {
    return this.http.put<Partido>(`${this.url}/${id}`, partido);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}