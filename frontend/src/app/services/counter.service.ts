import { Injectable } from "@angular/core";
import { HttpClient } from "@angular/common/http";
import { Observable } from "rxjs";

export interface CounterResponse {
  value: number;
}

@Injectable({
  providedIn: "root",
})
export class CounterService {
  private readonly apiUrl = "http://localhost:8080/api/counter";

  constructor(private readonly http: HttpClient) {}

  getValue(): Observable<CounterResponse> {
    return this.http.get<CounterResponse>(this.apiUrl);
  }

  increment(): Observable<CounterResponse> {
    return this.http.post<CounterResponse>(
      `${this.apiUrl}/increment`,
      {},
    );
  }

  decrement(): Observable<CounterResponse> {
    return this.http.post<CounterResponse>(
      `${this.apiUrl}/decrement`,
      {},
    );
  }

  reset(): Observable<CounterResponse> {
    return this.http.post<CounterResponse>(
      `${this.apiUrl}/reset`,
      {},
    );
  }

  addCustomInput(value: number): Observable<CounterResponse> {
    return this.http.post<CounterResponse>(
      `${this.apiUrl}/add`,
      {value},
    );
  }

  subtractCustomInput(value: number): Observable<CounterResponse> {
    return this.http.post<CounterResponse>(
      `${this.apiUrl}/subtract`,
      {value},
    );
  }
}