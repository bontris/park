package com.ospinternational.sm.smpa.api.data.parametros;

import java.time.LocalDate;
import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Festivos
 * @author OSP International
 *
 */
public class SmpaparFestivosApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** codigo dia festivo */
	private String codigo;

	/** Fecha */
	private LocalDate fecha;

	/** Descripción del dia festivo */
	private String descripcion;


	/**
	 * Get Value
	 * @return {@link SmpaparFestivosApi#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpaparFestivosApi#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaparFestivosApi#fecha}
	 */
	public LocalDate getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpaparFestivosApi#fecha}
	 */
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	/**
	 * Get Value
	 * @return {@link SmpaparFestivosApi#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpaparFestivosApi#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmpaparFestivosApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpaparFestivosApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpaparFestivosApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpaparFestivosApi#canDelete}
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
		SmpaparFestivosApi other = (SmpaparFestivosApi) obj;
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
		builder.append("FestivosApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
