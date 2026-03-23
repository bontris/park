package com.ospinternational.sm.smpa.api.response.repuestos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;

/**
 * Respuesta API con lista de registros RepuestosPorTipoVehiculoApi
 * @author OSP International
 *
 */
public class SmparepRepuestosPorTipoVehiculoListResponse extends SmBaseResponse {

	
	private List<SmparepRepuestosPorTipoVehiculoApi> data;
	
	
	public SmparepRepuestosPorTipoVehiculoListResponse(
			@JsonProperty("data") List<SmparepRepuestosPorTipoVehiculoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmparepRepuestosPorTipoVehiculoApi> getData() {
		return data;
	}


	public void setData(List<SmparepRepuestosPorTipoVehiculoApi> data) {
		this.data = data;
	}
	
	

}
