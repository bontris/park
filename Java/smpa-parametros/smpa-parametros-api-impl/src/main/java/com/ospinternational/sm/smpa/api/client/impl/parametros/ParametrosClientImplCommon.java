package com.ospinternational.sm.smpa.api.client.impl.parametros;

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
import java.time.LocalDateTime;
import java.net.URI;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparParametroResponse;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparParametroListResponse;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparFestivosResponse;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparFestivosListResponse;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.parametros.CalcularAnsParameter;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparFestivosApi;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.LocalDateTimeResponse;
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
public class ParametrosClientImplCommon {

	/** SLF4j */
	private static final Logger logger = LoggerFactory.getLogger(ParametrosClientImplCommon.class);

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

	private static final String URI_REQUEST_FIND_PARAMETRO = "findParametro";
	private static final String URI_REQUEST_COUNT_PARAMETRO = "countParametro";
	private static final String URI_REQUEST_FIND_ENTRIES_PARAMETRO = "findEntriesParametro";		
	private static final String URI_REQUEST_SAVE_PARAMETRO = "saveParametro";
	private static final String URI_REQUEST_DELETE_PARAMETRO = "deleteParametro";
	
	/* **********************************************************************
	 * Metodos Parametro
	 * ******************************************************************* */

	public static SmpaparParametroApi findParametro(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_PARAMETRO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findParametro:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaparParametroResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaparParametroResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.findParametro");
		ApiValidationUtil.checkError(response.getBody(), "parametros.findParametro");
		
		return (SmpaparParametroApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaparParametroApi> findEntriesParametro(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_PARAMETRO));		
		logger.debug("findEntriesParametro:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaparParametroListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaparParametroListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.findEntriesParametro");
		ApiValidationUtil.checkError(response.getBody(), "parametros.findEntriesParametro");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaparParametroApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countParametro(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_PARAMETRO));		
		logger.debug("countParametro:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.countParametro");
		ApiValidationUtil.checkError(response.getBody(), "parametros.countParametro");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveParametro(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaparParametroApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_PARAMETRO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveParametro:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.saveParametro");
		ApiValidationUtil.checkError(response.getBody(), "parametros.saveParametro");
		
		return response.getBody().getId();	
	}
	
	public static void deleteParametro(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_PARAMETRO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteParametro:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.deleteParametro");
		ApiValidationUtil.checkError(response.getBody(), "parametros.deleteParametro");
	}

	private static final String URI_REQUEST_CREATE_PARAMETRO = "createParametro";
	
	public static Long createParametro(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpaparParametroCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_PARAMETRO));		
		if(logger.isDebugEnabled())logger.debug("createParametro:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.createParametro");
		ApiValidationUtil.checkError(response.getBody(), "parametros.createParametro");
		
		return response.getBody().getId();					
	}
	

	private static final String URI_REQUEST_FIND_FESTIVOS = "findFestivos";
	private static final String URI_REQUEST_COUNT_FESTIVOS = "countFestivos";
	private static final String URI_REQUEST_FIND_ENTRIES_FESTIVOS = "findEntriesFestivos";		
	private static final String URI_REQUEST_SAVE_FESTIVOS = "saveFestivos";
	private static final String URI_REQUEST_DELETE_FESTIVOS = "deleteFestivos";
	
	/* **********************************************************************
	 * Metodos Festivos
	 * ******************************************************************* */

	public static SmpaparFestivosApi findFestivos(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_FESTIVOS));		
		if(logger.isDebugEnabled())logger.debug(String.format("findFestivos:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaparFestivosResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaparFestivosResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.findFestivos");
		ApiValidationUtil.checkError(response.getBody(), "parametros.findFestivos");
		
		return (SmpaparFestivosApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaparFestivosApi> findEntriesFestivos(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_FESTIVOS));		
		logger.debug("findEntriesFestivos:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaparFestivosListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaparFestivosListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.findEntriesFestivos");
		ApiValidationUtil.checkError(response.getBody(), "parametros.findEntriesFestivos");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaparFestivosApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countFestivos(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_FESTIVOS));		
		logger.debug("countFestivos:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.countFestivos");
		ApiValidationUtil.checkError(response.getBody(), "parametros.countFestivos");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveFestivos(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaparFestivosApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_FESTIVOS));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveFestivos:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.saveFestivos");
		ApiValidationUtil.checkError(response.getBody(), "parametros.saveFestivos");
		
		return response.getBody().getId();	
	}
	
	public static void deleteFestivos(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_FESTIVOS));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteFestivos:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.deleteFestivos");
		ApiValidationUtil.checkError(response.getBody(), "parametros.deleteFestivos");
	}

	private static final String URI_REQUEST_GETVALORPARAMETROBYCODIGO = "getValorParametroByCodigo";

	public static String getValorParametroByCodigo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, StringParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETVALORPARAMETROBYCODIGO));		
		if(logger.isDebugEnabled())logger.debug(String.format("getValorParametroByCodigo:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<StringResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, StringResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.getValorParametroByCodigo");
		ApiValidationUtil.checkError(response.getBody(), "parametros.getValorParametroByCodigo");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_CALCULARANS = "calcularAns";

	public static LocalDateTime calcularAns(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CalcularAnsParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CALCULARANS));		
		if(logger.isDebugEnabled())logger.debug(String.format("calcularAns:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<LocalDateTimeResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, LocalDateTimeResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.calcularAns");
		ApiValidationUtil.checkError(response.getBody(), "parametros.calcularAns");
		
		return response.getBody().getData();					
	}
	


}
