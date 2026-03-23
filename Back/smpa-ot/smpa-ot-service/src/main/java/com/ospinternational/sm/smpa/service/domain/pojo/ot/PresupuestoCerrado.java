package com.ospinternational.sm.smpa.service.domain.pojo.ot;


public class PresupuestoCerrado {
	private Long valorCerrado;
	private Long valorPresupuesto;
	private Long valorReservado;
	private String taller;
	private String entidad;
	
	public Long getValorCerrado() {
		return valorCerrado;
	}
	public void setValorCerrado(Long valorCerrado) {
		this.valorCerrado = valorCerrado;
	}
	public Long getValorPresupuesto() {
		return valorPresupuesto;
	}
	public void setValorPresupuesto(Long valorPresupuesto) {
		this.valorPresupuesto = valorPresupuesto;
	}
	
	public Long getValorReservado() {
		return valorReservado;
	}
	public void setValorReservado(Long valorReservado) {
		this.valorReservado = valorReservado;
	}
	public String getTaller() {
		return taller;
	}
	public void setTaller(String taller) {
		this.taller = taller;
	}
	public String getEntidad() {
		return entidad;
	}
	public void setEntidad(String entidad) {
		this.entidad = entidad;
	}
	
	public PresupuestoCerrado(Long valorCerrado, String taller, String entidad) {
		super();
		this.taller = taller;
		this.entidad = entidad;
		this.valorCerrado = valorCerrado;
	}
	public PresupuestoCerrado(Long valorCerrado, Long valorPresupuesto, Long valorReservado, String taller,
			String entidad) {
		super();
		this.valorCerrado = valorCerrado;
		this.valorPresupuesto = valorPresupuesto;
		this.valorReservado = valorReservado;
		this.taller = taller;
		this.entidad = entidad;
	}
	
	
}
