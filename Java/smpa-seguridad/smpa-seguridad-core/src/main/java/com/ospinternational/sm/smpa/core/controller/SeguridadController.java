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
import com.ospinternational.sm.smpa.core.business.SeguridadCoreBusiness;
import com.ospinternational.sm.smpa.api.util.seguridad.SeguridadModelApiUtil;
import com.ospinternational.sm.smpa.core.config.SeguridadCoreConfig;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.smpa.api.defaults.enums.seguridad.FilterSeguridadApi;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionBooleanEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEnumTypeEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionNumberEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionWithoutValues;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegDominioApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegDominioResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegDominioListResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegDominioCreateParameter;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegRolApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegRolResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegRolListResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegOrganizacionApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegOrganizacionResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegOrganizacionListResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegUsuarioResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegUsuarioListResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoListResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoRolApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoRolResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoRolListResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegAuditoriaUsuariosApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegAuditoriaUsuariosResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegAuditoriaUsuariosListResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegAuditoriaUsuariosCreateParameter;

import com.ospinternational.sm.smpa.api.parameter.seguridad.AutenticacionParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.CambiarPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ResetPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetUsuarioParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetPermisosRolParameter;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.PermisoDto;
import com.ospinternational.sm.smpa.api.response.seguridad.PermisoDtoListResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ValidarTokenParameter;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.DatosToken;
import com.ospinternational.sm.smpa.api.response.seguridad.DatosTokenResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ConfigurarDominioParameter;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetRolPermisoParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.util.Arrays;
import java.util.LinkedHashMap;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import com.ospinternational.sm.core.config.security.token.JwtService;

import com.ospinternational.sm.smpa.api.client.entidades.EntidadesClient;
import com.ospinternational.sm.smpa.api.client.ot.OtClient;

import com.ospinternational.sm.smpa.api.defaults.enums.entidades.FilterEntidadesApi;
import com.ospinternational.sm.smpa.api.defaults.enums.ot.FilterOtApi;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegCategoriaRolApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Controlador REST del Microservicio
 * @author OSP International
 *
 */
@RestController
public class SeguridadController extends SmBaseController {
	
	@Autowired
	private SeguridadCoreConfig seguridadCoreConfig;
	
	@Autowired
	private SeguridadCoreBusiness seguridadCoreBusiness;
	
	@Autowired
	private SmCoreSecurityBusiness smCoreSecurityBusiness;


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	@Autowired
	private EntidadesClient entidadesClient;
	
	@Autowired
	private OtClient otClient;	

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Dominio
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findDominio")
    public DataResponse<SmpasegDominioApi> findDominio(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findDominio", parameter);
			return seguridadCoreBusiness.findDominio(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countDominio")
    public CountResponse countDominio(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countDominio", parameter);
			return seguridadCoreBusiness.countDominio(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesDominio")
    public DataListResponse<SmpasegDominioApi> findEntriesDominio(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesDominio", parameter);
			return seguridadCoreBusiness.findEntriesDominio(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveDominio")
    public IdResponse saveDominio(@RequestBody DataParameter<SmpasegDominioApi> parameter) {
    	if(isInfo) logger.info("saveDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "create", parameter);
			return seguridadCoreBusiness.saveDominio(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteDominio")
    public SmBaseResponse deleteDominio(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deleteDominio", parameter);
			return seguridadCoreBusiness.deleteDominio(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Dominio
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @RequestMapping("/createDominio")
    public IdResponse createDominio(@RequestBody SmpasegDominioCreateParameter parameter) {
    	if(isInfo) logger.info("createDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "createDominio", parameter);
			return seguridadCoreBusiness.createDominio(parameter);
		} catch (SmException e) {
			logger.warn("SmException: " + parameter + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception: " + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    
    @RequestMapping("/findAllDominio")
    public SmpasegDominioListResponse findAllDominioList(@RequestBody SmBaseParameter parameter) {
    	if(isInfo) logger.info("findAllDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findAllDominio", parameter);
			return seguridadCoreBusiness.findAllDominio(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmpasegDominioListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmpasegDominioListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Rol
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findRol")
    public DataResponse<SmpasegRolApi> findRol(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findRol", parameter);
			return seguridadCoreBusiness.findRol(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countRol")
    public CountResponse countRol(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countRol", parameter);
			return seguridadCoreBusiness.countRol(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesRol")
    public DataListResponse<SmpasegRolApi> findEntriesRol(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesRol", parameter);
			return seguridadCoreBusiness.findEntriesRol(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveRol")
    public IdResponse saveRol(@RequestBody DataParameter<SmpasegRolApi> parameter) {
    	if(isInfo) logger.info("saveRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "create", parameter);
			return seguridadCoreBusiness.saveRol(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteRol")
    public SmBaseResponse deleteRol(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deleteRol", parameter);
			return seguridadCoreBusiness.deleteRol(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @RequestMapping("/findAllRol")
    public SmpasegRolListResponse findAllRolList(@RequestBody SmBaseParameter parameter) {
    	if(isInfo) logger.info("findAllRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findAllRol", parameter);
			return seguridadCoreBusiness.findAllRol(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmpasegRolListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmpasegRolListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Organizacion
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findOrganizacion")
    public DataResponse<SmpasegOrganizacionApi> findOrganizacion(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findOrganizacion", parameter);
			return seguridadCoreBusiness.findOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countOrganizacion")
    public CountResponse countOrganizacion(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countOrganizacion", parameter);
			return seguridadCoreBusiness.countOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesOrganizacion")
    public DataListResponse<SmpasegOrganizacionApi> findEntriesOrganizacion(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesOrganizacion", parameter);
			return seguridadCoreBusiness.findEntriesOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveOrganizacion")
    public IdResponse saveOrganizacion(@RequestBody DataParameter<SmpasegOrganizacionApi> parameter) {
    	if(isInfo) logger.info("saveOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "create", parameter);
			return seguridadCoreBusiness.saveOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteOrganizacion")
    public SmBaseResponse deleteOrganizacion(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deleteOrganizacion", parameter);
			return seguridadCoreBusiness.deleteOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @RequestMapping("/findAllOrganizacion")
    public SmpasegOrganizacionListResponse findAllOrganizacionList(@RequestBody SmBaseParameter parameter) {
    	if(isInfo) logger.info("findAllOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findAllOrganizacion", parameter);
			return seguridadCoreBusiness.findAllOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmpasegOrganizacionListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmpasegOrganizacionListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Usuario
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findUsuario")
    public DataResponse<SmpasegUsuarioApi> findUsuario(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findUsuario:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findUsuario", parameter);
			return seguridadCoreBusiness.findUsuario(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countUsuario")
    public CountResponse countUsuario(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countUsuario:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countUsuario", parameter);
			return seguridadCoreBusiness.countUsuario(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesUsuario")
    public DataListResponse<SmpasegUsuarioApi> findEntriesUsuario(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesUsuario:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesUsuario", parameter);
			return seguridadCoreBusiness.findEntriesUsuario(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveUsuario")
    public IdResponse saveUsuario(@RequestBody DataParameter<SmpasegUsuarioApi> parameter) {
    	if(isInfo) logger.info("saveUsuario:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "create", parameter);
			return seguridadCoreBusiness.saveUsuario(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteUsuario")
    public SmBaseResponse deleteUsuario(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteUsuario:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deleteUsuario", parameter);
			return seguridadCoreBusiness.deleteUsuario(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos Permiso
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findPermiso")
    public DataResponse<SmpasegPermisoApi> findPermiso(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findPermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findPermiso", parameter);
			return seguridadCoreBusiness.findPermiso(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countPermiso")
    public CountResponse countPermiso(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countPermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countPermiso", parameter);
			return seguridadCoreBusiness.countPermiso(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesPermiso")
    public DataListResponse<SmpasegPermisoApi> findEntriesPermiso(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesPermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesPermiso", parameter);
			return seguridadCoreBusiness.findEntriesPermiso(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/savePermiso")
    public IdResponse savePermiso(@RequestBody DataParameter<SmpasegPermisoApi> parameter) {
    	if(isInfo) logger.info("savePermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "create", parameter);
			return seguridadCoreBusiness.savePermiso(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deletePermiso")
    public SmBaseResponse deletePermiso(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deletePermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deletePermiso", parameter);
			return seguridadCoreBusiness.deletePermiso(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @RequestMapping("/findAllPermiso")
    public SmpasegPermisoListResponse findAllPermisoList(@RequestBody SmBaseParameter parameter) {
    	if(isInfo) logger.info("findAllPermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findAllPermiso", parameter);
			return seguridadCoreBusiness.findAllPermiso(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmpasegPermisoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmpasegPermisoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos PermisoRol
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findPermisoRol")
    public DataResponse<SmpasegPermisoRolApi> findPermisoRol(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findPermisoRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findPermisoRol", parameter);
			return seguridadCoreBusiness.findPermisoRol(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countPermisoRol")
    public CountResponse countPermisoRol(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countPermisoRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countPermisoRol", parameter);
			return seguridadCoreBusiness.countPermisoRol(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesPermisoRol")
    public DataListResponse<SmpasegPermisoRolApi> findEntriesPermisoRol(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesPermisoRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesPermisoRol", parameter);
			return seguridadCoreBusiness.findEntriesPermisoRol(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/savePermisoRol")
    public IdResponse savePermisoRol(@RequestBody DataParameter<SmpasegPermisoRolApi> parameter) {
    	if(isInfo) logger.info("savePermisoRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "create", parameter);
			return seguridadCoreBusiness.savePermisoRol(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deletePermisoRol")
    public SmBaseResponse deletePermisoRol(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deletePermisoRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deletePermisoRol", parameter);
			return seguridadCoreBusiness.deletePermisoRol(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos AuditoriaUsuarios
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findAuditoriaUsuarios")
    public DataResponse<SmpasegAuditoriaUsuariosApi> findAuditoriaUsuarios(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findAuditoriaUsuarios:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findAuditoriaUsuarios", parameter);
			return seguridadCoreBusiness.findAuditoriaUsuarios(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countAuditoriaUsuarios")
    public CountResponse countAuditoriaUsuarios(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countAuditoriaUsuarios:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countAuditoriaUsuarios", parameter);
			return seguridadCoreBusiness.countAuditoriaUsuarios(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesAuditoriaUsuarios")
    public DataListResponse<SmpasegAuditoriaUsuariosApi> findEntriesAuditoriaUsuarios(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesAuditoriaUsuarios:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesAuditoriaUsuarios", parameter);
			return seguridadCoreBusiness.findEntriesAuditoriaUsuarios(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveAuditoriaUsuarios")
    public IdResponse saveAuditoriaUsuarios(@RequestBody DataParameter<SmpasegAuditoriaUsuariosApi> parameter) {
    	if(isInfo) logger.info("saveAuditoriaUsuarios:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "create", parameter);
			return seguridadCoreBusiness.saveAuditoriaUsuarios(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    /**
     * Crea registro AuditoriaUsuarios
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @RequestMapping("/createAuditoriaUsuarios")
    public IdResponse createAuditoriaUsuarios(@RequestBody SmpasegAuditoriaUsuariosCreateParameter parameter) {
    	if(isInfo) logger.info("createAuditoriaUsuarios:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "createAuditoriaUsuarios", parameter);
			return seguridadCoreBusiness.createAuditoriaUsuarios(parameter);
		} catch (SmException e) {
			logger.warn("SmException: " + parameter + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception: " + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/autenticacion")
    public SmpasegUsuarioResponse autenticacion(@RequestBody AutenticacionParameter parameter) {
    	if(isInfo) logger.info("autenticacion:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "autenticacion", parameter);
			return seguridadCoreBusiness.autenticacion(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmpasegUsuarioResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmpasegUsuarioResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/cambiarPassword")
    public SmBaseResponse cambiarPassword(@RequestBody CambiarPasswordParameter parameter) {
    	if(isInfo) logger.info("cambiarPassword:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "cambiarPassword", parameter);
			return seguridadCoreBusiness.cambiarPassword(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/resetPassword")
    public SmBaseResponse resetPassword(@RequestBody ResetPasswordParameter parameter) {
    	if(isInfo) logger.info("resetPassword:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "resetPassword", parameter);
			return seguridadCoreBusiness.resetPassword(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/getUsuario")
    public SmpasegUsuarioResponse getUsuario(@RequestBody GetUsuarioParameter parameter) {
    	if(isInfo) logger.info("getUsuario:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "getUsuario", parameter);
			return seguridadCoreBusiness.getUsuario(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmpasegUsuarioResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmpasegUsuarioResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/getPermisosRol")
    public PermisoDtoListResponse getPermisosRol(@RequestBody GetPermisosRolParameter parameter) {
    	if(isInfo) logger.info("getPermisosRol:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "getPermisosRol", parameter);
			return seguridadCoreBusiness.getPermisosRol(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new PermisoDtoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new PermisoDtoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/validarToken")
    public DatosTokenResponse validarToken(@RequestBody ValidarTokenParameter parameter) {
    	if(isInfo) logger.info("validarToken:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "validarToken", parameter);
			return seguridadCoreBusiness.validarToken(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DatosTokenResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DatosTokenResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/configurarDominio")
    public StringResponse configurarDominio(@RequestBody ConfigurarDominioParameter parameter) {
    	if(isInfo) logger.info("configurarDominio:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "configurarDominio", parameter);
			return seguridadCoreBusiness.configurarDominio(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new StringResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new StringResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/getOrganizacionPorCodigo")
    public SmpasegOrganizacionResponse getOrganizacionPorCodigo(@RequestBody StringParameter parameter) {
    	if(isInfo) logger.info("getOrganizacionPorCodigo:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "getOrganizacionPorCodigo", parameter);
			return seguridadCoreBusiness.getOrganizacionPorCodigo(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmpasegOrganizacionResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmpasegOrganizacionResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/getPermisoRol")
    public SmpasegPermisoRolResponse getPermisoRol(@RequestBody GetRolPermisoParameter parameter) {
    	if(isInfo) logger.info("getPermisoRol:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "getPermisoRol", parameter);
			return seguridadCoreBusiness.getPermisoRol(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmpasegPermisoRolResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmpasegPermisoRolResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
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
			@RequestParam(required=false) String pushKey,
			@RequestParam(required=false) String accion,
			@RequestParam(required=false) String nombre,
			@RequestParam(required=false) String usuarioId,
			@RequestParam(required=false) String nit,
			@RequestParam(required=false) String logo,
			@RequestParam(required=false) String celular,
			@RequestParam(required=false) String dominioId,
			@RequestParam(required=false) String habilitar,
			@RequestParam(required=false) String habilitado,
			@RequestParam(required=false) String permisoId,
			@RequestParam(required=false) String email,
			@RequestParam(required=false) String apellidos,
			@RequestParam(required=false) String area,
			@RequestParam(required=false) String expiraPassword,
			@RequestParam(required=false) String codigo,
			@RequestParam(required=false) String organizacionId,
			@RequestParam(required=false) String categoria,
			@RequestParam(required=false) String direccion,
			@RequestParam(required=false) String creacion,
			@RequestParam(required=false) String ultimoCambio,
			@RequestParam(required=false) String rolId,
			@RequestParam(required=false) String fecha,
			@RequestParam(required=false) String observaciones,
			@RequestParam(required=false) String fechaActualizacion,
			@RequestParam(required=false) String fechaCreacion,
    		@RequestParam(required=false, defaultValue="sm") String tenantId
    		) {
    		if(isInfo) logger.info("query:"+entity);
    		
    		ApiHeader header= new ApiHeader(seguridadCoreConfig.getCoreName(), seguridadCoreConfig.getSystemUserId(), tenantId);
    		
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
		if(entity.equals("Dominio")){
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.DOMINIO_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.DOMINIO_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(habilitado != null) {
				 if(habilitado.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.DOMINIO_HABILITADO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterSeguridadApi.DOMINIO_HABILITADO, Boolean.valueOf(habilitado), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.DOMINIO_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.DOMINIO_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return seguridadCoreBusiness.findEntriesDominio(parameter).getData();
		} else
		if(entity.equals("Rol")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ROL_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ROL_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ROL_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ROL_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(categoria != null) {
				 if(categoria.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ROL_CATEGORIA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemEnumCodeList(FilterSeguridadApi.ROL_CATEGORIA, Arrays.asList(categoria.split(";")), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			} 
			 if(descripcion != null) {
				 if(descripcion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ROL_DESCRIPCION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ROL_DESCRIPCION, descripcion, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(ultimoCambio != null) {
				 String[] dates = ultimoCambio.split("-");
				 if(ultimoCambio.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ROL_ULTIMOCAMBIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.ROL_ULTIMOCAMBIO, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(creacion != null) {
				 String[] dates = creacion.split("-");
				 if(creacion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ROL_CREACION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.ROL_CREACION, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			return seguridadCoreBusiness.findEntriesRol(parameter).getData();
		} else
		if(entity.equals("Organizacion")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ORGANIZACION_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ORGANIZACION_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ORGANIZACION_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ORGANIZACION_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(categoria != null) {
				 if(categoria.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ORGANIZACION_CATEGORIA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemEnumCodeList(FilterSeguridadApi.ORGANIZACION_CATEGORIA, Arrays.asList(categoria.split(";")), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			} 
			 if(logo != null) {
				 if(logo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ORGANIZACION_LOGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ORGANIZACION_LOGO, logo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(email != null) {
				 if(email.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ORGANIZACION_EMAIL, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ORGANIZACION_EMAIL, email, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(direccion != null) {
				 if(direccion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ORGANIZACION_DIRECCION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ORGANIZACION_DIRECCION, direccion, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nit != null) {
				 if(nit.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ORGANIZACION_NIT, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ORGANIZACION_NIT, nit, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(observaciones != null) {
				 if(observaciones.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.ORGANIZACION_OBSERVACIONES, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ORGANIZACION_OBSERVACIONES, observaciones, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return seguridadCoreBusiness.findEntriesOrganizacion(parameter).getData();
		} else
		if(entity.equals("Usuario")){
			 if(email != null) {
				 if(email.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_EMAIL, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.USUARIO_EMAIL, email, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(rolId != null) {
				 if(rolId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_ROL, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(rolId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterSeguridadApi.USUARIO_ROL, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(organizacionId != null) {
				 if(organizacionId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_ORGANIZACION, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(organizacionId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterSeguridadApi.USUARIO_ORGANIZACION, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(habilitar != null) {
				 if(habilitar.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_HABILITAR, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterSeguridadApi.USUARIO_HABILITAR, Boolean.valueOf(habilitar), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.USUARIO_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(apellidos != null) {
				 if(apellidos.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_APELLIDOS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.USUARIO_APELLIDOS, apellidos, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(celular != null) {
				 if(celular.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_CELULAR, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.USUARIO_CELULAR, celular, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(expiraPassword != null) {
				 String[] dates = expiraPassword.split("-");
				 if(expiraPassword.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_EXPIRAPASSWORD, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.USUARIO_EXPIRAPASSWORD, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(fechaActualizacion != null) {
				 String[] dates = fechaActualizacion.split("-");
				 if(fechaActualizacion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_FECHAACTUALIZACION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.USUARIO_FECHAACTUALIZACION, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(fechaCreacion != null) {
				 String[] dates = fechaCreacion.split("-");
				 if(fechaCreacion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_FECHACREACION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.USUARIO_FECHACREACION, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(area != null) {
				 if(area.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_AREA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.USUARIO_AREA, area, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(dominioId != null) {
				 if(dominioId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_DOMINIO, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(dominioId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterSeguridadApi.USUARIO_DOMINIO, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(pushKey != null) {
				 if(pushKey.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.USUARIO_PUSHKEY, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.USUARIO_PUSHKEY, pushKey, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return seguridadCoreBusiness.findEntriesUsuario(parameter).getData();
		} else
		if(entity.equals("Permiso")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.PERMISO_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.PERMISO_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(descripcion != null) {
				 if(descripcion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.PERMISO_DESCRIPCION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.PERMISO_DESCRIPCION, descripcion, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return seguridadCoreBusiness.findEntriesPermiso(parameter).getData();
		} else
		if(entity.equals("PermisoRol")){
			 if(rolId != null) {
				 if(rolId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.PERMISOROL_ROL, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(rolId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterSeguridadApi.PERMISOROL_ROL, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(permisoId != null) {
				 if(permisoId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.PERMISOROL_PERMISO, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(permisoId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterSeguridadApi.PERMISOROL_PERMISO, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(fechaCreacion != null) {
				 String[] dates = fechaCreacion.split("-");
				 if(fechaCreacion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.PERMISOROL_FECHACREACION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.PERMISOROL_FECHACREACION, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			return seguridadCoreBusiness.findEntriesPermisoRol(parameter).getData();
		} else
		if(entity.equals("AuditoriaUsuarios")){
			 if(accion != null) {
				 if(accion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.AUDITORIAUSUARIOS_ACCION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemEnumCodeList(FilterSeguridadApi.AUDITORIAUSUARIOS_ACCION, Arrays.asList(accion.split(";")), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			} 
			 if(fecha != null) {
				 String[] dates = fecha.split("-");
				 if(fecha.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.AUDITORIAUSUARIOS_FECHA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.AUDITORIAUSUARIOS_FECHA, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(usuarioId != null) {
				 if(usuarioId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.AUDITORIAUSUARIOS_USUARIO, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(usuarioId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterSeguridadApi.AUDITORIAUSUARIOS_USUARIO, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			return seguridadCoreBusiness.findEntriesAuditoriaUsuarios(parameter).getData();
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
    		
	
				if(entity.equals("Dominio")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpasegDominioApi());
				} else
				if(entity.equals("Rol")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpasegRolApi());
				} else
				if(entity.equals("Organizacion")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpasegOrganizacionApi());
				} else
				if(entity.equals("Usuario")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpasegUsuarioApi());
				} else
				if(entity.equals("Permiso")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpasegPermisoApi());
				} else
				if(entity.equals("PermisoRol")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpasegPermisoRolApi());
				} else
				if(entity.equals("AuditoriaUsuarios")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpasegAuditoriaUsuariosApi());
				} else
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Entity invalid:"+entity);
    		}
    		
    		try {
    			ApiHeader header= new ApiHeader(seguridadCoreConfig.getCoreName(), seguridadCoreConfig.getSystemUserId(), tenantId);
				LongParameter parameter=new LongParameter(id, header);
	
				if(entity.equals("Dominio")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.DOMINIO_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmpasegDominioApi> lr = seguridadCoreBusiness.findEntriesDominio(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(seguridadCoreBusiness.findDominio(parameter).getData());
				} else
				if(entity.equals("Rol")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ROL_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmpasegRolApi> lr = seguridadCoreBusiness.findEntriesRol(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(seguridadCoreBusiness.findRol(parameter).getData());
				} else
				if(entity.equals("Organizacion")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.ORGANIZACION_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmpasegOrganizacionApi> lr = seguridadCoreBusiness.findEntriesOrganizacion(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(seguridadCoreBusiness.findOrganizacion(parameter).getData());
				} else
				if(entity.equals("Usuario")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.USUARIO_EMAIL, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmpasegUsuarioApi> lr = seguridadCoreBusiness.findEntriesUsuario(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(seguridadCoreBusiness.findUsuario(parameter).getData());
				} else
				if(entity.equals("Permiso")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.PERMISO_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmpasegPermisoApi> lr = seguridadCoreBusiness.findEntriesPermiso(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(seguridadCoreBusiness.findPermiso(parameter).getData());
				} else
				if(entity.equals("PermisoRol")){
					return ResponseEntity.status(HttpStatus.OK).body(seguridadCoreBusiness.findPermisoRol(parameter).getData());
				} else
				if(entity.equals("AuditoriaUsuarios")){
					return ResponseEntity.status(HttpStatus.OK).body(seguridadCoreBusiness.findAuditoriaUsuarios(parameter).getData());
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
			ApiHeader header= new ApiHeader(seguridadCoreConfig.getCoreName(), userId, tenantId);
    		
				if(entity.equals("Dominio")){
					SmpasegDominioApi dominio = SeguridadModelApiUtil.bindSmpasegDominioMap2Api(map);
					DataParameter<SmpasegDominioApi> parameter = new DataParameter<SmpasegDominioApi>();
					parameter.setHeader(header);
					parameter.setData(dominio);
					seguridadCoreBusiness.saveDominio(parameter);
				} else
				if(entity.equals("Rol")){
					SmpasegRolApi rol = SeguridadModelApiUtil.bindSmpasegRolMap2Api(map);
					DataParameter<SmpasegRolApi> parameter = new DataParameter<SmpasegRolApi>();
					parameter.setHeader(header);
					parameter.setData(rol);
					seguridadCoreBusiness.saveRol(parameter);
				} else
				if(entity.equals("Organizacion")){
					SmpasegOrganizacionApi organizacion = SeguridadModelApiUtil.bindSmpasegOrganizacionMap2Api(map);
					DataParameter<SmpasegOrganizacionApi> parameter = new DataParameter<SmpasegOrganizacionApi>();
					parameter.setHeader(header);
					parameter.setData(organizacion);
					seguridadCoreBusiness.saveOrganizacion(parameter);
				} else
				if(entity.equals("Usuario")){
					SmpasegUsuarioApi usuario = SeguridadModelApiUtil.bindSmpasegUsuarioMap2Api(map);
					DataParameter<SmpasegUsuarioApi> parameter = new DataParameter<SmpasegUsuarioApi>();
					parameter.setHeader(header);
					parameter.setData(usuario);
					seguridadCoreBusiness.saveUsuario(parameter);
				} else
				if(entity.equals("Permiso")){
					SmpasegPermisoApi permiso = SeguridadModelApiUtil.bindSmpasegPermisoMap2Api(map);
					DataParameter<SmpasegPermisoApi> parameter = new DataParameter<SmpasegPermisoApi>();
					parameter.setHeader(header);
					parameter.setData(permiso);
					seguridadCoreBusiness.savePermiso(parameter);
				} else
				if(entity.equals("PermisoRol")){
					SmpasegPermisoRolApi permisoRol = SeguridadModelApiUtil.bindSmpasegPermisoRolMap2Api(map);
					DataParameter<SmpasegPermisoRolApi> parameter = new DataParameter<SmpasegPermisoRolApi>();
					parameter.setHeader(header);
					parameter.setData(permisoRol);
					seguridadCoreBusiness.savePermisoRol(parameter);
				} else
				if(entity.equals("AuditoriaUsuarios")){
					SmpasegAuditoriaUsuariosApi auditoriaUsuarios = SeguridadModelApiUtil.bindSmpasegAuditoriaUsuariosMap2Api(map);
					DataParameter<SmpasegAuditoriaUsuariosApi> parameter = new DataParameter<SmpasegAuditoriaUsuariosApi>();
					parameter.setHeader(header);
					parameter.setData(auditoriaUsuarios);
					seguridadCoreBusiness.saveAuditoriaUsuarios(parameter);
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
	    		return super.info(seguridadCoreConfig.getCoreName(), seguridadCoreConfig.getCoreVersion()); 
	    	}else   	
	    	if(ManagerGetOptions.ENABLED.name().equals(option)){
	    		return seguridadCoreConfig.getCoreEnable().toString(); 
	    	}else {
	    		return seguridadCoreBusiness.smManagerGet(option); 	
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
    		map.put("enable", seguridadCoreConfig.getCoreEnable());
    	}else if(option.equals("detail")) {
        	map.put("name", seguridadCoreConfig.getCoreName());
        	map.put("version", seguridadCoreConfig.getCoreVersion());
        	map.put("enable", seguridadCoreConfig.getCoreEnable());   		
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
        		seguridadCoreConfig.setCoreEnable(true);
        	}else
        		if(ManagerSetOptions.DISABLE.name().equals(parameter.getAction())){
        		seguridadCoreConfig.setCoreEnable(false);
        	}else { 
        		seguridadCoreBusiness.smManagerSet(parameter);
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
			validateParameterHeader(parameter, seguridadCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "updateSchema", parameter);
			return seguridadCoreBusiness.updateSchema(parameter);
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
			validateParameterHeader(parameter, seguridadCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "loadInitData", parameter);
			seguridadCoreBusiness.loadInitData(parameter);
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
			validateParameterHeader(parameter, seguridadCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "saveEtlData", parameter);
			return seguridadCoreBusiness.saveEtlData(parameter);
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
			validateParameterHeader(parameter, seguridadCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "processTask", parameter);
			seguridadCoreBusiness.processTask(parameter);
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
    	if(seguridadCoreConfig.getCoreEnable()==false){
    		if(isInfo) logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***
    
	@Autowired
	private JwtService jwtService;

	@RequestMapping(value = "/tokauth", method = RequestMethod.POST)
	public ResponseEntity<Map<String, Object>> tokauth(
			@RequestParam(value = "username", required = true) String username,
			@RequestParam(value = "password", required = true) String password,
			@RequestParam(value = "tenantId", required = false) String tenantId
			) throws Exception {
		logger.debug("createAuthenticationToken");
		
		//Consulta en el business la autenticacion. Si falla retorna error
		SmpasegUsuarioApi userSm = null;
		try {
			AutenticacionParameter parameter= new AutenticacionParameter();
			parameter.setHeader(new ApiHeader(seguridadCoreConfig.getCoreName(), seguridadCoreConfig.getSystemUserId(), tenantId));
			parameter.setEmail(username);
			parameter.setPassword(password);
			SmpasegUsuarioResponse userReponse = seguridadCoreBusiness.autenticacion(parameter);
			userSm = userReponse.getData();
		}catch(SmException e) {
			Map<String, Object> map = new LinkedHashMap<String, Object>();
			map.put("response", "ERROR");
			map.put("errorCode", e.getSmExceptionCode().getCode());
			map.put("errordescription", e.getDetail());
			return ResponseEntity.ok(map);			
		}
		
		//Crea objetos necesarios para crear JWT token
        List<SimpleGrantedAuthority> authorities = Arrays.asList(new SimpleGrantedAuthority(userSm.getRol().getCodigo()));
		User userdetails = new User( userSm.getEmail(), password, authorities); 		
		String token = jwtService.generateToken(userdetails);
		
		//Token creado OK. genera respuesta
		Map<String, Object> map = new LinkedHashMap<String, Object>();
		map.put("response", "OK");
		map.put("token", token);
		map.put("userId", userSm.getId());
		map.put("userName", userSm.getEmail());
		map.put("roleId", userSm.getRol().getId());
		map.put("roleCode", userSm.getRol().getCodigo());
		map.put("tenantId", userSm.getDominio().getCodigo());
		map.put("roleCategory", userSm.getRol().getCategoria().name());
		map.put("orgCode", userSm.getOrganizacion().getCodigo());
		map.put("orgId", userSm.getOrganizacion().getId());
		map.put("logo", userSm.getOrganizacion().getLogo());
		
		Long entidadIdEnCoreEntidad= null;
		Long entidadIdEnCoreOT= null;
		Long tallerIdEnCoreOT= null;
		
		//************************************************/
		// Si la organizacion es taller o entidad entonces busca los id en los otros microservicios para guardarlos en la sesion
		//************************************************/
		ApiHeader headerMultitenant = new ApiHeader(seguridadCoreConfig.getCoreName(), seguridadCoreConfig.getSystemUserId(), tenantId);
		if(SmpasegCategoriaRolApi.ENTIDAD.equals(userSm.getOrganizacion().getCategoria())) {
			
			ListPageParameter findEntriesParameter = FindEntriesUtil.getDefaultListPageParameter(10, headerMultitenant);
			findEntriesParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.ENTIDAD_CODIGO, userSm.getOrganizacion().getCodigo(), FilterConditionStringEnum.FIRST_EQUAL));
			List<SmpaentEntidadApi> entidadData = entidadesClient.findEntriesEntidad(findEntriesParameter );
			if(entidadData.size() > 0) {
				entidadIdEnCoreEntidad = entidadData.get(0).getId();
			}
			
			findEntriesParameter = FindEntriesUtil.getDefaultListPageParameter(10, headerMultitenant);
			findEntriesParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterOtApi.ENTIDAD_CODIGO, userSm.getOrganizacion().getCodigo(), FilterConditionStringEnum.FIRST_EQUAL));
			List<SmpaotEntidadApi> otData = otClient.findEntriesEntidad(findEntriesParameter );
			if(otData.size() > 0) {
				entidadIdEnCoreOT = otData.get(0).getId();
			}			
		}
		if(SmpasegCategoriaRolApi.TALLER.equals(userSm.getOrganizacion().getCategoria())) {
			
			ListPageParameter findEntriesParameter = FindEntriesUtil.getDefaultListPageParameter(10, headerMultitenant);
			findEntriesParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterOtApi.TALLER_CODIGO, userSm.getOrganizacion().getCodigo(), FilterConditionStringEnum.FIRST_EQUAL));
			List<SmpaotTallerApi> otData = otClient.findEntriesTaller(findEntriesParameter );
			if(otData.size() > 0) {
				tallerIdEnCoreOT = otData.get(0).getId();
			}			
		}
		map.put("entidadIdEnCoreEntidad", entidadIdEnCoreEntidad);
		map.put("entidadIdEnCoreOT", entidadIdEnCoreOT);
		map.put("tallerIdEnCoreOT", tallerIdEnCoreOT);
			
		return ResponseEntity.ok(map);
	}
	

	@RequestMapping(value = "/refreshtoken", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> refreshtoken(HttpServletRequest request) throws Exception {
		logger.debug("refreshtoken");
		
		//TODO Codigo en revision: abaena
		// From the HttpRequest get the claims
		//DefaultClaims claims = (io.jsonwebtoken.impl.DefaultClaims) request.getAttribute("claims");	
//		Map<String, Object> claims = new HashMap<>();
//		claims.put("isAdmin", true);
//		claims.put("isUser", true);		
		
		String tokenCurrent = jwtService.extractJwtFromRequest(request);   
		String userName = jwtService.getUsernameFromToken(tokenCurrent);
		List<SimpleGrantedAuthority> roles = jwtService.getRolesFromToken(tokenCurrent);
		logger.debug("Data from token:"+userName +": "+roles);


		//Map<String, Object> expectedMap = getMapFromIoJsonwebtokenClaims(claims);
		//String token = jwtService.doGenerateRefreshToken(expectedMap, expectedMap.get("sub").toString());
		
		Map<String, Object> claims = jwtService.getClaimsMap(roles);
		String token = jwtService.doGenerateRefreshToken(userName, claims);
		userName = jwtService.getUsernameFromToken(token);
		roles = jwtService.getRolesFromToken(token);
		logger.debug("Data from token:"+userName +": "+roles);
		
		GetUsuarioParameter parameter = new GetUsuarioParameter();
		parameter.setHeader(new ApiHeader(seguridadCoreConfig.getCoreName(), seguridadCoreConfig.getSystemUserId(), "sm"));
		parameter.setEmail(userName);
		SmpasegUsuarioApi userSm = seguridadCoreBusiness.getUsuario(parameter).getData();
		String tenantId = userSm.getDominio().getCodigo();
		
		Map<String, Object> map = new LinkedHashMap<String, Object>();
		map.put("response", "OK");
		map.put("userId", userSm.getId());
		map.put("userName", userSm.getEmail());
		map.put("tenantId", tenantId);
		map.put("roleId", userSm.getRol().getId());
		map.put("roleCode", userSm.getRol().getCodigo());	
		map.put("roleCategory", userSm.getRol().getCategoria().name());
		map.put("orgId", userSm.getOrganizacion().getId());
		map.put("orgCode", userSm.getOrganizacion().getCodigo());
		map.put("logo", userSm.getOrganizacion().getLogo());
		
		Long entidadIdEnCoreEntidad= null;
		Long entidadIdEnCoreOT= null;
		Long tallerIdEnCoreOT= null;
		
		//************************************************/
		// Si la organizacion es taller o entidad entonces busca los id en los otros microservicios para guardarlos en la sesion
		//************************************************/
		ApiHeader headerMultitenant = new ApiHeader(seguridadCoreConfig.getCoreName(), seguridadCoreConfig.getSystemUserId(), tenantId);
		if(SmpasegCategoriaRolApi.ENTIDAD.equals(userSm.getOrganizacion().getCategoria())) {
			
			ListPageParameter findEntriesParameter = FindEntriesUtil.getDefaultListPageParameter(10, headerMultitenant);
			findEntriesParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.ENTIDAD_CODIGO, userSm.getOrganizacion().getCodigo(), FilterConditionStringEnum.FIRST_EQUAL));
			List<SmpaentEntidadApi> entidadData = entidadesClient.findEntriesEntidad(findEntriesParameter );
			if(entidadData.size() > 0) {
				entidadIdEnCoreEntidad = entidadData.get(0).getId();
			}
			
			findEntriesParameter = FindEntriesUtil.getDefaultListPageParameter(10, headerMultitenant);
			findEntriesParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterOtApi.ENTIDAD_CODIGO, userSm.getOrganizacion().getCodigo(), FilterConditionStringEnum.FIRST_EQUAL));
			List<SmpaotEntidadApi> otData = otClient.findEntriesEntidad(findEntriesParameter );
			if(otData.size() > 0) {
				entidadIdEnCoreOT = otData.get(0).getId();
			}			
		}
		if(SmpasegCategoriaRolApi.TALLER.equals(userSm.getOrganizacion().getCategoria())) {
			
			ListPageParameter findEntriesParameter = FindEntriesUtil.getDefaultListPageParameter(10, headerMultitenant);
			findEntriesParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterOtApi.TALLER_CODIGO, userSm.getOrganizacion().getCodigo(), FilterConditionStringEnum.FIRST_EQUAL));
			List<SmpaotTallerApi> otData = otClient.findEntriesTaller(findEntriesParameter );
			if(otData.size() > 0) {
				tallerIdEnCoreOT = otData.get(0).getId();
			}			
		}
		map.put("entidadIdEnCoreEntidad", entidadIdEnCoreEntidad);
		map.put("entidadIdEnCoreOT", entidadIdEnCoreOT);
		map.put("tallerIdEnCoreOT", tallerIdEnCoreOT);
		
		map.put("token", token);
		return ResponseEntity.ok(map);
	} 
	
	 

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
