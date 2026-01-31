package com.ospinternational.sm.smpa.api.client.impl.entidades;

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
import com.ospinternational.sm.smpa.api.client.entidades.EntidadesClient;


import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.api.parameter.StringParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Implementacion simple de la interfaz API para EntidadesClient
 * @author OSP International
 *
 */
 @Component
public class EntidadesClientImpl extends SmBaseApiClientRestImpl  implements  EntidadesClient{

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
	 * Metodos Entidad 
	 * ******************************************************************* */
	
	@Override
	public SmpaentEntidadApi findEntidad(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntidad:"+parameter);
		try {
			return EntidadesClientImplCommon.findEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countEntidad(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countEntidad"+parameter);
		try {
			return EntidadesClientImplCommon.countEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaentEntidadApi> findEntriesEntidad(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesEntidad:"+parameter);
		try {
			return EntidadesClientImplCommon.findEntriesEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveEntidad(DataParameter<SmpaentEntidadApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveEntidad:"+parameter);
		try {
			return EntidadesClientImplCommon.saveEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteEntidad(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteEntidad:"+parameter);
		try {
			EntidadesClientImplCommon.deleteEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	

	@Override
	public Long createEntidad(SmpaentEntidadCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createEntidad:"+parameter);
		try {
			return EntidadesClientImplCommon.createEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	
	/* **********************************************************************
	 * Metodos Vehiculo 
	 * ******************************************************************* */
	
	@Override
	public SmpaentVehiculoApi findVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findVehiculo:"+parameter);
		try {
			return EntidadesClientImplCommon.findVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countVehiculo"+parameter);
		try {
			return EntidadesClientImplCommon.countVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaentVehiculoApi> findEntriesVehiculo(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesVehiculo:"+parameter);
		try {
			return EntidadesClientImplCommon.findEntriesVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveVehiculo(DataParameter<SmpaentVehiculoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveVehiculo:"+parameter);
		try {
			return EntidadesClientImplCommon.saveVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteVehiculo:"+parameter);
		try {
			EntidadesClientImplCommon.deleteVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	@Override
	public SmpaentVehiculoApi getVehiculoPorPlaca(StringParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getVehiculoPorPlaca:"+parameter);
		try {
			return  EntidadesClientImplCommon.getVehiculoPorPlaca(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

}
