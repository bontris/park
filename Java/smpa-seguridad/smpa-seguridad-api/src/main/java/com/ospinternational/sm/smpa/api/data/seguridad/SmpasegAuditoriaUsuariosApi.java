package com.ospinternational.sm.smpa.api.data.seguridad;

import java.io.Serializable;
import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegAccionApi;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad AuditoriaUsuarios
 * @author OSP International
 *
 */
public class SmpasegAuditoriaUsuariosApi implements Serializable {

	private static final long serialVersionUID = 1L;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Acción realizada por el usuario */
	private SmpasegAccionApi accion;

	/** Fecha de accion */
	private LocalDateTime fecha;

	/** Usuario */
	private SmpasegUsuarioApi usuario;

	/** Detalle */
	private String detalle;


	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuariosApi#accion}
	 */
	public SmpasegAccionApi getAccion() {
		return accion;
	}

	/**
	 * Set Value
	 * @param accion {@link SmpasegAuditoriaUsuariosApi#accion}
	 */
	public void setAccion(SmpasegAccionApi accion) {
		this.accion = accion;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuariosApi#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpasegAuditoriaUsuariosApi#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuariosApi#usuario}
	 */
	public SmpasegUsuarioApi getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpasegAuditoriaUsuariosApi#usuario}
	 */
	public void setUsuario(SmpasegUsuarioApi usuario) {
		this.usuario = usuario;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuariosApi#detalle}
	 */
	public String getDetalle() {
		return detalle;
	}

	/**
	 * Set Value
	 * @param detalle {@link SmpasegAuditoriaUsuariosApi#detalle}
	 */
	public void setDetalle(String detalle) {
		this.detalle = detalle;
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
	 * @return {@link SmpasegAuditoriaUsuariosApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpasegAuditoriaUsuariosApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpasegAuditoriaUsuariosApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpasegAuditoriaUsuariosApi#canDelete}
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
		SmpasegAuditoriaUsuariosApi other = (SmpasegAuditoriaUsuariosApi) obj;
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
		builder.append("AuditoriaUsuariosApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
