/**
 * Modelo Entidad permiso
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Permiso {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Código para la entidad Permiso - SMPA */
	codigo: string;

	/** Descripción de la entidad Permiso - SMPA */
	descripcion: string;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***

export interface PermisoEstado {

	id: number;
	codigo: string;
	descripcion: string;
	estado: string;

}

export interface DownloadPdfPermiso extends Partial<Permiso> { }

export interface ShowDtoPermiso extends Partial<Permiso> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
