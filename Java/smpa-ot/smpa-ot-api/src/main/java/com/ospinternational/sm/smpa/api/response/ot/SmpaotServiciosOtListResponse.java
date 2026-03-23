package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;

/**
 * Respuesta API con lista de registros ServiciosOtApi
 * @author OSP International
 *
 */
public class SmpaotServiciosOtListResponse extends SmBaseResponse {

	
	private List<SmpaotServiciosOtApi> data;
	
	
	public SmpaotServiciosOtListResponse(
			@JsonProperty("data") List<SmpaotServiciosOtApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaotServiciosOtApi> getData() {
		return data;
	}


	public void setData(List<SmpaotServiciosOtApi> data) {
		this.data = data;
	}
	
	

}
