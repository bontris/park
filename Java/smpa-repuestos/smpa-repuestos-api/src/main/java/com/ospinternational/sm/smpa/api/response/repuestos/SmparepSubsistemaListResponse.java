package com.ospinternational.sm.smpa.api.response.repuestos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;

/**
 * Respuesta API con lista de registros SubsistemaApi
 * @author OSP International
 *
 */
public class SmparepSubsistemaListResponse extends SmBaseResponse {

	
	private List<SmparepSubsistemaApi> data;
	
	
	public SmparepSubsistemaListResponse(
			@JsonProperty("data") List<SmparepSubsistemaApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmparepSubsistemaApi> getData() {
		return data;
	}


	public void setData(List<SmparepSubsistemaApi> data) {
		this.data = data;
	}
	
	

}
