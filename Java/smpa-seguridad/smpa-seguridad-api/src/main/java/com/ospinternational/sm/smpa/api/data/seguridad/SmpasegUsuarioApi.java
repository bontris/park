package com.ospinternational.sm.smpa.api.data.seguridad;

import java.io.Serializable;
import java.time.LocalDateTime;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Usuario
 * @author OSP International
 *
 */
public class SmpasegUsuarioApi implements Serializable {

	private static final long serialVersionUID = 1L;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Correo Electronico que corresponde al nombre de usuario */
	private String email;

	/** Rol asignado al usuario */
	private SmpasegRolApi rol;

	/** Organizacion o Empresa */
	private SmpasegOrganizacionApi organizacion;

	/** Contraseña */
	private String password;

	/** Desactivar/Activar Usuario: checkbox. */
	private Boolean habilitar;

	/** Nombre del Usuario */
	private String nombre;

	/** Apellidos del usuario */
	private String apellidos;

	/** Numero de celular del usuario */
	private String celular;

	/** Fecha Expiracion de contraseña */
	private LocalDateTime expiraPassword;

	/** Fecha de Actualizacion */
	private LocalDateTime fechaActualizacion;

	/** Fecha de creacion */
	private LocalDateTime fechaCreacion;

	/** Area de la compañia a la que pertenece el usuario */
	private String area;

	/** Dominio o Tenant */
	private SmpasegDominioApi dominio;

	/** Key para notificaciones push */
	private String pushKey;


	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#email}
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Set Value
	 * @param email {@link SmpasegUsuarioApi#email}
	 */
	public void setEmail(String email) {
		this.email = email;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#rol}
	 */
	public SmpasegRolApi getRol() {
		return rol;
	}

	/**
	 * Set Value
	 * @param rol {@link SmpasegUsuarioApi#rol}
	 */
	public void setRol(SmpasegRolApi rol) {
		this.rol = rol;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#organizacion}
	 */
	public SmpasegOrganizacionApi getOrganizacion() {
		return organizacion;
	}

	/**
	 * Set Value
	 * @param organizacion {@link SmpasegUsuarioApi#organizacion}
	 */
	public void setOrganizacion(SmpasegOrganizacionApi organizacion) {
		this.organizacion = organizacion;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#password}
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * Set Value
	 * @param password {@link SmpasegUsuarioApi#password}
	 */
	public void setPassword(String password) {
		this.password = password;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#habilitar}
	 */
	public Boolean getHabilitar() {
		return habilitar;
	}

	/**
	 * Set Value
	 * @param habilitar {@link SmpasegUsuarioApi#habilitar}
	 */
	public void setHabilitar(Boolean habilitar) {
		this.habilitar = habilitar;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpasegUsuarioApi#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#apellidos}
	 */
	public String getApellidos() {
		return apellidos;
	}

	/**
	 * Set Value
	 * @param apellidos {@link SmpasegUsuarioApi#apellidos}
	 */
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#celular}
	 */
	public String getCelular() {
		return celular;
	}

	/**
	 * Set Value
	 * @param celular {@link SmpasegUsuarioApi#celular}
	 */
	public void setCelular(String celular) {
		this.celular = celular;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#expiraPassword}
	 */
	public LocalDateTime getExpiraPassword() {
		return expiraPassword;
	}

	/**
	 * Set Value
	 * @param expiraPassword {@link SmpasegUsuarioApi#expiraPassword}
	 */
	public void setExpiraPassword(LocalDateTime expiraPassword) {
		this.expiraPassword = expiraPassword;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#fechaActualizacion}
	 */
	public LocalDateTime getFechaActualizacion() {
		return fechaActualizacion;
	}

	/**
	 * Set Value
	 * @param fechaActualizacion {@link SmpasegUsuarioApi#fechaActualizacion}
	 */
	public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#fechaCreacion}
	 */
	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	/**
	 * Set Value
	 * @param fechaCreacion {@link SmpasegUsuarioApi#fechaCreacion}
	 */
	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#area}
	 */
	public String getArea() {
		return area;
	}

	/**
	 * Set Value
	 * @param area {@link SmpasegUsuarioApi#area}
	 */
	public void setArea(String area) {
		this.area = area;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#dominio}
	 */
	public SmpasegDominioApi getDominio() {
		return dominio;
	}

	/**
	 * Set Value
	 * @param dominio {@link SmpasegUsuarioApi#dominio}
	 */
	public void setDominio(SmpasegDominioApi dominio) {
		this.dominio = dominio;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuarioApi#pushKey}
	 */
	public String getPushKey() {
		return pushKey;
	}

	/**
	 * Set Value
	 * @param pushKey {@link SmpasegUsuarioApi#pushKey}
	 */
	public void setPushKey(String pushKey) {
		this.pushKey = pushKey;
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
	 * @return {@link SmpasegUsuarioApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpasegUsuarioApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpasegUsuarioApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpasegUsuarioApi#canDelete}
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
		SmpasegUsuarioApi other = (SmpasegUsuarioApi) obj;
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
		builder.append("UsuarioApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
