package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion AgregarRepuestoParameter 
 * @author OSP International
 *
 */
public class AgregarRepuestoParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private Long otId;
	
	private Long idRepuesto;
	
	private String codigoRepuesto;
	
	private String nombreRepuesto;
	
	private Integer unidades;
	
	private String notas;
	
	private Boolean adicional;
	
	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("AgregarRepuestoParameter [otId=").append(otId).append(", idRepuesto=").append(idRepuesto)
				.append(", codigoRepuesto=").append(codigoRepuesto).append(", nombreRepuesto=").append(nombreRepuesto)
				.append(", unidades=").append(unidades).append(", notas=").append(notas).append(", adicional=")
				.append(adicional).append("]");
		return builder.toString();
	}

	public Long getOtId() {
		return otId;
	}

	public void setOtId(Long otId) {
		this.otId = otId;
	}

	public Long getIdRepuesto() {
		return idRepuesto;
	}

	public void setIdRepuesto(Long idRepuesto) {
		this.idRepuesto = idRepuesto;
	}

	public String getCodigoRepuesto() {
		return codigoRepuesto;
	}

	public void setCodigoRepuesto(String codigoRepuesto) {
		this.codigoRepuesto = codigoRepuesto;
	}

	public String getNombreRepuesto() {
		return nombreRepuesto;
	}

	public void setNombreRepuesto(String nombreRepuesto) {
		this.nombreRepuesto = nombreRepuesto;
	}

	public Integer getUnidades() {
		return unidades;
	}

	public void setUnidades(Integer unidades) {
		this.unidades = unidades;
	}

	public String getNotas() {
		return notas;
	}

	public void setNotas(String notas) {
		this.notas = notas;
	}

	public Boolean getAdicional() {
		return adicional;
	}

	public void setAdicional(Boolean adicional) {
		this.adicional = adicional;
	}
	


//*** SM-APPBUILDER:USER-CONTENT:END ***

}
