package com.ospinternational.sm.smpa.api.data.enums.seguridad;

/** 
* acciones de ususario para entidad AuditoriaUsuario
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpasegAccionApi {

	/**Accion de logueo*/
	LOGIN("smpa_seguridad_service.enum.accion.login"
		),
	/**Accion RESTABLECE CONTRASEÑA*/
	RESTABLECE_PASSWORD("smpa_seguridad_service.enum.accion.restablece_password"
		),
	/**Accion FALLA CONTRASEÑA*/
	FALLA_PASSWORD("smpa_seguridad_service.enum.accion.falla_password"
		),
	/**Cambio Datos*/
	CAMBIO("smpa_seguridad_service.enum.accion.cambio"
		),
	/**Nuevo registro*/
	NUEVO("smpa_seguridad_service.enum.accion.nuevo"
		),
	/**Borrado registro*/
	BORRADO("smpa_seguridad_service.enum.accion.borrado"
		),

	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la enumeracion */
	SmpasegAccionApi(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpasegAccionApi#tag}
	 */
	public String getTag() {
		return tag;
	}


}
