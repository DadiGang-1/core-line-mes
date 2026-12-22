import { BatchCard } from "../../batches/models/batch-card.model";

export interface MachineCard {
    id: number;
    name: string;
    batch: BatchCard | null;
    conversionFormat: FormatCard | null;
    enabled: boolean;
}

export interface MachineDetail {
  id: number;
  name: string;
  description: string | null;
  enabled: boolean;
  conversionFormatId: number | null;
  directoryConfigId: number | null;
  batchId: number | null;
  createdAt: string;
  updatedAt: string;
}

export interface MachineEditForm {
  name: string;
  enabled: boolean;
  description: string;
  conversionFormatId: number | null;
  directoryConfigId: number | null;
}

export interface FormatCard {
    formatKey: string;
    version: number;
    outputExtension: string;
    enabled: boolean;
}