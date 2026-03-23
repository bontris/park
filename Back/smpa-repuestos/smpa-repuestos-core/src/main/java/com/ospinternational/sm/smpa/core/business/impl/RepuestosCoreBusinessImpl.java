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
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepTipoVehiculoRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepTipoRepuestoRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSubsistemaRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSistemaRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepServiciosPorTipoVehiculoRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepServicioRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSerieRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepRepuestosPorTipoVehiculoRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepRepuestoRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepMarcaRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepCategoriaTallerRepository;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoRepuesto;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSubsistema;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSistema;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServiciosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServicio;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSerie;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuestosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuesto;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepMarca;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepCategoriaTaller;
import com.ospinternational.sm.smpa.service.bean.repuestos.RepuestosService;
import com.ospinternational.sm.smpa.core.config.RepuestosCoreConfig;
import com.ospinternational.sm.smpa.core.business.RepuestosCoreBusiness;
import com.ospinternational.sm.smpa.api.util.repuestos.RepuestosModelApiUtil;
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
import com.ospinternational.sm.json.common.JsonUtil;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.config.multitenant.async.TenantContext;
import com.ospinternational.sm.core.business.common.SmBaseCoreBusiness;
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

import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;

import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionBooleanEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEnumTypeEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionWithoutValues;
import com.ospinternational.sm.smpa.api.defaults.enums.repuestos.FilterRepuestosApi;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegAccionApi;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegAuditoriaUsuariosCreateParameter;

import java.util.Set;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Collections;
import java.util.Comparator;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Component("repuestosCoreBusiness")
@EnableAsync
public class RepuestosCoreBusinessImpl extends SmBaseCoreBusiness implements RepuestosCoreBusiness {
	
	@Autowired
	private RepuestosService repuestosService;	
	
	@Autowired
	private RepuestosCoreConfig repuestosCoreConfig;	
	
	@Autowired
	private SpringLiquibase liquibase;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	@Autowired
	private SeguridadClient seguridadClient;

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Sistema
	 * ******************************************************************* */

	@Autowired
	private SmparepSistemaRepository sistemaRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepSistemaApi> findSistema(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findSistema: %s", parameter));
		
		SmparepSistema sistema = repuestosService.getSistemaById(parameter.getData());		
		SmparepSistemaApi value = RepuestosModelApiUtil.bindSmparepSistemaDb2Api(sistema);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countSistema(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countSistema: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countSistema(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepSistemaApi> findEntriesSistema(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesSistema: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepSistema> list = repuestosService.findEntriesSistema(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepSistemaApi> listApi = new ArrayList<>();
		for (SmparepSistema itemDb : list) {
			SmparepSistemaApi itemApi = RepuestosModelApiUtil.bindSmparepSistemaDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(repuestosService.canDeleteSistema(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveSistema(DataParameter<SmparepSistemaApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveSistema: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Sistema: ***


		SmparepSistema sistema = RepuestosModelApiUtil.bindSmparepSistemaApi2Db(parameter.getData());
		repuestosService.saveSistema(sistema);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(sistema.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteSistema(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteSistema: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteSistema(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmparepSistemaListResponse findAllSistema(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllSistema: %s", parameter));
		
		List<SmparepSistemaApi> listApi = new ArrayList<>();

		List<SmparepSistema> list = sistemaRepository.findAllByOrderByNombreAsc();
		
		for(SmparepSistema sistema: list){
			listApi.add(RepuestosModelApiUtil.bindSmparepSistemaDb2Api(sistema));
		}	
		

		return new SmparepSistemaListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos Subsistema
	 * ******************************************************************* */

	@Autowired
	private SmparepSubsistemaRepository subsistemaRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepSubsistemaApi> findSubsistema(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findSubsistema: %s", parameter));
		
		SmparepSubsistema subsistema = repuestosService.getSubsistemaById(parameter.getData());		
		SmparepSubsistemaApi value = RepuestosModelApiUtil.bindSmparepSubsistemaDb2Api(subsistema);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countSubsistema(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countSubsistema: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countSubsistema(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepSubsistemaApi> findEntriesSubsistema(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesSubsistema: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepSubsistema> list = repuestosService.findEntriesSubsistema(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepSubsistemaApi> listApi = new ArrayList<>();
		for (SmparepSubsistema itemDb : list) {
			SmparepSubsistemaApi itemApi = RepuestosModelApiUtil.bindSmparepSubsistemaDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(repuestosService.canDeleteSubsistema(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveSubsistema(DataParameter<SmparepSubsistemaApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveSubsistema: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Subsistema: ***


		SmparepSubsistema subsistema = RepuestosModelApiUtil.bindSmparepSubsistemaApi2Db(parameter.getData());
		repuestosService.saveSubsistema(subsistema);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(subsistema.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteSubsistema(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteSubsistema: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteSubsistema(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos TipoRepuesto
	 * ******************************************************************* */

	@Autowired
	private SmparepTipoRepuestoRepository tipoRepuestoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepTipoRepuestoApi> findTipoRepuesto(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findTipoRepuesto: %s", parameter));
		
		SmparepTipoRepuesto tipoRepuesto = repuestosService.getTipoRepuestoById(parameter.getData());		
		SmparepTipoRepuestoApi value = RepuestosModelApiUtil.bindSmparepTipoRepuestoDb2Api(tipoRepuesto);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countTipoRepuesto(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countTipoRepuesto: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countTipoRepuesto(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTipoRepuesto: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepTipoRepuesto> list = repuestosService.findEntriesTipoRepuesto(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepTipoRepuestoApi> listApi = new ArrayList<>();
		for (SmparepTipoRepuesto itemDb : list) {
			SmparepTipoRepuestoApi itemApi = RepuestosModelApiUtil.bindSmparepTipoRepuestoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(repuestosService.canDeleteTipoRepuesto(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveTipoRepuesto(DataParameter<SmparepTipoRepuestoApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveTipoRepuesto: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_TipoRepuesto: ***


		SmparepTipoRepuesto tipoRepuesto = RepuestosModelApiUtil.bindSmparepTipoRepuestoApi2Db(parameter.getData());
		repuestosService.saveTipoRepuesto(tipoRepuesto);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(tipoRepuesto.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteTipoRepuesto(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteTipoRepuesto: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteTipoRepuesto(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmparepTipoRepuestoListResponse findAllTipoRepuesto(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllTipoRepuesto: %s", parameter));
		
		List<SmparepTipoRepuestoApi> listApi = new ArrayList<>();

		List<SmparepTipoRepuesto> list = tipoRepuestoRepository.findAllByOrderByNombreAsc();
		
		for(SmparepTipoRepuesto tipoRepuesto: list){
			listApi.add(RepuestosModelApiUtil.bindSmparepTipoRepuestoDb2Api(tipoRepuesto));
		}	
		

		return new SmparepTipoRepuestoListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos CategoriaTaller
	 * ******************************************************************* */

	@Autowired
	private SmparepCategoriaTallerRepository categoriaTallerRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepCategoriaTallerApi> findCategoriaTaller(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findCategoriaTaller: %s", parameter));
		
		SmparepCategoriaTaller categoriaTaller = repuestosService.getCategoriaTallerById(parameter.getData());		
		SmparepCategoriaTallerApi value = RepuestosModelApiUtil.bindSmparepCategoriaTallerDb2Api(categoriaTaller);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countCategoriaTaller(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countCategoriaTaller: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countCategoriaTaller(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepCategoriaTallerApi> findEntriesCategoriaTaller(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesCategoriaTaller: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepCategoriaTaller> list = repuestosService.findEntriesCategoriaTaller(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepCategoriaTallerApi> listApi = new ArrayList<>();
		for (SmparepCategoriaTaller itemDb : list) {
			SmparepCategoriaTallerApi itemApi = RepuestosModelApiUtil.bindSmparepCategoriaTallerDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(repuestosService.canDeleteCategoriaTaller(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveCategoriaTaller(DataParameter<SmparepCategoriaTallerApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveCategoriaTaller: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_CategoriaTaller: ***


		SmparepCategoriaTaller categoriaTaller = RepuestosModelApiUtil.bindSmparepCategoriaTallerApi2Db(parameter.getData());
		repuestosService.saveCategoriaTaller(categoriaTaller);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(categoriaTaller.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteCategoriaTaller(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteCategoriaTaller: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteCategoriaTaller(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createCategoriaTaller(SmparepCategoriaTallerCreateParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("createCategoriaTaller: %s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_CategoriaTaller: ***

		Long id = repuestosService.createCategoriaTaller(
			parameter.getCodigo()
			, parameter.getDescripcion()
		);
		return new IdResponse(id, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}


	@Override
	public SmparepCategoriaTallerListResponse findAllCategoriaTaller(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllCategoriaTaller: %s", parameter));
		
		List<SmparepCategoriaTallerApi> listApi = new ArrayList<>();

		List<SmparepCategoriaTaller> list = categoriaTallerRepository.findAllByOrderByCodigoAsc();
		
		for(SmparepCategoriaTaller categoriaTaller: list){
			listApi.add(RepuestosModelApiUtil.bindSmparepCategoriaTallerDb2Api(categoriaTaller));
		}	
		

		return new SmparepCategoriaTallerListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */

	@Autowired
	private SmparepMarcaRepository marcaRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepMarcaApi> findMarca(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findMarca: %s", parameter));
		
		SmparepMarca marca = repuestosService.getMarcaById(parameter.getData());		
		SmparepMarcaApi value = RepuestosModelApiUtil.bindSmparepMarcaDb2Api(marca);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countMarca(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countMarca: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countMarca(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepMarcaApi> findEntriesMarca(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesMarca: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepMarca> list = repuestosService.findEntriesMarca(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepMarcaApi> listApi = new ArrayList<>();
		for (SmparepMarca itemDb : list) {
			SmparepMarcaApi itemApi = RepuestosModelApiUtil.bindSmparepMarcaDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(repuestosService.canDeleteMarca(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveMarca(DataParameter<SmparepMarcaApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveMarca: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Marca: ***


		SmparepMarca marca = RepuestosModelApiUtil.bindSmparepMarcaApi2Db(parameter.getData());
		repuestosService.saveMarca(marca);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(marca.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteMarca(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteMarca: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteMarca(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmparepMarcaListResponse findAllMarca(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllMarca: %s", parameter));
		
		List<SmparepMarcaApi> listApi = new ArrayList<>();

		List<SmparepMarca> list = marcaRepository.findAllByOrderByNombreAsc();
		
		for(SmparepMarca marca: list){
			listApi.add(RepuestosModelApiUtil.bindSmparepMarcaDb2Api(marca));
		}	
		

		return new SmparepMarcaListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos Serie
	 * ******************************************************************* */

	@Autowired
	private SmparepSerieRepository serieRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepSerieApi> findSerie(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findSerie: %s", parameter));
		
		SmparepSerie serie = repuestosService.getSerieById(parameter.getData());		
		SmparepSerieApi value = RepuestosModelApiUtil.bindSmparepSerieDb2Api(serie);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countSerie(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countSerie: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countSerie(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepSerieApi> findEntriesSerie(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesSerie: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepSerie> list = repuestosService.findEntriesSerie(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepSerieApi> listApi = new ArrayList<>();
		for (SmparepSerie itemDb : list) {
			SmparepSerieApi itemApi = RepuestosModelApiUtil.bindSmparepSerieDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(repuestosService.canDeleteSerie(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSerie: ***
		//Collections.sort(listApi, Comparator.comparing(SmparepSerieApi::getNombre));
		listApi.sort(Comparator.comparing(SmparepSerieApi::getNombre));
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveSerie(DataParameter<SmparepSerieApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveSerie: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Serie: ***


		SmparepSerie serie = RepuestosModelApiUtil.bindSmparepSerieApi2Db(parameter.getData());
		repuestosService.saveSerie(serie);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(serie.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteSerie(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteSerie: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteSerie(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos TipoVehiculo
	 * ******************************************************************* */

	@Autowired
	private SmparepTipoVehiculoRepository tipoVehiculoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepTipoVehiculoApi> findTipoVehiculo(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findTipoVehiculo: %s", parameter));
		
		SmparepTipoVehiculo tipoVehiculo = repuestosService.getTipoVehiculoById(parameter.getData());		
		SmparepTipoVehiculoApi value = RepuestosModelApiUtil.bindSmparepTipoVehiculoDb2Api(tipoVehiculo);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countTipoVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countTipoVehiculo(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTipoVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepTipoVehiculo> list = repuestosService.findEntriesTipoVehiculo(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepTipoVehiculoApi> listApi = new ArrayList<>();
		for (SmparepTipoVehiculo itemDb : list) {
			SmparepTipoVehiculoApi itemApi = RepuestosModelApiUtil.bindSmparepTipoVehiculoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(repuestosService.canDeleteTipoVehiculo(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveTipoVehiculo(DataParameter<SmparepTipoVehiculoApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveTipoVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_TipoVehiculo: ***


		SmparepTipoVehiculo tipoVehiculo = RepuestosModelApiUtil.bindSmparepTipoVehiculoApi2Db(parameter.getData());
		repuestosService.saveTipoVehiculo(tipoVehiculo);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(tipoVehiculo.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteTipoVehiculo(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteTipoVehiculo: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteTipoVehiculo(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmparepTipoVehiculoListResponse findAllTipoVehiculo(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllTipoVehiculo: %s", parameter));
		
		List<SmparepTipoVehiculoApi> listApi = new ArrayList<>();

		List<SmparepTipoVehiculo> list = tipoVehiculoRepository.findAllByOrderByCodigoAsc();
		
		for(SmparepTipoVehiculo tipoVehiculo: list){
			listApi.add(RepuestosModelApiUtil.bindSmparepTipoVehiculoDb2Api(tipoVehiculo));
		}	
		

		return new SmparepTipoVehiculoListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */

	@Autowired
	private SmparepRepuestoRepository repuestoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepRepuestoApi> findRepuesto(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findRepuesto: %s", parameter));
		
		SmparepRepuesto repuesto = repuestosService.getRepuestoById(parameter.getData());		
		SmparepRepuestoApi value = RepuestosModelApiUtil.bindSmparepRepuestoDb2Api(repuesto);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countRepuesto(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countRepuesto: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countRepuesto(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepRepuestoApi> findEntriesRepuesto(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesRepuesto: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepRepuesto> list = repuestosService.findEntriesRepuesto(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepRepuestoApi> listApi = new ArrayList<>();
		for (SmparepRepuesto itemDb : list) {
			SmparepRepuestoApi itemApi = RepuestosModelApiUtil.bindSmparepRepuestoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(repuestosService.canDeleteRepuesto(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveRepuesto(DataParameter<SmparepRepuestoApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveRepuesto: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Repuesto: ***
		
		//Carga valor inicial para auditoria
		SmparepRepuestoApi initialValue = null;
		if(parameter.getData() != null && parameter.getData().getId() != null) {
			initialValue = RepuestosModelApiUtil.bindSmparepRepuestoDb2Api(repuestosService.getRepuestoById(parameter.getData().getId()));
		}


		SmparepRepuesto repuesto = RepuestosModelApiUtil.bindSmparepRepuestoApi2Db(parameter.getData());
		repuestosService.saveRepuesto(repuesto);
		
		//Auditoria cambio servicio
		if(initialValue != null && 
				(!initialValue.getPrecioUnidad().equals(repuesto.getPrecioUnidad()) ||
				 !initialValue.getPorcentajeIva().equals(repuesto.getPorcentajeIva()) ||
				 !initialValue.getPeriodoGarantia().equals(repuesto.getPeriodoGarantia()) ||
				 !initialValue.getAprobado().equals(repuesto.getAprobado())
				)) {
			SmpasegAuditoriaUsuariosCreateParameter auditoriaUsuariosCreateParameter= new SmpasegAuditoriaUsuariosCreateParameter();
			auditoriaUsuariosCreateParameter.setHeader(parameter.getHeader());
			auditoriaUsuariosCreateParameter.setAccion(SmpasegAccionApi.CAMBIO);
			String detalle="Se cambia valor repuesto: "+repuesto.getCodigo()+" ["+repuesto.getId()+"]: ";
			detalle+="Valores iniciales (Precio, IVA, Garantia): "+initialValue.getPrecioUnidad()+", "+initialValue.getPorcentajeIva()+", "+initialValue.getPeriodoGarantia();
			detalle+=", Valores nuevos: "+repuesto.getPrecioUnidad()+", "+repuesto.getPorcentajeIva()+", "+repuesto.getPeriodoGarantia();
			detalle+=", Estado aprobacion inicial: "+initialValue.getAprobado()+", Estado aprobacion Nuevo: "+repuesto.getAprobado();
			auditoriaUsuariosCreateParameter.setDetalle(detalle);
			seguridadClient.createAuditoriaUsuarios(auditoriaUsuariosCreateParameter);			
		}
		
		//Auditoria Nuevo registro
		if(parameter.getData().getId()==null) {
			SmpasegAuditoriaUsuariosCreateParameter auditoriaUsuariosCreateParameter= new SmpasegAuditoriaUsuariosCreateParameter();
			auditoriaUsuariosCreateParameter.setHeader(parameter.getHeader());
			auditoriaUsuariosCreateParameter.setAccion(SmpasegAccionApi.NUEVO);
			String detalle="Se crea repuesto: "+repuesto.getCodigo()+" ["+repuesto.getId()+"]: , Es aprobado: "+repuesto.getAprobado();
			auditoriaUsuariosCreateParameter.setDetalle(detalle);
			seguridadClient.createAuditoriaUsuarios(auditoriaUsuariosCreateParameter);				
		}			
		

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(repuesto.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteRepuesto(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteRepuesto: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteRepuesto(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo
	 * ******************************************************************* */

	@Autowired
	private SmparepRepuestosPorTipoVehiculoRepository repuestosPorTipoVehiculoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepRepuestosPorTipoVehiculoApi> findRepuestosPorTipoVehiculo(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findRepuestosPorTipoVehiculo: %s", parameter));
		
		SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo = repuestosService.getRepuestosPorTipoVehiculoById(parameter.getData());		
		SmparepRepuestosPorTipoVehiculoApi value = RepuestosModelApiUtil.bindSmparepRepuestosPorTipoVehiculoDb2Api(repuestosPorTipoVehiculo);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countRepuestosPorTipoVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countRepuestosPorTipoVehiculo(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesRepuestosPorTipoVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepRepuestosPorTipoVehiculo> list = repuestosService.findEntriesRepuestosPorTipoVehiculo(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepRepuestosPorTipoVehiculoApi> listApi = new ArrayList<>();
		for (SmparepRepuestosPorTipoVehiculo itemDb : list) {
			SmparepRepuestosPorTipoVehiculoApi itemApi = RepuestosModelApiUtil.bindSmparepRepuestosPorTipoVehiculoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(repuestosService.canDeleteRepuestosPorTipoVehiculo(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveRepuestosPorTipoVehiculo(DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveRepuestosPorTipoVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_RepuestosPorTipoVehiculo: ***


		SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo = RepuestosModelApiUtil.bindSmparepRepuestosPorTipoVehiculoApi2Db(parameter.getData());
		repuestosService.saveRepuestosPorTipoVehiculo(repuestosPorTipoVehiculo);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(repuestosPorTipoVehiculo.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteRepuestosPorTipoVehiculo(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteRepuestosPorTipoVehiculo: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteRepuestosPorTipoVehiculo(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos Servicio
	 * ******************************************************************* */

	@Autowired
	private SmparepServicioRepository servicioRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepServicioApi> findServicio(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findServicio: %s", parameter));
		
		SmparepServicio servicio = repuestosService.getServicioById(parameter.getData());		
		SmparepServicioApi value = RepuestosModelApiUtil.bindSmparepServicioDb2Api(servicio);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countServicio(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countServicio: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countServicio(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepServicioApi> findEntriesServicio(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesServicio: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepServicio> list = repuestosService.findEntriesServicio(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepServicioApi> listApi = new ArrayList<>();
		for (SmparepServicio itemDb : list) {
			SmparepServicioApi itemApi = RepuestosModelApiUtil.bindSmparepServicioDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(repuestosService.canDeleteServicio(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveServicio(DataParameter<SmparepServicioApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveServicio: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Servicio: ***
		
		//Carga valor inicial para auditoria
		SmparepServicioApi initialValue = null;
		if(parameter.getData() != null && parameter.getData().getId() != null) {
			initialValue = RepuestosModelApiUtil.bindSmparepServicioDb2Api(repuestosService.getServicioById(parameter.getData().getId()));
		}


		SmparepServicio servicio = RepuestosModelApiUtil.bindSmparepServicioApi2Db(parameter.getData());
		repuestosService.saveServicio(servicio);	
		
		//Auditoria cambio registro
		if(initialValue != null && 
				(!initialValue.getPrecio().equals(servicio.getPrecio()) ||
				 !initialValue.getPorcentajeIva().equals(servicio.getPorcentajeIva()) ||
				 !initialValue.getAprobado().equals(servicio.getAprobado())
				)) {
			SmpasegAuditoriaUsuariosCreateParameter auditoriaUsuariosCreateParameter= new SmpasegAuditoriaUsuariosCreateParameter();
			auditoriaUsuariosCreateParameter.setHeader(parameter.getHeader());
			auditoriaUsuariosCreateParameter.setAccion(SmpasegAccionApi.CAMBIO);
			String detalle="Se cambia valor servicio: "+servicio.getCodigo()+" ["+servicio.getId()+"]: ";
			detalle+="Valores iniciales (Precio, IVA): "+initialValue.getPrecio()+", "+initialValue.getPorcentajeIva();
			detalle+=", Valores nuevos: "+servicio.getPrecio()+", "+servicio.getPorcentajeIva();
			detalle+=", Estado aprobacion inicial: "+initialValue.getAprobado()+", Estado aprobacion Nuevo: "+servicio.getAprobado();
			auditoriaUsuariosCreateParameter.setDetalle(detalle);
			seguridadClient.createAuditoriaUsuarios(auditoriaUsuariosCreateParameter);			
		}	
		
		//Auditoria Nuevo registro
		if(parameter.getData().getId()==null) {
			SmpasegAuditoriaUsuariosCreateParameter auditoriaUsuariosCreateParameter= new SmpasegAuditoriaUsuariosCreateParameter();
			auditoriaUsuariosCreateParameter.setHeader(parameter.getHeader());
			auditoriaUsuariosCreateParameter.setAccion(SmpasegAccionApi.NUEVO);
			String detalle="Se crea servicio: "+servicio.getCodigo()+" ["+servicio.getId()+"]: Es aprobado: "+servicio.getAprobado();
			auditoriaUsuariosCreateParameter.setDetalle(detalle);
			seguridadClient.createAuditoriaUsuarios(auditoriaUsuariosCreateParameter);				
		}	
		
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(servicio.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteServicio(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteServicio: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteServicio(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo
	 * ******************************************************************* */

	@Autowired
	private SmparepServiciosPorTipoVehiculoRepository serviciosPorTipoVehiculoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepServiciosPorTipoVehiculoApi> findServiciosPorTipoVehiculo(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findServiciosPorTipoVehiculo: %s", parameter));
		
		SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo = repuestosService.getServiciosPorTipoVehiculoById(parameter.getData());		
		SmparepServiciosPorTipoVehiculoApi value = RepuestosModelApiUtil.bindSmparepServiciosPorTipoVehiculoDb2Api(serviciosPorTipoVehiculo);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countServiciosPorTipoVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countServiciosPorTipoVehiculo(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesServiciosPorTipoVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepServiciosPorTipoVehiculo> list = repuestosService.findEntriesServiciosPorTipoVehiculo(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepServiciosPorTipoVehiculoApi> listApi = new ArrayList<>();
		for (SmparepServiciosPorTipoVehiculo itemDb : list) {
			SmparepServiciosPorTipoVehiculoApi itemApi = RepuestosModelApiUtil.bindSmparepServiciosPorTipoVehiculoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(repuestosService.canDeleteServiciosPorTipoVehiculo(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveServiciosPorTipoVehiculo(DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveServiciosPorTipoVehiculo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_ServiciosPorTipoVehiculo: ***


		SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo = RepuestosModelApiUtil.bindSmparepServiciosPorTipoVehiculoApi2Db(parameter.getData());
		repuestosService.saveServiciosPorTipoVehiculo(serviciosPorTipoVehiculo);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(serviciosPorTipoVehiculo.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteServiciosPorTipoVehiculo(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteServiciosPorTipoVehiculo: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteServiciosPorTipoVehiculo(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	@Override
	public SmparepRepuestoListResponse buscarRepuesto(BuscarRepuestoParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("buscarRepuesto:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_buscarRepuesto: ***
		
		List<SmparepRepuestoApi> listApi = new ArrayList<SmparepRepuestoApi>();
		
		List<FilterItem> filterList=new ArrayList<FilterItem>();
		List<SmparepRepuesto> list = new ArrayList<SmparepRepuesto>();
		List<SmparepRepuestosPorTipoVehiculo> listPorTipo = new ArrayList<SmparepRepuestosPorTipoVehiculo>();
		List<SmparepRepuestosPorTipoVehiculoApi> listApiTipo = new ArrayList<SmparepRepuestosPorTipoVehiculoApi>();
		
		
		
		if(parameter.getCategoriaTallerId()!=null) {
			//***********************************************
			// Si llega valor de categoriaTallerId, filtra por eso, no tiene en cuenta tipo de vehiculo, solo categoria
			//***********************************************
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			
			list = repuestosService.findEntriesRepuesto(filterList, parameter.getPagination());					
			for (SmparepRepuesto itemDb : list) {
				SmparepRepuestoApi itemApi = RepuestosModelApiUtil.bindSmparepRepuestoDb2Api(itemDb);		
				listApi.add(itemApi);
			}				
		}else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null) && (parameter.getMarcaId() == null && parameter.getSerieId() == null && parameter.getTipoCombustible() == null && parameter.getClase()== null )) {
			logger.debug("buscarRepuesto:Entra en el if "+parameter);
			
			if(parameter.getFiltro() != null) filterList.add(FindEntriesUtil.getFilterItemCommonFilter(parameter.getFiltro()));
			if(parameter.getSistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.REPUESTO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
			
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			
			list = repuestosService.findEntriesRepuesto(filterList, parameter.getPagination());
		
		
		for (SmparepRepuesto itemDb : list) {
			SmparepRepuestoApi itemApi = RepuestosModelApiUtil.bindSmparepRepuestoDb2Api(itemDb);		
			listApi.add(itemApi);
			}	
		}else if((parameter.getSubsistemaId() == null && parameter.getSistemaId() ==null  && parameter.getFiltro() ==null) && (parameter.getMarcaId() != null || parameter.getSerieId() != null || parameter.getTipoCombustible() != null || parameter.getClase()!= null )) {
			logger.debug("buscarRepuesto:Entra en el else if "+parameter);
			if(parameter.getMarcaId() != null)
					filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				if(parameter.getSerieId() != null)
					filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
//				if(parameter.getTipoCombustible() != null)
//					filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//				if(parameter.getClase() != null)
//					filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
				filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
				//Filtro para categoriaTaller
				if(parameter.getCategoriaTallerId()==null) {
					filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
				}else {
					filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				}
				
				listPorTipo = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList, parameter.getPagination());
				for (SmparepRepuestosPorTipoVehiculo itemDb2 : listPorTipo) {
					SmparepRepuestosPorTipoVehiculoApi itemApi2 = RepuestosModelApiUtil.bindSmparepRepuestosPorTipoVehiculoDb2Api(itemDb2);		
					listApiTipo.add(itemApi2);
					}
				
				for (int i=0; i<listApiTipo.size();i++) {
					SmparepRepuestoApi repuesto = listApiTipo.get(i).getRepuesto();
					listApi.add(repuesto);
					}	
			
		}else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null || parameter.getFiltro() !=null) && (parameter.getMarcaId() != null && parameter.getClase()!= null )) {
			
			logger.debug("buscarRepuesto: Entra en el else DEL FILTRO POR DEFECTO "+parameter);
			if(parameter.getFiltro() != null) 
				filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_NOMBRE, parameter.getFiltro(), FilterConditionStringEnum.FIRST_CONTAINS));
			if(parameter.getSistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getMarcaId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getSerieId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getTipoCombustible() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getClase() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			if(parameter.getClase() != null && !parameter.getClase().equals(""))
				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
		
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			
			listPorTipo = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList, parameter.getPagination());
			for (SmparepRepuestosPorTipoVehiculo itemDb2 : listPorTipo) {
				SmparepRepuestosPorTipoVehiculoApi itemApi2 = RepuestosModelApiUtil.bindSmparepRepuestosPorTipoVehiculoDb2Api(itemDb2);		
				listApiTipo.add(itemApi2);
				}
			
			for (int i=0; i<listApiTipo.size();i++) {
				SmparepRepuestoApi repuesto = listApiTipo.get(i).getRepuesto();
				listApi.add(repuesto);
				}	
			
		}else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null || parameter.getFiltro() !=null) && (parameter.getMarcaId() == null && parameter.getSerieId() == null )) {
			logger.debug("buscarRepuesto: Entra en el else if donde marcaId y SerieId son nulos. "+parameter);
			listApi = new ArrayList<SmparepRepuestoApi>();
		
		}		
		else {
			
			logger.debug("buscarRepuesto: Entra en el else final "+parameter);
			if(parameter.getFiltro() != null) 
				filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CODIGO, parameter.getFiltro(), FilterConditionStringEnum.FIRST_CONTAINS));
			if(parameter.getSistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getMarcaId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getSerieId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getTipoCombustible() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getClase() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
			
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			
			listPorTipo = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList, parameter.getPagination());
			for (SmparepRepuestosPorTipoVehiculo itemDb2 : listPorTipo) {
				SmparepRepuestosPorTipoVehiculoApi itemApi2 = RepuestosModelApiUtil.bindSmparepRepuestosPorTipoVehiculoDb2Api(itemDb2);		
				listApiTipo.add(itemApi2);
				}
			
			for (int i=0; i<listApiTipo.size();i++) {
				SmparepRepuestoApi repuesto = listApiTipo.get(i).getRepuesto();
				listApi.add(repuesto);
				}	
			
		}
			
	
		return new SmparepRepuestoListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public IntegerResponse countBuscarRepuesto(BuscarRepuestoParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countBuscarRepuesto:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_countBuscarRepuesto: ***
		List<FilterItem> filterList=new ArrayList<FilterItem>();
		Integer count =0;
		
		if(parameter.getCategoriaTallerId()!=null) {
			//***********************************************
			// Si llega valor de categoriaTallerId, filtra por eso, no tiene en cuenta tipo de vehiculo, solo categoria
			//***********************************************
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			
			count = repuestosService.countRepuesto(filterList);			
		}else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null) && (parameter.getMarcaId() == null && parameter.getSerieId() == null && parameter.getTipoCombustible() == null && parameter.getClase()== null )) {
			logger.debug("countBuscarRepuesto en el if  "+parameter);
			
			if(parameter.getFiltro() != null) filterList.add(FindEntriesUtil.getFilterItemCommonFilter(parameter.getFiltro()));
			if(parameter.getSistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.REPUESTO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
			
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			count = repuestosService.countRepuesto(filterList);
			
		}else if((parameter.getSubsistemaId() == null && parameter.getSistemaId() ==null && parameter.getFiltro() ==null) && (parameter.getMarcaId() != null || parameter.getSerieId() != null || parameter.getTipoCombustible() != null || parameter.getClase()!= null )) {
			logger.debug("countBuscarRepuesto :Entra en el else if "+parameter);
				if(parameter.getMarcaId() != null)
					filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				if(parameter.getSerieId() != null)
					filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
//				if(parameter.getTipoCombustible() != null)
//					filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//				if(parameter.getClase() != null)
//					filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//				
				filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
				//Filtro para categoriaTaller
				if(parameter.getCategoriaTallerId()==null) {
					filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
				}else {
					filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				}
				
				count = repuestosService.countRepuestosPorTipoVehiculo(filterList);
		}else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null || parameter.getFiltro() !=null) && (parameter.getMarcaId() != null && parameter.getClase()!= null )) {
			
			logger.debug("CountRepuesto: Entra en el else DEL FILTRO POR DEFECTO "+parameter);
			if(parameter.getFiltro() != null) 
				filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_NOMBRE, parameter.getFiltro(), FilterConditionStringEnum.FIRST_CONTAINS));
			if(parameter.getSistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getMarcaId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getSerieId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getTipoCombustible() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getClase() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			
			if(parameter.getClase() != null && !parameter.getClase().equals(""))
				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
		
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
			
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			count = repuestosService.countRepuestosPorTipoVehiculo(filterList);
						
		}
		else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null || parameter.getFiltro() !=null) && (parameter.getMarcaId() == null && parameter.getSerieId() == null )) {
			logger.debug("CountRepuesto: Entra en el else if donde marcaId y SerieId son nulos. "+parameter);
			count = 0;
		
		}	
		else {
			
			logger.debug("countBuscarRepuesto: Entra en el else final "+parameter);
			if(parameter.getFiltro() != null) 
				filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, parameter.getFiltro(), FilterConditionStringEnum.FIRST_CONTAINS));
			if(parameter.getSistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getMarcaId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getSerieId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getTipoCombustible() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getClase() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
			count = repuestosService.countRepuestosPorTipoVehiculo(filterList);
		}
		
		
	
	logger.debug("countBuscarRepuesto:final "+count);
	return new IntegerResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmparepServicioListResponse buscarServicio(BuscarServicioParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("buscarServicio:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_buscarServicio: ***
		
		List<SmparepServicioApi> listApi = new ArrayList<SmparepServicioApi>();
		
		List<FilterItem> filterList=new ArrayList<FilterItem>();
		List<SmparepServicio> list = new ArrayList<SmparepServicio>();
		List<SmparepServiciosPorTipoVehiculo> listPorTipo = new ArrayList<SmparepServiciosPorTipoVehiculo>();
		List<SmparepServiciosPorTipoVehiculoApi> listApiTipo = new ArrayList<SmparepServiciosPorTipoVehiculoApi>();
		
		
		if(parameter.getCategoriaTallerId()!=null) {
			//***********************************************
			// Si llega valor de categoriaTallerId, filtra por eso, no tiene en cuenta tipo de vehiculo, solo categoria
			//***********************************************
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			
			list = repuestosService.findEntriesServicio(filterList, parameter.getPagination());
						
			for (SmparepServicio itemDb : list) {
				SmparepServicioApi itemApi = RepuestosModelApiUtil.bindSmparepServicioDb2Api(itemDb);		
				listApi.add(itemApi);
			}				
		}else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null) && (parameter.getMarcaId() == null && parameter.getSerieId() == null && parameter.getTipoCombustible() == null && parameter.getClase()== null )) {
			logger.debug("buscarServicio en el if "+parameter);
			
			if(parameter.getFiltro() != null) filterList.add(FindEntriesUtil.getFilterItemCommonFilter(parameter.getFiltro()));
			if(parameter.getSistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.SERVICIO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
			
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			list = repuestosService.findEntriesServicio(filterList, parameter.getPagination());
		
		
			for (SmparepServicio itemDb : list) {
				SmparepServicioApi itemApi = RepuestosModelApiUtil.bindSmparepServicioDb2Api(itemDb);		
				listApi.add(itemApi);
			}	
		}else if((parameter.getSubsistemaId() == null && parameter.getSistemaId() ==null  && parameter.getFiltro() ==null) && (parameter.getMarcaId() != null || parameter.getSerieId() != null || parameter.getTipoCombustible() != null || parameter.getClase()!= null )) {
			logger.debug("buscarServicio :Entra en el else if "+parameter);
			if(parameter.getMarcaId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getSerieId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));

			//TODO se deja busqueda solo por marca y serie, se deberia controlar en web o de una manera mejor a poner este comentario
//			if(parameter.getTipoCombustible() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getClase() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
			
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			
			
			listPorTipo = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList, parameter.getPagination());
				for (SmparepServiciosPorTipoVehiculo itemDb2 : listPorTipo) {
					SmparepServiciosPorTipoVehiculoApi itemApi2 = RepuestosModelApiUtil.bindSmparepServiciosPorTipoVehiculoDb2Api(itemDb2);		
					listApiTipo.add(itemApi2);
					}
				
				for (int i=0; i<listApiTipo.size();i++) {
					SmparepServicioApi servicio = listApiTipo.get(i).getServicio();
					listApi.add(servicio);
					}	
			
		}else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null || parameter.getFiltro() !=null) && (parameter.getMarcaId() != null && parameter.getClase()!= null )) {
			
			logger.debug("buscarServicio: Entra en el else DEL FILTRO POR DEFECTO "+parameter);
			if(parameter.getFiltro() != null) 
				filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE, parameter.getFiltro(), FilterConditionStringEnum.FIRST_CONTAINS));
			if(parameter.getSistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getMarcaId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getSerieId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getTipoCombustible() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getClase() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			
			listPorTipo = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList, parameter.getPagination());
			for (SmparepServiciosPorTipoVehiculo itemDb2 : listPorTipo) {
				SmparepServiciosPorTipoVehiculoApi itemApi2 = RepuestosModelApiUtil.bindSmparepServiciosPorTipoVehiculoDb2Api(itemDb2);		
				listApiTipo.add(itemApi2);
				}
			
			for (int i=0; i<listApiTipo.size();i++) {
				SmparepServicioApi servicio = listApiTipo.get(i).getServicio();
				listApi.add(servicio);
				}	
			
		}else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null || parameter.getFiltro() !=null) && (parameter.getMarcaId() == null && parameter.getSerieId() == null )) {
			logger.debug("buscarServicio: Entra en el else if donde marcaId y SerieId son nulos. "+parameter);
			listApi = new ArrayList<SmparepServicioApi>();
		
		}else {
			
			logger.debug("buscarServicio: Entra en el else final "+parameter);
			if(parameter.getFiltro() != null) 
				filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE, parameter.getFiltro(), FilterConditionStringEnum.FIRST_CONTAINS));
			if(parameter.getSistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getMarcaId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getSerieId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getTipoCombustible() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getClase() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));

			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			listPorTipo = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList, parameter.getPagination());
			for (SmparepServiciosPorTipoVehiculo itemDb2 : listPorTipo) {
				SmparepServiciosPorTipoVehiculoApi itemApi2 = RepuestosModelApiUtil.bindSmparepServiciosPorTipoVehiculoDb2Api(itemDb2);		
				listApiTipo.add(itemApi2);
				}
			
			for (int i=0; i<listApiTipo.size();i++) {
				SmparepServicioApi servicio = listApiTipo.get(i).getServicio();
				listApi.add(servicio);
				}	
			
		}
		
		return new SmparepServicioListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public IntegerResponse countBuscarServicio(BuscarServicioParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countBuscarServicio:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_countBuscarServicio: ***
		List<FilterItem> filterList=new ArrayList<FilterItem>();
		Integer count =0;
		
		if(parameter.getCategoriaTallerId()!=null) {
			//***********************************************
			// Si llega valor de categoriaTallerId, filtra por eso, no tiene en cuenta tipo de vehiculo, solo categoria
			//***********************************************
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			
			count = repuestosService.countServicio(filterList);
		}else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null) && (parameter.getMarcaId() == null && parameter.getSerieId() == null && parameter.getTipoCombustible() == null && parameter.getClase()== null )) {
			logger.debug("countBuscarServicio en el if  "+parameter);
			
			if(parameter.getFiltro() != null) filterList.add(FindEntriesUtil.getFilterItemCommonFilter(parameter.getFiltro()));
			if(parameter.getSistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			count = repuestosService.countServicio(filterList);
			
		}else if((parameter.getSubsistemaId() == null && parameter.getSistemaId() ==null && parameter.getFiltro() ==null) && (parameter.getMarcaId() != null || parameter.getSerieId() != null || parameter.getTipoCombustible() != null || parameter.getClase()!= null )) {
			logger.debug("countBuscarServicio :Entra en el else if "+parameter);
			if(parameter.getMarcaId() != null)
					filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
				if(parameter.getSerieId() != null)
					filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
//				if(parameter.getTipoCombustible() != null)
//					filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//				if(parameter.getClase() != null)
//					filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
				
				filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
				count = repuestosService.countServiciosPorTipoVehiculo(filterList);
		}else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null || parameter.getFiltro() !=null) && (parameter.getMarcaId() != null && parameter.getClase()!= null )) {
			
			logger.debug("countBuscarServicio: Entra en el else DEL FILTRO POR DEFECTO "+parameter);
			if(parameter.getFiltro() != null) 
				filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE, parameter.getFiltro(), FilterConditionStringEnum.FIRST_CONTAINS));
			if(parameter.getSistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getMarcaId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getSerieId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getTipoCombustible() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getClase() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
			
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			count = repuestosService.countServiciosPorTipoVehiculo(filterList);
						
		}else if((parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null || parameter.getFiltro() !=null) && (parameter.getMarcaId() == null && parameter.getSerieId() == null )) {
			logger.debug("countBuscarServicio: Entra en el else if donde marcaId y SerieId son nulos. "+parameter);
			count = 0;
		
		}
		else {
			
			logger.debug("countBuscarServicio: Entra en el else final "+parameter);
			if(parameter.getFiltro() != null) 
				filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE, parameter.getFiltro(), FilterConditionStringEnum.FIRST_CONTAINS));
			if(parameter.getSistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
			if(parameter.getSubsistemaId() != null) 
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getMarcaId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getSerieId() != null)
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getTipoCombustible() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE, parameter.getTipoCombustible(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
//			if(parameter.getClase() != null)
//				filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE, parameter.getClase(), FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_APROBADO, true , FilterConditionBooleanEnum.FIRST_EQUAL));
			
			//Filtro para categoriaTaller
			if(parameter.getCategoriaTallerId()==null) {
				filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			}else {
				filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER, parameter.getCategoriaTallerId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			}
			count = repuestosService.countServiciosPorTipoVehiculo(filterList);
		}
		
		
	
	logger.debug("countBuscarServicio :final "+count);

return new IntegerResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmparepServicioResponse getServicioPorCodigo(StringParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("getServicioPorCodigo:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getServicioPorCodigo: ***
		SmparepServicio servicio =servicioRepository.findByCodigo(parameter.getData().toString());
		SmparepServicioApi value = RepuestosModelApiUtil.bindSmparepServicioDb2Api(servicio);

return new SmparepServicioResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmparepSerieListResponse buscarSeriesPorMarca(BuscarSeriesPorMarcaParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("buscarSeriesPorMarca:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_buscarSeriesPorMarca: ***
		
		
		//Filtros opcionales por marca y por texto
		List<FilterItem> filterList = new ArrayList<FilterItem>();
		if(parameter.getMarcaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERIE_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
		if(parameter.getFiltro() != null) filterList.add(FindEntriesUtil.getFilterItemCommonFilter(parameter.getFiltro()));
		
		//Paginacion Maximo 1000 registros, ordena por campo
		SmPagination pagination = FindEntriesUtil.getPagination(1000);
		String[] sortField = { "nombre" };
		pagination.setSortField(sortField);
		List<SmparepSerie> list = repuestosService.findEntriesSerie(filterList , pagination);

		//Agrega canDelete a POJO
		List<SmparepSerieApi> listApi = new ArrayList<SmparepSerieApi>();
		for (SmparepSerie itemDb : list) {
			SmparepSerieApi itemApi = RepuestosModelApiUtil.bindSmparepSerieDb2Api(itemDb);		
			listApi.add(itemApi);
		}
		return new SmparepSerieListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmparepSubsistemaListResponse buscarSubsistemaPorSistema(BuscarSubsistemaPorSistemaParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("buscarSubsistemaPorSistema:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_buscarSubsistemaPorSistema: ***

return new SmparepSubsistemaListResponse(null, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmparepRepuestoResponse getRepuestoPorCodigo(StringParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("getRepuestoPorCodigo:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getRepuestoPorCodigo: ***
		
		SmparepRepuesto repuesto =repuestoRepository.findByCodigo(parameter.getData().toString());
		SmparepRepuestoApi value = RepuestosModelApiUtil.bindSmparepRepuestoDb2Api(repuesto);
return new SmparepRepuestoResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	@Async
	@Override
	public SmBaseResponse loadInitData(StringParameter parameter)  throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("loadInitData: %s", parameter));	
		
		if(Boolean.FALSE.equals(repuestosCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadInitData: ***

		//TODO
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Async
	@Override
	public SmBaseResponse processTask(StringParameter parameter) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("processTask: %s", parameter));
				
		if(Boolean.FALSE.equals(repuestosCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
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
			map.put("coreName", repuestosCoreConfig.getCoreName());
			map.put("coreVersion", repuestosCoreConfig.getCoreVersion());
			map.put("loadTestData", repuestosCoreConfig.getLoadTestData());
			map.put("systemUserId", repuestosCoreConfig.getSystemUserId());
			map.put("systemUserName", repuestosCoreConfig.getSystemUserName());
			map.put("multitenantMode", repuestosCoreConfig.getMultiTenantMode());			
			map.put("tenantId", repuestosCoreConfig.getTenantId());
			map.put("tenantSmForced", repuestosCoreConfig.getTenantSmForced());	
		}else
		if(ManagerGetOptions.STATUS.name().equals(option)) {			
			map.put("coreName", repuestosCoreConfig.getCoreName());
			map.put("enable", repuestosCoreConfig.getCoreEnable());
			map.put("dataRepoEnable", repuestosCoreConfig.getDatarepoEnable());	
		}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerGet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return JsonUtil.mapObjects2Json(map);
	}

	@Override
	public void smManagerSet(ManagerParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("smManagerSet: %s", parameter));

		if(ManagerSetOptions.SET_VAL.name().equals(parameter.getAction())) {				
			repuestosCoreConfig.setMultiTenantMode(Boolean.valueOf(parameter.getParameters().getOrDefault("multiTenantMode", repuestosCoreConfig.getMultiTenantMode().toString())));		
			repuestosCoreConfig.setTenantId(parameter.getParameters().getOrDefault("tenantId", repuestosCoreConfig.getTenantId()));
			repuestosCoreConfig.setTenantSmForced(Boolean.valueOf(parameter.getParameters().getOrDefault("tenantSmForced", repuestosCoreConfig.getTenantSmForced().toString())));
			repuestosCoreConfig.setSystemUserName(parameter.getParameters().getOrDefault("systemUserName", repuestosCoreConfig.getSystemUserName()));
			repuestosCoreConfig.setSystemUserId(Long.valueOf(parameter.getParameters().getOrDefault("systemUserId", repuestosCoreConfig.getSystemUserId().toString())));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerSet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		}

	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:endBussinesImpl: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
