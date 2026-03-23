package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;

/**
 * Respuesta API con lista de registros PresupuestoApi
 * @author OSP International
 *
 */
public class SmpaotPresupuestoListResponse extends SmBaseResponse {

	
	private List<SmpaotPresupuestoApi> data;
	
	
	public SmpaotPresupuestoListResponse(
			@JsonProperty("data") List<SmpaotPresupuestoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaotPresupuestoApi> getData() {
		return data;
	}


	public void setData(List<SmpaotPresupuestoApi> data) {
		this.data = data;
	}
	
	

}
