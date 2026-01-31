package com.ospinternational.sm.smpa.api.response.seguridad;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegAuditoriaUsuariosApi;

/**
 * Respuesta de peticion API con un registro AuditoriaUsuariosApi
 * @author OSP International
 *
 */
public class SmpasegAuditoriaUsuariosResponse extends SmBaseResponse {
	
	/**  id del registro  */
	private SmpasegAuditoriaUsuariosApi data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SmpasegAuditoriaUsuariosResponse}
	 * @param data {@link SmpasegAuditoriaUsuariosResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SmpasegAuditoriaUsuariosResponse(
			@JsonProperty("data") SmpasegAuditoriaUsuariosApi data,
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

	public SmpasegAuditoriaUsuariosApi getData() {
		return data;
	}

	public void setData(SmpasegAuditoriaUsuariosApi data) {
		this.data = data;
	}

	
	

}
