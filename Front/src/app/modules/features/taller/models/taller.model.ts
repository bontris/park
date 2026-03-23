/**
 * Modelo Entidad taller
 */

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Taller {

	/** Id del registro */
	id: number;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	codigo: string;

	/** Nombre */
	nombre: string;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfTaller extends Partial<Taller> { }

export interface ShowDtoTaller extends Partial<Taller> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
