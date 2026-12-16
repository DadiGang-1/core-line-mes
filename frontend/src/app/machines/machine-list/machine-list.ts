import { Component, signal, OnInit } from '@angular/core';
import { MachineService } from '../services/machine.service';
import { MachineCard } from '../models/machine-card.model';
import { MachineCardComponent } from '../machine-card/machine-card';

@Component({
  imports: [MachineCardComponent],
  selector: 'app-machine-list',
  styleUrl: './machine-list.css',
  templateUrl: './machine-list.html',
})
export class MachineListComponent implements OnInit {
  machines = signal<MachineCard[]>([]);

  constructor(
    private readonly machineService: MachineService
  ) {}

  ngOnInit(): void {
    this.loadMachines();
  }

  loadMachines(): void {
    this.machineService.getMachineCards().subscribe({
      next: (response) => {
        this.machines.set(response);
      },
      error: (error) => {
        console.error('Erreur lors de la récupération des cartes machine', error);
      },
    });
  }
}
