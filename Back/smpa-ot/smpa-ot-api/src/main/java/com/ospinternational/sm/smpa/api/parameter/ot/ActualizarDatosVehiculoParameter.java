package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion ActualizarDatosVehiculoParameter 
 * @author OSP International
 *
 */
public class ActualizarDatosVehiculoParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	/** Placa Vehiculo, es el criterio de busqueda. Los demas datos son para actualizar
	 * Si los datos son null no los actualiza
	 *  */
	private String placa;

	/** Alias del Vehiculo de la orden de trabajo */
	private String alias;

	/** Marca */
	private String marca;

	/** Serie */
	private String serie;

	/** Clase Vehiculo */
	private String claseVehiculo;

	/** Datos Extra Vehiculo */
	private String datosExtraVehiculo;
	
	

	@Override
	public String toString() {
		return "ActualizarDatosVehiculoParameter [placa=" + placa + ", alias=" + alias + ", marca=" + marca + ", serie="
				+ serie + ", claseVehiculo=" + claseVehiculo + ", datosExtraVehiculo=" + datosExtraVehiculo + "]";
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public String getClaseVehiculo() {
		return claseVehiculo;
	}

	public void setClaseVehiculo(String claseVehiculo) {
		this.claseVehiculo = claseVehiculo;
	}

	public String getDatosExtraVehiculo() {
		return datosExtraVehiculo;
	}

	public void setDatosExtraVehiculo(String datosExtraVehiculo) {
		this.datosExtraVehiculo = datosExtraVehiculo;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
