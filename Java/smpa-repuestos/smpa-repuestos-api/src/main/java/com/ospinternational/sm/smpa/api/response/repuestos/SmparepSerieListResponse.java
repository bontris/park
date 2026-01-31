package com.ospinternational.sm.smpa.api.response.repuestos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;

/**
 * Respuesta API con lista de registros SerieApi
 * @author OSP International
 *
 */
public class SmparepSerieListResponse extends SmBaseResponse {

	
	private List<SmparepSerieApi> data;
	
	
	public SmparepSerieListResponse(
			@JsonProperty("data") List<SmparepSerieApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmparepSerieApi> getData() {
		return data;
	}


	public void setData(List<SmparepSerieApi> data) {
		this.data = data;
	}
	
	

}
