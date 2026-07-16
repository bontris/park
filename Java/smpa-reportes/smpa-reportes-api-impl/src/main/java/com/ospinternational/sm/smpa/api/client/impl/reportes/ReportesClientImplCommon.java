package com.ospinternational.sm.smpa.api.client.impl.reportes;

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
import com.ospinternational.sm.smpa.api.response.reportes.SuscripcionesDataResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataTemaResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataTemaListResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataSuscripcionTemaResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataSuscripcionTemaListResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataReportesResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataReportesListResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionListResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataMensajeResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataMensajeListResponse;
import com.ospinternational.sm.smpa.api.response.reportes.GenerarReporteDataResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.GenerarReporteParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.EnviarNotificacionEmailParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.CambiarEstadoNotificacionesParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.ActualizarSuscripcionesParameter;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataReportesApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionesData;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.GenerarReporteData;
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
public class ReportesClientImplCommon {

	/** SLF4j */
	private static final Logger logger = LoggerFactory.getLogger(ReportesClientImplCommon.class);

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

	private static final String URI_REQUEST_FIND_TEMA = "findTema";
	private static final String URI_REQUEST_COUNT_TEMA = "countTema";
	private static final String URI_REQUEST_FIND_ENTRIES_TEMA = "findEntriesTema";		
	private static final String URI_REQUEST_SAVE_TEMA = "saveTema";
	private static final String URI_REQUEST_DELETE_TEMA = "deleteTema";
	
	/* **********************************************************************
	 * Metodos Tema
	 * ******************************************************************* */

	public static SmpadataTemaApi findTema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_TEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("findTema:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpadataTemaResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpadataTemaResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.findTema");
		ApiValidationUtil.checkError(response.getBody(), "reportes.findTema");
		
		return (SmpadataTemaApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpadataTemaApi> findEntriesTema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_TEMA));		
		logger.debug("findEntriesTema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpadataTemaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpadataTemaListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.findEntriesTema");
		ApiValidationUtil.checkError(response.getBody(), "reportes.findEntriesTema");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpadataTemaApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countTema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_TEMA));		
		logger.debug("countTema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.countTema");
		ApiValidationUtil.checkError(response.getBody(), "reportes.countTema");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveTema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpadataTemaApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_TEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveTema:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.saveTema");
		ApiValidationUtil.checkError(response.getBody(), "reportes.saveTema");
		
		return response.getBody().getId();	
	}
	
	public static void deleteTema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_TEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteTema:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.deleteTema");
		ApiValidationUtil.checkError(response.getBody(), "reportes.deleteTema");
	}

	private static final String URI_REQUEST_CREATE_TEMA = "createTema";
	
	public static Long createTema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpadataTemaCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_TEMA));		
		if(logger.isDebugEnabled())logger.debug("createTema:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.createTema");
		ApiValidationUtil.checkError(response.getBody(), "reportes.createTema");
		
		return response.getBody().getId();					
	}
	

	private static final String URI_REQUEST_FIND_SUSCRIPCION_TEMA = "findSuscripcionTema";
	private static final String URI_REQUEST_COUNT_SUSCRIPCION_TEMA = "countSuscripcionTema";
	private static final String URI_REQUEST_FIND_ENTRIES_SUSCRIPCION_TEMA = "findEntriesSuscripcionTema";		
	
	/* **********************************************************************
	 * Metodos SuscripcionTema
	 * ******************************************************************* */

	public static SmpadataSuscripcionTemaApi findSuscripcionTema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SUSCRIPCION_TEMA));		
		if(logger.isDebugEnabled())logger.debug(String.format("findSuscripcionTema:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpadataSuscripcionTemaResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpadataSuscripcionTemaResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.findSuscripcionTema");
		ApiValidationUtil.checkError(response.getBody(), "reportes.findSuscripcionTema");
		
		return (SmpadataSuscripcionTemaApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SUSCRIPCION_TEMA));		
		logger.debug("findEntriesSuscripcionTema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpadataSuscripcionTemaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpadataSuscripcionTemaListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.findEntriesSuscripcionTema");
		ApiValidationUtil.checkError(response.getBody(), "reportes.findEntriesSuscripcionTema");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpadataSuscripcionTemaApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countSuscripcionTema(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_SUSCRIPCION_TEMA));		
		logger.debug("countSuscripcionTema:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.countSuscripcionTema");
		ApiValidationUtil.checkError(response.getBody(), "reportes.countSuscripcionTema");
		
		return response.getBody().getCount();					
	}	

	private static final String URI_REQUEST_FIND_MENSAJE = "findMensaje";
	private static final String URI_REQUEST_COUNT_MENSAJE = "countMensaje";
	private static final String URI_REQUEST_FIND_ENTRIES_MENSAJE = "findEntriesMensaje";		
	private static final String URI_REQUEST_SAVE_MENSAJE = "saveMensaje";
	private static final String URI_REQUEST_DELETE_MENSAJE = "deleteMensaje";
	
	/* **********************************************************************
	 * Metodos Mensaje
	 * ******************************************************************* */

	public static SmpadataMensajeApi findMensaje(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_MENSAJE));		
		if(logger.isDebugEnabled())logger.debug(String.format("findMensaje:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpadataMensajeResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpadataMensajeResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.findMensaje");
		ApiValidationUtil.checkError(response.getBody(), "reportes.findMensaje");
		
		return (SmpadataMensajeApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpadataMensajeApi> findEntriesMensaje(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_MENSAJE));		
		logger.debug("findEntriesMensaje:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpadataMensajeListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpadataMensajeListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.findEntriesMensaje");
		ApiValidationUtil.checkError(response.getBody(), "reportes.findEntriesMensaje");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpadataMensajeApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countMensaje(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_MENSAJE));		
		logger.debug("countMensaje:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.countMensaje");
		ApiValidationUtil.checkError(response.getBody(), "reportes.countMensaje");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveMensaje(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpadataMensajeApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_MENSAJE));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveMensaje:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.saveMensaje");
		ApiValidationUtil.checkError(response.getBody(), "reportes.saveMensaje");
		
		return response.getBody().getId();	
	}
	
	public static void deleteMensaje(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_MENSAJE));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteMensaje:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.deleteMensaje");
		ApiValidationUtil.checkError(response.getBody(), "reportes.deleteMensaje");
	}

	private static final String URI_REQUEST_CREATE_MENSAJE = "createMensaje";
	
	public static Long createMensaje(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpadataMensajeCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_MENSAJE));		
		if(logger.isDebugEnabled())logger.debug("createMensaje:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.createMensaje");
		ApiValidationUtil.checkError(response.getBody(), "reportes.createMensaje");
		
		return response.getBody().getId();					
	}
	

	private static final String URI_REQUEST_FIND_NOTIFICACION = "findNotificacion";
	private static final String URI_REQUEST_COUNT_NOTIFICACION = "countNotificacion";
	private static final String URI_REQUEST_FIND_ENTRIES_NOTIFICACION = "findEntriesNotificacion";		
	private static final String URI_REQUEST_DELETE_NOTIFICACION = "deleteNotificacion";
	
	/* **********************************************************************
	 * Metodos Notificacion
	 * ******************************************************************* */

	public static SmpadataNotificacionApi findNotificacion(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_NOTIFICACION));		
		if(logger.isDebugEnabled())logger.debug(String.format("findNotificacion:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpadataNotificacionResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpadataNotificacionResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.findNotificacion");
		ApiValidationUtil.checkError(response.getBody(), "reportes.findNotificacion");
		
		return (SmpadataNotificacionApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpadataNotificacionApi> findEntriesNotificacion(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_NOTIFICACION));		
		logger.debug("findEntriesNotificacion:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpadataNotificacionListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpadataNotificacionListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.findEntriesNotificacion");
		ApiValidationUtil.checkError(response.getBody(), "reportes.findEntriesNotificacion");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpadataNotificacionApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countNotificacion(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_NOTIFICACION));		
		logger.debug("countNotificacion:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.countNotificacion");
		ApiValidationUtil.checkError(response.getBody(), "reportes.countNotificacion");
		
		return response.getBody().getCount();					
	}	
	
	public static void deleteNotificacion(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_NOTIFICACION));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteNotificacion:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.deleteNotificacion");
		ApiValidationUtil.checkError(response.getBody(), "reportes.deleteNotificacion");
	}

	private static final String URI_REQUEST_FIND_REPORTES = "findReportes";
	private static final String URI_REQUEST_COUNT_REPORTES = "countReportes";
	private static final String URI_REQUEST_FIND_ENTRIES_REPORTES = "findEntriesReportes";		
	private static final String URI_REQUEST_DELETE_REPORTES = "deleteReportes";
	
	/* **********************************************************************
	 * Metodos Reportes
	 * ******************************************************************* */

	public static SmpadataReportesApi findReportes(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_REPORTES));		
		if(logger.isDebugEnabled())logger.debug(String.format("findReportes:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpadataReportesResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpadataReportesResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.findReportes");
		ApiValidationUtil.checkError(response.getBody(), "reportes.findReportes");
		
		return (SmpadataReportesApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpadataReportesApi> findEntriesReportes(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_REPORTES));		
		logger.debug("findEntriesReportes:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpadataReportesListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpadataReportesListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.findEntriesReportes");
		ApiValidationUtil.checkError(response.getBody(), "reportes.findEntriesReportes");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpadataReportesApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countReportes(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_REPORTES));		
		logger.debug("countReportes:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.countReportes");
		ApiValidationUtil.checkError(response.getBody(), "reportes.countReportes");
		
		return response.getBody().getCount();					
	}	
	
	public static void deleteReportes(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_REPORTES));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteReportes:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.deleteReportes");
		ApiValidationUtil.checkError(response.getBody(), "reportes.deleteReportes");
	}

	private static final String URI_REQUEST_CONSULTASUSCRIPCIONESNOTIFICACIONES = "consultaSuscripcionesNotificaciones";

	public static SuscripcionesData consultaSuscripcionesNotificaciones(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, StringParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CONSULTASUSCRIPCIONESNOTIFICACIONES));		
		if(logger.isDebugEnabled())logger.debug(String.format("consultaSuscripcionesNotificaciones:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SuscripcionesDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SuscripcionesDataResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.consultaSuscripcionesNotificaciones");
		ApiValidationUtil.checkError(response.getBody(), "reportes.consultaSuscripcionesNotificaciones");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_ACTUALIZARSUSCRIPCIONES = "actualizarSuscripciones";

	public static void actualizarSuscripciones(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ActualizarSuscripcionesParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_ACTUALIZARSUSCRIPCIONES));		
		if(logger.isDebugEnabled())logger.debug(String.format("actualizarSuscripciones:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.actualizarSuscripciones");
		ApiValidationUtil.checkError(response.getBody(), "reportes.actualizarSuscripciones");
		
							
	}
	


	private static final String URI_REQUEST_CONSULTARNOTIFICACIONES = "consultarNotificaciones";

	public static List<SmpadataNotificacionApi> consultarNotificaciones(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CONSULTARNOTIFICACIONES));		
		if(logger.isDebugEnabled())logger.debug(String.format("consultarNotificaciones:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpadataNotificacionListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpadataNotificacionListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.consultarNotificaciones");
		ApiValidationUtil.checkError(response.getBody(), "reportes.consultarNotificaciones");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_CAMBIARESTADONOTIFICACIONES = "cambiarEstadoNotificaciones";

	public static void cambiarEstadoNotificaciones(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CambiarEstadoNotificacionesParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CAMBIARESTADONOTIFICACIONES));		
		if(logger.isDebugEnabled())logger.debug(String.format("cambiarEstadoNotificaciones:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.cambiarEstadoNotificaciones");
		ApiValidationUtil.checkError(response.getBody(), "reportes.cambiarEstadoNotificaciones");
		
							
	}
	


	private static final String URI_REQUEST_GENERARREPORTE = "generarReporte";

	public static GenerarReporteData generarReporte(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GenerarReporteParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GENERARREPORTE));		
		if(logger.isDebugEnabled())logger.debug(String.format("generarReporte:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<GenerarReporteDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, GenerarReporteDataResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.generarReporte");
		ApiValidationUtil.checkError(response.getBody(), "reportes.generarReporte");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_ENVIARNOTIFICACIONEMAIL = "enviarNotificacionEmail";

	public static void enviarNotificacionEmail(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, EnviarNotificacionEmailParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_ENVIARNOTIFICACIONEMAIL));		
		if(logger.isDebugEnabled())logger.debug(String.format("enviarNotificacionEmail:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "reportes.enviarNotificacionEmail");
		ApiValidationUtil.checkError(response.getBody(), "reportes.enviarNotificacionEmail");
		
							
	}
	


}
