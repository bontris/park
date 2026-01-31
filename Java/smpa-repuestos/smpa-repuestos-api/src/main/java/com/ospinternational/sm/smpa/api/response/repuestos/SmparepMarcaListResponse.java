package com.ospinternational.sm.smpa.api.response.repuestos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;

/**
 * Respuesta API con lista de registros MarcaApi
 * @author OSP International
 *
 */
public class SmparepMarcaListResponse extends SmBaseResponse {

	
	private List<SmparepMarcaApi> data;
	
	
	public SmparepMarcaListResponse(
			@JsonProperty("data") List<SmparepMarcaApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmparepMarcaApi> getData() {
		return data;
	}


	public void setData(List<SmparepMarcaApi> data) {
		this.data = data;
	}
	
	

}
