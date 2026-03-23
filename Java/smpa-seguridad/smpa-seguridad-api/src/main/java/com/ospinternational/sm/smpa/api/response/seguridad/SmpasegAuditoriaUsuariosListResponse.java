package com.ospinternational.sm.smpa.api.response.seguridad;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegAuditoriaUsuariosApi;

/**
 * Respuesta API con lista de registros AuditoriaUsuariosApi
 * @author OSP International
 *
 */
public class SmpasegAuditoriaUsuariosListResponse extends SmBaseResponse {

	
	private List<SmpasegAuditoriaUsuariosApi> data;
	
	
	public SmpasegAuditoriaUsuariosListResponse(
			@JsonProperty("data") List<SmpasegAuditoriaUsuariosApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpasegAuditoriaUsuariosApi> getData() {
		return data;
	}


	public void setData(List<SmpasegAuditoriaUsuariosApi> data) {
		this.data = data;
	}
	
	

}
