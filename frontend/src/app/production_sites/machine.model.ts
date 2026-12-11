import { ConversionFormat } from "./conversion_format.model"
import { MachineBatch } from "./machine_batch.model"
import { MachineDirectoryConfig } from "./machine_directory_config.model"

export interface Machine {
    id: number
    productionSiteId: number
    name: string
    initialBatchNumber: number
    status: MachineBatch | null
    conversionFormat: ConversionFormat | null
    directoryConfig: MachineDirectoryConfig | null
    enabled: boolean
}