package com.ospinternational.sm.smpa.api.client.impl.ot;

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
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotOrdenTrabajoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotOrdenTrabajoResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotTallerCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioIngresoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioIngresoResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioSalidaListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioSalidaResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotPresupuestoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotPresupuestoResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearOtParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.EditarOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarOtParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearIngresoParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarRepuestoParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarServicioParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearSalidaParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.GetTrazabilidadOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetRepuestosOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetServiciosOtParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.response.ComboItemListResponse;
import com.ospinternational.sm.api.data.ComboItem;
import com.ospinternational.sm.smpa.api.parameter.ot.GetDataTableroControlParameter;
import com.ospinternational.sm.api.data.SmDashboardData;
import com.ospinternational.sm.api.response.SmDashboardDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CargaMasivaFacturasParameter;
import com.ospinternational.sm.api.response.StringResponse;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase con codigo comun del API utilizando consultas REST 
 * @author OSP International
 *
 */
public class OtClientImplCommon {

	/** SLF4j */
	private final static Logger logger = LoggerFactory.getLogger(OtClientImplCommon.class);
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

	private final static String URI_REQUEST_SAVE_ORDEN_TRABAJO = "saveOrdenTrabajo";
	private final static String URI_REQUEST_VALIDATEFIELD_ORDEN_TRABAJO = "validateFieldOrdenTrabajo";
	private final static String URI_REQUEST_DELETE_ORDEN_TRABAJO = "deleteOrdenTrabajo";
	private final static String URI_REQUEST_FIND_ORDEN_TRABAJO = "findOrdenTrabajo";
	private final static String URI_REQUEST_COUNT_ORDEN_TRABAJO = "countOrdenTrabajo";
	private final static String URI_REQUEST_FIND_ENTRIES_ORDEN_TRABAJO = "findEntriesOrdenTrabajo";	
	private final static String URI_REQUEST_FIND_ALL_ORDEN_TRABAJO = "findAllOrdenTrabajo";
	
	
	
	/* **********************************************************************
	 * Metodos OrdenTrabajo
	 * ******************************************************************* */

	public static SmpaotOrdenTrabajoApi findOrdenTrabajo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ORDEN_TRABAJO));		
		if(isDebug) logger.debug("findOrdenTrabajo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotOrdenTrabajoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotOrdenTrabajoResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findOrdenTrabajo");
		ApiValidationUtil.checkError(response.getBody(), "ot.findOrdenTrabajo");
		
		return (SmpaotOrdenTrabajoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_ORDEN_TRABAJO));		
		if(isDebug) logger.debug("findEntriesOrdenTrabajo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotOrdenTrabajoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotOrdenTrabajoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntriesOrdenTrabajo");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntriesOrdenTrabajo");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotOrdenTrabajoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countOrdenTrabajo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_ORDEN_TRABAJO));		
		if(isDebug) logger.debug("countOrdenTrabajo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countOrdenTrabajo");
		ApiValidationUtil.checkError(response.getBody(), "ot.countOrdenTrabajo");
		
		return response.getBody().getCount();					
	}	

	private final static String URI_REQUEST_SAVE_ENTIDAD = "saveEntidad";
	private final static String URI_REQUEST_VALIDATEFIELD_ENTIDAD = "validateFieldEntidad";
	private final static String URI_REQUEST_DELETE_ENTIDAD = "deleteEntidad";
	private final static String URI_REQUEST_FIND_ENTIDAD = "findEntidad";
	private final static String URI_REQUEST_COUNT_ENTIDAD = "countEntidad";
	private final static String URI_REQUEST_FIND_ENTRIES_ENTIDAD = "findEntriesEntidad";	
	private final static String URI_REQUEST_FIND_ALL_ENTIDAD = "findAllEntidad";
	
	
	
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */

	public static SmpaotEntidadApi findEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTIDAD));		
		if(isDebug) logger.debug("findEntidad:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotEntidadResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotEntidadResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntidad");
		
		return (SmpaotEntidadApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotEntidadApi> findEntriesEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_ENTIDAD));		
		if(isDebug) logger.debug("findEntriesEntidad:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotEntidadListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotEntidadListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntriesEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntriesEntidad");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotEntidadApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_ENTIDAD));		
		if(isDebug) logger.debug("countEntidad:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.countEntidad");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotEntidadApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_ENTIDAD));		
		if(isDebug) logger.debug("saveEntidad:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveEntidad");
		
		return response.getBody().getId();	
	}
	
	public static void deleteEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_ENTIDAD));		
		if(isDebug) logger.debug("deleteEntidad:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.deleteEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.deleteEntidad");
	}

	private final static String URI_REQUEST_CREATE_ENTIDAD = "createEntidad";
	
	public static Long createEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpaotEntidadCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_ENTIDAD));		
		if(isDebug) logger.debug("createEntidad:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.createEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.createEntidad");
		
		return response.getBody().getId();					
	}
	
	
	public static List<SmpaotEntidadApi> findAllEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_ENTIDAD));		
		if(isDebug) logger.debug("findAllEntidad:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotEntidadListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotEntidadListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findAllEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.findAllEntidad");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotEntidadApi>();
		}
		
		return response.getBody().getData();					
	}

	private final static String URI_REQUEST_SAVE_TALLER = "saveTaller";
	private final static String URI_REQUEST_VALIDATEFIELD_TALLER = "validateFieldTaller";
	private final static String URI_REQUEST_DELETE_TALLER = "deleteTaller";
	private final static String URI_REQUEST_FIND_TALLER = "findTaller";
	private final static String URI_REQUEST_COUNT_TALLER = "countTaller";
	private final static String URI_REQUEST_FIND_ENTRIES_TALLER = "findEntriesTaller";	
	private final static String URI_REQUEST_FIND_ALL_TALLER = "findAllTaller";
	
	
	
	/* **********************************************************************
	 * Metodos Taller
	 * ******************************************************************* */

	public static SmpaotTallerApi findTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_TALLER));		
		if(isDebug) logger.debug("findTaller:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTallerResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTallerResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.findTaller");
		
		return (SmpaotTallerApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotTallerApi> findEntriesTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_TALLER));		
		if(isDebug) logger.debug("findEntriesTaller:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTallerListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTallerListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntriesTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntriesTaller");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotTallerApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_TALLER));		
		if(isDebug) logger.debug("countTaller:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.countTaller");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotTallerApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_TALLER));		
		if(isDebug) logger.debug("saveTaller:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveTaller");
		
		return response.getBody().getId();	
	}
	
	public static void deleteTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_TALLER));		
		if(isDebug) logger.debug("deleteTaller:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.deleteTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.deleteTaller");
	}

	private final static String URI_REQUEST_CREATE_TALLER = "createTaller";
	
	public static Long createTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpaotTallerCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_TALLER));		
		if(isDebug) logger.debug("createTaller:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.createTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.createTaller");
		
		return response.getBody().getId();					
	}
	
	
	public static List<SmpaotTallerApi> findAllTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_TALLER));		
		if(isDebug) logger.debug("findAllTaller:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTallerListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTallerListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findAllTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.findAllTaller");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotTallerApi>();
		}
		
		return response.getBody().getData();					
	}

	private final static String URI_REQUEST_SAVE_TRAZABILIDAD_OT = "saveTrazabilidadOt";
	private final static String URI_REQUEST_VALIDATEFIELD_TRAZABILIDAD_OT = "validateFieldTrazabilidadOt";
	private final static String URI_REQUEST_DELETE_TRAZABILIDAD_OT = "deleteTrazabilidadOt";
	private final static String URI_REQUEST_FIND_TRAZABILIDAD_OT = "findTrazabilidadOt";
	private final static String URI_REQUEST_COUNT_TRAZABILIDAD_OT = "countTrazabilidadOt";
	private final static String URI_REQUEST_FIND_ENTRIES_TRAZABILIDAD_OT = "findEntriesTrazabilidadOt";	
	private final static String URI_REQUEST_FIND_ALL_TRAZABILIDAD_OT = "findAllTrazabilidadOt";
	
	
	
	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */

	public static SmpaotTrazabilidadOtApi findTrazabilidadOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_TRAZABILIDAD_OT));		
		if(isDebug) logger.debug("findTrazabilidadOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTrazabilidadOtResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTrazabilidadOtResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findTrazabilidadOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.findTrazabilidadOt");
		
		return (SmpaotTrazabilidadOtApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_TRAZABILIDAD_OT));		
		if(isDebug) logger.debug("findEntriesTrazabilidadOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTrazabilidadOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTrazabilidadOtListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntriesTrazabilidadOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntriesTrazabilidadOt");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotTrazabilidadOtApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countTrazabilidadOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_TRAZABILIDAD_OT));		
		if(isDebug) logger.debug("countTrazabilidadOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countTrazabilidadOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.countTrazabilidadOt");
		
		return response.getBody().getCount();					
	}	

	private final static String URI_REQUEST_SAVE_FORMULARIO_INGRESO = "saveFormularioIngreso";
	private final static String URI_REQUEST_VALIDATEFIELD_FORMULARIO_INGRESO = "validateFieldFormularioIngreso";
	private final static String URI_REQUEST_DELETE_FORMULARIO_INGRESO = "deleteFormularioIngreso";
	private final static String URI_REQUEST_FIND_FORMULARIO_INGRESO = "findFormularioIngreso";
	private final static String URI_REQUEST_COUNT_FORMULARIO_INGRESO = "countFormularioIngreso";
	private final static String URI_REQUEST_FIND_ENTRIES_FORMULARIO_INGRESO = "findEntriesFormularioIngreso";	
	private final static String URI_REQUEST_FIND_ALL_FORMULARIO_INGRESO = "findAllFormularioIngreso";
	
	
	
	/* **********************************************************************
	 * Metodos FormularioIngreso
	 * ******************************************************************* */

	public static SmpaotFormularioIngresoApi findFormularioIngreso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_FORMULARIO_INGRESO));		
		if(isDebug) logger.debug("findFormularioIngreso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotFormularioIngresoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotFormularioIngresoResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findFormularioIngreso");
		ApiValidationUtil.checkError(response.getBody(), "ot.findFormularioIngreso");
		
		return (SmpaotFormularioIngresoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_FORMULARIO_INGRESO));		
		if(isDebug) logger.debug("findEntriesFormularioIngreso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotFormularioIngresoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotFormularioIngresoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntriesFormularioIngreso");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntriesFormularioIngreso");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotFormularioIngresoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countFormularioIngreso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_FORMULARIO_INGRESO));		
		if(isDebug) logger.debug("countFormularioIngreso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countFormularioIngreso");
		ApiValidationUtil.checkError(response.getBody(), "ot.countFormularioIngreso");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveFormularioIngreso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotFormularioIngresoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_FORMULARIO_INGRESO));		
		if(isDebug) logger.debug("saveFormularioIngreso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveFormularioIngreso");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveFormularioIngreso");
		
		return response.getBody().getId();	
	}

	private final static String URI_REQUEST_SAVE_FORMULARIO_SALIDA = "saveFormularioSalida";
	private final static String URI_REQUEST_VALIDATEFIELD_FORMULARIO_SALIDA = "validateFieldFormularioSalida";
	private final static String URI_REQUEST_DELETE_FORMULARIO_SALIDA = "deleteFormularioSalida";
	private final static String URI_REQUEST_FIND_FORMULARIO_SALIDA = "findFormularioSalida";
	private final static String URI_REQUEST_COUNT_FORMULARIO_SALIDA = "countFormularioSalida";
	private final static String URI_REQUEST_FIND_ENTRIES_FORMULARIO_SALIDA = "findEntriesFormularioSalida";	
	private final static String URI_REQUEST_FIND_ALL_FORMULARIO_SALIDA = "findAllFormularioSalida";
	
	
	
	/* **********************************************************************
	 * Metodos FormularioSalida
	 * ******************************************************************* */

	public static SmpaotFormularioSalidaApi findFormularioSalida(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_FORMULARIO_SALIDA));		
		if(isDebug) logger.debug("findFormularioSalida:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotFormularioSalidaResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotFormularioSalidaResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findFormularioSalida");
		ApiValidationUtil.checkError(response.getBody(), "ot.findFormularioSalida");
		
		return (SmpaotFormularioSalidaApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_FORMULARIO_SALIDA));		
		if(isDebug) logger.debug("findEntriesFormularioSalida:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotFormularioSalidaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotFormularioSalidaListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntriesFormularioSalida");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntriesFormularioSalida");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotFormularioSalidaApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countFormularioSalida(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_FORMULARIO_SALIDA));		
		if(isDebug) logger.debug("countFormularioSalida:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countFormularioSalida");
		ApiValidationUtil.checkError(response.getBody(), "ot.countFormularioSalida");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveFormularioSalida(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotFormularioSalidaApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_FORMULARIO_SALIDA));		
		if(isDebug) logger.debug("saveFormularioSalida:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveFormularioSalida");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveFormularioSalida");
		
		return response.getBody().getId();	
	}

	private final static String URI_REQUEST_SAVE_REPUESTOS_OT = "saveRepuestosOt";
	private final static String URI_REQUEST_VALIDATEFIELD_REPUESTOS_OT = "validateFieldRepuestosOt";
	private final static String URI_REQUEST_DELETE_REPUESTOS_OT = "deleteRepuestosOt";
	private final static String URI_REQUEST_FIND_REPUESTOS_OT = "findRepuestosOt";
	private final static String URI_REQUEST_COUNT_REPUESTOS_OT = "countRepuestosOt";
	private final static String URI_REQUEST_FIND_ENTRIES_REPUESTOS_OT = "findEntriesRepuestosOt";	
	private final static String URI_REQUEST_FIND_ALL_REPUESTOS_OT = "findAllRepuestosOt";
	
	
	
	/* **********************************************************************
	 * Metodos RepuestosOt
	 * ******************************************************************* */

	public static SmpaotRepuestosOtApi findRepuestosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_REPUESTOS_OT));		
		if(isDebug) logger.debug("findRepuestosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotRepuestosOtResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotRepuestosOtResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findRepuestosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.findRepuestosOt");
		
		return (SmpaotRepuestosOtApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotRepuestosOtApi> findEntriesRepuestosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_REPUESTOS_OT));		
		if(isDebug) logger.debug("findEntriesRepuestosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotRepuestosOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotRepuestosOtListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntriesRepuestosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntriesRepuestosOt");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotRepuestosOtApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countRepuestosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_REPUESTOS_OT));		
		if(isDebug) logger.debug("countRepuestosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countRepuestosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.countRepuestosOt");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveRepuestosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotRepuestosOtApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_REPUESTOS_OT));		
		if(isDebug) logger.debug("saveRepuestosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveRepuestosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveRepuestosOt");
		
		return response.getBody().getId();	
	}
	
	public static void deleteRepuestosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_REPUESTOS_OT));		
		if(isDebug) logger.debug("deleteRepuestosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.deleteRepuestosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.deleteRepuestosOt");
	}

	private final static String URI_REQUEST_SAVE_SERVICIOS_OT = "saveServiciosOt";
	private final static String URI_REQUEST_VALIDATEFIELD_SERVICIOS_OT = "validateFieldServiciosOt";
	private final static String URI_REQUEST_DELETE_SERVICIOS_OT = "deleteServiciosOt";
	private final static String URI_REQUEST_FIND_SERVICIOS_OT = "findServiciosOt";
	private final static String URI_REQUEST_COUNT_SERVICIOS_OT = "countServiciosOt";
	private final static String URI_REQUEST_FIND_ENTRIES_SERVICIOS_OT = "findEntriesServiciosOt";	
	private final static String URI_REQUEST_FIND_ALL_SERVICIOS_OT = "findAllServiciosOt";
	
	
	
	/* **********************************************************************
	 * Metodos ServiciosOt
	 * ******************************************************************* */

	public static SmpaotServiciosOtApi findServiciosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SERVICIOS_OT));		
		if(isDebug) logger.debug("findServiciosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotServiciosOtResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotServiciosOtResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findServiciosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.findServiciosOt");
		
		return (SmpaotServiciosOtApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotServiciosOtApi> findEntriesServiciosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SERVICIOS_OT));		
		if(isDebug) logger.debug("findEntriesServiciosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotServiciosOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotServiciosOtListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntriesServiciosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntriesServiciosOt");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotServiciosOtApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countServiciosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_SERVICIOS_OT));		
		if(isDebug) logger.debug("countServiciosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countServiciosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.countServiciosOt");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveServiciosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotServiciosOtApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SERVICIOS_OT));		
		if(isDebug) logger.debug("saveServiciosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveServiciosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveServiciosOt");
		
		return response.getBody().getId();	
	}
	
	public static void deleteServiciosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SERVICIOS_OT));		
		if(isDebug) logger.debug("deleteServiciosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.deleteServiciosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.deleteServiciosOt");
	}

	private final static String URI_REQUEST_SAVE_PRESUPUESTO = "savePresupuesto";
	private final static String URI_REQUEST_VALIDATEFIELD_PRESUPUESTO = "validateFieldPresupuesto";
	private final static String URI_REQUEST_DELETE_PRESUPUESTO = "deletePresupuesto";
	private final static String URI_REQUEST_FIND_PRESUPUESTO = "findPresupuesto";
	private final static String URI_REQUEST_COUNT_PRESUPUESTO = "countPresupuesto";
	private final static String URI_REQUEST_FIND_ENTRIES_PRESUPUESTO = "findEntriesPresupuesto";	
	private final static String URI_REQUEST_FIND_ALL_PRESUPUESTO = "findAllPresupuesto";
	
	
	
	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */

	public static SmpaotPresupuestoApi findPresupuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_PRESUPUESTO));		
		if(isDebug) logger.debug("findPresupuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotPresupuestoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotPresupuestoResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findPresupuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.findPresupuesto");
		
		return (SmpaotPresupuestoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotPresupuestoApi> findEntriesPresupuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_PRESUPUESTO));		
		if(isDebug) logger.debug("findEntriesPresupuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotPresupuestoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotPresupuestoListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntriesPresupuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntriesPresupuesto");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotPresupuestoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countPresupuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_PRESUPUESTO));		
		if(isDebug) logger.debug("countPresupuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countPresupuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.countPresupuesto");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long savePresupuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotPresupuestoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_PRESUPUESTO));		
		if(isDebug) logger.debug("savePresupuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.savePresupuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.savePresupuesto");
		
		return response.getBody().getId();	
	}
	
	public static void deletePresupuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_PRESUPUESTO));		
		if(isDebug) logger.debug("deletePresupuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.deletePresupuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.deletePresupuesto");
	}

	private final static String URI_REQUEST_CREAROT = "crearOT";

	public static CreateItemData crearOT(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CrearOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREAROT));		
		if(isDebug) logger.debug("crearOT:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.crearOT");
		ApiValidationUtil.checkError(response.getBody(), "ot.crearOT");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_EDITAROT = "editarOt";

	public static void editarOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, EditarOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_EDITAROT));		
		if(isDebug) logger.debug("editarOt:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.editarOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.editarOt");
		
							
	}
	


	private final static String URI_REQUEST_ACTUALIZAROT = "actualizarOT";

	public static CreateItemData actualizarOT(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ActualizarOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_ACTUALIZAROT));		
		if(isDebug) logger.debug("actualizarOT:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.actualizarOT");
		ApiValidationUtil.checkError(response.getBody(), "ot.actualizarOT");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_CREARINGRESO = "crearIngreso";

	public static CreateItemData crearIngreso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CrearIngresoParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREARINGRESO));		
		if(isDebug) logger.debug("crearIngreso:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.crearIngreso");
		ApiValidationUtil.checkError(response.getBody(), "ot.crearIngreso");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_AGREGARREPUESTO = "agregarRepuesto";

	public static CreateItemData agregarRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, AgregarRepuestoParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_AGREGARREPUESTO));		
		if(isDebug) logger.debug("agregarRepuesto:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.agregarRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.agregarRepuesto");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_AGREGARSERVICIO = "agregarServicio";

	public static CreateItemData agregarServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, AgregarServicioParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_AGREGARSERVICIO));		
		if(isDebug) logger.debug("agregarServicio:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.agregarServicio");
		ApiValidationUtil.checkError(response.getBody(), "ot.agregarServicio");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_CREARSALIDA = "crearSalida";

	public static CreateItemData crearSalida(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CrearSalidaParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREARSALIDA));		
		if(isDebug) logger.debug("crearSalida:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.crearSalida");
		ApiValidationUtil.checkError(response.getBody(), "ot.crearSalida");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_GETTRAZABILIDADOT = "getTrazabilidadOt";

	public static List<SmpaotTrazabilidadOtApi> getTrazabilidadOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GetTrazabilidadOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETTRAZABILIDADOT));		
		if(isDebug) logger.debug("getTrazabilidadOt:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTrazabilidadOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTrazabilidadOtListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.getTrazabilidadOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.getTrazabilidadOt");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_GETREPUESTOSOT = "getRepuestosOT";

	public static List<SmpaotRepuestosOtApi> getRepuestosOT(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GetRepuestosOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETREPUESTOSOT));		
		if(isDebug) logger.debug("getRepuestosOT:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotRepuestosOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotRepuestosOtListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.getRepuestosOT");
		ApiValidationUtil.checkError(response.getBody(), "ot.getRepuestosOT");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_GETSERVICIOSOT = "getServiciosOT";

	public static List<SmpaotServiciosOtApi> getServiciosOT(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GetServiciosOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETSERVICIOSOT));		
		if(isDebug) logger.debug("getServiciosOT:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotServiciosOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotServiciosOtListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.getServiciosOT");
		ApiValidationUtil.checkError(response.getBody(), "ot.getServiciosOT");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_GETNUEVOSESTADOVALIDOS = "getNuevosEstadoValidos";

	public static List<ComboItem> getNuevosEstadoValidos(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETNUEVOSESTADOVALIDOS));		
		if(isDebug) logger.debug("getNuevosEstadoValidos:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<ComboItemListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, ComboItemListResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.getNuevosEstadoValidos");
		ApiValidationUtil.checkError(response.getBody(), "ot.getNuevosEstadoValidos");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_GETDATATABLEROCONTROL = "getDataTableroControl";

	public static SmDashboardData getDataTableroControl(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GetDataTableroControlParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETDATATABLEROCONTROL));		
		if(isDebug) logger.debug("getDataTableroControl:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmDashboardDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmDashboardDataResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.getDataTableroControl");
		ApiValidationUtil.checkError(response.getBody(), "ot.getDataTableroControl");
		
		return response.getBody().getData();					
	}
	


	private final static String URI_REQUEST_CARGAMASIVAFACTURAS = "cargaMasivaFacturas";

	public static String cargaMasivaFacturas(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CargaMasivaFacturasParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CARGAMASIVAFACTURAS));		
		if(isDebug) logger.debug("cargaMasivaFacturas:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<StringResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, StringResponse.class);
		if(isDebug) logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.cargaMasivaFacturas");
		ApiValidationUtil.checkError(response.getBody(), "ot.cargaMasivaFacturas");
		
		return response.getBody().getData();					
	}
	


}
