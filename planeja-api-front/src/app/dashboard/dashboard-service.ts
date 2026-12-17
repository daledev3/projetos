import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Dashboard } from './dashboard-page/dados-dashboard';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class DashboardService {
  http = inject(HttpClient);
  baseUrl = 'http://localhost:8080/dashboard'

  obterDashboardMesAtual(): Observable<Dashboard> {
    return this.http.get<Dashboard>(this.baseUrl);
  }
}
