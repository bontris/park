package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.util.Map;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotEstadoOtApi;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion ActualizarOtParameter 
 * @author OSP International
 *
 */
public class ActualizarOtParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private Long otId;
	
	private SmpaotEstadoOtApi nuevoEstado;
	
	private String notas;
	
	private Map<String, String> parametros;


	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("ActualizarOtParameter [otId=").append(otId).append(", nuevoEstado=").append(nuevoEstado)
				.append(", notas=").append(notas).append(", parametros=").append(parametros).append("]");
		return builder.toString();
	}

	public Long getOtId() {
		return otId;
	}

	public void setOtId(Long otId) {
		this.otId = otId;
	}

	public SmpaotEstadoOtApi getNuevoEstado() {
		return nuevoEstado;
	}

	public void setNuevoEstado(SmpaotEstadoOtApi nuevoEstado) {
		this.nuevoEstado = nuevoEstado;
	}

	public String getNotas() {
		return notas;
	}

	public void setNotas(String notas) {
		this.notas = notas;
	}

	public Map<String, String> getParametros() {
		return parametros;
	}

	public void setParametros(Map<String, String> parametros) {
		this.parametros = parametros;
	}
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
