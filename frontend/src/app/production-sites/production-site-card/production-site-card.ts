import { Component, input } from '@angular/core';
import { ProductionSite } from '../models/production-site.model';

@Component({
  imports: [],
  selector: 'app-production-site-card',
  styleUrl: './production-site-card.css',
  templateUrl: './production-site-card.html',
})
export class ProductionSiteCard {
  site = input.required<ProductionSite>()
}
