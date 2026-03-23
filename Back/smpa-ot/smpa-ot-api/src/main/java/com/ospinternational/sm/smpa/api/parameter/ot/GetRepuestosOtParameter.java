package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion GetRepuestosOtParameter 
 * @author OSP International
 *
 */
public class GetRepuestosOtParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private Long otId;
	
	private Boolean adicionales;



	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("GetRepuestosOtParameter [otId=").append(otId).append(", adicionales=").append(adicionales)
				.append("]");
		return builder.toString();
	}

	public Long getOtId() {
		return otId;
	}

	public void setOtId(Long otId) {
		this.otId = otId;
	}

	public Boolean getAdicionales() {
		return adicionales;
	}

	public void setAdicionales(Boolean adicionales) {
		this.adicionales = adicionales;
	}


//*** SM-APPBUILDER:USER-CONTENT:END ***

}
