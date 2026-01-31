package com.ospinternational.sm.smpa.api.client.impl.seguridad;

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
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegDominioApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegDominioListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegDominioResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegDominioCreateParameter;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegRolApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegRolListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegRolResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegOrganizacionApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegOrganizacionListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegOrganizacionResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegUsuarioListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegUsuarioResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoRolApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoRolListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoRolResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegAuditoriaUsuariosApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegAuditoriaUsuariosListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegAuditoriaUsuariosResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegAuditoriaUsuariosCreateParameter;

import com.ospinternational.sm.smpa.api.parameter.seguridad.AutenticacionParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.CambiarPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ResetPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetUsuarioParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetPermisosRolParameter;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.PermisoDto;
import com.ospinternational.sm.smpa.api.response.seguridad.PermisoDtoListResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ValidarTokenParameter;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.DatosToken;
import com.ospinternational.sm.smpa.api.response.seguridad.DatosTokenResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ConfigurarDominioParameter;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetRolPermisoParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase con codigo comun del API utilizando consultas REST 
 * @author OSP International
 *
 */
public class SeguridadClientImplCommon {

	/** SLF4j */
	private final static Logger logger = LoggerFactory.getLogger(SeguridadClientImplCommon.class);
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

	private final static String URI_REQUEST_SAVE_DOMINIO = "saveDominio";
	private final static String URI_REQUEST_VALIDATEFIELD_DOMINIO = "validateFieldDominio";
	private final static String URI_REQUEST_DELETE_DOMINIO = "deleteDominio";
	private final static String URI_REQUEST_FIND_DOMINIO = "findDominio";
	private final static String URI_REQUEST_COUNT_DOMINIO = "countDominio";
	private final static String URI_REQUEST_FIND_ENTRIES_DOMINIO = "findEntriesDominio";	
	private final static String URI_REQUEST_FIND_ALL_DOMINIO = "findAllDominio";
	
	
	
	/* **********************************************************************
	 * Metodos Dominio
	 * ******************************************************************* */

	public static SmpasegDominioApi findDominio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_DOMINIO));		
		if(isDebug) logger.debug("findDominio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegDominioResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegDominioResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findDominio");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findDominio");
		
		return (SmpasegDominioApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpasegDominioApi> findEntriesDominio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_DOMINIO));		
		if(isDebug) logger.debug("findEntriesDominio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegDominioListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegDominioListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findEntriesDominio");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findEntriesDominio");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpasegDominioApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countDominio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_DOMINIO));		
		if(isDebug) logger.debug("countDominio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.countDominio");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.countDominio");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveDominio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpasegDominioApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_DOMINIO));		
		if(isDebug) logger.debug("saveDominio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.saveDominio");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.saveDominio");
		
		return response.getBody().getId();	
	}
	
	public static void deleteDominio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_DOMINIO));		
		if(isDebug) logger.debug("deleteDominio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.deleteDominio");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.deleteDominio");
	}

	private final static String URI_REQUEST_CREATE_DOMINIO = "createDominio";
	
	public static Long createDominio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpasegDominioCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_DOMINIO));		
		if(isDebug) logger.debug("createDominio:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.createDominio");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.createDominio");
		
		return response.getBody().getId();					
	}
	
	
	public static List<SmpasegDominioApi> findAllDominio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_DOMINIO));		
		if(isDebug) logger.debug("findAllDominio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegDominioListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegDominioListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findAllDominio");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findAllDominio");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpasegDominioApi>();
		}
		
		return response.getBody().getData();					
	}

	private final static String URI_REQUEST_SAVE_ROL = "saveRol";
	private final static String URI_REQUEST_VALIDATEFIELD_ROL = "validateFieldRol";
	private final static String URI_REQUEST_DELETE_ROL = "deleteRol";
	private final static String URI_REQUEST_FIND_ROL = "findRol";
	private final static String URI_REQUEST_COUNT_ROL = "countRol";
	private final static String URI_REQUEST_FIND_ENTRIES_ROL = "findEntriesRol";	
	private final static String URI_REQUEST_FIND_ALL_ROL = "findAllRol";
	
	
	
	/* **********************************************************************
	 * Metodos Rol
	 * ******************************************************************* */

	public static SmpasegRolApi findRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ROL));		
		if(isDebug) logger.debug("findRol:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegRolResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegRolResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findRol");
		
		return (SmpasegRolApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpasegRolApi> findEntriesRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_ROL));		
		if(isDebug) logger.debug("findEntriesRol:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegRolListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegRolListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findEntriesRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findEntriesRol");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpasegRolApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_ROL));		
		if(isDebug) logger.debug("countRol:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.countRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.countRol");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpasegRolApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_ROL));		
		if(isDebug) logger.debug("saveRol:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.saveRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.saveRol");
		
		return response.getBody().getId();	
	}
	
	public static void deleteRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_ROL));		
		if(isDebug) logger.debug("deleteRol:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.deleteRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.deleteRol");
	}
	
	public static List<SmpasegRolApi> findAllRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_ROL));		
		if(isDebug) logger.debug("findAllRol:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegRolListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegRolListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findAllRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findAllRol");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpasegRolApi>();
		}
		
		return response.getBody().getData();					
	}

	private final static String URI_REQUEST_SAVE_ORGANIZACION = "saveOrganizacion";
	private final static String URI_REQUEST_VALIDATEFIELD_ORGANIZACION = "validateFieldOrganizacion";
	private final static String URI_REQUEST_DELETE_ORGANIZACION = "deleteOrganizacion";
	private final static String URI_REQUEST_FIND_ORGANIZACION = "findOrganizacion";
	private final static String URI_REQUEST_COUNT_ORGANIZACION = "countOrganizacion";
	private final static String URI_REQUEST_FIND_ENTRIES_ORGANIZACION = "findEntriesOrganizacion";	
	private final static String URI_REQUEST_FIND_ALL_ORGANIZACION = "findAllOrganizacion";
	
	
	
	/* **********************************************************************
	 * Metodos Organizacion
	 * ******************************************************************* */

	public static SmpasegOrganizacionApi findOrganizacion(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ORGANIZACION));		
		if(isDebug) logger.debug("findOrganizacion:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegOrganizacionResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegOrganizacionResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findOrganizacion");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findOrganizacion");
		
		return (SmpasegOrganizacionApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpasegOrganizacionApi> findEntriesOrganizacion(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_ORGANIZACION));		
		if(isDebug) logger.debug("findEntriesOrganizacion:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegOrganizacionListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegOrganizacionListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findEntriesOrganizacion");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findEntriesOrganizacion");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpasegOrganizacionApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countOrganizacion(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_ORGANIZACION));		
		if(isDebug) logger.debug("countOrganizacion:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.countOrganizacion");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.countOrganizacion");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveOrganizacion(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpasegOrganizacionApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_ORGANIZACION));		
		if(isDebug) logger.debug("saveOrganizacion:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.saveOrganizacion");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.saveOrganizacion");
		
		return response.getBody().getId();	
	}
	
	public static void deleteOrganizacion(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_ORGANIZACION));		
		if(isDebug) logger.debug("deleteOrganizacion:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.deleteOrganizacion");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.deleteOrganizacion");
	}
	
	public static List<SmpasegOrganizacionApi> findAllOrganizacion(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_ORGANIZACION));		
		if(isDebug) logger.debug("findAllOrganizacion:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegOrganizacionListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegOrganizacionListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findAllOrganizacion");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findAllOrganizacion");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpasegOrganizacionApi>();
		}
		
		return response.getBody().getData();					
	}

	private final static String URI_REQUEST_SAVE_USUARIO = "saveUsuario";
	private final static String URI_REQUEST_VALIDATEFIELD_USUARIO = "validateFieldUsuario";
	private final static String URI_REQUEST_DELETE_USUARIO = "deleteUsuario";
	private final static String URI_REQUEST_FIND_USUARIO = "findUsuario";
	private final static String URI_REQUEST_COUNT_USUARIO = "countUsuario";
	private final static String URI_REQUEST_FIND_ENTRIES_USUARIO = "findEntriesUsuario";	
	private final static String URI_REQUEST_FIND_ALL_USUARIO = "findAllUsuario";
	
	
	
	/* **********************************************************************
	 * Metodos Usuario
	 * ******************************************************************* */

	public static SmpasegUsuarioApi findUsuario(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_USUARIO));		
		if(isDebug) logger.debug("findUsuario:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegUsuarioResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegUsuarioResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findUsuario");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findUsuario");
		
		return (SmpasegUsuarioApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpasegUsuarioApi> findEntriesUsuario(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_USUARIO));		
		if(isDebug) logger.debug("findEntriesUsuario:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegUsuarioListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegUsuarioListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findEntriesUsuario");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findEntriesUsuario");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpasegUsuarioApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countUsuario(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_USUARIO));		
		if(isDebug) logger.debug("countUsuario:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.countUsuario");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.countUsuario");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveUsuario(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpasegUsuarioApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_USUARIO));		
		if(isDebug) logger.debug("saveUsuario:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.saveUsuario");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.saveUsuario");
		
		return response.getBody().getId();	
	}
	
	public static void deleteUsuario(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_USUARIO));		
		if(isDebug) logger.debug("deleteUsuario:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.deleteUsuario");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.deleteUsuario");
	}

	private final static String URI_REQUEST_SAVE_PERMISO = "savePermiso";
	private final static String URI_REQUEST_VALIDATEFIELD_PERMISO = "validateFieldPermiso";
	private final static String URI_REQUEST_DELETE_PERMISO = "deletePermiso";
	private final static String URI_REQUEST_FIND_PERMISO = "findPermiso";
	private final static String URI_REQUEST_COUNT_PERMISO = "countPermiso";
	private final static String URI_REQUEST_FIND_ENTRIES_PERMISO = "findEntriesPermiso";	
	private final static String URI_REQUEST_FIND_ALL_PERMISO = "findAllPermiso";
	
	
	
	/* **********************************************************************
	 * Metodos Permiso
	 * ******************************************************************* */

	public static SmpasegPermisoApi findPermiso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_PERMISO));		
		if(isDebug) logger.debug("findPermiso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegPermisoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegPermisoResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findPermiso");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findPermiso");
		
		return (SmpasegPermisoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpasegPermisoApi> findEntriesPermiso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_PERMISO));		
		if(isDebug) logger.debug("findEntriesPermiso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegPermisoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegPermisoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findEntriesPermiso");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findEntriesPermiso");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpasegPermisoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countPermiso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_PERMISO));		
		if(isDebug) logger.debug("countPermiso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.countPermiso");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.countPermiso");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long savePermiso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpasegPermisoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_PERMISO));		
		if(isDebug) logger.debug("savePermiso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.savePermiso");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.savePermiso");
		
		return response.getBody().getId();	
	}
	
	public static void deletePermiso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_PERMISO));		
		if(isDebug) logger.debug("deletePermiso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.deletePermiso");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.deletePermiso");
	}
	
	public static List<SmpasegPermisoApi> findAllPermiso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_PERMISO));		
		if(isDebug) logger.debug("findAllPermiso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegPermisoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegPermisoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findAllPermiso");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findAllPermiso");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpasegPermisoApi>();
		}
		
		return response.getBody().getData();					
	}

	private final static String URI_REQUEST_SAVE_PERMISO_ROL = "savePermisoRol";
	private final static String URI_REQUEST_VALIDATEFIELD_PERMISO_ROL = "validateFieldPermisoRol";
	private final static String URI_REQUEST_DELETE_PERMISO_ROL = "deletePermisoRol";
	private final static String URI_REQUEST_FIND_PERMISO_ROL = "findPermisoRol";
	private final static String URI_REQUEST_COUNT_PERMISO_ROL = "countPermisoRol";
	private final static String URI_REQUEST_FIND_ENTRIES_PERMISO_ROL = "findEntriesPermisoRol";	
	private final static String URI_REQUEST_FIND_ALL_PERMISO_ROL = "findAllPermisoRol";
	
	
	
	/* **********************************************************************
	 * Metodos PermisoRol
	 * ******************************************************************* */

	public static SmpasegPermisoRolApi findPermisoRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_PERMISO_ROL));		
		if(isDebug) logger.debug("findPermisoRol:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegPermisoRolResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegPermisoRolResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findPermisoRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findPermisoRol");
		
		return (SmpasegPermisoRolApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpasegPermisoRolApi> findEntriesPermisoRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_PERMISO_ROL));		
		if(isDebug) logger.debug("findEntriesPermisoRol:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegPermisoRolListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegPermisoRolListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findEntriesPermisoRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findEntriesPermisoRol");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpasegPermisoRolApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countPermisoRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_PERMISO_ROL));		
		if(isDebug) logger.debug("countPermisoRol:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.countPermisoRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.countPermisoRol");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long savePermisoRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpasegPermisoRolApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_PERMISO_ROL));		
		if(isDebug) logger.debug("savePermisoRol:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.savePermisoRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.savePermisoRol");
		
		return response.getBody().getId();	
	}
	
	public static void deletePermisoRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_PERMISO_ROL));		
		if(isDebug) logger.debug("deletePermisoRol:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.deletePermisoRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.deletePermisoRol");
	}

	private final static String URI_REQUEST_SAVE_AUDITORIA_USUARIOS = "saveAuditoriaUsuarios";
	private final static String URI_REQUEST_VALIDATEFIELD_AUDITORIA_USUARIOS = "validateFieldAuditoriaUsuarios";
	private final static String URI_REQUEST_DELETE_AUDITORIA_USUARIOS = "deleteAuditoriaUsuarios";
	private final static String URI_REQUEST_FIND_AUDITORIA_USUARIOS = "findAuditoriaUsuarios";
	private final static String URI_REQUEST_COUNT_AUDITORIA_USUARIOS = "countAuditoriaUsuarios";
	private final static String URI_REQUEST_FIND_ENTRIES_AUDITORIA_USUARIOS = "findEntriesAuditoriaUsuarios";	
	private final static String URI_REQUEST_FIND_ALL_AUDITORIA_USUARIOS = "findAllAuditoriaUsuarios";
	
	
	
	/* **********************************************************************
	 * Metodos AuditoriaUsuarios
	 * ******************************************************************* */

	public static SmpasegAuditoriaUsuariosApi findAuditoriaUsuarios(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_AUDITORIA_USUARIOS));		
		if(isDebug) logger.debug("findAuditoriaUsuarios:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegAuditoriaUsuariosResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegAuditoriaUsuariosResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findAuditoriaUsuarios");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findAuditoriaUsuarios");
		
		return (SmpasegAuditoriaUsuariosApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpasegAuditoriaUsuariosApi> findEntriesAuditoriaUsuarios(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_AUDITORIA_USUARIOS));		
		if(isDebug) logger.debug("findEntriesAuditoriaUsuarios:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegAuditoriaUsuariosListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegAuditoriaUsuariosListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.findEntriesAuditoriaUsuarios");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.findEntriesAuditoriaUsuarios");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpasegAuditoriaUsuariosApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countAuditoriaUsuarios(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_AUDITORIA_USUARIOS));		
		if(isDebug) logger.debug("countAuditoriaUsuarios:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.countAuditoriaUsuarios");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.countAuditoriaUsuarios");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveAuditoriaUsuarios(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpasegAuditoriaUsuariosApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_AUDITORIA_USUARIOS));		
		if(isDebug) logger.debug("saveAuditoriaUsuarios:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.saveAuditoriaUsuarios");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.saveAuditoriaUsuarios");
		
		return response.getBody().getId();	
	}

	private final static String URI_REQUEST_CREATE_AUDITORIA_USUARIOS = "createAuditoriaUsuarios";
	
	public static Long createAuditoriaUsuarios(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_AUDITORIA_USUARIOS));		
		if(isDebug) logger.debug("createAuditoriaUsuarios:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.createAuditoriaUsuarios");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.createAuditoriaUsuarios");
		
		return response.getBody().getId();					
	}
	

	private final static String URI_REQUEST_AUTENTICACION = "autenticacion";

	public static SmpasegUsuarioApi autenticacion(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, AutenticacionParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_AUTENTICACION));		
		if(isDebug) logger.debug("autenticacion:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegUsuarioResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegUsuarioResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.autenticacion");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.autenticacion");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_CAMBIARPASSWORD = "cambiarPassword";

	public static void cambiarPassword(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CambiarPasswordParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CAMBIARPASSWORD));		
		if(isDebug) logger.debug("cambiarPassword:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.cambiarPassword");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.cambiarPassword");
		
							
	}
	


	private final static String URI_REQUEST_RESETPASSWORD = "resetPassword";

	public static void resetPassword(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ResetPasswordParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_RESETPASSWORD));		
		if(isDebug) logger.debug("resetPassword:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.resetPassword");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.resetPassword");
		
							
	}
	


	private final static String URI_REQUEST_GETUSUARIO = "getUsuario";

	public static SmpasegUsuarioApi getUsuario(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GetUsuarioParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETUSUARIO));		
		if(isDebug) logger.debug("getUsuario:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegUsuarioResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegUsuarioResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.getUsuario");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.getUsuario");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_GETPERMISOSROL = "getPermisosRol";

	public static List<PermisoDto> getPermisosRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GetPermisosRolParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETPERMISOSROL));		
		if(isDebug) logger.debug("getPermisosRol:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<PermisoDtoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, PermisoDtoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.getPermisosRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.getPermisosRol");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_VALIDARTOKEN = "validarToken";

	public static DatosToken validarToken(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ValidarTokenParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_VALIDARTOKEN));		
		if(isDebug) logger.debug("validarToken:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<DatosTokenResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, DatosTokenResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.validarToken");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.validarToken");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_CONFIGURARDOMINIO = "configurarDominio";

	public static String configurarDominio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ConfigurarDominioParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CONFIGURARDOMINIO));		
		if(isDebug) logger.debug("configurarDominio:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<StringResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, StringResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.configurarDominio");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.configurarDominio");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_GETORGANIZACIONPORCODIGO = "getOrganizacionPorCodigo";

	public static SmpasegOrganizacionApi getOrganizacionPorCodigo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, StringParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETORGANIZACIONPORCODIGO));		
		if(isDebug) logger.debug("getOrganizacionPorCodigo:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegOrganizacionResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegOrganizacionResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.getOrganizacionPorCodigo");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.getOrganizacionPorCodigo");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_GETPERMISOROL = "getPermisoRol";

	public static SmpasegPermisoRolApi getPermisoRol(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GetRolPermisoParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETPERMISOROL));		
		if(isDebug) logger.debug("getPermisoRol:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpasegPermisoRolResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpasegPermisoRolResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "seguridad.getPermisoRol");
		ApiValidationUtil.checkError(response.getBody(), "seguridad.getPermisoRol");
		
		return response.getBody().getData();					
	}
	


}
