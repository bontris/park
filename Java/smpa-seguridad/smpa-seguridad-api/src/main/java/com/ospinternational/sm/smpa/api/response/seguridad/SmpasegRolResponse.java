package com.ospinternational.sm.smpa.api.response.seguridad;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegRolApi;

/**
 * Respuesta de peticion API con un registro RolApi
 * @author OSP International
 *
 */
public class SmpasegRolResponse extends SmBaseResponse {
	
	/**  id del registro  */
	private SmpasegRolApi data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SmpasegRolResponse}
	 * @param data {@link SmpasegRolResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SmpasegRolResponse(
			@JsonProperty("data") SmpasegRolApi data,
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
		builder.append("SeguridadResponse [")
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

	public SmpasegRolApi getData() {
		return data;
	}

	public void setData(SmpasegRolApi data) {
		this.data = data;
	}

	
	

}
