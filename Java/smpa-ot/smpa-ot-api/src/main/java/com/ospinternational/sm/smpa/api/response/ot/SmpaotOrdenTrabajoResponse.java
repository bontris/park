package com.ospinternational.sm.smpa.api.response.ot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;

/**
 * Respuesta de peticion API con un registro OrdenTrabajoApi
 * @author OSP International
 *
 */
public class SmpaotOrdenTrabajoResponse extends SmBaseResponse {
	
	/**  id del registro  */
	private SmpaotOrdenTrabajoApi data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SmpaotOrdenTrabajoResponse}
	 * @param data {@link SmpaotOrdenTrabajoResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SmpaotOrdenTrabajoResponse(
			@JsonProperty("data") SmpaotOrdenTrabajoApi data,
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

	public SmpaotOrdenTrabajoApi getData() {
		return data;
	}

	public void setData(SmpaotOrdenTrabajoApi data) {
		this.data = data;
	}

	
	

}
