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

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Dominio o Tenant
*/
@Entity
@Table( name = "smpaseg_dominio"
)
@SequenceGenerator(name = "seq_id", sequenceName = "smpaseg_dominio_seq", allocationSize = 1)
public class SmpasegDominio implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Nombre */
	@Column (name="s_nombre", nullable = true)
	private String nombre;

	/** Habilitado */
	@Column (name="b_habilitado", nullable = true)
	private Boolean habilitado;

	/** Codigo Unico */
	@Column (name="s_codigo", nullable = true)
	private String codigo;

	public SmpasegDominio() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Dominio [id=").append(id)
		.append(", codigo=").append(codigo)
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
		SmpasegDominio other = (SmpasegDominio) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegDominio#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpasegDominio#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegDominio#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpasegDominio#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegDominio#habilitado}
	 */
	public Boolean getHabilitado() {
		return habilitado;
	}

	/**
	 * Set Value
	 * @param habilitado {@link SmpasegDominio#habilitado}
	 */
	public void setHabilitado(Boolean habilitado) {
		this.habilitado = habilitado;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegDominio#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpasegDominio#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
