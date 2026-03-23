package com.ospinternational.sm.smpa.api.data.ot;

import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad TipoMantenimiento
 * @author OSP International
 *
 */
public class SmpaotTipoMantenimientoApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	private String codigo;

	/** Nombre o descripcion */
	private String nombre;

	/** Dias Ans En Proceso */
	private Integer ansEnProceso;


	/**
	 * Get Value
	 * @return {@link SmpaotTipoMantenimientoApi#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpaotTipoMantenimientoApi#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotTipoMantenimientoApi#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpaotTipoMantenimientoApi#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotTipoMantenimientoApi#ansEnProceso}
	 */
	public Integer getAnsEnProceso() {
		return ansEnProceso;
	}

	/**
	 * Set Value
	 * @param ansEnProceso {@link SmpaotTipoMantenimientoApi#ansEnProceso}
	 */
	public void setAnsEnProceso(Integer ansEnProceso) {
		this.ansEnProceso = ansEnProceso;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmpaotTipoMantenimientoApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpaotTipoMantenimientoApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpaotTipoMantenimientoApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpaotTipoMantenimientoApi#canDelete}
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
		SmpaotTipoMantenimientoApi other = (SmpaotTipoMantenimientoApi) obj;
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
		builder.append("TipoMantenimientoApi [id=").append(id)
		.append(", nombre=").append(nombre)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
