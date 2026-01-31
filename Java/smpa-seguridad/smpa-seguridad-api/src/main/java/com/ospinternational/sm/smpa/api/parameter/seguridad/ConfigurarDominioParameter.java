package com.ospinternational.sm.smpa.api.parameter.seguridad;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion ConfigurarDominioParameter 
 * @author OSP International
 *
 */
public class ConfigurarDominioParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private String action;
	
	private String tenantId;

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("ConfigurarDominioParameter [action=").append(action).append(", tenantId=").append(tenantId)
				.append("]");
		return builder.toString();
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getTenantId() {
		return tenantId;
	}

	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
