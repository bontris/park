/**
 * Modelo Entidad servicio
 */
import {Sistema } from '../../sistema/models/sistema.model';

import {Subsistema } from '../../subsistema/models/subsistema.model';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Cotizacionservicio {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	codigo: string;

	/** Nombre */
	nombre: string;

	/** Sistema */
	sistema: Sistema;

	/** Subsistema */
	subsistema: Subsistema;

	/** Precio Unidad */
	precio: number;

	/** Porcentaje IVA */
	porcentajeIva: number;

	/** Campo para notas del servicio */
	notas: string;

	/** Muestra si el servicio se encuentra en estado aprobado. */
	aprobado: boolean;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfCotizacionservicio extends Partial<Cotizacionservicio> { }

export interface ShowDtoCotizacionservicio extends Partial<Cotizacionservicio> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
