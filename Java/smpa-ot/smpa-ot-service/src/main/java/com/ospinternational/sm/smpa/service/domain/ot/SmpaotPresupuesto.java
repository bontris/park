package com.ospinternational.sm.smpa.service.domain.ot;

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
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotCategoriaPresupuesto;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.FetchType;
import java.time.LocalDate;
import com.ospinternational.sm.service.converter.common.LocalDatePersistenceConverter;
import javax.persistence.Convert;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoPresupuesto;
import java.time.LocalDateTime;
import com.ospinternational.sm.service.converter.common.LocalDateTimePersistenceConverter;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Presupuesto. Se crean presupuestos que son actualizados con las OT
*/
@Entity
@Table( name = "smpaot_presupuesto"
)
@SequenceGenerator(name = "seq_id", sequenceName = "smpaot_presupuesto_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpaotPresupuesto implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Categoria del presupuesto */
	@Column (name="e_categoria", nullable = true)
	@Enumerated(EnumType.STRING)
	private SmpaotCategoriaPresupuesto categoria;

	/** Entidad u Organizacion */
	@Column (name="n_entidad_id", nullable = true)
	private Long entidadId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_entidad_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpaotEntidad entidad;

	/** Taller */
	@Column (name="n_taller_id", nullable = true)
	private Long tallerId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_taller_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpaotTaller taller;

	/** Valor presupuesto */
	@Column (name="n_valorpresupuesto", nullable = true)
	private Double valorPresupuesto;

	/** Fecha Inicio */
	@Column (name="d_fechainicio", nullable = true)
	@Convert(converter = LocalDatePersistenceConverter.class)
	private LocalDate fechaInicio;

	/** Fecha Fin */
	@Column (name="d_fechafin", nullable = true)
	@Convert(converter = LocalDatePersistenceConverter.class)
	private LocalDate fechaFin;

	/** Estado del presupuesto */
	@Column (name="e_estado", nullable = true)
	@Enumerated(EnumType.STRING)
	private SmpaotEstadoPresupuesto estado;

	/** Notas u Observaciones */
	@Column (name="s_notas", nullable = true, columnDefinition = "TEXT")
	private String notas;

	/** Ultima Actualización */
	@Column (name="d_ultimaactualizacion", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime ultimaActualizacion;

	/** Valor Cerrado */
	@Column (name="n_valorcerrado", nullable = true)
	private Double valorCerrado;

	/** Valor Reservado */
	@Column (name="n_valorreservado", nullable = true)
	private Double valorReservado;

	/** Mensajes Sistema */
	@Column (name="s_mensajessistema", nullable = true, columnDefinition = "TEXT")
	private String mensajesSistema;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpaotPresupuesto() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Presupuesto [id=").append(id)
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
		SmpaotPresupuesto other = (SmpaotPresupuesto) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpaotPresupuesto#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#categoria}
	 */
	public SmpaotCategoriaPresupuesto getCategoria() {
		return categoria;
	}

	/**
	 * Set Value
	 * @param categoria {@link SmpaotPresupuesto#categoria}
	 */
	public void setCategoria(SmpaotCategoriaPresupuesto categoria) {
		this.categoria = categoria;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#entidadId}
	 */
	public Long getEntidadId() {
		return entidadId;
	}

	/**
	 * Set Value
	 * @param entidadId {@link SmpaotPresupuesto#entidadId}
	 */
	public void setEntidadId(Long entidadId) {
		this.entidadId = entidadId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#entidad}
	 */
	public SmpaotEntidad getEntidad() {
		return entidad;
	}

	/**
	 * Set Value
	 * @param entidad {@link SmpaotPresupuesto#entidad}
	 */
	public void setEntidad(SmpaotEntidad entidad) {
		this.entidad = entidad;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#tallerId}
	 */
	public Long getTallerId() {
		return tallerId;
	}

	/**
	 * Set Value
	 * @param tallerId {@link SmpaotPresupuesto#tallerId}
	 */
	public void setTallerId(Long tallerId) {
		this.tallerId = tallerId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#taller}
	 */
	public SmpaotTaller getTaller() {
		return taller;
	}

	/**
	 * Set Value
	 * @param taller {@link SmpaotPresupuesto#taller}
	 */
	public void setTaller(SmpaotTaller taller) {
		this.taller = taller;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#valorPresupuesto}
	 */
	public Double getValorPresupuesto() {
		return valorPresupuesto;
	}

	/**
	 * Set Value
	 * @param valorPresupuesto {@link SmpaotPresupuesto#valorPresupuesto}
	 */
	public void setValorPresupuesto(Double valorPresupuesto) {
		this.valorPresupuesto = valorPresupuesto;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#fechaInicio}
	 */
	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	/**
	 * Set Value
	 * @param fechaInicio {@link SmpaotPresupuesto#fechaInicio}
	 */
	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#fechaFin}
	 */
	public LocalDate getFechaFin() {
		return fechaFin;
	}

	/**
	 * Set Value
	 * @param fechaFin {@link SmpaotPresupuesto#fechaFin}
	 */
	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#estado}
	 */
	public SmpaotEstadoPresupuesto getEstado() {
		return estado;
	}

	/**
	 * Set Value
	 * @param estado {@link SmpaotPresupuesto#estado}
	 */
	public void setEstado(SmpaotEstadoPresupuesto estado) {
		this.estado = estado;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotPresupuesto#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#ultimaActualizacion}
	 */
	public LocalDateTime getUltimaActualizacion() {
		return ultimaActualizacion;
	}

	/**
	 * Set Value
	 * @param ultimaActualizacion {@link SmpaotPresupuesto#ultimaActualizacion}
	 */
	public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) {
		this.ultimaActualizacion = ultimaActualizacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#valorCerrado}
	 */
	public Double getValorCerrado() {
		return valorCerrado;
	}

	/**
	 * Set Value
	 * @param valorCerrado {@link SmpaotPresupuesto#valorCerrado}
	 */
	public void setValorCerrado(Double valorCerrado) {
		this.valorCerrado = valorCerrado;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#valorReservado}
	 */
	public Double getValorReservado() {
		return valorReservado;
	}

	/**
	 * Set Value
	 * @param valorReservado {@link SmpaotPresupuesto#valorReservado}
	 */
	public void setValorReservado(Double valorReservado) {
		this.valorReservado = valorReservado;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#mensajesSistema}
	 */
	public String getMensajesSistema() {
		return mensajesSistema;
	}

	/**
	 * Set Value
	 * @param mensajesSistema {@link SmpaotPresupuesto#mensajesSistema}
	 */
	public void setMensajesSistema(String mensajesSistema) {
		this.mensajesSistema = mensajesSistema;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmpaotPresupuesto#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
