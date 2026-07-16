package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.api.data.ApiHeader;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion ActualizarPresupuestoParameter 
 * @author OSP International
 *
 */
public class ActualizarPresupuestoParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	/** Contrato Id a recalcular */
	private Long contratoId;
	
	/** Si diferente d enull actualiza los presupuestos relacionados a la ot */
	private Long otId;
	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("ActualizarPresupuestoParameter [contratoId=").append(contratoId).append(", otId=").append(otId)
				.append("]");
		return builder.toString();
	}
	
	public ActualizarPresupuestoParameter() {
		super();
	}
	
	
	public ActualizarPresupuestoParameter(ApiHeader header, Long contratoId, Long otId) {
		super(header);
		this.contratoId = contratoId;
		this.otId = otId;
	}	

	public Long getContratoId() {
		return contratoId;
	}

	public void setContratoId(Long contratoId) {
		this.contratoId = contratoId;
	}

	public Long getOtId() {
		return otId;
	}

	public void setOtId(Long otId) {
		this.otId = otId;
	}



	
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
