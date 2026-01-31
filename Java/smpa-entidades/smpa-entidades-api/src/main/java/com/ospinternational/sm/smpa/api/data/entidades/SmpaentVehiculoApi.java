package com.ospinternational.sm.smpa.api.data.entidades;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Vehiculo
 * @author OSP International
 *
 */
public class SmpaentVehiculoApi implements Serializable {

	private static final long serialVersionUID = 1L;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Placa */
	private String placa;

	/** Entidad */
	private SmpaentEntidadApi entidad;

	/** Alias o Identificador Alterno */
	private String alias;

	/** Marca */
	private String marca;

	/** Serie */
	private String serie;

	/** Modelo */
	private Integer modelo;

	/** Clase Vehiculo */
	private String claseVehiculo;

	/** Tipo Combustible */
	private String tipoCombustible;

	/** Activo */
	private Boolean activo;

	/** Creacion */
	private LocalDateTime creacion;

	/** Fecha Inicio Servicio */
	private LocalDate inicioServicio;

	/** Fecha Fin Servicio */
	private LocalDate finServicio;

	/** Observaciones */
	private String observaciones;


	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#placa}
	 */
	public String getPlaca() {
		return placa;
	}

	/**
	 * Set Value
	 * @param placa {@link SmpaentVehiculoApi#placa}
	 */
	public void setPlaca(String placa) {
		this.placa = placa;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#entidad}
	 */
	public SmpaentEntidadApi getEntidad() {
		return entidad;
	}

	/**
	 * Set Value
	 * @param entidad {@link SmpaentVehiculoApi#entidad}
	 */
	public void setEntidad(SmpaentEntidadApi entidad) {
		this.entidad = entidad;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#alias}
	 */
	public String getAlias() {
		return alias;
	}

	/**
	 * Set Value
	 * @param alias {@link SmpaentVehiculoApi#alias}
	 */
	public void setAlias(String alias) {
		this.alias = alias;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#marca}
	 */
	public String getMarca() {
		return marca;
	}

	/**
	 * Set Value
	 * @param marca {@link SmpaentVehiculoApi#marca}
	 */
	public void setMarca(String marca) {
		this.marca = marca;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#serie}
	 */
	public String getSerie() {
		return serie;
	}

	/**
	 * Set Value
	 * @param serie {@link SmpaentVehiculoApi#serie}
	 */
	public void setSerie(String serie) {
		this.serie = serie;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#modelo}
	 */
	public Integer getModelo() {
		return modelo;
	}

	/**
	 * Set Value
	 * @param modelo {@link SmpaentVehiculoApi#modelo}
	 */
	public void setModelo(Integer modelo) {
		this.modelo = modelo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#claseVehiculo}
	 */
	public String getClaseVehiculo() {
		return claseVehiculo;
	}

	/**
	 * Set Value
	 * @param claseVehiculo {@link SmpaentVehiculoApi#claseVehiculo}
	 */
	public void setClaseVehiculo(String claseVehiculo) {
		this.claseVehiculo = claseVehiculo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#tipoCombustible}
	 */
	public String getTipoCombustible() {
		return tipoCombustible;
	}

	/**
	 * Set Value
	 * @param tipoCombustible {@link SmpaentVehiculoApi#tipoCombustible}
	 */
	public void setTipoCombustible(String tipoCombustible) {
		this.tipoCombustible = tipoCombustible;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#activo}
	 */
	public Boolean getActivo() {
		return activo;
	}

	/**
	 * Set Value
	 * @param activo {@link SmpaentVehiculoApi#activo}
	 */
	public void setActivo(Boolean activo) {
		this.activo = activo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpaentVehiculoApi#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#inicioServicio}
	 */
	public LocalDate getInicioServicio() {
		return inicioServicio;
	}

	/**
	 * Set Value
	 * @param inicioServicio {@link SmpaentVehiculoApi#inicioServicio}
	 */
	public void setInicioServicio(LocalDate inicioServicio) {
		this.inicioServicio = inicioServicio;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#finServicio}
	 */
	public LocalDate getFinServicio() {
		return finServicio;
	}

	/**
	 * Set Value
	 * @param finServicio {@link SmpaentVehiculoApi#finServicio}
	 */
	public void setFinServicio(LocalDate finServicio) {
		this.finServicio = finServicio;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculoApi#observaciones}
	 */
	public String getObservaciones() {
		return observaciones;
	}

	/**
	 * Set Value
	 * @param observaciones {@link SmpaentVehiculoApi#observaciones}
	 */
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */
	 
	 
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;


	/**
	 * @return {@link SmpaentVehiculoApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpaentVehiculoApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpaentVehiculoApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpaentVehiculoApi#canDelete}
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
		SmpaentVehiculoApi other = (SmpaentVehiculoApi) obj;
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
		builder.append("VehiculoApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
