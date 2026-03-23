package com.ospinternational.sm.smpa.api.response.reportes;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataReportesApi;

/**
 * Respuesta API con lista de registros ReportesApi
 * @author OSP International
 *
 */
public class SmpadataReportesListResponse extends SmBaseResponse {

	
	private List<SmpadataReportesApi> data;
	
	
	public SmpadataReportesListResponse(
			@JsonProperty("data") List<SmpadataReportesApi> list, 
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId")String apiTraceId	
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}
	
	


	public List<SmpadataReportesApi> getData() {
		return data;
	}


	public void setData(List<SmpadataReportesApi> data) {
		this.data = data;
	}
	
	

}
