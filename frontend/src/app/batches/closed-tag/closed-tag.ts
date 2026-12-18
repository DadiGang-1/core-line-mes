import { Component, input } from '@angular/core';
import { DatePipe } from '@angular/common';
import { BatchCard } from '../models/batch-card.model';

@Component({
  imports: [DatePipe],
  selector: 'app-closed-tag',
  styleUrl: './closed-tag.css',
  templateUrl: './closed-tag.html',
})
export class ClosedTag {
  batch = input.required<BatchCard>();
}
