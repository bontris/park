package com.ospinternational.sm.smpa.api.response.ot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;

/**
 * Respuesta de peticion API con un registro TrazabilidadOtApi
 * @author OSP International
 *
 */
public class SmpaotTrazabilidadOtResponse extends SmBaseResponse {
	
	/**  id del registro  */
	private SmpaotTrazabilidadOtApi data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SmpaotTrazabilidadOtResponse}
	 * @param data {@link SmpaotTrazabilidadOtResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SmpaotTrazabilidadOtResponse(
			@JsonProperty("data") SmpaotTrazabilidadOtApi data,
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
		builder.append("OtResponse [")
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

	public SmpaotTrazabilidadOtApi getData() {
		return data;
	}

	public void setData(SmpaotTrazabilidadOtApi data) {
		this.data = data;
	}

	
	

}
