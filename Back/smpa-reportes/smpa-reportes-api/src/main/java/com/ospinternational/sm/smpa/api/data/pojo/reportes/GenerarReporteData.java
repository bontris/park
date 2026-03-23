package com.ospinternational.sm.smpa.api.data.pojo.reportes;

public class GenerarReporteData {
	
	private String codigoReporte;

	private boolean reporteOK;
	
	private String reporteCodigoMedia;
	
	private Integer avance;
	
	private String error;
	
	
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("GenerarReporteData [codigoReporte=").append(codigoReporte).append(", reporteOK=")
				.append(reporteOK).append(", reporteCodigoMedia=").append(reporteCodigoMedia).append(", avance=")
				.append(avance).append(", error=").append(error).append("]");
		return builder.toString();
	}

	public String getCodigoReporte() {
		return codigoReporte;
	}

	public void setCodigoReporte(String codigoReporte) {
		this.codigoReporte = codigoReporte;
	}

	public boolean isReporteOK() {
		return reporteOK;
	}

	public void setReporteOK(boolean reporteOK) {
		this.reporteOK = reporteOK;
	}

	public String getReporteCodigoMedia() {
		return reporteCodigoMedia;
	}

	public void setReporteCodigoMedia(String reporteCodigoMedia) {
		this.reporteCodigoMedia = reporteCodigoMedia;
	}

	public Integer getAvance() {
		return avance;
	}

	public void setAvance(Integer avance) {
		this.avance = avance;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}
	
}
