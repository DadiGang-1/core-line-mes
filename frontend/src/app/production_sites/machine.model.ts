import { ConversionFormat } from "./conversion_format.model"
import { MachineBatch } from "./machine_batch.model"
import { MachineDirectoryConfig } from "./machine_directory_config.model"

export interface Machine {
    id: number
    name: string
    machineBatchResponse: MachineBatch | null
    conversionFormatResponse: ConversionFormat | null
    machineDirectoryConfigResponse: MachineDirectoryConfig | null
    enabled: boolean
}