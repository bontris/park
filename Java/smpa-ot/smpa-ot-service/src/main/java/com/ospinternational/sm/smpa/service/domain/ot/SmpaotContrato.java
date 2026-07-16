package com.ospinternational.sm.smpa.service.domain.ot;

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
* Contrato Interadministrativo asociado a la OT
*/
@Entity
@Table( name = "smpaot_contrato"
		, indexes = {
			@Index(columnList = "s_codigo",name="smpaot_contrato_codigo")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaot_contrato_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpaotContrato implements Serializable {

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

	/** Descripción del contrato */
	@Column (name="s_descripcion", nullable = true)
	private String descripcion;

	/** Inicio contrato */
	@Column (name="d_fechainicio", nullable = true)
	@Convert(converter = LocalDatePersistenceConverter.class)
	private LocalDate fechaInicio;

	/** Fecha fin del contrato */
	@Column (name="d_fechafin", nullable = true)
	@Convert(converter = LocalDatePersistenceConverter.class)
	private LocalDate fechaFin;

	/** Contrato activo */
	@Column (name="b_activo", nullable = true)
	private Boolean activo;

	/** Correos Notificación */
	@Column (name="s_correosnotificacion", nullable = true)
	private String correosNotificacion;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpaotContrato() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Contrato [id=").append(id)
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
		SmpaotContrato other = (SmpaotContrato) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotContrato#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpaotContrato#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotContrato#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpaotContrato#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotContrato#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpaotContrato#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotContrato#fechaInicio}
	 */
	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	/**
	 * Set Value
	 * @param fechaInicio {@link SmpaotContrato#fechaInicio}
	 */
	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotContrato#fechaFin}
	 */
	public LocalDate getFechaFin() {
		return fechaFin;
	}

	/**
	 * Set Value
	 * @param fechaFin {@link SmpaotContrato#fechaFin}
	 */
	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotContrato#activo}
	 */
	public Boolean getActivo() {
		return activo;
	}

	/**
	 * Set Value
	 * @param activo {@link SmpaotContrato#activo}
	 */
	public void setActivo(Boolean activo) {
		this.activo = activo;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotContrato#correosNotificacion}
	 */
	public String getCorreosNotificacion() {
		return correosNotificacion;
	}

	/**
	 * Set Value
	 * @param correosNotificacion {@link SmpaotContrato#correosNotificacion}
	 */
	public void setCorreosNotificacion(String correosNotificacion) {
		this.correosNotificacion = correosNotificacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotContrato#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmpaotContrato#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
