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

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Tema de Notificación
*/
@Entity
@Table( name = "smpadata_tema"
)
@SequenceGenerator(name = "seq_id", sequenceName = "smpadata_tema_seq", allocationSize = 1)
public class SmpadataTema implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Código */
	@Column (name="s_codigo", nullable = true)
	private String codigo;

	/** Nombre */
	@Column (name="s_nombre", nullable = true)
	private String nombre;

	/** Habilitado */
	@Column (name="b_habilitado", nullable = true)
	private Boolean habilitado;

	/** habilitadoPerfilAdministrador */
	@Column (name="b_habilitadoperfiladministrador", nullable = true)
	private Boolean habilitadoPerfilAdministrador;

	/** habilitadoPerfilSupervisor */
	@Column (name="b_habilitadoperfilsupervisor", nullable = true)
	private Boolean habilitadoPerfilSupervisor;

	/** habilitadoPerfilEntidad */
	@Column (name="b_habilitadoperfilentidad", nullable = true)
	private Boolean habilitadoPerfilEntidad;

	/** habilitadoPerfilTaller */
	@Column (name="b_habilitadoperfiltaller", nullable = true)
	private Boolean habilitadoPerfilTaller;

	/** Habilitado Email */
	@Column (name="b_habilitadoemail", nullable = true)
	private Boolean habilitadoEmail;

	public SmpadataTema() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Tema [id=").append(id)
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
		SmpadataTema other = (SmpadataTema) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataTema#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpadataTema#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataTema#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpadataTema#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataTema#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpadataTema#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataTema#habilitado}
	 */
	public Boolean getHabilitado() {
		return habilitado;
	}

	/**
	 * Set Value
	 * @param habilitado {@link SmpadataTema#habilitado}
	 */
	public void setHabilitado(Boolean habilitado) {
		this.habilitado = habilitado;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataTema#habilitadoPerfilAdministrador}
	 */
	public Boolean getHabilitadoPerfilAdministrador() {
		return habilitadoPerfilAdministrador;
	}

	/**
	 * Set Value
	 * @param habilitadoPerfilAdministrador {@link SmpadataTema#habilitadoPerfilAdministrador}
	 */
	public void setHabilitadoPerfilAdministrador(Boolean habilitadoPerfilAdministrador) {
		this.habilitadoPerfilAdministrador = habilitadoPerfilAdministrador;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataTema#habilitadoPerfilSupervisor}
	 */
	public Boolean getHabilitadoPerfilSupervisor() {
		return habilitadoPerfilSupervisor;
	}

	/**
	 * Set Value
	 * @param habilitadoPerfilSupervisor {@link SmpadataTema#habilitadoPerfilSupervisor}
	 */
	public void setHabilitadoPerfilSupervisor(Boolean habilitadoPerfilSupervisor) {
		this.habilitadoPerfilSupervisor = habilitadoPerfilSupervisor;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataTema#habilitadoPerfilEntidad}
	 */
	public Boolean getHabilitadoPerfilEntidad() {
		return habilitadoPerfilEntidad;
	}

	/**
	 * Set Value
	 * @param habilitadoPerfilEntidad {@link SmpadataTema#habilitadoPerfilEntidad}
	 */
	public void setHabilitadoPerfilEntidad(Boolean habilitadoPerfilEntidad) {
		this.habilitadoPerfilEntidad = habilitadoPerfilEntidad;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataTema#habilitadoPerfilTaller}
	 */
	public Boolean getHabilitadoPerfilTaller() {
		return habilitadoPerfilTaller;
	}

	/**
	 * Set Value
	 * @param habilitadoPerfilTaller {@link SmpadataTema#habilitadoPerfilTaller}
	 */
	public void setHabilitadoPerfilTaller(Boolean habilitadoPerfilTaller) {
		this.habilitadoPerfilTaller = habilitadoPerfilTaller;
	}

	/**
	 * Get Value
	 * @return {@link SmpadataTema#habilitadoEmail}
	 */
	public Boolean getHabilitadoEmail() {
		return habilitadoEmail;
	}

	/**
	 * Set Value
	 * @param habilitadoEmail {@link SmpadataTema#habilitadoEmail}
	 */
	public void setHabilitadoEmail(Boolean habilitadoEmail) {
		this.habilitadoEmail = habilitadoEmail;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
