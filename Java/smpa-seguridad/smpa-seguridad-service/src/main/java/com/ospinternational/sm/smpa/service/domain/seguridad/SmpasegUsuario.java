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
* Usuario del sistema SMPA
*/
@Entity
@Table( name = "smpaseg_usuario"
		, indexes = {
			@Index(columnList = "s_email",name="smpaseg_usuario_email")
			,@Index(columnList = "n_rol_id",name="smpaseg_usuario_rol")
			,@Index(columnList = "n_organizacion_id",name="smpaseg_usuario_organizacion")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaseg_usuario_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpasegUsuario implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Correo Electronico que corresponde al nombre de usuario */
	@Column (name="s_email", nullable = false)
	private String email;

	/** Rol asignado al usuario */
	@Column (name="n_rol_id", nullable = false)
	private Long rolId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_rol_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpasegRol rol;

	/** Organizacion o Empresa */
	@Column (name="n_organizacion_id", nullable = true)
	private Long organizacionId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_organizacion_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpasegOrganizacion organizacion;

	/** Contraseña */
	@Column (name="s_password", nullable = false)
	private String password;

	/** Desactivar/Activar Usuario: checkbox. */
	@Column (name="b_habilitar", nullable = true)
	private Boolean habilitar;

	/** Nombre del Usuario */
	@Column (name="s_nombre", nullable = true)
	private String nombre;

	/** Apellidos del usuario */
	@Column (name="s_apellidos", nullable = true)
	private String apellidos;

	/** Numero de celular del usuario */
	@Column (name="s_celular", nullable = true)
	private String celular;

	/** Fecha Expiracion de contraseña */
	@Column (name="d_expirapassword", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime expiraPassword;

	/** Fecha de Actualizacion */
	@Column (name="d_fechaactualizacion", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime fechaActualizacion;

	/** Fecha de creacion */
	@Column (name="d_fechacreacion", nullable = false)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime fechaCreacion;

	/** Area de la compañia a la que pertenece el usuario */
	@Column (name="s_area", nullable = true)
	private String area;

	/** Dominio o Tenant */
	@Column (name="n_dominio_id", nullable = true)
	private Long dominioId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_dominio_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpasegDominio dominio;

	/** Key para notificaciones push */
	@Column (name="s_pushkey", nullable = true, columnDefinition = "TEXT")
	private String pushKey;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpasegUsuario() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Usuario [id=").append(id)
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
		SmpasegUsuario other = (SmpasegUsuario) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpasegUsuario#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#email}
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Set Value
	 * @param email {@link SmpasegUsuario#email}
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#rolId}
	 */
	public Long getRolId() {
		return rolId;
	}

	/**
	 * Set Value
	 * @param rolId {@link SmpasegUsuario#rolId}
	 */
	public void setRolId(Long rolId) {
		this.rolId = rolId;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#rol}
	 */
	public SmpasegRol getRol() {
		return rol;
	}

	/**
	 * Set Value
	 * @param rol {@link SmpasegUsuario#rol}
	 */
	public void setRol(SmpasegRol rol) {
		this.rol = rol;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#organizacionId}
	 */
	public Long getOrganizacionId() {
		return organizacionId;
	}

	/**
	 * Set Value
	 * @param organizacionId {@link SmpasegUsuario#organizacionId}
	 */
	public void setOrganizacionId(Long organizacionId) {
		this.organizacionId = organizacionId;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#organizacion}
	 */
	public SmpasegOrganizacion getOrganizacion() {
		return organizacion;
	}

	/**
	 * Set Value
	 * @param organizacion {@link SmpasegUsuario#organizacion}
	 */
	public void setOrganizacion(SmpasegOrganizacion organizacion) {
		this.organizacion = organizacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#password}
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * Set Value
	 * @param password {@link SmpasegUsuario#password}
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#habilitar}
	 */
	public Boolean getHabilitar() {
		return habilitar;
	}

	/**
	 * Set Value
	 * @param habilitar {@link SmpasegUsuario#habilitar}
	 */
	public void setHabilitar(Boolean habilitar) {
		this.habilitar = habilitar;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpasegUsuario#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#apellidos}
	 */
	public String getApellidos() {
		return apellidos;
	}

	/**
	 * Set Value
	 * @param apellidos {@link SmpasegUsuario#apellidos}
	 */
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#celular}
	 */
	public String getCelular() {
		return celular;
	}

	/**
	 * Set Value
	 * @param celular {@link SmpasegUsuario#celular}
	 */
	public void setCelular(String celular) {
		this.celular = celular;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#expiraPassword}
	 */
	public LocalDateTime getExpiraPassword() {
		return expiraPassword;
	}

	/**
	 * Set Value
	 * @param expiraPassword {@link SmpasegUsuario#expiraPassword}
	 */
	public void setExpiraPassword(LocalDateTime expiraPassword) {
		this.expiraPassword = expiraPassword;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#fechaActualizacion}
	 */
	public LocalDateTime getFechaActualizacion() {
		return fechaActualizacion;
	}

	/**
	 * Set Value
	 * @param fechaActualizacion {@link SmpasegUsuario#fechaActualizacion}
	 */
	public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#fechaCreacion}
	 */
	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	/**
	 * Set Value
	 * @param fechaCreacion {@link SmpasegUsuario#fechaCreacion}
	 */
	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#area}
	 */
	public String getArea() {
		return area;
	}

	/**
	 * Set Value
	 * @param area {@link SmpasegUsuario#area}
	 */
	public void setArea(String area) {
		this.area = area;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#dominioId}
	 */
	public Long getDominioId() {
		return dominioId;
	}

	/**
	 * Set Value
	 * @param dominioId {@link SmpasegUsuario#dominioId}
	 */
	public void setDominioId(Long dominioId) {
		this.dominioId = dominioId;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#dominio}
	 */
	public SmpasegDominio getDominio() {
		return dominio;
	}

	/**
	 * Set Value
	 * @param dominio {@link SmpasegUsuario#dominio}
	 */
	public void setDominio(SmpasegDominio dominio) {
		this.dominio = dominio;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#pushKey}
	 */
	public String getPushKey() {
		return pushKey;
	}

	/**
	 * Set Value
	 * @param pushKey {@link SmpasegUsuario#pushKey}
	 */
	public void setPushKey(String pushKey) {
		this.pushKey = pushKey;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegUsuario#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmpasegUsuario#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
