import { Component, input } from '@angular/core';
import { BatchCard } from '../models/batch-card.model';

@Component({
  imports: [],
  selector: 'app-batch-tag',
  styleUrl: './batch-tag.css',
  templateUrl: './batch-tag.html',
})
export class BatchTagComponent {
  batch = input.required<BatchCard>();
}
