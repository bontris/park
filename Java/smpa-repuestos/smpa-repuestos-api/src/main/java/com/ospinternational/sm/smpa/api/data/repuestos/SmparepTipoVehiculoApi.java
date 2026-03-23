package com.ospinternational.sm.smpa.api.data.repuestos;

import java.io.Serializable;
import com.ospinternational.sm.smpa.api.data.enums.repuestos.SmparepClaseVehiculoApi;

import com.ospinternational.sm.smpa.api.data.enums.repuestos.SmparepTipoCombustibleApi;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad TipoVehiculo
 * @author OSP International
 *
 */
public class SmparepTipoVehiculoApi implements Serializable {

	private static final long serialVersionUID = 1L;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	private String codigo;

	/** Marca */
	private SmparepMarcaApi marca;

	/** Serie */
	private SmparepSerieApi serie;

	/** Modelo */
	private Integer modelo;

	/** Clase Vehiculo */
	private SmparepClaseVehiculoApi clase;

	/** Combustible */
	private SmparepTipoCombustibleApi tipoCombustible;

	/** Cilindraje */
	private Integer cilindraje;


	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculoApi#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmparepTipoVehiculoApi#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculoApi#marca}
	 */
	public SmparepMarcaApi getMarca() {
		return marca;
	}

	/**
	 * Set Value
	 * @param marca {@link SmparepTipoVehiculoApi#marca}
	 */
	public void setMarca(SmparepMarcaApi marca) {
		this.marca = marca;
	}
	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculoApi#serie}
	 */
	public SmparepSerieApi getSerie() {
		return serie;
	}

	/**
	 * Set Value
	 * @param serie {@link SmparepTipoVehiculoApi#serie}
	 */
	public void setSerie(SmparepSerieApi serie) {
		this.serie = serie;
	}
	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculoApi#modelo}
	 */
	public Integer getModelo() {
		return modelo;
	}

	/**
	 * Set Value
	 * @param modelo {@link SmparepTipoVehiculoApi#modelo}
	 */
	public void setModelo(Integer modelo) {
		this.modelo = modelo;
	}
	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculoApi#clase}
	 */
	public SmparepClaseVehiculoApi getClase() {
		return clase;
	}

	/**
	 * Set Value
	 * @param clase {@link SmparepTipoVehiculoApi#clase}
	 */
	public void setClase(SmparepClaseVehiculoApi clase) {
		this.clase = clase;
	}
	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculoApi#tipoCombustible}
	 */
	public SmparepTipoCombustibleApi getTipoCombustible() {
		return tipoCombustible;
	}

	/**
	 * Set Value
	 * @param tipoCombustible {@link SmparepTipoVehiculoApi#tipoCombustible}
	 */
	public void setTipoCombustible(SmparepTipoCombustibleApi tipoCombustible) {
		this.tipoCombustible = tipoCombustible;
	}
	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculoApi#cilindraje}
	 */
	public Integer getCilindraje() {
		return cilindraje;
	}

	/**
	 * Set Value
	 * @param cilindraje {@link SmparepTipoVehiculoApi#cilindraje}
	 */
	public void setCilindraje(Integer cilindraje) {
		this.cilindraje = cilindraje;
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
	 * @return {@link SmparepTipoVehiculoApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmparepTipoVehiculoApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmparepTipoVehiculoApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmparepTipoVehiculoApi#canDelete}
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
		SmparepTipoVehiculoApi other = (SmparepTipoVehiculoApi) obj;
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
		builder.append("TipoVehiculoApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
