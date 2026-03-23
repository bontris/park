/**
 * Modelo Entidad tipoRepuesto
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface TipoRepuesto {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Nombre */
	nombre: string;

	/** Codigo Unico */
	codigo: string;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfTipoRepuesto extends Partial<TipoRepuesto> { }

export interface ShowDtoTipoRepuesto extends Partial<TipoRepuesto> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
