package com.ospinternational.sm.smpa.api.response.seguridad;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoApi;

/**
 * Respuesta API con lista de registros PermisoApi
 * @author OSP International
 *
 */
public class SmpasegPermisoListResponse extends SmBaseResponse {

	
	private List<SmpasegPermisoApi> data;
	
	
	public SmpasegPermisoListResponse(
			@JsonProperty("data") List<SmpasegPermisoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpasegPermisoApi> getData() {
		return data;
	}


	public void setData(List<SmpasegPermisoApi> data) {
		this.data = data;
	}
	
	

}
