/**
 * Modelo Entidad repuestosOt
 */
import {OrdenTrabajo } from "../../ordentrabajo/models/ordentrabajo.model"


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface RepuestosOt {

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


export interface DownloadPdfRepuestosOt extends Partial<RepuestosOt> { }

export interface ShowDtoRepuestosOt extends Partial<RepuestosOt> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
