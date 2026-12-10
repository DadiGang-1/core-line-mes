import { Component, OnInit, signal } from '@angular/core';
import { ProductionSite } from '../production_site.model';
import { productionSiteService } from '../services/production-site.service';

@Component({
  imports: [],
  selector: 'app-production-site-list',
  styleUrl: './production-site-list.css',
  templateUrl: './production-site-list.html',
})
export class ProductionSiteList implements OnInit{
  productionSiteList = signal<ProductionSite[] | null>(null);
  loading = signal(false);
  error = signal("");

  constructor(private readonly productionSiteService: productionSiteService) {}

  ngOnInit(): void {
    this.getProductionSiteList();
  }

  getProductionSiteList(): void {
    this.loading.set(true);
    this.error.set("");

    this.productionSiteService.getProductionSiteList().subscribe({
      next: (response) => {
        this.productionSiteList.set(response);
        this.loading.set(false);
      },
      error: (error) => {
        console.error("Erreur lors de la recupération des sites de production", error);
        this.error.set("Impossible de charger les sites de production.");
        this.loading.set(false);
      },
    });
  }

}
