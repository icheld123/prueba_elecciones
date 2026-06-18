import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Voto } from '../models/voto.model';
import { VotoPartido } from '../models/voto-partido.model';

@Injectable({ providedIn: 'root' })
export class VotoService {
  private url = 'http://localhost:8080/elecciones2026/votos';

  constructor(private http: HttpClient) {}

  registrar(voto: Voto): Observable<Voto> {
    return this.http.post<Voto>(this.url, voto);
  }

  getAll(): Observable<Voto[]> {
    return this.http.get<Voto[]>(this.url);
  }

  countTotal(): Observable<number> {
    return this.http.get<number>(`${this.url}/conteo`);
  }

  countByPartido(): Observable<VotoPartido[]> {
    return this.http.get<VotoPartido[]>(`${this.url}/conteo/partido`);
  }

  countByCandidato(candidatoId: number): Observable<number> {
    return this.http.get<number>(`${this.url}/candidato/${candidatoId}/conteo`);
  }
}