package com.ospinternational.sm.smpa.api.response.reportes;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;

/**
 * Respuesta API con lista de registros SuscripcionTemaApi
 * @author OSP International
 *
 */
public class SmpadataSuscripcionTemaListResponse extends SmBaseResponse {

	
	private List<SmpadataSuscripcionTemaApi> data;
	
	
	public SmpadataSuscripcionTemaListResponse(
			@JsonProperty("data") List<SmpadataSuscripcionTemaApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpadataSuscripcionTemaApi> getData() {
		return data;
	}


	public void setData(List<SmpadataSuscripcionTemaApi> data) {
		this.data = data;
	}
	
	

}
