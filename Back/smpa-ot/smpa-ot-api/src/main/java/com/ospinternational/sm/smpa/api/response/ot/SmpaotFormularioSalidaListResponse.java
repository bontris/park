package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;

/**
 * Respuesta API con lista de registros FormularioSalidaApi
 * @author OSP International
 *
 */
public class SmpaotFormularioSalidaListResponse extends SmBaseResponse {

	
	private List<SmpaotFormularioSalidaApi> data;
	
	
	public SmpaotFormularioSalidaListResponse(
			@JsonProperty("data") List<SmpaotFormularioSalidaApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaotFormularioSalidaApi> getData() {
		return data;
	}


	public void setData(List<SmpaotFormularioSalidaApi> data) {
		this.data = data;
	}
	
	

}
