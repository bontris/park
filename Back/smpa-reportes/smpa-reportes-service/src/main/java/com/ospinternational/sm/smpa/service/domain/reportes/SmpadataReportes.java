package com.ospinternational.sm.smpa.service.domain.reportes;

import javax.persistence.Table;
import javax.persistence.SequenceGenerator;
import javax.persistence.Index;
import javax.persistence.Id;
import javax.persistence.GenerationType;
import javax.persistence.GeneratedValue;
import javax.persistence.Entity;
import javax.persistence.Convert;
import javax.persistence.Column;
import java.time.LocalDateTime;
import java.io.Serializable;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.service.converter.common.LocalDateTimePersistenceConverter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Tabla para guardar y controlar la generación de reportes
*/
@Entity
@Table( name = "smpadata_reportes"
		, indexes = {
			@Index(columnList = "s_tipo",name="smpadata_reportes_tipo")
			,@Index(columnList = "s_codigo",name="smpadata_reportes_codigo")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpadata_reportes_seq", allocationSize = 1)
public class SmpadataReportes implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Tipo de reporte */
	@Column (name="s_tipo", nullable = true)
	private String tipo;

	/** Filtros o parametros del reportes */
	@Column (name="s_parametros", nullable = true, columnDefinition = "TEXT")
	private String parametros;

	/** Codigo unico del reporte */
	@Column (name="s_codigo", nullable = true)
	private String codigo;

	/** fecha creación del reporte */
	@Column (name="d_creacion", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime creacion;

	/** Porcentaje de avance del reporte */
	@Column (name="n_avance", nullable = true)
	private Integer avance;

	/** Codigo del Archivo en Media */
	@Column (name="s_codigomedia", nullable = true)
	private String codigoMedia;

	/** Mensaje de error en caso de que ocurra */
	@Column (name="s_error", nullable = true)
	private String error;

	public SmpadataReportes() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Reportes [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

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
		SmpadataReportes other = (SmpadataReportes) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataReportes#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpadataReportes#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataReportes#tipo}
	 */
	public String getTipo() {
		return tipo;
	}

	/**
	 * Set Value
	 * @param tipo {@link SmpadataReportes#tipo}
	 */
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataReportes#parametros}
	 */
	public String getParametros() {
		return parametros;
	}

	/**
	 * Set Value
	 * @param parametros {@link SmpadataReportes#parametros}
	 */
	public void setParametros(String parametros) {
		this.parametros = parametros;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataReportes#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpadataReportes#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataReportes#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpadataReportes#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataReportes#avance}
	 */
	public Integer getAvance() {
		return avance;
	}

	/**
	 * Set Value
	 * @param avance {@link SmpadataReportes#avance}
	 */
	public void setAvance(Integer avance) {
		this.avance = avance;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataReportes#codigoMedia}
	 */
	public String getCodigoMedia() {
		return codigoMedia;
	}

	/**
	 * Set Value
	 * @param codigoMedia {@link SmpadataReportes#codigoMedia}
	 */
	public void setCodigoMedia(String codigoMedia) {
		this.codigoMedia = codigoMedia;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataReportes#error}
	 */
	public String getError() {
		return error;
	}

	/**
	 * Set Value
	 * @param error {@link SmpadataReportes#error}
	 */
	public void setError(String error) {
		this.error = error;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
