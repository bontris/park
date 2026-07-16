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
import com.ospinternational.sm.smpa.core.config.OtCoreConfig;
import com.ospinternational.sm.smpa.core.business.OtCoreBusiness;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTipoMantenimientoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotContratoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotContratoSlaListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.SaveSlaListParameter;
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
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.api.util.ResponseValues;
import com.ospinternational.sm.api.response.ValidationFieldResponse;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.api.response.SmDashboardDataResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.response.DataListResponse;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.response.ComboItemListResponse;
import com.ospinternational.sm.api.parameter.manager.ManagerParameter;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.enums.manager.ManagerSetOptions;
import com.ospinternational.sm.api.enums.manager.ManagerGetOptions;
import com.ospinternational.sm.api.data.ValidationField;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.smpa.api.client.ot.OtClient;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Controlador REST del Microservicio
 * @author OSP International
 *
 */
@RestController
@OpenAPIDefinition(info = @Info(title="smpa-ot-core", description="Gestion de Ordenes de Trabajo de Talleres", version="1.2.0"))
public class OtController extends SmBaseController {
	
	@Autowired
	private OtCoreConfig otCoreConfig;
	
	@Autowired
	private OtCoreBusiness otCoreBusiness;
	
	@Autowired
	private SmCoreSecurityBusiness smCoreSecurityBusiness;


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	@Autowired
	private OtClient otClient;

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos OrdenTrabajo
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro OrdenTrabajo")
	@PostMapping(value="/findOrdenTrabajo")
    public DataResponse<SmpaotOrdenTrabajoApi> findOrdenTrabajo(@RequestBody LongParameter parameter) {
    	 logger.info("findOrdenTrabajo:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findOrdenTrabajo", parameter);
			return otCoreBusiness.findOrdenTrabajo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de OrdenTrabajo")
    @PostMapping(value="/countOrdenTrabajo")
    public CountResponse countOrdenTrabajo(@RequestBody ListPageParameter parameter) {
    	 logger.info("countOrdenTrabajo:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countOrdenTrabajo", parameter);
			return otCoreBusiness.countOrdenTrabajo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros OrdenTrabajo")
    @PostMapping(value="/findEntriesOrdenTrabajo")
    public DataListResponse<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesOrdenTrabajo:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesOrdenTrabajo", parameter);
			return otCoreBusiness.findEntriesOrdenTrabajo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @PostMapping(value="/validateFieldOrdenTrabajo")
    public ValidationFieldResponse validateFieldOrdenTrabajo(@RequestBody ValidateFieldParameter parameter) {
    	 logger.info("validateFieldOrdenTrabajo:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "validateFieldOrdenTrabajo", parameter);
			return otCoreBusiness.validateFieldOrdenTrabajo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new ValidationFieldResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new ValidationFieldResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }          
    

	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Entidad")
	@PostMapping(value="/findEntidad")
    public DataResponse<SmpaotEntidadApi> findEntidad(@RequestBody LongParameter parameter) {
    	 logger.info("findEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntidad", parameter);
			return otCoreBusiness.findEntidad(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Entidad")
    @PostMapping(value="/countEntidad")
    public CountResponse countEntidad(@RequestBody ListPageParameter parameter) {
    	 logger.info("countEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countEntidad", parameter);
			return otCoreBusiness.countEntidad(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Entidad")
    @PostMapping(value="/findEntriesEntidad")
    public DataListResponse<SmpaotEntidadApi> findEntriesEntidad(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesEntidad", parameter);
			return otCoreBusiness.findEntriesEntidad(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Entidad")
    @PostMapping(value="/saveEntidad")
    public IdResponse saveEntidad(@RequestBody DataParameter<SmpaotEntidadApi> parameter) {
    	 logger.info("saveEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "saveEntidad", parameter);
			return otCoreBusiness.saveEntidad(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Entidad")
    @PostMapping(value="/deleteEntidad")
    public SmBaseResponse deleteEntidad(@RequestBody LongParameter parameter) {
    	 logger.info("deleteEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deleteEntidad", parameter);
			return otCoreBusiness.deleteEntidad(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Entidad
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @Operation(summary = "Crea registro Entidad")
    @PostMapping(value="/createEntidad")
    public IdResponse createEntidad(@RequestBody SmpaotEntidadCreateParameter parameter) {
    	 logger.info("createEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "createEntidad", parameter);
			return otCoreBusiness.createEntidad(parameter);
		} catch (SmException e) {
						logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
						logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    
    @Operation(summary = "Retorna todos los registros de Entidad")
    @PostMapping(value="/findAllEntidad")
    public SmpaotEntidadListResponse findAllEntidadList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllEntidad:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findAllEntidad", parameter);
			return otCoreBusiness.findAllEntidad(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpaotEntidadListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpaotEntidadListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Taller
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Taller")
	@PostMapping(value="/findTaller")
    public DataResponse<SmpaotTallerApi> findTaller(@RequestBody LongParameter parameter) {
    	 logger.info("findTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findTaller", parameter);
			return otCoreBusiness.findTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Taller")
    @PostMapping(value="/countTaller")
    public CountResponse countTaller(@RequestBody ListPageParameter parameter) {
    	 logger.info("countTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countTaller", parameter);
			return otCoreBusiness.countTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Taller")
    @PostMapping(value="/findEntriesTaller")
    public DataListResponse<SmpaotTallerApi> findEntriesTaller(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesTaller", parameter);
			return otCoreBusiness.findEntriesTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Taller")
    @PostMapping(value="/saveTaller")
    public IdResponse saveTaller(@RequestBody DataParameter<SmpaotTallerApi> parameter) {
    	 logger.info("saveTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "saveTaller", parameter);
			return otCoreBusiness.saveTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Taller")
    @PostMapping(value="/deleteTaller")
    public SmBaseResponse deleteTaller(@RequestBody LongParameter parameter) {
    	 logger.info("deleteTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deleteTaller", parameter);
			return otCoreBusiness.deleteTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Taller
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @Operation(summary = "Crea registro Taller")
    @PostMapping(value="/createTaller")
    public IdResponse createTaller(@RequestBody SmpaotTallerCreateParameter parameter) {
    	 logger.info("createTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "createTaller", parameter);
			return otCoreBusiness.createTaller(parameter);
		} catch (SmException e) {
						logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
						logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    
    @Operation(summary = "Retorna todos los registros de Taller")
    @PostMapping(value="/findAllTaller")
    public SmpaotTallerListResponse findAllTallerList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllTaller:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findAllTaller", parameter);
			return otCoreBusiness.findAllTaller(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpaotTallerListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpaotTallerListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos TipoMantenimiento
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro TipoMantenimiento")
	@PostMapping(value="/findTipoMantenimiento")
    public DataResponse<SmpaotTipoMantenimientoApi> findTipoMantenimiento(@RequestBody LongParameter parameter) {
    	 logger.info("findTipoMantenimiento:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findTipoMantenimiento", parameter);
			return otCoreBusiness.findTipoMantenimiento(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de TipoMantenimiento")
    @PostMapping(value="/countTipoMantenimiento")
    public CountResponse countTipoMantenimiento(@RequestBody ListPageParameter parameter) {
    	 logger.info("countTipoMantenimiento:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countTipoMantenimiento", parameter);
			return otCoreBusiness.countTipoMantenimiento(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros TipoMantenimiento")
    @PostMapping(value="/findEntriesTipoMantenimiento")
    public DataListResponse<SmpaotTipoMantenimientoApi> findEntriesTipoMantenimiento(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesTipoMantenimiento:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesTipoMantenimiento", parameter);
			return otCoreBusiness.findEntriesTipoMantenimiento(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro TipoMantenimiento")
    @PostMapping(value="/saveTipoMantenimiento")
    public IdResponse saveTipoMantenimiento(@RequestBody DataParameter<SmpaotTipoMantenimientoApi> parameter) {
    	 logger.info("saveTipoMantenimiento:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "saveTipoMantenimiento", parameter);
			return otCoreBusiness.saveTipoMantenimiento(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro TipoMantenimiento")
    @PostMapping(value="/deleteTipoMantenimiento")
    public SmBaseResponse deleteTipoMantenimiento(@RequestBody LongParameter parameter) {
    	 logger.info("deleteTipoMantenimiento:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deleteTipoMantenimiento", parameter);
			return otCoreBusiness.deleteTipoMantenimiento(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @Operation(summary = "Retorna todos los registros de TipoMantenimiento")
    @PostMapping(value="/findAllTipoMantenimiento")
    public SmpaotTipoMantenimientoListResponse findAllTipoMantenimientoList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllTipoMantenimiento:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findAllTipoMantenimiento", parameter);
			return otCoreBusiness.findAllTipoMantenimiento(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpaotTipoMantenimientoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpaotTipoMantenimientoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro TrazabilidadOt")
	@PostMapping(value="/findTrazabilidadOt")
    public DataResponse<SmpaotTrazabilidadOtApi> findTrazabilidadOt(@RequestBody LongParameter parameter) {
    	 logger.info("findTrazabilidadOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findTrazabilidadOt", parameter);
			return otCoreBusiness.findTrazabilidadOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de TrazabilidadOt")
    @PostMapping(value="/countTrazabilidadOt")
    public CountResponse countTrazabilidadOt(@RequestBody ListPageParameter parameter) {
    	 logger.info("countTrazabilidadOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countTrazabilidadOt", parameter);
			return otCoreBusiness.countTrazabilidadOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros TrazabilidadOt")
    @PostMapping(value="/findEntriesTrazabilidadOt")
    public DataListResponse<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesTrazabilidadOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesTrazabilidadOt", parameter);
			return otCoreBusiness.findEntriesTrazabilidadOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos FormularioIngreso
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro FormularioIngreso")
	@PostMapping(value="/findFormularioIngreso")
    public DataResponse<SmpaotFormularioIngresoApi> findFormularioIngreso(@RequestBody LongParameter parameter) {
    	 logger.info("findFormularioIngreso:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findFormularioIngreso", parameter);
			return otCoreBusiness.findFormularioIngreso(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de FormularioIngreso")
    @PostMapping(value="/countFormularioIngreso")
    public CountResponse countFormularioIngreso(@RequestBody ListPageParameter parameter) {
    	 logger.info("countFormularioIngreso:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countFormularioIngreso", parameter);
			return otCoreBusiness.countFormularioIngreso(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros FormularioIngreso")
    @PostMapping(value="/findEntriesFormularioIngreso")
    public DataListResponse<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesFormularioIngreso:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesFormularioIngreso", parameter);
			return otCoreBusiness.findEntriesFormularioIngreso(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro FormularioIngreso")
    @PostMapping(value="/saveFormularioIngreso")
    public IdResponse saveFormularioIngreso(@RequestBody DataParameter<SmpaotFormularioIngresoApi> parameter) {
    	 logger.info("saveFormularioIngreso:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "saveFormularioIngreso", parameter);
			return otCoreBusiness.saveFormularioIngreso(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	/* **********************************************************************
	 * Metodos FormularioSalida
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro FormularioSalida")
	@PostMapping(value="/findFormularioSalida")
    public DataResponse<SmpaotFormularioSalidaApi> findFormularioSalida(@RequestBody LongParameter parameter) {
    	 logger.info("findFormularioSalida:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findFormularioSalida", parameter);
			return otCoreBusiness.findFormularioSalida(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de FormularioSalida")
    @PostMapping(value="/countFormularioSalida")
    public CountResponse countFormularioSalida(@RequestBody ListPageParameter parameter) {
    	 logger.info("countFormularioSalida:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countFormularioSalida", parameter);
			return otCoreBusiness.countFormularioSalida(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros FormularioSalida")
    @PostMapping(value="/findEntriesFormularioSalida")
    public DataListResponse<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesFormularioSalida:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesFormularioSalida", parameter);
			return otCoreBusiness.findEntriesFormularioSalida(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro FormularioSalida")
    @PostMapping(value="/saveFormularioSalida")
    public IdResponse saveFormularioSalida(@RequestBody DataParameter<SmpaotFormularioSalidaApi> parameter) {
    	 logger.info("saveFormularioSalida:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "saveFormularioSalida", parameter);
			return otCoreBusiness.saveFormularioSalida(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	/* **********************************************************************
	 * Metodos RepuestosOt
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro RepuestosOt")
	@PostMapping(value="/findRepuestosOt")
    public DataResponse<SmpaotRepuestosOtApi> findRepuestosOt(@RequestBody LongParameter parameter) {
    	 logger.info("findRepuestosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findRepuestosOt", parameter);
			return otCoreBusiness.findRepuestosOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de RepuestosOt")
    @PostMapping(value="/countRepuestosOt")
    public CountResponse countRepuestosOt(@RequestBody ListPageParameter parameter) {
    	 logger.info("countRepuestosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countRepuestosOt", parameter);
			return otCoreBusiness.countRepuestosOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros RepuestosOt")
    @PostMapping(value="/findEntriesRepuestosOt")
    public DataListResponse<SmpaotRepuestosOtApi> findEntriesRepuestosOt(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesRepuestosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesRepuestosOt", parameter);
			return otCoreBusiness.findEntriesRepuestosOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro RepuestosOt")
    @PostMapping(value="/saveRepuestosOt")
    public IdResponse saveRepuestosOt(@RequestBody DataParameter<SmpaotRepuestosOtApi> parameter) {
    	 logger.info("saveRepuestosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "saveRepuestosOt", parameter);
			return otCoreBusiness.saveRepuestosOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro RepuestosOt")
    @PostMapping(value="/deleteRepuestosOt")
    public SmBaseResponse deleteRepuestosOt(@RequestBody LongParameter parameter) {
    	 logger.info("deleteRepuestosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deleteRepuestosOt", parameter);
			return otCoreBusiness.deleteRepuestosOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos ServiciosOt
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro ServiciosOt")
	@PostMapping(value="/findServiciosOt")
    public DataResponse<SmpaotServiciosOtApi> findServiciosOt(@RequestBody LongParameter parameter) {
    	 logger.info("findServiciosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findServiciosOt", parameter);
			return otCoreBusiness.findServiciosOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de ServiciosOt")
    @PostMapping(value="/countServiciosOt")
    public CountResponse countServiciosOt(@RequestBody ListPageParameter parameter) {
    	 logger.info("countServiciosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countServiciosOt", parameter);
			return otCoreBusiness.countServiciosOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros ServiciosOt")
    @PostMapping(value="/findEntriesServiciosOt")
    public DataListResponse<SmpaotServiciosOtApi> findEntriesServiciosOt(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesServiciosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesServiciosOt", parameter);
			return otCoreBusiness.findEntriesServiciosOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro ServiciosOt")
    @PostMapping(value="/saveServiciosOt")
    public IdResponse saveServiciosOt(@RequestBody DataParameter<SmpaotServiciosOtApi> parameter) {
    	 logger.info("saveServiciosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "saveServiciosOt", parameter);
			return otCoreBusiness.saveServiciosOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro ServiciosOt")
    @PostMapping(value="/deleteServiciosOt")
    public SmBaseResponse deleteServiciosOt(@RequestBody LongParameter parameter) {
    	 logger.info("deleteServiciosOt:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deleteServiciosOt", parameter);
			return otCoreBusiness.deleteServiciosOt(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

	/* **********************************************************************
	 * Metodos Contrato
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Contrato")
	@PostMapping(value="/findContrato")
    public DataResponse<SmpaotContratoApi> findContrato(@RequestBody LongParameter parameter) {
    	 logger.info("findContrato:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findContrato", parameter);
			return otCoreBusiness.findContrato(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Contrato")
    @PostMapping(value="/countContrato")
    public CountResponse countContrato(@RequestBody ListPageParameter parameter) {
    	 logger.info("countContrato:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countContrato", parameter);
			return otCoreBusiness.countContrato(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Contrato")
    @PostMapping(value="/findEntriesContrato")
    public DataListResponse<SmpaotContratoApi> findEntriesContrato(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesContrato:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesContrato", parameter);
			return otCoreBusiness.findEntriesContrato(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Contrato")
    @PostMapping(value="/saveContrato")
    public IdResponse saveContrato(@RequestBody DataParameter<SmpaotContratoApi> parameter) {
    	 logger.info("saveContrato:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "saveContrato", parameter);
			return otCoreBusiness.saveContrato(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Contrato")
    @PostMapping(value="/deleteContrato")
    public SmBaseResponse deleteContrato(@RequestBody LongParameter parameter) {
    	 logger.info("deleteContrato:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deleteContrato", parameter);
			return otCoreBusiness.deleteContrato(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    @Operation(summary = "Retorna todos los registros de Contrato")
    @PostMapping(value="/findAllContrato")
    public SmpaotContratoListResponse findAllContratoList(@RequestBody SmBaseParameter parameter) {
    	 logger.info("findAllContrato:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findAllContrato", parameter);
			return otCoreBusiness.findAllContrato(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpaotContratoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpaotContratoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Presupuesto")
	@PostMapping(value="/findPresupuesto")
    public DataResponse<SmpaotPresupuestoApi> findPresupuesto(@RequestBody LongParameter parameter) {
    	 logger.info("findPresupuesto:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findPresupuesto", parameter);
			return otCoreBusiness.findPresupuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Presupuesto")
    @PostMapping(value="/countPresupuesto")
    public CountResponse countPresupuesto(@RequestBody ListPageParameter parameter) {
    	 logger.info("countPresupuesto:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "countPresupuesto", parameter);
			return otCoreBusiness.countPresupuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Presupuesto")
    @PostMapping(value="/findEntriesPresupuesto")
    public DataListResponse<SmpaotPresupuestoApi> findEntriesPresupuesto(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesPresupuesto:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findEntriesPresupuesto", parameter);
			return otCoreBusiness.findEntriesPresupuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Presupuesto")
    @PostMapping(value="/savePresupuesto")
    public IdResponse savePresupuesto(@RequestBody DataParameter<SmpaotPresupuestoApi> parameter) {
    	 logger.info("savePresupuesto:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "savePresupuesto", parameter);
			return otCoreBusiness.savePresupuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Presupuesto")
    @PostMapping(value="/deletePresupuesto")
    public SmBaseResponse deletePresupuesto(@RequestBody LongParameter parameter) {
    	 logger.info("deletePresupuesto:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "deletePresupuesto", parameter);
			return otCoreBusiness.deletePresupuesto(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    @Operation(summary = "Crear Orden de Trabajo")
    @PostMapping(value="/crearOT")
    public CreateItemDataResponse crearOT(@RequestBody CrearOtParameter parameter) {
    	 logger.info("crearOT:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "crearOT", parameter);
			return otCoreBusiness.crearOT(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Editar descripción de la OT")
    @PostMapping(value="/editarOt")
    public SmBaseResponse editarOt(@RequestBody EditarOtParameter parameter) {
    	 logger.info("editarOt:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "editarOt", parameter);
			return otCoreBusiness.editarOt(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Actualizar Orden de Trabajo")
    @PostMapping(value="/actualizarOT")
    public CreateItemDataResponse actualizarOT(@RequestBody ActualizarOtParameter parameter) {
    	 logger.info("actualizarOT:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "actualizarOT", parameter);
			return otCoreBusiness.actualizarOT(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Crea Formulario Ingreso Vehiculo")
    @PostMapping(value="/crearIngreso")
    public CreateItemDataResponse crearIngreso(@RequestBody CrearIngresoParameter parameter) {
    	 logger.info("crearIngreso:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "crearIngreso", parameter);
			return otCoreBusiness.crearIngreso(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Agrega respuesto a una OT")
    @PostMapping(value="/agregarRepuesto")
    public CreateItemDataResponse agregarRepuesto(@RequestBody AgregarRepuestoParameter parameter) {
    	 logger.info("agregarRepuesto:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "agregarRepuesto", parameter);
			return otCoreBusiness.agregarRepuesto(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Agregar Servicio")
    @PostMapping(value="/agregarServicio")
    public CreateItemDataResponse agregarServicio(@RequestBody AgregarServicioParameter parameter) {
    	 logger.info("agregarServicio:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "agregarServicio", parameter);
			return otCoreBusiness.agregarServicio(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Crea formulario de salida")
    @PostMapping(value="/crearSalida")
    public CreateItemDataResponse crearSalida(@RequestBody CrearSalidaParameter parameter) {
    	 logger.info("crearSalida:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "crearSalida", parameter);
			return otCoreBusiness.crearSalida(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta registros trazabilidad de una OT")
    @PostMapping(value="/getTrazabilidadOt")
    public SmpaotTrazabilidadOtListResponse getTrazabilidadOt(@RequestBody GetTrazabilidadOtParameter parameter) {
    	 logger.info("getTrazabilidadOt:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "getTrazabilidadOt", parameter);
			return otCoreBusiness.getTrazabilidadOt(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpaotTrazabilidadOtListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpaotTrazabilidadOtListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta lista repuestos de la  OT")
    @PostMapping(value="/getRepuestosOT")
    public SmpaotRepuestosOtListResponse getRepuestosOT(@RequestBody GetRepuestosOtParameter parameter) {
    	 logger.info("getRepuestosOT:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "getRepuestosOT", parameter);
			return otCoreBusiness.getRepuestosOT(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpaotRepuestosOtListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpaotRepuestosOtListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta lista servicios de la  OT")
    @PostMapping(value="/getServiciosOT")
    public SmpaotServiciosOtListResponse getServiciosOT(@RequestBody GetServiciosOtParameter parameter) {
    	 logger.info("getServiciosOT:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "getServiciosOT", parameter);
			return otCoreBusiness.getServiciosOT(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpaotServiciosOtListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpaotServiciosOtListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta posibles estados de una OT")
    @PostMapping(value="/getNuevosEstadoValidos")
    public ComboItemListResponse getNuevosEstadoValidos(@RequestBody LongParameter parameter) {
    	 logger.info("getNuevosEstadoValidos:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "getNuevosEstadoValidos", parameter);
			return otCoreBusiness.getNuevosEstadoValidos(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new ComboItemListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new ComboItemListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta datos para diferentes partes del tablero de control")
    @PostMapping(value="/getDataTableroControl")
    public SmDashboardDataResponse getDataTableroControl(@RequestBody GetDataTableroControlParameter parameter) {
    	 logger.info("getDataTableroControl:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "getDataTableroControl", parameter);
			return otCoreBusiness.getDataTableroControl(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmDashboardDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmDashboardDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Carga masivamente facturas a partir de un archivo CSV")
    @PostMapping(value="/cargaMasivaFacturas")
    public StringResponse cargaMasivaFacturas(@RequestBody CargaMasivaFacturasParameter parameter) {
    	 logger.info("cargaMasivaFacturas:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "cargaMasivaFacturas", parameter);
			return otCoreBusiness.cargaMasivaFacturas(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new StringResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new StringResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "actualiza los datos de vehiculo en las OT abiertas")
    @PostMapping(value="/actualizarDatosVehiculo")
    public SmBaseResponse actualizarDatosVehiculo(@RequestBody ActualizarDatosVehiculoParameter parameter) {
    	 logger.info("actualizarDatosVehiculo:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "actualizarDatosVehiculo", parameter);
			return otCoreBusiness.actualizarDatosVehiculo(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Consulta contratos activos")
    @PostMapping(value="/consultarContratos")
    public SmpaotContratoListResponse consultarContratos(@RequestBody ConsultarContratosParameter parameter) {
    	 logger.info("consultarContratos:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "consultarContratos", parameter);
			return otCoreBusiness.consultarContratos(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpaotContratoListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpaotContratoListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Actualiza los valores de presupuestos")
    @PostMapping(value="/actualizaPresupuesto")
    public SmBaseResponse actualizaPresupuesto(@RequestBody ActualizarPresupuestoParameter parameter) {
    	 logger.info("actualizaPresupuesto:");
    	
		try {

			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "actualizaPresupuesto", parameter);
			otCoreBusiness.actualizaPresupuesto(parameter);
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
     * Crea y actualiza un esquema en base de datos por demanda.
     * @param parameter
     * @return
     */
	@Operation(summary = "Crea y actualiza un esquema en base de datos por demanda.")     
    @PostMapping(value="/updateSchema")  
    public SmBaseResponse updateSchema(@RequestBody StringParameter parameter) {
    	 logger.info("updateSchema:");
    	
		try {
			validateParameterHeader(parameter, otCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "updateSchema", parameter);
			return otCoreBusiness.updateSchema(parameter);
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
    		map.put("enable", otCoreConfig.getCoreEnable());
    	}else if(option.equals("detail")) {
        	map.put("name", otCoreConfig.getCoreName());
        	map.put("version", otCoreConfig.getCoreVersion());
        	map.put("enable", otCoreConfig.getCoreEnable());   		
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
	    		return super.info(otCoreConfig.getCoreName(), otCoreConfig.getCoreVersion()); 
	    	}else   	
	    	if(ManagerGetOptions.ENABLED.name().equals(option)){
	    		return otCoreConfig.getCoreEnable().toString(); 
	    	}else {
	    		return otCoreBusiness.smManagerGet(option); 	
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
        		otCoreConfig.setCoreEnable(true);
        	}else
        		if(ManagerSetOptions.DISABLE.name().equals(parameter.getAction())){
        		otCoreConfig.setCoreEnable(false);
        	}else { 
        		otCoreBusiness.smManagerSet(parameter);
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
			validateParameterHeader(parameter, otCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "loadInitData", parameter);
			otCoreBusiness.loadInitData(parameter);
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
			validateParameterHeader(parameter, otCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "processTask", parameter);
			otCoreBusiness.processTask(parameter);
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
    	if(Boolean.FALSE.equals(otCoreConfig.getCoreEnable())){
    		 logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***

	/* **********************************************************************
	 * Metodos ContratoSla
	 * ******************************************************************* */

	@Operation(summary = "Lista los SLAs de un contrato. parameter.data = contratoId")
	@PostMapping(value="/findSlaByContrato")
	public SmpaotContratoSlaListResponse findSlaByContrato(@RequestBody LongParameter parameter) {
		logger.info("findSlaByContrato:");
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "findSlaByContrato", parameter);
			return otCoreBusiness.findSlaByContrato(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpaotContratoSlaListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpaotContratoSlaListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
	}

	@Operation(summary = "Guarda (upsert) la lista de SLAs de un contrato")
	@PostMapping(value="/saveSlaList")
	public SmBaseResponse saveSlaList(@RequestBody SaveSlaListParameter parameter) {
		logger.info("saveSlaList:");
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "saveSlaList", parameter);
			return otCoreBusiness.saveSlaList(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
	}

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
