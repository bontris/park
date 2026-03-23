package com.ospinternational.sm.smpa.api.response.reportes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;

/**
 * Respuesta de peticion API con un registro SuscripcionTemaApi
 * @author OSP International
 *
 */
public class SmpadataSuscripcionTemaResponse extends SmBaseResponse {
	
	/**  id del registro  */
	private SmpadataSuscripcionTemaApi data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SmpadataSuscripcionTemaResponse}
	 * @param data {@link SmpadataSuscripcionTemaResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SmpadataSuscripcionTemaResponse(
			@JsonProperty("data") SmpadataSuscripcionTemaApi data,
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
		builder.append("ReportesResponse [")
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

	public SmpadataSuscripcionTemaApi getData() {
		return data;
	}

	public void setData(SmpadataSuscripcionTemaApi data) {
		this.data = data;
	}

	
	

}
