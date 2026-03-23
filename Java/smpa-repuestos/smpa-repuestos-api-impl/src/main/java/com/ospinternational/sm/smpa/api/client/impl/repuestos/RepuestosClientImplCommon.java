package com.ospinternational.sm.smpa.api.client.impl.repuestos;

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
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase con codigo comun del API utilizando consultas REST 
 * @author OSP International
 *
 */
public class RepuestosClientImplCommon {

	/** SLF4j */
	private final static Logger logger = LoggerFactory.getLogger(RepuestosClientImplCommon.class);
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

	private final static String URI_REQUEST_SAVE_SISTEMA = "saveSistema";
	private final static String URI_REQUEST_VALIDATEFIELD_SISTEMA = "validateFieldSistema";
	private final static String URI_REQUEST_DELETE_SISTEMA = "deleteSistema";
	private final static String URI_REQUEST_FIND_SISTEMA = "findSistema";
	private final static String URI_REQUEST_COUNT_SISTEMA = "countSistema";
	private final static String URI_REQUEST_FIND_ENTRIES_SISTEMA = "findEntriesSistema";	
	private final static String URI_REQUEST_FIND_ALL_SISTEMA = "findAllSistema";
	
	
	
	/* **********************************************************************
	 * Metodos Sistema
	 * ******************************************************************* */

	public static SmparepSistemaApi findSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SISTEMA));		
		if(isDebug) logger.debug("findSistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSistemaResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSistemaResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findSistema");
		
		return (SmparepSistemaApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepSistemaApi> findEntriesSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SISTEMA));		
		if(isDebug) logger.debug("findEntriesSistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSistemaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSistemaListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findEntriesSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findEntriesSistema");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepSistemaApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_SISTEMA));		
		if(isDebug) logger.debug("countSistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countSistema");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepSistemaApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SISTEMA));		
		if(isDebug) logger.debug("saveSistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveSistema");
		
		return response.getBody().getId();	
	}
	
	public static void deleteSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SISTEMA));		
		if(isDebug) logger.debug("deleteSistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteSistema");
	}
	
	public static List<SmparepSistemaApi> findAllSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_SISTEMA));		
		if(isDebug) logger.debug("findAllSistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSistemaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSistemaListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findAllSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findAllSistema");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepSistemaApi>();
		}
		
		return response.getBody().getData();					
	}

	private final static String URI_REQUEST_SAVE_SUBSISTEMA = "saveSubsistema";
	private final static String URI_REQUEST_VALIDATEFIELD_SUBSISTEMA = "validateFieldSubsistema";
	private final static String URI_REQUEST_DELETE_SUBSISTEMA = "deleteSubsistema";
	private final static String URI_REQUEST_FIND_SUBSISTEMA = "findSubsistema";
	private final static String URI_REQUEST_COUNT_SUBSISTEMA = "countSubsistema";
	private final static String URI_REQUEST_FIND_ENTRIES_SUBSISTEMA = "findEntriesSubsistema";	
	private final static String URI_REQUEST_FIND_ALL_SUBSISTEMA = "findAllSubsistema";
	
	
	
	/* **********************************************************************
	 * Metodos Subsistema
	 * ******************************************************************* */

	public static SmparepSubsistemaApi findSubsistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SUBSISTEMA));		
		if(isDebug) logger.debug("findSubsistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSubsistemaResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSubsistemaResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findSubsistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findSubsistema");
		
		return (SmparepSubsistemaApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepSubsistemaApi> findEntriesSubsistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SUBSISTEMA));		
		if(isDebug) logger.debug("findEntriesSubsistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSubsistemaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSubsistemaListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findEntriesSubsistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findEntriesSubsistema");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepSubsistemaApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countSubsistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_SUBSISTEMA));		
		if(isDebug) logger.debug("countSubsistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countSubsistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countSubsistema");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveSubsistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepSubsistemaApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SUBSISTEMA));		
		if(isDebug) logger.debug("saveSubsistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveSubsistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveSubsistema");
		
		return response.getBody().getId();	
	}
	
	public static void deleteSubsistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SUBSISTEMA));		
		if(isDebug) logger.debug("deleteSubsistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteSubsistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteSubsistema");
	}

	private final static String URI_REQUEST_SAVE_TIPO_REPUESTO = "saveTipoRepuesto";
	private final static String URI_REQUEST_VALIDATEFIELD_TIPO_REPUESTO = "validateFieldTipoRepuesto";
	private final static String URI_REQUEST_DELETE_TIPO_REPUESTO = "deleteTipoRepuesto";
	private final static String URI_REQUEST_FIND_TIPO_REPUESTO = "findTipoRepuesto";
	private final static String URI_REQUEST_COUNT_TIPO_REPUESTO = "countTipoRepuesto";
	private final static String URI_REQUEST_FIND_ENTRIES_TIPO_REPUESTO = "findEntriesTipoRepuesto";	
	private final static String URI_REQUEST_FIND_ALL_TIPO_REPUESTO = "findAllTipoRepuesto";
	
	
	
	/* **********************************************************************
	 * Metodos TipoRepuesto
	 * ******************************************************************* */

	public static SmparepTipoRepuestoApi findTipoRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_TIPO_REPUESTO));		
		if(isDebug) logger.debug("findTipoRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepTipoRepuestoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepTipoRepuestoResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findTipoRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findTipoRepuesto");
		
		return (SmparepTipoRepuestoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_TIPO_REPUESTO));		
		if(isDebug) logger.debug("findEntriesTipoRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepTipoRepuestoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepTipoRepuestoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findEntriesTipoRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findEntriesTipoRepuesto");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepTipoRepuestoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countTipoRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_TIPO_REPUESTO));		
		if(isDebug) logger.debug("countTipoRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countTipoRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countTipoRepuesto");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveTipoRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepTipoRepuestoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_TIPO_REPUESTO));		
		if(isDebug) logger.debug("saveTipoRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveTipoRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveTipoRepuesto");
		
		return response.getBody().getId();	
	}
	
	public static void deleteTipoRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_TIPO_REPUESTO));		
		if(isDebug) logger.debug("deleteTipoRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteTipoRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteTipoRepuesto");
	}
	
	public static List<SmparepTipoRepuestoApi> findAllTipoRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_TIPO_REPUESTO));		
		if(isDebug) logger.debug("findAllTipoRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepTipoRepuestoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepTipoRepuestoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findAllTipoRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findAllTipoRepuesto");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepTipoRepuestoApi>();
		}
		
		return response.getBody().getData();					
	}

	private final static String URI_REQUEST_SAVE_MARCA = "saveMarca";
	private final static String URI_REQUEST_VALIDATEFIELD_MARCA = "validateFieldMarca";
	private final static String URI_REQUEST_DELETE_MARCA = "deleteMarca";
	private final static String URI_REQUEST_FIND_MARCA = "findMarca";
	private final static String URI_REQUEST_COUNT_MARCA = "countMarca";
	private final static String URI_REQUEST_FIND_ENTRIES_MARCA = "findEntriesMarca";	
	private final static String URI_REQUEST_FIND_ALL_MARCA = "findAllMarca";
	
	
	
	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */

	public static SmparepMarcaApi findMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_MARCA));		
		if(isDebug) logger.debug("findMarca:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepMarcaResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepMarcaResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findMarca");
		
		return (SmparepMarcaApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepMarcaApi> findEntriesMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_MARCA));		
		if(isDebug) logger.debug("findEntriesMarca:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepMarcaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepMarcaListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findEntriesMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findEntriesMarca");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepMarcaApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_MARCA));		
		if(isDebug) logger.debug("countMarca:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countMarca");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepMarcaApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_MARCA));		
		if(isDebug) logger.debug("saveMarca:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveMarca");
		
		return response.getBody().getId();	
	}
	
	public static void deleteMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_MARCA));		
		if(isDebug) logger.debug("deleteMarca:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteMarca");
	}
	
	public static List<SmparepMarcaApi> findAllMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_MARCA));		
		if(isDebug) logger.debug("findAllMarca:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepMarcaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepMarcaListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findAllMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findAllMarca");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepMarcaApi>();
		}
		
		return response.getBody().getData();					
	}

	private final static String URI_REQUEST_SAVE_SERIE = "saveSerie";
	private final static String URI_REQUEST_VALIDATEFIELD_SERIE = "validateFieldSerie";
	private final static String URI_REQUEST_DELETE_SERIE = "deleteSerie";
	private final static String URI_REQUEST_FIND_SERIE = "findSerie";
	private final static String URI_REQUEST_COUNT_SERIE = "countSerie";
	private final static String URI_REQUEST_FIND_ENTRIES_SERIE = "findEntriesSerie";	
	private final static String URI_REQUEST_FIND_ALL_SERIE = "findAllSerie";
	
	
	
	/* **********************************************************************
	 * Metodos Serie
	 * ******************************************************************* */

	public static SmparepSerieApi findSerie(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SERIE));		
		if(isDebug) logger.debug("findSerie:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSerieResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSerieResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findSerie");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findSerie");
		
		return (SmparepSerieApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepSerieApi> findEntriesSerie(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SERIE));		
		if(isDebug) logger.debug("findEntriesSerie:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSerieListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSerieListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findEntriesSerie");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findEntriesSerie");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepSerieApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countSerie(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_SERIE));		
		if(isDebug) logger.debug("countSerie:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countSerie");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countSerie");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveSerie(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepSerieApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SERIE));		
		if(isDebug) logger.debug("saveSerie:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveSerie");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveSerie");
		
		return response.getBody().getId();	
	}
	
	public static void deleteSerie(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SERIE));		
		if(isDebug) logger.debug("deleteSerie:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteSerie");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteSerie");
	}

	private final static String URI_REQUEST_SAVE_TIPO_VEHICULO = "saveTipoVehiculo";
	private final static String URI_REQUEST_VALIDATEFIELD_TIPO_VEHICULO = "validateFieldTipoVehiculo";
	private final static String URI_REQUEST_DELETE_TIPO_VEHICULO = "deleteTipoVehiculo";
	private final static String URI_REQUEST_FIND_TIPO_VEHICULO = "findTipoVehiculo";
	private final static String URI_REQUEST_COUNT_TIPO_VEHICULO = "countTipoVehiculo";
	private final static String URI_REQUEST_FIND_ENTRIES_TIPO_VEHICULO = "findEntriesTipoVehiculo";	
	private final static String URI_REQUEST_FIND_ALL_TIPO_VEHICULO = "findAllTipoVehiculo";
	
	
	
	/* **********************************************************************
	 * Metodos TipoVehiculo
	 * ******************************************************************* */

	public static SmparepTipoVehiculoApi findTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_TIPO_VEHICULO));		
		if(isDebug) logger.debug("findTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepTipoVehiculoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepTipoVehiculoResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findTipoVehiculo");
		
		return (SmparepTipoVehiculoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_TIPO_VEHICULO));		
		if(isDebug) logger.debug("findEntriesTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepTipoVehiculoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepTipoVehiculoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findEntriesTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findEntriesTipoVehiculo");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepTipoVehiculoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_TIPO_VEHICULO));		
		if(isDebug) logger.debug("countTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countTipoVehiculo");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepTipoVehiculoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_TIPO_VEHICULO));		
		if(isDebug) logger.debug("saveTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveTipoVehiculo");
		
		return response.getBody().getId();	
	}
	
	public static void deleteTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_TIPO_VEHICULO));		
		if(isDebug) logger.debug("deleteTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteTipoVehiculo");
	}

	private final static String URI_REQUEST_SAVE_REPUESTO = "saveRepuesto";
	private final static String URI_REQUEST_VALIDATEFIELD_REPUESTO = "validateFieldRepuesto";
	private final static String URI_REQUEST_DELETE_REPUESTO = "deleteRepuesto";
	private final static String URI_REQUEST_FIND_REPUESTO = "findRepuesto";
	private final static String URI_REQUEST_COUNT_REPUESTO = "countRepuesto";
	private final static String URI_REQUEST_FIND_ENTRIES_REPUESTO = "findEntriesRepuesto";	
	private final static String URI_REQUEST_FIND_ALL_REPUESTO = "findAllRepuesto";
	
	
	
	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */

	public static SmparepRepuestoApi findRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_REPUESTO));		
		if(isDebug) logger.debug("findRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestoResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findRepuesto");
		
		return (SmparepRepuestoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepRepuestoApi> findEntriesRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_REPUESTO));		
		if(isDebug) logger.debug("findEntriesRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findEntriesRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findEntriesRepuesto");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepRepuestoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_REPUESTO));		
		if(isDebug) logger.debug("countRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countRepuesto");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepRepuestoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_REPUESTO));		
		if(isDebug) logger.debug("saveRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveRepuesto");
		
		return response.getBody().getId();	
	}
	
	public static void deleteRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_REPUESTO));		
		if(isDebug) logger.debug("deleteRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteRepuesto");
	}

	private final static String URI_REQUEST_SAVE_REPUESTOS_POR_TIPO_VEHICULO = "saveRepuestosPorTipoVehiculo";
	private final static String URI_REQUEST_VALIDATEFIELD_REPUESTOS_POR_TIPO_VEHICULO = "validateFieldRepuestosPorTipoVehiculo";
	private final static String URI_REQUEST_DELETE_REPUESTOS_POR_TIPO_VEHICULO = "deleteRepuestosPorTipoVehiculo";
	private final static String URI_REQUEST_FIND_REPUESTOS_POR_TIPO_VEHICULO = "findRepuestosPorTipoVehiculo";
	private final static String URI_REQUEST_COUNT_REPUESTOS_POR_TIPO_VEHICULO = "countRepuestosPorTipoVehiculo";
	private final static String URI_REQUEST_FIND_ENTRIES_REPUESTOS_POR_TIPO_VEHICULO = "findEntriesRepuestosPorTipoVehiculo";	
	private final static String URI_REQUEST_FIND_ALL_REPUESTOS_POR_TIPO_VEHICULO = "findAllRepuestosPorTipoVehiculo";
	
	
	
	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo
	 * ******************************************************************* */

	public static SmparepRepuestosPorTipoVehiculoApi findRepuestosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_REPUESTOS_POR_TIPO_VEHICULO));		
		if(isDebug) logger.debug("findRepuestosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestosPorTipoVehiculoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestosPorTipoVehiculoResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findRepuestosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findRepuestosPorTipoVehiculo");
		
		return (SmparepRepuestosPorTipoVehiculoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_REPUESTOS_POR_TIPO_VEHICULO));		
		if(isDebug) logger.debug("findEntriesRepuestosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestosPorTipoVehiculoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestosPorTipoVehiculoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findEntriesRepuestosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findEntriesRepuestosPorTipoVehiculo");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepRepuestosPorTipoVehiculoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countRepuestosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_REPUESTOS_POR_TIPO_VEHICULO));		
		if(isDebug) logger.debug("countRepuestosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countRepuestosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countRepuestosPorTipoVehiculo");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveRepuestosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_REPUESTOS_POR_TIPO_VEHICULO));		
		if(isDebug) logger.debug("saveRepuestosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveRepuestosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveRepuestosPorTipoVehiculo");
		
		return response.getBody().getId();	
	}
	
	public static void deleteRepuestosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_REPUESTOS_POR_TIPO_VEHICULO));		
		if(isDebug) logger.debug("deleteRepuestosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteRepuestosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteRepuestosPorTipoVehiculo");
	}

	private final static String URI_REQUEST_SAVE_SERVICIO = "saveServicio";
	private final static String URI_REQUEST_VALIDATEFIELD_SERVICIO = "validateFieldServicio";
	private final static String URI_REQUEST_DELETE_SERVICIO = "deleteServicio";
	private final static String URI_REQUEST_FIND_SERVICIO = "findServicio";
	private final static String URI_REQUEST_COUNT_SERVICIO = "countServicio";
	private final static String URI_REQUEST_FIND_ENTRIES_SERVICIO = "findEntriesServicio";	
	private final static String URI_REQUEST_FIND_ALL_SERVICIO = "findAllServicio";
	
	
	
	/* **********************************************************************
	 * Metodos Servicio
	 * ******************************************************************* */

	public static SmparepServicioApi findServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SERVICIO));		
		if(isDebug) logger.debug("findServicio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServicioResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServicioResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findServicio");
		
		return (SmparepServicioApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepServicioApi> findEntriesServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SERVICIO));		
		if(isDebug) logger.debug("findEntriesServicio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServicioListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServicioListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findEntriesServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findEntriesServicio");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepServicioApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_SERVICIO));		
		if(isDebug) logger.debug("countServicio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countServicio");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepServicioApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SERVICIO));		
		if(isDebug) logger.debug("saveServicio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveServicio");
		
		return response.getBody().getId();	
	}
	
	public static void deleteServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SERVICIO));		
		if(isDebug) logger.debug("deleteServicio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteServicio");
	}

	private final static String URI_REQUEST_SAVE_SERVICIOS_POR_TIPO_VEHICULO = "saveServiciosPorTipoVehiculo";
	private final static String URI_REQUEST_VALIDATEFIELD_SERVICIOS_POR_TIPO_VEHICULO = "validateFieldServiciosPorTipoVehiculo";
	private final static String URI_REQUEST_DELETE_SERVICIOS_POR_TIPO_VEHICULO = "deleteServiciosPorTipoVehiculo";
	private final static String URI_REQUEST_FIND_SERVICIOS_POR_TIPO_VEHICULO = "findServiciosPorTipoVehiculo";
	private final static String URI_REQUEST_COUNT_SERVICIOS_POR_TIPO_VEHICULO = "countServiciosPorTipoVehiculo";
	private final static String URI_REQUEST_FIND_ENTRIES_SERVICIOS_POR_TIPO_VEHICULO = "findEntriesServiciosPorTipoVehiculo";	
	private final static String URI_REQUEST_FIND_ALL_SERVICIOS_POR_TIPO_VEHICULO = "findAllServiciosPorTipoVehiculo";
	
	
	
	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo
	 * ******************************************************************* */

	public static SmparepServiciosPorTipoVehiculoApi findServiciosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SERVICIOS_POR_TIPO_VEHICULO));		
		if(isDebug) logger.debug("findServiciosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServiciosPorTipoVehiculoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServiciosPorTipoVehiculoResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findServiciosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findServiciosPorTipoVehiculo");
		
		return (SmparepServiciosPorTipoVehiculoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SERVICIOS_POR_TIPO_VEHICULO));		
		if(isDebug) logger.debug("findEntriesServiciosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServiciosPorTipoVehiculoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServiciosPorTipoVehiculoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findEntriesServiciosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findEntriesServiciosPorTipoVehiculo");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepServiciosPorTipoVehiculoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countServiciosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_SERVICIOS_POR_TIPO_VEHICULO));		
		if(isDebug) logger.debug("countServiciosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countServiciosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countServiciosPorTipoVehiculo");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveServiciosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SERVICIOS_POR_TIPO_VEHICULO));		
		if(isDebug) logger.debug("saveServiciosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveServiciosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveServiciosPorTipoVehiculo");
		
		return response.getBody().getId();	
	}
	
	public static void deleteServiciosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SERVICIOS_POR_TIPO_VEHICULO));		
		if(isDebug) logger.debug("deleteServiciosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteServiciosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteServiciosPorTipoVehiculo");
	}

	private final static String URI_REQUEST_BUSCARREPUESTO = "buscarRepuesto";

	public static List<SmparepRepuestoApi> buscarRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, BuscarRepuestoParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_BUSCARREPUESTO));		
		if(isDebug) logger.debug("buscarRepuesto:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.buscarRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.buscarRepuesto");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_BUSCARSERVICIO = "buscarServicio";

	public static List<SmparepServicioApi> buscarServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, BuscarServicioParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_BUSCARSERVICIO));		
		if(isDebug) logger.debug("buscarServicio:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServicioListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServicioListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.buscarServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.buscarServicio");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_GETREPUESTOPORCODIGO = "getRepuestoPorCodigo";

	public static SmparepRepuestoApi getRepuestoPorCodigo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, StringParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETREPUESTOPORCODIGO));		
		if(isDebug) logger.debug("getRepuestoPorCodigo:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestoResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.getRepuestoPorCodigo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.getRepuestoPorCodigo");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_GETSERVICIOPORCODIGO = "getServicioPorCodigo";

	public static SmparepServicioApi getServicioPorCodigo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, StringParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETSERVICIOPORCODIGO));		
		if(isDebug) logger.debug("getServicioPorCodigo:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServicioResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServicioResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.getServicioPorCodigo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.getServicioPorCodigo");
		
		return response.getBody().getData();					
	}
	


}
