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
import com.ospinternational.sm.smpa.core.config.ParametrosCoreConfig;
import com.ospinternational.sm.smpa.core.business.ParametrosCoreBusiness;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.parametros.CalcularAnsParameter;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparFestivosApi;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.api.util.ResponseValues;
import com.ospinternational.sm.api.response.manager.SmDataSetResponse;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.LocalDateTimeResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.response.DataListResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.parameter.manager.SmDataSetParameter;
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
@OpenAPIDefinition(info = @Info(title="smpa-parametros-core", description="Gestión de parametros globales del sistema", version="1.1.0"))
public class ParametrosController extends SmBaseController {
	
	@Autowired
	private ParametrosCoreConfig parametrosCoreConfig;
	
	@Autowired
	private ParametrosCoreBusiness parametrosCoreBusiness;
	
	@Autowired
	private SmCoreSecurityBusiness smCoreSecurityBusiness;


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Parametro
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Parametro")
	@PostMapping(value="/findParametro")
    public DataResponse<SmpaparParametroApi> findParametro(@RequestBody LongParameter parameter) {
    	 logger.info("findParametro:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "findParametro", parameter);
			return parametrosCoreBusiness.findParametro(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Parametro")
    @PostMapping(value="/countParametro")
    public CountResponse countParametro(@RequestBody ListPageParameter parameter) {
    	 logger.info("countParametro:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "countParametro", parameter);
			return parametrosCoreBusiness.countParametro(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Parametro")
    @PostMapping(value="/findEntriesParametro")
    public DataListResponse<SmpaparParametroApi> findEntriesParametro(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesParametro:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "findEntriesParametro", parameter);
			return parametrosCoreBusiness.findEntriesParametro(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Parametro")
    @PostMapping(value="/saveParametro")
    public IdResponse saveParametro(@RequestBody DataParameter<SmpaparParametroApi> parameter) {
    	 logger.info("saveParametro:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "saveParametro", parameter);
			return parametrosCoreBusiness.saveParametro(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Parametro")
    @PostMapping(value="/deleteParametro")
    public SmBaseResponse deleteParametro(@RequestBody LongParameter parameter) {
    	 logger.info("deleteParametro:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "deleteParametro", parameter);
			return parametrosCoreBusiness.deleteParametro(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Parametro
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @Operation(summary = "Crea registro Parametro")
    @PostMapping(value="/createParametro")
    public IdResponse createParametro(@RequestBody SmpaparParametroCreateParameter parameter) {
    	 logger.info("createParametro:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "createParametro", parameter);
			return parametrosCoreBusiness.createParametro(parameter);
		} catch (SmException e) {
						logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
						logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	

	/* **********************************************************************
	 * Metodos Festivos
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Festivos")
	@PostMapping(value="/findFestivos")
    public DataResponse<SmpaparFestivosApi> findFestivos(@RequestBody LongParameter parameter) {
    	 logger.info("findFestivos:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "findFestivos", parameter);
			return parametrosCoreBusiness.findFestivos(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Festivos")
    @PostMapping(value="/countFestivos")
    public CountResponse countFestivos(@RequestBody ListPageParameter parameter) {
    	 logger.info("countFestivos:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "countFestivos", parameter);
			return parametrosCoreBusiness.countFestivos(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Festivos")
    @PostMapping(value="/findEntriesFestivos")
    public DataListResponse<SmpaparFestivosApi> findEntriesFestivos(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesFestivos:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "findEntriesFestivos", parameter);
			return parametrosCoreBusiness.findEntriesFestivos(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Festivos")
    @PostMapping(value="/saveFestivos")
    public IdResponse saveFestivos(@RequestBody DataParameter<SmpaparFestivosApi> parameter) {
    	 logger.info("saveFestivos:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "saveFestivos", parameter);
			return parametrosCoreBusiness.saveFestivos(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Festivos")
    @PostMapping(value="/deleteFestivos")
    public SmBaseResponse deleteFestivos(@RequestBody LongParameter parameter) {
    	 logger.info("deleteFestivos:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "deleteFestivos", parameter);
			return parametrosCoreBusiness.deleteFestivos(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    @Operation(summary = "Obtiene valor  parametro por codigo")
    @PostMapping(value="/getValorParametroByCodigo")
    public StringResponse getValorParametroByCodigo(@RequestBody StringParameter parameter) {
    	 logger.info("getValorParametroByCodigo:");
    	
		try {

			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "getValorParametroByCodigo", parameter);
			return parametrosCoreBusiness.getValorParametroByCodigo(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new StringResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new StringResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Calcula ANS teniendo en cuenta los festivos")
    @PostMapping(value="/calcularAns")
    public LocalDateTimeResponse calcularAns(@RequestBody CalcularAnsParameter parameter) {
    	 logger.info("calcularAns:");
    	
		try {

			validateParameterHeader(parameter, parametrosCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "calcularAns", parameter);
			return parametrosCoreBusiness.calcularAns(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new LocalDateTimeResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new LocalDateTimeResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
 
    /**
     * Recibe un set de datos. Usado para cargas masivas
     * @param parameter
     * @return
     */ 
    @Operation(summary = "Recibe un set de datos. Usado para cargas masivas")
    @PostMapping(value="/saveEtlData")
    public SmDataSetResponse saveEtlData(@RequestBody SmDataSetParameter parameter) {
    	 logger.info("saveEtlData:");
    	
		try {
			validateParameterHeader(parameter, parametrosCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "saveEtlData", parameter);
			return parametrosCoreBusiness.saveEtlData(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmDataSetResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmDataSetResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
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
			validateParameterHeader(parameter, parametrosCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "updateSchema", parameter);
			return parametrosCoreBusiness.updateSchema(parameter);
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
    		map.put("enable", parametrosCoreConfig.getCoreEnable());
    	}else if(option.equals("detail")) {
        	map.put("name", parametrosCoreConfig.getCoreName());
        	map.put("version", parametrosCoreConfig.getCoreVersion());
        	map.put("enable", parametrosCoreConfig.getCoreEnable());   		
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
	    		return super.info(parametrosCoreConfig.getCoreName(), parametrosCoreConfig.getCoreVersion()); 
	    	}else   	
	    	if(ManagerGetOptions.ENABLED.name().equals(option)){
	    		return parametrosCoreConfig.getCoreEnable().toString(); 
	    	}else {
	    		return parametrosCoreBusiness.smManagerGet(option); 	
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
        		parametrosCoreConfig.setCoreEnable(true);
        	}else
        		if(ManagerSetOptions.DISABLE.name().equals(parameter.getAction())){
        		parametrosCoreConfig.setCoreEnable(false);
        	}else { 
        		parametrosCoreBusiness.smManagerSet(parameter);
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
			validateParameterHeader(parameter, parametrosCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "loadInitData", parameter);
			parametrosCoreBusiness.loadInitData(parameter);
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
			validateParameterHeader(parameter, parametrosCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(parametrosCoreConfig.getCoreName(), "processTask", parameter);
			parametrosCoreBusiness.processTask(parameter);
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
    	if(Boolean.FALSE.equals(parametrosCoreConfig.getCoreEnable())){
    		 logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
