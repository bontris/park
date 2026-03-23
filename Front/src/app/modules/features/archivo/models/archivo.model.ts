/**
 * Modelo Entidad archivo
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Archivo {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Nombre archivo */
	nombre: string;

	/** Codigo Unico */
	codigo: string;

	/** Tipo del archivo (MIME Type) */
	tipo: string;

	/** Archivo es publico. Se puede descargar sin autenticacion */
	publico: boolean;

	/** Descripcion */
	descripcion: string;

	/** Usuario que sube el archivo */
	usuario: string;

	/** Ruta relativa del archivo */
	ruta: string;

	/** Fecha y hora carga archivo */
	creacion: Date;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfArchivo extends Partial<Archivo> { }

export interface ShowDtoArchivo extends Partial<Archivo> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
