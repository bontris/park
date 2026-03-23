package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion AgregarServicioParameter 
 * @author OSP International
 *
 */
public class AgregarServicioParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private Long otId;
	
	private Long idServicio;
	
	private String codigoServicio;
	
	private String nombreServicio;
	
	private String notas;
	
	private Boolean adicional;
	
	private Integer unidades;
	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("AgregarServicioParameter [otId=").append(otId).append(", idServicio=").append(idServicio)
				.append(", codigoServicio=").append(codigoServicio).append(", nombreServicio=").append(nombreServicio)
				.append(", notas=").append(notas).append(", adicional=").append(adicional).append(", unidades=").append(unidades).append("]");
		return builder.toString();
	}

	public Long getOtId() {
		return otId;
	}

	public void setOtId(Long otId) {
		this.otId = otId;
	}

	public Long getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(Long idServicio) {
		this.idServicio = idServicio;
	}

	public String getCodigoServicio() {
		return codigoServicio;
	}

	public void setCodigoServicio(String codigoServicio) {
		this.codigoServicio = codigoServicio;
	}

	public String getNombreServicio() {
		return nombreServicio;
	}

	public void setNombreServicio(String nombreServicio) {
		this.nombreServicio = nombreServicio;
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

	public Integer getUnidades() {
		return unidades;
	}

	public void setUnidades(Integer unidades) {
		this.unidades = unidades;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
