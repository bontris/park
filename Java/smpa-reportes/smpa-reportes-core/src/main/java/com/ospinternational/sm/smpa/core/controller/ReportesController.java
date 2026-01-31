package com.ospinternational.sm.smpa.core.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.multipart.MultipartFile;
import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.SmFileSystemMng;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.io.File;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import com.ospinternational.sm.api.enums.manager.ManagerGetOptions;
import com.ospinternational.sm.api.enums.manager.ManagerSetOptions;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.data.list.FilterCondition;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.manager.ManagerParameter;
import com.ospinternational.sm.api.response.IntegerResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.response.DataListResponse;
import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.parameter.manager.SmDataSetParameter;
import com.ospinternational.sm.api.response.manager.SmDataSetResponse;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.response.ValidationFieldResponse;
import com.ospinternational.sm.api.util.ResponseValues;
import com.ospinternational.sm.smpa.core.business.ReportesCoreBusiness;
import com.ospinternational.sm.smpa.api.util.reportes.ReportesModelApiUtil;
import com.ospinternational.sm.smpa.core.config.ReportesCoreConfig;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.smpa.api.defaults.enums.reportes.FilterReportesApi;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionBooleanEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEnumTypeEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionNumberEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionWithoutValues;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataTemaResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataTemaListResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataSuscripcionTemaResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataSuscripcionTemaListResponse;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataMensajeResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataMensajeListResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionListResponse;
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
 * Controlador REST del Microservicio
 * @author OSP International
 *
 */
@RestController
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
	@RequestMapping("/findTema")
    public DataResponse<SmpadataTemaApi> findTema(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findTema", parameter);
			return reportesCoreBusiness.findTema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countTema")
    public CountResponse countTema(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "countTema", parameter);
			return reportesCoreBusiness.countTema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesTema")
    public DataListResponse<SmpadataTemaApi> findEntriesTema(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findEntriesTema", parameter);
			return reportesCoreBusiness.findEntriesTema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveTema")
    public IdResponse saveTema(@RequestBody DataParameter<SmpadataTemaApi> parameter) {
    	if(isInfo) logger.info("saveTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "create", parameter);
			return reportesCoreBusiness.saveTema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteTema")
    public SmBaseResponse deleteTema(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "deleteTema", parameter);
			return reportesCoreBusiness.deleteTema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Tema
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @RequestMapping("/createTema")
    public IdResponse createTema(@RequestBody SmpadataTemaCreateParameter parameter) {
    	if(isInfo) logger.info("createTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "createTema", parameter);
			return reportesCoreBusiness.createTema(parameter);
		} catch (SmException e) {
			logger.warn("SmException: " + parameter + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception: " + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	

	/* **********************************************************************
	 * Metodos SuscripcionTema
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findSuscripcionTema")
    public DataResponse<SmpadataSuscripcionTemaApi> findSuscripcionTema(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findSuscripcionTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findSuscripcionTema", parameter);
			return reportesCoreBusiness.findSuscripcionTema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countSuscripcionTema")
    public CountResponse countSuscripcionTema(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countSuscripcionTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "countSuscripcionTema", parameter);
			return reportesCoreBusiness.countSuscripcionTema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesSuscripcionTema")
    public DataListResponse<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesSuscripcionTema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findEntriesSuscripcionTema", parameter);
			return reportesCoreBusiness.findEntriesSuscripcionTema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Mensaje
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findMensaje")
    public DataResponse<SmpadataMensajeApi> findMensaje(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findMensaje", parameter);
			return reportesCoreBusiness.findMensaje(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countMensaje")
    public CountResponse countMensaje(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "countMensaje", parameter);
			return reportesCoreBusiness.countMensaje(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesMensaje")
    public DataListResponse<SmpadataMensajeApi> findEntriesMensaje(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findEntriesMensaje", parameter);
			return reportesCoreBusiness.findEntriesMensaje(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveMensaje")
    public IdResponse saveMensaje(@RequestBody DataParameter<SmpadataMensajeApi> parameter) {
    	if(isInfo) logger.info("saveMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "create", parameter);
			return reportesCoreBusiness.saveMensaje(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteMensaje")
    public SmBaseResponse deleteMensaje(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "deleteMensaje", parameter);
			return reportesCoreBusiness.deleteMensaje(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Mensaje
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @RequestMapping("/createMensaje")
    public IdResponse createMensaje(@RequestBody SmpadataMensajeCreateParameter parameter) {
    	if(isInfo) logger.info("createMensaje:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "createMensaje", parameter);
			return reportesCoreBusiness.createMensaje(parameter);
		} catch (SmException e) {
			logger.warn("SmException: " + parameter + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception: " + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	

	/* **********************************************************************
	 * Metodos Notificacion
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findNotificacion")
    public DataResponse<SmpadataNotificacionApi> findNotificacion(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findNotificacion:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findNotificacion", parameter);
			return reportesCoreBusiness.findNotificacion(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countNotificacion")
    public CountResponse countNotificacion(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countNotificacion:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "countNotificacion", parameter);
			return reportesCoreBusiness.countNotificacion(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesNotificacion")
    public DataListResponse<SmpadataNotificacionApi> findEntriesNotificacion(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesNotificacion:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "findEntriesNotificacion", parameter);
			return reportesCoreBusiness.findEntriesNotificacion(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/deleteNotificacion")
    public SmBaseResponse deleteNotificacion(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteNotificacion:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "deleteNotificacion", parameter);
			return reportesCoreBusiness.deleteNotificacion(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    @RequestMapping("/consultaSuscripcionesNotificaciones")
    public SuscripcionesDataResponse consultaSuscripcionesNotificaciones(@RequestBody StringParameter parameter) {
    	if(isInfo) logger.info("consultaSuscripcionesNotificaciones:");
    	
		try {

			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "consultaSuscripcionesNotificaciones", parameter);
			return reportesCoreBusiness.consultaSuscripcionesNotificaciones(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SuscripcionesDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SuscripcionesDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/actualizarSuscripciones")
    public SmBaseResponse actualizarSuscripciones(@RequestBody ActualizarSuscripcionesParameter parameter) {
    	if(isInfo) logger.info("actualizarSuscripciones:");
    	
		try {

			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "actualizarSuscripciones", parameter);
			return reportesCoreBusiness.actualizarSuscripciones(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/consultarNotificaciones")
    public SmpadataNotificacionListResponse consultarNotificaciones(@RequestBody SmBaseParameter parameter) {
    	if(isInfo) logger.info("consultarNotificaciones:");
    	
		try {

			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "consultarNotificaciones", parameter);
			return reportesCoreBusiness.consultarNotificaciones(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmpadataNotificacionListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmpadataNotificacionListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/cambiarEstadoNotificaciones")
    public SmBaseResponse cambiarEstadoNotificaciones(@RequestBody CambiarEstadoNotificacionesParameter parameter) {
    	if(isInfo) logger.info("cambiarEstadoNotificaciones:");
    	
		try {

			validateParameterHeader(parameter, reportesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "cambiarEstadoNotificaciones", parameter);
			return reportesCoreBusiness.cambiarEstadoNotificaciones(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	

    /**
     * Consulta RestFULL de entidades (findEntries) para cualquier entidad
     */
    @RequestMapping(value="/query", method= {RequestMethod.POST, RequestMethod.GET})  
    public Object query(
    		@RequestParam(required=true) String entity, 
    		@RequestParam(required=false, defaultValue="0") Integer page,
    		@RequestParam(required=false, defaultValue="100") Integer pageSize,
    		@RequestParam(required=false, defaultValue="id") String sort,
    		@RequestParam(required=false, defaultValue="ASC") String sortOrder,
			@RequestParam(required=false) String codigo,
			@RequestParam(required=false) String contenido,
			@RequestParam(required=false) String habilitadoPerfilTaller,
			@RequestParam(required=false) String creacion,
			@RequestParam(required=false) String fechaEntregado,
			@RequestParam(required=false) String nombre,
			@RequestParam(required=false) String usuarioId,
			@RequestParam(required=false) String usuarioCreacion,
			@RequestParam(required=false) String fecha,
			@RequestParam(required=false) String fechaEnvio,
			@RequestParam(required=false) String temaId,
			@RequestParam(required=false) String habilitadoPerfilEntidad,
			@RequestParam(required=false) String asunto,
			@RequestParam(required=false) String procesado,
			@RequestParam(required=false) String mensajeId,
			@RequestParam(required=false) String entregado,
			@RequestParam(required=false) String leido,
			@RequestParam(required=false) String habilitado,
			@RequestParam(required=false) String habilitadoPerfilAdministrador,
			@RequestParam(required=false) String habilitadoPerfilSupervisor,
			@RequestParam(required=false) String fechaLeido,
			@RequestParam(required=false) String habilitadoEmail,
    		@RequestParam(required=false, defaultValue="sm") String tenantId
    		) {
    		if(isInfo) logger.info("query:"+entity);
    		
    		ApiHeader header= new ApiHeader(reportesCoreConfig.getCoreName(), reportesCoreConfig.getSystemUserId(), tenantId);
    		
    		String sortField[] = new String[1]; 
    		sortField[0] = sort;   		
    		int offset=pageSize*page;
    		if(!sortOrder.equals("ASC")) sortOrder = "DESC"; //Controla envio de valor invalido
			SmPagination pagination=new SmPagination(offset, pageSize, page, sortField, sortOrder);
			ListPageParameter parameter= new ListPageParameter(pagination, header);
			parameter.setFastQuery(true);
			List<FilterItem> filterList = new ArrayList<FilterItem>();
			parameter.setFilterList(filterList);
			
			try {
		if(entity.equals("Tema")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.TEMA_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.TEMA_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.TEMA_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.TEMA_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(habilitado != null) {
				 if(habilitado.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.TEMA_HABILITADO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.TEMA_HABILITADO, Boolean.valueOf(habilitado), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(habilitadoPerfilAdministrador != null) {
				 if(habilitadoPerfilAdministrador.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.TEMA_HABILITADOPERFILADMINISTRADOR, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.TEMA_HABILITADOPERFILADMINISTRADOR, Boolean.valueOf(habilitadoPerfilAdministrador), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(habilitadoPerfilSupervisor != null) {
				 if(habilitadoPerfilSupervisor.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.TEMA_HABILITADOPERFILSUPERVISOR, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.TEMA_HABILITADOPERFILSUPERVISOR, Boolean.valueOf(habilitadoPerfilSupervisor), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(habilitadoPerfilEntidad != null) {
				 if(habilitadoPerfilEntidad.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.TEMA_HABILITADOPERFILENTIDAD, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.TEMA_HABILITADOPERFILENTIDAD, Boolean.valueOf(habilitadoPerfilEntidad), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(habilitadoPerfilTaller != null) {
				 if(habilitadoPerfilTaller.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.TEMA_HABILITADOPERFILTALLER, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.TEMA_HABILITADOPERFILTALLER, Boolean.valueOf(habilitadoPerfilTaller), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(habilitadoEmail != null) {
				 if(habilitadoEmail.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.TEMA_HABILITADOEMAIL, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.TEMA_HABILITADOEMAIL, Boolean.valueOf(habilitadoEmail), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			return reportesCoreBusiness.findEntriesTema(parameter).getData();
		} else
		if(entity.equals("SuscripcionTema")){
			 if(temaId != null) {
				 if(temaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.SUSCRIPCIONTEMA_TEMA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(temaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterReportesApi.SUSCRIPCIONTEMA_TEMA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(usuarioId != null) {
				 if(usuarioId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.SUSCRIPCIONTEMA_USUARIOID, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.SUSCRIPCIONTEMA_USUARIOID, Long.valueOf(usuarioId), FilterConditionNumberEnum.FIRST_EQUAL));
			} 
			return reportesCoreBusiness.findEntriesSuscripcionTema(parameter).getData();
		} else
		if(entity.equals("Mensaje")){
			 if(temaId != null) {
				 if(temaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.MENSAJE_TEMA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(temaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterReportesApi.MENSAJE_TEMA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(asunto != null) {
				 if(asunto.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.MENSAJE_ASUNTO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.MENSAJE_ASUNTO, asunto, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(contenido != null) {
				 if(contenido.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.MENSAJE_CONTENIDO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.MENSAJE_CONTENIDO, contenido, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(fechaEnvio != null) {
				 String[] dates = fechaEnvio.split("-");
				 if(fechaEnvio.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.MENSAJE_FECHAENVIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterReportesApi.MENSAJE_FECHAENVIO, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(creacion != null) {
				 String[] dates = creacion.split("-");
				 if(creacion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.MENSAJE_CREACION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterReportesApi.MENSAJE_CREACION, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(usuarioCreacion != null) {
				 if(usuarioCreacion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.MENSAJE_USUARIOCREACION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.MENSAJE_USUARIOCREACION, usuarioCreacion, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(procesado != null) {
				 if(procesado.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.MENSAJE_PROCESADO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.MENSAJE_PROCESADO, Boolean.valueOf(procesado), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			return reportesCoreBusiness.findEntriesMensaje(parameter).getData();
		} else
		if(entity.equals("Notificacion")){
			 if(mensajeId != null) {
				 if(mensajeId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.NOTIFICACION_MENSAJE, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(mensajeId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterReportesApi.NOTIFICACION_MENSAJE, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(usuarioId != null) {
				 if(usuarioId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.NOTIFICACION_USUARIOID, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.NOTIFICACION_USUARIOID, Long.valueOf(usuarioId), FilterConditionNumberEnum.FIRST_EQUAL));
			} 
			 if(fecha != null) {
				 String[] dates = fecha.split("-");
				 if(fecha.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.NOTIFICACION_FECHA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterReportesApi.NOTIFICACION_FECHA, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(entregado != null) {
				 if(entregado.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.NOTIFICACION_ENTREGADO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.NOTIFICACION_ENTREGADO, Boolean.valueOf(entregado), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(fechaEntregado != null) {
				 String[] dates = fechaEntregado.split("-");
				 if(fechaEntregado.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.NOTIFICACION_FECHAENTREGADO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterReportesApi.NOTIFICACION_FECHAENTREGADO, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(leido != null) {
				 if(leido.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.NOTIFICACION_LEIDO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.NOTIFICACION_LEIDO, Boolean.valueOf(leido), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(fechaLeido != null) {
				 String[] dates = fechaLeido.split("-");
				 if(fechaLeido.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.NOTIFICACION_FECHALEIDO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterReportesApi.NOTIFICACION_FECHALEIDO, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			return reportesCoreBusiness.findEntriesNotificacion(parameter).getData();
		} else
				{
					logger.warn("Entity no valida:"+entity);				
				}
			} catch (SmException e) {
				logger.error("Error query findEntries:"+entity+":"+e);
			}			

    	return null;
    }

    /**
     * Consulta RestFULL de entidad por id (find) para cualquier entidad
     */
    @RequestMapping(value="/get", method= {RequestMethod.GET})  
    public ResponseEntity<Object> get(
    		@RequestParam(required=true) String entity, 
    		@RequestParam(required=false) Long id,
    		@RequestParam(required=false) String code, 
    		@RequestParam(required=false, defaultValue="false") Boolean getEmpty,       		
    		@RequestParam(required=false, defaultValue="sm") String tenantId
    		) {
    		if(isInfo) logger.info("query:"+entity);
    		
    		
    		if(getEmpty) {
    		
	
				if(entity.equals("Tema")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpadataTemaApi());
				} else
				if(entity.equals("SuscripcionTema")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpadataSuscripcionTemaApi());
				} else
				if(entity.equals("Mensaje")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpadataMensajeApi());
				} else
				if(entity.equals("Notificacion")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpadataNotificacionApi());
				} else
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Entity invalid:"+entity);
    		}
    		
    		try {
    			ApiHeader header= new ApiHeader(reportesCoreConfig.getCoreName(), reportesCoreConfig.getSystemUserId(), tenantId);
				LongParameter parameter=new LongParameter(id, header);
	
				if(entity.equals("Tema")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterReportesApi.TEMA_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmpadataTemaApi> lr = reportesCoreBusiness.findEntriesTema(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(reportesCoreBusiness.findTema(parameter).getData());
				} else
				if(entity.equals("SuscripcionTema")){
					return ResponseEntity.status(HttpStatus.OK).body(reportesCoreBusiness.findSuscripcionTema(parameter).getData());
				} else
				if(entity.equals("Mensaje")){
					return ResponseEntity.status(HttpStatus.OK).body(reportesCoreBusiness.findMensaje(parameter).getData());
				} else
				if(entity.equals("Notificacion")){
					return ResponseEntity.status(HttpStatus.OK).body(reportesCoreBusiness.findNotificacion(parameter).getData());
				} else
				{
					logger.warn("Entity no valido:"+entity);
					return ResponseEntity.status(HttpStatus.NOT_FOUND).body("invalid entity:"+entity);				
				}
			} catch (Exception e) {
				if(code != null) logger.error("Error query get code:"+code+":"+e);
				else logger.error("Error query get id:"+id+":"+e);
				
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("ERROR:"+e.getMessage());
			}			
	}    		

    /**
     * Guardado (save) RestFULL de entidad para cualquier entidad
     */
	@RequestMapping(value="/save")  
    public ResponseEntity<String> save(
    		@RequestBody Map<String, Object> map, 
    		@RequestParam(required=true) String entity,
    		@RequestParam(required=true) Long userId,
    		@RequestParam(required=false, defaultValue="sm") String tenantId
    		) {
    	if(isInfo) logger.info("save:"+entity);
    	

		try {
			ApiHeader header= new ApiHeader(reportesCoreConfig.getCoreName(), userId, tenantId);
    		
				if(entity.equals("Tema")){
					SmpadataTemaApi tema = ReportesModelApiUtil.bindSmpadataTemaMap2Api(map);
					DataParameter<SmpadataTemaApi> parameter = new DataParameter<SmpadataTemaApi>();
					parameter.setHeader(header);
					parameter.setData(tema);
					reportesCoreBusiness.saveTema(parameter);
				} else
				if(entity.equals("Mensaje")){
					SmpadataMensajeApi mensaje = ReportesModelApiUtil.bindSmpadataMensajeMap2Api(map);
					DataParameter<SmpadataMensajeApi> parameter = new DataParameter<SmpadataMensajeApi>();
					parameter.setHeader(header);
					parameter.setData(mensaje);
					reportesCoreBusiness.saveMensaje(parameter);
				} else
				{
					return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Save OK");
				}
				
		} catch (Exception e) {
			logger.error("Error save entity:"+entity+":",e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error:"+e.getMessage());
		}			

    	return ResponseEntity.status(HttpStatus.OK).body("Save OK");
    }
	/**
	 * Consulta informacion de gestion del Microservicio
	 * @param option OPcion o comando de gestion. Es un parametro GET
	 * @return Respuesta tipo String. No esta limitado a una respuesta especifica
	 */
    @RequestMapping("/smManagerGet")
    public String smManagerGet(@RequestParam(value="option", defaultValue="INFO") String option) {
    	if(isInfo) logger.info("smManagerGet:");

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
			logger.error("Error smManagerGet:"+e);
			return "ERROR:"+e.getMessage();
		}       	 	
    }
    
    /**
     * Url publica que sirve de health check del microservicio
     * @param option cambia la informacion retornada d=(default), detail
     * @return
     */
    @RequestMapping("/public/smhealth")
    public Map<String, Object> smhealth(@RequestParam(value="option", defaultValue="d") String option) {
    	Map<String, Object> map = new HashMap<String, Object>();
    	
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
     * Ejecuta acciones de gestion del Microservicio
     * @param parameter
     * @return Json de respuesta tipo API
     */
    @RequestMapping("/smManagerSet")
    public SmBaseResponse smManagerSet(@RequestBody ManagerParameter parameter) {
    	if(isInfo) logger.info("smManagerSet:");
    	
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
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    
    /**
     * Crea y actualiza un esquema en base de datos por demanda.
     * @param parameter
     * @return
     */
    @RequestMapping("/updateSchema")  
    public SmBaseResponse updateSchema(@RequestBody StringParameter parameter) {
    	if(isInfo) logger.info("updateSchema:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "updateSchema", parameter);
			return reportesCoreBusiness.updateSchema(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmBaseResponse( ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    
    /**
     * Crea datos iniciales o por defecto
     * @param parameter
     * @return
     */
    @RequestMapping("/loadInitData")  
    public SmBaseResponse loadInitData(@RequestBody StringParameter parameter) {
    	if(isInfo) logger.info("loadInitData:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "loadInitData", parameter);
			reportesCoreBusiness.loadInitData(parameter);
			return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmBaseResponse( ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }       
    
    
    /**
     * Recibe un set de datos. Usado para cargas masivas
     * @param parameter
     * @return
     */    
    @RequestMapping("/saveEtlData")
    public SmDataSetResponse saveEtlData(@RequestBody SmDataSetParameter parameter) {
    	if(isInfo) logger.info("saveEtlData:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "saveEtlData", parameter);
			return reportesCoreBusiness.saveEtlData(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmDataSetResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmDataSetResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }
    
    /**
     * Proceso o tarea automatica. El metodo se ejecuta de manera asincrona
     * @param parameter
     * @return
     */
    @RequestMapping("/processTask")  
    public SmBaseResponse processTask(@RequestBody StringParameter parameter) {
    	if(isInfo) logger.info("processTask:");
    	
		try {
			validateParameterHeader(parameter, reportesCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(reportesCoreConfig.getCoreName(), "processTask", parameter);
			reportesCoreBusiness.processTask(parameter);
			return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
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
    	if(reportesCoreConfig.getCoreEnable()==false){
    		if(isInfo) logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
