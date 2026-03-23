package com.ospinternational.sm.smpa.api.response.seguridad;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;

/**
 * Respuesta API con lista de registros UsuarioApi
 * @author OSP International
 *
 */
public class SmpasegUsuarioListResponse extends SmBaseResponse {

	
	private List<SmpasegUsuarioApi> data;
	
	
	public SmpasegUsuarioListResponse(
			@JsonProperty("data") List<SmpasegUsuarioApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpasegUsuarioApi> getData() {
		return data;
	}


	public void setData(List<SmpasegUsuarioApi> data) {
		this.data = data;
	}
	
	

}
