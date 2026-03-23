package com.ospinternational.sm.smpa.api.response.seguridad;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.PermisoDto;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################
//CONTENIDO DE USUARIO NO SOPORTADO. SOLO OPERA ENABLE/DISABLE
//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Respuesta de peticion API con un registro PermisoDto
 * @author OSP International
 *
 */
public class PermisoDtoListResponse extends SmBaseResponse {
	
	/**  dato  */
	private List<PermisoDto> data;
	
	/*
	 * ********************************************************************************************
	 * Constructores
	 * ********************************************************************************************
	 */	

	/**
	 * Constructor {@link PermisoDtoListResponse}
	 * @param data {@link PermisoDtoListResponse#data}
	 * @param response {@link SmBaseResponse#response}
	 * @param errorCode {@link SmBaseResponse#errorCode}
	 * @param errorDescription {@link SmBaseResponse#errorDescription}
	 * @param apiTraceId {@link SmBaseResponse#apiTraceId}
	 */
	@JsonCreator
	public PermisoDtoListResponse(
			@JsonProperty("data") List<PermisoDto> data,
			@JsonProperty("response") String response, 
			@JsonProperty("errorCode") String errorCode, 
			@JsonProperty("errorDescription") String errorDescription,			
			@JsonProperty("apiTraceId")String apiTraceId
			) {
		super(response, errorCode, errorDescription, apiTraceId);
		this.data = data;
	}
	
	/*
	 * ********************************************************************************************
	 * 
	 * ********************************************************************************************
	 */		

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("PermisoDtoListResponse [")
				.append("data=").append(data)
				.append(super.toString())
				.append("]");
		return builder.toString();
	}


	
	/*
	 * ********************************************************************************************
	 * Setter & Getter
	 * ********************************************************************************************
	 */		

	public List<PermisoDto> getData() {
		return data;
	}

	public void setData(List<PermisoDto> data) {
		this.data = data;
	}

	
	

}
