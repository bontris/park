package com.ospinternational.sm.smpa.api.client.impl.ot;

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
import com.ospinternational.sm.smpa.api.client.ot.OtClient;


import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotTallerCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;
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
 * Implementacion simple de la interfaz API para OtClient
 * @author OSP International
 *
 */
 @Component
public class OtClientImpl extends SmBaseApiClientRestImpl  implements  OtClient{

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
	 * Metodos OrdenTrabajo 
	 * ******************************************************************* */
	
	@Override
	public SmpaotOrdenTrabajoApi findOrdenTrabajo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findOrdenTrabajo:"+parameter);
		try {
			return OtClientImplCommon.findOrdenTrabajo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countOrdenTrabajo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countOrdenTrabajo"+parameter);
		try {
			return OtClientImplCommon.countOrdenTrabajo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesOrdenTrabajo:"+parameter);
		try {
			return OtClientImplCommon.findEntriesOrdenTrabajo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		
	
	/* **********************************************************************
	 * Metodos Entidad 
	 * ******************************************************************* */
	
	@Override
	public SmpaotEntidadApi findEntidad(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntidad:"+parameter);
		try {
			return OtClientImplCommon.findEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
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
			return OtClientImplCommon.countEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaotEntidadApi> findEntriesEntidad(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesEntidad:"+parameter);
		try {
			return OtClientImplCommon.findEntriesEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveEntidad(DataParameter<SmpaotEntidadApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveEntidad:"+parameter);
		try {
			return OtClientImplCommon.saveEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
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
			OtClientImplCommon.deleteEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	

	@Override
	public Long createEntidad(SmpaotEntidadCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createEntidad:"+parameter);
		try {
			return OtClientImplCommon.createEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	
	@Override
	public List<SmpaotEntidadApi> findAllEntidad(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllEntidad:"+parameter);
		try {
			return OtClientImplCommon.findAllEntidad(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Taller 
	 * ******************************************************************* */
	
	@Override
	public SmpaotTallerApi findTaller(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findTaller:"+parameter);
		try {
			return OtClientImplCommon.findTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countTaller(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countTaller"+parameter);
		try {
			return OtClientImplCommon.countTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaotTallerApi> findEntriesTaller(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesTaller:"+parameter);
		try {
			return OtClientImplCommon.findEntriesTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveTaller(DataParameter<SmpaotTallerApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveTaller:"+parameter);
		try {
			return OtClientImplCommon.saveTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteTaller(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteTaller:"+parameter);
		try {
			OtClientImplCommon.deleteTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	

	@Override
	public Long createTaller(SmpaotTallerCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createTaller:"+parameter);
		try {
			return OtClientImplCommon.createTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	
	@Override
	public List<SmpaotTallerApi> findAllTaller(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllTaller:"+parameter);
		try {
			return OtClientImplCommon.findAllTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos TrazabilidadOt 
	 * ******************************************************************* */
	
	@Override
	public SmpaotTrazabilidadOtApi findTrazabilidadOt(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findTrazabilidadOt:"+parameter);
		try {
			return OtClientImplCommon.findTrazabilidadOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countTrazabilidadOt(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countTrazabilidadOt"+parameter);
		try {
			return OtClientImplCommon.countTrazabilidadOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesTrazabilidadOt:"+parameter);
		try {
			return OtClientImplCommon.findEntriesTrazabilidadOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		
	
	/* **********************************************************************
	 * Metodos FormularioIngreso 
	 * ******************************************************************* */
	
	@Override
	public SmpaotFormularioIngresoApi findFormularioIngreso(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findFormularioIngreso:"+parameter);
		try {
			return OtClientImplCommon.findFormularioIngreso(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countFormularioIngreso(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countFormularioIngreso"+parameter);
		try {
			return OtClientImplCommon.countFormularioIngreso(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesFormularioIngreso:"+parameter);
		try {
			return OtClientImplCommon.findEntriesFormularioIngreso(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveFormularioIngreso(DataParameter<SmpaotFormularioIngresoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveFormularioIngreso:"+parameter);
		try {
			return OtClientImplCommon.saveFormularioIngreso(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	
	/* **********************************************************************
	 * Metodos FormularioSalida 
	 * ******************************************************************* */
	
	@Override
	public SmpaotFormularioSalidaApi findFormularioSalida(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findFormularioSalida:"+parameter);
		try {
			return OtClientImplCommon.findFormularioSalida(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countFormularioSalida(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countFormularioSalida"+parameter);
		try {
			return OtClientImplCommon.countFormularioSalida(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesFormularioSalida:"+parameter);
		try {
			return OtClientImplCommon.findEntriesFormularioSalida(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveFormularioSalida(DataParameter<SmpaotFormularioSalidaApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveFormularioSalida:"+parameter);
		try {
			return OtClientImplCommon.saveFormularioSalida(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	
	/* **********************************************************************
	 * Metodos RepuestosOt 
	 * ******************************************************************* */
	
	@Override
	public SmpaotRepuestosOtApi findRepuestosOt(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findRepuestosOt:"+parameter);
		try {
			return OtClientImplCommon.findRepuestosOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countRepuestosOt(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countRepuestosOt"+parameter);
		try {
			return OtClientImplCommon.countRepuestosOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaotRepuestosOtApi> findEntriesRepuestosOt(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesRepuestosOt:"+parameter);
		try {
			return OtClientImplCommon.findEntriesRepuestosOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveRepuestosOt(DataParameter<SmpaotRepuestosOtApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveRepuestosOt:"+parameter);
		try {
			return OtClientImplCommon.saveRepuestosOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteRepuestosOt(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteRepuestosOt:"+parameter);
		try {
			OtClientImplCommon.deleteRepuestosOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos ServiciosOt 
	 * ******************************************************************* */
	
	@Override
	public SmpaotServiciosOtApi findServiciosOt(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findServiciosOt:"+parameter);
		try {
			return OtClientImplCommon.findServiciosOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countServiciosOt(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countServiciosOt"+parameter);
		try {
			return OtClientImplCommon.countServiciosOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaotServiciosOtApi> findEntriesServiciosOt(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesServiciosOt:"+parameter);
		try {
			return OtClientImplCommon.findEntriesServiciosOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveServiciosOt(DataParameter<SmpaotServiciosOtApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveServiciosOt:"+parameter);
		try {
			return OtClientImplCommon.saveServiciosOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteServiciosOt(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteServiciosOt:"+parameter);
		try {
			OtClientImplCommon.deleteServiciosOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Presupuesto 
	 * ******************************************************************* */
	
	@Override
	public SmpaotPresupuestoApi findPresupuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findPresupuesto:"+parameter);
		try {
			return OtClientImplCommon.findPresupuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countPresupuesto(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countPresupuesto"+parameter);
		try {
			return OtClientImplCommon.countPresupuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaotPresupuestoApi> findEntriesPresupuesto(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesPresupuesto:"+parameter);
		try {
			return OtClientImplCommon.findEntriesPresupuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long savePresupuesto(DataParameter<SmpaotPresupuestoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("savePresupuesto:"+parameter);
		try {
			return OtClientImplCommon.savePresupuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deletePresupuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deletePresupuesto:"+parameter);
		try {
			OtClientImplCommon.deletePresupuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	@Override
	public CreateItemData crearOT(CrearOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("crearOT:"+parameter);
		try {
			return  OtClientImplCommon.crearOT(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public void editarOt(EditarOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("editarOt:"+parameter);
		try {
			OtClientImplCommon.editarOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public CreateItemData actualizarOT(ActualizarOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("actualizarOT:"+parameter);
		try {
			return  OtClientImplCommon.actualizarOT(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public CreateItemData crearIngreso(CrearIngresoParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("crearIngreso:"+parameter);
		try {
			return  OtClientImplCommon.crearIngreso(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public CreateItemData agregarRepuesto(AgregarRepuestoParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("agregarRepuesto:"+parameter);
		try {
			return  OtClientImplCommon.agregarRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public CreateItemData agregarServicio(AgregarServicioParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("agregarServicio:"+parameter);
		try {
			return  OtClientImplCommon.agregarServicio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public CreateItemData crearSalida(CrearSalidaParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("crearSalida:"+parameter);
		try {
			return  OtClientImplCommon.crearSalida(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public List<SmpaotTrazabilidadOtApi> getTrazabilidadOt(GetTrazabilidadOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getTrazabilidadOt:"+parameter);
		try {
			return  OtClientImplCommon.getTrazabilidadOt(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public List<SmpaotRepuestosOtApi> getRepuestosOT(GetRepuestosOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getRepuestosOT:"+parameter);
		try {
			return  OtClientImplCommon.getRepuestosOT(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public List<SmpaotServiciosOtApi> getServiciosOT(GetServiciosOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getServiciosOT:"+parameter);
		try {
			return  OtClientImplCommon.getServiciosOT(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public List<ComboItem> getNuevosEstadoValidos(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getNuevosEstadoValidos:"+parameter);
		try {
			return  OtClientImplCommon.getNuevosEstadoValidos(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public SmDashboardData getDataTableroControl(GetDataTableroControlParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getDataTableroControl:"+parameter);
		try {
			return  OtClientImplCommon.getDataTableroControl(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public String cargaMasivaFacturas(CargaMasivaFacturasParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("cargaMasivaFacturas:"+parameter);
		try {
			return  OtClientImplCommon.cargaMasivaFacturas(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

}
