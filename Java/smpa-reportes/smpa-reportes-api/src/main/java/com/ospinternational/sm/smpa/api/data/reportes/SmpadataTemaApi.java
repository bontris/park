package com.ospinternational.sm.smpa.api.data.reportes;

import java.io.Serializable;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Tema
 * @author OSP International
 *
 */
public class SmpadataTemaApi implements Serializable {

	private static final long serialVersionUID = 1L;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Código */
	private String codigo;

	/** Nombre */
	private String nombre;

	/** Habilitado */
	private Boolean habilitado;

	/** habilitadoPerfilAdministrador */
	private Boolean habilitadoPerfilAdministrador;

	/** habilitadoPerfilSupervisor */
	private Boolean habilitadoPerfilSupervisor;

	/** habilitadoPerfilEntidad */
	private Boolean habilitadoPerfilEntidad;

	/** habilitadoPerfilTaller */
	private Boolean habilitadoPerfilTaller;

	/** Habilitado Email */
	private Boolean habilitadoEmail;


	/**
	 * Get Value
	 * @return {@link SmpadataTemaApi#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpadataTemaApi#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataTemaApi#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpadataTemaApi#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataTemaApi#habilitado}
	 */
	public Boolean getHabilitado() {
		return habilitado;
	}

	/**
	 * Set Value
	 * @param habilitado {@link SmpadataTemaApi#habilitado}
	 */
	public void setHabilitado(Boolean habilitado) {
		this.habilitado = habilitado;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataTemaApi#habilitadoPerfilAdministrador}
	 */
	public Boolean getHabilitadoPerfilAdministrador() {
		return habilitadoPerfilAdministrador;
	}

	/**
	 * Set Value
	 * @param habilitadoPerfilAdministrador {@link SmpadataTemaApi#habilitadoPerfilAdministrador}
	 */
	public void setHabilitadoPerfilAdministrador(Boolean habilitadoPerfilAdministrador) {
		this.habilitadoPerfilAdministrador = habilitadoPerfilAdministrador;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataTemaApi#habilitadoPerfilSupervisor}
	 */
	public Boolean getHabilitadoPerfilSupervisor() {
		return habilitadoPerfilSupervisor;
	}

	/**
	 * Set Value
	 * @param habilitadoPerfilSupervisor {@link SmpadataTemaApi#habilitadoPerfilSupervisor}
	 */
	public void setHabilitadoPerfilSupervisor(Boolean habilitadoPerfilSupervisor) {
		this.habilitadoPerfilSupervisor = habilitadoPerfilSupervisor;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataTemaApi#habilitadoPerfilEntidad}
	 */
	public Boolean getHabilitadoPerfilEntidad() {
		return habilitadoPerfilEntidad;
	}

	/**
	 * Set Value
	 * @param habilitadoPerfilEntidad {@link SmpadataTemaApi#habilitadoPerfilEntidad}
	 */
	public void setHabilitadoPerfilEntidad(Boolean habilitadoPerfilEntidad) {
		this.habilitadoPerfilEntidad = habilitadoPerfilEntidad;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataTemaApi#habilitadoPerfilTaller}
	 */
	public Boolean getHabilitadoPerfilTaller() {
		return habilitadoPerfilTaller;
	}

	/**
	 * Set Value
	 * @param habilitadoPerfilTaller {@link SmpadataTemaApi#habilitadoPerfilTaller}
	 */
	public void setHabilitadoPerfilTaller(Boolean habilitadoPerfilTaller) {
		this.habilitadoPerfilTaller = habilitadoPerfilTaller;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataTemaApi#habilitadoEmail}
	 */
	public Boolean getHabilitadoEmail() {
		return habilitadoEmail;
	}

	/**
	 * Set Value
	 * @param habilitadoEmail {@link SmpadataTemaApi#habilitadoEmail}
	 */
	public void setHabilitadoEmail(Boolean habilitadoEmail) {
		this.habilitadoEmail = habilitadoEmail;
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
	 * @return {@link SmpadataTemaApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpadataTemaApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpadataTemaApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpadataTemaApi#canDelete}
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
		SmpadataTemaApi other = (SmpadataTemaApi) obj;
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
		builder.append("TemaApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
