import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../environments/environment';

export interface HolidayPackage {
  id: number;
  name: string;
  description: string;
  inclusions: string;
  activities: string;
}

@Injectable({
  providedIn: 'root'
})
export class HolidayService {
  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  // Get JWT token from localStorage
  private getAuthHeaders(): HttpHeaders {
    const token = localStorage.getItem('jwtToken');
    return new HttpHeaders({
      'Authorization': `Bearer ${token}`
    });
  }

  // Login API
  login(username: string, password: string): Observable<string> {
    return this.http.post(`${this.apiUrl}/auth/login`, 
      { username, password }, 
      { responseType: 'text' }
    );
  }

  // Search packages API
  searchPackages(query?: string): Observable<HolidayPackage[]> {
    let params = new HttpParams();
    if (query) {
      params = params.set('query', query);
    }
    return this.http.get<HolidayPackage[]>(
      `${this.apiUrl}/packages/search`, 
      { headers: this.getAuthHeaders(), params }
    );
  }

  // View inclusions API
  viewInclusions(id: number): Observable<string> {
    return this.http.get(
      `${this.apiUrl}/packages/${id}/inclusions`, 
      { headers: this.getAuthHeaders(), responseType: 'text' }
    );
  }

  // Remove activity API
  removeActivity(id: number, activity: string): Observable<HolidayPackage> {
    const params = new HttpParams().set('activity', activity);
    return this.http.delete<HolidayPackage>(
      `${this.apiUrl}/packages/${id}/activities`, 
      { headers: this.getAuthHeaders(), params }
    );
  }

  // Download brochure API
  downloadBrochure(id: number): Observable<Blob> {
    return this.http.get(
      `${this.apiUrl}/packages/${id}/brochure`, 
      { headers: this.getAuthHeaders(), responseType: 'blob' }
    );
  }

  // Helper methods
  getActivitiesArray(activities: string): string[] {
    return activities ? activities.split(',').map(a => a.trim()) : [];
  }

  getInclusionsArray(inclusions: string): string[] {
    return inclusions ? inclusions.split(',').map(i => i.trim()) : [];
  }
}
