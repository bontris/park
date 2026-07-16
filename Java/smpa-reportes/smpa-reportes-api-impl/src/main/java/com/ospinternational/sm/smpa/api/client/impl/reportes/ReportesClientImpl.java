package com.ospinternational.sm.smpa.api.client.impl.reportes;

import org.springframework.web.client.RestTemplate;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.GenerarReporteParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.EnviarNotificacionEmailParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.CambiarEstadoNotificacionesParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.ActualizarSuscripcionesParameter;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataReportesApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionesData;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.GenerarReporteData;
import com.ospinternational.sm.smpa.api.client.reportes.ReportesClient;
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
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Tema 
	 * ******************************************************************* */
	
	@Override
	public SmpadataTemaApi findTema(LongParameter parameter) throws SmException {
		logger.info(String.format("findTema:%s", parameter));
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
	public Integer countTema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTema:%s", parameter));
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
	public List<SmpadataTemaApi> findEntriesTema(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesTema:"+parameter);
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
	public Long saveTema(DataParameter<SmpadataTemaApi> parameter) throws SmException {
		logger.info(String.format("saveTema:%s", parameter));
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
	public void deleteTema(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteTema:%s", parameter));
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
	public Long createTema(SmpadataTemaCreateParameter parameter) throws SmException {
		logger.info(String.format("createTema:%s", parameter));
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
	public SmpadataSuscripcionTemaApi findSuscripcionTema(LongParameter parameter) throws SmException {
		logger.info(String.format("findSuscripcionTema:%s", parameter));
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
	public Integer countSuscripcionTema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countSuscripcionTema:%s", parameter));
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
	public List<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesSuscripcionTema:"+parameter);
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
	public SmpadataMensajeApi findMensaje(LongParameter parameter) throws SmException {
		logger.info(String.format("findMensaje:%s", parameter));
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
	public Integer countMensaje(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countMensaje:%s", parameter));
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
	public List<SmpadataMensajeApi> findEntriesMensaje(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesMensaje:"+parameter);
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
	public Long saveMensaje(DataParameter<SmpadataMensajeApi> parameter) throws SmException {
		logger.info(String.format("saveMensaje:%s", parameter));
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
	public void deleteMensaje(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteMensaje:%s", parameter));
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
	public Long createMensaje(SmpadataMensajeCreateParameter parameter) throws SmException {
		logger.info(String.format("createMensaje:%s", parameter));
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
	public SmpadataNotificacionApi findNotificacion(LongParameter parameter) throws SmException {
		logger.info(String.format("findNotificacion:%s", parameter));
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
	public Integer countNotificacion(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countNotificacion:%s", parameter));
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
	public List<SmpadataNotificacionApi> findEntriesNotificacion(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesNotificacion:"+parameter);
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
	public void deleteNotificacion(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteNotificacion:%s", parameter));
		try {
			ReportesClientImplCommon.deleteNotificacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Reportes 
	 * ******************************************************************* */
	
	@Override
	public SmpadataReportesApi findReportes(LongParameter parameter) throws SmException {
		logger.info(String.format("findReportes:%s", parameter));
		try {
			return ReportesClientImplCommon.findReportes(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countReportes(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countReportes:%s", parameter));
		try {
			return ReportesClientImplCommon.countReportes(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpadataReportesApi> findEntriesReportes(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesReportes:"+parameter);
		try {
			return ReportesClientImplCommon.findEntriesReportes(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public void deleteReportes(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteReportes:%s", parameter));
		try {
			ReportesClientImplCommon.deleteReportes(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	@Override
	public SuscripcionesData consultaSuscripcionesNotificaciones(StringParameter parameter) throws SmException {
		logger.info(String.format("consultaSuscripcionesNotificaciones:%s", parameter));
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
	public void actualizarSuscripciones(ActualizarSuscripcionesParameter parameter) throws SmException {
		logger.info(String.format("actualizarSuscripciones:%s", parameter));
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
	public List<SmpadataNotificacionApi> consultarNotificaciones(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("consultarNotificaciones:%s", parameter));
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
	public void cambiarEstadoNotificaciones(CambiarEstadoNotificacionesParameter parameter) throws SmException {
		logger.info(String.format("cambiarEstadoNotificaciones:%s", parameter));
		try {
			ReportesClientImplCommon.cambiarEstadoNotificaciones(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public GenerarReporteData generarReporte(GenerarReporteParameter parameter) throws SmException {
		logger.info(String.format("generarReporte:%s", parameter));
		try {
			return  ReportesClientImplCommon.generarReporte(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public void enviarNotificacionEmail(EnviarNotificacionEmailParameter parameter) throws SmException {
		logger.info(String.format("enviarNotificacionEmail:%s", parameter));
		try {
			ReportesClientImplCommon.enviarNotificacionEmail(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

}
