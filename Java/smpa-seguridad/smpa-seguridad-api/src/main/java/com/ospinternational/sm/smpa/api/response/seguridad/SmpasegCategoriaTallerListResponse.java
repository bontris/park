package com.ospinternational.sm.smpa.api.response.seguridad;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegCategoriaTallerApi;

/**
 * Respuesta API con lista de registros CategoriaTallerApi
 * @author OSP International
 *
 */
public class SmpasegCategoriaTallerListResponse extends SmBaseResponse {

	
	private List<SmpasegCategoriaTallerApi> data;
	
	
	public SmpasegCategoriaTallerListResponse(
			@JsonProperty("data") List<SmpasegCategoriaTallerApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpasegCategoriaTallerApi> getData() {
		return data;
	}


	public void setData(List<SmpasegCategoriaTallerApi> data) {
		this.data = data;
	}
	
	

}
