package com.ospinternational.sm.smpa.api.client.impl.repuestos;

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
import com.ospinternational.sm.smpa.api.client.repuestos.RepuestosClient;


import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Implementacion simple de la interfaz API para RepuestosClient
 * @author OSP International
 *
 */
 @Component
public class RepuestosClientImpl extends SmBaseApiClientRestImpl  implements  RepuestosClient{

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
	 * Metodos Sistema 
	 * ******************************************************************* */
	
	@Override
	public SmparepSistemaApi findSistema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findSistema:"+parameter);
		try {
			return RepuestosClientImplCommon.findSistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countSistema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countSistema"+parameter);
		try {
			return RepuestosClientImplCommon.countSistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmparepSistemaApi> findEntriesSistema(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesSistema:"+parameter);
		try {
			return RepuestosClientImplCommon.findEntriesSistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveSistema(DataParameter<SmparepSistemaApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveSistema:"+parameter);
		try {
			return RepuestosClientImplCommon.saveSistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteSistema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteSistema:"+parameter);
		try {
			RepuestosClientImplCommon.deleteSistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	@Override
	public List<SmparepSistemaApi> findAllSistema(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllSistema:"+parameter);
		try {
			return RepuestosClientImplCommon.findAllSistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Subsistema 
	 * ******************************************************************* */
	
	@Override
	public SmparepSubsistemaApi findSubsistema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findSubsistema:"+parameter);
		try {
			return RepuestosClientImplCommon.findSubsistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countSubsistema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countSubsistema"+parameter);
		try {
			return RepuestosClientImplCommon.countSubsistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmparepSubsistemaApi> findEntriesSubsistema(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesSubsistema:"+parameter);
		try {
			return RepuestosClientImplCommon.findEntriesSubsistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveSubsistema(DataParameter<SmparepSubsistemaApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveSubsistema:"+parameter);
		try {
			return RepuestosClientImplCommon.saveSubsistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteSubsistema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteSubsistema:"+parameter);
		try {
			RepuestosClientImplCommon.deleteSubsistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos TipoRepuesto 
	 * ******************************************************************* */
	
	@Override
	public SmparepTipoRepuestoApi findTipoRepuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findTipoRepuesto:"+parameter);
		try {
			return RepuestosClientImplCommon.findTipoRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countTipoRepuesto(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countTipoRepuesto"+parameter);
		try {
			return RepuestosClientImplCommon.countTipoRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesTipoRepuesto:"+parameter);
		try {
			return RepuestosClientImplCommon.findEntriesTipoRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveTipoRepuesto(DataParameter<SmparepTipoRepuestoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveTipoRepuesto:"+parameter);
		try {
			return RepuestosClientImplCommon.saveTipoRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteTipoRepuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteTipoRepuesto:"+parameter);
		try {
			RepuestosClientImplCommon.deleteTipoRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	@Override
	public List<SmparepTipoRepuestoApi> findAllTipoRepuesto(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllTipoRepuesto:"+parameter);
		try {
			return RepuestosClientImplCommon.findAllTipoRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Marca 
	 * ******************************************************************* */
	
	@Override
	public SmparepMarcaApi findMarca(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findMarca:"+parameter);
		try {
			return RepuestosClientImplCommon.findMarca(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countMarca(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countMarca"+parameter);
		try {
			return RepuestosClientImplCommon.countMarca(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmparepMarcaApi> findEntriesMarca(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesMarca:"+parameter);
		try {
			return RepuestosClientImplCommon.findEntriesMarca(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveMarca(DataParameter<SmparepMarcaApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveMarca:"+parameter);
		try {
			return RepuestosClientImplCommon.saveMarca(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteMarca(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteMarca:"+parameter);
		try {
			RepuestosClientImplCommon.deleteMarca(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	@Override
	public List<SmparepMarcaApi> findAllMarca(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllMarca:"+parameter);
		try {
			return RepuestosClientImplCommon.findAllMarca(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Serie 
	 * ******************************************************************* */
	
	@Override
	public SmparepSerieApi findSerie(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findSerie:"+parameter);
		try {
			return RepuestosClientImplCommon.findSerie(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countSerie(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countSerie"+parameter);
		try {
			return RepuestosClientImplCommon.countSerie(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmparepSerieApi> findEntriesSerie(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesSerie:"+parameter);
		try {
			return RepuestosClientImplCommon.findEntriesSerie(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveSerie(DataParameter<SmparepSerieApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveSerie:"+parameter);
		try {
			return RepuestosClientImplCommon.saveSerie(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteSerie(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteSerie:"+parameter);
		try {
			RepuestosClientImplCommon.deleteSerie(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos TipoVehiculo 
	 * ******************************************************************* */
	
	@Override
	public SmparepTipoVehiculoApi findTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findTipoVehiculo:"+parameter);
		try {
			return RepuestosClientImplCommon.findTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countTipoVehiculo"+parameter);
		try {
			return RepuestosClientImplCommon.countTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesTipoVehiculo:"+parameter);
		try {
			return RepuestosClientImplCommon.findEntriesTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveTipoVehiculo(DataParameter<SmparepTipoVehiculoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveTipoVehiculo:"+parameter);
		try {
			return RepuestosClientImplCommon.saveTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteTipoVehiculo:"+parameter);
		try {
			RepuestosClientImplCommon.deleteTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Repuesto 
	 * ******************************************************************* */
	
	@Override
	public SmparepRepuestoApi findRepuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findRepuesto:"+parameter);
		try {
			return RepuestosClientImplCommon.findRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countRepuesto(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countRepuesto"+parameter);
		try {
			return RepuestosClientImplCommon.countRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmparepRepuestoApi> findEntriesRepuesto(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesRepuesto:"+parameter);
		try {
			return RepuestosClientImplCommon.findEntriesRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveRepuesto(DataParameter<SmparepRepuestoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveRepuesto:"+parameter);
		try {
			return RepuestosClientImplCommon.saveRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteRepuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteRepuesto:"+parameter);
		try {
			RepuestosClientImplCommon.deleteRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo 
	 * ******************************************************************* */
	
	@Override
	public SmparepRepuestosPorTipoVehiculoApi findRepuestosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findRepuestosPorTipoVehiculo:"+parameter);
		try {
			return RepuestosClientImplCommon.findRepuestosPorTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countRepuestosPorTipoVehiculo"+parameter);
		try {
			return RepuestosClientImplCommon.countRepuestosPorTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesRepuestosPorTipoVehiculo:"+parameter);
		try {
			return RepuestosClientImplCommon.findEntriesRepuestosPorTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveRepuestosPorTipoVehiculo(DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveRepuestosPorTipoVehiculo:"+parameter);
		try {
			return RepuestosClientImplCommon.saveRepuestosPorTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteRepuestosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteRepuestosPorTipoVehiculo:"+parameter);
		try {
			RepuestosClientImplCommon.deleteRepuestosPorTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Servicio 
	 * ******************************************************************* */
	
	@Override
	public SmparepServicioApi findServicio(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findServicio:"+parameter);
		try {
			return RepuestosClientImplCommon.findServicio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countServicio(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countServicio"+parameter);
		try {
			return RepuestosClientImplCommon.countServicio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmparepServicioApi> findEntriesServicio(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesServicio:"+parameter);
		try {
			return RepuestosClientImplCommon.findEntriesServicio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveServicio(DataParameter<SmparepServicioApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveServicio:"+parameter);
		try {
			return RepuestosClientImplCommon.saveServicio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteServicio(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteServicio:"+parameter);
		try {
			RepuestosClientImplCommon.deleteServicio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo 
	 * ******************************************************************* */
	
	@Override
	public SmparepServiciosPorTipoVehiculoApi findServiciosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findServiciosPorTipoVehiculo:"+parameter);
		try {
			return RepuestosClientImplCommon.findServiciosPorTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countServiciosPorTipoVehiculo"+parameter);
		try {
			return RepuestosClientImplCommon.countServiciosPorTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesServiciosPorTipoVehiculo:"+parameter);
		try {
			return RepuestosClientImplCommon.findEntriesServiciosPorTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveServiciosPorTipoVehiculo(DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveServiciosPorTipoVehiculo:"+parameter);
		try {
			return RepuestosClientImplCommon.saveServiciosPorTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteServiciosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteServiciosPorTipoVehiculo:"+parameter);
		try {
			RepuestosClientImplCommon.deleteServiciosPorTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	@Override
	public List<SmparepRepuestoApi> buscarRepuesto(BuscarRepuestoParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("buscarRepuesto:"+parameter);
		try {
			return  RepuestosClientImplCommon.buscarRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public List<SmparepServicioApi> buscarServicio(BuscarServicioParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("buscarServicio:"+parameter);
		try {
			return  RepuestosClientImplCommon.buscarServicio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public SmparepRepuestoApi getRepuestoPorCodigo(StringParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getRepuestoPorCodigo:"+parameter);
		try {
			return  RepuestosClientImplCommon.getRepuestoPorCodigo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public SmparepServicioApi getServicioPorCodigo(StringParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getServicioPorCodigo:"+parameter);
		try {
			return  RepuestosClientImplCommon.getServicioPorCodigo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

}
