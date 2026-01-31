package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;

/**
 * Respuesta API con lista de registros TallerApi
 * @author OSP International
 *
 */
public class SmpaotTallerListResponse extends SmBaseResponse {

	
	private List<SmpaotTallerApi> data;
	
	
	public SmpaotTallerListResponse(
			@JsonProperty("data") List<SmpaotTallerApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaotTallerApi> getData() {
		return data;
	}


	public void setData(List<SmpaotTallerApi> data) {
		this.data = data;
	}
	
	

}
