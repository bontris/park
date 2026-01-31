package com.ospinternational.sm.smpa.api.response.seguridad;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoRolApi;

/**
 * Respuesta API con lista de registros PermisoRolApi
 * @author OSP International
 *
 */
public class SmpasegPermisoRolListResponse extends SmBaseResponse {

	
	private List<SmpasegPermisoRolApi> data;
	
	
	public SmpasegPermisoRolListResponse(
			@JsonProperty("data") List<SmpasegPermisoRolApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpasegPermisoRolApi> getData() {
		return data;
	}


	public void setData(List<SmpasegPermisoRolApi> data) {
		this.data = data;
	}
	
	

}
