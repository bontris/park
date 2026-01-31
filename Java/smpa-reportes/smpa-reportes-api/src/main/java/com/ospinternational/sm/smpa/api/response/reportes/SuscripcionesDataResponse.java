package com.ospinternational.sm.smpa.api.response.reportes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionesData;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################
//CONTENIDO DE USUARIO NO SOPORTADO. SOLO OPERA ENABLE/DISABLE
//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Respuesta de peticion API con un registro SuscripcionesData
 * @author OSP International
 *
 */
public class SuscripcionesDataResponse extends SmBaseResponse {
	
	/**  dato  */
	private SuscripcionesData data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SuscripcionesDataResponse}
	 * @param data {@link SuscripcionesDataResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SuscripcionesDataResponse(
			@JsonProperty("data") SuscripcionesData data,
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
		builder.append("SuscripcionesDataResponse [")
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

	public SuscripcionesData getData() {
		return data;
	}

	public void setData(SuscripcionesData data) {
		this.data = data;
	}

	
	

}
