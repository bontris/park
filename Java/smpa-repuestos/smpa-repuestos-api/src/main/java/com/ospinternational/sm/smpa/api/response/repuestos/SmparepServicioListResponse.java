package com.ospinternational.sm.smpa.api.response.repuestos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;

/**
 * Respuesta API con lista de registros ServicioApi
 * @author OSP International
 *
 */
public class SmparepServicioListResponse extends SmBaseResponse {

	
	private List<SmparepServicioApi> data;
	
	
	public SmparepServicioListResponse(
			@JsonProperty("data") List<SmparepServicioApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmparepServicioApi> getData() {
		return data;
	}


	public void setData(List<SmparepServicioApi> data) {
		this.data = data;
	}
	
	

}
