import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { HelloResponse } from '../../shared/models/hello.model';

@Injectable({ providedIn: 'root' })
export class HelloService {
  private readonly resourceUrl = `${environment.apiUrl}/api/v1/hello`;

  constructor(private readonly http: HttpClient) {}

  fetchHello(): Observable<HelloResponse> {
    return this.http.get<HelloResponse>(this.resourceUrl);
  }
}
