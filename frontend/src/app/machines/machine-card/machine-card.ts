import { Component, input } from '@angular/core';
import { MachineCard } from '../models/machine-card.model';

@Component({
  imports: [],
  selector: 'app-machine-card',
  styleUrl: './machine-card.css',
  templateUrl: './machine-card.html',
})
export class MachineCardComponent {
  machine = input.required<MachineCard>();
}