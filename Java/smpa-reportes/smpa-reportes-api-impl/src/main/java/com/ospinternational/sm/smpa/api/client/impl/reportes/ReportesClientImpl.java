package com.ospinternational.sm.smpa.api.client.impl.reportes;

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
import com.ospinternational.sm.smpa.api.client.reportes.ReportesClient;


import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionesData;
import com.ospinternational.sm.smpa.api.response.reportes.SuscripcionesDataResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.ActualizarSuscripcionesParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.CambiarEstadoNotificacionesParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Implementacion simple de la interfaz API para ReportesClient
 * @author OSP International
 *
 */
 @Component
public class ReportesClientImpl extends SmBaseApiClientRestImpl  implements  ReportesClient{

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
	 * Metodos Tema 
	 * ******************************************************************* */
	
	@Override
	public SmpadataTemaApi findTema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findTema:"+parameter);
		try {
			return ReportesClientImplCommon.findTema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countTema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countTema"+parameter);
		try {
			return ReportesClientImplCommon.countTema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpadataTemaApi> findEntriesTema(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesTema:"+parameter);
		try {
			return ReportesClientImplCommon.findEntriesTema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveTema(DataParameter<SmpadataTemaApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveTema:"+parameter);
		try {
			return ReportesClientImplCommon.saveTema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteTema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteTema:"+parameter);
		try {
			ReportesClientImplCommon.deleteTema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	

	@Override
	public Long createTema(SmpadataTemaCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createTema:"+parameter);
		try {
			return ReportesClientImplCommon.createTema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	
	/* **********************************************************************
	 * Metodos SuscripcionTema 
	 * ******************************************************************* */
	
	@Override
	public SmpadataSuscripcionTemaApi findSuscripcionTema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findSuscripcionTema:"+parameter);
		try {
			return ReportesClientImplCommon.findSuscripcionTema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countSuscripcionTema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countSuscripcionTema"+parameter);
		try {
			return ReportesClientImplCommon.countSuscripcionTema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesSuscripcionTema:"+parameter);
		try {
			return ReportesClientImplCommon.findEntriesSuscripcionTema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		
	
	/* **********************************************************************
	 * Metodos Mensaje 
	 * ******************************************************************* */
	
	@Override
	public SmpadataMensajeApi findMensaje(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findMensaje:"+parameter);
		try {
			return ReportesClientImplCommon.findMensaje(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countMensaje(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countMensaje"+parameter);
		try {
			return ReportesClientImplCommon.countMensaje(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpadataMensajeApi> findEntriesMensaje(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesMensaje:"+parameter);
		try {
			return ReportesClientImplCommon.findEntriesMensaje(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveMensaje(DataParameter<SmpadataMensajeApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveMensaje:"+parameter);
		try {
			return ReportesClientImplCommon.saveMensaje(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteMensaje(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteMensaje:"+parameter);
		try {
			ReportesClientImplCommon.deleteMensaje(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	

	@Override
	public Long createMensaje(SmpadataMensajeCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createMensaje:"+parameter);
		try {
			return ReportesClientImplCommon.createMensaje(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	
	/* **********************************************************************
	 * Metodos Notificacion 
	 * ******************************************************************* */
	
	@Override
	public SmpadataNotificacionApi findNotificacion(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findNotificacion:"+parameter);
		try {
			return ReportesClientImplCommon.findNotificacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countNotificacion(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countNotificacion"+parameter);
		try {
			return ReportesClientImplCommon.countNotificacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpadataNotificacionApi> findEntriesNotificacion(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesNotificacion:"+parameter);
		try {
			return ReportesClientImplCommon.findEntriesNotificacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public void deleteNotificacion(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteNotificacion:"+parameter);
		try {
			ReportesClientImplCommon.deleteNotificacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	@Override
	public SuscripcionesData consultaSuscripcionesNotificaciones(StringParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("consultaSuscripcionesNotificaciones:"+parameter);
		try {
			return  ReportesClientImplCommon.consultaSuscripcionesNotificaciones(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public void actualizarSuscripciones(ActualizarSuscripcionesParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("actualizarSuscripciones:"+parameter);
		try {
			ReportesClientImplCommon.actualizarSuscripciones(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public List<SmpadataNotificacionApi> consultarNotificaciones(SmBaseParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("consultarNotificaciones:"+parameter);
		try {
			return  ReportesClientImplCommon.consultarNotificaciones(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public void cambiarEstadoNotificaciones(CambiarEstadoNotificacionesParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("cambiarEstadoNotificaciones:"+parameter);
		try {
			ReportesClientImplCommon.cambiarEstadoNotificaciones(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

}
