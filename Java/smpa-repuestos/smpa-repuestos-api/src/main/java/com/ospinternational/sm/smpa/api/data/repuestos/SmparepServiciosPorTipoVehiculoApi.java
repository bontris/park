package com.ospinternational.sm.smpa.api.data.repuestos;

import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad ServiciosPorTipoVehiculo
 * @author OSP International
 *
 */
public class SmparepServiciosPorTipoVehiculoApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Tipo Vehiculo */
	private SmparepTipoVehiculoApi tipoVehiculo;

	/** Servicio - Mano de Obra */
	private SmparepServicioApi servicio;


	/**
	 * Get Value
	 * @return {@link SmparepServiciosPorTipoVehiculoApi#tipoVehiculo}
	 */
	public SmparepTipoVehiculoApi getTipoVehiculo() {
		return tipoVehiculo;
	}

	/**
	 * Set Value
	 * @param tipoVehiculo {@link SmparepServiciosPorTipoVehiculoApi#tipoVehiculo}
	 */
	public void setTipoVehiculo(SmparepTipoVehiculoApi tipoVehiculo) {
		this.tipoVehiculo = tipoVehiculo;
	}
	/**
	 * Get Value
	 * @return {@link SmparepServiciosPorTipoVehiculoApi#servicio}
	 */
	public SmparepServicioApi getServicio() {
		return servicio;
	}

	/**
	 * Set Value
	 * @param servicio {@link SmparepServiciosPorTipoVehiculoApi#servicio}
	 */
	public void setServicio(SmparepServicioApi servicio) {
		this.servicio = servicio;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmparepServiciosPorTipoVehiculoApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmparepServiciosPorTipoVehiculoApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmparepServiciosPorTipoVehiculoApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmparepServiciosPorTipoVehiculoApi#canDelete}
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
		SmparepServiciosPorTipoVehiculoApi other = (SmparepServiciosPorTipoVehiculoApi) obj;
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
		builder.append("ServiciosPorTipoVehiculoApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
