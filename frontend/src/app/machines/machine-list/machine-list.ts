import { Component, signal, OnInit } from '@angular/core';
import { MachineService } from '../services/machine.service';
import { MachineCard } from '../models/machine-card.model';
import { MachineCard as MachineCardComponent } from '../machine-card/machine-card';

@Component({
  imports: [MachineCardComponent],
  selector: 'app-machine-list',
  styleUrl: './machine-list.css',
  templateUrl: './machine-list.html',
})
export class MachineList implements OnInit{
  
  machineList = signal<MachineCard[] | null>(null)
  
  constructor(
    private readonly machineService: MachineService
  ) {}

  ngOnInit(): void {
    this.getMachines();
  }

  getMachines(): void {
    this.machineService.getMachineList().subscribe({
      next: (response) => {
        this.machineList.set(response);
      },
      error: (error) => {
        console.error("Erreur lors de la recupération des cartes machine", error);
      },
    });
  }
}
