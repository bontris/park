package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;

/**
 * Respuesta API con lista de registros TrazabilidadOtApi
 * @author OSP International
 *
 */
public class SmpaotTrazabilidadOtListResponse extends SmBaseResponse {

	
	private List<SmpaotTrazabilidadOtApi> data;
	
	
	public SmpaotTrazabilidadOtListResponse(
			@JsonProperty("data") List<SmpaotTrazabilidadOtApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaotTrazabilidadOtApi> getData() {
		return data;
	}


	public void setData(List<SmpaotTrazabilidadOtApi> data) {
		this.data = data;
	}
	
	

}
