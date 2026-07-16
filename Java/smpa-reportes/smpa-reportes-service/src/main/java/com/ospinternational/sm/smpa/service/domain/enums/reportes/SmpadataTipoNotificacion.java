package com.ospinternational.sm.smpa.service.domain.enums.reportes;

/** 
* Enums para tipos de notificación
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpadataTipoNotificacion {

	/**Notificacion tipo Web*/
	WEB("smpa_reportes_service.enum.tiponotificacion.web"
		),
	/**Notificacion tipo Email*/
	EMAIL("smpa_reportes_service.enum.tiponotificacion.email"
		),

	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la clase */
	SmpadataTipoNotificacion(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpadataTipoNotificacion#tag}
	 */
	public String getTag() {
		return tag;
	}


}
