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
import com.ospinternational.sm.smpa.core.business.EntidadesCoreBusiness;
import com.ospinternational.sm.smpa.api.util.entidades.EntidadesModelApiUtil;
import com.ospinternational.sm.smpa.core.config.EntidadesCoreConfig;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.smpa.api.defaults.enums.entidades.FilterEntidadesApi;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionBooleanEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEnumTypeEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionNumberEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionWithoutValues;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentEntidadResponse;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentEntidadListResponse;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoListResponse;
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
	@RequestMapping("/findEntidad")
    public DataResponse<SmpaentEntidadApi> findEntidad(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findEntidad:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "findEntidad", parameter);
			return entidadesCoreBusiness.findEntidad(parameter);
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
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "countEntidad", parameter);
			return entidadesCoreBusiness.countEntidad(parameter);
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
    public DataListResponse<SmpaentEntidadApi> findEntriesEntidad(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesEntidad:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "findEntriesEntidad", parameter);
			return entidadesCoreBusiness.findEntriesEntidad(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveEntidad")
    public IdResponse saveEntidad(@RequestBody DataParameter<SmpaentEntidadApi> parameter) {
    	if(isInfo) logger.info("saveEntidad:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "create", parameter);
			return entidadesCoreBusiness.saveEntidad(parameter);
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
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "deleteEntidad", parameter);
			return entidadesCoreBusiness.deleteEntidad(parameter);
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
    public IdResponse createEntidad(@RequestBody SmpaentEntidadCreateParameter parameter) {
    	if(isInfo) logger.info("createEntidad:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "createEntidad", parameter);
			return entidadesCoreBusiness.createEntidad(parameter);
		} catch (SmException e) {
			logger.warn("SmException: " + parameter + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception: " + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	

	/* **********************************************************************
	 * Metodos Vehiculo
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping("/findVehiculo")
    public DataResponse<SmpaentVehiculoApi> findVehiculo(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findVehiculo:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "findVehiculo", parameter);
			return entidadesCoreBusiness.findVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countVehiculo")
    public CountResponse countVehiculo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countVehiculo:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "countVehiculo", parameter);
			return entidadesCoreBusiness.countVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesVehiculo")
    public DataListResponse<SmpaentVehiculoApi> findEntriesVehiculo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesVehiculo:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "findEntriesVehiculo", parameter);
			return entidadesCoreBusiness.findEntriesVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveVehiculo")
    public IdResponse saveVehiculo(@RequestBody DataParameter<SmpaentVehiculoApi> parameter) {
    	if(isInfo) logger.info("saveVehiculo:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "create", parameter);
			return entidadesCoreBusiness.saveVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteVehiculo")
    public SmBaseResponse deleteVehiculo(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteVehiculo:");
    	
		try {
			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "deleteVehiculo", parameter);
			return entidadesCoreBusiness.deleteVehiculo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    @RequestMapping("/getVehiculoPorPlaca")
    public SmpaentVehiculoResponse getVehiculoPorPlaca(@RequestBody StringParameter parameter) {
    	if(isInfo) logger.info("getVehiculoPorPlaca:");
    	
		try {

			validateParameterHeader(parameter, entidadesCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "getVehiculoPorPlaca", parameter);
			return entidadesCoreBusiness.getVehiculoPorPlaca(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmpaentVehiculoResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmpaentVehiculoResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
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
			@RequestParam(required=false) String tipoCombustible,
			@RequestParam(required=false) String claseVehiculo,
			@RequestParam(required=false) String creacion,
			@RequestParam(required=false) String entidadId,
			@RequestParam(required=false) String nombre,
			@RequestParam(required=false) String marca,
			@RequestParam(required=false) String finServicio,
			@RequestParam(required=false) String inicioServicio,
			@RequestParam(required=false) String serie,
			@RequestParam(required=false) String observaciones,
			@RequestParam(required=false) String alias,
			@RequestParam(required=false) String placa,
			@RequestParam(required=false) String activo,
    		@RequestParam(required=false, defaultValue="sm") String tenantId
    		) {
    		if(isInfo) logger.info("query:"+entity);
    		
    		ApiHeader header= new ApiHeader(entidadesCoreConfig.getCoreName(), entidadesCoreConfig.getSystemUserId(), tenantId);
    		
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
		if(entity.equals("Entidad")){
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.ENTIDAD_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.ENTIDAD_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.ENTIDAD_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.ENTIDAD_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return entidadesCoreBusiness.findEntriesEntidad(parameter).getData();
		} else
		if(entity.equals("Vehiculo")){
			 if(placa != null) {
				 if(placa.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_PLACA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.VEHICULO_PLACA, placa, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(entidadId != null) {
				 if(entidadId.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_ENTIDAD, FilterConditionWithoutValues.NONE));
				 else {
				    List<Long> valueList = Arrays.asList(entidadId.split(";")).stream().map( s -> Long.parseLong(s)).collect(Collectors.toList());
				    filterList.add(FindEntriesUtil.getFilterItemEntityIdList(FilterEntidadesApi.VEHICULO_ENTIDAD, valueList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				 }
			} 
			 if(alias != null) {
				 if(alias.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_ALIAS, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.VEHICULO_ALIAS, alias, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(marca != null) {
				 if(marca.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_MARCA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.VEHICULO_MARCA, marca, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(serie != null) {
				 if(serie.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_SERIE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.VEHICULO_SERIE, serie, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(claseVehiculo != null) {
				 if(claseVehiculo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_CLASEVEHICULO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.VEHICULO_CLASEVEHICULO, claseVehiculo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(tipoCombustible != null) {
				 if(tipoCombustible.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_TIPOCOMBUSTIBLE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.VEHICULO_TIPOCOMBUSTIBLE, tipoCombustible, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(activo != null) {
				 if(activo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_ACTIVO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterEntidadesApi.VEHICULO_ACTIVO, Boolean.valueOf(activo), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(creacion != null) {
				 String[] dates = creacion.split("-");
				 if(creacion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_CREACION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterEntidadesApi.VEHICULO_CREACION, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			 if(inicioServicio != null) {
				 String[] dates = inicioServicio.split("-");
				 if(inicioServicio.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_INICIOSERVICIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateBetween(FilterEntidadesApi.VEHICULO_INICIOSERVICIO, DateUtils.parse(dates[0], DateUtils.DATE_MIN_PATTERN), DateUtils.parse(dates[1], DateUtils.DATE_MIN_PATTERN)));
			} 
			 if(finServicio != null) {
				 String[] dates = finServicio.split("-");
				 if(finServicio.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_FINSERVICIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateBetween(FilterEntidadesApi.VEHICULO_FINSERVICIO, DateUtils.parse(dates[0], DateUtils.DATE_MIN_PATTERN), DateUtils.parse(dates[1], DateUtils.DATE_MIN_PATTERN)));
			} 
			 if(observaciones != null) {
				 if(observaciones.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.VEHICULO_OBSERVACIONES, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.VEHICULO_OBSERVACIONES, observaciones, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			return entidadesCoreBusiness.findEntriesVehiculo(parameter).getData();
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
    		
	
				if(entity.equals("Entidad")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpaentEntidadApi());
				} else
				if(entity.equals("Vehiculo")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpaentVehiculoApi());
				} else
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Entity invalid:"+entity);
    		}
    		
    		try {
    			ApiHeader header= new ApiHeader(entidadesCoreConfig.getCoreName(), entidadesCoreConfig.getSystemUserId(), tenantId);
				LongParameter parameter=new LongParameter(id, header);
	
				if(entity.equals("Entidad")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.ENTIDAD_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmpaentEntidadApi> lr = entidadesCoreBusiness.findEntriesEntidad(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(entidadesCoreBusiness.findEntidad(parameter).getData());
				} else
				if(entity.equals("Vehiculo")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.VEHICULO_PLACA, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmpaentVehiculoApi> lr = entidadesCoreBusiness.findEntriesVehiculo(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(entidadesCoreBusiness.findVehiculo(parameter).getData());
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
			ApiHeader header= new ApiHeader(entidadesCoreConfig.getCoreName(), userId, tenantId);
    		
				if(entity.equals("Entidad")){
					SmpaentEntidadApi entidad = EntidadesModelApiUtil.bindSmpaentEntidadMap2Api(map);
					DataParameter<SmpaentEntidadApi> parameter = new DataParameter<SmpaentEntidadApi>();
					parameter.setHeader(header);
					parameter.setData(entidad);
					entidadesCoreBusiness.saveEntidad(parameter);
				} else
				if(entity.equals("Vehiculo")){
					SmpaentVehiculoApi vehiculo = EntidadesModelApiUtil.bindSmpaentVehiculoMap2Api(map);
					DataParameter<SmpaentVehiculoApi> parameter = new DataParameter<SmpaentVehiculoApi>();
					parameter.setHeader(header);
					parameter.setData(vehiculo);
					entidadesCoreBusiness.saveVehiculo(parameter);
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
	    		return super.info(entidadesCoreConfig.getCoreName(), entidadesCoreConfig.getCoreVersion()); 
	    	}else   	
	    	if(ManagerGetOptions.ENABLED.name().equals(option)){
	    		return entidadesCoreConfig.getCoreEnable().toString(); 
	    	}else {
	    		return entidadesCoreBusiness.smManagerGet(option); 	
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
    		map.put("enable", entidadesCoreConfig.getCoreEnable());
    	}else if(option.equals("detail")) {
        	map.put("name", entidadesCoreConfig.getCoreName());
        	map.put("version", entidadesCoreConfig.getCoreVersion());
        	map.put("enable", entidadesCoreConfig.getCoreEnable());   		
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
        		entidadesCoreConfig.setCoreEnable(true);
        	}else
        		if(ManagerSetOptions.DISABLE.name().equals(parameter.getAction())){
        		entidadesCoreConfig.setCoreEnable(false);
        	}else { 
        		entidadesCoreBusiness.smManagerSet(parameter);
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
			validateParameterHeader(parameter, entidadesCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "updateSchema", parameter);
			return entidadesCoreBusiness.updateSchema(parameter);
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
			validateParameterHeader(parameter, entidadesCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "loadInitData", parameter);
			entidadesCoreBusiness.loadInitData(parameter);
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
			validateParameterHeader(parameter, entidadesCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "saveEtlData", parameter);
			return entidadesCoreBusiness.saveEtlData(parameter);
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
			validateParameterHeader(parameter, entidadesCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(entidadesCoreConfig.getCoreName(), "processTask", parameter);
			entidadesCoreBusiness.processTask(parameter);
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
    	if(entidadesCoreConfig.getCoreEnable()==false){
    		if(isInfo) logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
