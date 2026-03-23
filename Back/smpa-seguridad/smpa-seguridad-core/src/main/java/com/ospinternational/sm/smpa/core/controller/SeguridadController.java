package com.ospinternational.sm.smpa.core.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import java.util.Map;
import java.util.HashMap;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import com.ospinternational.sm.smpa.core.config.SeguridadCoreConfig;
import com.ospinternational.sm.smpa.core.business.SeguridadCoreBusiness;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegUsuarioResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegRolListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoRolResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegOrganizacionResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegOrganizacionListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegDominioListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegCategoriaTallerListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.PermisoDtoListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.DatosTokenResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ValidarTokenParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegDominioCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegAuditoriaUsuariosCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ResetPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetUsuarioParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetRolPermisoParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetPermisosRolParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ConfigurarDominioParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.CambiarPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.AutenticacionParameter;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegRolApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoRolApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegOrganizacionApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegDominioApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegCategoriaTallerApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegAuditoriaUsuariosApi;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.api.util.ResponseValues;
import com.ospinternational.sm.api.response.StringResponse;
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

import java.util.List;
import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;

import java.util.LinkedHashMap;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import com.ospinternational.sm.core.config.security.token.JwtService;

import com.ospinternational.sm.smpa.api.client.entidades.EntidadesClient;
import com.ospinternational.sm.smpa.api.client.ot.OtClient;
import com.ospinternational.sm.smpa.api.client.repuestos.RepuestosClient;
import com.ospinternational.sm.smpa.api.defaults.enums.entidades.FilterEntidadesApi;
import com.ospinternational.sm.smpa.api.defaults.enums.ot.FilterOtApi;
import com.ospinternational.sm.smpa.api.defaults.enums.repuestos.FilterRepuestosApi;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegCategoriaRolApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepCategoriaTallerApi;

import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Controlador REST del Microservicio
 * @author OSP International
 *
 */
@RestController
@OpenAPIDefinition(info = @Info(title="smpa-seguridad-core", description="Microservicio encargar de gestionar tenants/usuarios/roles y permisos", version="1.2.0"))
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
	private RepuestosClient repuestosClient;	
	
	@Autowired
	private OtClient otClient;	

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Dominio
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Dominio")
	@PostMapping(value="/findDominio")
    public DataResponse<SmpasegDominioApi> findDominio(@RequestBody LongParameter parameter) {
    	 logger.info("findDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findDominio", parameter);
			return seguridadCoreBusiness.findDominio(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Dominio")
    @PostMapping(value="/countDominio")
    public CountResponse countDominio(@RequestBody ListPageParameter parameter) {
    	 logger.info("countDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countDominio", parameter);
			return seguridadCoreBusiness.countDominio(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Dominio")
    @PostMapping(value="/findEntriesDominio")
    public DataListResponse<SmpasegDominioApi> findEntriesDominio(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesDominio", parameter);
			return seguridadCoreBusiness.findEntriesDominio(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Dominio")
    @PostMapping(value="/saveDominio")
    public IdResponse saveDominio(@RequestBody DataParameter<SmpasegDominioApi> parameter) {
    	 logger.info("saveDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "saveDominio", parameter);
			return seguridadCoreBusiness.saveDominio(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Dominio")
    @PostMapping(value="/deleteDominio")
    public SmBaseResponse deleteDominio(@RequestBody LongParameter parameter) {
    	 logger.info("deleteDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deleteDominio", parameter);
			return seguridadCoreBusiness.deleteDominio(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Dominio
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @Operation(summary = "Crea registro Dominio")
    @PostMapping(value="/createDominio")
    public IdResponse createDominio(@RequestBody SmpasegDominioCreateParameter parameter) {
    	 logger.info("createDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "createDominio", parameter);
			return seguridadCoreBusiness.createDominio(parameter);
		} catch (SmException e) {
						logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
						logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    
    @Operation(summary = "Retorna todos los registros de Dominio")
    @PostMapping(value="/findAllDominio")
    public SmpasegDominioListResponse findAllDominioList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllDominio:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findAllDominio", parameter);
			return seguridadCoreBusiness.findAllDominio(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpasegDominioListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpasegDominioListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Rol
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Rol")
	@PostMapping(value="/findRol")
    public DataResponse<SmpasegRolApi> findRol(@RequestBody LongParameter parameter) {
    	 logger.info("findRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findRol", parameter);
			return seguridadCoreBusiness.findRol(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Rol")
    @PostMapping(value="/countRol")
    public CountResponse countRol(@RequestBody ListPageParameter parameter) {
    	 logger.info("countRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countRol", parameter);
			return seguridadCoreBusiness.countRol(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Rol")
    @PostMapping(value="/findEntriesRol")
    public DataListResponse<SmpasegRolApi> findEntriesRol(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesRol", parameter);
			return seguridadCoreBusiness.findEntriesRol(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Rol")
    @PostMapping(value="/saveRol")
    public IdResponse saveRol(@RequestBody DataParameter<SmpasegRolApi> parameter) {
    	 logger.info("saveRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "saveRol", parameter);
			return seguridadCoreBusiness.saveRol(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Rol")
    @PostMapping(value="/deleteRol")
    public SmBaseResponse deleteRol(@RequestBody LongParameter parameter) {
    	 logger.info("deleteRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deleteRol", parameter);
			return seguridadCoreBusiness.deleteRol(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @Operation(summary = "Retorna todos los registros de Rol")
    @PostMapping(value="/findAllRol")
    public SmpasegRolListResponse findAllRolList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findAllRol", parameter);
			return seguridadCoreBusiness.findAllRol(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpasegRolListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpasegRolListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Organizacion
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Organizacion")
	@PostMapping(value="/findOrganizacion")
    public DataResponse<SmpasegOrganizacionApi> findOrganizacion(@RequestBody LongParameter parameter) {
    	 logger.info("findOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findOrganizacion", parameter);
			return seguridadCoreBusiness.findOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Organizacion")
    @PostMapping(value="/countOrganizacion")
    public CountResponse countOrganizacion(@RequestBody ListPageParameter parameter) {
    	 logger.info("countOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countOrganizacion", parameter);
			return seguridadCoreBusiness.countOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Organizacion")
    @PostMapping(value="/findEntriesOrganizacion")
    public DataListResponse<SmpasegOrganizacionApi> findEntriesOrganizacion(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesOrganizacion", parameter);
			return seguridadCoreBusiness.findEntriesOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Organizacion")
    @PostMapping(value="/saveOrganizacion")
    public IdResponse saveOrganizacion(@RequestBody DataParameter<SmpasegOrganizacionApi> parameter) {
    	 logger.info("saveOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "saveOrganizacion", parameter);
			return seguridadCoreBusiness.saveOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Organizacion")
    @PostMapping(value="/deleteOrganizacion")
    public SmBaseResponse deleteOrganizacion(@RequestBody LongParameter parameter) {
    	 logger.info("deleteOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deleteOrganizacion", parameter);
			return seguridadCoreBusiness.deleteOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @Operation(summary = "Retorna todos los registros de Organizacion")
    @PostMapping(value="/findAllOrganizacion")
    public SmpasegOrganizacionListResponse findAllOrganizacionList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllOrganizacion:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findAllOrganizacion", parameter);
			return seguridadCoreBusiness.findAllOrganizacion(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpasegOrganizacionListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpasegOrganizacionListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Usuario
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Usuario")
	@PostMapping(value="/findUsuario")
    public DataResponse<SmpasegUsuarioApi> findUsuario(@RequestBody LongParameter parameter) {
    	 logger.info("findUsuario:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findUsuario", parameter);
			return seguridadCoreBusiness.findUsuario(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Usuario")
    @PostMapping(value="/countUsuario")
    public CountResponse countUsuario(@RequestBody ListPageParameter parameter) {
    	 logger.info("countUsuario:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countUsuario", parameter);
			return seguridadCoreBusiness.countUsuario(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Usuario")
    @PostMapping(value="/findEntriesUsuario")
    public DataListResponse<SmpasegUsuarioApi> findEntriesUsuario(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesUsuario:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesUsuario", parameter);
			return seguridadCoreBusiness.findEntriesUsuario(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Usuario")
    @PostMapping(value="/saveUsuario")
    public IdResponse saveUsuario(@RequestBody DataParameter<SmpasegUsuarioApi> parameter) {
    	 logger.info("saveUsuario:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "saveUsuario", parameter);
			return seguridadCoreBusiness.saveUsuario(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Usuario")
    @PostMapping(value="/deleteUsuario")
    public SmBaseResponse deleteUsuario(@RequestBody LongParameter parameter) {
    	 logger.info("deleteUsuario:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deleteUsuario", parameter);
			return seguridadCoreBusiness.deleteUsuario(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos Permiso
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Permiso")
	@PostMapping(value="/findPermiso")
    public DataResponse<SmpasegPermisoApi> findPermiso(@RequestBody LongParameter parameter) {
    	 logger.info("findPermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findPermiso", parameter);
			return seguridadCoreBusiness.findPermiso(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Permiso")
    @PostMapping(value="/countPermiso")
    public CountResponse countPermiso(@RequestBody ListPageParameter parameter) {
    	 logger.info("countPermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countPermiso", parameter);
			return seguridadCoreBusiness.countPermiso(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Permiso")
    @PostMapping(value="/findEntriesPermiso")
    public DataListResponse<SmpasegPermisoApi> findEntriesPermiso(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesPermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesPermiso", parameter);
			return seguridadCoreBusiness.findEntriesPermiso(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Permiso")
    @PostMapping(value="/savePermiso")
    public IdResponse savePermiso(@RequestBody DataParameter<SmpasegPermisoApi> parameter) {
    	 logger.info("savePermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "savePermiso", parameter);
			return seguridadCoreBusiness.savePermiso(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Permiso")
    @PostMapping(value="/deletePermiso")
    public SmBaseResponse deletePermiso(@RequestBody LongParameter parameter) {
    	 logger.info("deletePermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deletePermiso", parameter);
			return seguridadCoreBusiness.deletePermiso(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @Operation(summary = "Retorna todos los registros de Permiso")
    @PostMapping(value="/findAllPermiso")
    public SmpasegPermisoListResponse findAllPermisoList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllPermiso:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findAllPermiso", parameter);
			return seguridadCoreBusiness.findAllPermiso(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpasegPermisoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpasegPermisoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos PermisoRol
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro PermisoRol")
	@PostMapping(value="/findPermisoRol")
    public DataResponse<SmpasegPermisoRolApi> findPermisoRol(@RequestBody LongParameter parameter) {
    	 logger.info("findPermisoRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findPermisoRol", parameter);
			return seguridadCoreBusiness.findPermisoRol(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de PermisoRol")
    @PostMapping(value="/countPermisoRol")
    public CountResponse countPermisoRol(@RequestBody ListPageParameter parameter) {
    	 logger.info("countPermisoRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countPermisoRol", parameter);
			return seguridadCoreBusiness.countPermisoRol(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros PermisoRol")
    @PostMapping(value="/findEntriesPermisoRol")
    public DataListResponse<SmpasegPermisoRolApi> findEntriesPermisoRol(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesPermisoRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesPermisoRol", parameter);
			return seguridadCoreBusiness.findEntriesPermisoRol(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro PermisoRol")
    @PostMapping(value="/savePermisoRol")
    public IdResponse savePermisoRol(@RequestBody DataParameter<SmpasegPermisoRolApi> parameter) {
    	 logger.info("savePermisoRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "savePermisoRol", parameter);
			return seguridadCoreBusiness.savePermisoRol(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro PermisoRol")
    @PostMapping(value="/deletePermisoRol")
    public SmBaseResponse deletePermisoRol(@RequestBody LongParameter parameter) {
    	 logger.info("deletePermisoRol:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deletePermisoRol", parameter);
			return seguridadCoreBusiness.deletePermisoRol(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos AuditoriaUsuarios
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro AuditoriaUsuarios")
	@PostMapping(value="/findAuditoriaUsuarios")
    public DataResponse<SmpasegAuditoriaUsuariosApi> findAuditoriaUsuarios(@RequestBody LongParameter parameter) {
    	 logger.info("findAuditoriaUsuarios:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findAuditoriaUsuarios", parameter);
			return seguridadCoreBusiness.findAuditoriaUsuarios(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de AuditoriaUsuarios")
    @PostMapping(value="/countAuditoriaUsuarios")
    public CountResponse countAuditoriaUsuarios(@RequestBody ListPageParameter parameter) {
    	 logger.info("countAuditoriaUsuarios:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countAuditoriaUsuarios", parameter);
			return seguridadCoreBusiness.countAuditoriaUsuarios(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros AuditoriaUsuarios")
    @PostMapping(value="/findEntriesAuditoriaUsuarios")
    public DataListResponse<SmpasegAuditoriaUsuariosApi> findEntriesAuditoriaUsuarios(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesAuditoriaUsuarios:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesAuditoriaUsuarios", parameter);
			return seguridadCoreBusiness.findEntriesAuditoriaUsuarios(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro AuditoriaUsuarios")
    @PostMapping(value="/saveAuditoriaUsuarios")
    public IdResponse saveAuditoriaUsuarios(@RequestBody DataParameter<SmpasegAuditoriaUsuariosApi> parameter) {
    	 logger.info("saveAuditoriaUsuarios:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "saveAuditoriaUsuarios", parameter);
			return seguridadCoreBusiness.saveAuditoriaUsuarios(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    /**
     * Crea registro AuditoriaUsuarios
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @Operation(summary = "Crea registro AuditoriaUsuarios")
    @PostMapping(value="/createAuditoriaUsuarios")
    public IdResponse createAuditoriaUsuarios(@RequestBody SmpasegAuditoriaUsuariosCreateParameter parameter) {
    	 logger.info("createAuditoriaUsuarios:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "createAuditoriaUsuarios", parameter);
			return seguridadCoreBusiness.createAuditoriaUsuarios(parameter);
		} catch (SmException e) {
						logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
						logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	

	/* **********************************************************************
	 * Metodos CategoriaTaller
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro CategoriaTaller")
	@PostMapping(value="/findCategoriaTaller")
    public DataResponse<SmpasegCategoriaTallerApi> findCategoriaTaller(@RequestBody LongParameter parameter) {
    	 logger.info("findCategoriaTaller:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findCategoriaTaller", parameter);
			return seguridadCoreBusiness.findCategoriaTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de CategoriaTaller")
    @PostMapping(value="/countCategoriaTaller")
    public CountResponse countCategoriaTaller(@RequestBody ListPageParameter parameter) {
    	 logger.info("countCategoriaTaller:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "countCategoriaTaller", parameter);
			return seguridadCoreBusiness.countCategoriaTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros CategoriaTaller")
    @PostMapping(value="/findEntriesCategoriaTaller")
    public DataListResponse<SmpasegCategoriaTallerApi> findEntriesCategoriaTaller(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesCategoriaTaller:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findEntriesCategoriaTaller", parameter);
			return seguridadCoreBusiness.findEntriesCategoriaTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro CategoriaTaller")
    @PostMapping(value="/saveCategoriaTaller")
    public IdResponse saveCategoriaTaller(@RequestBody DataParameter<SmpasegCategoriaTallerApi> parameter) {
    	 logger.info("saveCategoriaTaller:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "saveCategoriaTaller", parameter);
			return seguridadCoreBusiness.saveCategoriaTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro CategoriaTaller")
    @PostMapping(value="/deleteCategoriaTaller")
    public SmBaseResponse deleteCategoriaTaller(@RequestBody LongParameter parameter) {
    	 logger.info("deleteCategoriaTaller:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "deleteCategoriaTaller", parameter);
			return seguridadCoreBusiness.deleteCategoriaTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @Operation(summary = "Retorna todos los registros de CategoriaTaller")
    @PostMapping(value="/findAllCategoriaTaller")
    public SmpasegCategoriaTallerListResponse findAllCategoriaTallerList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllCategoriaTaller:");
    	
		try {
			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "findAllCategoriaTaller", parameter);
			return seguridadCoreBusiness.findAllCategoriaTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpasegCategoriaTallerListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpasegCategoriaTallerListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }
    @Operation(summary = "Autenticarse en el sistema")
    @PostMapping(value="/autenticacion")
    public SmpasegUsuarioResponse autenticacion(@RequestBody AutenticacionParameter parameter) {
    	 logger.info("autenticacion:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "autenticacion", parameter);
			return seguridadCoreBusiness.autenticacion(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpasegUsuarioResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpasegUsuarioResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Modificar Password")
    @PostMapping(value="/cambiarPassword")
    public SmBaseResponse cambiarPassword(@RequestBody CambiarPasswordParameter parameter) {
    	 logger.info("cambiarPassword:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "cambiarPassword", parameter);
			return seguridadCoreBusiness.cambiarPassword(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Reset del password. ")
    @PostMapping(value="/resetPassword")
    public SmBaseResponse resetPassword(@RequestBody ResetPasswordParameter parameter) {
    	 logger.info("resetPassword:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "resetPassword", parameter);
			return seguridadCoreBusiness.resetPassword(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta usuario por diferentes paramettros")
    @PostMapping(value="/getUsuario")
    public SmpasegUsuarioResponse getUsuario(@RequestBody GetUsuarioParameter parameter) {
    	 logger.info("getUsuario:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "getUsuario", parameter);
			return seguridadCoreBusiness.getUsuario(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpasegUsuarioResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpasegUsuarioResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta Los permisos del Rol")
    @PostMapping(value="/getPermisosRol")
    public PermisoDtoListResponse getPermisosRol(@RequestBody GetPermisosRolParameter parameter) {
    	 logger.info("getPermisosRol:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "getPermisosRol", parameter);
			return seguridadCoreBusiness.getPermisosRol(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new PermisoDtoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new PermisoDtoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Validar Token Aplicación")
    @PostMapping(value="/validarToken")
    public DatosTokenResponse validarToken(@RequestBody ValidarTokenParameter parameter) {
    	 logger.info("validarToken:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "validarToken", parameter);
			return seguridadCoreBusiness.validarToken(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DatosTokenResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DatosTokenResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Configurar Dominio")
    @PostMapping(value="/configurarDominio")
    public StringResponse configurarDominio(@RequestBody ConfigurarDominioParameter parameter) {
    	 logger.info("configurarDominio:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "configurarDominio", parameter);
			return seguridadCoreBusiness.configurarDominio(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new StringResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new StringResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta Organizacion por Codigo")
    @PostMapping(value="/getOrganizacionPorCodigo")
    public SmpasegOrganizacionResponse getOrganizacionPorCodigo(@RequestBody StringParameter parameter) {
    	 logger.info("getOrganizacionPorCodigo:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "getOrganizacionPorCodigo", parameter);
			return seguridadCoreBusiness.getOrganizacionPorCodigo(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpasegOrganizacionResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpasegOrganizacionResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta registro de permiso por rol por diferentes parametros")
    @PostMapping(value="/getPermisoRol")
    public SmpasegPermisoRolResponse getPermisoRol(@RequestBody GetRolPermisoParameter parameter) {
    	 logger.info("getPermisoRol:");
    	
		try {

			validateParameterHeader(parameter, seguridadCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "getPermisoRol", parameter);
			return seguridadCoreBusiness.getPermisoRol(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpasegPermisoRolResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpasegPermisoRolResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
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
			validateParameterHeader(parameter, seguridadCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "updateSchema", parameter);
			return seguridadCoreBusiness.updateSchema(parameter);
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
    		map.put("enable", seguridadCoreConfig.getCoreEnable());
    	}else if(option.equals("detail")) {
        	map.put("name", seguridadCoreConfig.getCoreName());
        	map.put("version", seguridadCoreConfig.getCoreVersion());
        	map.put("enable", seguridadCoreConfig.getCoreEnable());   		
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
	    		return super.info(seguridadCoreConfig.getCoreName(), seguridadCoreConfig.getCoreVersion()); 
	    	}else   	
	    	if(ManagerGetOptions.ENABLED.name().equals(option)){
	    		return seguridadCoreConfig.getCoreEnable().toString(); 
	    	}else {
	    		return seguridadCoreBusiness.smManagerGet(option); 	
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
        		seguridadCoreConfig.setCoreEnable(true);
        	}else
        		if(ManagerSetOptions.DISABLE.name().equals(parameter.getAction())){
        		seguridadCoreConfig.setCoreEnable(false);
        	}else { 
        		seguridadCoreBusiness.smManagerSet(parameter);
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
			validateParameterHeader(parameter, seguridadCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "loadInitData", parameter);
			seguridadCoreBusiness.loadInitData(parameter);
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
			validateParameterHeader(parameter, seguridadCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(seguridadCoreConfig.getCoreName(), "processTask", parameter);
			seguridadCoreBusiness.processTask(parameter);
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
    	if(Boolean.FALSE.equals(seguridadCoreConfig.getCoreEnable())){
    		 logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***
    
	@Autowired
	private JwtService jwtService;

	@PostMapping(value = "/tokauth")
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

		//Crea el refreshtoken
		Map<String, Object> claims = jwtService.getClaimsMap(authorities);
		String refreshToken = jwtService.doGenerateRefreshToken(userSm.getEmail(), claims);		

		
		//Token creado OK. genera respuesta
		Map<String, Object> map = new LinkedHashMap<String, Object>();
		map.put("response", "OK");
		map.put("token", token);
		map.put("refreshToken", refreshToken);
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
		Long catTallerIdRep=null;
		
		//************************************************/
		// Si la organizacion es taller o entidad entonces busca los id en los otros microservicios para guardarlos en la sesion
		//************************************************/
		ApiHeader headerMultitenant = new ApiHeader(seguridadCoreConfig.getCoreName(), seguridadCoreConfig.getSystemUserId(), userSm.getDominio().getCodigo());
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
			
			//categoriaTaller
			if(userSm.getOrganizacion().getCategoriaTaller() != null) {
				findEntriesParameter = FindEntriesUtil.getDefaultListPageParameter(10, headerMultitenant);
				findEntriesParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.CATEGORIATALLER_CODIGO, userSm.getOrganizacion().getCategoriaTaller().getCodigo(), FilterConditionStringEnum.FIRST_EQUAL));
				List<SmparepCategoriaTallerApi> catTallerData = repuestosClient.findEntriesCategoriaTaller(findEntriesParameter );
				if(catTallerData.size() > 0) {
					catTallerIdRep = catTallerData.get(0).getId();
				}					
			}
		}
		map.put("entidadIdEnCoreEntidad", entidadIdEnCoreEntidad);
		map.put("entidadIdEnCoreOT", entidadIdEnCoreOT);
		map.put("tallerIdEnCoreOT", tallerIdEnCoreOT);
		map.put("catTaller", userSm.getOrganizacion().getCategoriaTaller());
		map.put("catTallerIdRep", catTallerIdRep);
			
		return ResponseEntity.ok(map);
	}
	

	@GetMapping(value = "/refreshtoken")
	public ResponseEntity<Map<String, Object>> refreshtoken(HttpServletRequest request) throws Exception {
		logger.debug("refreshtoken");
		
		//TODO Codigo en revision: abaena
		// From the HttpRequest get the claims
		//DefaultClaims claims = (io.jsonwebtoken.impl.DefaultClaims) request.getAttribute("claims");	
//		Map<String, Object> claims = new HashMap<>();
//		claims.put("isAdmin", true);
//		claims.put("isUser", true);		
		String bearerToken = request.getHeader("Authenticate");

        String tokenCurrent = StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ") ? bearerToken.substring(7, bearerToken.length()) : null;
		
		//String tokenCurrent = jwtService.extractJwtFromRequest(request);   
		String userName = jwtService.getUsernameFromToken(tokenCurrent);
		List<SimpleGrantedAuthority> roles = jwtService.getRolesFromToken(tokenCurrent);
		logger.debug("Data from token:"+userName +": "+roles);
		Map<String, Object> claims = jwtService.getClaimsMap(roles);
				
		String token = jwtService.doGenerateToken(claims, userName);
		String refreshToken = jwtService.doGenerateRefreshToken(userName, claims);
		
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
		Long catTallerIdRep=null;
//		
//		//************************************************/
//		// Si la organizacion es taller o entidad entonces busca los id en los otros microservicios para guardarlos en la sesion
//		//************************************************/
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
			
			//categoriaTaller
			if(userSm.getOrganizacion().getCategoriaTaller() != null) {
				findEntriesParameter = FindEntriesUtil.getDefaultListPageParameter(10, headerMultitenant);
				findEntriesParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.CATEGORIATALLER_CODIGO, userSm.getOrganizacion().getCategoriaTaller().getCodigo(), FilterConditionStringEnum.FIRST_EQUAL));
				List<SmparepCategoriaTallerApi> catTallerData = repuestosClient.findEntriesCategoriaTaller(findEntriesParameter );
				if(catTallerData.size() > 0) {
					catTallerIdRep = catTallerData.get(0).getId();
				}					
			}
			
		}
		map.put("entidadIdEnCoreEntidad", entidadIdEnCoreEntidad);
		map.put("entidadIdEnCoreOT", entidadIdEnCoreOT);
		map.put("tallerIdEnCoreOT", tallerIdEnCoreOT);
		map.put("catTaller", userSm.getOrganizacion().getCategoriaTaller());
		map.put("catTallerIdRep", catTallerIdRep);		
		
		map.put("token", token);
		map.put("refreshToken", refreshToken);
		return ResponseEntity.ok(map);
	} 
	
	 

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
