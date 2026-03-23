package com.ospinternational.sm.smpa.api.response.media;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;

/**
 * Respuesta API con lista de registros ArchivoApi
 * @author OSP International
 *
 */
public class SmpamedArchivoListResponse extends SmBaseResponse {

	
	private List<SmpamedArchivoApi> data;
	
	
	public SmpamedArchivoListResponse(
			@JsonProperty("data") List<SmpamedArchivoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpamedArchivoApi> getData() {
		return data;
	}


	public void setData(List<SmpamedArchivoApi> data) {
		this.data = data;
	}
	
	

}
