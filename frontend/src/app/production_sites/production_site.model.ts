import { NumberSymbol } from "@angular/common"

export interface ProductionSite {
    id: number
    name: string
    machines: {
        id: number
        name: string
        conversion_format: {
            id: number
            format_key: string
            version: number
            input_extension: string
            output_extension: string
            enabled: boolean
        }
        machine_batch: {
            id: number
            batch_number: number
            status: string
            start: string
            end: string
        }
        enabled: boolean
    }
}