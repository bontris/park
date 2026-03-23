/**
 * Modelo Entidad tema
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Tema {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Código */
	codigo: string;

	/** Nombre */
	nombre: string;

	/** Habilitado */
	habilitado: boolean;

	/** habilitadoPerfilAdministrador */
	habilitadoPerfilAdministrador: boolean;

	/** habilitadoPerfilSupervisor */
	habilitadoPerfilSupervisor: boolean;

	/** habilitadoPerfilEntidad */
	habilitadoPerfilEntidad: boolean;

	/** habilitadoPerfilTaller */
	habilitadoPerfilTaller: boolean;

	/** habilitadoEmail */
	habilitadoEmail: boolean;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfTema extends Partial<Tema> { }

export interface ShowDtoTema extends Partial<Tema> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
