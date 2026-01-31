package com.ospinternational.sm.smpa.api.data.seguridad;

import java.io.Serializable;
import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegCategoriaRolApi;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Rol
 * @author OSP International
 *
 */
public class SmpasegRolApi implements Serializable {

	private static final long serialVersionUID = 1L;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo del Rol */
	private String codigo;

	/** Nombre del rol de usuario */
	private String nombre;

	/** Categoria */
	private SmpasegCategoriaRolApi categoria;

	/** Nivel de jerarquia */
	private Integer nivel;

	/** Descripción del Rol */
	private String descripcion;

	/** fecha ultimo cambio en el registro */
	private LocalDateTime ultimoCambio;

	/** Fecha de Creación */
	private LocalDateTime creacion;


	/**
	 * Get Value
	 * @return {@link SmpasegRolApi#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpasegRolApi#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegRolApi#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpasegRolApi#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegRolApi#categoria}
	 */
	public SmpasegCategoriaRolApi getCategoria() {
		return categoria;
	}

	/**
	 * Set Value
	 * @param categoria {@link SmpasegRolApi#categoria}
	 */
	public void setCategoria(SmpasegCategoriaRolApi categoria) {
		this.categoria = categoria;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegRolApi#nivel}
	 */
	public Integer getNivel() {
		return nivel;
	}

	/**
	 * Set Value
	 * @param nivel {@link SmpasegRolApi#nivel}
	 */
	public void setNivel(Integer nivel) {
		this.nivel = nivel;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegRolApi#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpasegRolApi#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegRolApi#ultimoCambio}
	 */
	public LocalDateTime getUltimoCambio() {
		return ultimoCambio;
	}

	/**
	 * Set Value
	 * @param ultimoCambio {@link SmpasegRolApi#ultimoCambio}
	 */
	public void setUltimoCambio(LocalDateTime ultimoCambio) {
		this.ultimoCambio = ultimoCambio;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegRolApi#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpasegRolApi#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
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
	 * @return {@link SmpasegRolApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpasegRolApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpasegRolApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpasegRolApi#canDelete}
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
		SmpasegRolApi other = (SmpasegRolApi) obj;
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
		builder.append("RolApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
