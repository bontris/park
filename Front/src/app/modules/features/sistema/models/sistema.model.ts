/**
 * Modelo Entidad sistema
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Sistema {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Código unico */
	codigo: string;

	/** Nombre */
	nombre: string;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfSistema extends Partial<Sistema> { }

export interface ShowDtoSistema extends Partial<Sistema> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
