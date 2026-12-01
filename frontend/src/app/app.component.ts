import { Component, OnInit, signal } from "@angular/core";
import { CounterService } from "./services/counter.service";

@Component({
  selector: "app-root",
  templateUrl: "./app.component.html",
  styleUrl: "./app.component.css",
})

export class AppComponent implements OnInit {
  value = signal<number | null>(null);
  loading = signal(false);
  error = signal("");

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

  addCustomInput(value: number): void {
    this.loading.set(true);
    this.error.set("");

    this.counterService.addCustomInput(value).subscribe({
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

  subtractCustomInput(value: number): void {
    this.loading.set(true);
    this.error.set("");

    this.counterService.subtractCustomInput(value).subscribe({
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
}