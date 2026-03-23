package com.ospinternational.sm.smpa.api.parameter.seguridad;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegAccionApi;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion SmpasegAuditoriaUsuariosCreateParameter 
 * @author OSP International
 *
 */
public class SmpasegAuditoriaUsuariosCreateParameter extends SmBaseParameter {


	/** Acción realizada por el usuario */
	private SmpasegAccionApi accion;

	/** Usuario */
	private String usuario;

	/** Detalle */
	private String detalle;


	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuariosCreateParameter#accion}
	 */
	public SmpasegAccionApi getAccion() {
		return accion;
	}

	/**
	 * Set Value
	 * @param accion {@link SmpasegAuditoriaUsuariosCreateParameter#accion}
	 */
	public void setAccion(SmpasegAccionApi accion) {
		this.accion = accion;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuariosCreateParameter#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpasegAuditoriaUsuariosCreateParameter#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuariosCreateParameter#detalle}
	 */
	public String getDetalle() {
		return detalle;
	}

	/**
	 * Set Value
	 * @param detalle {@link SmpasegAuditoriaUsuariosCreateParameter#detalle}
	 */
	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
