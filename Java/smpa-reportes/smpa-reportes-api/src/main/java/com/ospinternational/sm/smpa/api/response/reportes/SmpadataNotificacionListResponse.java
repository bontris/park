package com.ospinternational.sm.smpa.api.response.reportes;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;

/**
 * Respuesta API con lista de registros NotificacionApi
 * @author OSP International
 *
 */
public class SmpadataNotificacionListResponse extends SmBaseResponse {

	
	private List<SmpadataNotificacionApi> data;
	
	
	public SmpadataNotificacionListResponse(
			@JsonProperty("data") List<SmpadataNotificacionApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpadataNotificacionApi> getData() {
		return data;
	}


	public void setData(List<SmpadataNotificacionApi> data) {
		this.data = data;
	}
	
	

}
