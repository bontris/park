/**
 * Modelo Entidad dominio
 */

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Dominio {

	/** Id del registro */
	id: number;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Nombre */
	nombre: string;

	/** Habilitado */
	habilitado: boolean;

	/** Codigo Unico */
	codigo: string;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfDominio extends Partial<Dominio> { }

export interface ShowDtoDominio extends Partial<Dominio> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
