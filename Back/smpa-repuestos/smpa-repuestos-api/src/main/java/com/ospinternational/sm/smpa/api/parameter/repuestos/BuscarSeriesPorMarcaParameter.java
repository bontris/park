package com.ospinternational.sm.smpa.api.parameter.repuestos;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion BuscarSeriesPorMarcaParameter 
 * @author OSP International
 *
 */
public class BuscarSeriesPorMarcaParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private Long marcaId;
	
	private String filtro;
	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("BuscarSeriesPorMarcaParameter [marcaId=").append(marcaId).append(", filtro=").append(filtro)
				.append("]");
		return builder.toString();
	}

	public Long getMarcaId() {
		return marcaId;
	}

	public void setMarcaId(Long marcaId) {
		this.marcaId = marcaId;
	}

	public String getFiltro() {
		return filtro;
	}

	public void setFiltro(String filtro) {
		this.filtro = filtro;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
