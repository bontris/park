package com.ospinternational.sm.smpa.api.data.ot;

import java.time.LocalDateTime;
import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad TrazabilidadOt
 * @author OSP International
 *
 */
public class SmpaotTrazabilidadOtApi implements Serializable {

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

	/** Fecha en que termina el estado */
	private LocalDateTime fechaFin;

	/** Usuario */
	private String usuario;

	/** Descripción puesta por el sistema */
	private String descripcion;

	/** Notas de usuario */
	private String notas;

	/** Fecha limite para estado */
	private LocalDateTime fechaLimite;


	/**
	 * Get Value
	 * @return {@link SmpaotTrazabilidadOtApi#otId}
	 */
	public Long getOtId() {
		return otId;
	}

	/**
	 * Set Value
	 * @param otId {@link SmpaotTrazabilidadOtApi#otId}
	 */
	public void setOtId(Long otId) {
		this.otId = otId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotTrazabilidadOtApi#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpaotTrazabilidadOtApi#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotTrazabilidadOtApi#fechaFin}
	 */
	public LocalDateTime getFechaFin() {
		return fechaFin;
	}

	/**
	 * Set Value
	 * @param fechaFin {@link SmpaotTrazabilidadOtApi#fechaFin}
	 */
	public void setFechaFin(LocalDateTime fechaFin) {
		this.fechaFin = fechaFin;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotTrazabilidadOtApi#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpaotTrazabilidadOtApi#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotTrazabilidadOtApi#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpaotTrazabilidadOtApi#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotTrazabilidadOtApi#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotTrazabilidadOtApi#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotTrazabilidadOtApi#fechaLimite}
	 */
	public LocalDateTime getFechaLimite() {
		return fechaLimite;
	}

	/**
	 * Set Value
	 * @param fechaLimite {@link SmpaotTrazabilidadOtApi#fechaLimite}
	 */
	public void setFechaLimite(LocalDateTime fechaLimite) {
		this.fechaLimite = fechaLimite;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmpaotTrazabilidadOtApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpaotTrazabilidadOtApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpaotTrazabilidadOtApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpaotTrazabilidadOtApi#canDelete}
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
		SmpaotTrazabilidadOtApi other = (SmpaotTrazabilidadOtApi) obj;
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
		builder.append("TrazabilidadOtApi [id=").append(id)
		.append(", otId=").append(otId)
		.append(", fecha=").append(fecha)
		.append(", usuario=").append(usuario)
		.append(", descripcion=").append(descripcion)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
