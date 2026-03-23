package com.ospinternational.sm.smpa.api.response.repuestos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepCategoriaTallerApi;

/**
 * Respuesta API con lista de registros CategoriaTallerApi
 * @author OSP International
 *
 */
public class SmparepCategoriaTallerListResponse extends SmBaseResponse {

	
	private List<SmparepCategoriaTallerApi> data;
	
	
	public SmparepCategoriaTallerListResponse(
			@JsonProperty("data") List<SmparepCategoriaTallerApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmparepCategoriaTallerApi> getData() {
		return data;
	}


	public void setData(List<SmparepCategoriaTallerApi> data) {
		this.data = data;
	}
	
	

}
