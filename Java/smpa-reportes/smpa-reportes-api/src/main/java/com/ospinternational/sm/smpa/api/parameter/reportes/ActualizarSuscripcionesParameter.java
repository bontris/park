package com.ospinternational.sm.smpa.api.parameter.reportes;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.util.List;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionData;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion ActualizarSuscripcionesParameter 
 * @author OSP International
 *
 */
public class ActualizarSuscripcionesParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private List<SuscripcionData> listaSuscripciones;
	
	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("ActualizarSuscripcionesParameter [listaSuscripciones=").append(listaSuscripciones).append("]");
		return builder.toString();
	}

	public List<SuscripcionData> getListaSuscripciones() {
		return listaSuscripciones;
	}

	public void setListaSuscripciones(List<SuscripcionData> listaSuscripciones) {
		this.listaSuscripciones = listaSuscripciones;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
