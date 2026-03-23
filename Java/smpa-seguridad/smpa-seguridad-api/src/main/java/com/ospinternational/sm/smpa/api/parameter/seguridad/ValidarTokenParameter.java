package com.ospinternational.sm.smpa.api.parameter.seguridad;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion ValidarTokenParameter 
 * @author OSP International
 *
 */
public class ValidarTokenParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private String token;

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("ValidarTokenParameter [token=").append(token).append("]");
		return builder.toString();
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
