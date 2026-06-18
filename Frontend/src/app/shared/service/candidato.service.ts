import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Candidato } from '../models/candidato.model';

@Injectable({ providedIn: 'root' })
export class CandidatoService {
  private url = 'http://localhost:8080/elecciones2026/candidatos';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Candidato[]> {
    return this.http.get<Candidato[]>(this.url);
  }

  getByDocumento(documento: string): Observable<Candidato> {
    return this.http.get<Candidato>(`${this.url}/${documento}`);
  }

  create(candidato: Candidato): Observable<Candidato> {
    return this.http.post<Candidato>(this.url, candidato);
  }

  update(id: number, candidato: Candidato): Observable<Candidato> {
    return this.http.put<Candidato>(`${this.url}/${id}`, candidato);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}