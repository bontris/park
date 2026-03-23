package com.ospinternational.sm.smpa.api.data.enums.reportes;

/** 
* Enums para tipos de notificación
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpadataTipoNotificacionApi {

	/**Notificacion tipo Web*/
	WEB("smpa_reportes_service.enum.tiponotificacion.web"
		),
	/**Notificacion tipo Email*/
	EMAIL("smpa_reportes_service.enum.tiponotificacion.email"
		),

	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la enumeracion */
	SmpadataTipoNotificacionApi(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpadataTipoNotificacionApi#tag}
	 */
	public String getTag() {
		return tag;
	}


}
