package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotPrioridadOtApi;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion CrearOtParameter 
 * @author OSP International
 *
 */
public class CrearOtParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private String placa;

	private String descripcion;
	
	private SmpaotPrioridadOtApi prioridad;
	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("CrearOtParameter [placa=").append(placa).append(", descripcion=").append(descripcion)
				.append(", prioridad=").append(prioridad).append("]");
		return builder.toString();
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public SmpaotPrioridadOtApi getPrioridad() {
		return prioridad;
	}


	public void setPrioridad(SmpaotPrioridadOtApi prioridad) {
		this.prioridad = prioridad;
	}
	
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
