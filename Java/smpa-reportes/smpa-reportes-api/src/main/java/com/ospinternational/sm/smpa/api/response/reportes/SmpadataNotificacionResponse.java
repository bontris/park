package com.ospinternational.sm.smpa.api.response.reportes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;

/**
 * Respuesta de peticion API con un registro NotificacionApi
 * @author OSP International
 *
 */
public class SmpadataNotificacionResponse extends SmBaseResponse {
	
	/**  id del registro  */
	private SmpadataNotificacionApi data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SmpadataNotificacionResponse}
	 * @param data {@link SmpadataNotificacionResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SmpadataNotificacionResponse(
			@JsonProperty("data") SmpadataNotificacionApi data,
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

	public SmpadataNotificacionApi getData() {
		return data;
	}

	public void setData(SmpadataNotificacionApi data) {
		this.data = data;
	}

	
	

}
