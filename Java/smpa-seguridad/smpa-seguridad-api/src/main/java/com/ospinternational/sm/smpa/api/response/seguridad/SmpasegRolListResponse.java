package com.ospinternational.sm.smpa.api.response.seguridad;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegRolApi;

/**
 * Respuesta API con lista de registros RolApi
 * @author OSP International
 *
 */
public class SmpasegRolListResponse extends SmBaseResponse {

	
	private List<SmpasegRolApi> data;
	
	
	public SmpasegRolListResponse(
			@JsonProperty("data") List<SmpasegRolApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpasegRolApi> getData() {
		return data;
	}


	public void setData(List<SmpasegRolApi> data) {
		this.data = data;
	}
	
	

}
