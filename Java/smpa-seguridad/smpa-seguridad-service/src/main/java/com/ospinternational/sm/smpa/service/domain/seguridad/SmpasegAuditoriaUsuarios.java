package com.ospinternational.sm.smpa.service.domain.seguridad;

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
import org.hibernate.annotations.Where;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegAccion;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDateTime;
import com.ospinternational.sm.service.converter.common.LocalDateTimePersistenceConverter;
import javax.persistence.Convert;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.FetchType;
import javax.persistence.Index;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Auditoria usuarios del sistema SMPApara los intentos de LOGIN, RESTABLECE CONTRASEÑA, FALLA CONTRASEÑA
*/
@Entity
@Table( name = "smpaseg_auditoriausuarios"
		, indexes = {
			@Index(columnList = "d_fecha",name="smpaseg_auditoriausuarios_fecha")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaseg_auditoriausuarios_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpasegAuditoriaUsuarios implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Acción realizada por el usuario */
	@Column (name="e_accion", nullable = false)
	@Enumerated(EnumType.STRING)
	private SmpasegAccion accion;

	/** Fecha de accion */
	@Column (name="d_fecha", nullable = false)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime fecha;

	/** Usuario */
	@Column (name="n_usuario_id", nullable = true)
	private Long usuarioId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_usuario_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpasegUsuario usuario;

	/** Detalle */
	@Column (name="s_detalle", nullable = true, columnDefinition = "TEXT")
	private String detalle;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpasegAuditoriaUsuarios() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("AuditoriaUsuarios [id=").append(id)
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
		SmpasegAuditoriaUsuarios other = (SmpasegAuditoriaUsuarios) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuarios#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpasegAuditoriaUsuarios#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuarios#accion}
	 */
	public SmpasegAccion getAccion() {
		return accion;
	}

	/**
	 * Set Value
	 * @param accion {@link SmpasegAuditoriaUsuarios#accion}
	 */
	public void setAccion(SmpasegAccion accion) {
		this.accion = accion;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuarios#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpasegAuditoriaUsuarios#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuarios#usuarioId}
	 */
	public Long getUsuarioId() {
		return usuarioId;
	}

	/**
	 * Set Value
	 * @param usuarioId {@link SmpasegAuditoriaUsuarios#usuarioId}
	 */
	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuarios#usuario}
	 */
	public SmpasegUsuario getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpasegAuditoriaUsuarios#usuario}
	 */
	public void setUsuario(SmpasegUsuario usuario) {
		this.usuario = usuario;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuarios#detalle}
	 */
	public String getDetalle() {
		return detalle;
	}

	/**
	 * Set Value
	 * @param detalle {@link SmpasegAuditoriaUsuarios#detalle}
	 */
	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegAuditoriaUsuarios#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmpasegAuditoriaUsuarios#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
