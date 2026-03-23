package com.ospinternational.sm.smpa.api.response.seguridad;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegOrganizacionApi;

/**
 * Respuesta API con lista de registros OrganizacionApi
 * @author OSP International
 *
 */
public class SmpasegOrganizacionListResponse extends SmBaseResponse {

	
	private List<SmpasegOrganizacionApi> data;
	
	
	public SmpasegOrganizacionListResponse(
			@JsonProperty("data") List<SmpasegOrganizacionApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpasegOrganizacionApi> getData() {
		return data;
	}


	public void setData(List<SmpasegOrganizacionApi> data) {
		this.data = data;
	}
	
	

}
