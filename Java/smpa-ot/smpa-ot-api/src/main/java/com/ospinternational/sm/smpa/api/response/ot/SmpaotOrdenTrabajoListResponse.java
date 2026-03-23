package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;

/**
 * Respuesta API con lista de registros OrdenTrabajoApi
 * @author OSP International
 *
 */
public class SmpaotOrdenTrabajoListResponse extends SmBaseResponse {

	
	private List<SmpaotOrdenTrabajoApi> data;
	
	
	public SmpaotOrdenTrabajoListResponse(
			@JsonProperty("data") List<SmpaotOrdenTrabajoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaotOrdenTrabajoApi> getData() {
		return data;
	}


	public void setData(List<SmpaotOrdenTrabajoApi> data) {
		this.data = data;
	}
	
	

}
