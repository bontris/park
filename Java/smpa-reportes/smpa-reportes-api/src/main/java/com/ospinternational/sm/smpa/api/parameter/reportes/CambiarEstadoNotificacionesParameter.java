package com.ospinternational.sm.smpa.api.parameter.reportes;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion CambiarEstadoNotificacionesParameter 
 * @author OSP International
 *
 */
public class CambiarEstadoNotificacionesParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private Long notificationId;
	
	private Boolean entregado;
	
	private Boolean leido;
	
	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("CambiarEstadoNotificacionesParameter [notificationId=").append(notificationId)
				.append(", entregado=").append(entregado).append(", leido=").append(leido).append("]");
		return builder.toString();
	}

	public Long getNotificationId() {
		return notificationId;
	}

	public void setNotificationId(Long notificationId) {
		this.notificationId = notificationId;
	}

	public Boolean getEntregado() {
		return entregado;
	}

	public void setEntregado(Boolean entregado) {
		this.entregado = entregado;
	}

	public Boolean getLeido() {
		return leido;
	}

	public void setLeido(Boolean leido) {
		this.leido = leido;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
