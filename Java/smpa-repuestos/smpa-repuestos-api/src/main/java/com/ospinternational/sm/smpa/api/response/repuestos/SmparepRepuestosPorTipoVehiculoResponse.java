package com.ospinternational.sm.smpa.api.response.repuestos;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;

/**
 * Respuesta de peticion API con un registro RepuestosPorTipoVehiculoApi
 * @author OSP International
 *
 */
public class SmparepRepuestosPorTipoVehiculoResponse extends SmBaseResponse {
	
	/**  id del registro  */
	private SmparepRepuestosPorTipoVehiculoApi data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link SmparepRepuestosPorTipoVehiculoResponse}
	 * @param data {@link SmparepRepuestosPorTipoVehiculoResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public SmparepRepuestosPorTipoVehiculoResponse(
			@JsonProperty("data") SmparepRepuestosPorTipoVehiculoApi data,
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

	public SmparepRepuestosPorTipoVehiculoApi getData() {
		return data;
	}

	public void setData(SmparepRepuestosPorTipoVehiculoApi data) {
		this.data = data;
	}

	
	

}
