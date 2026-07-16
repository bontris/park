package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion ConsultarContratosParameter 
 * @author OSP International
 *
 */
public class ConsultarContratosParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	/** Id de la organizacion del usuario para filtrar contratos */
	private Long organizacionId;

	public Long getOrganizacionId() {
		return organizacionId;
	}

	public void setOrganizacionId(Long organizacionId) {
		this.organizacionId = organizacionId;
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
