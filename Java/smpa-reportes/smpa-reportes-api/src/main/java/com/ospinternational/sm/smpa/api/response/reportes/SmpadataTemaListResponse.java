package com.ospinternational.sm.smpa.api.response.reportes;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;

/**
 * Respuesta API con lista de registros TemaApi
 * @author OSP International
 *
 */
public class SmpadataTemaListResponse extends SmBaseResponse {

	
	private List<SmpadataTemaApi> data;
	
	
	public SmpadataTemaListResponse(
			@JsonProperty("data") List<SmpadataTemaApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpadataTemaApi> getData() {
		return data;
	}


	public void setData(List<SmpadataTemaApi> data) {
		this.data = data;
	}
	
	

}
