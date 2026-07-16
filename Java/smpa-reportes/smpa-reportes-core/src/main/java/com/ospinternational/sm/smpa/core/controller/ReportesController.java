package com.ospinternational.sm.smpa.core.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Map;
import java.util.HashMap;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import com.ospinternational.sm.smpa.core.config.ReportesCoreConfig;
import com.ospinternational.sm.smpa.core.business.ReportesCoreBusiness;
import com.ospinternational.sm.smpa.api.response.reportes.SuscripcionesDataResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionListResponse;
import com.ospinternational.sm.smpa.api.response.reportes.GenerarReporteDataResponse;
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
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.api.util.ResponseValues;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.response.DataListResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.parameter.manager.ManagerParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.enums.manager.ManagerSetOptions;
import com.ospinternational.sm.api.enums.manager.ManagerGetOptions;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.smpa.api.data.pojo.reportes.GenerarReporteData;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Controlador REST del Microservicio
 * @author OSP International
 *
 */
@RestController
@OpenAPIDefinition(info = @Info(title="smpa-reportes-core", description="Gestión de Reportes e Informes", version="1.2.0"))
public class ReportesController extends SmBaseController {
	
	@Autowired
	private ReportesCoreConfig reportesCoreConfig;
	
	@Autowired
	private ReportesCoreBusiness reportesCoreBusiness;
	
	@Autowired
	private SmCoreSecurityBusiness smCoreSecurityBusiness;


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Tema
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Tema")
	@PostMapping(value="/findTema")
    public DataResponse<SmpadataTemaApi> findTema(@RequestBody LongParameter parameter) {
    	 logger.info("findTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findTema", parameter);
			return reportesCoreBusiness.findTema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Tema")
    @PostMapping(value="/countTema")
    public CountResponse countTema(@RequestBody ListPageParameter parameter) {
    	 logger.info("countTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "countTema", parameter);
			return reportesCoreBusiness.countTema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Tema")
    @PostMapping(value="/findEntriesTema")
    public DataListResponse<SmpadataTemaApi> findEntriesTema(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findEntriesTema", parameter);
			return reportesCoreBusiness.findEntriesTema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Tema")
    @PostMapping(value="/saveTema")
    public IdResponse saveTema(@RequestBody DataParameter<SmpadataTemaApi> parameter) {
    	 logger.info("saveTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "saveTema", parameter);
			return reportesCoreBusiness.saveTema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Tema")
    @PostMapping(value="/deleteTema")
    public SmBaseResponse deleteTema(@RequestBody LongParameter parameter) {
    	 logger.info("deleteTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "deleteTema", parameter);
			return reportesCoreBusiness.deleteTema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Tema
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @Operation(summary = "Crea registro Tema")
    @PostMapping(value="/createTema")
    public IdResponse createTema(@RequestBody SmpadataTemaCreateParameter parameter) {
    	 logger.info("createTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "createTema", parameter);
			return reportesCoreBusiness.createTema(parameter);
		} catch (SmException e) {
						logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
						logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	

	/* **********************************************************************
	 * Metodos SuscripcionTema
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro SuscripcionTema")
	@PostMapping(value="/findSuscripcionTema")
    public DataResponse<SmpadataSuscripcionTemaApi> findSuscripcionTema(@RequestBody LongParameter parameter) {
    	 logger.info("findSuscripcionTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findSuscripcionTema", parameter);
			return reportesCoreBusiness.findSuscripcionTema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de SuscripcionTema")
    @PostMapping(value="/countSuscripcionTema")
    public CountResponse countSuscripcionTema(@RequestBody ListPageParameter parameter) {
    	 logger.info("countSuscripcionTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "countSuscripcionTema", parameter);
			return reportesCoreBusiness.countSuscripcionTema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros SuscripcionTema")
    @PostMapping(value="/findEntriesSuscripcionTema")
    public DataListResponse<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesSuscripcionTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findEntriesSuscripcionTema", parameter);
			return reportesCoreBusiness.findEntriesSuscripcionTema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Mensaje
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Mensaje")
	@PostMapping(value="/findMensaje")
    public DataResponse<SmpadataMensajeApi> findMensaje(@RequestBody LongParameter parameter) {
    	 logger.info("findMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findMensaje", parameter);
			return reportesCoreBusiness.findMensaje(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Mensaje")
    @PostMapping(value="/countMensaje")
    public CountResponse countMensaje(@RequestBody ListPageParameter parameter) {
    	 logger.info("countMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "countMensaje", parameter);
			return reportesCoreBusiness.countMensaje(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Mensaje")
    @PostMapping(value="/findEntriesMensaje")
    public DataListResponse<SmpadataMensajeApi> findEntriesMensaje(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findEntriesMensaje", parameter);
			return reportesCoreBusiness.findEntriesMensaje(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Mensaje")
    @PostMapping(value="/saveMensaje")
    public IdResponse saveMensaje(@RequestBody DataParameter<SmpadataMensajeApi> parameter) {
    	 logger.info("saveMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "saveMensaje", parameter);
			return reportesCoreBusiness.saveMensaje(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Mensaje")
    @PostMapping(value="/deleteMensaje")
    public SmBaseResponse deleteMensaje(@RequestBody LongParameter parameter) {
    	 logger.info("deleteMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "deleteMensaje", parameter);
			return reportesCoreBusiness.deleteMensaje(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Mensaje
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @Operation(summary = "Crea registro Mensaje")
    @PostMapping(value="/createMensaje")
    public IdResponse createMensaje(@RequestBody SmpadataMensajeCreateParameter parameter) {
    	 logger.info("createMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "createMensaje", parameter);
			return reportesCoreBusiness.createMensaje(parameter);
		} catch (SmException e) {
						logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
						logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	

	/* **********************************************************************
	 * Metodos Notificacion
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Notificacion")
	@PostMapping(value="/findNotificacion")
    public DataResponse<SmpadataNotificacionApi> findNotificacion(@RequestBody LongParameter parameter) {
    	 logger.info("findNotificacion:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findNotificacion", parameter);
			return reportesCoreBusiness.findNotificacion(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Notificacion")
    @PostMapping(value="/countNotificacion")
    public CountResponse countNotificacion(@RequestBody ListPageParameter parameter) {
    	 logger.info("countNotificacion:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "countNotificacion", parameter);
			return reportesCoreBusiness.countNotificacion(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Notificacion")
    @PostMapping(value="/findEntriesNotificacion")
    public DataListResponse<SmpadataNotificacionApi> findEntriesNotificacion(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesNotificacion:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findEntriesNotificacion", parameter);
			return reportesCoreBusiness.findEntriesNotificacion(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Elimina registro Notificacion")
    @PostMapping(value="/deleteNotificacion")
    public SmBaseResponse deleteNotificacion(@RequestBody LongParameter parameter) {
    	 logger.info("deleteNotificacion:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "deleteNotificacion", parameter);
			return reportesCoreBusiness.deleteNotificacion(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos Reportes
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Reportes")
	@PostMapping(value="/findReportes")
    public DataResponse<SmpadataReportesApi> findReportes(@RequestBody LongParameter parameter) {
    	 logger.info("findReportes:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findReportes", parameter);
			return reportesCoreBusiness.findReportes(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Reportes")
    @PostMapping(value="/countReportes")
    public CountResponse countReportes(@RequestBody ListPageParameter parameter) {
    	 logger.info("countReportes:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "countReportes", parameter);
			return reportesCoreBusiness.countReportes(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Reportes")
    @PostMapping(value="/findEntriesReportes")
    public DataListResponse<SmpadataReportesApi> findEntriesReportes(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesReportes:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findEntriesReportes", parameter);
			return reportesCoreBusiness.findEntriesReportes(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Elimina registro Reportes")
    @PostMapping(value="/deleteReportes")
    public SmBaseResponse deleteReportes(@RequestBody LongParameter parameter) {
    	 logger.info("deleteReportes:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "deleteReportes", parameter);
			return reportesCoreBusiness.deleteReportes(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    @Operation(summary = "Consulta Suscripciones Notificaciones")
    @PostMapping(value="/consultaSuscripcionesNotificaciones")
    public SuscripcionesDataResponse consultaSuscripcionesNotificaciones(@RequestBody StringParameter parameter) {
    	 logger.info("consultaSuscripcionesNotificaciones:");
    	
		try {

			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "consultaSuscripcionesNotificaciones", parameter);
			return reportesCoreBusiness.consultaSuscripcionesNotificaciones(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SuscripcionesDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SuscripcionesDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Cambia configuracion d elas suscripciones")
    @PostMapping(value="/actualizarSuscripciones")
    public SmBaseResponse actualizarSuscripciones(@RequestBody ActualizarSuscripcionesParameter parameter) {
    	 logger.info("actualizarSuscripciones:");
    	
		try {

			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "actualizarSuscripciones", parameter);
			return reportesCoreBusiness.actualizarSuscripciones(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta notificaciones Nuevas para mensajes PUSH")
    @PostMapping(value="/consultarNotificaciones")
    public SmpadataNotificacionListResponse consultarNotificaciones(@RequestBody SmBaseParameter parameter) {
    	 logger.info("consultarNotificaciones:");
    	
		try {

			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "consultarNotificaciones", parameter);
			return reportesCoreBusiness.consultarNotificaciones(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpadataNotificacionListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpadataNotificacionListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Cambiar el estado de notificaciones")
    @PostMapping(value="/cambiarEstadoNotificaciones")
    public SmBaseResponse cambiarEstadoNotificaciones(@RequestBody CambiarEstadoNotificacionesParameter parameter) {
    	 logger.info("cambiarEstadoNotificaciones:");
    	
		try {

			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "cambiarEstadoNotificaciones", parameter);
			return reportesCoreBusiness.cambiarEstadoNotificaciones(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Generar Reporte")
    @PostMapping(value="/generarReporte")
    public GenerarReporteDataResponse generarReporte(@RequestBody GenerarReporteParameter parameter) {
    	 logger.info("generarReporte:");
    	
		try {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:function_generarReporte: ***


			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "generarReporte", parameter);
			GenerarReporteData data = reportesCoreBusiness.verificarReporte(parameter);			
			if(data.getReporteCodigoMedia() == null ) reportesCoreBusiness.generarReporte(parameter);
			return new GenerarReporteDataResponse(data, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());	
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new GenerarReporteDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new GenerarReporteDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Enviar notificacion email")
    @PostMapping(value="/enviarNotificacionEmail")
    public SmBaseResponse enviarNotificacionEmail(@RequestBody EnviarNotificacionEmailParameter parameter) {
    	 logger.info("enviarNotificacionEmail:");
    	
		try {

			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "enviarNotificacionEmail", parameter);
			return reportesCoreBusiness.enviarNotificacionEmail(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    
    /**
     * Crea y actualiza un esquema en base de datos por demanda.
     * @param parameter
     * @return
     */
	@Operation(summary = "Crea y actualiza un esquema en base de datos por demanda.")     
    @PostMapping(value="/updateSchema")  
    public SmBaseResponse updateSchema(@RequestBody StringParameter parameter) {
    	 logger.info("updateSchema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "updateSchema", parameter);
			return reportesCoreBusiness.updateSchema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse( ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    /**
     * Url publica que sirve de health check del microservicio
     * @param option cambia la informacion retornada d=(default), detail
     * @return
     */
	@Operation(summary = "Url publica que sirve de health check del microservicio")     
    @GetMapping(value="/public/smhealth")
    public Map<String, Object> smhealth(@RequestParam(value="option", defaultValue="d") String option) {
    	Map<String, Object> map = new HashMap<>();
    	
    	if(option.equals("d")) {
    		map.put("enable", reportesCoreConfig.getCoreEnable());
    	}else if(option.equals("detail")) {
        	map.put("name", reportesCoreConfig.getCoreName());
        	map.put("version", reportesCoreConfig.getCoreVersion());
        	map.put("enable", reportesCoreConfig.getCoreEnable());   		
    	}
    	return map;   	
    }   

	/**
	 * Consulta informacion de gestion del Microservicio
	 * @param option OPcion o comando de gestion. Es un parametro GET
	 * @return Respuesta tipo String. No esta limitado a una respuesta especifica
	 */
	@Operation(summary = "Consulta informacion de gestion del Microservicio")
    @GetMapping(value="/smManagerGet")
    public String smManagerGet(@RequestParam(value="option", defaultValue="INFO") String option) {
    	 logger.info("smManagerGet:");

    	try {	    	
	    	if(ManagerGetOptions.INFO.name().equals(option)){
	    		return super.info(reportesCoreConfig.getCoreName(), reportesCoreConfig.getCoreVersion()); 
	    	}else   	
	    	if(ManagerGetOptions.ENABLED.name().equals(option)){
	    		return reportesCoreConfig.getCoreEnable().toString(); 
	    	}else {
	    		return reportesCoreBusiness.smManagerGet(option); 	
	    	}
		} catch (Exception e) {
			logger.error(String.format("Error smManagerGet:%s",e));
			return "ERROR:"+e.getMessage();
		}       	 	
    } 
    
    /**
     * Ejecuta acciones de gestion del Microservicio
     * @param parameter
     * @return Json de respuesta tipo API
     */
	@Operation(summary = "Ejecuta acciones de gestion del Microservicio ENABLE,DISABLE")     
    @PostMapping(value="/smManagerSet")
    public SmBaseResponse smManagerSet(@RequestBody ManagerParameter parameter) {
    	 logger.info("smManagerSet:");
    	
    	try{   
        	if(ManagerSetOptions.ENABLE.name().equals(parameter.getAction())){
        		reportesCoreConfig.setCoreEnable(true);
        	}else
        		if(ManagerSetOptions.DISABLE.name().equals(parameter.getAction())){
        		reportesCoreConfig.setCoreEnable(false);
        	}else { 
        		reportesCoreBusiness.smManagerSet(parameter);
        	}
        	return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    /**
     * Crea datos iniciales o por defecto
     * @param parameter
     * @return
     */
	@Operation(summary = "Crea datos iniciales o por defecto")     
    @PostMapping(value="/loadInitData")  
    public SmBaseResponse loadInitData(@RequestBody StringParameter parameter) {
    	 logger.info("loadInitData:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "loadInitData", parameter);
			reportesCoreBusiness.loadInitData(parameter);
			return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse( ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }       
    
    /**
     * Proceso o tarea automatica. El metodo se ejecuta de manera asincrona
     * @param parameter
     * @return
     */
	@Operation(summary = "Proceso o tarea automatica. El metodo se ejecuta de manera asincrona")     
    @PostMapping(value="/processTask")  
    public SmBaseResponse processTask(@RequestBody StringParameter parameter) {
    	 logger.info("processTask:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "processTask", parameter);
			reportesCoreBusiness.processTask(parameter);
			return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse( ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }
    
	/*
	 * ********************************************************************************************
	 * Metodos privados comunes
	 * ********************************************************************************************
	 */	    
    
    /**
     * Verifica que el CORE este habilitado
     * @throws SmException
     */
    private void checkCoreEnabled() throws SmException{
    	if(Boolean.FALSE.equals(reportesCoreConfig.getCoreEnable())){
    		 logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
