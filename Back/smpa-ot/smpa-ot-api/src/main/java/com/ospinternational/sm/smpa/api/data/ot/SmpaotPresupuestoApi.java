package com.ospinternational.sm.smpa.api.data.ot;

import java.time.LocalDateTime;
import java.io.Serializable;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotEstadoPresupuestoApi;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotCategoriaPresupuestoApi;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Presupuesto
 * @author OSP International
 *
 */
public class SmpaotPresupuestoApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Contrato */
	private SmpaotContratoApi contrato;

	/** Categoria del presupuesto */
	private SmpaotCategoriaPresupuestoApi categoria;

	/** Entidad u Organizacion */
	private SmpaotEntidadApi entidad;

	/** Taller */
	private SmpaotTallerApi taller;

	/** Valor presupuesto */
	private Double valorPresupuesto;

	/** Estado del presupuesto */
	private SmpaotEstadoPresupuestoApi estado;

	/** Notas u Observaciones */
	private String notas;

	/** Ultima Actualización */
	private LocalDateTime ultimaActualizacion;

	/** Valor Cerrado */
	private Double valorCerrado;

	/** Valor Reservado */
	private Double valorReservado;

	/** Mensajes Sistema */
	private String mensajesSistema;

	/** Indica que se genero alarma d epresupuesto */
	private Boolean alarmaGenerada;


	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#contrato}
	 */
	public SmpaotContratoApi getContrato() {
		return contrato;
	}

	/**
	 * Set Value
	 * @param contrato {@link SmpaotPresupuestoApi#contrato}
	 */
	public void setContrato(SmpaotContratoApi contrato) {
		this.contrato = contrato;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#categoria}
	 */
	public SmpaotCategoriaPresupuestoApi getCategoria() {
		return categoria;
	}

	/**
	 * Set Value
	 * @param categoria {@link SmpaotPresupuestoApi#categoria}
	 */
	public void setCategoria(SmpaotCategoriaPresupuestoApi categoria) {
		this.categoria = categoria;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#entidad}
	 */
	public SmpaotEntidadApi getEntidad() {
		return entidad;
	}

	/**
	 * Set Value
	 * @param entidad {@link SmpaotPresupuestoApi#entidad}
	 */
	public void setEntidad(SmpaotEntidadApi entidad) {
		this.entidad = entidad;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#taller}
	 */
	public SmpaotTallerApi getTaller() {
		return taller;
	}

	/**
	 * Set Value
	 * @param taller {@link SmpaotPresupuestoApi#taller}
	 */
	public void setTaller(SmpaotTallerApi taller) {
		this.taller = taller;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#valorPresupuesto}
	 */
	public Double getValorPresupuesto() {
		return valorPresupuesto;
	}

	/**
	 * Set Value
	 * @param valorPresupuesto {@link SmpaotPresupuestoApi#valorPresupuesto}
	 */
	public void setValorPresupuesto(Double valorPresupuesto) {
		this.valorPresupuesto = valorPresupuesto;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#estado}
	 */
	public SmpaotEstadoPresupuestoApi getEstado() {
		return estado;
	}

	/**
	 * Set Value
	 * @param estado {@link SmpaotPresupuestoApi#estado}
	 */
	public void setEstado(SmpaotEstadoPresupuestoApi estado) {
		this.estado = estado;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotPresupuestoApi#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#ultimaActualizacion}
	 */
	public LocalDateTime getUltimaActualizacion() {
		return ultimaActualizacion;
	}

	/**
	 * Set Value
	 * @param ultimaActualizacion {@link SmpaotPresupuestoApi#ultimaActualizacion}
	 */
	public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) {
		this.ultimaActualizacion = ultimaActualizacion;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#valorCerrado}
	 */
	public Double getValorCerrado() {
		return valorCerrado;
	}

	/**
	 * Set Value
	 * @param valorCerrado {@link SmpaotPresupuestoApi#valorCerrado}
	 */
	public void setValorCerrado(Double valorCerrado) {
		this.valorCerrado = valorCerrado;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#valorReservado}
	 */
	public Double getValorReservado() {
		return valorReservado;
	}

	/**
	 * Set Value
	 * @param valorReservado {@link SmpaotPresupuestoApi#valorReservado}
	 */
	public void setValorReservado(Double valorReservado) {
		this.valorReservado = valorReservado;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#mensajesSistema}
	 */
	public String getMensajesSistema() {
		return mensajesSistema;
	}

	/**
	 * Set Value
	 * @param mensajesSistema {@link SmpaotPresupuestoApi#mensajesSistema}
	 */
	public void setMensajesSistema(String mensajesSistema) {
		this.mensajesSistema = mensajesSistema;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuestoApi#alarmaGenerada}
	 */
	public Boolean getAlarmaGenerada() {
		return alarmaGenerada;
	}

	/**
	 * Set Value
	 * @param alarmaGenerada {@link SmpaotPresupuestoApi#alarmaGenerada}
	 */
	public void setAlarmaGenerada(Boolean alarmaGenerada) {
		this.alarmaGenerada = alarmaGenerada;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmpaotPresupuestoApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpaotPresupuestoApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpaotPresupuestoApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpaotPresupuestoApi#canDelete}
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
		SmpaotPresupuestoApi other = (SmpaotPresupuestoApi) obj;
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
		builder.append("PresupuestoApi [id=").append(id)
		.append(", categoria=").append(categoria)
		.append(", estado=").append(estado)
		.append(", valorCerrado=").append(valorCerrado)
		.append(", valorReservado=").append(valorReservado)
		.append(", mensajesSistema=").append(mensajesSistema)
		.append(", alarmaGenerada=").append(alarmaGenerada)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
