package com.ospinternational.sm.smpa.api.parameter.parametros;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.time.LocalDateTime;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion CalcularAnsParameter 
 * @author OSP International
 *
 */
public class CalcularAnsParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private LocalDateTime fechaInicio;
	private Long dias;
	
	
	@Override
	public String toString() {
		return "CalcularAnsParameter [fechaInicio=" + fechaInicio + ", dias=" + dias + "]";
	}
	
	public LocalDateTime getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(LocalDateTime fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public Long getDias() {
		return dias;
	}
	public void setDias(Long dias) {
		this.dias = dias;
	}



//*** SM-APPBUILDER:USER-CONTENT:END ***

}
