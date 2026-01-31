package com.ospinternational.sm.smpa.service.domain.reportes;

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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.FetchType;
import java.time.LocalDateTime;
import com.ospinternational.sm.service.converter.common.LocalDateTimePersistenceConverter;
import javax.persistence.Convert;
import javax.persistence.Index;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Mensaje de Notificación
*/
@Entity
@Table( name = "smpadata_mensaje"
		, indexes = {
			@Index(columnList = "n_tema_id",name="smpadata_mensaje_tema")
			,@Index(columnList = "d_fechaenvio",name="smpadata_mensaje_fechaenvio")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpadata_mensaje_seq", allocationSize = 1)
public class SmpadataMensaje implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Tema */
	@Column (name="n_tema_id", nullable = true)
	private Long temaId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_tema_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpadataTema tema;

	/** Asunto */
	@Column (name="s_asunto", nullable = true)
	private String asunto;

	/** Contenido */
	@Column (name="s_contenido", nullable = true, columnDefinition = "TEXT")
	private String contenido;

	/** Fecha Envio */
	@Column (name="d_fechaenvio", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime fechaEnvio;

	/** Fecha Creación */
	@Column (name="d_creacion", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime creacion;

	/** Usuario Creación */
	@Column (name="s_usuariocreacion", nullable = true)
	private String usuarioCreacion;

	/** Procesado */
	@Column (name="b_procesado", nullable = true)
	private Boolean procesado;

	public SmpadataMensaje() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Mensaje [id=").append(id)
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
		SmpadataMensaje other = (SmpadataMensaje) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataMensaje#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpadataMensaje#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataMensaje#temaId}
	 */
	public Long getTemaId() {
		return temaId;
	}

	/**
	 * Set Value
	 * @param temaId {@link SmpadataMensaje#temaId}
	 */
	public void setTemaId(Long temaId) {
		this.temaId = temaId;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataMensaje#tema}
	 */
	public SmpadataTema getTema() {
		return tema;
	}

	/**
	 * Set Value
	 * @param tema {@link SmpadataMensaje#tema}
	 */
	public void setTema(SmpadataTema tema) {
		this.tema = tema;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataMensaje#asunto}
	 */
	public String getAsunto() {
		return asunto;
	}

	/**
	 * Set Value
	 * @param asunto {@link SmpadataMensaje#asunto}
	 */
	public void setAsunto(String asunto) {
		this.asunto = asunto;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataMensaje#contenido}
	 */
	public String getContenido() {
		return contenido;
	}

	/**
	 * Set Value
	 * @param contenido {@link SmpadataMensaje#contenido}
	 */
	public void setContenido(String contenido) {
		this.contenido = contenido;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataMensaje#fechaEnvio}
	 */
	public LocalDateTime getFechaEnvio() {
		return fechaEnvio;
	}

	/**
	 * Set Value
	 * @param fechaEnvio {@link SmpadataMensaje#fechaEnvio}
	 */
	public void setFechaEnvio(LocalDateTime fechaEnvio) {
		this.fechaEnvio = fechaEnvio;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataMensaje#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpadataMensaje#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataMensaje#usuarioCreacion}
	 */
	public String getUsuarioCreacion() {
		return usuarioCreacion;
	}

	/**
	 * Set Value
	 * @param usuarioCreacion {@link SmpadataMensaje#usuarioCreacion}
	 */
	public void setUsuarioCreacion(String usuarioCreacion) {
		this.usuarioCreacion = usuarioCreacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataMensaje#procesado}
	 */
	public Boolean getProcesado() {
		return procesado;
	}

	/**
	 * Set Value
	 * @param procesado {@link SmpadataMensaje#procesado}
	 */
	public void setProcesado(Boolean procesado) {
		this.procesado = procesado;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
