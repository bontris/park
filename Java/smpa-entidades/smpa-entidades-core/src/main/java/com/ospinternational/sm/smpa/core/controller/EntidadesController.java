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
import com.ospinternational.sm.smpa.core.config.EntidadesCoreConfig;
import com.ospinternational.sm.smpa.core.business.EntidadesCoreBusiness;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoResponse;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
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


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Controlador REST del Microservicio
 * @author OSP International
 *
 */
@RestController
@OpenAPIDefinition(info = @Info(title="smpa-entidades-core", description="Gestión de Entidades y su inventario de vehiculos", version="1.2.0"))
public class EntidadesController extends SmBaseController {
	
	@Autowired
	private EntidadesCoreConfig entidadesCoreConfig;
	
	@Autowired
	private EntidadesCoreBusiness entidadesCoreBusiness;
	
	@Autowired
	private SmCoreSecurityBusiness smCoreSecurityBusiness;


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Entidad")
	@PostMapping(value="/findEntidad")
    public DataResponse<SmpaentEntidadApi> findEntidad(@RequestBody LongParameter parameter) {
    	 logger.info("findEntidad:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "findEntidad", parameter);
			return entidadesCoreBusiness.findEntidad(parameter);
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
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "countEntidad", parameter);
			return entidadesCoreBusiness.countEntidad(parameter);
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
    public DataListResponse<SmpaentEntidadApi> findEntriesEntidad(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesEntidad:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "findEntriesEntidad", parameter);
			return entidadesCoreBusiness.findEntriesEntidad(parameter);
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
    public IdResponse saveEntidad(@RequestBody DataParameter<SmpaentEntidadApi> parameter) {
    	 logger.info("saveEntidad:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "saveEntidad", parameter);
			return entidadesCoreBusiness.saveEntidad(parameter);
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
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "deleteEntidad", parameter);
			return entidadesCoreBusiness.deleteEntidad(parameter);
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
    public IdResponse createEntidad(@RequestBody SmpaentEntidadCreateParameter parameter) {
    	 logger.info("createEntidad:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "createEntidad", parameter);
			return entidadesCoreBusiness.createEntidad(parameter);
		} catch (SmException e) {
						logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
						logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	

	/* **********************************************************************
	 * Metodos Vehiculo
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Vehiculo")
	@PostMapping(value="/findVehiculo")
    public DataResponse<SmpaentVehiculoApi> findVehiculo(@RequestBody LongParameter parameter) {
    	 logger.info("findVehiculo:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "findVehiculo", parameter);
			return entidadesCoreBusiness.findVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Vehiculo")
    @PostMapping(value="/countVehiculo")
    public CountResponse countVehiculo(@RequestBody ListPageParameter parameter) {
    	 logger.info("countVehiculo:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "countVehiculo", parameter);
			return entidadesCoreBusiness.countVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Vehiculo")
    @PostMapping(value="/findEntriesVehiculo")
    public DataListResponse<SmpaentVehiculoApi> findEntriesVehiculo(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesVehiculo:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "findEntriesVehiculo", parameter);
			return entidadesCoreBusiness.findEntriesVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Vehiculo")
    @PostMapping(value="/saveVehiculo")
    public IdResponse saveVehiculo(@RequestBody DataParameter<SmpaentVehiculoApi> parameter) {
    	 logger.info("saveVehiculo:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "saveVehiculo", parameter);
			return entidadesCoreBusiness.saveVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Vehiculo")
    @PostMapping(value="/deleteVehiculo")
    public SmBaseResponse deleteVehiculo(@RequestBody LongParameter parameter) {
    	 logger.info("deleteVehiculo:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "deleteVehiculo", parameter);
			return entidadesCoreBusiness.deleteVehiculo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    @Operation(summary = "Consultar Vehiculo por placa")
    @PostMapping(value="/getVehiculoPorPlaca")
    public SmpaentVehiculoResponse getVehiculoPorPlaca(@RequestBody StringParameter parameter) {
    	 logger.info("getVehiculoPorPlaca:");
    	
		try {

			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "getVehiculoPorPlaca", parameter);
			return entidadesCoreBusiness.getVehiculoPorPlaca(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmpaentVehiculoResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmpaentVehiculoResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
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
			validateParameterHeader(parameter, entidadesCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "updateSchema", parameter);
			return entidadesCoreBusiness.updateSchema(parameter);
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
    		map.put("enable", entidadesCoreConfig.getCoreEnable());
    	}else if(option.equals("detail")) {
        	map.put("name", entidadesCoreConfig.getCoreName());
        	map.put("version", entidadesCoreConfig.getCoreVersion());
        	map.put("enable", entidadesCoreConfig.getCoreEnable());   		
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
	    		return super.info(entidadesCoreConfig.getCoreName(), entidadesCoreConfig.getCoreVersion()); 
	    	}else   	
	    	if(ManagerGetOptions.ENABLED.name().equals(option)){
	    		return entidadesCoreConfig.getCoreEnable().toString(); 
	    	}else {
	    		return entidadesCoreBusiness.smManagerGet(option); 	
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
        		entidadesCoreConfig.setCoreEnable(true);
        	}else
        		if(ManagerSetOptions.DISABLE.name().equals(parameter.getAction())){
        		entidadesCoreConfig.setCoreEnable(false);
        	}else { 
        		entidadesCoreBusiness.smManagerSet(parameter);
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
			validateParameterHeader(parameter, entidadesCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "loadInitData", parameter);
			entidadesCoreBusiness.loadInitData(parameter);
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
			validateParameterHeader(parameter, entidadesCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "processTask", parameter);
			entidadesCoreBusiness.processTask(parameter);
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
    	if(Boolean.FALSE.equals(entidadesCoreConfig.getCoreEnable())){
    		 logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
