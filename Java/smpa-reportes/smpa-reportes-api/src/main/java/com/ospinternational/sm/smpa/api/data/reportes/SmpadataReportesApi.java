package com.ospinternational.sm.smpa.api.data.reportes;

import java.time.LocalDateTime;
import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Reportes
 * @author OSP International
 *
 */
public class SmpadataReportesApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Tipo de reporte */
	private String tipo;

	/** Filtros o parametros del reportes */
	private String parametros;

	/** Codigo unico del reporte */
	private String codigo;

	/** fecha creación del reporte */
	private LocalDateTime creacion;

	/** Porcentaje de avance del reporte */
	private Integer avance;

	/** Codigo del Archivo en Media */
	private String codigoMedia;

	/** Mensaje de error en caso de que ocurra */
	private String error;


	/**
	 * Get Value
	 * @return {@link SmpadataReportesApi#tipo}
	 */
	public String getTipo() {
		return tipo;
	}

	/**
	 * Set Value
	 * @param tipo {@link SmpadataReportesApi#tipo}
	 */
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataReportesApi#parametros}
	 */
	public String getParametros() {
		return parametros;
	}

	/**
	 * Set Value
	 * @param parametros {@link SmpadataReportesApi#parametros}
	 */
	public void setParametros(String parametros) {
		this.parametros = parametros;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataReportesApi#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpadataReportesApi#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataReportesApi#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpadataReportesApi#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataReportesApi#avance}
	 */
	public Integer getAvance() {
		return avance;
	}

	/**
	 * Set Value
	 * @param avance {@link SmpadataReportesApi#avance}
	 */
	public void setAvance(Integer avance) {
		this.avance = avance;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataReportesApi#codigoMedia}
	 */
	public String getCodigoMedia() {
		return codigoMedia;
	}

	/**
	 * Set Value
	 * @param codigoMedia {@link SmpadataReportesApi#codigoMedia}
	 */
	public void setCodigoMedia(String codigoMedia) {
		this.codigoMedia = codigoMedia;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataReportesApi#error}
	 */
	public String getError() {
		return error;
	}

	/**
	 * Set Value
	 * @param error {@link SmpadataReportesApi#error}
	 */
	public void setError(String error) {
		this.error = error;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmpadataReportesApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpadataReportesApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpadataReportesApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpadataReportesApi#canDelete}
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
		SmpadataReportesApi other = (SmpadataReportesApi) obj;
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
		builder.append("ReportesApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
