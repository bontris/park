package com.ospinternational.sm.smpa.api.data.ot;

import java.time.LocalDateTime;
import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad ServiciosOt
 * @author OSP International
 *
 */
public class SmpaotServiciosOtApi implements Serializable {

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
	private String codigoServicio;

	/** Nombre servicio */
	private String nombreServicio;

	/** Valor sin IVA */
	private Double valorSinIva;

	/** Valor IVA */
	private Double valorIva;

	/** Descripción */
	private String notas;

	/** Es adicional */
	private Boolean adicional;

	/** Aprobado */
	private Boolean aprobado;

	/** Unidades del servicio */
	private Integer unidades;

	/** Evidencia */
	private String evidencia;


	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#otId}
	 */
	public Long getOtId() {
		return otId;
	}

	/**
	 * Set Value
	 * @param otId {@link SmpaotServiciosOtApi#otId}
	 */
	public void setOtId(Long otId) {
		this.otId = otId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpaotServiciosOtApi#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpaotServiciosOtApi#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#codigoServicio}
	 */
	public String getCodigoServicio() {
		return codigoServicio;
	}

	/**
	 * Set Value
	 * @param codigoServicio {@link SmpaotServiciosOtApi#codigoServicio}
	 */
	public void setCodigoServicio(String codigoServicio) {
		this.codigoServicio = codigoServicio;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#nombreServicio}
	 */
	public String getNombreServicio() {
		return nombreServicio;
	}

	/**
	 * Set Value
	 * @param nombreServicio {@link SmpaotServiciosOtApi#nombreServicio}
	 */
	public void setNombreServicio(String nombreServicio) {
		this.nombreServicio = nombreServicio;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#valorSinIva}
	 */
	public Double getValorSinIva() {
		return valorSinIva;
	}

	/**
	 * Set Value
	 * @param valorSinIva {@link SmpaotServiciosOtApi#valorSinIva}
	 */
	public void setValorSinIva(Double valorSinIva) {
		this.valorSinIva = valorSinIva;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#valorIva}
	 */
	public Double getValorIva() {
		return valorIva;
	}

	/**
	 * Set Value
	 * @param valorIva {@link SmpaotServiciosOtApi#valorIva}
	 */
	public void setValorIva(Double valorIva) {
		this.valorIva = valorIva;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotServiciosOtApi#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#adicional}
	 */
	public Boolean getAdicional() {
		return adicional;
	}

	/**
	 * Set Value
	 * @param adicional {@link SmpaotServiciosOtApi#adicional}
	 */
	public void setAdicional(Boolean adicional) {
		this.adicional = adicional;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#aprobado}
	 */
	public Boolean getAprobado() {
		return aprobado;
	}

	/**
	 * Set Value
	 * @param aprobado {@link SmpaotServiciosOtApi#aprobado}
	 */
	public void setAprobado(Boolean aprobado) {
		this.aprobado = aprobado;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#unidades}
	 */
	public Integer getUnidades() {
		return unidades;
	}

	/**
	 * Set Value
	 * @param unidades {@link SmpaotServiciosOtApi#unidades}
	 */
	public void setUnidades(Integer unidades) {
		this.unidades = unidades;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOtApi#evidencia}
	 */
	public String getEvidencia() {
		return evidencia;
	}

	/**
	 * Set Value
	 * @param evidencia {@link SmpaotServiciosOtApi#evidencia}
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
	 * @return {@link SmpaotServiciosOtApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpaotServiciosOtApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpaotServiciosOtApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpaotServiciosOtApi#canDelete}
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
		SmpaotServiciosOtApi other = (SmpaotServiciosOtApi) obj;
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
		builder.append("ServiciosOtApi [id=").append(id)
		.append(", otId=").append(otId)
		.append(", codigoServicio=").append(codigoServicio)
		.append(", valorSinIva=").append(valorSinIva)
		.append(", valorIva=").append(valorIva)
		.append(", adicional=").append(adicional)
		.append(", aprobado=").append(aprobado)
		.append(", unidades=").append(unidades)
		.append(", evidencia=").append(evidencia)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
