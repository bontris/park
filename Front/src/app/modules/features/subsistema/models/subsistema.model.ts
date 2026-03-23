/**
 * Modelo Entidad subsistema
 */
import {Sistema } from '../../sistema/models/sistema.model';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Subsistema {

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

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfSubsistema extends Partial<Subsistema> { }

export interface ShowDtoSubsistema extends Partial<Subsistema> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
