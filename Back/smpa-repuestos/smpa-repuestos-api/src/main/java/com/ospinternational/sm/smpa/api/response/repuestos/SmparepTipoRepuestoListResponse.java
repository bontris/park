package com.ospinternational.sm.smpa.api.response.repuestos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;

/**
 * Respuesta API con lista de registros TipoRepuestoApi
 * @author OSP International
 *
 */
public class SmparepTipoRepuestoListResponse extends SmBaseResponse {

	
	private List<SmparepTipoRepuestoApi> data;
	
	
	public SmparepTipoRepuestoListResponse(
			@JsonProperty("data") List<SmparepTipoRepuestoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmparepTipoRepuestoApi> getData() {
		return data;
	}


	public void setData(List<SmparepTipoRepuestoApi> data) {
		this.data = data;
	}
	
	

}
