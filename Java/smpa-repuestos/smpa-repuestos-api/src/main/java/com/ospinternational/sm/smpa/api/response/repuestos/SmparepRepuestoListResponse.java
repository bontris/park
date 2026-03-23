package com.ospinternational.sm.smpa.api.response.repuestos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;

/**
 * Respuesta API con lista de registros RepuestoApi
 * @author OSP International
 *
 */
public class SmparepRepuestoListResponse extends SmBaseResponse {

	
	private List<SmparepRepuestoApi> data;
	
	
	public SmparepRepuestoListResponse(
			@JsonProperty("data") List<SmparepRepuestoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmparepRepuestoApi> getData() {
		return data;
	}


	public void setData(List<SmparepRepuestoApi> data) {
		this.data = data;
	}
	
	

}
