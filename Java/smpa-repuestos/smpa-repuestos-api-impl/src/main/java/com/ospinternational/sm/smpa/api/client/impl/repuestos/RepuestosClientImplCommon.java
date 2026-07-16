package com.ospinternational.sm.smpa.api.client.impl.repuestos;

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
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepCategoriaTallerResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepCategoriaTallerListResponse;
import com.ospinternational.sm.smpa.api.parameter.repuestos.SmparepCategoriaTallerCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarSubsistemaPorSistemaParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarSeriesPorMarcaParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepCategoriaTallerApi;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.IntegerResponse;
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
public class RepuestosClientImplCommon {

	/** SLF4j */
	private static final Logger logger = LoggerFactory.getLogger(RepuestosClientImplCommon.class);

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

	private static final String URI_REQUEST_FIND_SISTEMA = "findSistema";
	private static final String URI_REQUEST_COUNT_SISTEMA = "countSistema";
	private static final String URI_REQUEST_FIND_ENTRIES_SISTEMA = "findEntriesSistema";		
	private static final String URI_REQUEST_SAVE_SISTEMA = "saveSistema";
	private static final String URI_REQUEST_DELETE_SISTEMA = "deleteSistema";
	private static final String URI_REQUEST_FIND_ALL_SISTEMA = "findAllSistema";	
	
	/* **********************************************************************
	 * Metodos Sistema
	 * ******************************************************************* */

	public static SmparepSistemaApi findSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SISTEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("findSistema:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSistemaResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSistemaResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findSistema");
		
		return (SmparepSistemaApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepSistemaApi> findEntriesSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SISTEMA));		
		logger.debug("findEntriesSistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSistemaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSistemaListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countSistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countSistema");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepSistemaApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SISTEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveSistema:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveSistema");
		
		return response.getBody().getId();	
	}
	
	public static void deleteSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SISTEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteSistema:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteSistema");
	}
	
	public static List<SmparepSistemaApi> findAllSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_SISTEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("findAllSistema:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSistemaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSistemaListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findAllSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findAllSistema");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepSistemaApi>();
		}
		
		return response.getBody().getData();					
	}

	private static final String URI_REQUEST_FIND_SUBSISTEMA = "findSubsistema";
	private static final String URI_REQUEST_COUNT_SUBSISTEMA = "countSubsistema";
	private static final String URI_REQUEST_FIND_ENTRIES_SUBSISTEMA = "findEntriesSubsistema";		
	private static final String URI_REQUEST_SAVE_SUBSISTEMA = "saveSubsistema";
	private static final String URI_REQUEST_DELETE_SUBSISTEMA = "deleteSubsistema";
	
	/* **********************************************************************
	 * Metodos Subsistema
	 * ******************************************************************* */

	public static SmparepSubsistemaApi findSubsistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SUBSISTEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("findSubsistema:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSubsistemaResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSubsistemaResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findSubsistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findSubsistema");
		
		return (SmparepSubsistemaApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepSubsistemaApi> findEntriesSubsistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SUBSISTEMA));		
		logger.debug("findEntriesSubsistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSubsistemaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSubsistemaListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countSubsistema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countSubsistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countSubsistema");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveSubsistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepSubsistemaApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SUBSISTEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveSubsistema:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveSubsistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveSubsistema");
		
		return response.getBody().getId();	
	}
	
	public static void deleteSubsistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SUBSISTEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteSubsistema:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteSubsistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteSubsistema");
	}

	private static final String URI_REQUEST_FIND_TIPO_REPUESTO = "findTipoRepuesto";
	private static final String URI_REQUEST_COUNT_TIPO_REPUESTO = "countTipoRepuesto";
	private static final String URI_REQUEST_FIND_ENTRIES_TIPO_REPUESTO = "findEntriesTipoRepuesto";		
	private static final String URI_REQUEST_SAVE_TIPO_REPUESTO = "saveTipoRepuesto";
	private static final String URI_REQUEST_DELETE_TIPO_REPUESTO = "deleteTipoRepuesto";
	private static final String URI_REQUEST_FIND_ALL_TIPO_REPUESTO = "findAllTipoRepuesto";	
	
	/* **********************************************************************
	 * Metodos TipoRepuesto
	 * ******************************************************************* */

	public static SmparepTipoRepuestoApi findTipoRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_TIPO_REPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findTipoRepuesto:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepTipoRepuestoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepTipoRepuestoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findTipoRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findTipoRepuesto");
		
		return (SmparepTipoRepuestoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_TIPO_REPUESTO));		
		logger.debug("findEntriesTipoRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepTipoRepuestoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepTipoRepuestoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countTipoRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countTipoRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countTipoRepuesto");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveTipoRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepTipoRepuestoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_TIPO_REPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveTipoRepuesto:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveTipoRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveTipoRepuesto");
		
		return response.getBody().getId();	
	}
	
	public static void deleteTipoRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_TIPO_REPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteTipoRepuesto:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteTipoRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteTipoRepuesto");
	}
	
	public static List<SmparepTipoRepuestoApi> findAllTipoRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_TIPO_REPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findAllTipoRepuesto:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepTipoRepuestoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepTipoRepuestoListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findAllTipoRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findAllTipoRepuesto");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepTipoRepuestoApi>();
		}
		
		return response.getBody().getData();					
	}

	private static final String URI_REQUEST_FIND_CATEGORIA_TALLER = "findCategoriaTaller";
	private static final String URI_REQUEST_COUNT_CATEGORIA_TALLER = "countCategoriaTaller";
	private static final String URI_REQUEST_FIND_ENTRIES_CATEGORIA_TALLER = "findEntriesCategoriaTaller";		
	private static final String URI_REQUEST_SAVE_CATEGORIA_TALLER = "saveCategoriaTaller";
	private static final String URI_REQUEST_DELETE_CATEGORIA_TALLER = "deleteCategoriaTaller";
	private static final String URI_REQUEST_FIND_ALL_CATEGORIA_TALLER = "findAllCategoriaTaller";	
	
	/* **********************************************************************
	 * Metodos CategoriaTaller
	 * ******************************************************************* */

	public static SmparepCategoriaTallerApi findCategoriaTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_CATEGORIA_TALLER));		
		if(logger.isDebugEnabled())logger.debug(String.format("findCategoriaTaller:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepCategoriaTallerResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepCategoriaTallerResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findCategoriaTaller");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findCategoriaTaller");
		
		return (SmparepCategoriaTallerApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepCategoriaTallerApi> findEntriesCategoriaTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_CATEGORIA_TALLER));		
		logger.debug("findEntriesCategoriaTaller:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepCategoriaTallerListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepCategoriaTallerListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findEntriesCategoriaTaller");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findEntriesCategoriaTaller");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepCategoriaTallerApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countCategoriaTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_CATEGORIA_TALLER));		
		logger.debug("countCategoriaTaller:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countCategoriaTaller");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countCategoriaTaller");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveCategoriaTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepCategoriaTallerApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_CATEGORIA_TALLER));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveCategoriaTaller:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveCategoriaTaller");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveCategoriaTaller");
		
		return response.getBody().getId();	
	}
	
	public static void deleteCategoriaTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_CATEGORIA_TALLER));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteCategoriaTaller:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteCategoriaTaller");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteCategoriaTaller");
	}

	private static final String URI_REQUEST_CREATE_CATEGORIA_TALLER = "createCategoriaTaller";
	
	public static Long createCategoriaTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmparepCategoriaTallerCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_CATEGORIA_TALLER));		
		if(logger.isDebugEnabled())logger.debug("createCategoriaTaller:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.createCategoriaTaller");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.createCategoriaTaller");
		
		return response.getBody().getId();					
	}
	
	
	public static List<SmparepCategoriaTallerApi> findAllCategoriaTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_CATEGORIA_TALLER));		
		if(logger.isDebugEnabled())logger.debug(String.format("findAllCategoriaTaller:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepCategoriaTallerListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepCategoriaTallerListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findAllCategoriaTaller");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findAllCategoriaTaller");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepCategoriaTallerApi>();
		}
		
		return response.getBody().getData();					
	}

	private static final String URI_REQUEST_FIND_MARCA = "findMarca";
	private static final String URI_REQUEST_COUNT_MARCA = "countMarca";
	private static final String URI_REQUEST_FIND_ENTRIES_MARCA = "findEntriesMarca";		
	private static final String URI_REQUEST_SAVE_MARCA = "saveMarca";
	private static final String URI_REQUEST_DELETE_MARCA = "deleteMarca";
	private static final String URI_REQUEST_FIND_ALL_MARCA = "findAllMarca";	
	
	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */

	public static SmparepMarcaApi findMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_MARCA));		
		if(logger.isDebugEnabled())logger.debug(String.format("findMarca:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepMarcaResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepMarcaResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findMarca");
		
		return (SmparepMarcaApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepMarcaApi> findEntriesMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_MARCA));		
		logger.debug("findEntriesMarca:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepMarcaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepMarcaListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countMarca:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countMarca");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepMarcaApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_MARCA));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveMarca:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveMarca");
		
		return response.getBody().getId();	
	}
	
	public static void deleteMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_MARCA));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteMarca:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteMarca");
	}
	
	public static List<SmparepMarcaApi> findAllMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_MARCA));		
		if(logger.isDebugEnabled())logger.debug(String.format("findAllMarca:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepMarcaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepMarcaListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findAllMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findAllMarca");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepMarcaApi>();
		}
		
		return response.getBody().getData();					
	}

	private static final String URI_REQUEST_FIND_SERIE = "findSerie";
	private static final String URI_REQUEST_COUNT_SERIE = "countSerie";
	private static final String URI_REQUEST_FIND_ENTRIES_SERIE = "findEntriesSerie";		
	private static final String URI_REQUEST_SAVE_SERIE = "saveSerie";
	private static final String URI_REQUEST_DELETE_SERIE = "deleteSerie";
	
	/* **********************************************************************
	 * Metodos Serie
	 * ******************************************************************* */

	public static SmparepSerieApi findSerie(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SERIE));		
		if(logger.isDebugEnabled())logger.debug(String.format("findSerie:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSerieResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSerieResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findSerie");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findSerie");
		
		return (SmparepSerieApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepSerieApi> findEntriesSerie(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SERIE));		
		logger.debug("findEntriesSerie:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSerieListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSerieListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countSerie:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countSerie");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countSerie");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveSerie(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepSerieApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SERIE));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveSerie:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveSerie");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveSerie");
		
		return response.getBody().getId();	
	}
	
	public static void deleteSerie(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SERIE));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteSerie:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteSerie");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteSerie");
	}

	private static final String URI_REQUEST_FIND_TIPO_VEHICULO = "findTipoVehiculo";
	private static final String URI_REQUEST_COUNT_TIPO_VEHICULO = "countTipoVehiculo";
	private static final String URI_REQUEST_FIND_ENTRIES_TIPO_VEHICULO = "findEntriesTipoVehiculo";		
	private static final String URI_REQUEST_SAVE_TIPO_VEHICULO = "saveTipoVehiculo";
	private static final String URI_REQUEST_DELETE_TIPO_VEHICULO = "deleteTipoVehiculo";
	private static final String URI_REQUEST_FIND_ALL_TIPO_VEHICULO = "findAllTipoVehiculo";	
	
	/* **********************************************************************
	 * Metodos TipoVehiculo
	 * ******************************************************************* */

	public static SmparepTipoVehiculoApi findTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_TIPO_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findTipoVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepTipoVehiculoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepTipoVehiculoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findTipoVehiculo");
		
		return (SmparepTipoVehiculoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_TIPO_VEHICULO));		
		logger.debug("findEntriesTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepTipoVehiculoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepTipoVehiculoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countTipoVehiculo");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepTipoVehiculoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_TIPO_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveTipoVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveTipoVehiculo");
		
		return response.getBody().getId();	
	}
	
	public static void deleteTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_TIPO_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteTipoVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteTipoVehiculo");
	}
	
	public static List<SmparepTipoVehiculoApi> findAllTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_TIPO_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findAllTipoVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepTipoVehiculoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepTipoVehiculoListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findAllTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findAllTipoVehiculo");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmparepTipoVehiculoApi>();
		}
		
		return response.getBody().getData();					
	}

	private static final String URI_REQUEST_FIND_REPUESTO = "findRepuesto";
	private static final String URI_REQUEST_COUNT_REPUESTO = "countRepuesto";
	private static final String URI_REQUEST_FIND_ENTRIES_REPUESTO = "findEntriesRepuesto";		
	private static final String URI_REQUEST_SAVE_REPUESTO = "saveRepuesto";
	private static final String URI_REQUEST_DELETE_REPUESTO = "deleteRepuesto";
	
	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */

	public static SmparepRepuestoApi findRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_REPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findRepuesto:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findRepuesto");
		
		return (SmparepRepuestoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepRepuestoApi> findEntriesRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_REPUESTO));		
		logger.debug("findEntriesRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countRepuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countRepuesto");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepRepuestoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_REPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveRepuesto:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveRepuesto");
		
		return response.getBody().getId();	
	}
	
	public static void deleteRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_REPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteRepuesto:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteRepuesto");
	}

	private static final String URI_REQUEST_FIND_REPUESTOS_POR_TIPO_VEHICULO = "findRepuestosPorTipoVehiculo";
	private static final String URI_REQUEST_COUNT_REPUESTOS_POR_TIPO_VEHICULO = "countRepuestosPorTipoVehiculo";
	private static final String URI_REQUEST_FIND_ENTRIES_REPUESTOS_POR_TIPO_VEHICULO = "findEntriesRepuestosPorTipoVehiculo";		
	private static final String URI_REQUEST_SAVE_REPUESTOS_POR_TIPO_VEHICULO = "saveRepuestosPorTipoVehiculo";
	private static final String URI_REQUEST_DELETE_REPUESTOS_POR_TIPO_VEHICULO = "deleteRepuestosPorTipoVehiculo";
	
	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo
	 * ******************************************************************* */

	public static SmparepRepuestosPorTipoVehiculoApi findRepuestosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_REPUESTOS_POR_TIPO_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findRepuestosPorTipoVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestosPorTipoVehiculoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestosPorTipoVehiculoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findRepuestosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findRepuestosPorTipoVehiculo");
		
		return (SmparepRepuestosPorTipoVehiculoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_REPUESTOS_POR_TIPO_VEHICULO));		
		logger.debug("findEntriesRepuestosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestosPorTipoVehiculoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestosPorTipoVehiculoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countRepuestosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countRepuestosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countRepuestosPorTipoVehiculo");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveRepuestosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_REPUESTOS_POR_TIPO_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveRepuestosPorTipoVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveRepuestosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveRepuestosPorTipoVehiculo");
		
		return response.getBody().getId();	
	}
	
	public static void deleteRepuestosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_REPUESTOS_POR_TIPO_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteRepuestosPorTipoVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteRepuestosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteRepuestosPorTipoVehiculo");
	}

	private static final String URI_REQUEST_FIND_SERVICIO = "findServicio";
	private static final String URI_REQUEST_COUNT_SERVICIO = "countServicio";
	private static final String URI_REQUEST_FIND_ENTRIES_SERVICIO = "findEntriesServicio";		
	private static final String URI_REQUEST_SAVE_SERVICIO = "saveServicio";
	private static final String URI_REQUEST_DELETE_SERVICIO = "deleteServicio";
	
	/* **********************************************************************
	 * Metodos Servicio
	 * ******************************************************************* */

	public static SmparepServicioApi findServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SERVICIO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findServicio:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServicioResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServicioResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findServicio");
		
		return (SmparepServicioApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepServicioApi> findEntriesServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SERVICIO));		
		logger.debug("findEntriesServicio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServicioListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServicioListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countServicio:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countServicio");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepServicioApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SERVICIO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveServicio:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveServicio");
		
		return response.getBody().getId();	
	}
	
	public static void deleteServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SERVICIO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteServicio:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteServicio");
	}

	private static final String URI_REQUEST_FIND_SERVICIOS_POR_TIPO_VEHICULO = "findServiciosPorTipoVehiculo";
	private static final String URI_REQUEST_COUNT_SERVICIOS_POR_TIPO_VEHICULO = "countServiciosPorTipoVehiculo";
	private static final String URI_REQUEST_FIND_ENTRIES_SERVICIOS_POR_TIPO_VEHICULO = "findEntriesServiciosPorTipoVehiculo";		
	private static final String URI_REQUEST_SAVE_SERVICIOS_POR_TIPO_VEHICULO = "saveServiciosPorTipoVehiculo";
	private static final String URI_REQUEST_DELETE_SERVICIOS_POR_TIPO_VEHICULO = "deleteServiciosPorTipoVehiculo";
	
	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo
	 * ******************************************************************* */

	public static SmparepServiciosPorTipoVehiculoApi findServiciosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SERVICIOS_POR_TIPO_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findServiciosPorTipoVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServiciosPorTipoVehiculoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServiciosPorTipoVehiculoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.findServiciosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.findServiciosPorTipoVehiculo");
		
		return (SmparepServiciosPorTipoVehiculoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SERVICIOS_POR_TIPO_VEHICULO));		
		logger.debug("findEntriesServiciosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServiciosPorTipoVehiculoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServiciosPorTipoVehiculoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countServiciosPorTipoVehiculo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countServiciosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countServiciosPorTipoVehiculo");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveServiciosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SERVICIOS_POR_TIPO_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveServiciosPorTipoVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.saveServiciosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.saveServiciosPorTipoVehiculo");
		
		return response.getBody().getId();	
	}
	
	public static void deleteServiciosPorTipoVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SERVICIOS_POR_TIPO_VEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteServiciosPorTipoVehiculo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.deleteServiciosPorTipoVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.deleteServiciosPorTipoVehiculo");
	}

	private static final String URI_REQUEST_BUSCARREPUESTO = "buscarRepuesto";

	public static List<SmparepRepuestoApi> buscarRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, BuscarRepuestoParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_BUSCARREPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("buscarRepuesto:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestoListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.buscarRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.buscarRepuesto");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_COUNTBUSCARREPUESTO = "countBuscarRepuesto";

	public static Integer countBuscarRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, BuscarRepuestoParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNTBUSCARREPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("countBuscarRepuesto:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IntegerResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IntegerResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countBuscarRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countBuscarRepuesto");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_BUSCARSERVICIO = "buscarServicio";

	public static List<SmparepServicioApi> buscarServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, BuscarServicioParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_BUSCARSERVICIO));		
		if(logger.isDebugEnabled())logger.debug(String.format("buscarServicio:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServicioListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServicioListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.buscarServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.buscarServicio");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_COUNTBUSCARSERVICIO = "countBuscarServicio";

	public static Integer countBuscarServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, BuscarServicioParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNTBUSCARSERVICIO));		
		if(logger.isDebugEnabled())logger.debug(String.format("countBuscarServicio:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IntegerResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IntegerResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.countBuscarServicio");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.countBuscarServicio");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_GETSERVICIOPORCODIGO = "getServicioPorCodigo";

	public static SmparepServicioApi getServicioPorCodigo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, StringParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETSERVICIOPORCODIGO));		
		if(logger.isDebugEnabled())logger.debug(String.format("getServicioPorCodigo:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepServicioResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepServicioResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.getServicioPorCodigo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.getServicioPorCodigo");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_BUSCARSERIESPORMARCA = "buscarSeriesPorMarca";

	public static List<SmparepSerieApi> buscarSeriesPorMarca(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, BuscarSeriesPorMarcaParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_BUSCARSERIESPORMARCA));		
		if(logger.isDebugEnabled())logger.debug(String.format("buscarSeriesPorMarca:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSerieListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSerieListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.buscarSeriesPorMarca");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.buscarSeriesPorMarca");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_BUSCARSUBSISTEMAPORSISTEMA = "buscarSubsistemaPorSistema";

	public static List<SmparepSubsistemaApi> buscarSubsistemaPorSistema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, BuscarSubsistemaPorSistemaParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_BUSCARSUBSISTEMAPORSISTEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("buscarSubsistemaPorSistema:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepSubsistemaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepSubsistemaListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.buscarSubsistemaPorSistema");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.buscarSubsistemaPorSistema");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_GETREPUESTOPORCODIGO = "getRepuestoPorCodigo";

	public static SmparepRepuestoApi getRepuestoPorCodigo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, StringParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETREPUESTOPORCODIGO));		
		if(logger.isDebugEnabled())logger.debug(String.format("getRepuestoPorCodigo:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmparepRepuestoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmparepRepuestoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "repuestos.getRepuestoPorCodigo");
		ApiValidationUtil.checkError(response.getBody(), "repuestos.getRepuestoPorCodigo");
		
		return response.getBody().getData();					
	}
	


}
