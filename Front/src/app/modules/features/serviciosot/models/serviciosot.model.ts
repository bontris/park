/**
 * Modelo Entidad serviciosOt
 */
import {OrdenTrabajo } from "../../ordentrabajo/models/ordentrabajo.model"


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface ServiciosOt {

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
	notas: string;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfServiciosOt extends Partial<ServiciosOt> { }

export interface ShowDtoServiciosOt extends Partial<ServiciosOt> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
