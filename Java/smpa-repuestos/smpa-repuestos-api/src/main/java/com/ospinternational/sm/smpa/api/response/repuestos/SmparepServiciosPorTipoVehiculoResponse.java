package com.ospinternational.sm.smpa.api.response.repuestos;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;

/**
 * Respuesta de peticion API con un registro ServiciosPorTipoVehiculoApi
 * @author OSP International
 *
 */
public class SmparepServiciosPorTipoVehiculoResponse extends SmBaseResponse {
	
	/**  id del registro  */
	private SmparepServiciosPorTipoVehiculoApi data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SmparepServiciosPorTipoVehiculoResponse}
	 * @param data {@link SmparepServiciosPorTipoVehiculoResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SmparepServiciosPorTipoVehiculoResponse(
			@JsonProperty("data") SmparepServiciosPorTipoVehiculoApi data,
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

	public SmparepServiciosPorTipoVehiculoApi getData() {
		return data;
	}

	public void setData(SmparepServiciosPorTipoVehiculoApi data) {
		this.data = data;
	}

	
	

}
