package com.ospinternational.sm.smpa.api.parameter.seguridad;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion CambiarPasswordParameter 
 * @author OSP International
 *
 */
public class CambiarPasswordParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	private String password;
	private String passwordOld;
	private Long userId;
	private String userEmail;
	private String token;
	private String rolUsuario;
	
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getPasswordOld() {
		return passwordOld;
	}
	public void setPasswordOld(String passwordOld) {
		this.passwordOld = passwordOld;
	}
	/**
	 * @return the token
	 */
	public String getToken() {
		return token;
	}
	public String getRolUsuario() {
		return rolUsuario;
	}
	public void setRolUsuario(String rolUsuario) {
		this.rolUsuario = rolUsuario;
	}
	
	
	
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
