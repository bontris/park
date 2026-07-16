package com.ospinternational.sm.smpa.api.response.ot;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotContratoSlaApi;

/**
 * Respuesta API con lista de registros ContratoSlaApi
 */
public class SmpaotContratoSlaListResponse extends SmBaseResponse {

	private List<SmpaotContratoSlaApi> data;

	public SmpaotContratoSlaListResponse(
			@JsonProperty("data") List<SmpaotContratoSlaApi> list,
			@JsonProperty("response") String response,
			@JsonProperty("errorCode") String errorCode,
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId") String apiTraceId
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = list;
	}

	public List<SmpaotContratoSlaApi> getData() {
		return data;
	}

	public void setData(List<SmpaotContratoSlaApi> data) {
		this.data = data;
	}
}
