/**
 * Modelo Entidad parametro
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Parametro {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	codigo: string;

	/** Valor del parametro */
	valor: string;

	/** Descripción */
	descripcion: string;

	/** Editable */
	editable: false;
}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfParametro extends Partial<Parametro> { }

export interface ShowDtoParametro extends Partial<Parametro> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
