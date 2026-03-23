package com.ospinternational.sm.smpa.api.parameter.seguridad;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion GetRolPermisoParameter 
 * @author OSP International
 *
 */
public class GetRolPermisoParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private Long rolId;
	
	private Long permisoId;

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("GetRolPermisoParameter [rolId=").append(rolId).append(", permisoId=").append(permisoId)
				.append("]");
		return builder.toString();
	}

	public Long getRolId() {
		return rolId;
	}

	public void setRolId(Long rolId) {
		this.rolId = rolId;
	}

	public Long getPermisoId() {
		return permisoId;
	}

	public void setPermisoId(Long permisoId) {
		this.permisoId = permisoId;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
