package com.ospinternational.sm.smpa.service.domain.repuestos;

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

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Tipo Repuesto
*/
@Entity
@Table( name = "smparep_tiporepuesto"
)
@SequenceGenerator(name = "seq_id", sequenceName = "smparep_tiporepuesto_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmparepTipoRepuesto implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Codigo Unico */
	@Column (name="s_codigo", nullable = true)
	private String codigo;

	/** Nombre */
	@Column (name="s_nombre", nullable = true)
	private String nombre;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmparepTipoRepuesto() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("TipoRepuesto [id=").append(id)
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
		SmparepTipoRepuesto other = (SmparepTipoRepuesto) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoRepuesto#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmparepTipoRepuesto#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoRepuesto#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmparepTipoRepuesto#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoRepuesto#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmparepTipoRepuesto#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoRepuesto#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmparepTipoRepuesto#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
