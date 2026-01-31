package com.ospinternational.sm.smpa.api.data.pojo.seguridad;

import java.util.List;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public class PermisoDto{
	/** rolId */
	private Long rolId;


	/** roleCode */
	private String roleCode;


	/** Lista de Permisos */
	private List<String> permisos;


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/**  @return {@link PermisoDto#rolId} */
	public Long getRolId() {
		return rolId;
	}

	/**  @param rolId {@link PermisoDto#rolId} */
	public void setRolId(Long rolId) {
		this.rolId = rolId;
	}


	/**  @return {@link PermisoDto#roleCode} */
	public String getRoleCode() {
		return roleCode;
	}

	/**  @param roleCode {@link PermisoDto#roleCode} */
	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}


	/**  @return {@link PermisoDto#permisos} */
	public List<String> getPermisos() {
		return permisos;
	}

	/**  @param permisos {@link PermisoDto#permisos} */
	public void setPermisos(List<String> permisos) {
		this.permisos = permisos;
	}


}


