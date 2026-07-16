package com.ospinternational.sm.smpa.service.domain.parametros;

import org.hibernate.annotations.Where;
import javax.persistence.Table;
import javax.persistence.SequenceGenerator;
import javax.persistence.Index;
import javax.persistence.Id;
import javax.persistence.GenerationType;
import javax.persistence.GeneratedValue;
import javax.persistence.Entity;
import javax.persistence.Convert;
import javax.persistence.Column;
import java.time.LocalDate;
import java.io.Serializable;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.service.converter.common.LocalDatePersistenceConverter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Festivos
*/
@Entity
@Table( name = "smpapar_festivos"
		, indexes = {
			@Index(columnList = "s_codigo",name="smpapar_festivos_codigo")
			,@Index(columnList = "d_fecha",name="smpapar_festivos_fecha")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpapar_festivos_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpaparFestivos implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** codigo dia festivo */
	@Column (name="s_codigo", nullable = true)
	private String codigo;

	/** Fecha */
	@Column (name="d_fecha", nullable = true)
	@Convert(converter = LocalDatePersistenceConverter.class)
	private LocalDate fecha;

	/** Descripción del dia festivo */
	@Column (name="s_descripcion", nullable = true)
	private String descripcion;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpaparFestivos() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Festivos [id=").append(id)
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
		SmpaparFestivos other = (SmpaparFestivos) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpaparFestivos#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpaparFestivos#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpaparFestivos#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpaparFestivos#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmpaparFestivos#fecha}
	 */
	public LocalDate getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpaparFestivos#fecha}
	 */
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	/**
	 * Get Value
	 * @return {@link SmpaparFestivos#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpaparFestivos#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	/**
	 * Get Value
	 * @return {@link SmpaparFestivos#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmpaparFestivos#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
