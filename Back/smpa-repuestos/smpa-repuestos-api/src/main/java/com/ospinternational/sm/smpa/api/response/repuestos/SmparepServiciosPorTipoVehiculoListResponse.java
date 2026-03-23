package com.ospinternational.sm.smpa.api.response.repuestos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;

/**
 * Respuesta API con lista de registros ServiciosPorTipoVehiculoApi
 * @author OSP International
 *
 */
public class SmparepServiciosPorTipoVehiculoListResponse extends SmBaseResponse {

	
	private List<SmparepServiciosPorTipoVehiculoApi> data;
	
	
	public SmparepServiciosPorTipoVehiculoListResponse(
			@JsonProperty("data") List<SmparepServiciosPorTipoVehiculoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmparepServiciosPorTipoVehiculoApi> getData() {
		return data;
	}


	public void setData(List<SmparepServiciosPorTipoVehiculoApi> data) {
		this.data = data;
	}
	
	

}
