package com.ospinternational.sm.smpa.api.response.parametros;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparFestivosApi;

/**
 * Respuesta API con lista de registros FestivosApi
 * @author OSP International
 *
 */
public class SmpaparFestivosListResponse extends SmBaseResponse {

	
	private List<SmpaparFestivosApi> data;
	
	
	public SmpaparFestivosListResponse(
			@JsonProperty("data") List<SmpaparFestivosApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaparFestivosApi> getData() {
		return data;
	}


	public void setData(List<SmpaparFestivosApi> data) {
		this.data = data;
	}
	
	

}
