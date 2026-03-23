package com.ospinternational.sm.smpa.api.parameter.reportes;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion SmpadataMensajeCreateParameter 
 * @author OSP International
 *
 */
public class SmpadataMensajeCreateParameter extends SmBaseParameter {


	/** Tema */
	private String tema;

	/** Asunto */
	private String asunto;

	/** Contenido */
	private String contenido;

	/** Fecha Envio */
	private LocalDateTime fechaEnvio;

	/** Usuario Creación */
	private String usuarioCreacion;


	/**
	 * Get Value
	 * @return {@link SmpadataMensajeCreateParameter#tema}
	 */
	public String getTema() {
		return tema;
	}

	/**
	 * Set Value
	 * @param tema {@link SmpadataMensajeCreateParameter#tema}
	 */
	public void setTema(String tema) {
		this.tema = tema;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataMensajeCreateParameter#asunto}
	 */
	public String getAsunto() {
		return asunto;
	}

	/**
	 * Set Value
	 * @param asunto {@link SmpadataMensajeCreateParameter#asunto}
	 */
	public void setAsunto(String asunto) {
		this.asunto = asunto;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataMensajeCreateParameter#contenido}
	 */
	public String getContenido() {
		return contenido;
	}

	/**
	 * Set Value
	 * @param contenido {@link SmpadataMensajeCreateParameter#contenido}
	 */
	public void setContenido(String contenido) {
		this.contenido = contenido;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataMensajeCreateParameter#fechaEnvio}
	 */
	public LocalDateTime getFechaEnvio() {
		return fechaEnvio;
	}

	/**
	 * Set Value
	 * @param fechaEnvio {@link SmpadataMensajeCreateParameter#fechaEnvio}
	 */
	public void setFechaEnvio(LocalDateTime fechaEnvio) {
		this.fechaEnvio = fechaEnvio;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataMensajeCreateParameter#usuarioCreacion}
	 */
	public String getUsuarioCreacion() {
		return usuarioCreacion;
	}

	/**
	 * Set Value
	 * @param usuarioCreacion {@link SmpadataMensajeCreateParameter#usuarioCreacion}
	 */
	public void setUsuarioCreacion(String usuarioCreacion) {
		this.usuarioCreacion = usuarioCreacion;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
