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
import com.ospinternational.sm.smpa.service.repository.entidades.SmpaentVehiculoRepository;
import com.ospinternational.sm.smpa.service.repository.entidades.SmpaentEntidadRepository;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentVehiculo;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentEntidad;
import com.ospinternational.sm.smpa.service.bean.entidades.EntidadesService;
import com.ospinternational.sm.smpa.core.config.EntidadesCoreConfig;
import com.ospinternational.sm.smpa.core.business.EntidadesCoreBusiness;
import com.ospinternational.sm.smpa.api.util.entidades.EntidadesModelApiUtil;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoResponse;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.json.common.JsonUtil;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.config.multitenant.async.TenantContext;
import com.ospinternational.sm.core.business.common.SmBaseCoreBusiness;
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
import com.ospinternational.sm.smpa.api.client.ot.OtClient;
import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarDatosVehiculoParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegAuditoriaUsuariosCreateParameter;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegAccionApi;
import com.ospinternational.sm.util.string.SmStringUtils;
import com.ospinternational.sm.smpa.core.config.UserIdentityContext;
import com.ospinternational.sm.smpa.api.defaults.enums.seguridad.FilterSeguridadApi;
import com.ospinternational.sm.smpa.api.defaults.enums.entidades.FilterEntidadesApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Component("entidadesCoreBusiness")
@EnableAsync
public class EntidadesCoreBusinessImpl extends SmBaseCoreBusiness implements EntidadesCoreBusiness {
	
	@Autowired
	private EntidadesService entidadesService;	
	
	@Autowired
	private EntidadesCoreConfig entidadesCoreConfig;	
	
	@Autowired
	private SpringLiquibase liquibase;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	@Autowired
	private OtClient otClient;	
	
	@Autowired
	private SeguridadClient seguridadClient;

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */

	@Autowired
	private SmpaentEntidadRepository entidadRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaentEntidadApi> findEntidad(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntidad: %s", parameter));
		
		SmpaentEntidad entidad = entidadesService.getEntidadById(parameter.getData());		
		SmpaentEntidadApi value = EntidadesModelApiUtil.bindSmpaentEntidadDb2Api(entidad);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	private void enforceEntidadScope(ListPageParameter parameter, String scopeField, boolean scopeAsEntityId) {
		try {
			String username = UserIdentityContext.getUsername();
			if (username == null || username.isEmpty()) {
				return;
			}
			List<FilterItem> q = new ArrayList<>();
			q.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_EMAIL, username, FilterConditionStringEnum.FIRST_EQUAL));
			ListPageParameter up = new ListPageParameter(new SmPagination(0, 5, 0), q, parameter.getHeader());
			List<SmpasegUsuarioApi> us = seguridadClient.findEntriesUsuario(up);
			if (us == null || us.isEmpty() || us.get(0).getOrganizacion() == null
					|| us.get(0).getOrganizacion().getCategoria() == null) {
				return;
			}
			String cat = us.get(0).getOrganizacion().getCategoria().name();
			String codigo = us.get(0).getOrganizacion().getCodigo();
			// Este core no modela talleres: solo se acota a usuarios de organizacion ENTIDAD.
			if (!"ENTIDAD".equals(cat)) {
				return;
			}
			List<FilterItem> fl = new ArrayList<>();
			if (parameter.getFilterList() != null) {
				for (FilterItem fi : parameter.getFilterList()) {
					if (!scopeField.equals(fi.getField())) {
						fl.add(fi);
					}
				}
			}
			if (scopeAsEntityId) {
				SmpaentEntidad e = entidadRepository.findByCodigo(codigo);
				if (e == null || e.getId() == null) {
					return;
				}
				fl.add(FindEntriesUtil.getFilterItemEntityId(scopeField, e.getId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			} else {
				fl.add(FindEntriesUtil.getFilterItemString(scopeField, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			}
			parameter.setFilterList(fl);
			if (logger.isInfoEnabled()) {
				logger.info("R-02 scope ENT: {} cat={} user={}", scopeField, cat, username);
			}
		} catch (Exception ex) {
			if (logger.isWarnEnabled()) {
				logger.warn("R-02 scope ENT: no se pudo resolver organizacion (fail-open): {}", ex.getClass().getSimpleName());
			}
		}
	}

	@Override
	public CountResponse countEntidad(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countEntidad: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countEntidad: ***
		enforceEntidadScope(parameter, FilterEntidadesApi.FIELD_CODIGO, false);
//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = entidadesService.countEntidad(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaentEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesEntidad: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesEntidad: ***
		enforceEntidadScope(parameter, FilterEntidadesApi.FIELD_CODIGO, false);
//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaentEntidad> list = entidadesService.findEntriesEntidad(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaentEntidadApi> listApi = new ArrayList<>();
		for (SmpaentEntidad itemDb : list) {
			SmpaentEntidadApi itemApi = EntidadesModelApiUtil.bindSmpaentEntidadDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(entidadesService.canDeleteEntidad(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveEntidad(DataParameter<SmpaentEntidadApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveEntidad: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Entidad: ***


		SmpaentEntidad entidad = EntidadesModelApiUtil.bindSmpaentEntidadApi2Db(parameter.getData());
		entidadesService.saveEntidad(entidad);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(entidad.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteEntidad(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteEntidad: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		entidadesService.deleteEntidad(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createEntidad(SmpaentEntidadCreateParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("createEntidad: %s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Entidad: ***

		Long id = entidadesService.createEntidad(
			parameter.getCodigo()
			, parameter.getNombre()
		);
		return new IdResponse(id, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}
	
	/* **********************************************************************
	 * Metodos Vehiculo
	 * ******************************************************************* */

	@Autowired
	private SmpaentVehiculoRepository vehiculoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaentVehiculoApi> findVehiculo(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findVehiculo: %s", parameter));
		
		SmpaentVehiculo vehiculo = entidadesService.getVehiculoById(parameter.getData());		
		SmpaentVehiculoApi value = EntidadesModelApiUtil.bindSmpaentVehiculoDb2Api(vehiculo);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countVehiculo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countVehiculo: ***
		enforceEntidadScope(parameter, FilterEntidadesApi.FIELD_ENTIDAD, true);
//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = entidadesService.countVehiculo(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaentVehiculoApi> findEntriesVehiculo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesVehiculo: ***
		enforceEntidadScope(parameter, FilterEntidadesApi.FIELD_ENTIDAD, true);
//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaentVehiculo> list = entidadesService.findEntriesVehiculo(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaentVehiculoApi> listApi = new ArrayList<>();
		for (SmpaentVehiculo itemDb : list) {
			SmpaentVehiculoApi itemApi = EntidadesModelApiUtil.bindSmpaentVehiculoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(entidadesService.canDeleteVehiculo(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveVehiculo(DataParameter<SmpaentVehiculoApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Vehiculo: ***


		SmpaentVehiculo vehiculo = EntidadesModelApiUtil.bindSmpaentVehiculoApi2Db(parameter.getData());
		entidadesService.saveVehiculo(vehiculo);		
		
		ActualizarDatosVehiculoParameter actualizarDatosParameter=new ActualizarDatosVehiculoParameter();
		actualizarDatosParameter.setHeader(parameter.getHeader());
		actualizarDatosParameter.setPlaca(vehiculo.getPlaca());
		//Datos que se actualizan
		actualizarDatosParameter.setAlias(vehiculo.getAlias());
		actualizarDatosParameter.setMarca(vehiculo.getMarca());
		actualizarDatosParameter.setSerie(vehiculo.getSerie());
		actualizarDatosParameter.setClaseVehiculo(vehiculo.getClaseVehiculo());
		String datosExtra = "";
		if(vehiculo.getModelo()!=null) datosExtra += vehiculo.getModelo()+" ";
		if(SmStringUtils.isEmpty(vehiculo.getTipoCombustible())) datosExtra += vehiculo.getTipoCombustible();
		actualizarDatosParameter.setDatosExtraVehiculo(datosExtra);
		otClient.actualizarDatosVehiculo(actualizarDatosParameter);
		
		//Auditoria Nuevo registro
		if(parameter.getData().getId()==null) {
			SmpasegAuditoriaUsuariosCreateParameter auditoriaUsuariosCreateParameter= new SmpasegAuditoriaUsuariosCreateParameter();
			auditoriaUsuariosCreateParameter.setHeader(parameter.getHeader());
			auditoriaUsuariosCreateParameter.setAccion(SmpasegAccionApi.NUEVO);
			String detalle="Se crea vehiculo: "+vehiculo.getPlaca()+" ["+vehiculo.getId()+"]:: "+vehiculo.getMarca()+"-"+vehiculo.getSerie();
			auditoriaUsuariosCreateParameter.setDetalle(detalle);
			seguridadClient.createAuditoriaUsuarios(auditoriaUsuariosCreateParameter);				
		}else {
			SmpasegAuditoriaUsuariosCreateParameter auditoriaUsuariosCreateParameter= new SmpasegAuditoriaUsuariosCreateParameter();
			auditoriaUsuariosCreateParameter.setHeader(parameter.getHeader());
			auditoriaUsuariosCreateParameter.setAccion(SmpasegAccionApi.CAMBIO);
			String detalle="Modificacion en vehiculo: "+vehiculo.getPlaca()+" ["+vehiculo.getId()+"]:: "+vehiculo.getMarca()+"-"+vehiculo.getSerie();
			auditoriaUsuariosCreateParameter.setDetalle(detalle);
			seguridadClient.createAuditoriaUsuarios(auditoriaUsuariosCreateParameter);				
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(vehiculo.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteVehiculo(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteVehiculo: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		entidadesService.deleteVehiculo(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	@Override
	public SmpaentVehiculoResponse getVehiculoPorPlaca(StringParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("getVehiculoPorPlaca:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getVehiculoPorPlaca: ***
		
		SmpaentVehiculo vehiculo = vehiculoRepository.findByPlaca(parameter.getData());
		SmpaentVehiculoApi value = EntidadesModelApiUtil.bindSmpaentVehiculoDb2Api(vehiculo);			

		return new SmpaentVehiculoResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	@Async
	@Override
	public SmBaseResponse loadInitData(StringParameter parameter)  throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("loadInitData: %s", parameter));	
		
		if(Boolean.FALSE.equals(entidadesCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadInitData: ***

		//TODO
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Async
	@Override
	public SmBaseResponse processTask(StringParameter parameter) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("processTask: %s", parameter));
				
		if(Boolean.FALSE.equals(entidadesCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:processTask: ***

		//TODO
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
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
			map.put("coreName", entidadesCoreConfig.getCoreName());
			map.put("coreVersion", entidadesCoreConfig.getCoreVersion());
			map.put("loadTestData", entidadesCoreConfig.getLoadTestData());
			map.put("systemUserId", entidadesCoreConfig.getSystemUserId());
			map.put("systemUserName", entidadesCoreConfig.getSystemUserName());
			map.put("multitenantMode", entidadesCoreConfig.getMultiTenantMode());			
			map.put("tenantId", entidadesCoreConfig.getTenantId());
			map.put("tenantSmForced", entidadesCoreConfig.getTenantSmForced());	
		}else
		if(ManagerGetOptions.STATUS.name().equals(option)) {			
			map.put("coreName", entidadesCoreConfig.getCoreName());
			map.put("enable", entidadesCoreConfig.getCoreEnable());
			map.put("dataRepoEnable", entidadesCoreConfig.getDatarepoEnable());	
		}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerGet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return JsonUtil.mapObjects2Json(map);
	}

	@Override
	public void smManagerSet(ManagerParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("smManagerSet: %s", parameter));

		if(ManagerSetOptions.SET_VAL.name().equals(parameter.getAction())) {				
			entidadesCoreConfig.setMultiTenantMode(Boolean.valueOf(parameter.getParameters().getOrDefault("multiTenantMode", entidadesCoreConfig.getMultiTenantMode().toString())));		
			entidadesCoreConfig.setTenantId(parameter.getParameters().getOrDefault("tenantId", entidadesCoreConfig.getTenantId()));
			entidadesCoreConfig.setTenantSmForced(Boolean.valueOf(parameter.getParameters().getOrDefault("tenantSmForced", entidadesCoreConfig.getTenantSmForced().toString())));
			entidadesCoreConfig.setSystemUserName(parameter.getParameters().getOrDefault("systemUserName", entidadesCoreConfig.getSystemUserName()));
			entidadesCoreConfig.setSystemUserId(Long.valueOf(parameter.getParameters().getOrDefault("systemUserId", entidadesCoreConfig.getSystemUserId().toString())));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerSet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		}

	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:endBussinesImpl: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
