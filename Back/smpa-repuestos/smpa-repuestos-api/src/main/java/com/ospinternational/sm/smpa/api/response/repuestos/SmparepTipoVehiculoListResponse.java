package com.ospinternational.sm.smpa.api.response.repuestos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;

/**
 * Respuesta API con lista de registros TipoVehiculoApi
 * @author OSP International
 *
 */
public class SmparepTipoVehiculoListResponse extends SmBaseResponse {

	
	private List<SmparepTipoVehiculoApi> data;
	
	
	public SmparepTipoVehiculoListResponse(
			@JsonProperty("data") List<SmparepTipoVehiculoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmparepTipoVehiculoApi> getData() {
		return data;
	}


	public void setData(List<SmparepTipoVehiculoApi> data) {
		this.data = data;
	}
	
	

}
