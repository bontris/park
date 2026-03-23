package com.ospinternational.sm.smpa.api.response.entidades;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;

/**
 * Respuesta de peticion API con un registro EntidadApi
 * @author OSP International
 *
 */
public class SmpaentEntidadResponse extends SmBaseResponse {
	
	/**  id del registro  */
	private SmpaentEntidadApi data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SmpaentEntidadResponse}
	 * @param data {@link SmpaentEntidadResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SmpaentEntidadResponse(
			@JsonProperty("data") SmpaentEntidadApi data,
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
		builder.append("EntidadesResponse [")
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

	public SmpaentEntidadApi getData() {
		return data;
	}

	public void setData(SmpaentEntidadApi data) {
		this.data = data;
	}

	
	

}
