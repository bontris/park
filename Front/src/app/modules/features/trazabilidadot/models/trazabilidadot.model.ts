/**
 * Modelo Entidad trazabilidadOt
 */
import { OrdenTrabajo } from "../../ordentrabajo/models/ordentrabajo.model";


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface TrazabilidadOt {

	/** Id del registro */
	id: number;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Orden de Trabajo */
	ot: OrdenTrabajo;

	/** Fecha */
	fecha: Date;

	/** Usuario */
	usuario: string;

	/** Descripción */
	descripcion: string;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***

export interface Trazabilidad2Ot {
	id: number;
	ot: OrdenTrabajo;
	fecha: Date;
	fechaFin: Date;
	fechaLimite: Date;
	usuario: string;
	descripcion: string;
	notas: string;
}

export interface DownloadPdfTrazabilidadOt extends Partial<TrazabilidadOt> { }

export interface ShowDtoTrazabilidadOt extends Partial<TrazabilidadOt> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
