package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;

/**
 * Respuesta API con lista de registros EntidadApi
 * @author OSP International
 *
 */
public class SmpaotEntidadListResponse extends SmBaseResponse {

	
	private List<SmpaotEntidadApi> data;
	
	
	public SmpaotEntidadListResponse(
			@JsonProperty("data") List<SmpaotEntidadApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaotEntidadApi> getData() {
		return data;
	}


	public void setData(List<SmpaotEntidadApi> data) {
		this.data = data;
	}
	
	

}
