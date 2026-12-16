export interface MachineCard {
    id: number;
    name: string;
    batch: BatchCard | null;
    conversionFormat: FormatCard | null;
    enabled: boolean;
}

export interface BatchCard {
    batchNumber: number;
    status: string;
    openedAt: string | null;
    closedAt: string | null;
}

export interface FormatCard {
    formatKey: string;
    version: number;
    outputExtension: string;
    enabled: boolean;
}