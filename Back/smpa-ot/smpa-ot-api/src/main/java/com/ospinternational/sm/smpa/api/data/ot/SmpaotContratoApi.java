package com.ospinternational.sm.smpa.api.data.ot;

import java.time.LocalDate;
import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Contrato
 * @author OSP International
 *
 */
public class SmpaotContratoApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	private String codigo;

	/** Descripción del contrato */
	private String descripcion;

	/** Inicio contrato */
	private LocalDate fechaInicio;

	/** Fecha fin del contrato */
	private LocalDate fechaFin;

	/** Contrato activo */
	private Boolean activo;

	/** Correos Notificación */
	private String correosNotificacion;


	/**
	 * Get Value
	 * @return {@link SmpaotContratoApi#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpaotContratoApi#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotContratoApi#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpaotContratoApi#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotContratoApi#fechaInicio}
	 */
	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	/**
	 * Set Value
	 * @param fechaInicio {@link SmpaotContratoApi#fechaInicio}
	 */
	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotContratoApi#fechaFin}
	 */
	public LocalDate getFechaFin() {
		return fechaFin;
	}

	/**
	 * Set Value
	 * @param fechaFin {@link SmpaotContratoApi#fechaFin}
	 */
	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotContratoApi#activo}
	 */
	public Boolean getActivo() {
		return activo;
	}

	/**
	 * Set Value
	 * @param activo {@link SmpaotContratoApi#activo}
	 */
	public void setActivo(Boolean activo) {
		this.activo = activo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotContratoApi#correosNotificacion}
	 */
	public String getCorreosNotificacion() {
		return correosNotificacion;
	}

	/**
	 * Set Value
	 * @param correosNotificacion {@link SmpaotContratoApi#correosNotificacion}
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
	 * @return {@link SmpaotContratoApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpaotContratoApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpaotContratoApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpaotContratoApi#canDelete}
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
		SmpaotContratoApi other = (SmpaotContratoApi) obj;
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
		builder.append("ContratoApi [id=").append(id)
		.append(", codigo=").append(codigo)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
