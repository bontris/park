package com.ospinternational.sm.smpa.service.domain.media;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;
import java.time.LocalDateTime;
import com.ospinternational.sm.service.converter.common.LocalDateTimePersistenceConverter;
import javax.persistence.Convert;
import javax.persistence.Index;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Archivo
*/
@Entity
@Table( name = "smpamed_archivo"
		, indexes = {
			@Index(columnList = "s_codigo",name="smpamed_archivo_codigo")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpamed_archivo_seq", allocationSize = 1)
public class SmpamedArchivo implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Nombre archivo */
	@Column (name="s_nombre", nullable = true)
	private String nombre;

	/** Codigo Unico */
	@Column (name="s_codigo", nullable = true)
	private String codigo;

	/** Tipo del archivo (MIME Type) */
	@Column (name="s_tipo", nullable = true)
	private String tipo;

	/** Archivo es publico. Se puede descargar sin autenticacion */
	@Column (name="b_publico", nullable = true)
	private Boolean publico;

	/** Descripcion */
	@Column (name="s_descripcion", nullable = true)
	private String descripcion;

	/** Usuario que sube el archivo */
	@Column (name="s_usuario", nullable = true)
	private String usuario;

	/** Ruta relativa del archivo */
	@Column (name="s_ruta", nullable = true)
	private String ruta;

	/** Fecha y hora carga archivo */
	@Column (name="d_creacion", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime creacion;

	public SmpamedArchivo() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Archivo [id=").append(id)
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
		SmpamedArchivo other = (SmpamedArchivo) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpamedArchivo#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpamedArchivo#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpamedArchivo#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpamedArchivo#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Get Value
	 * @return {@link SmpamedArchivo#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpamedArchivo#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmpamedArchivo#tipo}
	 */
	public String getTipo() {
		return tipo;
	}

	/**
	 * Set Value
	 * @param tipo {@link SmpamedArchivo#tipo}
	 */
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	/**
	 * Get Value
	 * @return {@link SmpamedArchivo#publico}
	 */
	public Boolean getPublico() {
		return publico;
	}

	/**
	 * Set Value
	 * @param publico {@link SmpamedArchivo#publico}
	 */
	public void setPublico(Boolean publico) {
		this.publico = publico;
	}

	/**
	 * Get Value
	 * @return {@link SmpamedArchivo#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpamedArchivo#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	/**
	 * Get Value
	 * @return {@link SmpamedArchivo#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpamedArchivo#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	/**
	 * Get Value
	 * @return {@link SmpamedArchivo#ruta}
	 */
	public String getRuta() {
		return ruta;
	}

	/**
	 * Set Value
	 * @param ruta {@link SmpamedArchivo#ruta}
	 */
	public void setRuta(String ruta) {
		this.ruta = ruta;
	}

	/**
	 * Get Value
	 * @return {@link SmpamedArchivo#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpamedArchivo#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
