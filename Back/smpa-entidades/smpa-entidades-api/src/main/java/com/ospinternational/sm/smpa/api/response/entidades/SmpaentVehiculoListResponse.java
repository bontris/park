package com.ospinternational.sm.smpa.api.response.entidades;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;

/**
 * Respuesta API con lista de registros VehiculoApi
 * @author OSP International
 *
 */
public class SmpaentVehiculoListResponse extends SmBaseResponse {

	
	private List<SmpaentVehiculoApi> data;
	
	
	public SmpaentVehiculoListResponse(
			@JsonProperty("data") List<SmpaentVehiculoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaentVehiculoApi> getData() {
		return data;
	}


	public void setData(List<SmpaentVehiculoApi> data) {
		this.data = data;
	}
	
	

}
