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
import javax.persistence.Index;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Subscripción a Tema
*/
@Entity
@Table( name = "smpadata_suscripciontema"
		, indexes = {
			@Index(columnList = "n_tema_id",name="smpadata_suscripciontema_tema")
			,@Index(columnList = "n_usuarioid",name="smpadata_suscripciontema_usuarioid")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpadata_suscripciontema_seq", allocationSize = 1)
public class SmpadataSuscripcionTema implements Serializable {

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

	/** Usuario */
	@Column (name="n_usuarioid", nullable = true)
	private Long usuarioId;

	public SmpadataSuscripcionTema() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("SuscripcionTema [id=").append(id)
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
		SmpadataSuscripcionTema other = (SmpadataSuscripcionTema) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataSuscripcionTema#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpadataSuscripcionTema#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataSuscripcionTema#temaId}
	 */
	public Long getTemaId() {
		return temaId;
	}

	/**
	 * Set Value
	 * @param temaId {@link SmpadataSuscripcionTema#temaId}
	 */
	public void setTemaId(Long temaId) {
		this.temaId = temaId;
	}
	/**
	 * Get Value
	 * @return {@link SmpadataSuscripcionTema#tema}
	 */
	public SmpadataTema getTema() {
		return tema;
	}

	/**
	 * Set Value
	 * @param tema {@link SmpadataSuscripcionTema#tema}
	 */
	public void setTema(SmpadataTema tema) {
		this.tema = tema;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataSuscripcionTema#usuarioId}
	 */
	public Long getUsuarioId() {
		return usuarioId;
	}

	/**
	 * Set Value
	 * @param usuarioId {@link SmpadataSuscripcionTema#usuarioId}
	 */
	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
