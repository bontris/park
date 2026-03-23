/**
 * Modelo Entidad mensaje
 */
import { Tema } from "../../tema/models/tema.model";

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Mensaje {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Tema */
	tema: Tema;

	/** Asunto */
	asunto: string;

	/** Contenido */
	contenido: string;

	/** Fecha Envio */
	fechaEnvio: Date;

	/** Fecha Creación */
	creacion: Date;

	/** Usuario Creación */
	usuarioCreacion: string;

	/** Procesado */
	procesado: boolean;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfMensaje extends Partial<Mensaje> { }

export interface ShowDtoMensaje extends Partial<Mensaje> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
