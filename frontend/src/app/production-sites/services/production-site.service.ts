import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { ProductionSite } from "../models/production-site.model";
import { Observable } from "rxjs";



@Injectable({
    providedIn: "root",
})

export class ProductionSiteService {
    private readonly apiUrl = "http://localhost:8080/api/production-sites";

    constructor(private readonly http: HttpClient) {}

    getProductionSiteList(): Observable<ProductionSite[]> {
        return this.http.get<ProductionSite[]>(this.apiUrl);
    }

    addProductionSite(newProductionSite: ProductionSite): Observable<ProductionSite> {
        return this.http.post<ProductionSite>(
            this.apiUrl,
            {newProductionSite}
        );
    }
}