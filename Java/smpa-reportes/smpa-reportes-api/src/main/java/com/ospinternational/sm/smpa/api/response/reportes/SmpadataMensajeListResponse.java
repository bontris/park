package com.ospinternational.sm.smpa.api.response.reportes;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;

/**
 * Respuesta API con lista de registros MensajeApi
 * @author OSP International
 *
 */
public class SmpadataMensajeListResponse extends SmBaseResponse {

	
	private List<SmpadataMensajeApi> data;
	
	
	public SmpadataMensajeListResponse(
			@JsonProperty("data") List<SmpadataMensajeApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpadataMensajeApi> getData() {
		return data;
	}


	public void setData(List<SmpadataMensajeApi> data) {
		this.data = data;
	}
	
	

}
