package com.ospinternational.sm.smpa.api.data.ot;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad RepuestosOt
 * @author OSP International
 *
 */
public class SmpaotRepuestosOtApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Id Orden de Trabajo */
	private Long otId;

	/** Fecha */
	private LocalDateTime fecha;

	/** Usuario */
	private String usuario;

	/** Codigo */
	private String codigoRepuesto;

	/** Nombre servicio */
	private String nombreRepuesto;

	/** Unidades */
	private Integer unidades;

	/** Valor sin IVA */
	private Double valorSinIva;

	/** Valor IVA */
	private Double valorIva;

	/** Fecha fin garantia */
	private LocalDate fechaFinGarantia;

	/** Descripción */
	private String notas;

	/** Es adicional */
	private Boolean adicional;

	/** Aprobado */
	private Boolean aprobado;

	/** Evidencia */
	private String evidencia;


	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#otId}
	 */
	public Long getOtId() {
		return otId;
	}

	/**
	 * Set Value
	 * @param otId {@link SmpaotRepuestosOtApi#otId}
	 */
	public void setOtId(Long otId) {
		this.otId = otId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpaotRepuestosOtApi#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpaotRepuestosOtApi#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#codigoRepuesto}
	 */
	public String getCodigoRepuesto() {
		return codigoRepuesto;
	}

	/**
	 * Set Value
	 * @param codigoRepuesto {@link SmpaotRepuestosOtApi#codigoRepuesto}
	 */
	public void setCodigoRepuesto(String codigoRepuesto) {
		this.codigoRepuesto = codigoRepuesto;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#nombreRepuesto}
	 */
	public String getNombreRepuesto() {
		return nombreRepuesto;
	}

	/**
	 * Set Value
	 * @param nombreRepuesto {@link SmpaotRepuestosOtApi#nombreRepuesto}
	 */
	public void setNombreRepuesto(String nombreRepuesto) {
		this.nombreRepuesto = nombreRepuesto;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#unidades}
	 */
	public Integer getUnidades() {
		return unidades;
	}

	/**
	 * Set Value
	 * @param unidades {@link SmpaotRepuestosOtApi#unidades}
	 */
	public void setUnidades(Integer unidades) {
		this.unidades = unidades;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#valorSinIva}
	 */
	public Double getValorSinIva() {
		return valorSinIva;
	}

	/**
	 * Set Value
	 * @param valorSinIva {@link SmpaotRepuestosOtApi#valorSinIva}
	 */
	public void setValorSinIva(Double valorSinIva) {
		this.valorSinIva = valorSinIva;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#valorIva}
	 */
	public Double getValorIva() {
		return valorIva;
	}

	/**
	 * Set Value
	 * @param valorIva {@link SmpaotRepuestosOtApi#valorIva}
	 */
	public void setValorIva(Double valorIva) {
		this.valorIva = valorIva;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#fechaFinGarantia}
	 */
	public LocalDate getFechaFinGarantia() {
		return fechaFinGarantia;
	}

	/**
	 * Set Value
	 * @param fechaFinGarantia {@link SmpaotRepuestosOtApi#fechaFinGarantia}
	 */
	public void setFechaFinGarantia(LocalDate fechaFinGarantia) {
		this.fechaFinGarantia = fechaFinGarantia;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotRepuestosOtApi#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#adicional}
	 */
	public Boolean getAdicional() {
		return adicional;
	}

	/**
	 * Set Value
	 * @param adicional {@link SmpaotRepuestosOtApi#adicional}
	 */
	public void setAdicional(Boolean adicional) {
		this.adicional = adicional;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#aprobado}
	 */
	public Boolean getAprobado() {
		return aprobado;
	}

	/**
	 * Set Value
	 * @param aprobado {@link SmpaotRepuestosOtApi#aprobado}
	 */
	public void setAprobado(Boolean aprobado) {
		this.aprobado = aprobado;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOtApi#evidencia}
	 */
	public String getEvidencia() {
		return evidencia;
	}

	/**
	 * Set Value
	 * @param evidencia {@link SmpaotRepuestosOtApi#evidencia}
	 */
	public void setEvidencia(String evidencia) {
		this.evidencia = evidencia;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmpaotRepuestosOtApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpaotRepuestosOtApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpaotRepuestosOtApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpaotRepuestosOtApi#canDelete}
	 */
	public void setCanDelete(Boolean canDelete) {
		this.canDelete = canDelete;
	}

	/*
	 * ********************************************************************************************
	 * 
	 * ********************************************************************************************
	 */	
	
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
		SmpaotRepuestosOtApi other = (SmpaotRepuestosOtApi) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("RepuestosOtApi [id=").append(id)
		.append(", otId=").append(otId)
		.append(", codigoRepuesto=").append(codigoRepuesto)
		.append(", unidades=").append(unidades)
		.append(", valorSinIva=").append(valorSinIva)
		.append(", valorIva=").append(valorIva)
		.append(", adicional=").append(adicional)
		.append(", aprobado=").append(aprobado)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
