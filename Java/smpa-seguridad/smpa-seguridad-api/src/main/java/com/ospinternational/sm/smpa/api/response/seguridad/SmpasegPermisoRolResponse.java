package com.ospinternational.sm.smpa.api.response.seguridad;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoRolApi;

/**
 * Respuesta de peticion API con un registro PermisoRolApi
 * @author OSP International
 *
 */
public class SmpasegPermisoRolResponse extends SmBaseResponse {
	
	/**  id del registro  */
	private SmpasegPermisoRolApi data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SmpasegPermisoRolResponse}
	 * @param data {@link SmpasegPermisoRolResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SmpasegPermisoRolResponse(
			@JsonProperty("data") SmpasegPermisoRolApi data,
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

	public SmpasegPermisoRolApi getData() {
		return data;
	}

	public void setData(SmpasegPermisoRolApi data) {
		this.data = data;
	}

	
	

}
