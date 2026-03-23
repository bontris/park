package com.ospinternational.sm.smpa.api.data.seguridad;

import java.time.LocalDateTime;
import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad PermisoRol
 * @author OSP International
 *
 */
public class SmpasegPermisoRolApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Relacion de Rol con la entidad - SMPA */
	private SmpasegRolApi rol;

	/** Permiso */
	private SmpasegPermisoApi permiso;

	/** Fecha de creación del permiso asociado al rol */
	private LocalDateTime fechaCreacion;


	/**
	 * Get Value
	 * @return {@link SmpasegPermisoRolApi#rol}
	 */
	public SmpasegRolApi getRol() {
		return rol;
	}

	/**
	 * Set Value
	 * @param rol {@link SmpasegPermisoRolApi#rol}
	 */
	public void setRol(SmpasegRolApi rol) {
		this.rol = rol;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegPermisoRolApi#permiso}
	 */
	public SmpasegPermisoApi getPermiso() {
		return permiso;
	}

	/**
	 * Set Value
	 * @param permiso {@link SmpasegPermisoRolApi#permiso}
	 */
	public void setPermiso(SmpasegPermisoApi permiso) {
		this.permiso = permiso;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegPermisoRolApi#fechaCreacion}
	 */
	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	/**
	 * Set Value
	 * @param fechaCreacion {@link SmpasegPermisoRolApi#fechaCreacion}
	 */
	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmpasegPermisoRolApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpasegPermisoRolApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpasegPermisoRolApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpasegPermisoRolApi#canDelete}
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
		SmpasegPermisoRolApi other = (SmpasegPermisoRolApi) obj;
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
		builder.append("PermisoRolApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
