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
import com.ospinternational.sm.smpa.core.config.RepuestosCoreConfig;
import com.ospinternational.sm.smpa.core.business.RepuestosCoreBusiness;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaListResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepCategoriaTallerListResponse;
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
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.api.util.ResponseValues;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.IntegerResponse;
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


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Controlador REST del Microservicio
 * @author OSP International
 *
 */
@RestController
@OpenAPIDefinition(info = @Info(title="smpa-repuestos-core", description="Gestion de Repuestos y Servicios para mantenimiento de vehiculos", version="1.2.0"))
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
    @Operation(summary = "Busca por id registro Sistema")
	@PostMapping(value="/findSistema")
    public DataResponse<SmparepSistemaApi> findSistema(@RequestBody LongParameter parameter) {
    	 logger.info("findSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findSistema", parameter);
			return repuestosCoreBusiness.findSistema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Sistema")
    @PostMapping(value="/countSistema")
    public CountResponse countSistema(@RequestBody ListPageParameter parameter) {
    	 logger.info("countSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countSistema", parameter);
			return repuestosCoreBusiness.countSistema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Sistema")
    @PostMapping(value="/findEntriesSistema")
    public DataListResponse<SmparepSistemaApi> findEntriesSistema(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesSistema", parameter);
			return repuestosCoreBusiness.findEntriesSistema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Sistema")
    @PostMapping(value="/saveSistema")
    public IdResponse saveSistema(@RequestBody DataParameter<SmparepSistemaApi> parameter) {
    	 logger.info("saveSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveSistema", parameter);
			return repuestosCoreBusiness.saveSistema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Sistema")
    @PostMapping(value="/deleteSistema")
    public SmBaseResponse deleteSistema(@RequestBody LongParameter parameter) {
    	 logger.info("deleteSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteSistema", parameter);
			return repuestosCoreBusiness.deleteSistema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @Operation(summary = "Retorna todos los registros de Sistema")
    @PostMapping(value="/findAllSistema")
    public SmparepSistemaListResponse findAllSistemaList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllSistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findAllSistema", parameter);
			return repuestosCoreBusiness.findAllSistema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmparepSistemaListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmparepSistemaListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Subsistema
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Subsistema")
	@PostMapping(value="/findSubsistema")
    public DataResponse<SmparepSubsistemaApi> findSubsistema(@RequestBody LongParameter parameter) {
    	 logger.info("findSubsistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findSubsistema", parameter);
			return repuestosCoreBusiness.findSubsistema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Subsistema")
    @PostMapping(value="/countSubsistema")
    public CountResponse countSubsistema(@RequestBody ListPageParameter parameter) {
    	 logger.info("countSubsistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countSubsistema", parameter);
			return repuestosCoreBusiness.countSubsistema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Subsistema")
    @PostMapping(value="/findEntriesSubsistema")
    public DataListResponse<SmparepSubsistemaApi> findEntriesSubsistema(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesSubsistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesSubsistema", parameter);
			return repuestosCoreBusiness.findEntriesSubsistema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Subsistema")
    @PostMapping(value="/saveSubsistema")
    public IdResponse saveSubsistema(@RequestBody DataParameter<SmparepSubsistemaApi> parameter) {
    	 logger.info("saveSubsistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveSubsistema", parameter);
			return repuestosCoreBusiness.saveSubsistema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Subsistema")
    @PostMapping(value="/deleteSubsistema")
    public SmBaseResponse deleteSubsistema(@RequestBody LongParameter parameter) {
    	 logger.info("deleteSubsistema:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteSubsistema", parameter);
			return repuestosCoreBusiness.deleteSubsistema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos TipoRepuesto
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro TipoRepuesto")
	@PostMapping(value="/findTipoRepuesto")
    public DataResponse<SmparepTipoRepuestoApi> findTipoRepuesto(@RequestBody LongParameter parameter) {
    	 logger.info("findTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findTipoRepuesto", parameter);
			return repuestosCoreBusiness.findTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de TipoRepuesto")
    @PostMapping(value="/countTipoRepuesto")
    public CountResponse countTipoRepuesto(@RequestBody ListPageParameter parameter) {
    	 logger.info("countTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countTipoRepuesto", parameter);
			return repuestosCoreBusiness.countTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros TipoRepuesto")
    @PostMapping(value="/findEntriesTipoRepuesto")
    public DataListResponse<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesTipoRepuesto", parameter);
			return repuestosCoreBusiness.findEntriesTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro TipoRepuesto")
    @PostMapping(value="/saveTipoRepuesto")
    public IdResponse saveTipoRepuesto(@RequestBody DataParameter<SmparepTipoRepuestoApi> parameter) {
    	 logger.info("saveTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveTipoRepuesto", parameter);
			return repuestosCoreBusiness.saveTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro TipoRepuesto")
    @PostMapping(value="/deleteTipoRepuesto")
    public SmBaseResponse deleteTipoRepuesto(@RequestBody LongParameter parameter) {
    	 logger.info("deleteTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteTipoRepuesto", parameter);
			return repuestosCoreBusiness.deleteTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @Operation(summary = "Retorna todos los registros de TipoRepuesto")
    @PostMapping(value="/findAllTipoRepuesto")
    public SmparepTipoRepuestoListResponse findAllTipoRepuestoList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllTipoRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findAllTipoRepuesto", parameter);
			return repuestosCoreBusiness.findAllTipoRepuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmparepTipoRepuestoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmparepTipoRepuestoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos CategoriaTaller
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro CategoriaTaller")
	@PostMapping(value="/findCategoriaTaller")
    public DataResponse<SmparepCategoriaTallerApi> findCategoriaTaller(@RequestBody LongParameter parameter) {
    	 logger.info("findCategoriaTaller:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findCategoriaTaller", parameter);
			return repuestosCoreBusiness.findCategoriaTaller(parameter);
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
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countCategoriaTaller", parameter);
			return repuestosCoreBusiness.countCategoriaTaller(parameter);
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
    public DataListResponse<SmparepCategoriaTallerApi> findEntriesCategoriaTaller(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesCategoriaTaller:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesCategoriaTaller", parameter);
			return repuestosCoreBusiness.findEntriesCategoriaTaller(parameter);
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
    public IdResponse saveCategoriaTaller(@RequestBody DataParameter<SmparepCategoriaTallerApi> parameter) {
    	 logger.info("saveCategoriaTaller:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveCategoriaTaller", parameter);
			return repuestosCoreBusiness.saveCategoriaTaller(parameter);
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
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteCategoriaTaller", parameter);
			return repuestosCoreBusiness.deleteCategoriaTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro CategoriaTaller
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @Operation(summary = "Crea registro CategoriaTaller")
    @PostMapping(value="/createCategoriaTaller")
    public IdResponse createCategoriaTaller(@RequestBody SmparepCategoriaTallerCreateParameter parameter) {
    	 logger.info("createCategoriaTaller:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "createCategoriaTaller", parameter);
			return repuestosCoreBusiness.createCategoriaTaller(parameter);
		} catch (SmException e) {
						logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
						logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    
    @Operation(summary = "Retorna todos los registros de CategoriaTaller")
    @PostMapping(value="/findAllCategoriaTaller")
    public SmparepCategoriaTallerListResponse findAllCategoriaTallerList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllCategoriaTaller:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findAllCategoriaTaller", parameter);
			return repuestosCoreBusiness.findAllCategoriaTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmparepCategoriaTallerListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmparepCategoriaTallerListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Marca")
	@PostMapping(value="/findMarca")
    public DataResponse<SmparepMarcaApi> findMarca(@RequestBody LongParameter parameter) {
    	 logger.info("findMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findMarca", parameter);
			return repuestosCoreBusiness.findMarca(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Marca")
    @PostMapping(value="/countMarca")
    public CountResponse countMarca(@RequestBody ListPageParameter parameter) {
    	 logger.info("countMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countMarca", parameter);
			return repuestosCoreBusiness.countMarca(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Marca")
    @PostMapping(value="/findEntriesMarca")
    public DataListResponse<SmparepMarcaApi> findEntriesMarca(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesMarca", parameter);
			return repuestosCoreBusiness.findEntriesMarca(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Marca")
    @PostMapping(value="/saveMarca")
    public IdResponse saveMarca(@RequestBody DataParameter<SmparepMarcaApi> parameter) {
    	 logger.info("saveMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveMarca", parameter);
			return repuestosCoreBusiness.saveMarca(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Marca")
    @PostMapping(value="/deleteMarca")
    public SmBaseResponse deleteMarca(@RequestBody LongParameter parameter) {
    	 logger.info("deleteMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteMarca", parameter);
			return repuestosCoreBusiness.deleteMarca(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @Operation(summary = "Retorna todos los registros de Marca")
    @PostMapping(value="/findAllMarca")
    public SmparepMarcaListResponse findAllMarcaList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllMarca:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findAllMarca", parameter);
			return repuestosCoreBusiness.findAllMarca(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmparepMarcaListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmparepMarcaListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Serie
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Serie")
	@PostMapping(value="/findSerie")
    public DataResponse<SmparepSerieApi> findSerie(@RequestBody LongParameter parameter) {
    	 logger.info("findSerie:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findSerie", parameter);
			return repuestosCoreBusiness.findSerie(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Serie")
    @PostMapping(value="/countSerie")
    public CountResponse countSerie(@RequestBody ListPageParameter parameter) {
    	 logger.info("countSerie:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countSerie", parameter);
			return repuestosCoreBusiness.countSerie(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Serie")
    @PostMapping(value="/findEntriesSerie")
    public DataListResponse<SmparepSerieApi> findEntriesSerie(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesSerie:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesSerie", parameter);
			return repuestosCoreBusiness.findEntriesSerie(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Serie")
    @PostMapping(value="/saveSerie")
    public IdResponse saveSerie(@RequestBody DataParameter<SmparepSerieApi> parameter) {
    	 logger.info("saveSerie:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveSerie", parameter);
			return repuestosCoreBusiness.saveSerie(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Serie")
    @PostMapping(value="/deleteSerie")
    public SmBaseResponse deleteSerie(@RequestBody LongParameter parameter) {
    	 logger.info("deleteSerie:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteSerie", parameter);
			return repuestosCoreBusiness.deleteSerie(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos TipoVehiculo
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro TipoVehiculo")
	@PostMapping(value="/findTipoVehiculo")
    public DataResponse<SmparepTipoVehiculoApi> findTipoVehiculo(@RequestBody LongParameter parameter) {
    	 logger.info("findTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findTipoVehiculo", parameter);
			return repuestosCoreBusiness.findTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de TipoVehiculo")
    @PostMapping(value="/countTipoVehiculo")
    public CountResponse countTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	 logger.info("countTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countTipoVehiculo", parameter);
			return repuestosCoreBusiness.countTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros TipoVehiculo")
    @PostMapping(value="/findEntriesTipoVehiculo")
    public DataListResponse<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesTipoVehiculo", parameter);
			return repuestosCoreBusiness.findEntriesTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro TipoVehiculo")
    @PostMapping(value="/saveTipoVehiculo")
    public IdResponse saveTipoVehiculo(@RequestBody DataParameter<SmparepTipoVehiculoApi> parameter) {
    	 logger.info("saveTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveTipoVehiculo", parameter);
			return repuestosCoreBusiness.saveTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro TipoVehiculo")
    @PostMapping(value="/deleteTipoVehiculo")
    public SmBaseResponse deleteTipoVehiculo(@RequestBody LongParameter parameter) {
    	 logger.info("deleteTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteTipoVehiculo", parameter);
			return repuestosCoreBusiness.deleteTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @Operation(summary = "Retorna todos los registros de TipoVehiculo")
    @PostMapping(value="/findAllTipoVehiculo")
    public SmparepTipoVehiculoListResponse findAllTipoVehiculoList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findAllTipoVehiculo", parameter);
			return repuestosCoreBusiness.findAllTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmparepTipoVehiculoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmparepTipoVehiculoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Repuesto")
	@PostMapping(value="/findRepuesto")
    public DataResponse<SmparepRepuestoApi> findRepuesto(@RequestBody LongParameter parameter) {
    	 logger.info("findRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findRepuesto", parameter);
			return repuestosCoreBusiness.findRepuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Repuesto")
    @PostMapping(value="/countRepuesto")
    public CountResponse countRepuesto(@RequestBody ListPageParameter parameter) {
    	 logger.info("countRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countRepuesto", parameter);
			return repuestosCoreBusiness.countRepuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Repuesto")
    @PostMapping(value="/findEntriesRepuesto")
    public DataListResponse<SmparepRepuestoApi> findEntriesRepuesto(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesRepuesto", parameter);
			return repuestosCoreBusiness.findEntriesRepuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Repuesto")
    @PostMapping(value="/saveRepuesto")
    public IdResponse saveRepuesto(@RequestBody DataParameter<SmparepRepuestoApi> parameter) {
    	 logger.info("saveRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveRepuesto", parameter);
			return repuestosCoreBusiness.saveRepuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Repuesto")
    @PostMapping(value="/deleteRepuesto")
    public SmBaseResponse deleteRepuesto(@RequestBody LongParameter parameter) {
    	 logger.info("deleteRepuesto:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteRepuesto", parameter);
			return repuestosCoreBusiness.deleteRepuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro RepuestosPorTipoVehiculo")
	@PostMapping(value="/findRepuestosPorTipoVehiculo")
    public DataResponse<SmparepRepuestosPorTipoVehiculoApi> findRepuestosPorTipoVehiculo(@RequestBody LongParameter parameter) {
    	 logger.info("findRepuestosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findRepuestosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.findRepuestosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de RepuestosPorTipoVehiculo")
    @PostMapping(value="/countRepuestosPorTipoVehiculo")
    public CountResponse countRepuestosPorTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	 logger.info("countRepuestosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countRepuestosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.countRepuestosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros RepuestosPorTipoVehiculo")
    @PostMapping(value="/findEntriesRepuestosPorTipoVehiculo")
    public DataListResponse<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesRepuestosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesRepuestosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.findEntriesRepuestosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro RepuestosPorTipoVehiculo")
    @PostMapping(value="/saveRepuestosPorTipoVehiculo")
    public IdResponse saveRepuestosPorTipoVehiculo(@RequestBody DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) {
    	 logger.info("saveRepuestosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveRepuestosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.saveRepuestosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro RepuestosPorTipoVehiculo")
    @PostMapping(value="/deleteRepuestosPorTipoVehiculo")
    public SmBaseResponse deleteRepuestosPorTipoVehiculo(@RequestBody LongParameter parameter) {
    	 logger.info("deleteRepuestosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteRepuestosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.deleteRepuestosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos Servicio
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Servicio")
	@PostMapping(value="/findServicio")
    public DataResponse<SmparepServicioApi> findServicio(@RequestBody LongParameter parameter) {
    	 logger.info("findServicio:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findServicio", parameter);
			return repuestosCoreBusiness.findServicio(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Servicio")
    @PostMapping(value="/countServicio")
    public CountResponse countServicio(@RequestBody ListPageParameter parameter) {
    	 logger.info("countServicio:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countServicio", parameter);
			return repuestosCoreBusiness.countServicio(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Servicio")
    @PostMapping(value="/findEntriesServicio")
    public DataListResponse<SmparepServicioApi> findEntriesServicio(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesServicio:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesServicio", parameter);
			return repuestosCoreBusiness.findEntriesServicio(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Servicio")
    @PostMapping(value="/saveServicio")
    public IdResponse saveServicio(@RequestBody DataParameter<SmparepServicioApi> parameter) {
    	 logger.info("saveServicio:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveServicio", parameter);
			return repuestosCoreBusiness.saveServicio(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Servicio")
    @PostMapping(value="/deleteServicio")
    public SmBaseResponse deleteServicio(@RequestBody LongParameter parameter) {
    	 logger.info("deleteServicio:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteServicio", parameter);
			return repuestosCoreBusiness.deleteServicio(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro ServiciosPorTipoVehiculo")
	@PostMapping(value="/findServiciosPorTipoVehiculo")
    public DataResponse<SmparepServiciosPorTipoVehiculoApi> findServiciosPorTipoVehiculo(@RequestBody LongParameter parameter) {
    	 logger.info("findServiciosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findServiciosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.findServiciosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de ServiciosPorTipoVehiculo")
    @PostMapping(value="/countServiciosPorTipoVehiculo")
    public CountResponse countServiciosPorTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	 logger.info("countServiciosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countServiciosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.countServiciosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros ServiciosPorTipoVehiculo")
    @PostMapping(value="/findEntriesServiciosPorTipoVehiculo")
    public DataListResponse<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesServiciosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "findEntriesServiciosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.findEntriesServiciosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro ServiciosPorTipoVehiculo")
    @PostMapping(value="/saveServiciosPorTipoVehiculo")
    public IdResponse saveServiciosPorTipoVehiculo(@RequestBody DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) {
    	 logger.info("saveServiciosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "saveServiciosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.saveServiciosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro ServiciosPorTipoVehiculo")
    @PostMapping(value="/deleteServiciosPorTipoVehiculo")
    public SmBaseResponse deleteServiciosPorTipoVehiculo(@RequestBody LongParameter parameter) {
    	 logger.info("deleteServiciosPorTipoVehiculo:");
    	
		try {
			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "deleteServiciosPorTipoVehiculo", parameter);
			return repuestosCoreBusiness.deleteServiciosPorTipoVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    @Operation(summary = "Buscar Repuestos")
    @PostMapping(value="/buscarRepuesto")
    public SmparepRepuestoListResponse buscarRepuesto(@RequestBody BuscarRepuestoParameter parameter) {
    	 logger.info("buscarRepuesto:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "buscarRepuesto", parameter);
			return repuestosCoreBusiness.buscarRepuesto(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmparepRepuestoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmparepRepuestoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Retorna numero total de registros para consulta buscarRepuesto")
    @PostMapping(value="/countBuscarRepuesto")
    public IntegerResponse countBuscarRepuesto(@RequestBody BuscarRepuestoParameter parameter) {
    	 logger.info("countBuscarRepuesto:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countBuscarRepuesto", parameter);
			return repuestosCoreBusiness.countBuscarRepuesto(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IntegerResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IntegerResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Buscar Servicio")
    @PostMapping(value="/buscarServicio")
    public SmparepServicioListResponse buscarServicio(@RequestBody BuscarServicioParameter parameter) {
    	 logger.info("buscarServicio:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "buscarServicio", parameter);
			return repuestosCoreBusiness.buscarServicio(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmparepServicioListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmparepServicioListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Retorna numero total de registros para consulta buscarServicio")
    @PostMapping(value="/countBuscarServicio")
    public IntegerResponse countBuscarServicio(@RequestBody BuscarServicioParameter parameter) {
    	 logger.info("countBuscarServicio:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "countBuscarServicio", parameter);
			return repuestosCoreBusiness.countBuscarServicio(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IntegerResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IntegerResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Obtiene registro de servicio por codigo")
    @PostMapping(value="/getServicioPorCodigo")
    public SmparepServicioResponse getServicioPorCodigo(@RequestBody StringParameter parameter) {
    	 logger.info("getServicioPorCodigo:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "getServicioPorCodigo", parameter);
			return repuestosCoreBusiness.getServicioPorCodigo(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmparepServicioResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmparepServicioResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta las series por marca")
    @PostMapping(value="/buscarSeriesPorMarca")
    public SmparepSerieListResponse buscarSeriesPorMarca(@RequestBody BuscarSeriesPorMarcaParameter parameter) {
    	 logger.info("buscarSeriesPorMarca:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "buscarSeriesPorMarca", parameter);
			return repuestosCoreBusiness.buscarSeriesPorMarca(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmparepSerieListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmparepSerieListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta subsistemas por el sistema")
    @PostMapping(value="/buscarSubsistemaPorSistema")
    public SmparepSubsistemaListResponse buscarSubsistemaPorSistema(@RequestBody BuscarSubsistemaPorSistemaParameter parameter) {
    	 logger.info("buscarSubsistemaPorSistema:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "buscarSubsistemaPorSistema", parameter);
			return repuestosCoreBusiness.buscarSubsistemaPorSistema(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmparepSubsistemaListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmparepSubsistemaListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Obtiene registro de repuesto por codigo")
    @PostMapping(value="/getRepuestoPorCodigo")
    public SmparepRepuestoResponse getRepuestoPorCodigo(@RequestBody StringParameter parameter) {
    	 logger.info("getRepuestoPorCodigo:");
    	
		try {

			validateParameterHeader(parameter, repuestosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "getRepuestoPorCodigo", parameter);
			return repuestosCoreBusiness.getRepuestoPorCodigo(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmparepRepuestoResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmparepRepuestoResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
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
			validateParameterHeader(parameter, repuestosCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "updateSchema", parameter);
			return repuestosCoreBusiness.updateSchema(parameter);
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
    		map.put("enable", repuestosCoreConfig.getCoreEnable());
    	}else if(option.equals("detail")) {
        	map.put("name", repuestosCoreConfig.getCoreName());
        	map.put("version", repuestosCoreConfig.getCoreVersion());
        	map.put("enable", repuestosCoreConfig.getCoreEnable());   		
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
	    		return super.info(repuestosCoreConfig.getCoreName(), repuestosCoreConfig.getCoreVersion()); 
	    	}else   	
	    	if(ManagerGetOptions.ENABLED.name().equals(option)){
	    		return repuestosCoreConfig.getCoreEnable().toString(); 
	    	}else {
	    		return repuestosCoreBusiness.smManagerGet(option); 	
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
        		repuestosCoreConfig.setCoreEnable(true);
        	}else
        		if(ManagerSetOptions.DISABLE.name().equals(parameter.getAction())){
        		repuestosCoreConfig.setCoreEnable(false);
        	}else { 
        		repuestosCoreBusiness.smManagerSet(parameter);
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
			validateParameterHeader(parameter, repuestosCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "loadInitData", parameter);
			repuestosCoreBusiness.loadInitData(parameter);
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
			validateParameterHeader(parameter, repuestosCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(repuestosCoreConfig.getCoreName(), "processTask", parameter);
			repuestosCoreBusiness.processTask(parameter);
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
    	if(Boolean.FALSE.equals(repuestosCoreConfig.getCoreEnable())){
    		 logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
