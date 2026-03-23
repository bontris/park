/**
 * Modelo Entidad notificacion
 */
import { Mensaje } from "../../mensaje/models/mensaje.model";

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Notificacion {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Mensaje */
	mensaje: Mensaje;

	/** Usuario */
	usuarioId: number;

	/** Fecha */
	fecha: Date;

	/** Entregado */
	entregado: boolean;

	/** Fecha Entregado */
	fechaEntregado: Date;

	/** Leido */
	leido: boolean;

	/** Fecha Leido */
	fechaLeido: Date;

	/**log */
	log:string

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***

export interface SuscripcionesNotification { 

	/** Id del registro */
	idTema: number;
	/** Nombre del registro */
	nombre: string;
	/** Habilitar del registro */
	activa: boolean;
}

export interface ConsultaSuscripcionesNotificacionParameter {
	data: string;
	header: any;
}

export interface CambiarEstadoNotificacionParameter {
	notificationId: number;
	
	entregado: boolean;
	
	leido: boolean;

	header: any;
}

export interface DownloadPdfNotificacion extends Partial<Notificacion> { }

export interface ShowDtoNotificacion extends Partial<Notificacion> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
