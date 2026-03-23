package com.ospinternational.sm.smpa.api.response.entidades;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;

/**
 * Respuesta API con lista de registros EntidadApi
 * @author OSP International
 *
 */
public class SmpaentEntidadListResponse extends SmBaseResponse {

	
	private List<SmpaentEntidadApi> data;
	
	
	public SmpaentEntidadListResponse(
			@JsonProperty("data") List<SmpaentEntidadApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaentEntidadApi> getData() {
		return data;
	}


	public void setData(List<SmpaentEntidadApi> data) {
		this.data = data;
	}
	
	

}
