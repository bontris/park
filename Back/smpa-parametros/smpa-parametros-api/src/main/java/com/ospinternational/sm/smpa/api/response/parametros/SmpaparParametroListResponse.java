package com.ospinternational.sm.smpa.api.response.parametros;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;

/**
 * Respuesta API con lista de registros ParametroApi
 * @author OSP International
 *
 */
public class SmpaparParametroListResponse extends SmBaseResponse {

	
	private List<SmpaparParametroApi> data;
	
	
	public SmpaparParametroListResponse(
			@JsonProperty("data") List<SmpaparParametroApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaparParametroApi> getData() {
		return data;
	}


	public void setData(List<SmpaparParametroApi> data) {
		this.data = data;
	}
	
	

}
