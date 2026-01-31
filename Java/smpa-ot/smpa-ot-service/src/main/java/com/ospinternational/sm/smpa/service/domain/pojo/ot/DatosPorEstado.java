package com.ospinternational.sm.smpa.service.domain.pojo.ot;

import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoOt;

public class DatosPorEstado {
	
	private SmpaotEstadoOt estado;
	
	private Long count;
	
	private String alarma;
	
	

	public String getAlarma() {
		return alarma;
	}

	public void setAlarma(String alarma) {
		this.alarma = alarma;
	}

	public DatosPorEstado(SmpaotEstadoOt estado, Long count) {
		super();
		this.estado = estado;
		this.count = count;
	}
	
	public DatosPorEstado(String alarma, Long count) {
		super();
		this.alarma = alarma;
		this.count = count;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("DatosPorEstado [estado=").append(estado).append(", count=").append(count).append("]");
		return builder.toString();
	}

	public SmpaotEstadoOt getEstado() {
		return estado;
	}

	public void setEstado(SmpaotEstadoOt estado) {
		this.estado = estado;
	}

	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}
	
	

}
