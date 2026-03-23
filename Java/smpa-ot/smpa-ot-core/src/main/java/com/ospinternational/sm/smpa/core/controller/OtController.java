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
import com.ospinternational.sm.smpa.core.business.OtCoreBusiness;
import com.ospinternational.sm.smpa.api.util.ot.OtModelApiUtil;
import com.ospinternational.sm.smpa.core.config.OtCoreConfig;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.smpa.api.defaults.enums.ot.FilterOtApi;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionBooleanEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEnumTypeEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionNumberEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionWithoutValues;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotOrdenTrabajoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotOrdenTrabajoListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotTallerCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioIngresoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioIngresoListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioSalidaResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioSalidaListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotPresupuestoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotPresupuestoListResponse;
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
 * Controlador REST del Microservicio
 * @author OSP International
 *
 */
@RestController
public class OtController extends SmBaseController {
	
	@Autowired
	private OtCoreConfig otCoreConfig;
	
	@Autowired
	private OtCoreBusiness otCoreBusiness;
	
	@Autowired
	private SmCoreSecurityBusiness smCoreSecurityBusiness;


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos OrdenTrabajo
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findOrdenTrabajo")
    public DataResponse<SmpaotOrdenTrabajoApi> findOrdenTrabajo(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findOrdenTrabajo:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findOrdenTrabajo", parameter);
			return otCoreBusiness.findOrdenTrabajo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countOrdenTrabajo")
    public CountResponse countOrdenTrabajo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countOrdenTrabajo:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countOrdenTrabajo", parameter);
			return otCoreBusiness.countOrdenTrabajo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesOrdenTrabajo")
    public DataListResponse<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesOrdenTrabajo:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesOrdenTrabajo", parameter);
			return otCoreBusiness.findEntriesOrdenTrabajo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findEntidad")
    public DataResponse<SmpaotEntidadApi> findEntidad(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntidad", parameter);
			return otCoreBusiness.findEntidad(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countEntidad")
    public CountResponse countEntidad(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countEntidad", parameter);
			return otCoreBusiness.countEntidad(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesEntidad")
    public DataListResponse<SmpaotEntidadApi> findEntriesEntidad(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesEntidad", parameter);
			return otCoreBusiness.findEntriesEntidad(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveEntidad")
    public IdResponse saveEntidad(@RequestBody DataParameter<SmpaotEntidadApi> parameter) {
    	if(isInfo) logger.info("saveEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "create", parameter);
			return otCoreBusiness.saveEntidad(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteEntidad")
    public SmBaseResponse deleteEntidad(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deleteEntidad", parameter);
			return otCoreBusiness.deleteEntidad(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Entidad
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @RequestMapping("/createEntidad")
    public IdResponse createEntidad(@RequestBody SmpaotEntidadCreateParameter parameter) {
    	if(isInfo) logger.info("createEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "createEntidad", parameter);
			return otCoreBusiness.createEntidad(parameter);
		} catch (SmException e) {
			logger.warn("SmException: " + parameter + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception: " + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    
    @RequestMapping("/findAllEntidad")
    public SmpaotEntidadListResponse findAllEntidadList(@RequestBody SmBaseParameter parameter) {
    	if(isInfo) logger.info("findAllEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findAllEntidad", parameter);
			return otCoreBusiness.findAllEntidad(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmpaotEntidadListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmpaotEntidadListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Taller
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findTaller")
    public DataResponse<SmpaotTallerApi> findTaller(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findTaller", parameter);
			return otCoreBusiness.findTaller(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countTaller")
    public CountResponse countTaller(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countTaller", parameter);
			return otCoreBusiness.countTaller(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesTaller")
    public DataListResponse<SmpaotTallerApi> findEntriesTaller(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesTaller", parameter);
			return otCoreBusiness.findEntriesTaller(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveTaller")
    public IdResponse saveTaller(@RequestBody DataParameter<SmpaotTallerApi> parameter) {
    	if(isInfo) logger.info("saveTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "create", parameter);
			return otCoreBusiness.saveTaller(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteTaller")
    public SmBaseResponse deleteTaller(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deleteTaller", parameter);
			return otCoreBusiness.deleteTaller(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Taller
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @RequestMapping("/createTaller")
    public IdResponse createTaller(@RequestBody SmpaotTallerCreateParameter parameter) {
    	if(isInfo) logger.info("createTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "createTaller", parameter);
			return otCoreBusiness.createTaller(parameter);
		} catch (SmException e) {
			logger.warn("SmException: " + parameter + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception: " + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    
    @RequestMapping("/findAllTaller")
    public SmpaotTallerListResponse findAllTallerList(@RequestBody SmBaseParameter parameter) {
    	if(isInfo) logger.info("findAllTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findAllTaller", parameter);
			return otCoreBusiness.findAllTaller(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmpaotTallerListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmpaotTallerListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findTrazabilidadOt")
    public DataResponse<SmpaotTrazabilidadOtApi> findTrazabilidadOt(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findTrazabilidadOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findTrazabilidadOt", parameter);
			return otCoreBusiness.findTrazabilidadOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countTrazabilidadOt")
    public CountResponse countTrazabilidadOt(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countTrazabilidadOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countTrazabilidadOt", parameter);
			return otCoreBusiness.countTrazabilidadOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesTrazabilidadOt")
    public DataListResponse<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesTrazabilidadOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesTrazabilidadOt", parameter);
			return otCoreBusiness.findEntriesTrazabilidadOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos FormularioIngreso
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findFormularioIngreso")
    public DataResponse<SmpaotFormularioIngresoApi> findFormularioIngreso(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findFormularioIngreso:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findFormularioIngreso", parameter);
			return otCoreBusiness.findFormularioIngreso(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countFormularioIngreso")
    public CountResponse countFormularioIngreso(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countFormularioIngreso:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countFormularioIngreso", parameter);
			return otCoreBusiness.countFormularioIngreso(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesFormularioIngreso")
    public DataListResponse<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesFormularioIngreso:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesFormularioIngreso", parameter);
			return otCoreBusiness.findEntriesFormularioIngreso(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveFormularioIngreso")
    public IdResponse saveFormularioIngreso(@RequestBody DataParameter<SmpaotFormularioIngresoApi> parameter) {
    	if(isInfo) logger.info("saveFormularioIngreso:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "create", parameter);
			return otCoreBusiness.saveFormularioIngreso(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	/* **********************************************************************
	 * Metodos FormularioSalida
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findFormularioSalida")
    public DataResponse<SmpaotFormularioSalidaApi> findFormularioSalida(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findFormularioSalida:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findFormularioSalida", parameter);
			return otCoreBusiness.findFormularioSalida(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countFormularioSalida")
    public CountResponse countFormularioSalida(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countFormularioSalida:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countFormularioSalida", parameter);
			return otCoreBusiness.countFormularioSalida(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesFormularioSalida")
    public DataListResponse<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesFormularioSalida:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesFormularioSalida", parameter);
			return otCoreBusiness.findEntriesFormularioSalida(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveFormularioSalida")
    public IdResponse saveFormularioSalida(@RequestBody DataParameter<SmpaotFormularioSalidaApi> parameter) {
    	if(isInfo) logger.info("saveFormularioSalida:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "create", parameter);
			return otCoreBusiness.saveFormularioSalida(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	/* **********************************************************************
	 * Metodos RepuestosOt
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findRepuestosOt")
    public DataResponse<SmpaotRepuestosOtApi> findRepuestosOt(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findRepuestosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findRepuestosOt", parameter);
			return otCoreBusiness.findRepuestosOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countRepuestosOt")
    public CountResponse countRepuestosOt(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countRepuestosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countRepuestosOt", parameter);
			return otCoreBusiness.countRepuestosOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesRepuestosOt")
    public DataListResponse<SmpaotRepuestosOtApi> findEntriesRepuestosOt(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesRepuestosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesRepuestosOt", parameter);
			return otCoreBusiness.findEntriesRepuestosOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveRepuestosOt")
    public IdResponse saveRepuestosOt(@RequestBody DataParameter<SmpaotRepuestosOtApi> parameter) {
    	if(isInfo) logger.info("saveRepuestosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "create", parameter);
			return otCoreBusiness.saveRepuestosOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteRepuestosOt")
    public SmBaseResponse deleteRepuestosOt(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteRepuestosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deleteRepuestosOt", parameter);
			return otCoreBusiness.deleteRepuestosOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos ServiciosOt
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findServiciosOt")
    public DataResponse<SmpaotServiciosOtApi> findServiciosOt(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findServiciosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findServiciosOt", parameter);
			return otCoreBusiness.findServiciosOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countServiciosOt")
    public CountResponse countServiciosOt(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countServiciosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countServiciosOt", parameter);
			return otCoreBusiness.countServiciosOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesServiciosOt")
    public DataListResponse<SmpaotServiciosOtApi> findEntriesServiciosOt(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesServiciosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesServiciosOt", parameter);
			return otCoreBusiness.findEntriesServiciosOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveServiciosOt")
    public IdResponse saveServiciosOt(@RequestBody DataParameter<SmpaotServiciosOtApi> parameter) {
    	if(isInfo) logger.info("saveServiciosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "create", parameter);
			return otCoreBusiness.saveServiciosOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteServiciosOt")
    public SmBaseResponse deleteServiciosOt(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteServiciosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deleteServiciosOt", parameter);
			return otCoreBusiness.deleteServiciosOt(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findPresupuesto")
    public DataResponse<SmpaotPresupuestoApi> findPresupuesto(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findPresupuesto:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findPresupuesto", parameter);
			return otCoreBusiness.findPresupuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countPresupuesto")
    public CountResponse countPresupuesto(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countPresupuesto:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countPresupuesto", parameter);
			return otCoreBusiness.countPresupuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesPresupuesto")
    public DataListResponse<SmpaotPresupuestoApi> findEntriesPresupuesto(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesPresupuesto:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesPresupuesto", parameter);
			return otCoreBusiness.findEntriesPresupuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/savePresupuesto")
    public IdResponse savePresupuesto(@RequestBody DataParameter<SmpaotPresupuestoApi> parameter) {
    	if(isInfo) logger.info("savePresupuesto:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "create", parameter);
			return otCoreBusiness.savePresupuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deletePresupuesto")
    public SmBaseResponse deletePresupuesto(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deletePresupuesto:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deletePresupuesto", parameter);
			return otCoreBusiness.deletePresupuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    @RequestMapping("/crearOT")
    public CreateItemDataResponse crearOT(@RequestBody CrearOtParameter parameter) {
    	if(isInfo) logger.info("crearOT:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "crearOT", parameter);
			return otCoreBusiness.crearOT(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/editarOt")
    public SmBaseResponse editarOt(@RequestBody EditarOtParameter parameter) {
    	if(isInfo) logger.info("editarOt:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "editarOt", parameter);
			return otCoreBusiness.editarOt(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/actualizarOT")
    public CreateItemDataResponse actualizarOT(@RequestBody ActualizarOtParameter parameter) {
    	if(isInfo) logger.info("actualizarOT:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "actualizarOT", parameter);
			return otCoreBusiness.actualizarOT(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/crearIngreso")
    public CreateItemDataResponse crearIngreso(@RequestBody CrearIngresoParameter parameter) {
    	if(isInfo) logger.info("crearIngreso:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "crearIngreso", parameter);
			return otCoreBusiness.crearIngreso(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/agregarRepuesto")
    public CreateItemDataResponse agregarRepuesto(@RequestBody AgregarRepuestoParameter parameter) {
    	if(isInfo) logger.info("agregarRepuesto:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "agregarRepuesto", parameter);
			return otCoreBusiness.agregarRepuesto(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/agregarServicio")
    public CreateItemDataResponse agregarServicio(@RequestBody AgregarServicioParameter parameter) {
    	if(isInfo) logger.info("agregarServicio:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "agregarServicio", parameter);
			return otCoreBusiness.agregarServicio(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/crearSalida")
    public CreateItemDataResponse crearSalida(@RequestBody CrearSalidaParameter parameter) {
    	if(isInfo) logger.info("crearSalida:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "crearSalida", parameter);
			return otCoreBusiness.crearSalida(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/getTrazabilidadOt")
    public SmpaotTrazabilidadOtListResponse getTrazabilidadOt(@RequestBody GetTrazabilidadOtParameter parameter) {
    	if(isInfo) logger.info("getTrazabilidadOt:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "getTrazabilidadOt", parameter);
			return otCoreBusiness.getTrazabilidadOt(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmpaotTrazabilidadOtListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmpaotTrazabilidadOtListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/getRepuestosOT")
    public SmpaotRepuestosOtListResponse getRepuestosOT(@RequestBody GetRepuestosOtParameter parameter) {
    	if(isInfo) logger.info("getRepuestosOT:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "getRepuestosOT", parameter);
			return otCoreBusiness.getRepuestosOT(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmpaotRepuestosOtListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmpaotRepuestosOtListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/getServiciosOT")
    public SmpaotServiciosOtListResponse getServiciosOT(@RequestBody GetServiciosOtParameter parameter) {
    	if(isInfo) logger.info("getServiciosOT:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "getServiciosOT", parameter);
			return otCoreBusiness.getServiciosOT(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmpaotServiciosOtListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmpaotServiciosOtListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/getNuevosEstadoValidos")
    public ComboItemListResponse getNuevosEstadoValidos(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("getNuevosEstadoValidos:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "getNuevosEstadoValidos", parameter);
			return otCoreBusiness.getNuevosEstadoValidos(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new ComboItemListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new ComboItemListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/getDataTableroControl")
    public SmDashboardDataResponse getDataTableroControl(@RequestBody GetDataTableroControlParameter parameter) {
    	if(isInfo) logger.info("getDataTableroControl:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "getDataTableroControl", parameter);
			return otCoreBusiness.getDataTableroControl(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmDashboardDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmDashboardDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/cargaMasivaFacturas")
    public StringResponse cargaMasivaFacturas(@RequestBody CargaMasivaFacturasParameter parameter) {
    	if(isInfo) logger.info("cargaMasivaFacturas:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "cargaMasivaFacturas", parameter);
			return otCoreBusiness.cargaMasivaFacturas(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new StringResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new StringResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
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
			@RequestParam(required=false) String descripcion,
			@RequestParam(required=false) String codigoServicio,
			@RequestParam(required=false) String estado,
			@RequestParam(required=false) String claseVehiculo,
			@RequestParam(required=false) String fechaFinGarantia,
			@RequestParam(required=false) String evidencia,
			@RequestParam(required=false) String notas,
			@RequestParam(required=false) String entidadId,
			@RequestParam(required=false) String formularioIngresoId,
			@RequestParam(required=false) String nombre,
			@RequestParam(required=false) String prioridad,
			@RequestParam(required=false) String usuarioCreacion,
			@RequestParam(required=false) String marca,
			@RequestParam(required=false) String otId,
			@RequestParam(required=false) String alarma,
			@RequestParam(required=false) String celularResponsable,
			@RequestParam(required=false) String fechaInicio,
			@RequestParam(required=false) String mensajesSistema,
			@RequestParam(required=false) String fechaLimite,
			@RequestParam(required=false) String recibeASatisfaccion,
			@RequestParam(required=false) String alias,
			@RequestParam(required=false) String placa,
			@RequestParam(required=false) String cierre,
			@RequestParam(required=false) String codigo,
			@RequestParam(required=false) String fotoPlaca,
			@RequestParam(required=false) String ultimaActualizacion,
			@RequestParam(required=false) String datosExtraVehiculo,
			@RequestParam(required=false) String tipoCombustible,
			@RequestParam(required=false) String responsable,
			@RequestParam(required=false) String tallerId,
			@RequestParam(required=false) String facturaServicios,
			@RequestParam(required=false) String tieneHerramientas,
			@RequestParam(required=false) String categoria,
			@RequestParam(required=false) String aprobado,
			@RequestParam(required=false) String creacion,
			@RequestParam(required=false) String formularioSalidaId,
			@RequestParam(required=false) String adicional,
			@RequestParam(required=false) String fechaFin,
			@RequestParam(required=false) String firma,
			@RequestParam(required=false) String codigoRepuesto,
			@RequestParam(required=false) String facturaRepuestos,
			@RequestParam(required=false) String nombreServicio,
			@RequestParam(required=false) String fecha,
			@RequestParam(required=false) String fotoKilometraje,
			@RequestParam(required=false) String serie,
			@RequestParam(required=false) String usuario,
			@RequestParam(required=false) String emailResponsable,
			@RequestParam(required=false) String nombreRepuesto,
    		@RequestParam(required=false, defaultValue="sm") String tenantId
    		) {
    		if(isInfo) logger.info("query:"+entity);
    		
    		ApiHeader header= new ApiHeader(otCoreConfig.getCoreName(), otCoreConfig.getSystemUserId(), tenantId);
    		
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
		if(entity.equals("OrdenTrabajo")){
			 if(placa != null) {
				 if(placa.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_PLACA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ORDENTRABAJO_PLACA, placa, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(alias != null) {
				 if(alias.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_ALIAS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ORDENTRABAJO_ALIAS, alias, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(marca != null) {
				 if(marca.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_MARCA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ORDENTRABAJO_MARCA, marca, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(serie != null) {
				 if(serie.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_SERIE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ORDENTRABAJO_SERIE, serie, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(claseVehiculo != null) {
				 if(claseVehiculo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_CLASEVEHICULO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ORDENTRABAJO_CLASEVEHICULO, claseVehiculo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(datosExtraVehiculo != null) {
				 if(datosExtraVehiculo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_DATOSEXTRAVEHICULO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ORDENTRABAJO_DATOSEXTRAVEHICULO, datosExtraVehiculo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(creacion != null) {
				 String[] dates = creacion.split("-");
				 if(creacion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_CREACION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.ORDENTRABAJO_CREACION, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(usuarioCreacion != null) {
				 if(usuarioCreacion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_USUARIOCREACION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ORDENTRABAJO_USUARIOCREACION, usuarioCreacion, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(entidadId != null) {
				 if(entidadId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_ENTIDAD, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(entidadId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterOtApi.ORDENTRABAJO_ENTIDAD, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(prioridad != null) {
				 if(prioridad.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_PRIORIDAD, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemEnumCodeList(FilterOtApi.ORDENTRABAJO_PRIORIDAD, Arrays.asList(prioridad.split(";")), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			} 
			 if(estado != null) {
				 if(estado.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_ESTADO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemEnumCodeList(FilterOtApi.ORDENTRABAJO_ESTADO, Arrays.asList(estado.split(";")), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			} 
			 if(descripcion != null) {
				 if(descripcion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_DESCRIPCION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ORDENTRABAJO_DESCRIPCION, descripcion, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(tallerId != null) {
				 if(tallerId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_TALLER, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tallerId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterOtApi.ORDENTRABAJO_TALLER, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(formularioIngresoId != null) {
				 if(formularioIngresoId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_FORMULARIOINGRESOID, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.ORDENTRABAJO_FORMULARIOINGRESOID, Long.valueOf(formularioIngresoId), FilterConditionNumberEnum.FIRST_EQUAL));
			} 
			 if(formularioSalidaId != null) {
				 if(formularioSalidaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_FORMULARIOSALIDAID, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.ORDENTRABAJO_FORMULARIOSALIDAID, Long.valueOf(formularioSalidaId), FilterConditionNumberEnum.FIRST_EQUAL));
			} 
			 if(cierre != null) {
				 String[] dates = cierre.split("-");
				 if(cierre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_CIERRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.ORDENTRABAJO_CIERRE, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(notas != null) {
				 if(notas.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_NOTAS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ORDENTRABAJO_NOTAS, notas, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(alarma != null) {
				 if(alarma.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_ALARMA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.ORDENTRABAJO_ALARMA, Boolean.valueOf(alarma), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(facturaRepuestos != null) {
				 if(facturaRepuestos.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_FACTURAREPUESTOS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ORDENTRABAJO_FACTURAREPUESTOS, facturaRepuestos, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(facturaServicios != null) {
				 if(facturaServicios.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ORDENTRABAJO_FACTURASERVICIOS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ORDENTRABAJO_FACTURASERVICIOS, facturaServicios, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return otCoreBusiness.findEntriesOrdenTrabajo(parameter).getData();
		} else
		if(entity.equals("Entidad")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ENTIDAD_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ENTIDAD_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.ENTIDAD_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.ENTIDAD_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return otCoreBusiness.findEntriesEntidad(parameter).getData();
		} else
		if(entity.equals("Taller")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.TALLER_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.TALLER_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.TALLER_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.TALLER_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return otCoreBusiness.findEntriesTaller(parameter).getData();
		} else
		if(entity.equals("TrazabilidadOt")){
			 if(otId != null) {
				 if(otId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.TRAZABILIDADOT_OTID, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.TRAZABILIDADOT_OTID, Long.valueOf(otId), FilterConditionNumberEnum.FIRST_EQUAL));
			} 
			 if(fecha != null) {
				 String[] dates = fecha.split("-");
				 if(fecha.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.TRAZABILIDADOT_FECHA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.TRAZABILIDADOT_FECHA, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(fechaFin != null) {
				 String[] dates = fechaFin.split("-");
				 if(fechaFin.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.TRAZABILIDADOT_FECHAFIN, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.TRAZABILIDADOT_FECHAFIN, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(usuario != null) {
				 if(usuario.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.TRAZABILIDADOT_USUARIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.TRAZABILIDADOT_USUARIO, usuario, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(descripcion != null) {
				 if(descripcion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.TRAZABILIDADOT_DESCRIPCION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.TRAZABILIDADOT_DESCRIPCION, descripcion, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(notas != null) {
				 if(notas.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.TRAZABILIDADOT_NOTAS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.TRAZABILIDADOT_NOTAS, notas, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(fechaLimite != null) {
				 String[] dates = fechaLimite.split("-");
				 if(fechaLimite.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.TRAZABILIDADOT_FECHALIMITE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.TRAZABILIDADOT_FECHALIMITE, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			return otCoreBusiness.findEntriesTrazabilidadOt(parameter).getData();
		} else
		if(entity.equals("FormularioIngreso")){
			 if(otId != null) {
				 if(otId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_OTID, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FORMULARIOINGRESO_OTID, Long.valueOf(otId), FilterConditionNumberEnum.FIRST_EQUAL));
			} 
			 if(fecha != null) {
				 String[] dates = fecha.split("-");
				 if(fecha.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_FECHA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FORMULARIOINGRESO_FECHA, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(usuario != null) {
				 if(usuario.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_USUARIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_USUARIO, usuario, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(placa != null) {
				 if(placa.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_PLACA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_PLACA, placa, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(marca != null) {
				 if(marca.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_MARCA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_MARCA, marca, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(serie != null) {
				 if(serie.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_SERIE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_SERIE, serie, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(claseVehiculo != null) {
				 if(claseVehiculo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_CLASEVEHICULO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_CLASEVEHICULO, claseVehiculo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(tipoCombustible != null) {
				 if(tipoCombustible.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_TIPOCOMBUSTIBLE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_TIPOCOMBUSTIBLE, tipoCombustible, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(responsable != null) {
				 if(responsable.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_RESPONSABLE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_RESPONSABLE, responsable, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(celularResponsable != null) {
				 if(celularResponsable.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_CELULARRESPONSABLE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_CELULARRESPONSABLE, celularResponsable, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(emailResponsable != null) {
				 if(emailResponsable.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_EMAILRESPONSABLE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_EMAILRESPONSABLE, emailResponsable, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(fotoPlaca != null) {
				 if(fotoPlaca.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_FOTOPLACA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_FOTOPLACA, fotoPlaca, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(fotoKilometraje != null) {
				 if(fotoKilometraje.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_FOTOKILOMETRAJE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_FOTOKILOMETRAJE, fotoKilometraje, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(notas != null) {
				 if(notas.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_NOTAS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_NOTAS, notas, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(firma != null) {
				 if(firma.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_FIRMA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOINGRESO_FIRMA, firma, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(tieneHerramientas != null) {
				 if(tieneHerramientas.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOINGRESO_TIENEHERRAMIENTAS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FORMULARIOINGRESO_TIENEHERRAMIENTAS, Boolean.valueOf(tieneHerramientas), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			return otCoreBusiness.findEntriesFormularioIngreso(parameter).getData();
		} else
		if(entity.equals("FormularioSalida")){
			 if(otId != null) {
				 if(otId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOSALIDA_OTID, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FORMULARIOSALIDA_OTID, Long.valueOf(otId), FilterConditionNumberEnum.FIRST_EQUAL));
			} 
			 if(fecha != null) {
				 String[] dates = fecha.split("-");
				 if(fecha.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOSALIDA_FECHA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FORMULARIOSALIDA_FECHA, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(usuario != null) {
				 if(usuario.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOSALIDA_USUARIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOSALIDA_USUARIO, usuario, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(formularioIngresoId != null) {
				 if(formularioIngresoId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOSALIDA_FORMULARIOINGRESO, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(formularioIngresoId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterOtApi.FORMULARIOSALIDA_FORMULARIOINGRESO, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(notas != null) {
				 if(notas.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOSALIDA_NOTAS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOSALIDA_NOTAS, notas, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(firma != null) {
				 if(firma.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOSALIDA_FIRMA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FORMULARIOSALIDA_FIRMA, firma, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(recibeASatisfaccion != null) {
				 if(recibeASatisfaccion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FORMULARIOSALIDA_RECIBEASATISFACCION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FORMULARIOSALIDA_RECIBEASATISFACCION, Boolean.valueOf(recibeASatisfaccion), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			return otCoreBusiness.findEntriesFormularioSalida(parameter).getData();
		} else
		if(entity.equals("RepuestosOt")){
			 if(otId != null) {
				 if(otId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.REPUESTOSOT_OTID, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.REPUESTOSOT_OTID, Long.valueOf(otId), FilterConditionNumberEnum.FIRST_EQUAL));
			} 
			 if(fecha != null) {
				 String[] dates = fecha.split("-");
				 if(fecha.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.REPUESTOSOT_FECHA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.REPUESTOSOT_FECHA, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(usuario != null) {
				 if(usuario.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.REPUESTOSOT_USUARIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.REPUESTOSOT_USUARIO, usuario, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(codigoRepuesto != null) {
				 if(codigoRepuesto.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.REPUESTOSOT_CODIGOREPUESTO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.REPUESTOSOT_CODIGOREPUESTO, codigoRepuesto, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombreRepuesto != null) {
				 if(nombreRepuesto.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.REPUESTOSOT_NOMBREREPUESTO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.REPUESTOSOT_NOMBREREPUESTO, nombreRepuesto, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(fechaFinGarantia != null) {
				 String[] dates = fechaFinGarantia.split("-");
				 if(fechaFinGarantia.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.REPUESTOSOT_FECHAFINGARANTIA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateBetween(FilterOtApi.REPUESTOSOT_FECHAFINGARANTIA, DateUtils.parse(dates[0], DateUtils.DATE_MIN_PATTERN), DateUtils.parse(dates[1], DateUtils.DATE_MIN_PATTERN)));
			} 
			 if(notas != null) {
				 if(notas.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.REPUESTOSOT_NOTAS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.REPUESTOSOT_NOTAS, notas, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(adicional != null) {
				 if(adicional.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.REPUESTOSOT_ADICIONAL, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.REPUESTOSOT_ADICIONAL, Boolean.valueOf(adicional), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(aprobado != null) {
				 if(aprobado.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.REPUESTOSOT_APROBADO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.REPUESTOSOT_APROBADO, Boolean.valueOf(aprobado), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(evidencia != null) {
				 if(evidencia.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.REPUESTOSOT_EVIDENCIA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.REPUESTOSOT_EVIDENCIA, evidencia, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return otCoreBusiness.findEntriesRepuestosOt(parameter).getData();
		} else
		if(entity.equals("ServiciosOt")){
			 if(otId != null) {
				 if(otId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.SERVICIOSOT_OTID, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.SERVICIOSOT_OTID, Long.valueOf(otId), FilterConditionNumberEnum.FIRST_EQUAL));
			} 
			 if(fecha != null) {
				 String[] dates = fecha.split("-");
				 if(fecha.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.SERVICIOSOT_FECHA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.SERVICIOSOT_FECHA, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(usuario != null) {
				 if(usuario.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.SERVICIOSOT_USUARIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.SERVICIOSOT_USUARIO, usuario, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(codigoServicio != null) {
				 if(codigoServicio.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.SERVICIOSOT_CODIGOSERVICIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.SERVICIOSOT_CODIGOSERVICIO, codigoServicio, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombreServicio != null) {
				 if(nombreServicio.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.SERVICIOSOT_NOMBRESERVICIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.SERVICIOSOT_NOMBRESERVICIO, nombreServicio, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(notas != null) {
				 if(notas.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.SERVICIOSOT_NOTAS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.SERVICIOSOT_NOTAS, notas, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(adicional != null) {
				 if(adicional.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.SERVICIOSOT_ADICIONAL, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.SERVICIOSOT_ADICIONAL, Boolean.valueOf(adicional), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(aprobado != null) {
				 if(aprobado.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.SERVICIOSOT_APROBADO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.SERVICIOSOT_APROBADO, Boolean.valueOf(aprobado), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(evidencia != null) {
				 if(evidencia.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.SERVICIOSOT_EVIDENCIA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.SERVICIOSOT_EVIDENCIA, evidencia, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return otCoreBusiness.findEntriesServiciosOt(parameter).getData();
		} else
		if(entity.equals("Presupuesto")){
			 if(categoria != null) {
				 if(categoria.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.PRESUPUESTO_CATEGORIA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemEnumCodeList(FilterOtApi.PRESUPUESTO_CATEGORIA, Arrays.asList(categoria.split(";")), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			} 
			 if(entidadId != null) {
				 if(entidadId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.PRESUPUESTO_ENTIDAD, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(entidadId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterOtApi.PRESUPUESTO_ENTIDAD, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tallerId != null) {
				 if(tallerId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.PRESUPUESTO_TALLER, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tallerId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterOtApi.PRESUPUESTO_TALLER, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(fechaInicio != null) {
				 String[] dates = fechaInicio.split("-");
				 if(fechaInicio.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.PRESUPUESTO_FECHAINICIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateBetween(FilterOtApi.PRESUPUESTO_FECHAINICIO, DateUtils.parse(dates[0], DateUtils.DATE_MIN_PATTERN), DateUtils.parse(dates[1], DateUtils.DATE_MIN_PATTERN)));
			} 
			 if(fechaFin != null) {
				 String[] dates = fechaFin.split("-");
				 if(fechaFin.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.PRESUPUESTO_FECHAFIN, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateBetween(FilterOtApi.PRESUPUESTO_FECHAFIN, DateUtils.parse(dates[0], DateUtils.DATE_MIN_PATTERN), DateUtils.parse(dates[1], DateUtils.DATE_MIN_PATTERN)));
			} 
			 if(estado != null) {
				 if(estado.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.PRESUPUESTO_ESTADO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemEnumCodeList(FilterOtApi.PRESUPUESTO_ESTADO, Arrays.asList(estado.split(";")), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			} 
			 if(notas != null) {
				 if(notas.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.PRESUPUESTO_NOTAS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.PRESUPUESTO_NOTAS, notas, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(ultimaActualizacion != null) {
				 String[] dates = ultimaActualizacion.split("-");
				 if(ultimaActualizacion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.PRESUPUESTO_ULTIMAACTUALIZACION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.PRESUPUESTO_ULTIMAACTUALIZACION, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(mensajesSistema != null) {
				 if(mensajesSistema.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.PRESUPUESTO_MENSAJESSISTEMA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.PRESUPUESTO_MENSAJESSISTEMA, mensajesSistema, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return otCoreBusiness.findEntriesPresupuesto(parameter).getData();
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
    		
	
				if(entity.equals("OrdenTrabajo")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpaotOrdenTrabajoApi());
				} else
				if(entity.equals("Entidad")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpaotEntidadApi());
				} else
				if(entity.equals("Taller")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpaotTallerApi());
				} else
				if(entity.equals("TrazabilidadOt")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpaotTrazabilidadOtApi());
				} else
				if(entity.equals("FormularioIngreso")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpaotFormularioIngresoApi());
				} else
				if(entity.equals("FormularioSalida")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpaotFormularioSalidaApi());
				} else
				if(entity.equals("RepuestosOt")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpaotRepuestosOtApi());
				} else
				if(entity.equals("ServiciosOt")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpaotServiciosOtApi());
				} else
				if(entity.equals("Presupuesto")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpaotPresupuestoApi());
				} else
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Entity invalid:"+entity);
    		}
    		
    		try {
    			ApiHeader header= new ApiHeader(otCoreConfig.getCoreName(), otCoreConfig.getSystemUserId(), tenantId);
				LongParameter parameter=new LongParameter(id, header);
	
				if(entity.equals("OrdenTrabajo")){
					return ResponseEntity.status(HttpStatus.OK).body(otCoreBusiness.findOrdenTrabajo(parameter).getData());
				} else
				if(entity.equals("Entidad")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterOtApi.ENTIDAD_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmpaotEntidadApi> lr = otCoreBusiness.findEntriesEntidad(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(otCoreBusiness.findEntidad(parameter).getData());
				} else
				if(entity.equals("Taller")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterOtApi.TALLER_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmpaotTallerApi> lr = otCoreBusiness.findEntriesTaller(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(otCoreBusiness.findTaller(parameter).getData());
				} else
				if(entity.equals("TrazabilidadOt")){
					return ResponseEntity.status(HttpStatus.OK).body(otCoreBusiness.findTrazabilidadOt(parameter).getData());
				} else
				if(entity.equals("FormularioIngreso")){
					return ResponseEntity.status(HttpStatus.OK).body(otCoreBusiness.findFormularioIngreso(parameter).getData());
				} else
				if(entity.equals("FormularioSalida")){
					return ResponseEntity.status(HttpStatus.OK).body(otCoreBusiness.findFormularioSalida(parameter).getData());
				} else
				if(entity.equals("RepuestosOt")){
					return ResponseEntity.status(HttpStatus.OK).body(otCoreBusiness.findRepuestosOt(parameter).getData());
				} else
				if(entity.equals("ServiciosOt")){
					return ResponseEntity.status(HttpStatus.OK).body(otCoreBusiness.findServiciosOt(parameter).getData());
				} else
				if(entity.equals("Presupuesto")){
					return ResponseEntity.status(HttpStatus.OK).body(otCoreBusiness.findPresupuesto(parameter).getData());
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
			ApiHeader header= new ApiHeader(otCoreConfig.getCoreName(), userId, tenantId);
    		
				if(entity.equals("Entidad")){
					SmpaotEntidadApi entidad = OtModelApiUtil.bindSmpaotEntidadMap2Api(map);
					DataParameter<SmpaotEntidadApi> parameter = new DataParameter<SmpaotEntidadApi>();
					parameter.setHeader(header);
					parameter.setData(entidad);
					otCoreBusiness.saveEntidad(parameter);
				} else
				if(entity.equals("Taller")){
					SmpaotTallerApi taller = OtModelApiUtil.bindSmpaotTallerMap2Api(map);
					DataParameter<SmpaotTallerApi> parameter = new DataParameter<SmpaotTallerApi>();
					parameter.setHeader(header);
					parameter.setData(taller);
					otCoreBusiness.saveTaller(parameter);
				} else
				if(entity.equals("FormularioIngreso")){
					SmpaotFormularioIngresoApi formularioIngreso = OtModelApiUtil.bindSmpaotFormularioIngresoMap2Api(map);
					DataParameter<SmpaotFormularioIngresoApi> parameter = new DataParameter<SmpaotFormularioIngresoApi>();
					parameter.setHeader(header);
					parameter.setData(formularioIngreso);
					otCoreBusiness.saveFormularioIngreso(parameter);
				} else
				if(entity.equals("FormularioSalida")){
					SmpaotFormularioSalidaApi formularioSalida = OtModelApiUtil.bindSmpaotFormularioSalidaMap2Api(map);
					DataParameter<SmpaotFormularioSalidaApi> parameter = new DataParameter<SmpaotFormularioSalidaApi>();
					parameter.setHeader(header);
					parameter.setData(formularioSalida);
					otCoreBusiness.saveFormularioSalida(parameter);
				} else
				if(entity.equals("RepuestosOt")){
					SmpaotRepuestosOtApi repuestosOt = OtModelApiUtil.bindSmpaotRepuestosOtMap2Api(map);
					DataParameter<SmpaotRepuestosOtApi> parameter = new DataParameter<SmpaotRepuestosOtApi>();
					parameter.setHeader(header);
					parameter.setData(repuestosOt);
					otCoreBusiness.saveRepuestosOt(parameter);
				} else
				if(entity.equals("ServiciosOt")){
					SmpaotServiciosOtApi serviciosOt = OtModelApiUtil.bindSmpaotServiciosOtMap2Api(map);
					DataParameter<SmpaotServiciosOtApi> parameter = new DataParameter<SmpaotServiciosOtApi>();
					parameter.setHeader(header);
					parameter.setData(serviciosOt);
					otCoreBusiness.saveServiciosOt(parameter);
				} else
				if(entity.equals("Presupuesto")){
					SmpaotPresupuestoApi presupuesto = OtModelApiUtil.bindSmpaotPresupuestoMap2Api(map);
					DataParameter<SmpaotPresupuestoApi> parameter = new DataParameter<SmpaotPresupuestoApi>();
					parameter.setHeader(header);
					parameter.setData(presupuesto);
					otCoreBusiness.savePresupuesto(parameter);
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
	    		return super.info(otCoreConfig.getCoreName(), otCoreConfig.getCoreVersion()); 
	    	}else   	
	    	if(ManagerGetOptions.ENABLED.name().equals(option)){
	    		return otCoreConfig.getCoreEnable().toString(); 
	    	}else {
	    		return otCoreBusiness.smManagerGet(option); 	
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
    		map.put("enable", otCoreConfig.getCoreEnable());
    	}else if(option.equals("detail")) {
        	map.put("name", otCoreConfig.getCoreName());
        	map.put("version", otCoreConfig.getCoreVersion());
        	map.put("enable", otCoreConfig.getCoreEnable());   		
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
        		otCoreConfig.setCoreEnable(true);
        	}else
        		if(ManagerSetOptions.DISABLE.name().equals(parameter.getAction())){
        		otCoreConfig.setCoreEnable(false);
        	}else { 
        		otCoreBusiness.smManagerSet(parameter);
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
			validateParameterHeader(parameter, otCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "updateSchema", parameter);
			return otCoreBusiness.updateSchema(parameter);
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
			validateParameterHeader(parameter, otCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "loadInitData", parameter);
			otCoreBusiness.loadInitData(parameter);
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
			validateParameterHeader(parameter, otCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "saveEtlData", parameter);
			return otCoreBusiness.saveEtlData(parameter);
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
			validateParameterHeader(parameter, otCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "processTask", parameter);
			otCoreBusiness.processTask(parameter);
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
    	if(otCoreConfig.getCoreEnable()==false){
    		if(isInfo) logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
