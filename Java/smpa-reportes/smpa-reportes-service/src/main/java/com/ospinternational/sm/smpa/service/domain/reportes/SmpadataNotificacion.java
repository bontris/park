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
* Notificación
*/
@Entity
@Table( name = "smpadata_notificacion"
		, indexes = {
			@Index(columnList = "n_usuarioid",name="smpadata_notificacion_usuarioid")
			,@Index(columnList = "d_fecha",name="smpadata_notificacion_fecha")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpadata_notificacion_seq", allocationSize = 1)
public class SmpadataNotificacion implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Mensaje */
	@Column (name="n_mensaje_id", nullable = true)
	private Long mensajeId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_mensaje_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpadataMensaje mensaje;

	/** Usuario */
	@Column (name="n_usuarioid", nullable = true)
	private Long usuarioId;

	/** Fecha */
	@Column (name="d_fecha", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime fecha;

	/** Entregado */
	@Column (name="b_entregado", nullable = true)
	private Boolean entregado;

	/** Fecha Entregado */
	@Column (name="d_fechaentregado", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime fechaEntregado;

	/** Leido */
	@Column (name="b_leido", nullable = true)
	private Boolean leido;

	/** Fecha Leido */
	@Column (name="d_fechaleido", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime fechaLeido;

	public SmpadataNotificacion() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Notificacion [id=").append(id)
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
		SmpadataNotificacion other = (SmpadataNotificacion) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataNotificacion#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpadataNotificacion#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataNotificacion#mensajeId}
	 */
	public Long getMensajeId() {
		return mensajeId;
	}

	/**
	 * Set Value
	 * @param mensajeId {@link SmpadataNotificacion#mensajeId}
	 */
	public void setMensajeId(Long mensajeId) {
		this.mensajeId = mensajeId;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataNotificacion#mensaje}
	 */
	public SmpadataMensaje getMensaje() {
		return mensaje;
	}

	/**
	 * Set Value
	 * @param mensaje {@link SmpadataNotificacion#mensaje}
	 */
	public void setMensaje(SmpadataMensaje mensaje) {
		this.mensaje = mensaje;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataNotificacion#usuarioId}
	 */
	public Long getUsuarioId() {
		return usuarioId;
	}

	/**
	 * Set Value
	 * @param usuarioId {@link SmpadataNotificacion#usuarioId}
	 */
	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataNotificacion#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpadataNotificacion#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataNotificacion#entregado}
	 */
	public Boolean getEntregado() {
		return entregado;
	}

	/**
	 * Set Value
	 * @param entregado {@link SmpadataNotificacion#entregado}
	 */
	public void setEntregado(Boolean entregado) {
		this.entregado = entregado;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataNotificacion#fechaEntregado}
	 */
	public LocalDateTime getFechaEntregado() {
		return fechaEntregado;
	}

	/**
	 * Set Value
	 * @param fechaEntregado {@link SmpadataNotificacion#fechaEntregado}
	 */
	public void setFechaEntregado(LocalDateTime fechaEntregado) {
		this.fechaEntregado = fechaEntregado;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataNotificacion#leido}
	 */
	public Boolean getLeido() {
		return leido;
	}

	/**
	 * Set Value
	 * @param leido {@link SmpadataNotificacion#leido}
	 */
	public void setLeido(Boolean leido) {
		this.leido = leido;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataNotificacion#fechaLeido}
	 */
	public LocalDateTime getFechaLeido() {
		return fechaLeido;
	}

	/**
	 * Set Value
	 * @param fechaLeido {@link SmpadataNotificacion#fechaLeido}
	 */
	public void setFechaLeido(LocalDateTime fechaLeido) {
		this.fechaLeido = fechaLeido;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
