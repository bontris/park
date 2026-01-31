package com.ospinternational.sm.smpa.api.response.seguridad;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegDominioApi;

/**
 * Respuesta API con lista de registros DominioApi
 * @author OSP International
 *
 */
public class SmpasegDominioListResponse extends SmBaseResponse {

	
	private List<SmpasegDominioApi> data;
	
	
	public SmpasegDominioListResponse(
			@JsonProperty("data") List<SmpasegDominioApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpasegDominioApi> getData() {
		return data;
	}


	public void setData(List<SmpasegDominioApi> data) {
		this.data = data;
	}
	
	

}
