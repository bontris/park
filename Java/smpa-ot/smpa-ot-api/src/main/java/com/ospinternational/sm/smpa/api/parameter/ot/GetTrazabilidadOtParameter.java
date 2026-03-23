package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion GetTrazabilidadOtParameter 
 * @author OSP International
 *
 */
public class GetTrazabilidadOtParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private Long otId;

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("GetTrazabilidadOtParameter [otId=").append(otId).append("]");
		return builder.toString();
	}

	public Long getOtId() {
		return otId;
	}

	public void setOtId(Long otId) {
		this.otId = otId;
	}
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
