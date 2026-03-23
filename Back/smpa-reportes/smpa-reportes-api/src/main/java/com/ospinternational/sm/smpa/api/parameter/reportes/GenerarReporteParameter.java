package com.ospinternational.sm.smpa.api.parameter.reportes;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.util.List;

import com.ospinternational.sm.api.data.list.FilterItem;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion GenerarReporteParameter 
 * @author OSP International
 *
 */
public class GenerarReporteParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private String tipo;
	
	private String parametros;
	
	private List<FilterItem> filterList;
	
	private boolean override;

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("GenerarReporteParameter [tipo=").append(tipo).append(", parametros=").append(parametros)
				.append(", filterList=").append(filterList).append("]");
		return builder.toString();
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getParametros() {
		return parametros;
	}

	public void setParametros(String parametros) {
		this.parametros = parametros;
	}

	public List<FilterItem> getFilterList() {
		return filterList;
	}

	public void setFilterList(List<FilterItem> filterList) {
		this.filterList = filterList;
	}

	/**
	 * @return the override
	 */
	public boolean isOverride() {
		return override;
	}

	/**
	 * @param override the override to set
	 */
	public void setOverride(boolean override) {
		this.override = override;
	}
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
