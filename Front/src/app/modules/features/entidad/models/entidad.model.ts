/**
 * Modelo Entidad entidad
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Entidad {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	codigo: string;

	/** Nombre */
	nombre: string;

	/** Direccion */
	direccion: string;

	/** logo */
	logo: string;

	/** NIT */
	nit: string;

	/** Email contacto */
	email: string;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfEntidad extends Partial<Entidad> { }

export interface ShowDtoEntidad extends Partial<Entidad> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
