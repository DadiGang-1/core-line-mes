import { Component, input } from '@angular/core';
import { MachineCard } from '../models/machine-card.model';
import { BatchTagComponent } from '../../batches/batch-tag/batch-tag';
import { ClosedTag } from '../../batches/closed-tag/closed-tag';

@Component({
  imports: [BatchTagComponent, ClosedTag],
  selector: 'app-machine-card',
  styleUrl: './machine-card.css',
  templateUrl: './machine-card.html',
})
export class MachineCardComponent {
  machine = input.required<MachineCard>();
}