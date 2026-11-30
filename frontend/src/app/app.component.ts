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
}