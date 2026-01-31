package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;

/**
 * Respuesta API con lista de registros FormularioIngresoApi
 * @author OSP International
 *
 */
public class SmpaotFormularioIngresoListResponse extends SmBaseResponse {

	
	private List<SmpaotFormularioIngresoApi> data;
	
	
	public SmpaotFormularioIngresoListResponse(
			@JsonProperty("data") List<SmpaotFormularioIngresoApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpaotFormularioIngresoApi> getData() {
		return data;
	}


	public void setData(List<SmpaotFormularioIngresoApi> data) {
		this.data = data;
	}
	
	

}
