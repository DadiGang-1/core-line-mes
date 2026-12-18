import { BatchCard } from "../../batches/models/batch-card.model";

export interface MachineCard {
    id: number;
    name: string;
    batch: BatchCard | null;
    conversionFormat: FormatCard | null;
    enabled: boolean;
}

export interface FormatCard {
    formatKey: string;
    version: number;
    outputExtension: string;
    enabled: boolean;
}