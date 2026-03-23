package com.ospinternational.sm.smpa.api.data.reportes;

import java.io.Serializable;
import java.time.LocalDateTime;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Mensaje
 * @author OSP International
 *
 */
public class SmpadataMensajeApi implements Serializable {

	private static final long serialVersionUID = 1L;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Tema */
	private SmpadataTemaApi tema;

	/** Asunto */
	private String asunto;

	/** Contenido */
	private String contenido;

	/** Fecha Envio */
	private LocalDateTime fechaEnvio;

	/** Fecha Creación */
	private LocalDateTime creacion;

	/** Usuario Creación */
	private String usuarioCreacion;

	/** Procesado */
	private Boolean procesado;


	/**
	 * Get Value
	 * @return {@link SmpadataMensajeApi#tema}
	 */
	public SmpadataTemaApi getTema() {
		return tema;
	}

	/**
	 * Set Value
	 * @param tema {@link SmpadataMensajeApi#tema}
	 */
	public void setTema(SmpadataTemaApi tema) {
		this.tema = tema;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataMensajeApi#asunto}
	 */
	public String getAsunto() {
		return asunto;
	}

	/**
	 * Set Value
	 * @param asunto {@link SmpadataMensajeApi#asunto}
	 */
	public void setAsunto(String asunto) {
		this.asunto = asunto;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataMensajeApi#contenido}
	 */
	public String getContenido() {
		return contenido;
	}

	/**
	 * Set Value
	 * @param contenido {@link SmpadataMensajeApi#contenido}
	 */
	public void setContenido(String contenido) {
		this.contenido = contenido;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataMensajeApi#fechaEnvio}
	 */
	public LocalDateTime getFechaEnvio() {
		return fechaEnvio;
	}

	/**
	 * Set Value
	 * @param fechaEnvio {@link SmpadataMensajeApi#fechaEnvio}
	 */
	public void setFechaEnvio(LocalDateTime fechaEnvio) {
		this.fechaEnvio = fechaEnvio;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataMensajeApi#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpadataMensajeApi#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataMensajeApi#usuarioCreacion}
	 */
	public String getUsuarioCreacion() {
		return usuarioCreacion;
	}

	/**
	 * Set Value
	 * @param usuarioCreacion {@link SmpadataMensajeApi#usuarioCreacion}
	 */
	public void setUsuarioCreacion(String usuarioCreacion) {
		this.usuarioCreacion = usuarioCreacion;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataMensajeApi#procesado}
	 */
	public Boolean getProcesado() {
		return procesado;
	}

	/**
	 * Set Value
	 * @param procesado {@link SmpadataMensajeApi#procesado}
	 */
	public void setProcesado(Boolean procesado) {
		this.procesado = procesado;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */
	 
	 
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;


	/**
	 * @return {@link SmpadataMensajeApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpadataMensajeApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpadataMensajeApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpadataMensajeApi#canDelete}
	 */
	public void setCanDelete(Boolean canDelete) {
		this.canDelete = canDelete;
	}

	/*
	 * ********************************************************************************************
	 * 
	 * ********************************************************************************************
	 */	
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SmpadataMensajeApi other = (SmpadataMensajeApi) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("MensajeApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
