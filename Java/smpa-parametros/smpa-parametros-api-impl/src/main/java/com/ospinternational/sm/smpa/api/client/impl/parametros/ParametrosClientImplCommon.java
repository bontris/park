package com.ospinternational.sm.smpa.api.client.impl.parametros;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.AsyncRestTemplate;
import org.springframework.web.client.RestTemplate;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import org.springframework.util.MultiValueMap;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.io.IOUtils;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;

import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.response.IntegerResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.response.ValidationFieldResponse;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.util.cipher.Cipher;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparParametroListResponse;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparParametroResponse;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;

import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.response.StringResponse;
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
	private final static Logger logger = LoggerFactory.getLogger(ParametrosClientImplCommon.class);
	private final static boolean isDebug = logger.isDebugEnabled();	
	
	/*
	 * ********************************************************************************************
	 * URL y Constantes
	 * ********************************************************************************************
	 */		
	private final static String HTTPS = "https";
	private final static String HTTP = "http";
	private final static String STRING_FORMAT = "%s://%s:%s/%s%s";
	private final static String STRING_URI = ",URI=";
	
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

	private final static String URI_REQUEST_SAVE_PARAMETRO = "saveParametro";
	private final static String URI_REQUEST_VALIDATEFIELD_PARAMETRO = "validateFieldParametro";
	private final static String URI_REQUEST_DELETE_PARAMETRO = "deleteParametro";
	private final static String URI_REQUEST_FIND_PARAMETRO = "findParametro";
	private final static String URI_REQUEST_COUNT_PARAMETRO = "countParametro";
	private final static String URI_REQUEST_FIND_ENTRIES_PARAMETRO = "findEntriesParametro";	
	private final static String URI_REQUEST_FIND_ALL_PARAMETRO = "findAllParametro";
	
	
	
	/* **********************************************************************
	 * Metodos Parametro
	 * ******************************************************************* */

	public static SmpaparParametroApi findParametro(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_PARAMETRO));		
		if(isDebug) logger.debug("findParametro:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaparParametroResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaparParametroResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.findParametro");
		ApiValidationUtil.checkError(response.getBody(), "parametros.findParametro");
		
		return (SmpaparParametroApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaparParametroApi> findEntriesParametro(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_PARAMETRO));		
		if(isDebug) logger.debug("findEntriesParametro:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaparParametroListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaparParametroListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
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
		if(isDebug) logger.debug("countParametro:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.countParametro");
		ApiValidationUtil.checkError(response.getBody(), "parametros.countParametro");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveParametro(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaparParametroApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_PARAMETRO));		
		if(isDebug) logger.debug("saveParametro:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.saveParametro");
		ApiValidationUtil.checkError(response.getBody(), "parametros.saveParametro");
		
		return response.getBody().getId();	
	}
	
	public static void deleteParametro(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_PARAMETRO));		
		if(isDebug) logger.debug("deleteParametro:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.deleteParametro");
		ApiValidationUtil.checkError(response.getBody(), "parametros.deleteParametro");
	}

	private final static String URI_REQUEST_CREATE_PARAMETRO = "createParametro";
	
	public static Long createParametro(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpaparParametroCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_PARAMETRO));		
		if(isDebug) logger.debug("createParametro:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.createParametro");
		ApiValidationUtil.checkError(response.getBody(), "parametros.createParametro");
		
		return response.getBody().getId();					
	}
	

	private final static String URI_REQUEST_GETVALORPARAMETROBYCODIGO = "getValorParametroByCodigo";

	public static String getValorParametroByCodigo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, StringParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETVALORPARAMETROBYCODIGO));		
		if(isDebug) logger.debug("getValorParametroByCodigo:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<StringResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, StringResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "parametros.getValorParametroByCodigo");
		ApiValidationUtil.checkError(response.getBody(), "parametros.getValorParametroByCodigo");
		
		return response.getBody().getData();					
	}
	


}
