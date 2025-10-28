
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { DepartamentoRequest, DepartamentoResponse } from '../models/departamento';

@Injectable({ providedIn: 'root' })
export class DepartamentoService {
  private readonly baseUrl = `${environment.apiUrl}/departamentos`;
  constructor(private http: HttpClient) {}
  listar(): Observable<DepartamentoResponse[]> { return this.http.get<DepartamentoResponse[]>(this.baseUrl); }
  listarAtivos(): Observable<DepartamentoResponse[]> { return this.http.get<DepartamentoResponse[]>(`${this.baseUrl}/ativos`); }
  criar(req: DepartamentoRequest): Observable<DepartamentoResponse> { return this.http.post<DepartamentoResponse>(this.baseUrl, req); }
  atualizar(id: number, req: DepartamentoRequest): Observable<DepartamentoResponse> { return this.http.put<DepartamentoResponse>(`${this.baseUrl}/${id}`, req); }
  inativar(id: number): Observable<DepartamentoResponse> { return this.http.patch<DepartamentoResponse>(`${this.baseUrl}/${id}/inativar`, {}); }
}
