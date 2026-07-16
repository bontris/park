package com.ospinternational.sm.smpa.api.response.ot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotContratoSlaApi;

/**
 * Respuesta de peticion API con un registro ContratoSlaApi
 */
public class SmpaotContratoSlaResponse extends SmBaseResponse {

	private SmpaotContratoSlaApi data;

	@JsonCreator
	public SmpaotContratoSlaResponse(
			@JsonProperty("data") SmpaotContratoSlaApi data,
			@JsonProperty("response") String response,
			@JsonProperty("errorCode") String errorCode,
			@JsonProperty("errorDescription") String errorDescription,
			@JsonProperty("apiTraceId") String apiTraceId
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = data;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("ContratoSlaResponse [")
				.append("data=").append(data)
				.append(super.toString())
				.append("]");
		return builder.toString();
	}

	public SmpaotContratoSlaApi getData() {
		return data;
	}

	public void setData(SmpaotContratoSlaApi data) {
		this.data = data;
	}
}
