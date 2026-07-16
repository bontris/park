package com.ospinternational.sm.smpa.api.client.impl.parametros;

import org.springframework.web.client.RestTemplate;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.parametros.CalcularAnsParameter;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparFestivosApi;
import com.ospinternational.sm.smpa.api.client.parametros.ParametrosClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.client.impl.SmBaseApiClientRestImpl;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Implementacion simple de la interfaz API para ParametrosClient
 * @author OSP International
 *
 */
 @Component
public class ParametrosClientImpl extends SmBaseApiClientRestImpl  implements  ParametrosClient{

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
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Parametro 
	 * ******************************************************************* */
	
	@Override
	public SmpaparParametroApi findParametro(LongParameter parameter) throws SmException {
		logger.info(String.format("findParametro:%s", parameter));
		try {
			return ParametrosClientImplCommon.findParametro(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countParametro(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countParametro:%s", parameter));
		try {
			return ParametrosClientImplCommon.countParametro(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaparParametroApi> findEntriesParametro(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesParametro:"+parameter);
		try {
			return ParametrosClientImplCommon.findEntriesParametro(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveParametro(DataParameter<SmpaparParametroApi> parameter) throws SmException {
		logger.info(String.format("saveParametro:%s", parameter));
		try {
			return ParametrosClientImplCommon.saveParametro(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteParametro(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteParametro:%s", parameter));
		try {
			ParametrosClientImplCommon.deleteParametro(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	

	@Override
	public Long createParametro(SmpaparParametroCreateParameter parameter) throws SmException {
		logger.info(String.format("createParametro:%s", parameter));
		try {
			return ParametrosClientImplCommon.createParametro(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	
	/* **********************************************************************
	 * Metodos Festivos 
	 * ******************************************************************* */
	
	@Override
	public SmpaparFestivosApi findFestivos(LongParameter parameter) throws SmException {
		logger.info(String.format("findFestivos:%s", parameter));
		try {
			return ParametrosClientImplCommon.findFestivos(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countFestivos(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countFestivos:%s", parameter));
		try {
			return ParametrosClientImplCommon.countFestivos(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaparFestivosApi> findEntriesFestivos(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesFestivos:"+parameter);
		try {
			return ParametrosClientImplCommon.findEntriesFestivos(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveFestivos(DataParameter<SmpaparFestivosApi> parameter) throws SmException {
		logger.info(String.format("saveFestivos:%s", parameter));
		try {
			return ParametrosClientImplCommon.saveFestivos(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteFestivos(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteFestivos:%s", parameter));
		try {
			ParametrosClientImplCommon.deleteFestivos(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	@Override
	public String getValorParametroByCodigo(StringParameter parameter) throws SmException {
		logger.info(String.format("getValorParametroByCodigo:%s", parameter));
		try {
			return  ParametrosClientImplCommon.getValorParametroByCodigo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public LocalDateTime calcularAns(CalcularAnsParameter parameter) throws SmException {
		logger.info(String.format("calcularAns:%s", parameter));
		try {
			return  ParametrosClientImplCommon.calcularAns(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

}
