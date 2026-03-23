package com.ospinternational.sm.smpa.api.client.impl.ot;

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
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTipoMantenimientoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTipoMantenimientoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotPresupuestoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotPresupuestoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotOrdenTrabajoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotOrdenTrabajoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioSalidaResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioSalidaListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioIngresoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioIngresoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotContratoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotContratoListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotTallerCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotEntidadCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetTrazabilidadOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetServiciosOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetRepuestosOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetDataTableroControlParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.EditarOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearSalidaParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearIngresoParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ConsultarContratosParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CargaMasivaFacturasParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarServicioParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarRepuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarPresupuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarDatosVehiculoParameter;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTipoMantenimientoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotContratoApi;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.api.response.ValidationFieldResponse;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.api.response.SmDashboardDataResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.response.ComboItemListResponse;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.data.SmDashboardData;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.data.ComboItem;
import com.ospinternational.sm.api.data.ApiHeader;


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
	private static final Logger logger = LoggerFactory.getLogger(OtClientImplCommon.class);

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

	private static final String URI_REQUEST_FIND_ORDEN_TRABAJO = "findOrdenTrabajo";
	private static final String URI_REQUEST_COUNT_ORDEN_TRABAJO = "countOrdenTrabajo";
	private static final String URI_REQUEST_FIND_ENTRIES_ORDEN_TRABAJO = "findEntriesOrdenTrabajo";		
	private static final String URI_REQUEST_VALIDATEFIELD_ORDEN_TRABAJO = "validateFieldOrdenTrabajo";
	
	/* **********************************************************************
	 * Metodos OrdenTrabajo
	 * ******************************************************************* */

	public static SmpaotOrdenTrabajoApi findOrdenTrabajo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ORDEN_TRABAJO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findOrdenTrabajo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotOrdenTrabajoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotOrdenTrabajoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findOrdenTrabajo");
		ApiValidationUtil.checkError(response.getBody(), "ot.findOrdenTrabajo");
		
		return (SmpaotOrdenTrabajoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_ORDEN_TRABAJO));		
		logger.debug("findEntriesOrdenTrabajo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotOrdenTrabajoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotOrdenTrabajoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countOrdenTrabajo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countOrdenTrabajo");
		ApiValidationUtil.checkError(response.getBody(), "ot.countOrdenTrabajo");
		
		return response.getBody().getCount();					
	}	
	
	public static ValidationField validateFieldOrdenTrabajo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ValidateFieldParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_VALIDATEFIELD_ORDEN_TRABAJO));		
		if(logger.isDebugEnabled())logger.debug(String.format("validateFieldOrdenTrabajo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<ValidationFieldResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, ValidationFieldResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.validateFieldOrdenTrabajo");
		ApiValidationUtil.checkError(response.getBody(), "ot.validateFieldOrdenTrabajo");
		
		return response.getBody().getData();	
	}	

	private static final String URI_REQUEST_FIND_ENTIDAD = "findEntidad";
	private static final String URI_REQUEST_COUNT_ENTIDAD = "countEntidad";
	private static final String URI_REQUEST_FIND_ENTRIES_ENTIDAD = "findEntriesEntidad";		
	private static final String URI_REQUEST_SAVE_ENTIDAD = "saveEntidad";
	private static final String URI_REQUEST_DELETE_ENTIDAD = "deleteEntidad";
	private static final String URI_REQUEST_FIND_ALL_ENTIDAD = "findAllEntidad";	
	
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */

	public static SmpaotEntidadApi findEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTIDAD));		
		if(logger.isDebugEnabled())logger.debug(String.format("findEntidad:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotEntidadResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotEntidadResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntidad");
		
		return (SmpaotEntidadApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotEntidadApi> findEntriesEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_ENTIDAD));		
		logger.debug("findEntriesEntidad:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotEntidadListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotEntidadListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countEntidad:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.countEntidad");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotEntidadApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_ENTIDAD));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveEntidad:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveEntidad");
		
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
		ApiValidationUtil.checkException(response.getBody(), "ot.deleteEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.deleteEntidad");
	}

	private static final String URI_REQUEST_CREATE_ENTIDAD = "createEntidad";
	
	public static Long createEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpaotEntidadCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_ENTIDAD));		
		if(logger.isDebugEnabled())logger.debug("createEntidad:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.createEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.createEntidad");
		
		return response.getBody().getId();					
	}
	
	
	public static List<SmpaotEntidadApi> findAllEntidad(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_ENTIDAD));		
		if(logger.isDebugEnabled())logger.debug(String.format("findAllEntidad:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotEntidadListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotEntidadListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findAllEntidad");
		ApiValidationUtil.checkError(response.getBody(), "ot.findAllEntidad");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotEntidadApi>();
		}
		
		return response.getBody().getData();					
	}

	private static final String URI_REQUEST_FIND_TALLER = "findTaller";
	private static final String URI_REQUEST_COUNT_TALLER = "countTaller";
	private static final String URI_REQUEST_FIND_ENTRIES_TALLER = "findEntriesTaller";		
	private static final String URI_REQUEST_SAVE_TALLER = "saveTaller";
	private static final String URI_REQUEST_DELETE_TALLER = "deleteTaller";
	private static final String URI_REQUEST_FIND_ALL_TALLER = "findAllTaller";	
	
	/* **********************************************************************
	 * Metodos Taller
	 * ******************************************************************* */

	public static SmpaotTallerApi findTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_TALLER));		
		if(logger.isDebugEnabled())logger.debug(String.format("findTaller:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTallerResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTallerResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.findTaller");
		
		return (SmpaotTallerApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotTallerApi> findEntriesTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_TALLER));		
		logger.debug("findEntriesTaller:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTallerListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTallerListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countTaller:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.countTaller");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotTallerApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_TALLER));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveTaller:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveTaller");
		
		return response.getBody().getId();	
	}
	
	public static void deleteTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_TALLER));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteTaller:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.deleteTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.deleteTaller");
	}

	private static final String URI_REQUEST_CREATE_TALLER = "createTaller";
	
	public static Long createTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpaotTallerCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_TALLER));		
		if(logger.isDebugEnabled())logger.debug("createTaller:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.createTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.createTaller");
		
		return response.getBody().getId();					
	}
	
	
	public static List<SmpaotTallerApi> findAllTaller(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_TALLER));		
		if(logger.isDebugEnabled())logger.debug(String.format("findAllTaller:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTallerListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTallerListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findAllTaller");
		ApiValidationUtil.checkError(response.getBody(), "ot.findAllTaller");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotTallerApi>();
		}
		
		return response.getBody().getData();					
	}

	private static final String URI_REQUEST_FIND_TIPO_MANTENIMIENTO = "findTipoMantenimiento";
	private static final String URI_REQUEST_COUNT_TIPO_MANTENIMIENTO = "countTipoMantenimiento";
	private static final String URI_REQUEST_FIND_ENTRIES_TIPO_MANTENIMIENTO = "findEntriesTipoMantenimiento";		
	private static final String URI_REQUEST_SAVE_TIPO_MANTENIMIENTO = "saveTipoMantenimiento";
	private static final String URI_REQUEST_DELETE_TIPO_MANTENIMIENTO = "deleteTipoMantenimiento";
	private static final String URI_REQUEST_FIND_ALL_TIPO_MANTENIMIENTO = "findAllTipoMantenimiento";	
	
	/* **********************************************************************
	 * Metodos TipoMantenimiento
	 * ******************************************************************* */

	public static SmpaotTipoMantenimientoApi findTipoMantenimiento(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_TIPO_MANTENIMIENTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findTipoMantenimiento:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTipoMantenimientoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTipoMantenimientoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findTipoMantenimiento");
		ApiValidationUtil.checkError(response.getBody(), "ot.findTipoMantenimiento");
		
		return (SmpaotTipoMantenimientoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotTipoMantenimientoApi> findEntriesTipoMantenimiento(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_TIPO_MANTENIMIENTO));		
		logger.debug("findEntriesTipoMantenimiento:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTipoMantenimientoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTipoMantenimientoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntriesTipoMantenimiento");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntriesTipoMantenimiento");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotTipoMantenimientoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countTipoMantenimiento(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_TIPO_MANTENIMIENTO));		
		logger.debug("countTipoMantenimiento:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countTipoMantenimiento");
		ApiValidationUtil.checkError(response.getBody(), "ot.countTipoMantenimiento");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveTipoMantenimiento(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotTipoMantenimientoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_TIPO_MANTENIMIENTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveTipoMantenimiento:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveTipoMantenimiento");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveTipoMantenimiento");
		
		return response.getBody().getId();	
	}
	
	public static void deleteTipoMantenimiento(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_TIPO_MANTENIMIENTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteTipoMantenimiento:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.deleteTipoMantenimiento");
		ApiValidationUtil.checkError(response.getBody(), "ot.deleteTipoMantenimiento");
	}
	
	public static List<SmpaotTipoMantenimientoApi> findAllTipoMantenimiento(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_TIPO_MANTENIMIENTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findAllTipoMantenimiento:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTipoMantenimientoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTipoMantenimientoListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findAllTipoMantenimiento");
		ApiValidationUtil.checkError(response.getBody(), "ot.findAllTipoMantenimiento");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotTipoMantenimientoApi>();
		}
		
		return response.getBody().getData();					
	}

	private static final String URI_REQUEST_FIND_TRAZABILIDAD_OT = "findTrazabilidadOt";
	private static final String URI_REQUEST_COUNT_TRAZABILIDAD_OT = "countTrazabilidadOt";
	private static final String URI_REQUEST_FIND_ENTRIES_TRAZABILIDAD_OT = "findEntriesTrazabilidadOt";		
	
	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */

	public static SmpaotTrazabilidadOtApi findTrazabilidadOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_TRAZABILIDAD_OT));		
		if(logger.isDebugEnabled())logger.debug(String.format("findTrazabilidadOt:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTrazabilidadOtResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTrazabilidadOtResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findTrazabilidadOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.findTrazabilidadOt");
		
		return (SmpaotTrazabilidadOtApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_TRAZABILIDAD_OT));		
		logger.debug("findEntriesTrazabilidadOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTrazabilidadOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTrazabilidadOtListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countTrazabilidadOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countTrazabilidadOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.countTrazabilidadOt");
		
		return response.getBody().getCount();					
	}	

	private static final String URI_REQUEST_FIND_FORMULARIO_INGRESO = "findFormularioIngreso";
	private static final String URI_REQUEST_COUNT_FORMULARIO_INGRESO = "countFormularioIngreso";
	private static final String URI_REQUEST_FIND_ENTRIES_FORMULARIO_INGRESO = "findEntriesFormularioIngreso";		
	private static final String URI_REQUEST_SAVE_FORMULARIO_INGRESO = "saveFormularioIngreso";
	
	/* **********************************************************************
	 * Metodos FormularioIngreso
	 * ******************************************************************* */

	public static SmpaotFormularioIngresoApi findFormularioIngreso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_FORMULARIO_INGRESO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findFormularioIngreso:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotFormularioIngresoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotFormularioIngresoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findFormularioIngreso");
		ApiValidationUtil.checkError(response.getBody(), "ot.findFormularioIngreso");
		
		return (SmpaotFormularioIngresoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_FORMULARIO_INGRESO));		
		logger.debug("findEntriesFormularioIngreso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotFormularioIngresoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotFormularioIngresoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countFormularioIngreso:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countFormularioIngreso");
		ApiValidationUtil.checkError(response.getBody(), "ot.countFormularioIngreso");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveFormularioIngreso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotFormularioIngresoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_FORMULARIO_INGRESO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveFormularioIngreso:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveFormularioIngreso");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveFormularioIngreso");
		
		return response.getBody().getId();	
	}

	private static final String URI_REQUEST_FIND_FORMULARIO_SALIDA = "findFormularioSalida";
	private static final String URI_REQUEST_COUNT_FORMULARIO_SALIDA = "countFormularioSalida";
	private static final String URI_REQUEST_FIND_ENTRIES_FORMULARIO_SALIDA = "findEntriesFormularioSalida";		
	private static final String URI_REQUEST_SAVE_FORMULARIO_SALIDA = "saveFormularioSalida";
	
	/* **********************************************************************
	 * Metodos FormularioSalida
	 * ******************************************************************* */

	public static SmpaotFormularioSalidaApi findFormularioSalida(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_FORMULARIO_SALIDA));		
		if(logger.isDebugEnabled())logger.debug(String.format("findFormularioSalida:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotFormularioSalidaResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotFormularioSalidaResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findFormularioSalida");
		ApiValidationUtil.checkError(response.getBody(), "ot.findFormularioSalida");
		
		return (SmpaotFormularioSalidaApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_FORMULARIO_SALIDA));		
		logger.debug("findEntriesFormularioSalida:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotFormularioSalidaListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotFormularioSalidaListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countFormularioSalida:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countFormularioSalida");
		ApiValidationUtil.checkError(response.getBody(), "ot.countFormularioSalida");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveFormularioSalida(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotFormularioSalidaApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_FORMULARIO_SALIDA));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveFormularioSalida:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveFormularioSalida");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveFormularioSalida");
		
		return response.getBody().getId();	
	}

	private static final String URI_REQUEST_FIND_REPUESTOS_OT = "findRepuestosOt";
	private static final String URI_REQUEST_COUNT_REPUESTOS_OT = "countRepuestosOt";
	private static final String URI_REQUEST_FIND_ENTRIES_REPUESTOS_OT = "findEntriesRepuestosOt";		
	private static final String URI_REQUEST_SAVE_REPUESTOS_OT = "saveRepuestosOt";
	private static final String URI_REQUEST_DELETE_REPUESTOS_OT = "deleteRepuestosOt";
	
	/* **********************************************************************
	 * Metodos RepuestosOt
	 * ******************************************************************* */

	public static SmpaotRepuestosOtApi findRepuestosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_REPUESTOS_OT));		
		if(logger.isDebugEnabled())logger.debug(String.format("findRepuestosOt:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotRepuestosOtResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotRepuestosOtResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findRepuestosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.findRepuestosOt");
		
		return (SmpaotRepuestosOtApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotRepuestosOtApi> findEntriesRepuestosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_REPUESTOS_OT));		
		logger.debug("findEntriesRepuestosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotRepuestosOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotRepuestosOtListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countRepuestosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countRepuestosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.countRepuestosOt");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveRepuestosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotRepuestosOtApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_REPUESTOS_OT));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveRepuestosOt:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveRepuestosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveRepuestosOt");
		
		return response.getBody().getId();	
	}
	
	public static void deleteRepuestosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_REPUESTOS_OT));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteRepuestosOt:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.deleteRepuestosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.deleteRepuestosOt");
	}

	private static final String URI_REQUEST_FIND_SERVICIOS_OT = "findServiciosOt";
	private static final String URI_REQUEST_COUNT_SERVICIOS_OT = "countServiciosOt";
	private static final String URI_REQUEST_FIND_ENTRIES_SERVICIOS_OT = "findEntriesServiciosOt";		
	private static final String URI_REQUEST_SAVE_SERVICIOS_OT = "saveServiciosOt";
	private static final String URI_REQUEST_DELETE_SERVICIOS_OT = "deleteServiciosOt";
	
	/* **********************************************************************
	 * Metodos ServiciosOt
	 * ******************************************************************* */

	public static SmpaotServiciosOtApi findServiciosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_SERVICIOS_OT));		
		if(logger.isDebugEnabled())logger.debug(String.format("findServiciosOt:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotServiciosOtResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotServiciosOtResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findServiciosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.findServiciosOt");
		
		return (SmpaotServiciosOtApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotServiciosOtApi> findEntriesServiciosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_SERVICIOS_OT));		
		logger.debug("findEntriesServiciosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotServiciosOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotServiciosOtListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countServiciosOt:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countServiciosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.countServiciosOt");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveServiciosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotServiciosOtApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_SERVICIOS_OT));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveServiciosOt:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveServiciosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveServiciosOt");
		
		return response.getBody().getId();	
	}
	
	public static void deleteServiciosOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_SERVICIOS_OT));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteServiciosOt:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.deleteServiciosOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.deleteServiciosOt");
	}

	private static final String URI_REQUEST_FIND_CONTRATO = "findContrato";
	private static final String URI_REQUEST_COUNT_CONTRATO = "countContrato";
	private static final String URI_REQUEST_FIND_ENTRIES_CONTRATO = "findEntriesContrato";		
	private static final String URI_REQUEST_SAVE_CONTRATO = "saveContrato";
	private static final String URI_REQUEST_DELETE_CONTRATO = "deleteContrato";
	private static final String URI_REQUEST_FIND_ALL_CONTRATO = "findAllContrato";	
	
	/* **********************************************************************
	 * Metodos Contrato
	 * ******************************************************************* */

	public static SmpaotContratoApi findContrato(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_CONTRATO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findContrato:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotContratoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotContratoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findContrato");
		ApiValidationUtil.checkError(response.getBody(), "ot.findContrato");
		
		return (SmpaotContratoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotContratoApi> findEntriesContrato(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_CONTRATO));		
		logger.debug("findEntriesContrato:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotContratoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotContratoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findEntriesContrato");
		ApiValidationUtil.checkError(response.getBody(), "ot.findEntriesContrato");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotContratoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countContrato(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_CONTRATO));		
		logger.debug("countContrato:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countContrato");
		ApiValidationUtil.checkError(response.getBody(), "ot.countContrato");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveContrato(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotContratoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_CONTRATO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveContrato:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.saveContrato");
		ApiValidationUtil.checkError(response.getBody(), "ot.saveContrato");
		
		return response.getBody().getId();	
	}
	
	public static void deleteContrato(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_CONTRATO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteContrato:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.deleteContrato");
		ApiValidationUtil.checkError(response.getBody(), "ot.deleteContrato");
	}
	
	public static List<SmpaotContratoApi> findAllContrato(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmBaseParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ALL_CONTRATO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findAllContrato:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotContratoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotContratoListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findAllContrato");
		ApiValidationUtil.checkError(response.getBody(), "ot.findAllContrato");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpaotContratoApi>();
		}
		
		return response.getBody().getData();					
	}

	private static final String URI_REQUEST_FIND_PRESUPUESTO = "findPresupuesto";
	private static final String URI_REQUEST_COUNT_PRESUPUESTO = "countPresupuesto";
	private static final String URI_REQUEST_FIND_ENTRIES_PRESUPUESTO = "findEntriesPresupuesto";		
	private static final String URI_REQUEST_SAVE_PRESUPUESTO = "savePresupuesto";
	private static final String URI_REQUEST_DELETE_PRESUPUESTO = "deletePresupuesto";
	
	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */

	public static SmpaotPresupuestoApi findPresupuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_PRESUPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findPresupuesto:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotPresupuestoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotPresupuestoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.findPresupuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.findPresupuesto");
		
		return (SmpaotPresupuestoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpaotPresupuestoApi> findEntriesPresupuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_PRESUPUESTO));		
		logger.debug("findEntriesPresupuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotPresupuestoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotPresupuestoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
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
		logger.debug("countPresupuesto:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.countPresupuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.countPresupuesto");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long savePresupuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpaotPresupuestoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_PRESUPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("savePresupuesto:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.savePresupuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.savePresupuesto");
		
		return response.getBody().getId();	
	}
	
	public static void deletePresupuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_PRESUPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deletePresupuesto:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.deletePresupuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.deletePresupuesto");
	}

	private static final String URI_REQUEST_CREAROT = "crearOT";

	public static CreateItemData crearOT(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CrearOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREAROT));		
		if(logger.isDebugEnabled())logger.debug(String.format("crearOT:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.crearOT");
		ApiValidationUtil.checkError(response.getBody(), "ot.crearOT");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_EDITAROT = "editarOt";

	public static void editarOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, EditarOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_EDITAROT));		
		if(logger.isDebugEnabled())logger.debug(String.format("editarOt:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.editarOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.editarOt");
		
							
	}
	


	private static final String URI_REQUEST_ACTUALIZAROT = "actualizarOT";

	public static CreateItemData actualizarOT(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ActualizarOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_ACTUALIZAROT));		
		if(logger.isDebugEnabled())logger.debug(String.format("actualizarOT:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.actualizarOT");
		ApiValidationUtil.checkError(response.getBody(), "ot.actualizarOT");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_CREARINGRESO = "crearIngreso";

	public static CreateItemData crearIngreso(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CrearIngresoParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREARINGRESO));		
		if(logger.isDebugEnabled())logger.debug(String.format("crearIngreso:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.crearIngreso");
		ApiValidationUtil.checkError(response.getBody(), "ot.crearIngreso");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_AGREGARREPUESTO = "agregarRepuesto";

	public static CreateItemData agregarRepuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, AgregarRepuestoParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_AGREGARREPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("agregarRepuesto:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.agregarRepuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.agregarRepuesto");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_AGREGARSERVICIO = "agregarServicio";

	public static CreateItemData agregarServicio(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, AgregarServicioParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_AGREGARSERVICIO));		
		if(logger.isDebugEnabled())logger.debug(String.format("agregarServicio:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.agregarServicio");
		ApiValidationUtil.checkError(response.getBody(), "ot.agregarServicio");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_CREARSALIDA = "crearSalida";

	public static CreateItemData crearSalida(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CrearSalidaParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREARSALIDA));		
		if(logger.isDebugEnabled())logger.debug(String.format("crearSalida:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.crearSalida");
		ApiValidationUtil.checkError(response.getBody(), "ot.crearSalida");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_GETTRAZABILIDADOT = "getTrazabilidadOt";

	public static List<SmpaotTrazabilidadOtApi> getTrazabilidadOt(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GetTrazabilidadOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETTRAZABILIDADOT));		
		if(logger.isDebugEnabled())logger.debug(String.format("getTrazabilidadOt:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotTrazabilidadOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotTrazabilidadOtListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.getTrazabilidadOt");
		ApiValidationUtil.checkError(response.getBody(), "ot.getTrazabilidadOt");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_GETREPUESTOSOT = "getRepuestosOT";

	public static List<SmpaotRepuestosOtApi> getRepuestosOT(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GetRepuestosOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETREPUESTOSOT));		
		if(logger.isDebugEnabled())logger.debug(String.format("getRepuestosOT:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotRepuestosOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotRepuestosOtListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.getRepuestosOT");
		ApiValidationUtil.checkError(response.getBody(), "ot.getRepuestosOT");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_GETSERVICIOSOT = "getServiciosOT";

	public static List<SmpaotServiciosOtApi> getServiciosOT(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GetServiciosOtParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETSERVICIOSOT));		
		if(logger.isDebugEnabled())logger.debug(String.format("getServiciosOT:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotServiciosOtListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotServiciosOtListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.getServiciosOT");
		ApiValidationUtil.checkError(response.getBody(), "ot.getServiciosOT");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_GETNUEVOSESTADOVALIDOS = "getNuevosEstadoValidos";

	public static List<ComboItem> getNuevosEstadoValidos(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETNUEVOSESTADOVALIDOS));		
		if(logger.isDebugEnabled())logger.debug(String.format("getNuevosEstadoValidos:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<ComboItemListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, ComboItemListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.getNuevosEstadoValidos");
		ApiValidationUtil.checkError(response.getBody(), "ot.getNuevosEstadoValidos");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_GETDATATABLEROCONTROL = "getDataTableroControl";

	public static SmDashboardData getDataTableroControl(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, GetDataTableroControlParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_GETDATATABLEROCONTROL));		
		if(logger.isDebugEnabled())logger.debug(String.format("getDataTableroControl:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmDashboardDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmDashboardDataResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.getDataTableroControl");
		ApiValidationUtil.checkError(response.getBody(), "ot.getDataTableroControl");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_CARGAMASIVAFACTURAS = "cargaMasivaFacturas";

	public static String cargaMasivaFacturas(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CargaMasivaFacturasParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CARGAMASIVAFACTURAS));		
		if(logger.isDebugEnabled())logger.debug(String.format("cargaMasivaFacturas:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<StringResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, StringResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.cargaMasivaFacturas");
		ApiValidationUtil.checkError(response.getBody(), "ot.cargaMasivaFacturas");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_ACTUALIZARDATOSVEHICULO = "actualizarDatosVehiculo";

	public static void actualizarDatosVehiculo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ActualizarDatosVehiculoParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_ACTUALIZARDATOSVEHICULO));		
		if(logger.isDebugEnabled())logger.debug(String.format("actualizarDatosVehiculo:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.actualizarDatosVehiculo");
		ApiValidationUtil.checkError(response.getBody(), "ot.actualizarDatosVehiculo");
		
							
	}
	


	private static final String URI_REQUEST_CONSULTARCONTRATOS = "consultarContratos";

	public static List<SmpaotContratoApi> consultarContratos(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ConsultarContratosParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CONSULTARCONTRATOS));		
		if(logger.isDebugEnabled())logger.debug(String.format("consultarContratos:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpaotContratoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpaotContratoListResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.consultarContratos");
		ApiValidationUtil.checkError(response.getBody(), "ot.consultarContratos");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_ACTUALIZAPRESUPUESTO = "actualizaPresupuesto";

	public static void actualizaPresupuesto(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ActualizarPresupuestoParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_ACTUALIZAPRESUPUESTO));		
		if(logger.isDebugEnabled())logger.debug(String.format("actualizaPresupuesto:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "ot.actualizaPresupuesto");
		ApiValidationUtil.checkError(response.getBody(), "ot.actualizaPresupuesto");
		
							
	}
	


}
