package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion CargaMasivaFacturasParameter 
 * @author OSP International
 *
 */
public class CargaMasivaFacturasParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private String fileCode;
	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("CargaMasivaFacturasParameter [fileCode=").append(fileCode).append("]");
		return builder.toString();
	}

	public String getFileCode() {
		return fileCode;
	}

	public void setFileCode(String fileCode) {
		this.fileCode = fileCode;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
