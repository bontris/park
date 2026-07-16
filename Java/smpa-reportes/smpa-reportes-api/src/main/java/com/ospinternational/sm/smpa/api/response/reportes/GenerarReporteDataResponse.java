package com.ospinternational.sm.smpa.api.response.reportes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.GenerarReporteData;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################
//CONTENIDO DE USUARIO NO SOPORTADO. SOLO OPERA ENABLE/DISABLE
//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Respuesta de peticion API con un registro GenerarReporteData
 * @author OSP International
 *
 */
public class GenerarReporteDataResponse extends SmBaseResponse {
	
	/**  dato  */
	private GenerarReporteData data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link GenerarReporteDataResponse}
	 * @param data {@link GenerarReporteDataResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public GenerarReporteDataResponse(
			@JsonProperty("data") GenerarReporteData data,
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,			
			@JsonProperty("apiTraceId")String apiTraceId
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = data;
	}
	
	/*
	 * ********************************************************************************************
	 * 
	 * ********************************************************************************************
	 */		

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("GenerarReporteDataResponse [")
				.append("data=").append(data)
				.append(super.toString())
				.append("]");
		return builder.toString();
	}


	
	/*
	 * ********************************************************************************************
	 * Setter & Getter
	 * ********************************************************************************************
	 */		

	public GenerarReporteData getData() {
		return data;
	}

	public void setData(GenerarReporteData data) {
		this.data = data;
	}

	
	

}
