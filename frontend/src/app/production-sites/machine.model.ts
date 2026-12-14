import { ConversionFormat } from "./conversion-format.model"
import { MachineBatch } from "./machine-batch.model"
import { MachineDirectoryConfig } from "./machine-directory-config.model"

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