// Tipo de reporte:

import { FilterController, FilterItem } from "app/shared/lazydatamodel/models/filter.model";

// Diario, mensual, anual
export enum TipoReporteEnum {
    DIARIO = 'TIPOREPORTE.DIARIO',
    MENSUAL = 'TIPOREPORTE.MENSUAL',
    ANUAL = 'TIPOREPORTE.ANUAL'
}

export enum EstadoOTReporteCsvEnum {
    ABIERTAS = 'ESTADOOTREPORTECSV.ABIERTAS',
    CERRADAS = 'ESTADOOTREPORTECSV.CERRADAS',
}

export interface GenerarReporteParameter {
    tipoReporte?: String;
    estadoOT?: EstadoOTReporteCsvEnum;
    fechaInicio: any;
    fechaFin: any;
    entidad?: number[];
    parametros?: string;
    filterList?: Array<FilterItem>;
    sobreescribir: boolean;
}
