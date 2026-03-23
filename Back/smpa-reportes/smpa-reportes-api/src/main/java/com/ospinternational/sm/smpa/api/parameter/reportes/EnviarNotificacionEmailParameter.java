package com.ospinternational.sm.smpa.api.parameter.reportes;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.util.List;
import java.time.LocalDateTime;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion EnviarNotificacionEmailParameter 
 * @author OSP International
 *
 */
public class EnviarNotificacionEmailParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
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
	
	private List<String> correos;

	public String getTema() {
		return tema;
	}

	public void setTema(String tema) {
		this.tema = tema;
	}

	public String getAsunto() {
		return asunto;
	}

	public void setAsunto(String asunto) {
		this.asunto = asunto;
	}

	public String getContenido() {
		return contenido;
	}

	public void setContenido(String contenido) {
		this.contenido = contenido;
	}

	public LocalDateTime getFechaEnvio() {
		return fechaEnvio;
	}

	public void setFechaEnvio(LocalDateTime fechaEnvio) {
		this.fechaEnvio = fechaEnvio;
	}

	public String getUsuarioCreacion() {
		return usuarioCreacion;
	}

	public void setUsuarioCreacion(String usuarioCreacion) {
		this.usuarioCreacion = usuarioCreacion;
	}

	public List<String> getCorreos() {
		return correos;
	}

	public void setCorreos(List<String> correos) {
		this.correos = correos;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
