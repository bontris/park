package com.ospinternational.sm.smpa.api.data.reportes;

import java.io.Serializable;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad SuscripcionTema
 * @author OSP International
 *
 */
public class SmpadataSuscripcionTemaApi implements Serializable {

	private static final long serialVersionUID = 1L;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Tema */
	private SmpadataTemaApi tema;

	/** Usuario */
	private Long usuarioId;


	/**
	 * Get Value
	 * @return {@link SmpadataSuscripcionTemaApi#tema}
	 */
	public SmpadataTemaApi getTema() {
		return tema;
	}

	/**
	 * Set Value
	 * @param tema {@link SmpadataSuscripcionTemaApi#tema}
	 */
	public void setTema(SmpadataTemaApi tema) {
		this.tema = tema;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataSuscripcionTemaApi#usuarioId}
	 */
	public Long getUsuarioId() {
		return usuarioId;
	}

	/**
	 * Set Value
	 * @param usuarioId {@link SmpadataSuscripcionTemaApi#usuarioId}
	 */
	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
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
	 * @return {@link SmpadataSuscripcionTemaApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpadataSuscripcionTemaApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpadataSuscripcionTemaApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpadataSuscripcionTemaApi#canDelete}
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
		SmpadataSuscripcionTemaApi other = (SmpadataSuscripcionTemaApi) obj;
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
		builder.append("SuscripcionTemaApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
