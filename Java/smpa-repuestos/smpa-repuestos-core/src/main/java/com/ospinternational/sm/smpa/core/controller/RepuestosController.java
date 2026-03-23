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
import com.ospinternational.sm.smpa.core.business.RepuestosCoreBusiness;
import com.ospinternational.sm.smpa.api.util.repuestos.RepuestosModelApiUtil;
import com.ospinternational.sm.smpa.core.config.RepuestosCoreConfig;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.smpa.api.defaults.enums.repuestos.FilterRepuestosApi;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionBooleanEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEnumTypeEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionNumberEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionWithoutValues;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Controlador REST del Microservicio
 * @author OSP International
 *
 */
@RestController
public class RepuestosController extends SmBaseController {
	
	@Autowired
	private RepuestosCoreConfig repuestosCoreConfig;
	
	@Autowired
	private RepuestosCoreBusiness repuestosCoreBusiness;
	
	@Autowired
	private SmCoreSecurityBusiness smCoreSecurityBusiness;


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Sistema
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findSistema")
    public DataResponse<SmparepSistemaApi> findSistema(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findSistema", parameter);
			return repuestosCoreBusiness.findSistema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countSistema")
    public CountResponse countSistema(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countSistema", parameter);
			return repuestosCoreBusiness.countSistema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesSistema")
    public DataListResponse<SmparepSistemaApi> findEntriesSistema(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesSistema", parameter);
			return repuestosCoreBusiness.findEntriesSistema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveSistema")
    public IdResponse saveSistema(@RequestBody DataParameter<SmparepSistemaApi> parameter) {
    	if(isInfo) logger.info("saveSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "create", parameter);
			return repuestosCoreBusiness.saveSistema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteSistema")
    public SmBaseResponse deleteSistema(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteSistema", parameter);
			return repuestosCoreBusiness.deleteSistema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @RequestMapping("/findAllSistema")
    public SmparepSistemaListResponse findAllSistemaList(@RequestBody SmBaseParameter parameter) {
    	if(isInfo) logger.info("findAllSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findAllSistema", parameter);
			return repuestosCoreBusiness.findAllSistema(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmparepSistemaListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmparepSistemaListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Subsistema
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findSubsistema")
    public DataResponse<SmparepSubsistemaApi> findSubsistema(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findSubsistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findSubsistema", parameter);
			return repuestosCoreBusiness.findSubsistema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countSubsistema")
    public CountResponse countSubsistema(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countSubsistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countSubsistema", parameter);
			return repuestosCoreBusiness.countSubsistema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesSubsistema")
    public DataListResponse<SmparepSubsistemaApi> findEntriesSubsistema(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesSubsistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesSubsistema", parameter);
			return repuestosCoreBusiness.findEntriesSubsistema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveSubsistema")
    public IdResponse saveSubsistema(@RequestBody DataParameter<SmparepSubsistemaApi> parameter) {
    	if(isInfo) logger.info("saveSubsistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "create", parameter);
			return repuestosCoreBusiness.saveSubsistema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteSubsistema")
    public SmBaseResponse deleteSubsistema(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteSubsistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteSubsistema", parameter);
			return repuestosCoreBusiness.deleteSubsistema(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos TipoRepuesto
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findTipoRepuesto")
    public DataResponse<SmparepTipoRepuestoApi> findTipoRepuesto(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findTipoRepuesto", parameter);
			return repuestosCoreBusiness.findTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countTipoRepuesto")
    public CountResponse countTipoRepuesto(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countTipoRepuesto", parameter);
			return repuestosCoreBusiness.countTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesTipoRepuesto")
    public DataListResponse<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesTipoRepuesto", parameter);
			return repuestosCoreBusiness.findEntriesTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveTipoRepuesto")
    public IdResponse saveTipoRepuesto(@RequestBody DataParameter<SmparepTipoRepuestoApi> parameter) {
    	if(isInfo) logger.info("saveTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "create", parameter);
			return repuestosCoreBusiness.saveTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteTipoRepuesto")
    public SmBaseResponse deleteTipoRepuesto(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteTipoRepuesto", parameter);
			return repuestosCoreBusiness.deleteTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @RequestMapping("/findAllTipoRepuesto")
    public SmparepTipoRepuestoListResponse findAllTipoRepuestoList(@RequestBody SmBaseParameter parameter) {
    	if(isInfo) logger.info("findAllTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findAllTipoRepuesto", parameter);
			return repuestosCoreBusiness.findAllTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmparepTipoRepuestoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmparepTipoRepuestoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findMarca")
    public DataResponse<SmparepMarcaApi> findMarca(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findMarca", parameter);
			return repuestosCoreBusiness.findMarca(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countMarca")
    public CountResponse countMarca(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countMarca", parameter);
			return repuestosCoreBusiness.countMarca(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesMarca")
    public DataListResponse<SmparepMarcaApi> findEntriesMarca(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesMarca", parameter);
			return repuestosCoreBusiness.findEntriesMarca(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveMarca")
    public IdResponse saveMarca(@RequestBody DataParameter<SmparepMarcaApi> parameter) {
    	if(isInfo) logger.info("saveMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "create", parameter);
			return repuestosCoreBusiness.saveMarca(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteMarca")
    public SmBaseResponse deleteMarca(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteMarca", parameter);
			return repuestosCoreBusiness.deleteMarca(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @RequestMapping("/findAllMarca")
    public SmparepMarcaListResponse findAllMarcaList(@RequestBody SmBaseParameter parameter) {
    	if(isInfo) logger.info("findAllMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findAllMarca", parameter);
			return repuestosCoreBusiness.findAllMarca(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmparepMarcaListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmparepMarcaListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Serie
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findSerie")
    public DataResponse<SmparepSerieApi> findSerie(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findSerie:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findSerie", parameter);
			return repuestosCoreBusiness.findSerie(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countSerie")
    public CountResponse countSerie(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countSerie:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countSerie", parameter);
			return repuestosCoreBusiness.countSerie(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesSerie")
    public DataListResponse<SmparepSerieApi> findEntriesSerie(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesSerie:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesSerie", parameter);
			return repuestosCoreBusiness.findEntriesSerie(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveSerie")
    public IdResponse saveSerie(@RequestBody DataParameter<SmparepSerieApi> parameter) {
    	if(isInfo) logger.info("saveSerie:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "create", parameter);
			return repuestosCoreBusiness.saveSerie(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteSerie")
    public SmBaseResponse deleteSerie(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteSerie:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteSerie", parameter);
			return repuestosCoreBusiness.deleteSerie(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos TipoVehiculo
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findTipoVehiculo")
    public DataResponse<SmparepTipoVehiculoApi> findTipoVehiculo(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findTipoVehiculo", parameter);
			return repuestosCoreBusiness.findTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countTipoVehiculo")
    public CountResponse countTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countTipoVehiculo", parameter);
			return repuestosCoreBusiness.countTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesTipoVehiculo")
    public DataListResponse<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesTipoVehiculo", parameter);
			return repuestosCoreBusiness.findEntriesTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveTipoVehiculo")
    public IdResponse saveTipoVehiculo(@RequestBody DataParameter<SmparepTipoVehiculoApi> parameter) {
    	if(isInfo) logger.info("saveTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "create", parameter);
			return repuestosCoreBusiness.saveTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteTipoVehiculo")
    public SmBaseResponse deleteTipoVehiculo(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteTipoVehiculo", parameter);
			return repuestosCoreBusiness.deleteTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findRepuesto")
    public DataResponse<SmparepRepuestoApi> findRepuesto(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findRepuesto", parameter);
			return repuestosCoreBusiness.findRepuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countRepuesto")
    public CountResponse countRepuesto(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countRepuesto", parameter);
			return repuestosCoreBusiness.countRepuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesRepuesto")
    public DataListResponse<SmparepRepuestoApi> findEntriesRepuesto(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesRepuesto", parameter);
			return repuestosCoreBusiness.findEntriesRepuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveRepuesto")
    public IdResponse saveRepuesto(@RequestBody DataParameter<SmparepRepuestoApi> parameter) {
    	if(isInfo) logger.info("saveRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "create", parameter);
			return repuestosCoreBusiness.saveRepuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteRepuesto")
    public SmBaseResponse deleteRepuesto(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteRepuesto", parameter);
			return repuestosCoreBusiness.deleteRepuesto(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findRepuestosPorTipoVehiculo")
    public DataResponse<SmparepRepuestosPorTipoVehiculoApi> findRepuestosPorTipoVehiculo(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findRepuestosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findRepuestosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.findRepuestosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countRepuestosPorTipoVehiculo")
    public CountResponse countRepuestosPorTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countRepuestosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countRepuestosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.countRepuestosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesRepuestosPorTipoVehiculo")
    public DataListResponse<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesRepuestosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesRepuestosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.findEntriesRepuestosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveRepuestosPorTipoVehiculo")
    public IdResponse saveRepuestosPorTipoVehiculo(@RequestBody DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) {
    	if(isInfo) logger.info("saveRepuestosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "create", parameter);
			return repuestosCoreBusiness.saveRepuestosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteRepuestosPorTipoVehiculo")
    public SmBaseResponse deleteRepuestosPorTipoVehiculo(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteRepuestosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteRepuestosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.deleteRepuestosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos Servicio
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findServicio")
    public DataResponse<SmparepServicioApi> findServicio(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findServicio:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findServicio", parameter);
			return repuestosCoreBusiness.findServicio(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countServicio")
    public CountResponse countServicio(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countServicio:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countServicio", parameter);
			return repuestosCoreBusiness.countServicio(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesServicio")
    public DataListResponse<SmparepServicioApi> findEntriesServicio(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesServicio:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesServicio", parameter);
			return repuestosCoreBusiness.findEntriesServicio(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveServicio")
    public IdResponse saveServicio(@RequestBody DataParameter<SmparepServicioApi> parameter) {
    	if(isInfo) logger.info("saveServicio:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "create", parameter);
			return repuestosCoreBusiness.saveServicio(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteServicio")
    public SmBaseResponse deleteServicio(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteServicio:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteServicio", parameter);
			return repuestosCoreBusiness.deleteServicio(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findServiciosPorTipoVehiculo")
    public DataResponse<SmparepServiciosPorTipoVehiculoApi> findServiciosPorTipoVehiculo(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findServiciosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findServiciosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.findServiciosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countServiciosPorTipoVehiculo")
    public CountResponse countServiciosPorTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countServiciosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countServiciosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.countServiciosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesServiciosPorTipoVehiculo")
    public DataListResponse<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesServiciosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesServiciosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.findEntriesServiciosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveServiciosPorTipoVehiculo")
    public IdResponse saveServiciosPorTipoVehiculo(@RequestBody DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) {
    	if(isInfo) logger.info("saveServiciosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "create", parameter);
			return repuestosCoreBusiness.saveServiciosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteServiciosPorTipoVehiculo")
    public SmBaseResponse deleteServiciosPorTipoVehiculo(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteServiciosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteServiciosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.deleteServiciosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    @RequestMapping("/buscarRepuesto")
    public SmparepRepuestoListResponse buscarRepuesto(@RequestBody BuscarRepuestoParameter parameter) {
    	if(isInfo) logger.info("buscarRepuesto:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "buscarRepuesto", parameter);
			return repuestosCoreBusiness.buscarRepuesto(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmparepRepuestoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmparepRepuestoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/buscarServicio")
    public SmparepServicioListResponse buscarServicio(@RequestBody BuscarServicioParameter parameter) {
    	if(isInfo) logger.info("buscarServicio:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "buscarServicio", parameter);
			return repuestosCoreBusiness.buscarServicio(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmparepServicioListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmparepServicioListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/getRepuestoPorCodigo")
    public SmparepRepuestoResponse getRepuestoPorCodigo(@RequestBody StringParameter parameter) {
    	if(isInfo) logger.info("getRepuestoPorCodigo:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "getRepuestoPorCodigo", parameter);
			return repuestosCoreBusiness.getRepuestoPorCodigo(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmparepRepuestoResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmparepRepuestoResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/getServicioPorCodigo")
    public SmparepServicioResponse getServicioPorCodigo(@RequestBody StringParameter parameter) {
    	if(isInfo) logger.info("getServicioPorCodigo:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "getServicioPorCodigo", parameter);
			return repuestosCoreBusiness.getServicioPorCodigo(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmparepServicioResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmparepServicioResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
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
			@RequestParam(required=false) String tipoId,
			@RequestParam(required=false) String tipoVehiculo_codigo,
			@RequestParam(required=false) String serieId,
			@RequestParam(required=false) String tipoVehiculo_clase,
			@RequestParam(required=false) String nombre,
			@RequestParam(required=false) String clase,
			@RequestParam(required=false) String tipoVehiculo_tipoCombustible,
			@RequestParam(required=false) String servicio_subsistemaId,
			@RequestParam(required=false) String codigo,
			@RequestParam(required=false) String repuesto_subsistemaId,
			@RequestParam(required=false) String tipoCombustible,
			@RequestParam(required=false) String sistemaId,
			@RequestParam(required=false) String tipoVehiculo_id,
			@RequestParam(required=false) String repuesto_sistemaId,
			@RequestParam(required=false) String repuesto_id,
			@RequestParam(required=false) String repuesto_nombre,
			@RequestParam(required=false) String unidad,
			@RequestParam(required=false) String marcaId,
			@RequestParam(required=false) String repuesto_codigo,
			@RequestParam(required=false) String subsistemaId,
			@RequestParam(required=false) String servicio_id,
			@RequestParam(required=false) String tipoVehiculo_serieId,
			@RequestParam(required=false) String repuesto_tipoId,
			@RequestParam(required=false) String servicio_nombre,
			@RequestParam(required=false) String tipoVehiculo_marcaId,
			@RequestParam(required=false) String servicio_codigo,
			@RequestParam(required=false) String servicio_sistemaId,
    		@RequestParam(required=false, defaultValue="sm") String tenantId
    		) {
    		if(isInfo) logger.info("query:"+entity);
    		
    		ApiHeader header= new ApiHeader(repuestosCoreConfig.getCoreName(), repuestosCoreConfig.getSystemUserId(), tenantId);
    		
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
		if(entity.equals("Sistema")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SISTEMA_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SISTEMA_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SISTEMA_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SISTEMA_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return repuestosCoreBusiness.findEntriesSistema(parameter).getData();
		} else
		if(entity.equals("Subsistema")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SUBSISTEMA_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SUBSISTEMA_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SUBSISTEMA_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SUBSISTEMA_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(sistemaId != null) {
				 if(sistemaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SUBSISTEMA_SISTEMA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(sistemaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SUBSISTEMA_SISTEMA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			return repuestosCoreBusiness.findEntriesSubsistema(parameter).getData();
		} else
		if(entity.equals("TipoRepuesto")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.TIPOREPUESTO_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.TIPOREPUESTO_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.TIPOREPUESTO_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.TIPOREPUESTO_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return repuestosCoreBusiness.findEntriesTipoRepuesto(parameter).getData();
		} else
		if(entity.equals("Marca")){
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.MARCA_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.MARCA_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.MARCA_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.MARCA_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return repuestosCoreBusiness.findEntriesMarca(parameter).getData();
		} else
		if(entity.equals("Serie")){
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERIE_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERIE_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERIE_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERIE_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(marcaId != null) {
				 if(marcaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERIE_MARCA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(marcaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERIE_MARCA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			return repuestosCoreBusiness.findEntriesSerie(parameter).getData();
		} else
		if(entity.equals("TipoVehiculo")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.TIPOVEHICULO_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.TIPOVEHICULO_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(marcaId != null) {
				 if(marcaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.TIPOVEHICULO_MARCA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(marcaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.TIPOVEHICULO_MARCA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(serieId != null) {
				 if(serieId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.TIPOVEHICULO_SERIE, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(serieId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.TIPOVEHICULO_SERIE, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(clase != null) {
				 if(clase.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.TIPOVEHICULO_CLASE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemEnumCodeList(FilterRepuestosApi.TIPOVEHICULO_CLASE, Arrays.asList(clase.split(";")), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			} 
			 if(tipoCombustible != null) {
				 if(tipoCombustible.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.TIPOVEHICULO_TIPOCOMBUSTIBLE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemEnumCodeList(FilterRepuestosApi.TIPOVEHICULO_TIPOCOMBUSTIBLE, Arrays.asList(tipoCombustible.split(";")), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			} 
			return repuestosCoreBusiness.findEntriesTipoVehiculo(parameter).getData();
		} else
		if(entity.equals("Repuesto")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTO_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTO_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTO_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTO_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(sistemaId != null) {
				 if(sistemaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTO_SISTEMA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(sistemaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTO_SISTEMA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(subsistemaId != null) {
				 if(subsistemaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTO_SUBSISTEMA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(subsistemaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTO_SUBSISTEMA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tipoId != null) {
				 if(tipoId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTO_TIPO, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTO_TIPO, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(unidad != null) {
				 if(unidad.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTO_UNIDAD, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemEnumCodeList(FilterRepuestosApi.REPUESTO_UNIDAD, Arrays.asList(unidad.split(";")), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			} 
			return repuestosCoreBusiness.findEntriesRepuesto(parameter).getData();
		} else
		if(entity.equals("RepuestosPorTipoVehiculo")){
			 if(tipoVehiculo_id != null) {
				 if(tipoVehiculo_id.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_ID, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_id.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_ID, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tipoVehiculo_codigo != null) {
				 if(tipoVehiculo_codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_codigo.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tipoVehiculo_marcaId != null) {
				 if(tipoVehiculo_marcaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_marcaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tipoVehiculo_serieId != null) {
				 if(tipoVehiculo_serieId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_serieId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tipoVehiculo_clase != null) {
				 if(tipoVehiculo_clase.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_clase.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tipoVehiculo_tipoCombustible != null) {
				 if(tipoVehiculo_tipoCombustible.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_tipoCombustible.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(repuesto_id != null) {
				 if(repuesto_id.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_ID, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(repuesto_id.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_ID, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(repuesto_codigo != null) {
				 if(repuesto_codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CODIGO, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(repuesto_codigo.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CODIGO, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(repuesto_nombre != null) {
				 if(repuesto_nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_NOMBRE, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(repuesto_nombre.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_NOMBRE, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(repuesto_sistemaId != null) {
				 if(repuesto_sistemaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_SISTEMA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(repuesto_sistemaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_SISTEMA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(repuesto_subsistemaId != null) {
				 if(repuesto_subsistemaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_SUBSISTEMA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(repuesto_subsistemaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_SUBSISTEMA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(repuesto_tipoId != null) {
				 if(repuesto_tipoId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_TIPO, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(repuesto_tipoId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_TIPO, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			return repuestosCoreBusiness.findEntriesRepuestosPorTipoVehiculo(parameter).getData();
		} else
		if(entity.equals("Servicio")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIO_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIO_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIO_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIO_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(sistemaId != null) {
				 if(sistemaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIO_SISTEMA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(sistemaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIO_SISTEMA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(subsistemaId != null) {
				 if(subsistemaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIO_SUBSISTEMA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(subsistemaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIO_SUBSISTEMA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			return repuestosCoreBusiness.findEntriesServicio(parameter).getData();
		} else
		if(entity.equals("ServiciosPorTipoVehiculo")){
			 if(tipoVehiculo_id != null) {
				 if(tipoVehiculo_id.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_ID, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_id.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_ID, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tipoVehiculo_codigo != null) {
				 if(tipoVehiculo_codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_codigo.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tipoVehiculo_marcaId != null) {
				 if(tipoVehiculo_marcaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_marcaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tipoVehiculo_serieId != null) {
				 if(tipoVehiculo_serieId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_serieId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tipoVehiculo_clase != null) {
				 if(tipoVehiculo_clase.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_clase.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(tipoVehiculo_tipoCombustible != null) {
				 if(tipoVehiculo_tipoCombustible.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(tipoVehiculo_tipoCombustible.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(servicio_id != null) {
				 if(servicio_id.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_ID, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(servicio_id.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_ID, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(servicio_codigo != null) {
				 if(servicio_codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CODIGO, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(servicio_codigo.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CODIGO, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(servicio_nombre != null) {
				 if(servicio_nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(servicio_nombre.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(servicio_sistemaId != null) {
				 if(servicio_sistemaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SISTEMA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(servicio_sistemaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SISTEMA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(servicio_subsistemaId != null) {
				 if(servicio_subsistemaId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SUBSISTEMA, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(servicio_subsistemaId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SUBSISTEMA, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			return repuestosCoreBusiness.findEntriesServiciosPorTipoVehiculo(parameter).getData();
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
    		
	
				if(entity.equals("Sistema")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmparepSistemaApi());
				} else
				if(entity.equals("Subsistema")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmparepSubsistemaApi());
				} else
				if(entity.equals("TipoRepuesto")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmparepTipoRepuestoApi());
				} else
				if(entity.equals("Marca")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmparepMarcaApi());
				} else
				if(entity.equals("Serie")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmparepSerieApi());
				} else
				if(entity.equals("TipoVehiculo")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmparepTipoVehiculoApi());
				} else
				if(entity.equals("Repuesto")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmparepRepuestoApi());
				} else
				if(entity.equals("RepuestosPorTipoVehiculo")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmparepRepuestosPorTipoVehiculoApi());
				} else
				if(entity.equals("Servicio")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmparepServicioApi());
				} else
				if(entity.equals("ServiciosPorTipoVehiculo")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmparepServiciosPorTipoVehiculoApi());
				} else
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Entity invalid:"+entity);
    		}
    		
    		try {
    			ApiHeader header= new ApiHeader(repuestosCoreConfig.getCoreName(), repuestosCoreConfig.getSystemUserId(), tenantId);
				LongParameter parameter=new LongParameter(id, header);
	
				if(entity.equals("Sistema")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SISTEMA_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmparepSistemaApi> lr = repuestosCoreBusiness.findEntriesSistema(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(repuestosCoreBusiness.findSistema(parameter).getData());
				} else
				if(entity.equals("Subsistema")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SUBSISTEMA_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmparepSubsistemaApi> lr = repuestosCoreBusiness.findEntriesSubsistema(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(repuestosCoreBusiness.findSubsistema(parameter).getData());
				} else
				if(entity.equals("TipoRepuesto")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.TIPOREPUESTO_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmparepTipoRepuestoApi> lr = repuestosCoreBusiness.findEntriesTipoRepuesto(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(repuestosCoreBusiness.findTipoRepuesto(parameter).getData());
				} else
				if(entity.equals("Marca")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.MARCA_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmparepMarcaApi> lr = repuestosCoreBusiness.findEntriesMarca(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(repuestosCoreBusiness.findMarca(parameter).getData());
				} else
				if(entity.equals("Serie")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERIE_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmparepSerieApi> lr = repuestosCoreBusiness.findEntriesSerie(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(repuestosCoreBusiness.findSerie(parameter).getData());
				} else
				if(entity.equals("TipoVehiculo")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.TIPOVEHICULO_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmparepTipoVehiculoApi> lr = repuestosCoreBusiness.findEntriesTipoVehiculo(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(repuestosCoreBusiness.findTipoVehiculo(parameter).getData());
				} else
				if(entity.equals("Repuesto")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTO_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmparepRepuestoApi> lr = repuestosCoreBusiness.findEntriesRepuesto(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(repuestosCoreBusiness.findRepuesto(parameter).getData());
				} else
				if(entity.equals("RepuestosPorTipoVehiculo")){
					return ResponseEntity.status(HttpStatus.OK).body(repuestosCoreBusiness.findRepuestosPorTipoVehiculo(parameter).getData());
				} else
				if(entity.equals("Servicio")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIO_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmparepServicioApi> lr = repuestosCoreBusiness.findEntriesServicio(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(repuestosCoreBusiness.findServicio(parameter).getData());
				} else
				if(entity.equals("ServiciosPorTipoVehiculo")){
					return ResponseEntity.status(HttpStatus.OK).body(repuestosCoreBusiness.findServiciosPorTipoVehiculo(parameter).getData());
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
			ApiHeader header= new ApiHeader(repuestosCoreConfig.getCoreName(), userId, tenantId);
    		
				if(entity.equals("Sistema")){
					SmparepSistemaApi sistema = RepuestosModelApiUtil.bindSmparepSistemaMap2Api(map);
					DataParameter<SmparepSistemaApi> parameter = new DataParameter<SmparepSistemaApi>();
					parameter.setHeader(header);
					parameter.setData(sistema);
					repuestosCoreBusiness.saveSistema(parameter);
				} else
				if(entity.equals("Subsistema")){
					SmparepSubsistemaApi subsistema = RepuestosModelApiUtil.bindSmparepSubsistemaMap2Api(map);
					DataParameter<SmparepSubsistemaApi> parameter = new DataParameter<SmparepSubsistemaApi>();
					parameter.setHeader(header);
					parameter.setData(subsistema);
					repuestosCoreBusiness.saveSubsistema(parameter);
				} else
				if(entity.equals("TipoRepuesto")){
					SmparepTipoRepuestoApi tipoRepuesto = RepuestosModelApiUtil.bindSmparepTipoRepuestoMap2Api(map);
					DataParameter<SmparepTipoRepuestoApi> parameter = new DataParameter<SmparepTipoRepuestoApi>();
					parameter.setHeader(header);
					parameter.setData(tipoRepuesto);
					repuestosCoreBusiness.saveTipoRepuesto(parameter);
				} else
				if(entity.equals("Marca")){
					SmparepMarcaApi marca = RepuestosModelApiUtil.bindSmparepMarcaMap2Api(map);
					DataParameter<SmparepMarcaApi> parameter = new DataParameter<SmparepMarcaApi>();
					parameter.setHeader(header);
					parameter.setData(marca);
					repuestosCoreBusiness.saveMarca(parameter);
				} else
				if(entity.equals("Serie")){
					SmparepSerieApi serie = RepuestosModelApiUtil.bindSmparepSerieMap2Api(map);
					DataParameter<SmparepSerieApi> parameter = new DataParameter<SmparepSerieApi>();
					parameter.setHeader(header);
					parameter.setData(serie);
					repuestosCoreBusiness.saveSerie(parameter);
				} else
				if(entity.equals("TipoVehiculo")){
					SmparepTipoVehiculoApi tipoVehiculo = RepuestosModelApiUtil.bindSmparepTipoVehiculoMap2Api(map);
					DataParameter<SmparepTipoVehiculoApi> parameter = new DataParameter<SmparepTipoVehiculoApi>();
					parameter.setHeader(header);
					parameter.setData(tipoVehiculo);
					repuestosCoreBusiness.saveTipoVehiculo(parameter);
				} else
				if(entity.equals("Repuesto")){
					SmparepRepuestoApi repuesto = RepuestosModelApiUtil.bindSmparepRepuestoMap2Api(map);
					DataParameter<SmparepRepuestoApi> parameter = new DataParameter<SmparepRepuestoApi>();
					parameter.setHeader(header);
					parameter.setData(repuesto);
					repuestosCoreBusiness.saveRepuesto(parameter);
				} else
				if(entity.equals("RepuestosPorTipoVehiculo")){
					SmparepRepuestosPorTipoVehiculoApi repuestosPorTipoVehiculo = RepuestosModelApiUtil.bindSmparepRepuestosPorTipoVehiculoMap2Api(map);
					DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter = new DataParameter<SmparepRepuestosPorTipoVehiculoApi>();
					parameter.setHeader(header);
					parameter.setData(repuestosPorTipoVehiculo);
					repuestosCoreBusiness.saveRepuestosPorTipoVehiculo(parameter);
				} else
				if(entity.equals("Servicio")){
					SmparepServicioApi servicio = RepuestosModelApiUtil.bindSmparepServicioMap2Api(map);
					DataParameter<SmparepServicioApi> parameter = new DataParameter<SmparepServicioApi>();
					parameter.setHeader(header);
					parameter.setData(servicio);
					repuestosCoreBusiness.saveServicio(parameter);
				} else
				if(entity.equals("ServiciosPorTipoVehiculo")){
					SmparepServiciosPorTipoVehiculoApi serviciosPorTipoVehiculo = RepuestosModelApiUtil.bindSmparepServiciosPorTipoVehiculoMap2Api(map);
					DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter = new DataParameter<SmparepServiciosPorTipoVehiculoApi>();
					parameter.setHeader(header);
					parameter.setData(serviciosPorTipoVehiculo);
					repuestosCoreBusiness.saveServiciosPorTipoVehiculo(parameter);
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
	    		return super.info(repuestosCoreConfig.getCoreName(), repuestosCoreConfig.getCoreVersion()); 
	    	}else   	
	    	if(ManagerGetOptions.ENABLED.name().equals(option)){
	    		return repuestosCoreConfig.getCoreEnable().toString(); 
	    	}else {
	    		return repuestosCoreBusiness.smManagerGet(option); 	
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
    		map.put("enable", repuestosCoreConfig.getCoreEnable());
    	}else if(option.equals("detail")) {
        	map.put("name", repuestosCoreConfig.getCoreName());
        	map.put("version", repuestosCoreConfig.getCoreVersion());
        	map.put("enable", repuestosCoreConfig.getCoreEnable());   		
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
        		repuestosCoreConfig.setCoreEnable(true);
        	}else
        		if(ManagerSetOptions.DISABLE.name().equals(parameter.getAction())){
        		repuestosCoreConfig.setCoreEnable(false);
        	}else { 
        		repuestosCoreBusiness.smManagerSet(parameter);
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
			validateParameterHeader(parameter, repuestosCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "updateSchema", parameter);
			return repuestosCoreBusiness.updateSchema(parameter);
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
			validateParameterHeader(parameter, repuestosCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "loadInitData", parameter);
			repuestosCoreBusiness.loadInitData(parameter);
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
			validateParameterHeader(parameter, repuestosCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveEtlData", parameter);
			return repuestosCoreBusiness.saveEtlData(parameter);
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
			validateParameterHeader(parameter, repuestosCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "processTask", parameter);
			repuestosCoreBusiness.processTask(parameter);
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
    	if(repuestosCoreConfig.getCoreEnable()==false){
    		if(isInfo) logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
