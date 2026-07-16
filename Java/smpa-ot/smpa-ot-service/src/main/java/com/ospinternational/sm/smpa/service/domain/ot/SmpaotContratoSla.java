package com.ospinternational.sm.smpa.service.domain.ot;

import org.hibernate.annotations.Where;
import javax.persistence.Table;
import javax.persistence.SequenceGenerator;
import javax.persistence.Index;
import javax.persistence.Id;
import javax.persistence.GenerationType;
import javax.persistence.GeneratedValue;
import javax.persistence.Entity;
import javax.persistence.Column;
import java.math.BigDecimal;
import java.io.Serializable;


/**
 * SLA por actividad asociado a un Contrato Interadministrativo.
 * Define los tiempos minimo y maximo de cumplimiento para cada actividad
 * (Diagnostico, Reparacion Menor/Mediana/Mayor, Cotizacion).
 */
@Entity
@Table( name = "smpaot_contrato_sla"
		, indexes = {
			@Index(columnList = "n_contrato_id",name="smpaot_contrato_sla_contrato")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaot_contrato_sla_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpaotContratoSla implements Serializable {

	private static final long serialVersionUID = 1L;

	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Id del contrato al que pertenece este SLA */
	@Column (name="n_contrato_id", nullable = false)
	private Long contratoId;

	/** Actividad: DIAGNOSTICO, REPARACION_MENOR, REPARACION_MEDIANA, REPARACION_MAYOR, COTIZACION */
	@Column (name="s_actividad", nullable = false)
	private String actividad;

	/** Valor del SLA minimo */
	@Column (name="n_minimo", nullable = true)
	private BigDecimal minimo;

	/** Unidad del minimo: HORAS, HORAS_HABILES, DIAS, DIAS_HABILES */
	@Column (name="s_unidad_minimo", nullable = true)
	private String unidadMinimo;

	/** Valor del SLA maximo */
	@Column (name="n_maximo", nullable = true)
	private BigDecimal maximo;

	/** Unidad del maximo: HORAS, HORAS_HABILES, DIAS, DIAS_HABILES */
	@Column (name="s_unidad_maximo", nullable = true)
	private String unidadMaximo;

	/** Notas adicionales (ej: "una vez autorizado") */
	@Column (name="s_notas", nullable = true, length = 500)
	private String notas;

	/** Borrado logico */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpaotContratoSla() {
		super();
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("ContratoSla [id=").append(id)
		.append(", contratoId=").append(contratoId)
		.append(", actividad=").append(actividad)
		.append(", minimo=").append(minimo).append(" ").append(unidadMinimo)
		.append(", maximo=").append(maximo).append(" ").append(unidadMaximo)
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
		SmpaotContratoSla other = (SmpaotContratoSla) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getContratoId() {
		return contratoId;
	}

	public void setContratoId(Long contratoId) {
		this.contratoId = contratoId;
	}

	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}

	public BigDecimal getMinimo() {
		return minimo;
	}

	public void setMinimo(BigDecimal minimo) {
		this.minimo = minimo;
	}

	public String getUnidadMinimo() {
		return unidadMinimo;
	}

	public void setUnidadMinimo(String unidadMinimo) {
		this.unidadMinimo = unidadMinimo;
	}

	public BigDecimal getMaximo() {
		return maximo;
	}

	public void setMaximo(BigDecimal maximo) {
		this.maximo = maximo;
	}

	public String getUnidadMaximo() {
		return unidadMaximo;
	}

	public void setUnidadMaximo(String unidadMaximo) {
		this.unidadMaximo = unidadMaximo;
	}

	public String getNotas() {
		return notas;
	}

	public void setNotas(String notas) {
		this.notas = notas;
	}

	public Boolean getDeleted() {
		return deleted;
	}

	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
}
