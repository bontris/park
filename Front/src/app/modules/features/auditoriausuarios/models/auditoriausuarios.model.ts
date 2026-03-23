/**
 * Modelo Entidad auditoriaUsuarios
 */
import { Usuario } from "../../usuario/models/usuario.model";

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface AuditoriaUsuarios {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Acción realizada por el usuario */
	accion: any;

	/** Fecha de accion */
	fecha: Date;

	/** Usuario */
	usuario: Usuario;

	/** Detalle */
	detalle: any;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfAuditoriaUsuarios extends Partial<AuditoriaUsuarios> { }

export interface ShowDtoAuditoriaUsuarios extends Partial<AuditoriaUsuarios> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
