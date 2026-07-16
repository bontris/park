package com.ospinternational.sm.smpa.api.data.seguridad;

import java.io.Serializable;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegCategoriaRolApi;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Organizacion
 * @author OSP International
 *
 */
public class SmpasegOrganizacionApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	private String codigo;

	/** Nombre */
	private String nombre;

	/** Categoria Organizacion - Debe coincidrr con los roles */
	private SmpasegCategoriaRolApi categoria;

	/** Categoria del taller. Permite crear listas de repuestos */
	private SmpasegCategoriaTallerApi categoriaTaller;

	/** Ruta para descargar logo */
	private String logo;

	/** Email contacto */
	private String email;

	/** Direccion */
	private String direccion;

	/** NIT */
	private String nit;

	/** Observaciones */
	private String observaciones;

	/** Correos Notificación */
	private String correosNotificacion;


	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacionApi#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpasegOrganizacionApi#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacionApi#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpasegOrganizacionApi#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacionApi#categoria}
	 */
	public SmpasegCategoriaRolApi getCategoria() {
		return categoria;
	}

	/**
	 * Set Value
	 * @param categoria {@link SmpasegOrganizacionApi#categoria}
	 */
	public void setCategoria(SmpasegCategoriaRolApi categoria) {
		this.categoria = categoria;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacionApi#categoriaTaller}
	 */
	public SmpasegCategoriaTallerApi getCategoriaTaller() {
		return categoriaTaller;
	}

	/**
	 * Set Value
	 * @param categoriaTaller {@link SmpasegOrganizacionApi#categoriaTaller}
	 */
	public void setCategoriaTaller(SmpasegCategoriaTallerApi categoriaTaller) {
		this.categoriaTaller = categoriaTaller;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacionApi#logo}
	 */
	public String getLogo() {
		return logo;
	}

	/**
	 * Set Value
	 * @param logo {@link SmpasegOrganizacionApi#logo}
	 */
	public void setLogo(String logo) {
		this.logo = logo;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacionApi#email}
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Set Value
	 * @param email {@link SmpasegOrganizacionApi#email}
	 */
	public void setEmail(String email) {
		this.email = email;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacionApi#direccion}
	 */
	public String getDireccion() {
		return direccion;
	}

	/**
	 * Set Value
	 * @param direccion {@link SmpasegOrganizacionApi#direccion}
	 */
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacionApi#nit}
	 */
	public String getNit() {
		return nit;
	}

	/**
	 * Set Value
	 * @param nit {@link SmpasegOrganizacionApi#nit}
	 */
	public void setNit(String nit) {
		this.nit = nit;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacionApi#observaciones}
	 */
	public String getObservaciones() {
		return observaciones;
	}

	/**
	 * Set Value
	 * @param observaciones {@link SmpasegOrganizacionApi#observaciones}
	 */
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacionApi#correosNotificacion}
	 */
	public String getCorreosNotificacion() {
		return correosNotificacion;
	}

	/**
	 * Set Value
	 * @param correosNotificacion {@link SmpasegOrganizacionApi#correosNotificacion}
	 */
	public void setCorreosNotificacion(String correosNotificacion) {
		this.correosNotificacion = correosNotificacion;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmpasegOrganizacionApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpasegOrganizacionApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpasegOrganizacionApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpasegOrganizacionApi#canDelete}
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
		SmpasegOrganizacionApi other = (SmpasegOrganizacionApi) obj;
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
		builder.append("OrganizacionApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
