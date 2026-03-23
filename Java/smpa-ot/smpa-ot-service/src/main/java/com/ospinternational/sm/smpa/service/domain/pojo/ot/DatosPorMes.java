package com.ospinternational.sm.smpa.service.domain.pojo.ot;

import java.time.LocalDate;
import java.util.Date;

import com.ospinternational.sm.util.date.DateUtils;

public class DatosPorMes {
	
	private LocalDate periodo;
	
	private Long count;
	
	private Long count2;
	
	private Double totalCerrado;
	
	
	

	public DatosPorMes(LocalDate periodo, Long count, Long count2, Double totalCerrado) {
		super();
		this.periodo = periodo;
		this.count = count;
		this.count2 = count2;
		this.totalCerrado = totalCerrado;
	}
	
	public DatosPorMes(Date periodo, Long count, Long count2, Double totalCerrado) {
		super();
		this.periodo = DateUtils.date2LocalDate(periodo);
		this.count = count;
		this.count2 = count2;
		this.totalCerrado = totalCerrado;
	}	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("DatosPorMes [periodo=").append(periodo).append(", count=").append(count).append(", count2=")
				.append(count2).append(", totalCerrado=").append(totalCerrado).append("]");
		return builder.toString();
	}

	public LocalDate getPeriodo() {
		return periodo;
	}

	public void setPeriodo(LocalDate periodo) {
		this.periodo = periodo;
	}

	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}

	public Long getCount2() {
		return count2;
	}

	public void setCount2(Long count2) {
		this.count2 = count2;
	}

	public Double getTotalCerrado() {
		return totalCerrado;
	}

	public void setTotalCerrado(Double totalCerrado) {
		this.totalCerrado = totalCerrado;
	}
	
	

}
