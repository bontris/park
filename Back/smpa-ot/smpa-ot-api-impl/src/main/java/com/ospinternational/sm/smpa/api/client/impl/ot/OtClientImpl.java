package com.ospinternational.sm.smpa.api.client.impl.ot;
import com.ospinternational.sm.api.parameter.SmBaseParameter;

import org.springframework.web.client.RestTemplate;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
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
import com.ospinternational.sm.smpa.api.client.ot.OtClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.api.response.ValidationFieldResponse;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.data.SmDashboardData;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.data.ComboItem;
import com.ospinternational.sm.api.client.impl.SmBaseApiClientRestImpl;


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
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos OrdenTrabajo 
	 * ******************************************************************* */
	
	@Override
	public SmpaotOrdenTrabajoApi findOrdenTrabajo(LongParameter parameter) throws SmException {
		logger.info(String.format("findOrdenTrabajo:%s", parameter));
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
	public Integer countOrdenTrabajo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countOrdenTrabajo:%s", parameter));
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
	public List<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesOrdenTrabajo:"+parameter);
		try {
			return OtClientImplCommon.findEntriesOrdenTrabajo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public ValidationField validateFieldOrdenTrabajo(ValidateFieldParameter parameter) throws SmException {
		logger.info(String.format("validateFieldOrdenTrabajo:%s", parameter));
		try {
			return OtClientImplCommon.validateFieldOrdenTrabajo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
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
	public SmpaotEntidadApi findEntidad(LongParameter parameter) throws SmException {
		logger.info(String.format("findEntidad:%s", parameter));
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
	public Integer countEntidad(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countEntidad:%s", parameter));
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
	public List<SmpaotEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesEntidad:"+parameter);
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
	public Long saveEntidad(DataParameter<SmpaotEntidadApi> parameter) throws SmException {
		logger.info(String.format("saveEntidad:%s", parameter));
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
	public void deleteEntidad(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteEntidad:%s", parameter));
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
	public Long createEntidad(SmpaotEntidadCreateParameter parameter) throws SmException {
		logger.info(String.format("createEntidad:%s", parameter));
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
		logger.info(String.format("findAllEntidad:%s", parameter));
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
	public SmpaotTallerApi findTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("findTaller:%s", parameter));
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
	public Integer countTaller(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTaller:%s", parameter));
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
	public List<SmpaotTallerApi> findEntriesTaller(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesTaller:"+parameter);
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
	public Long saveTaller(DataParameter<SmpaotTallerApi> parameter) throws SmException {
		logger.info(String.format("saveTaller:%s", parameter));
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
	public void deleteTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteTaller:%s", parameter));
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
	public Long createTaller(SmpaotTallerCreateParameter parameter) throws SmException {
		logger.info(String.format("createTaller:%s", parameter));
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
		logger.info(String.format("findAllTaller:%s", parameter));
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
	 * Metodos TipoMantenimiento 
	 * ******************************************************************* */
	
	@Override
	public SmpaotTipoMantenimientoApi findTipoMantenimiento(LongParameter parameter) throws SmException {
		logger.info(String.format("findTipoMantenimiento:%s", parameter));
		try {
			return OtClientImplCommon.findTipoMantenimiento(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countTipoMantenimiento(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTipoMantenimiento:%s", parameter));
		try {
			return OtClientImplCommon.countTipoMantenimiento(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaotTipoMantenimientoApi> findEntriesTipoMantenimiento(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesTipoMantenimiento:"+parameter);
		try {
			return OtClientImplCommon.findEntriesTipoMantenimiento(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveTipoMantenimiento(DataParameter<SmpaotTipoMantenimientoApi> parameter) throws SmException {
		logger.info(String.format("saveTipoMantenimiento:%s", parameter));
		try {
			return OtClientImplCommon.saveTipoMantenimiento(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteTipoMantenimiento(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteTipoMantenimiento:%s", parameter));
		try {
			OtClientImplCommon.deleteTipoMantenimiento(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	@Override
	public List<SmpaotTipoMantenimientoApi> findAllTipoMantenimiento(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllTipoMantenimiento:%s", parameter));
		try {
			return OtClientImplCommon.findAllTipoMantenimiento(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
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
	public SmpaotTrazabilidadOtApi findTrazabilidadOt(LongParameter parameter) throws SmException {
		logger.info(String.format("findTrazabilidadOt:%s", parameter));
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
	public Integer countTrazabilidadOt(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTrazabilidadOt:%s", parameter));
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
	public List<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesTrazabilidadOt:"+parameter);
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
	public SmpaotFormularioIngresoApi findFormularioIngreso(LongParameter parameter) throws SmException {
		logger.info(String.format("findFormularioIngreso:%s", parameter));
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
	public Integer countFormularioIngreso(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countFormularioIngreso:%s", parameter));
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
	public List<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesFormularioIngreso:"+parameter);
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
	public Long saveFormularioIngreso(DataParameter<SmpaotFormularioIngresoApi> parameter) throws SmException {
		logger.info(String.format("saveFormularioIngreso:%s", parameter));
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
	public SmpaotFormularioSalidaApi findFormularioSalida(LongParameter parameter) throws SmException {
		logger.info(String.format("findFormularioSalida:%s", parameter));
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
	public Integer countFormularioSalida(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countFormularioSalida:%s", parameter));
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
	public List<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesFormularioSalida:"+parameter);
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
	public Long saveFormularioSalida(DataParameter<SmpaotFormularioSalidaApi> parameter) throws SmException {
		logger.info(String.format("saveFormularioSalida:%s", parameter));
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
	public SmpaotRepuestosOtApi findRepuestosOt(LongParameter parameter) throws SmException {
		logger.info(String.format("findRepuestosOt:%s", parameter));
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
	public Integer countRepuestosOt(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countRepuestosOt:%s", parameter));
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
	public List<SmpaotRepuestosOtApi> findEntriesRepuestosOt(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesRepuestosOt:"+parameter);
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
	public Long saveRepuestosOt(DataParameter<SmpaotRepuestosOtApi> parameter) throws SmException {
		logger.info(String.format("saveRepuestosOt:%s", parameter));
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
	public void deleteRepuestosOt(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteRepuestosOt:%s", parameter));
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
	public SmpaotServiciosOtApi findServiciosOt(LongParameter parameter) throws SmException {
		logger.info(String.format("findServiciosOt:%s", parameter));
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
	public Integer countServiciosOt(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countServiciosOt:%s", parameter));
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
	public List<SmpaotServiciosOtApi> findEntriesServiciosOt(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesServiciosOt:"+parameter);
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
	public Long saveServiciosOt(DataParameter<SmpaotServiciosOtApi> parameter) throws SmException {
		logger.info(String.format("saveServiciosOt:%s", parameter));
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
	public void deleteServiciosOt(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteServiciosOt:%s", parameter));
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
	 * Metodos Contrato 
	 * ******************************************************************* */
	
	@Override
	public SmpaotContratoApi findContrato(LongParameter parameter) throws SmException {
		logger.info(String.format("findContrato:%s", parameter));
		try {
			return OtClientImplCommon.findContrato(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countContrato(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countContrato:%s", parameter));
		try {
			return OtClientImplCommon.countContrato(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpaotContratoApi> findEntriesContrato(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesContrato:"+parameter);
		try {
			return OtClientImplCommon.findEntriesContrato(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveContrato(DataParameter<SmpaotContratoApi> parameter) throws SmException {
		logger.info(String.format("saveContrato:%s", parameter));
		try {
			return OtClientImplCommon.saveContrato(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteContrato(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteContrato:%s", parameter));
		try {
			OtClientImplCommon.deleteContrato(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	@Override
	public List<SmpaotContratoApi> findAllContrato(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllContrato:%s", parameter));
		try {
			return OtClientImplCommon.findAllContrato(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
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
	public SmpaotPresupuestoApi findPresupuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("findPresupuesto:%s", parameter));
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
	public Integer countPresupuesto(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countPresupuesto:%s", parameter));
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
	public List<SmpaotPresupuestoApi> findEntriesPresupuesto(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesPresupuesto:"+parameter);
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
	public Long savePresupuesto(DataParameter<SmpaotPresupuestoApi> parameter) throws SmException {
		logger.info(String.format("savePresupuesto:%s", parameter));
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
	public void deletePresupuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("deletePresupuesto:%s", parameter));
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
	public CreateItemData crearOT(CrearOtParameter parameter) throws SmException {
		logger.info(String.format("crearOT:%s", parameter));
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
	public void editarOt(EditarOtParameter parameter) throws SmException {
		logger.info(String.format("editarOt:%s", parameter));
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
	public CreateItemData actualizarOT(ActualizarOtParameter parameter) throws SmException {
		logger.info(String.format("actualizarOT:%s", parameter));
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
	public CreateItemData crearIngreso(CrearIngresoParameter parameter) throws SmException {
		logger.info(String.format("crearIngreso:%s", parameter));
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
	public CreateItemData agregarRepuesto(AgregarRepuestoParameter parameter) throws SmException {
		logger.info(String.format("agregarRepuesto:%s", parameter));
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
	public CreateItemData agregarServicio(AgregarServicioParameter parameter) throws SmException {
		logger.info(String.format("agregarServicio:%s", parameter));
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
	public CreateItemData crearSalida(CrearSalidaParameter parameter) throws SmException {
		logger.info(String.format("crearSalida:%s", parameter));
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
	public List<SmpaotTrazabilidadOtApi> getTrazabilidadOt(GetTrazabilidadOtParameter parameter) throws SmException {
		logger.info(String.format("getTrazabilidadOt:%s", parameter));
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
	public List<SmpaotRepuestosOtApi> getRepuestosOT(GetRepuestosOtParameter parameter) throws SmException {
		logger.info(String.format("getRepuestosOT:%s", parameter));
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
	public List<SmpaotServiciosOtApi> getServiciosOT(GetServiciosOtParameter parameter) throws SmException {
		logger.info(String.format("getServiciosOT:%s", parameter));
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
	public List<ComboItem> getNuevosEstadoValidos(LongParameter parameter) throws SmException {
		logger.info(String.format("getNuevosEstadoValidos:%s", parameter));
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
	public SmDashboardData getDataTableroControl(GetDataTableroControlParameter parameter) throws SmException {
		logger.info(String.format("getDataTableroControl:%s", parameter));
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
	public String cargaMasivaFacturas(CargaMasivaFacturasParameter parameter) throws SmException {
		logger.info(String.format("cargaMasivaFacturas:%s", parameter));
		try {
			return  OtClientImplCommon.cargaMasivaFacturas(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public void actualizarDatosVehiculo(ActualizarDatosVehiculoParameter parameter) throws SmException {
		logger.info(String.format("actualizarDatosVehiculo:%s", parameter));
		try {
			OtClientImplCommon.actualizarDatosVehiculo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public List<SmpaotContratoApi> consultarContratos(ConsultarContratosParameter parameter) throws SmException {
		logger.info(String.format("consultarContratos:%s", parameter));
		try {
			return  OtClientImplCommon.consultarContratos(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public void actualizaPresupuesto(ActualizarPresupuestoParameter parameter) throws SmException {
		logger.info(String.format("actualizaPresupuesto:%s", parameter));
		try {
			OtClientImplCommon.actualizaPresupuesto(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

}
