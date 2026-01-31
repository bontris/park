package com.ospinternational.sm.smpa.core.business.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;
import com.ospinternational.sm.SmFileSystemMng;
import java.nio.file.Path;

import liquibase.exception.LiquibaseException;
import liquibase.integration.spring.SpringLiquibase;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.Async;

import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.response.IntegerResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.response.DataListResponse;
import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.parameter.manager.SmDataSetParameter;
import com.ospinternational.sm.api.response.manager.SmDataSetResponse;
import com.ospinternational.sm.api.util.ResponseValues;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.response.ValidationFieldResponse;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.api.data.ApiHeader;

import com.ospinternational.sm.api.parameter.manager.ManagerParameter;
import com.ospinternational.sm.api.enums.manager.ManagerGetOptions;
import com.ospinternational.sm.api.enums.manager.ManagerSetOptions;

import com.ospinternational.sm.json.common.JsonUtil;
import com.ospinternational.sm.core.business.common.SmBaseCoreBusiness;
import com.ospinternational.sm.core.config.multitenant.async.TenantContext;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.smpa.api.util.parametros.ParametrosModelApiUtil;
import com.ospinternational.sm.smpa.core.business.ParametrosCoreBusiness;
import com.ospinternational.sm.smpa.core.config.ParametrosCoreConfig;
import com.ospinternational.sm.smpa.service.bean.parametros.ParametrosService;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparParametroResponse;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparParametroListResponse;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparParametro;
import com.ospinternational.sm.smpa.service.repository.parametros.SmpaparParametroRepository;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;

import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.response.StringResponse;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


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
		if(isDebug) logger.debug("findParametro:"+parameter);
		
		SmpaparParametro parametro = parametrosService.getParametroById(parameter.getData());		
		SmpaparParametroApi value = ParametrosModelApiUtil.bindSmpaparParametroDb2Api(parametro);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countParametro(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countParametro:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = parametrosService.countParametro(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaparParametroApi> findEntriesParametro(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesParametro:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaparParametro> list = parametrosService.findEntriesParametro(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaparParametroApi> listApi = new ArrayList<SmpaparParametroApi>();
		for (SmpaparParametro itemDb : list) {
			SmpaparParametroApi itemApi = ParametrosModelApiUtil.bindSmpaparParametroDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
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
		if(isDebug) logger.debug("saveParametro:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Parametro: ***


		SmpaparParametro parametro = ParametrosModelApiUtil.bindSmpaparParametroApi2Db(parameter.getData());
		parametrosService.saveParametro(parametro);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(parametro.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteParametro(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteParametro:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		parametrosService.deleteParametro(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createParametro(SmpaparParametroCreateParameter parameter) throws SmException {
		if(isDebug) logger.debug("createParametro:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Parametro: ***

		Long id = parametrosService.createParametro(
			parameter.getCodigo()
			, parameter.getValor(),
			parameter.getDescripcion()
		);
		return new IdResponse(id, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}
	@Override
	public StringResponse getValorParametroByCodigo(StringParameter parameter) throws SmException {
		if(isDebug) logger.debug("getValorParametroByCodigo:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getValorParametroByCodigo: ***
		
		SmpaparParametro parametro = parametroRepository.findByCodigo(parameter.getData());
		if(parametro == null) {
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Codigo no encontrado: "+parameter.getData());
		}
		
		return new StringResponse(parametro.getValor(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	@Async
	@Override
	public SmBaseResponse loadInitData(StringParameter parameter)  throws SmException, Exception{
		if(isDebug) logger.debug("loadInitData:"+parameter);
		
		if( ! parametrosCoreConfig.getTenantSmForced()) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());		
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadInitData: ***

		//TODO
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Async
	@Override
	public SmBaseResponse processTask(StringParameter parameter)  throws SmException, Exception{
		if(isDebug) logger.debug("processTask:"+parameter);
		
		if( ! parametrosCoreConfig.getTenantSmForced()) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:processTask: ***

		//TODO
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Override
	public SmDataSetResponse saveEtlData(SmDataSetParameter parameter) throws SmException, Exception {
		if(isDebug) logger.debug("saveEtlData:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:sendSmDataSet: ***

		//TODO
		return new SmDataSetResponse(null, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	@Override
	public String smManagerGet(String option) throws SmException {
		if(isDebug) logger.debug("smManagerGet:"+option);
		
		Map<String, Object> map = new LinkedHashMap<String, Object>();
		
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
	public void smManagerSet(ManagerParameter parameter) throws SmException, Exception {
		if(isDebug) logger.debug("smManagerSet:"+parameter.getAction());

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

	@Override
	public SmBaseResponse updateSchema(StringParameter parameter)  throws SmException, Exception{
		if(isDebug) logger.debug("updateSchema:"+parameter);
		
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
			logger.error("Error updateSchema:" + e);
			String failedSchema = "sm";
			if(parameter.getHeader() != null)
				failedSchema = parameter.getHeader().getTenantId();			
			throw new SmException(SmExceptionCodes.DATA_ERROR, "Fail Update of schema " + failedSchema + ":"+e);
		}
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());


	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:endBussinesImpl: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
