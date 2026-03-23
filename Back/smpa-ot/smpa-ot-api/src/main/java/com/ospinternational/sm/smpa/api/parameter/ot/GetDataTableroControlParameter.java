package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.time.LocalDate;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion GetDataTableroControlParameter 
 * @author OSP International
 *
 */
public class GetDataTableroControlParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	/** String con el tipo de datos que se van a consultar */
	private String tipoDatos;
	
	private LocalDate inicio;
	
	private LocalDate fin;
	
	private Long entidadId;
	
	private Long tallerId;
	
	private Long contratoId;
	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("GetDataTableroControlParameter [tipoDatos=").append(tipoDatos).append(", inicio=")
				.append(inicio).append(", fin=").append(fin).append(", entidadId=").append(entidadId)
				.append(", tallerId=").append(tallerId)	.append(", contratoId=").append(contratoId).append("]");
		return builder.toString();
	}

	public String getTipoDatos() {
		return tipoDatos;
	}

	public void setTipoDatos(String tipoDatos) {
		this.tipoDatos = tipoDatos;
	}

	public LocalDate getInicio() {
		return inicio;
	}

	public void setInicio(LocalDate inicio) {
		this.inicio = inicio;
	}

	public LocalDate getFin() {
		return fin;
	}

	public void setFin(LocalDate fin) {
		this.fin = fin;
	}

	public Long getEntidadId() {
		return entidadId;
	}

	public void setEntidadId(Long entidadId) {
		this.entidadId = entidadId;
	}

	public Long getTallerId() {
		return tallerId;
	}

	public void setTallerId(Long tallerId) {
		this.tallerId = tallerId;
	}

	public Long getContratoId() {
		return contratoId;
	}

	public void setContratoId(Long contratoId) {
		this.contratoId = contratoId;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
