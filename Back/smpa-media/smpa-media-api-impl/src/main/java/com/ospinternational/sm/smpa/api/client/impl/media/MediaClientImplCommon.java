package com.ospinternational.sm.smpa.api.client.impl.media;

import org.springframework.web.client.RestTemplate;
import org.springframework.util.MultiValueMap;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.core.io.Resource;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.apache.commons.io.IOUtils;
import org.apache.commons.codec.binary.Base64;
import java.util.List;
import java.util.ArrayList;
import java.net.URI;
import java.io.OutputStream;
import java.io.IOException;
import java.io.FileOutputStream;
import com.ospinternational.sm.smpa.api.response.media.SmpamedArchivoResponse;
import com.ospinternational.sm.smpa.api.response.media.SmpamedArchivoListResponse;
import com.ospinternational.sm.smpa.api.parameter.media.SmpamedArchivoCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.media.CrearArchivoParameter;
import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.api.response.SmFileDataResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.parameter.SmUploadFileParameter;
import com.ospinternational.sm.api.parameter.SmDownloadFileParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.data.ApiHeader;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase con codigo comun del API utilizando consultas REST 
 * @author OSP International
 *
 */
public class MediaClientImplCommon {

	/** SLF4j */
	private static final Logger logger = LoggerFactory.getLogger(MediaClientImplCommon.class);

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

	private static final String URI_REQUEST_FIND_ARCHIVO = "findArchivo";
	private static final String URI_REQUEST_COUNT_ARCHIVO = "countArchivo";
	private static final String URI_REQUEST_FIND_ENTRIES_ARCHIVO = "findEntriesArchivo";		
	private static final String URI_REQUEST_SAVE_ARCHIVO = "saveArchivo";
	private static final String URI_REQUEST_DELETE_ARCHIVO = "deleteArchivo";
	
	/* **********************************************************************
	 * Metodos Archivo
	 * ******************************************************************* */

	public static SmpamedArchivoApi findArchivo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ARCHIVO));		
		if(logger.isDebugEnabled())logger.debug(String.format("findArchivo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpamedArchivoResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpamedArchivoResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "media.findArchivo");
		ApiValidationUtil.checkError(response.getBody(), "media.findArchivo");
		
		return (SmpamedArchivoApi) response.getBody().getData();				
	}	
	
	
	public static List<SmpamedArchivoApi> findEntriesArchivo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_FIND_ENTRIES_ARCHIVO));		
		logger.debug("findEntriesArchivo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmpamedArchivoListResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmpamedArchivoListResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "media.findEntriesArchivo");
		ApiValidationUtil.checkError(response.getBody(), "media.findEntriesArchivo");
		
		//si no llegan datos crea el objeto sin datos
		if(response.getBody().getData() == null){
			return new ArrayList<SmpamedArchivoApi>();
		}
		
		return response.getBody().getData();					
	}	
	
	public static int countArchivo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, ListPageParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_COUNT_ARCHIVO));		
		logger.debug("countArchivo:"+parameter+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CountResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CountResponse.class);
		logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "media.countArchivo");
		ApiValidationUtil.checkError(response.getBody(), "media.countArchivo");
		
		return response.getBody().getCount();					
	}	
	 
	public static Long saveArchivo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, DataParameter<SmpamedArchivoApi> parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_SAVE_ARCHIVO));		
		if(logger.isDebugEnabled())logger.debug(String.format("saveArchivo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "media.saveArchivo");
		ApiValidationUtil.checkError(response.getBody(), "media.saveArchivo");
		
		return response.getBody().getId();	
	}
	
	public static void deleteArchivo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, LongParameter parameter) throws SmException {
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DELETE_ARCHIVO));		
		if(logger.isDebugEnabled())logger.debug(String.format("deleteArchivo:%s", parameter)+STRING_URI+url);
		
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "media.deleteArchivo");
		ApiValidationUtil.checkError(response.getBody(), "media.deleteArchivo");
	}

	private static final String URI_REQUEST_CREATE_ARCHIVO = "createArchivo";
	
	public static Long createArchivo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmpamedArchivoCreateParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREATE_ARCHIVO));		
		if(logger.isDebugEnabled())logger.debug("createArchivo:"+parameter+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<IdResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, IdResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "media.createArchivo");
		ApiValidationUtil.checkError(response.getBody(), "media.createArchivo");
		
		return response.getBody().getId();					
	}
	

	private static final String URI_REQUEST_CREARARCHIVO = "crearArchivo";

	public static CreateItemData crearArchivo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, CrearArchivoParameter parameter) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CREARARCHIVO));		
		if(logger.isDebugEnabled())logger.debug(String.format("crearArchivo:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<CreateItemDataResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, CreateItemDataResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "media.crearArchivo");
		ApiValidationUtil.checkError(response.getBody(), "media.crearArchivo");
		
		return response.getBody().getData();					
	}
	


	private static final String URI_REQUEST_CARGAARCHIVO = "cargaArchivo";

	public static void cargaArchivo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmUploadFileParameter parameter, MultiValueMap files) throws SmException{
		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_CARGAARCHIVO));		
		if(logger.isDebugEnabled())logger.debug(String.format("cargaArchivo:%s", parameter)+STRING_URI+url);
		 
		HttpHeaders headers = getHttpHeader(user, password, parameter); 
		headers.setContentType(MediaType.MULTIPART_FORM_DATA);
		
		files.add("source", parameter.getHeader().getSource());
		files.add("userId", parameter.getHeader().getUserId());
		files.add("tenantId", parameter.getHeader().getTenantId());
		files.add("apiTraceId", parameter.getHeader().getApiTraceId());
		if(parameter.getOption() != null) files.add("option", parameter.getOption());
		if(parameter.getId() != null) files.add("id", parameter.getId());	
		if(parameter.getPath() != null) files.add("path", parameter.getPath());		
		
		HttpEntity<Object> request = new HttpEntity<Object>(files, headers);
		ResponseEntity<SmBaseResponse> response = restTemplate.exchange(url, HttpMethod.POST, request, SmBaseResponse.class);
		if(logger.isDebugEnabled())logger.debug("Response:"+response.getBody());
		
		//Valida respuesta del API para lanzar Excepciones
		ApiValidationUtil.checkException(response.getBody(), "media.cargaArchivo");
		ApiValidationUtil.checkError(response.getBody(), "media.cargaArchivo");
		
							
	}
	


	private static final String URI_REQUEST_DESCARGAARCHIVO = "descargaArchivo";

	public static SmFileData descargaArchivo(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmDownloadFileParameter parameter) throws SmException{

		/** SE CREA URL PARA REALIZAR LA PETICION */
		String pathUrl = "";
		if(parameter.getOption() != null) pathUrl +=  "/" + parameter.getOption();
		if(parameter.getId() != null) pathUrl +=  "/" + parameter.getId();
		pathUrl +=  "?";
		if(parameter.getPath() != null) pathUrl += "&path="+parameter.getPath();
		pathUrl += "&tenantId="+parameter.getHeader().getTenantId();
		pathUrl += "&userId="+parameter.getHeader().getUserId();
		pathUrl += "&source="+parameter.getHeader().getSource();
		pathUrl += "&apiTraceId="+parameter.getHeader().getApiTraceId();

		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DESCARGAARCHIVO + pathUrl));		
		if(logger.isDebugEnabled())logger.debug(String.format("descargaArchivo:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<Resource> response = restTemplate.exchange(url, HttpMethod.GET, request, Resource.class);
		
		SmFileData smFileData = null;
		OutputStream output = null;
		String error = null;		
		try {
			/** VERIFICA QUE EL ARCHIVO HAYA RETORNADO */
			if(response.getStatusCode() == HttpStatus.OK) {
				/** CREO UN ARCHIVO, EN ESTE CASO SE QUEMO LA URL PARA SABER EN DONDE DESCARGAR LA IMG Y SE LE CONTATENA EL NOMBRE DEL ARCHIVO */ 
				output = new FileOutputStream(parameter.getDownloadedFilePath());
				/** PERMITE CONVERTIR EL HILO DEL ARCHIVO EN BIT PARA ESCRIBIRLO*/
				output.write(IOUtils.toByteArray( response.getBody().getInputStream() ));	
				
				smFileData = new SmFileData();
				smFileData.setFilePath(parameter.getDownloadedFilePath());				
			}else{
				logger.error("Servicio estado:" + response.getStatusCode());
				throw new SmException(SmExceptionCodes.UNKNOWN_ERROR, "Servicio responde con error: "+response.getStatusCode());			
			}
		} catch (Exception e) {
			logger.error("Error en el metodo download descargaArchivo: " + e);
			error = e.getMessage();
		} finally {
			if(output!=null) {
				try {
					output.close();
				} catch (IOException e) {
					logger.error("Error cerrando stream. metodo download descargaArchivo: " + e);
				}				
			}
		}
		
		if(error!= null) {
			throw new SmException(SmExceptionCodes.UNKNOWN_ERROR, error);
		}
		return smFileData;					
	}
	


	private static final String URI_REQUEST_DESCARGAARCHIVOPUBLICO = "public/descargaArchivoPublico";

	public static SmFileData descargaArchivoPublico(RestTemplate restTemplate, Boolean isSslEnabled, String host, Integer port, String user, String password, String urlPathPref, SmDownloadFileParameter parameter) throws SmException{

		/** SE CREA URL PARA REALIZAR LA PETICION */
		String pathUrl = "";
		if(parameter.getOption() != null) pathUrl +=  "/" + parameter.getOption();
		if(parameter.getId() != null) pathUrl +=  "/" + parameter.getId();
		pathUrl +=  "?";
		if(parameter.getPath() != null) pathUrl += "&path="+parameter.getPath();
		pathUrl += "&tenantId="+parameter.getHeader().getTenantId();
		pathUrl += "&userId="+parameter.getHeader().getUserId();
		pathUrl += "&source="+parameter.getHeader().getSource();
		pathUrl += "&apiTraceId="+parameter.getHeader().getApiTraceId();

		String URI_PROTOCOL = (isSslEnabled) ? HTTPS : HTTP;
		URI url = URI.create(String.format(STRING_FORMAT, URI_PROTOCOL, host, port.toString(), urlPathPref, URI_REQUEST_DESCARGAARCHIVOPUBLICO + pathUrl));		
		if(logger.isDebugEnabled())logger.debug(String.format("descargaArchivoPublico:%s", parameter)+STRING_URI+url);
		 
		HttpEntity<Object> request = new HttpEntity<Object>(parameter, getHttpHeader(user, password, parameter));
		ResponseEntity<Resource> response = restTemplate.exchange(url, HttpMethod.GET, request, Resource.class);
		
		SmFileData smFileData = null;
		OutputStream output = null;
		String error = null;		
		try {
			/** VERIFICA QUE EL ARCHIVO HAYA RETORNADO */
			if(response.getStatusCode() == HttpStatus.OK) {
				/** CREO UN ARCHIVO, EN ESTE CASO SE QUEMO LA URL PARA SABER EN DONDE DESCARGAR LA IMG Y SE LE CONTATENA EL NOMBRE DEL ARCHIVO */ 
				output = new FileOutputStream(parameter.getDownloadedFilePath());
				/** PERMITE CONVERTIR EL HILO DEL ARCHIVO EN BIT PARA ESCRIBIRLO*/
				output.write(IOUtils.toByteArray( response.getBody().getInputStream() ));	
				
				smFileData = new SmFileData();
				smFileData.setFilePath(parameter.getDownloadedFilePath());				
			}else{
				logger.error("Servicio estado:" + response.getStatusCode());
				throw new SmException(SmExceptionCodes.UNKNOWN_ERROR, "Servicio responde con error: "+response.getStatusCode());			
			}
		} catch (Exception e) {
			logger.error("Error en el metodo download descargaArchivoPublico: " + e);
			error = e.getMessage();
		} finally {
			if(output!=null) {
				try {
					output.close();
				} catch (IOException e) {
					logger.error("Error cerrando stream. metodo download descargaArchivoPublico: " + e);
				}				
			}
		}
		
		if(error!= null) {
			throw new SmException(SmExceptionCodes.UNKNOWN_ERROR, error);
		}
		return smFileData;					
	}
	


}
