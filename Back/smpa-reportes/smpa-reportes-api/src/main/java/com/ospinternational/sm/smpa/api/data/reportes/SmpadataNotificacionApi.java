package com.ospinternational.sm.smpa.api.data.reportes;

import java.time.LocalDateTime;
import java.io.Serializable;
import com.ospinternational.sm.smpa.api.data.enums.reportes.SmpadataTipoNotificacionApi;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Notificacion
 * @author OSP International
 *
 */
public class SmpadataNotificacionApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Mensaje */
	private SmpadataMensajeApi mensaje;

	/** Tipo notificación */
	private SmpadataTipoNotificacionApi tipoNotificacion;

	/** Usuario */
	private Long usuarioId;

	/** Correo o Email */
	private String correo;

	/** Fecha */
	private LocalDateTime fecha;

	/** Entregado */
	private Boolean entregado;

	/** Fecha Entregado */
	private LocalDateTime fechaEntregado;

	/** Leido */
	private Boolean leido;

	/** Fecha Leido */
	private LocalDateTime fechaLeido;

	/** Mensajes del sistema */
	private String log;


	/**
	 * Get Value
	 * @return {@link SmpadataNotificacionApi#mensaje}
	 */
	public SmpadataMensajeApi getMensaje() {
		return mensaje;
	}

	/**
	 * Set Value
	 * @param mensaje {@link SmpadataNotificacionApi#mensaje}
	 */
	public void setMensaje(SmpadataMensajeApi mensaje) {
		this.mensaje = mensaje;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataNotificacionApi#tipoNotificacion}
	 */
	public SmpadataTipoNotificacionApi getTipoNotificacion() {
		return tipoNotificacion;
	}

	/**
	 * Set Value
	 * @param tipoNotificacion {@link SmpadataNotificacionApi#tipoNotificacion}
	 */
	public void setTipoNotificacion(SmpadataTipoNotificacionApi tipoNotificacion) {
		this.tipoNotificacion = tipoNotificacion;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataNotificacionApi#usuarioId}
	 */
	public Long getUsuarioId() {
		return usuarioId;
	}

	/**
	 * Set Value
	 * @param usuarioId {@link SmpadataNotificacionApi#usuarioId}
	 */
	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataNotificacionApi#correo}
	 */
	public String getCorreo() {
		return correo;
	}

	/**
	 * Set Value
	 * @param correo {@link SmpadataNotificacionApi#correo}
	 */
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataNotificacionApi#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpadataNotificacionApi#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataNotificacionApi#entregado}
	 */
	public Boolean getEntregado() {
		return entregado;
	}

	/**
	 * Set Value
	 * @param entregado {@link SmpadataNotificacionApi#entregado}
	 */
	public void setEntregado(Boolean entregado) {
		this.entregado = entregado;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataNotificacionApi#fechaEntregado}
	 */
	public LocalDateTime getFechaEntregado() {
		return fechaEntregado;
	}

	/**
	 * Set Value
	 * @param fechaEntregado {@link SmpadataNotificacionApi#fechaEntregado}
	 */
	public void setFechaEntregado(LocalDateTime fechaEntregado) {
		this.fechaEntregado = fechaEntregado;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataNotificacionApi#leido}
	 */
	public Boolean getLeido() {
		return leido;
	}

	/**
	 * Set Value
	 * @param leido {@link SmpadataNotificacionApi#leido}
	 */
	public void setLeido(Boolean leido) {
		this.leido = leido;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataNotificacionApi#fechaLeido}
	 */
	public LocalDateTime getFechaLeido() {
		return fechaLeido;
	}

	/**
	 * Set Value
	 * @param fechaLeido {@link SmpadataNotificacionApi#fechaLeido}
	 */
	public void setFechaLeido(LocalDateTime fechaLeido) {
		this.fechaLeido = fechaLeido;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataNotificacionApi#log}
	 */
	public String getLog() {
		return log;
	}

	/**
	 * Set Value
	 * @param log {@link SmpadataNotificacionApi#log}
	 */
	public void setLog(String log) {
		this.log = log;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmpadataNotificacionApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpadataNotificacionApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpadataNotificacionApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpadataNotificacionApi#canDelete}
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
		SmpadataNotificacionApi other = (SmpadataNotificacionApi) obj;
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
		builder.append("NotificacionApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
