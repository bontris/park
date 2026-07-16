package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotContratoApi;

/**
 * Respuesta API con lista de registros ContratoApi
 * @author OSP International
 *
 */
public class SmpaotContratoListResponse extends SmBaseResponse {

	
	private List<SmpaotContratoApi> data;
	
	
	public SmpaotContratoListResponse(
			@JsonProperty("data") List<SmpaotContratoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaotContratoApi> getData() {
		return data;
	}


	public void setData(List<SmpaotContratoApi> data) {
		this.data = data;
	}
	
	

}
