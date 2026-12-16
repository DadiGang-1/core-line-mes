import { Machine } from "./machine.model"

export interface ProductionSite {
    id: number
    name: string
    machines: Machine[]
}