package com.ospinternational.sm.smpa.api.client.impl.repuestos;
import com.ospinternational.sm.api.parameter.SmBaseParameter;

import org.springframework.web.client.RestTemplate;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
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
import com.ospinternational.sm.smpa.api.client.repuestos.RepuestosClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.client.impl.SmBaseApiClientRestImpl;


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
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Sistema 
	 * ******************************************************************* */
	
	@Override
	public SmparepSistemaApi findSistema(LongParameter parameter) throws SmException {
		logger.info(String.format("findSistema:%s", parameter));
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
	public Integer countSistema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countSistema:%s", parameter));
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
	public List<SmparepSistemaApi> findEntriesSistema(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesSistema:"+parameter);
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
	public Long saveSistema(DataParameter<SmparepSistemaApi> parameter) throws SmException {
		logger.info(String.format("saveSistema:%s", parameter));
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
	public void deleteSistema(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteSistema:%s", parameter));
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
		logger.info(String.format("findAllSistema:%s", parameter));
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
	public SmparepSubsistemaApi findSubsistema(LongParameter parameter) throws SmException {
		logger.info(String.format("findSubsistema:%s", parameter));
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
	public Integer countSubsistema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countSubsistema:%s", parameter));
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
	public List<SmparepSubsistemaApi> findEntriesSubsistema(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesSubsistema:"+parameter);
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
	public Long saveSubsistema(DataParameter<SmparepSubsistemaApi> parameter) throws SmException {
		logger.info(String.format("saveSubsistema:%s", parameter));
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
	public void deleteSubsistema(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteSubsistema:%s", parameter));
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
	public SmparepTipoRepuestoApi findTipoRepuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("findTipoRepuesto:%s", parameter));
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
	public Integer countTipoRepuesto(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTipoRepuesto:%s", parameter));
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
	public List<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesTipoRepuesto:"+parameter);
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
	public Long saveTipoRepuesto(DataParameter<SmparepTipoRepuestoApi> parameter) throws SmException {
		logger.info(String.format("saveTipoRepuesto:%s", parameter));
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
	public void deleteTipoRepuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteTipoRepuesto:%s", parameter));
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
		logger.info(String.format("findAllTipoRepuesto:%s", parameter));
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
	 * Metodos CategoriaTaller 
	 * ******************************************************************* */
	
	@Override
	public SmparepCategoriaTallerApi findCategoriaTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("findCategoriaTaller:%s", parameter));
		try {
			return RepuestosClientImplCommon.findCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countCategoriaTaller(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countCategoriaTaller:%s", parameter));
		try {
			return RepuestosClientImplCommon.countCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmparepCategoriaTallerApi> findEntriesCategoriaTaller(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesCategoriaTaller:"+parameter);
		try {
			return RepuestosClientImplCommon.findEntriesCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveCategoriaTaller(DataParameter<SmparepCategoriaTallerApi> parameter) throws SmException {
		logger.info(String.format("saveCategoriaTaller:%s", parameter));
		try {
			return RepuestosClientImplCommon.saveCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteCategoriaTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteCategoriaTaller:%s", parameter));
		try {
			RepuestosClientImplCommon.deleteCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	

	@Override
	public Long createCategoriaTaller(SmparepCategoriaTallerCreateParameter parameter) throws SmException {
		logger.info(String.format("createCategoriaTaller:%s", parameter));
		try {
			return RepuestosClientImplCommon.createCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	
	@Override
	public List<SmparepCategoriaTallerApi> findAllCategoriaTaller(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllCategoriaTaller:%s", parameter));
		try {
			return RepuestosClientImplCommon.findAllCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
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
	public SmparepMarcaApi findMarca(LongParameter parameter) throws SmException {
		logger.info(String.format("findMarca:%s", parameter));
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
	public Integer countMarca(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countMarca:%s", parameter));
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
	public List<SmparepMarcaApi> findEntriesMarca(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesMarca:"+parameter);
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
	public Long saveMarca(DataParameter<SmparepMarcaApi> parameter) throws SmException {
		logger.info(String.format("saveMarca:%s", parameter));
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
	public void deleteMarca(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteMarca:%s", parameter));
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
		logger.info(String.format("findAllMarca:%s", parameter));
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
	public SmparepSerieApi findSerie(LongParameter parameter) throws SmException {
		logger.info(String.format("findSerie:%s", parameter));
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
	public Integer countSerie(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countSerie:%s", parameter));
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
	public List<SmparepSerieApi> findEntriesSerie(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesSerie:"+parameter);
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
	public Long saveSerie(DataParameter<SmparepSerieApi> parameter) throws SmException {
		logger.info(String.format("saveSerie:%s", parameter));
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
	public void deleteSerie(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteSerie:%s", parameter));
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
	public SmparepTipoVehiculoApi findTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("findTipoVehiculo:%s", parameter));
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
	public Integer countTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTipoVehiculo:%s", parameter));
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
	public List<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesTipoVehiculo:"+parameter);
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
	public Long saveTipoVehiculo(DataParameter<SmparepTipoVehiculoApi> parameter) throws SmException {
		logger.info(String.format("saveTipoVehiculo:%s", parameter));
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
	public void deleteTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteTipoVehiculo:%s", parameter));
		try {
			RepuestosClientImplCommon.deleteTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	@Override
	public List<SmparepTipoVehiculoApi> findAllTipoVehiculo(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllTipoVehiculo:%s", parameter));
		try {
			return RepuestosClientImplCommon.findAllTipoVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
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
	public SmparepRepuestoApi findRepuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("findRepuesto:%s", parameter));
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
	public Integer countRepuesto(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countRepuesto:%s", parameter));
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
	public List<SmparepRepuestoApi> findEntriesRepuesto(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesRepuesto:"+parameter);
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
	public Long saveRepuesto(DataParameter<SmparepRepuestoApi> parameter) throws SmException {
		logger.info(String.format("saveRepuesto:%s", parameter));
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
	public void deleteRepuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteRepuesto:%s", parameter));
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
	public SmparepRepuestosPorTipoVehiculoApi findRepuestosPorTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("findRepuestosPorTipoVehiculo:%s", parameter));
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
	public Integer countRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countRepuestosPorTipoVehiculo:%s", parameter));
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
	public List<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesRepuestosPorTipoVehiculo:"+parameter);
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
	public Long saveRepuestosPorTipoVehiculo(DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) throws SmException {
		logger.info(String.format("saveRepuestosPorTipoVehiculo:%s", parameter));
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
	public void deleteRepuestosPorTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteRepuestosPorTipoVehiculo:%s", parameter));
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
	public SmparepServicioApi findServicio(LongParameter parameter) throws SmException {
		logger.info(String.format("findServicio:%s", parameter));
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
	public Integer countServicio(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countServicio:%s", parameter));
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
	public List<SmparepServicioApi> findEntriesServicio(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesServicio:"+parameter);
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
	public Long saveServicio(DataParameter<SmparepServicioApi> parameter) throws SmException {
		logger.info(String.format("saveServicio:%s", parameter));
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
	public void deleteServicio(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteServicio:%s", parameter));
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
	public SmparepServiciosPorTipoVehiculoApi findServiciosPorTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("findServiciosPorTipoVehiculo:%s", parameter));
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
	public Integer countServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countServiciosPorTipoVehiculo:%s", parameter));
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
	public List<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesServiciosPorTipoVehiculo:"+parameter);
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
	public Long saveServiciosPorTipoVehiculo(DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) throws SmException {
		logger.info(String.format("saveServiciosPorTipoVehiculo:%s", parameter));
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
	public void deleteServiciosPorTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteServiciosPorTipoVehiculo:%s", parameter));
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
	public List<SmparepRepuestoApi> buscarRepuesto(BuscarRepuestoParameter parameter) throws SmException {
		logger.info(String.format("buscarRepuesto:%s", parameter));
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
	public Integer countBuscarRepuesto(BuscarRepuestoParameter parameter) throws SmException {
		logger.info(String.format("countBuscarRepuesto:%s", parameter));
		try {
			return  RepuestosClientImplCommon.countBuscarRepuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public List<SmparepServicioApi> buscarServicio(BuscarServicioParameter parameter) throws SmException {
		logger.info(String.format("buscarServicio:%s", parameter));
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
	public Integer countBuscarServicio(BuscarServicioParameter parameter) throws SmException {
		logger.info(String.format("countBuscarServicio:%s", parameter));
		try {
			return  RepuestosClientImplCommon.countBuscarServicio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public SmparepServicioApi getServicioPorCodigo(StringParameter parameter) throws SmException {
		logger.info(String.format("getServicioPorCodigo:%s", parameter));
		try {
			return  RepuestosClientImplCommon.getServicioPorCodigo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public List<SmparepSerieApi> buscarSeriesPorMarca(BuscarSeriesPorMarcaParameter parameter) throws SmException {
		logger.info(String.format("buscarSeriesPorMarca:%s", parameter));
		try {
			return  RepuestosClientImplCommon.buscarSeriesPorMarca(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public List<SmparepSubsistemaApi> buscarSubsistemaPorSistema(BuscarSubsistemaPorSistemaParameter parameter) throws SmException {
		logger.info(String.format("buscarSubsistemaPorSistema:%s", parameter));
		try {
			return  RepuestosClientImplCommon.buscarSubsistemaPorSistema(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public SmparepRepuestoApi getRepuestoPorCodigo(StringParameter parameter) throws SmException {
		logger.info(String.format("getRepuestoPorCodigo:%s", parameter));
		try {
			return  RepuestosClientImplCommon.getRepuestoPorCodigo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

}
