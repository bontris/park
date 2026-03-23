package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion EditarOtParameter 
 * @author OSP International
 *
 */
public class EditarOtParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private Long otId;
	
	private String descripcion;
	
	private Long tipoMantenimientoId;

	public Long getTipoMantenimientoId() {
		return tipoMantenimientoId;
	}

	public void setTipoMantenimientoId(Long tipoMantenimientoId) {
		this.tipoMantenimientoId = tipoMantenimientoId;
	}

	public Long getOtId() {
		return otId;
	}

	public void setOtId(Long otId) {
		this.otId = otId;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
