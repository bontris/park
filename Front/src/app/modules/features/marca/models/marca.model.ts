/**
 * Modelo Entidad marca
 */

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Marca {

	/** Id del registro */
	id: number;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo unico */
	codigo: string;

	/** Nombre */
	nombre: string;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfMarca extends Partial<Marca> { }

export interface ShowDtoMarca extends Partial<Marca> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
