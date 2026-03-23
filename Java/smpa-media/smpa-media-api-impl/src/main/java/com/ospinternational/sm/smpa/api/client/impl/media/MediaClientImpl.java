package com.ospinternational.sm.smpa.api.client.impl.media;

import java.util.List;
import java.util.concurrent.Future;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.AsyncRestTemplate;
import org.springframework.web.client.RestTemplate;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import org.springframework.util.MultiValueMap;

import com.ospinternational.sm.api.client.impl.SmBaseApiClientRestImpl;
import com.ospinternational.sm.api.exception.SmApiException;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.smpa.api.client.media.MediaClient;


import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;
import com.ospinternational.sm.smpa.api.parameter.media.SmpamedArchivoCreateParameter;

import com.ospinternational.sm.smpa.api.parameter.media.CrearArchivoParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.api.parameter.SmUploadFileParameter;
import com.ospinternational.sm.api.parameter.SmDownloadFileParameter;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.api.response.SmFileDataResponse;
import com.ospinternational.sm.api.parameter.SmDownloadFileParameter;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.api.response.SmFileDataResponse;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Implementacion simple de la interfaz API para MediaClient
 * @author OSP International
 *
 */
 @Component
public class MediaClientImpl extends SmBaseApiClientRestImpl  implements  MediaClient{

    @Autowired
    private RestTemplate smRestTemplate;

	/**
	 * Obtiene la instancia del RestTemplate para realizar peticiones Web-Service tipo REST
	 * @return
	 */
	private RestTemplate getRestTemplate(){
	    return smRestTemplate;				
	}
	
	/**
	 * Setea la instancia del RestTemplate para realizar peticiones Web-Service tipo REST
	 * Normalmente restTemplate es un bean y no requiere ser seteado
	 * Este metodo se utiliza cuando no se tiene el bean de Spring inicializado
	 */
	public void setSmRestTemplate(RestTemplate restTemplate){
	    this.smRestTemplate = restTemplate;				
	}	
	
	private AsyncRestTemplate getAsyncRestTemplate(){		
	    return new AsyncRestTemplate();				
	}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Archivo 
	 * ******************************************************************* */
	
	@Override
	public SmpamedArchivoApi findArchivo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findArchivo:"+parameter);
		try {
			return MediaClientImplCommon.findArchivo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countArchivo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countArchivo"+parameter);
		try {
			return MediaClientImplCommon.countArchivo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpamedArchivoApi> findEntriesArchivo(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesArchivo:"+parameter);
		try {
			return MediaClientImplCommon.findEntriesArchivo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveArchivo(DataParameter<SmpamedArchivoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveArchivo:"+parameter);
		try {
			return MediaClientImplCommon.saveArchivo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteArchivo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteArchivo:"+parameter);
		try {
			MediaClientImplCommon.deleteArchivo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	

	@Override
	public Long createArchivo(SmpamedArchivoCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createArchivo:"+parameter);
		try {
			return MediaClientImplCommon.createArchivo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public CreateItemData crearArchivo(CrearArchivoParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("crearArchivo:"+parameter);
		try {
			return  MediaClientImplCommon.crearArchivo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public void cargaArchivo(SmUploadFileParameter parameter, MultiValueMap<String, Object> files) throws SmApiException, SmException {
		if(isInfo)logger.info("cargaArchivo:"+parameter);
		try {
			MediaClientImplCommon.cargaArchivo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter, files);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public SmFileData descargaArchivo(SmDownloadFileParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("descargaArchivo:"+parameter);
		try {
			return  MediaClientImplCommon.descargaArchivo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public SmFileData descargaArchivoPublico(SmDownloadFileParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("descargaArchivoPublico:"+parameter);
		try {
			return  MediaClientImplCommon.descargaArchivoPublico(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

}
