package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;

/**
 * Respuesta API con lista de registros RepuestosOtApi
 * @author OSP International
 *
 */
public class SmpaotRepuestosOtListResponse extends SmBaseResponse {

	
	private List<SmpaotRepuestosOtApi> data;
	
	
	public SmpaotRepuestosOtListResponse(
			@JsonProperty("data") List<SmpaotRepuestosOtApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaotRepuestosOtApi> getData() {
		return data;
	}


	public void setData(List<SmpaotRepuestosOtApi> data) {
		this.data = data;
	}
	
	

}
