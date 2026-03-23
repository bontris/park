/**
 * Modelo Entidad servicio
 */
import { Categoriatallerrep } from '../../categoriatallerrep/models/categoriatallerrep.model';
import {Sistema } from '../../sistema/models/sistema.model';

import {Subsistema } from '../../subsistema/models/subsistema.model';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Servicio {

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

	/*categoriaTaller*/
	categoriaTaller:Categoriatallerrep

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfServicio extends Partial<Servicio> { }

export interface ShowDtoServicio extends Partial<Servicio> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
