package com.ospinternational.sm.smpa.core.business.impl;

import org.springframework.stereotype.Component;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.Async;
import org.springframework.beans.factory.annotation.Autowired;
import liquibase.integration.spring.SpringLiquibase;
import liquibase.exception.LiquibaseException;
import java.util.Map;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.HashMap;
import java.util.ArrayList;
import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.service.repository.parametros.SmpaparParametroRepository;
import com.ospinternational.sm.smpa.service.repository.parametros.SmpaparFestivosRepository;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparParametro;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparFestivos;
import com.ospinternational.sm.smpa.service.bean.parametros.ParametrosService;
import com.ospinternational.sm.smpa.core.config.ParametrosCoreConfig;
import com.ospinternational.sm.smpa.core.business.ParametrosCoreBusiness;
import com.ospinternational.sm.smpa.api.util.parametros.ParametrosModelApiUtil;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.parametros.CalcularAnsParameter;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparFestivosApi;
import com.ospinternational.sm.json.common.JsonUtil;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.config.multitenant.async.TenantContext;
import com.ospinternational.sm.core.business.common.SmBaseCoreBusiness;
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

import java.time.LocalDate;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;
import java.time.DayOfWeek;
import java.time.LocalTime;


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Component("parametrosCoreBusiness")
@EnableAsync
public class ParametrosCoreBusinessImpl extends SmBaseCoreBusiness implements ParametrosCoreBusiness {
	
	@Autowired
	private ParametrosService parametrosService;	
	
	@Autowired
	private ParametrosCoreConfig parametrosCoreConfig;	
	
	@Autowired
	private SpringLiquibase liquibase;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Parametro
	 * ******************************************************************* */

	@Autowired
	private SmpaparParametroRepository parametroRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaparParametroApi> findParametro(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findParametro: %s", parameter));
		
		SmpaparParametro parametro = parametrosService.getParametroById(parameter.getData());		
		SmpaparParametroApi value = ParametrosModelApiUtil.bindSmpaparParametroDb2Api(parametro);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countParametro(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countParametro: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = parametrosService.countParametro(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaparParametroApi> findEntriesParametro(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesParametro: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaparParametro> list = parametrosService.findEntriesParametro(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaparParametroApi> listApi = new ArrayList<>();
		for (SmpaparParametro itemDb : list) {
			SmpaparParametroApi itemApi = ParametrosModelApiUtil.bindSmpaparParametroDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(parametrosService.canDeleteParametro(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveParametro(DataParameter<SmpaparParametroApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveParametro: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Parametro: ***


		SmpaparParametro parametro = ParametrosModelApiUtil.bindSmpaparParametroApi2Db(parameter.getData());
		parametrosService.saveParametro(parametro);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(parametro.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteParametro(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteParametro: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		parametrosService.deleteParametro(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createParametro(SmpaparParametroCreateParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("createParametro: %s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Parametro: ***

		Long id = parametrosService.createParametro(
			parameter.getCodigo()
			, parameter.getValor(),
			parameter.getDescripcion()
		);
		return new IdResponse(id, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}
	
	/* **********************************************************************
	 * Metodos Festivos
	 * ******************************************************************* */

	@Autowired
	private SmpaparFestivosRepository festivosRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaparFestivosApi> findFestivos(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findFestivos: %s", parameter));
		
		SmpaparFestivos festivos = parametrosService.getFestivosById(parameter.getData());		
		SmpaparFestivosApi value = ParametrosModelApiUtil.bindSmpaparFestivosDb2Api(festivos);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFestivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countFestivos(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countFestivos: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countFestivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = parametrosService.countFestivos(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaparFestivosApi> findEntriesFestivos(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesFestivos: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesFestivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaparFestivos> list = parametrosService.findEntriesFestivos(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaparFestivosApi> listApi = new ArrayList<>();
		for (SmpaparFestivos itemDb : list) {
			SmpaparFestivosApi itemApi = ParametrosModelApiUtil.bindSmpaparFestivosDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(parametrosService.canDeleteFestivos(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesFestivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveFestivos(DataParameter<SmpaparFestivosApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveFestivos: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Festivos: ***


		SmpaparFestivos festivos = ParametrosModelApiUtil.bindSmpaparFestivosApi2Db(parameter.getData());
		parametrosService.saveFestivos(festivos);
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(festivos.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteFestivos(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteFestivos: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteFestivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		parametrosService.deleteFestivos(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteFestivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	@Override
	public StringResponse getValorParametroByCodigo(StringParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("getValorParametroByCodigo:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getValorParametroByCodigo: ***
		
		SmpaparParametro parametro = parametroRepository.findByCodigo(parameter.getData());
		if(parametro == null) {
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Codigo no encontrado: "+parameter.getData());
		}
		
		return new StringResponse(parametro.getValor(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public LocalDateTimeResponse calcularAns(CalcularAnsParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("calcularAns:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_calcularAns: ***
		
		if(parameter.getFechaInicio()==null) parameter.setFechaInicio(DateTimeUtils.now());	
		
		
        int contadorDiasHabiles = 0;
        LocalDate fecha=DateTimeUtils.toLocalDate(parameter.getFechaInicio());
		while (contadorDiasHabiles < parameter.getDias()) {
			fecha = fecha.plusDays(1);
            if (!(fecha.getDayOfWeek() == DayOfWeek.SATURDAY || fecha.getDayOfWeek() == DayOfWeek.SUNDAY)) {
            	SmpaparFestivos festivo=festivosRepository.findByFecha(fecha);
            	if(festivo == null) contadorDiasHabiles++;
            }
        }
		LocalTime time=LocalTime.of(parameter.getFechaInicio().getHour(), parameter.getFechaInicio().getMinute());
		LocalDateTime finAns = LocalDateTime.of(fecha, time)	;

		return new LocalDateTimeResponse(finAns, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	@Async
	@Override
	public SmBaseResponse loadInitData(StringParameter parameter)  throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("loadInitData: %s", parameter));	
		
		if(Boolean.FALSE.equals(parametrosCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadInitData: ***

		LocalDate hoy = DateUtils.now();
		crearFestivos(hoy.getYear());
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Async
	@Override
	public SmBaseResponse processTask(StringParameter parameter) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("processTask: %s", parameter));
				
		if(Boolean.FALSE.equals(parametrosCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:processTask: ***

		LocalDate hoy = DateUtils.now();
		crearFestivos(hoy.getYear());
		crearFestivos(hoy.getYear()+1);
		 
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Override
	public SmDataSetResponse saveEtlData(SmDataSetParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveEtlData: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:sendSmDataSet: ***

		//TODO
		return new SmDataSetResponse(null, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Override
	public SmBaseResponse updateSchema(StringParameter parameter) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("updateSchema:%s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:updateSchema1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		liquibase.setShouldRun(true);
		try {
			//Se reemplazan las variables
			
			Map<String, String> parameters = new HashMap<>();
			parameters.put("smAuthor", parameter.getHeader().getSource());
			parameters.put("smId", parameter.getHeader().getApiTraceId());
			parameters.put("smSchema", parameter.getHeader().getTenantId()); 
			
			liquibase.setChangeLogParameters(parameters);
			
			liquibase.afterPropertiesSet();
		} catch (LiquibaseException e) {
			logger.error(String.format("Error updateSchema:%s", e));
			String failedSchema = "sm";
			if(parameter.getHeader() != null)
				failedSchema = parameter.getHeader().getTenantId();			
			throw new SmException(SmExceptionCodes.DATA_ERROR, "Fail Update of schema " + failedSchema + ":"+e);
		}
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());


	}
	@Override
	public String smManagerGet(String option) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("smManagerGet: %s", option));
		
		Map<String, Object> map = new LinkedHashMap<>();
		
		if(ManagerGetOptions.CONFIG.name().equals(option)) {			
			map.put("coreName", parametrosCoreConfig.getCoreName());
			map.put("coreVersion", parametrosCoreConfig.getCoreVersion());
			map.put("loadTestData", parametrosCoreConfig.getLoadTestData());
			map.put("systemUserId", parametrosCoreConfig.getSystemUserId());
			map.put("systemUserName", parametrosCoreConfig.getSystemUserName());
			map.put("multitenantMode", parametrosCoreConfig.getMultiTenantMode());			
			map.put("tenantId", parametrosCoreConfig.getTenantId());
			map.put("tenantSmForced", parametrosCoreConfig.getTenantSmForced());	
		}else
		if(ManagerGetOptions.STATUS.name().equals(option)) {			
			map.put("coreName", parametrosCoreConfig.getCoreName());
			map.put("enable", parametrosCoreConfig.getCoreEnable());
			map.put("dataRepoEnable", parametrosCoreConfig.getDatarepoEnable());	
		}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerGet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return JsonUtil.mapObjects2Json(map);
	}

	@Override
	public void smManagerSet(ManagerParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("smManagerSet: %s", parameter));

		if(ManagerSetOptions.SET_VAL.name().equals(parameter.getAction())) {				
			parametrosCoreConfig.setMultiTenantMode(Boolean.valueOf(parameter.getParameters().getOrDefault("multiTenantMode", parametrosCoreConfig.getMultiTenantMode().toString())));		
			parametrosCoreConfig.setTenantId(parameter.getParameters().getOrDefault("tenantId", parametrosCoreConfig.getTenantId()));
			parametrosCoreConfig.setTenantSmForced(Boolean.valueOf(parameter.getParameters().getOrDefault("tenantSmForced", parametrosCoreConfig.getTenantSmForced().toString())));
			parametrosCoreConfig.setSystemUserName(parameter.getParameters().getOrDefault("systemUserName", parametrosCoreConfig.getSystemUserName()));
			parametrosCoreConfig.setSystemUserId(Long.valueOf(parameter.getParameters().getOrDefault("systemUserId", parametrosCoreConfig.getSystemUserId().toString())));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerSet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		}

	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:endBussinesImpl: ***
	
	private void crearFestivos(int year) throws SmException {
		//https://www.festivos.com.co/calculo
 

        // Festivos fijos
		parametrosService.createFestivos(LocalDate.of(year, 1, 1), "Año Nuevo");
		parametrosService.createFestivos(LocalDate.of(year, 5, 1), "Día del Trabajo");
		parametrosService.createFestivos(LocalDate.of(year, 7, 20), "Grito de Independencia");
		parametrosService.createFestivos(LocalDate.of(year, 8, 7), "Batalla de Boyacá");
		parametrosService.createFestivos(LocalDate.of(year, 12, 8), "Inmaculada Concepción");
		parametrosService.createFestivos(LocalDate.of(year, 12, 25), "Navidad");
		
		// Festivos segun pascua
		LocalDate pascua = calcularDomingoPascua(year);
		parametrosService.createFestivos(pascua.minusDays(3), "Jueves Santo");
		parametrosService.createFestivos(pascua.minusDays(2), "Viernes Santo");
		parametrosService.createFestivos(pascua.plusDays(43), "Ascención de Jesús");
		parametrosService.createFestivos(pascua.plusDays(64), "Corpus Christi");
		parametrosService.createFestivos(pascua.plusDays(71), "Sagrado corazón de Jesús");
		
		// Festivos trasladables a lunes
		parametrosService.createFestivos(siguienteLunes(LocalDate.of(year, 1, 6)), "Reyes Magos");
		parametrosService.createFestivos(siguienteLunes(LocalDate.of(year, 3, 19)), "San José");
		parametrosService.createFestivos(siguienteLunes(LocalDate.of(year, 6, 29)), "San Pedro y San Pablo");
		parametrosService.createFestivos(siguienteLunes(LocalDate.of(year, 8, 15)), "Asunción de la Virgen");
		parametrosService.createFestivos(siguienteLunes(LocalDate.of(year, 10, 12)), "Día de la Raza");
		parametrosService.createFestivos(siguienteLunes(LocalDate.of(year, 1, 6)), "Día de la Raza");
		parametrosService.createFestivos(siguienteLunes(LocalDate.of(year, 11, 1)), "Todos los Santos");
		parametrosService.createFestivos(siguienteLunes(LocalDate.of(year, 11, 11)), "Independencia de Cartagena");
		

	}	
	
	/**
	 * Calcula domingo de pascua usando el algoritmo de Gauss 
	 * @param year
	 * @return
	 */
    private static LocalDate calcularDomingoPascua(int year) {
        int a = year % 19;
        int b = year / 100;
        int c = year % 100;
        int d = b / 4;
        int e = b % 4;
        int f = (b + 8) / 25;
        int g = (b - f + 1) / 3;
        int h = (19 * a + b - d - g + 15) % 30;
        int i = c / 4;
        int k = c % 4;
        int L = (32 + 2 * e + 2 * i - h - k) % 7;
        int m = (a + 11 * h + 22 * L) / 451;
        int month = (h + L - 7 * m + 114) / 31;
        int day = ((h + L - 7 * m + 114) % 31) + 1;
        return LocalDate.of(year, month, day);
    }	
    
    private static LocalDate siguienteLunes(LocalDate date) {
    	
        if ( date.getDayOfWeek().getValue()== 1) {//lunes retorna el mismo dia
            return date;
        }
        int days = 7-(date.getDayOfWeek().getValue()-1);
        return date.plusDays(days);
    }  
    

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
