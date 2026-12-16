import { Component, OnInit, signal } from '@angular/core';
import { ProductionSite } from '../models/production-site.model';
import { ProductionSiteService } from '../services/production-site.service';
import { ProductionSiteCard } from '../production-site-card/production-site-card';

@Component({
  imports: [ProductionSiteCard],
  selector: 'app-production-site-list',
  styleUrl: './production-site-list.css',
  templateUrl: './production-site-list.html',
})
export class ProductionSiteList implements OnInit{
  productionSiteList = signal<ProductionSite[] | null>(null);
  productionSite = signal<ProductionSite | null>(null);
  loading = signal(false);
  error = signal("");

  constructor(private readonly productionSiteService: ProductionSiteService) {}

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

  addProductionSite(newProductionSite: ProductionSite): void {
    this.loading.set(true);
    this.error.set("");

    this.productionSiteService.addProductionSite(newProductionSite).subscribe({
      next: (response) => {
        this.productionSite.set(response);
        this.loading.set(false);
      },
      error: (error) => {
        console.error("Erreur lors de la création d'un site de production", error);
        this.error.set("Impossible de créer un site de production.");
        this.loading.set(false);
      },
    });
  }

  createDefaultProductionSite(defaultProductionSite: ProductionSite): void {
    this.productionSite.set(defaultProductionSite);
  }
}
