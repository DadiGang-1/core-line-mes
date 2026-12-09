import { Component, computed, OnInit, signal } from "@angular/core";
import { CounterService } from "./core/services/counter.service";
import { FormGroup, FormControl, ReactiveFormsModule, Validators, FormsModule } from "@angular/forms";
import { ProductionSiteList } from "./production_sites/production-site-list/production-site-list";

@Component({
  selector: "app-root",
  templateUrl: "./app.component.html",
  styleUrl: "./app.component.css",
  imports: [ReactiveFormsModule, FormsModule, ProductionSiteList]
})

export class AppComponent implements OnInit {
  value = signal<number | null>(null);
  loading = signal(false);
  error = signal("");


  price = signal(10);
  quantity = signal(1);
  total = computed(() => this.price() * this.quantity());



  message = "Pilotage des centres d'usinages";
  
  machineForm = new FormGroup({
    machineName: new FormControl("", {
      nonNullable: true,
      validators: [Validators.required],
    }),
    machineProtocol: new FormControl("", {
      nonNullable: true,
      validators: [Validators.required],
    }),
  })

  machines = [
    {id: 1, name: 'FAZ_IV', protocol: "lot-wel-v1"},
    {id: 2, name: 'GRAF', protocol: "lot-lot-v3"},
    {id: 3, name: 'MVR', protocol: "lot-lot-v1"}
  ]

  onSubmit(): void {
    if (this.machineForm.valid) {
      const { machineName, machineProtocol } = this.machineForm.getRawValue();
      this.addMachine( machineName, machineProtocol);
      this.machineForm.reset;
    }
  }

  addMachine(name:string, protocol:string): void {

    const newId = this.machines.length > 0 
      ? Math.max(...this.machines.map(m => m.id)) + 1 
      : 1;
    const newMachine = {id: newId, name, protocol};

    this.machines.push(newMachine);
  }









  constructor(private readonly counterService: CounterService) {}

  ngOnInit(): void {
    this.loadValue();
  }

  loadValue(): void {
    this.loading.set(true);
    this.error.set("");

    this.counterService.getValue().subscribe({
      next: (response) => {
        this.value.set(response.value);
        this.loading.set(false);
      },
      error: (error) => {
        console.error("Erreur lors de la lecture du compteur", error);
        this.error.set("Impossible de charger la valeur.");
        this.loading.set(false);
      },
    });
  }

  increment(): void {
    this.loading.set(true);
    this.error.set("");

    this.counterService.increment().subscribe({
      next: (response) => {
        this.value.set(response.value);
        this.loading.set(false);
      },
      error: (error) => {
        console.error("Erreur lors de l'incrémentation", error);
        this.error.set("Impossible d'incrémenter la valeur.");
        this.loading.set(false);
      },
    });
  }

  decrement(): void {
    this.loading.set(true);
    this.error.set("");

    this.counterService.decrement().subscribe({
      next: (response) => {
        this.value.set(response.value);
        this.loading.set(false);
      },
      error: (error) => {
        console.error("Erreur lors de la décrémentation", error);
        this.error.set("Impossible de décrémenter la valeur.");
        this.loading.set(false);
      },
    });
  }

  reset(): void {
    this.loading.set(true);
    this.error.set("");

    this.counterService.reset().subscribe({
      next: (response) => {
        this.value.set(response.value);
        this.loading.set(false);
      },
      error: (error) => {
        console.error("Erreur lors de la remise à zéro", error);
        this.error.set("Impossible de réinitialiser le compteur.");
        this.loading.set(false);
      },
    });
  }

  addValue(value: number): void {
    this.loading.set(true);
    this.error.set("");

    this.counterService.addValue(value).subscribe({
      next: (response) => {
        this.value.set(response.value);
        this.loading.set(false);
      },
      error: (error) => {
        console.error("Erreur lors de la mise à jour du compteur", error);
        this.error.set("Impossible de modifier le compteur.");
        this.loading.set(false);
      },
    });
  }

  subtractValue(value: number): void {
    this.loading.set(true);
    this.error.set("");

    this.counterService.subtractValue(value).subscribe({
      next: (response) => {
        this.value.set(response.value);
        this.loading.set(false);
      },
      error: (error) => {
        console.error("Erreur lors de la mise à jour du compteur", error);
        this.error.set("Impossible de modifier le compteur.");
        this.loading.set(false);
      },
    });
  }

  customValue = signal<number | null>(null);
  
  onCustomValueInput(rawValue: string): void {
    this.customValue.set(rawValue === "" ? null : Number(rawValue));
  }
}