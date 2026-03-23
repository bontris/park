package com.ospinternational.sm.smpa.api.client.impl.entidades;

import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.apache.commons.codec.binary.Base64;
import java.util.List;
import java.util.ArrayList;
import java.net.URI;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoListResponse;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentEntidadResponse;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentEntidadListResponse;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.data.ApiHeader;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase con codigo comun del API utilizando consultas REST 
 * @author OSP International
 *
 */
public class EntidadesClientImplCommon {

	/** SLF4j */
	private static final Logger logger = LoggerFactory.getLogger(EntidadesClientImplCommon.class);

	/*
	 * ********************************************************************************************
	 * URL y Constantes
	 * ********************************************************************************************
	 */		
	private static final String HTTPS = "https";
	private static final String HTTP = "http";
	private static final String STRING_FORMAT = "%s://%s:%s/%s%s";
	private static final String STRING_URI = ",URI=";
	
	/*
	 * ********************************************************************************************
	 * Metodos utilitarios
	 * ********************************************************************************************
	 */	
	
	/**
	 * Configura los header HTTP de la peticion REST. Le agrega seguridad y el tenantId
	 * @param userName
	 * @param passwordEncripted
	 * @param parameter
	 * @return
	 */
	private static HttpHeaders getHttpHeader(String userName, String password,SmBaseParameter parameter){
		String plainCreds = userName+":"+password;
		byte[] plainCredsBytes = plainCreds.getBytes();
		byte[] base64CredsBytes = Base64.encodeBase64(plainCredsBytes);
		String base64Creds = new String(base64CredsBytes);
		
		HttpHeaders headers = new HttpHeaders();
		headers.add("Authorization", "Basic " + base64Creds);
		ApiHeader apiHeader = parameter.getHeader();
		if(apiHeader != null){
			headers.add("tenantId",apiHeader.getTenantId());
		}
		
		return headers;
	}	
	
	
	/*
	 * ********************************************************************************************
	 * 
	 * ********************************************************************************************
	 */	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	private static final String URI_REQUEST_FIND_ENTIDAD = "findEntidad";
	private static final String URI_REQUEST_COUNT_ENTIDAD = "countEntidad";
	private static final String URI_REQUEST_FIND_ENTRIES_ENTIDAD = "findEntriesEntidad";		
	private static final String URI_REQUEST_SAVE_ENTIDAD = "saveEntidad";
	private static final String URI_REQUEST_DELETE_ENTIDAD = "deleteEntidad";
	
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */

	public static SmpaentEntidadApi findEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTIDAD));		
		if(logger.isDebugEnabled())logger.debug(String.format("findEntidad:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaentEntidadResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaentEntidadResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.findEntidad");
		ApiValidationUtil.checkError(response.getBody(), "entidades.findEntidad");
		
		return (SmpaentEntidadApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaentEntidadApi> findEntriesEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_ENTIDAD));		
		logger.debug("findEntriesEntidad:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaentEntidadListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaentEntidadListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.findEntriesEntidad");
		ApiValidationUtil.checkError(response.getBody(), "entidades.findEntriesEntidad");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaentEntidadApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_ENTIDAD));		
		logger.debug("countEntidad:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.countEntidad");
		ApiValidationUtil.checkError(response.getBody(), "entidades.countEntidad");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaentEntidadApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_ENTIDAD));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveEntidad:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.saveEntidad");
		ApiValidationUtil.checkError(response.getBody(), "entidades.saveEntidad");
		
		return response.getBody().getId();	
	}
	
	public static void deleteEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_ENTIDAD));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteEntidad:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.deleteEntidad");
		ApiValidationUtil.checkError(response.getBody(), "entidades.deleteEntidad");
	}

	private static final String URI_REQUEST_CREATE_ENTIDAD = "createEntidad";
	
	public static Long createEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpaentEntidadCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_ENTIDAD));		
		if(logger.isDebugEnabled())logger.debug("createEntidad:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.createEntidad");
		ApiValidationUtil.checkError(response.getBody(), "entidades.createEntidad");
		
		return response.getBody().getId();					
	}
	

	private static final String URI_REQUEST_FIND_VEHICULO = "findVehiculo";
	private static final String URI_REQUEST_COUNT_VEHICULO = "countVehiculo";
	private static final String URI_REQUEST_FIND_ENTRIES_VEHICULO = "findEntriesVehiculo";		
	private static final String URI_REQUEST_SAVE_VEHICULO = "saveVehiculo";
	private static final String URI_REQUEST_DELETE_VEHICULO = "deleteVehiculo";
	
	/* **********************************************************************
	 * Metodos Vehiculo
	 * ******************************************************************* */

	public static SmpaentVehiculoApi findVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaentVehiculoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaentVehiculoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.findVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "entidades.findVehiculo");
		
		return (SmpaentVehiculoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaentVehiculoApi> findEntriesVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_VEHICULO));		
		logger.debug("findEntriesVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaentVehiculoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaentVehiculoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.findEntriesVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "entidades.findEntriesVehiculo");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaentVehiculoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_VEHICULO));		
		logger.debug("countVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.countVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "entidades.countVehiculo");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaentVehiculoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.saveVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "entidades.saveVehiculo");
		
		return response.getBody().getId();	
	}
	
	public static void deleteVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.deleteVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "entidades.deleteVehiculo");
	}

	private static final String URI_REQUEST_GETVEHICULOPORPLACA = "getVehiculoPorPlaca";

	public static SmpaentVehiculoApi getVehiculoPorPlaca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, StringParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETVEHICULOPORPLACA));		
		if(logger.isDebugEnabled())logger.debug(String.format("getVehiculoPorPlaca:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaentVehiculoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaentVehiculoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "entidades.getVehiculoPorPlaca");
		ApiValidationUtil.checkError(response.getBody(), "entidades.getVehiculoPorPlaca");
		
		return response.getBody().getData();					
	}
	


}
