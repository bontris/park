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

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Sistema al que pertenece el repuesto
*/
@Entity
@Table( name = "smparep_sistema"
)
@SequenceGenerator(name = "seq_id", sequenceName = "smparep_sistema_seq", allocationSize = 1)
public class SmparepSistema implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Código unico */
	@Column (name="s_codigo", nullable = true)
	private String codigo;

	/** Nombre */
	@Column (name="s_nombre", nullable = true)
	private String nombre;

	public SmparepSistema() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Sistema [id=").append(id)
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
		SmparepSistema other = (SmparepSistema) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmparepSistema#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmparepSistema#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmparepSistema#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmparepSistema#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmparepSistema#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmparepSistema#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
