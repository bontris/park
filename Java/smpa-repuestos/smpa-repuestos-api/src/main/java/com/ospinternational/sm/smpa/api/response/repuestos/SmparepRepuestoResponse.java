package com.ospinternational.sm.smpa.api.response.repuestos;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;

/**
 * Respuesta de peticion API con un registro RepuestoApi
 * @author OSP International
 *
 */
public class SmparepRepuestoResponse extends SmBaseResponse {
	
	/**  id del registro  */
	private SmparepRepuestoApi data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SmparepRepuestoResponse}
	 * @param data {@link SmparepRepuestoResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SmparepRepuestoResponse(
			@JsonProperty("data") SmparepRepuestoApi data,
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
		builder.append("RepuestosResponse [")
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

	public SmparepRepuestoApi getData() {
		return data;
	}

	public void setData(SmparepRepuestoApi data) {
		this.data = data;
	}

	
	

}
