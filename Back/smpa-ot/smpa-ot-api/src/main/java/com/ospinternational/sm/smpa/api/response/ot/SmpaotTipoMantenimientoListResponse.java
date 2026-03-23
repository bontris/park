package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTipoMantenimientoApi;

/**
 * Respuesta API con lista de registros TipoMantenimientoApi
 * @author OSP International
 *
 */
public class SmpaotTipoMantenimientoListResponse extends SmBaseResponse {

	
	private List<SmpaotTipoMantenimientoApi> data;
	
	
	public SmpaotTipoMantenimientoListResponse(
			@JsonProperty("data") List<SmpaotTipoMantenimientoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaotTipoMantenimientoApi> getData() {
		return data;
	}


	public void setData(List<SmpaotTipoMantenimientoApi> data) {
		this.data = data;
	}
	
	

}
