package com.ospinternational.sm.smpa.api.data.repuestos;

import java.io.Serializable;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Servicio
 * @author OSP International
 *
 */
public class SmparepServicioApi implements Serializable {

	private static final long serialVersionUID = 1L;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	private String codigo;

	/** Nombre */
	private String nombre;

	/** Sistema */
	private SmparepSistemaApi sistema;

	/** Subsistema */
	private SmparepSubsistemaApi subsistema;

	/** Precio Unidad */
	private Double precio;

	/** Porcentaje IVA */
	private Double porcentajeIva;


	/**
	 * Get Value
	 * @return {@link SmparepServicioApi#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmparepServicioApi#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmparepServicioApi#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmparepServicioApi#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * Get Value
	 * @return {@link SmparepServicioApi#sistema}
	 */
	public SmparepSistemaApi getSistema() {
		return sistema;
	}

	/**
	 * Set Value
	 * @param sistema {@link SmparepServicioApi#sistema}
	 */
	public void setSistema(SmparepSistemaApi sistema) {
		this.sistema = sistema;
	}
	/**
	 * Get Value
	 * @return {@link SmparepServicioApi#subsistema}
	 */
	public SmparepSubsistemaApi getSubsistema() {
		return subsistema;
	}

	/**
	 * Set Value
	 * @param subsistema {@link SmparepServicioApi#subsistema}
	 */
	public void setSubsistema(SmparepSubsistemaApi subsistema) {
		this.subsistema = subsistema;
	}
	/**
	 * Get Value
	 * @return {@link SmparepServicioApi#precio}
	 */
	public Double getPrecio() {
		return precio;
	}

	/**
	 * Set Value
	 * @param precio {@link SmparepServicioApi#precio}
	 */
	public void setPrecio(Double precio) {
		this.precio = precio;
	}
	/**
	 * Get Value
	 * @return {@link SmparepServicioApi#porcentajeIva}
	 */
	public Double getPorcentajeIva() {
		return porcentajeIva;
	}

	/**
	 * Set Value
	 * @param porcentajeIva {@link SmparepServicioApi#porcentajeIva}
	 */
	public void setPorcentajeIva(Double porcentajeIva) {
		this.porcentajeIva = porcentajeIva;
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
	 * @return {@link SmparepServicioApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmparepServicioApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmparepServicioApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmparepServicioApi#canDelete}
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
		SmparepServicioApi other = (SmparepServicioApi) obj;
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
		builder.append("ServicioApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
