package com.ospinternational.sm.smpa.api.response.repuestos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;

/**
 * Respuesta API con lista de registros SistemaApi
 * @author OSP International
 *
 */
public class SmparepSistemaListResponse extends SmBaseResponse {

	
	private List<SmparepSistemaApi> data;
	
	
	public SmparepSistemaListResponse(
			@JsonProperty("data") List<SmparepSistemaApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmparepSistemaApi> getData() {
		return data;
	}


	public void setData(List<SmparepSistemaApi> data) {
		this.data = data;
	}
	
	

}
