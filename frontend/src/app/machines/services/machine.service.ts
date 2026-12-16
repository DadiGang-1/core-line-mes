import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { MachineCard } from "../models/machine-card.model";

@Injectable({
    providedIn: "root",
})

export class MachineService {
    private readonly apiUrl = "http://localhost:8080/api/machines/all";

    constructor(private readonly http: HttpClient) {}

    getMachineCards(): Observable<MachineCard[]> {
        return this.http.get<MachineCard[]>(this.apiUrl);
    }
}