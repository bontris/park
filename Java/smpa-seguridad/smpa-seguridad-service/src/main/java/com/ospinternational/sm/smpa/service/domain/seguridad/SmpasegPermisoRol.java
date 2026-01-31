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
* PermisoRol de la entidad Rol - SMPA
*/
@Entity
@Table( name = "smpaseg_permisorol"
		, indexes = {
			@Index(columnList = "n_rol_id",name="smpaseg_permisorol_rol")
			,@Index(columnList = "n_permiso_id",name="smpaseg_permisorol_permiso")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaseg_permisorol_seq", allocationSize = 1)
public class SmpasegPermisoRol implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Relacion de Rol con la entidad - SMPA */
	@Column (name="n_rol_id", nullable = true)
	private Long rolId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_rol_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpasegRol rol;

	/** Permiso */
	@Column (name="n_permiso_id", nullable = true)
	private Long permisoId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_permiso_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpasegPermiso permiso;

	/** Fecha de creación del permiso asociado al rol */
	@Column (name="d_fechacreacion", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime fechaCreacion;

	public SmpasegPermisoRol() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("PermisoRol [id=").append(id)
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
		SmpasegPermisoRol other = (SmpasegPermisoRol) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegPermisoRol#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpasegPermisoRol#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegPermisoRol#rolId}
	 */
	public Long getRolId() {
		return rolId;
	}

	/**
	 * Set Value
	 * @param rolId {@link SmpasegPermisoRol#rolId}
	 */
	public void setRolId(Long rolId) {
		this.rolId = rolId;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegPermisoRol#rol}
	 */
	public SmpasegRol getRol() {
		return rol;
	}

	/**
	 * Set Value
	 * @param rol {@link SmpasegPermisoRol#rol}
	 */
	public void setRol(SmpasegRol rol) {
		this.rol = rol;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegPermisoRol#permisoId}
	 */
	public Long getPermisoId() {
		return permisoId;
	}

	/**
	 * Set Value
	 * @param permisoId {@link SmpasegPermisoRol#permisoId}
	 */
	public void setPermisoId(Long permisoId) {
		this.permisoId = permisoId;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegPermisoRol#permiso}
	 */
	public SmpasegPermiso getPermiso() {
		return permiso;
	}

	/**
	 * Set Value
	 * @param permiso {@link SmpasegPermisoRol#permiso}
	 */
	public void setPermiso(SmpasegPermiso permiso) {
		this.permiso = permiso;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegPermisoRol#fechaCreacion}
	 */
	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	/**
	 * Set Value
	 * @param fechaCreacion {@link SmpasegPermisoRol#fechaCreacion}
	 */
	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
