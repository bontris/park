package com.ospinternational.sm.smpa.api.data.ot;

import java.math.BigDecimal;
import java.io.Serializable;

/**
 * POJO que mapea la entidad ContratoSla
 */
public class SmpaotContratoSlaApi implements Serializable {

	private static final long serialVersionUID = 1L;

	/** Id en DB del registro */
	private Long id;

	/** Id del contrato al que pertenece este SLA */
	private Long contratoId;

	/** Actividad: DIAGNOSTICO, REPARACION_MENOR, REPARACION_MEDIANA, REPARACION_MAYOR, COTIZACION */
	private String actividad;

	/** Valor del SLA minimo */
	private BigDecimal minimo;

	/** Unidad del minimo: HORAS, HORAS_HABILES, DIAS, DIAS_HABILES */
	private String unidadMinimo;

	/** Valor del SLA maximo */
	private BigDecimal maximo;

	/** Unidad del maximo: HORAS, HORAS_HABILES, DIAS, DIAS_HABILES */
	private String unidadMaximo;

	/** Notas adicionales */
	private String notas;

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
		SmpaotContratoSlaApi other = (SmpaotContratoSlaApi) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "ContratoSlaApi [id=" + id + ", contratoId=" + contratoId + ", actividad=" + actividad + "]";
	}
}
