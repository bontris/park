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
import com.ospinternational.sm.smpa.api.util.repuestos.RepuestosModelApiUtil;
import com.ospinternational.sm.smpa.core.business.RepuestosCoreBusiness;
import com.ospinternational.sm.smpa.core.config.RepuestosCoreConfig;
import com.ospinternational.sm.smpa.service.bean.repuestos.RepuestosService;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaListResponse;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSistema;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSistemaRepository;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaListResponse;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSubsistema;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSubsistemaRepository;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoListResponse;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoRepuesto;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepTipoRepuestoRepository;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaListResponse;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepMarca;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepMarcaRepository;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieListResponse;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSerie;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSerieRepository;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoVehiculo;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepTipoVehiculoRepository;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoListResponse;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuesto;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepRepuestoRepository;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuestosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepRepuestosPorTipoVehiculoRepository;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioListResponse;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServicio;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepServicioRepository;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServiciosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepServiciosPorTipoVehiculoRepository;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;

import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.smpa.api.defaults.enums.repuestos.FilterRepuestosApi;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegAccionApi;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegAuditoriaUsuariosCreateParameter;

import java.util.Set;
import java.util.HashSet;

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
		if(isDebug) logger.debug("findSistema:"+parameter);
		
		SmparepSistema sistema = repuestosService.getSistemaById(parameter.getData());		
		SmparepSistemaApi value = RepuestosModelApiUtil.bindSmparepSistemaDb2Api(sistema);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countSistema(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countSistema:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countSistema(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepSistemaApi> findEntriesSistema(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesSistema:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepSistema> list = repuestosService.findEntriesSistema(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepSistemaApi> listApi = new ArrayList<SmparepSistemaApi>();
		for (SmparepSistema itemDb : list) {
			SmparepSistemaApi itemApi = RepuestosModelApiUtil.bindSmparepSistemaDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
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
		if(isDebug) logger.debug("saveSistema:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Sistema: ***


		SmparepSistema sistema = RepuestosModelApiUtil.bindSmparepSistemaApi2Db(parameter.getData());
		repuestosService.saveSistema(sistema);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(sistema.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteSistema(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteSistema:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteSistema(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmparepSistemaListResponse findAllSistema(SmBaseParameter parameter) throws SmException {
		if(isDebug) logger.debug("findAllSistema:"+parameter);
		
		List<SmparepSistemaApi> listApi = new ArrayList<>();

		List<SmparepSistema> list = sistemaRepository.findAll();
		
		if(list != null && list.size() > 0){
			for(SmparepSistema sistema: list){
				listApi.add(RepuestosModelApiUtil.bindSmparepSistemaDb2Api(sistema));
			}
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
		if(isDebug) logger.debug("findSubsistema:"+parameter);
		
		SmparepSubsistema subsistema = repuestosService.getSubsistemaById(parameter.getData());		
		SmparepSubsistemaApi value = RepuestosModelApiUtil.bindSmparepSubsistemaDb2Api(subsistema);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countSubsistema(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countSubsistema:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countSubsistema(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepSubsistemaApi> findEntriesSubsistema(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesSubsistema:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepSubsistema> list = repuestosService.findEntriesSubsistema(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepSubsistemaApi> listApi = new ArrayList<SmparepSubsistemaApi>();
		for (SmparepSubsistema itemDb : list) {
			SmparepSubsistemaApi itemApi = RepuestosModelApiUtil.bindSmparepSubsistemaDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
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
		if(isDebug) logger.debug("saveSubsistema:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Subsistema: ***


		SmparepSubsistema subsistema = RepuestosModelApiUtil.bindSmparepSubsistemaApi2Db(parameter.getData());
		repuestosService.saveSubsistema(subsistema);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(subsistema.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteSubsistema(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteSubsistema:"+parameter);
	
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
		if(isDebug) logger.debug("findTipoRepuesto:"+parameter);
		
		SmparepTipoRepuesto tipoRepuesto = repuestosService.getTipoRepuestoById(parameter.getData());		
		SmparepTipoRepuestoApi value = RepuestosModelApiUtil.bindSmparepTipoRepuestoDb2Api(tipoRepuesto);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countTipoRepuesto(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countTipoRepuesto:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countTipoRepuesto(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesTipoRepuesto:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepTipoRepuesto> list = repuestosService.findEntriesTipoRepuesto(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepTipoRepuestoApi> listApi = new ArrayList<SmparepTipoRepuestoApi>();
		for (SmparepTipoRepuesto itemDb : list) {
			SmparepTipoRepuestoApi itemApi = RepuestosModelApiUtil.bindSmparepTipoRepuestoDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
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
		if(isDebug) logger.debug("saveTipoRepuesto:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_TipoRepuesto: ***


		SmparepTipoRepuesto tipoRepuesto = RepuestosModelApiUtil.bindSmparepTipoRepuestoApi2Db(parameter.getData());
		repuestosService.saveTipoRepuesto(tipoRepuesto);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(tipoRepuesto.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteTipoRepuesto(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteTipoRepuesto:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteTipoRepuesto(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmparepTipoRepuestoListResponse findAllTipoRepuesto(SmBaseParameter parameter) throws SmException {
		if(isDebug) logger.debug("findAllTipoRepuesto:"+parameter);
		
		List<SmparepTipoRepuestoApi> listApi = new ArrayList<>();

		List<SmparepTipoRepuesto> list = tipoRepuestoRepository.findAll();
		
		if(list != null && list.size() > 0){
			for(SmparepTipoRepuesto tipoRepuesto: list){
				listApi.add(RepuestosModelApiUtil.bindSmparepTipoRepuestoDb2Api(tipoRepuesto));
			}
		}	
		

		return new SmparepTipoRepuestoListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */

	@Autowired
	private SmparepMarcaRepository marcaRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepMarcaApi> findMarca(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findMarca:"+parameter);
		
		SmparepMarca marca = repuestosService.getMarcaById(parameter.getData());		
		SmparepMarcaApi value = RepuestosModelApiUtil.bindSmparepMarcaDb2Api(marca);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countMarca(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countMarca:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countMarca(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepMarcaApi> findEntriesMarca(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesMarca:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepMarca> list = repuestosService.findEntriesMarca(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepMarcaApi> listApi = new ArrayList<SmparepMarcaApi>();
		for (SmparepMarca itemDb : list) {
			SmparepMarcaApi itemApi = RepuestosModelApiUtil.bindSmparepMarcaDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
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
		if(isDebug) logger.debug("saveMarca:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Marca: ***


		SmparepMarca marca = RepuestosModelApiUtil.bindSmparepMarcaApi2Db(parameter.getData());
		repuestosService.saveMarca(marca);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(marca.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteMarca(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteMarca:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteMarca(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmparepMarcaListResponse findAllMarca(SmBaseParameter parameter) throws SmException {
		if(isDebug) logger.debug("findAllMarca:"+parameter);
		
		List<SmparepMarcaApi> listApi = new ArrayList<>();

		List<SmparepMarca> list = marcaRepository.findAll();
		
		if(list != null && list.size() > 0){
			for(SmparepMarca marca: list){
				listApi.add(RepuestosModelApiUtil.bindSmparepMarcaDb2Api(marca));
			}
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
		if(isDebug) logger.debug("findSerie:"+parameter);
		
		SmparepSerie serie = repuestosService.getSerieById(parameter.getData());		
		SmparepSerieApi value = RepuestosModelApiUtil.bindSmparepSerieDb2Api(serie);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countSerie(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countSerie:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countSerie(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepSerieApi> findEntriesSerie(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesSerie:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepSerie> list = repuestosService.findEntriesSerie(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepSerieApi> listApi = new ArrayList<SmparepSerieApi>();
		for (SmparepSerie itemDb : list) {
			SmparepSerieApi itemApi = RepuestosModelApiUtil.bindSmparepSerieDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(repuestosService.canDeleteSerie(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveSerie(DataParameter<SmparepSerieApi> parameter) throws SmException  {
		if(isDebug) logger.debug("saveSerie:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Serie: ***


		SmparepSerie serie = RepuestosModelApiUtil.bindSmparepSerieApi2Db(parameter.getData());
		repuestosService.saveSerie(serie);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(serie.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteSerie(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteSerie:"+parameter);
	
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
		if(isDebug) logger.debug("findTipoVehiculo:"+parameter);
		
		SmparepTipoVehiculo tipoVehiculo = repuestosService.getTipoVehiculoById(parameter.getData());		
		SmparepTipoVehiculoApi value = RepuestosModelApiUtil.bindSmparepTipoVehiculoDb2Api(tipoVehiculo);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countTipoVehiculo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countTipoVehiculo(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesTipoVehiculo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepTipoVehiculo> list = repuestosService.findEntriesTipoVehiculo(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepTipoVehiculoApi> listApi = new ArrayList<SmparepTipoVehiculoApi>();
		for (SmparepTipoVehiculo itemDb : list) {
			SmparepTipoVehiculoApi itemApi = RepuestosModelApiUtil.bindSmparepTipoVehiculoDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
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
		if(isDebug) logger.debug("saveTipoVehiculo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_TipoVehiculo: ***


		SmparepTipoVehiculo tipoVehiculo = RepuestosModelApiUtil.bindSmparepTipoVehiculoApi2Db(parameter.getData());
		repuestosService.saveTipoVehiculo(tipoVehiculo);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(tipoVehiculo.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteTipoVehiculo(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteTipoVehiculo:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteTipoVehiculo(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */

	@Autowired
	private SmparepRepuestoRepository repuestoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmparepRepuestoApi> findRepuesto(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findRepuesto:"+parameter);
		
		SmparepRepuesto repuesto = repuestosService.getRepuestoById(parameter.getData());		
		SmparepRepuestoApi value = RepuestosModelApiUtil.bindSmparepRepuestoDb2Api(repuesto);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countRepuesto(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countRepuesto:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countRepuesto(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepRepuestoApi> findEntriesRepuesto(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesRepuesto:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepRepuesto> list = repuestosService.findEntriesRepuesto(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepRepuestoApi> listApi = new ArrayList<SmparepRepuestoApi>();
		for (SmparepRepuesto itemDb : list) {
			SmparepRepuestoApi itemApi = RepuestosModelApiUtil.bindSmparepRepuestoDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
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
		if(isDebug) logger.debug("saveRepuesto:"+parameter);
		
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
				 !initialValue.getPeriodoGarantia().equals(repuesto.getPeriodoGarantia())
				)) {
			SmpasegAuditoriaUsuariosCreateParameter auditoriaUsuariosCreateParameter= new SmpasegAuditoriaUsuariosCreateParameter();
			auditoriaUsuariosCreateParameter.setHeader(parameter.getHeader());
			auditoriaUsuariosCreateParameter.setAccion(SmpasegAccionApi.CAMBIO);
			String detalle="Se cambia valor repuesto: "+repuesto.getCodigo()+" ["+repuesto.getId()+"]: ";
			detalle+="Valores iniciales (Precio, IVA, Garantia): "+initialValue.getPrecioUnidad()+", "+initialValue.getPorcentajeIva()+", "+initialValue.getPeriodoGarantia();
			detalle+=", Valores nuevos: "+repuesto.getPrecioUnidad()+", "+repuesto.getPorcentajeIva()+", "+repuesto.getPeriodoGarantia();
			auditoriaUsuariosCreateParameter.setDetalle(detalle);
			seguridadClient.createAuditoriaUsuarios(auditoriaUsuariosCreateParameter);			
		}
		
		//Auditoria Nuevo registro
		if(parameter.getData().getId()==null) {
			SmpasegAuditoriaUsuariosCreateParameter auditoriaUsuariosCreateParameter= new SmpasegAuditoriaUsuariosCreateParameter();
			auditoriaUsuariosCreateParameter.setHeader(parameter.getHeader());
			auditoriaUsuariosCreateParameter.setAccion(SmpasegAccionApi.NUEVO);
			String detalle="Se crea repuesto: "+repuesto.getCodigo()+" ["+repuesto.getId()+"]: ";
			auditoriaUsuariosCreateParameter.setDetalle(detalle);
			seguridadClient.createAuditoriaUsuarios(auditoriaUsuariosCreateParameter);				
		}			
		

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(repuesto.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteRepuesto(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteRepuesto:"+parameter);
	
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
		if(isDebug) logger.debug("findRepuestosPorTipoVehiculo:"+parameter);
		
		SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo = repuestosService.getRepuestosPorTipoVehiculoById(parameter.getData());		
		SmparepRepuestosPorTipoVehiculoApi value = RepuestosModelApiUtil.bindSmparepRepuestosPorTipoVehiculoDb2Api(repuestosPorTipoVehiculo);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countRepuestosPorTipoVehiculo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countRepuestosPorTipoVehiculo(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesRepuestosPorTipoVehiculo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepRepuestosPorTipoVehiculo> list = repuestosService.findEntriesRepuestosPorTipoVehiculo(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepRepuestosPorTipoVehiculoApi> listApi = new ArrayList<SmparepRepuestosPorTipoVehiculoApi>();
		for (SmparepRepuestosPorTipoVehiculo itemDb : list) {
			SmparepRepuestosPorTipoVehiculoApi itemApi = RepuestosModelApiUtil.bindSmparepRepuestosPorTipoVehiculoDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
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
		if(isDebug) logger.debug("saveRepuestosPorTipoVehiculo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_RepuestosPorTipoVehiculo: ***


		SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo = RepuestosModelApiUtil.bindSmparepRepuestosPorTipoVehiculoApi2Db(parameter.getData());
		repuestosService.saveRepuestosPorTipoVehiculo(repuestosPorTipoVehiculo);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(repuestosPorTipoVehiculo.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteRepuestosPorTipoVehiculo(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteRepuestosPorTipoVehiculo:"+parameter);
	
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
		if(isDebug) logger.debug("findServicio:"+parameter);
		
		SmparepServicio servicio = repuestosService.getServicioById(parameter.getData());		
		SmparepServicioApi value = RepuestosModelApiUtil.bindSmparepServicioDb2Api(servicio);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countServicio(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countServicio:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countServicio(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepServicioApi> findEntriesServicio(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesServicio:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepServicio> list = repuestosService.findEntriesServicio(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepServicioApi> listApi = new ArrayList<SmparepServicioApi>();
		for (SmparepServicio itemDb : list) {
			SmparepServicioApi itemApi = RepuestosModelApiUtil.bindSmparepServicioDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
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
		if(isDebug) logger.debug("saveServicio:"+parameter);
		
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
				 !initialValue.getPorcentajeIva().equals(servicio.getPorcentajeIva())
				)) {
			SmpasegAuditoriaUsuariosCreateParameter auditoriaUsuariosCreateParameter= new SmpasegAuditoriaUsuariosCreateParameter();
			auditoriaUsuariosCreateParameter.setHeader(parameter.getHeader());
			auditoriaUsuariosCreateParameter.setAccion(SmpasegAccionApi.CAMBIO);
			String detalle="Se cambia valor servicio: "+servicio.getCodigo()+" ["+servicio.getId()+"]: ";
			detalle+="Valores iniciales (Precio, IVA): "+initialValue.getPrecio()+", "+initialValue.getPorcentajeIva();
			detalle+=", Valores nuevos: "+servicio.getPrecio()+", "+servicio.getPorcentajeIva();
			auditoriaUsuariosCreateParameter.setDetalle(detalle);
			seguridadClient.createAuditoriaUsuarios(auditoriaUsuariosCreateParameter);			
		}	
		
		//Auditoria Nuevo registro
		if(parameter.getData().getId()==null) {
			SmpasegAuditoriaUsuariosCreateParameter auditoriaUsuariosCreateParameter= new SmpasegAuditoriaUsuariosCreateParameter();
			auditoriaUsuariosCreateParameter.setHeader(parameter.getHeader());
			auditoriaUsuariosCreateParameter.setAccion(SmpasegAccionApi.NUEVO);
			String detalle="Se crea servicio: "+servicio.getCodigo()+" ["+servicio.getId()+"]: ";
			auditoriaUsuariosCreateParameter.setDetalle(detalle);
			seguridadClient.createAuditoriaUsuarios(auditoriaUsuariosCreateParameter);				
		}	
		
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(servicio.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteServicio(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteServicio:"+parameter);
	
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
		if(isDebug) logger.debug("findServiciosPorTipoVehiculo:"+parameter);
		
		SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo = repuestosService.getServiciosPorTipoVehiculoById(parameter.getData());		
		SmparepServiciosPorTipoVehiculoApi value = RepuestosModelApiUtil.bindSmparepServiciosPorTipoVehiculoDb2Api(serviciosPorTipoVehiculo);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countServiciosPorTipoVehiculo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = repuestosService.countServiciosPorTipoVehiculo(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesServiciosPorTipoVehiculo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmparepServiciosPorTipoVehiculo> list = repuestosService.findEntriesServiciosPorTipoVehiculo(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmparepServiciosPorTipoVehiculoApi> listApi = new ArrayList<SmparepServiciosPorTipoVehiculoApi>();
		for (SmparepServiciosPorTipoVehiculo itemDb : list) {
			SmparepServiciosPorTipoVehiculoApi itemApi = RepuestosModelApiUtil.bindSmparepServiciosPorTipoVehiculoDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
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
		if(isDebug) logger.debug("saveServiciosPorTipoVehiculo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_ServiciosPorTipoVehiculo: ***


		SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo = RepuestosModelApiUtil.bindSmparepServiciosPorTipoVehiculoApi2Db(parameter.getData());
		repuestosService.saveServiciosPorTipoVehiculo(serviciosPorTipoVehiculo);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(serviciosPorTipoVehiculo.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteServiciosPorTipoVehiculo(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteServiciosPorTipoVehiculo:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		repuestosService.deleteServiciosPorTipoVehiculo(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	@Override
	public SmparepRepuestoListResponse buscarRepuesto(BuscarRepuestoParameter parameter) throws SmException {
		if(isDebug) logger.debug("buscarRepuesto:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_buscarRepuesto: ***
		
		List<FilterItem> filterList=new ArrayList<FilterItem>();
		List<SmparepRepuesto> list = new ArrayList<SmparepRepuesto>();
		if(parameter.getFiltro() != null) filterList.add(FindEntriesUtil.getFilterItemCommonFilter(parameter.getFiltro()));
		if(parameter.getSistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
		if(parameter.getSubsistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
		
		if(parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null) {
			 list = repuestosService.findEntriesRepuesto(filterList, parameter.getPagination());
		}
		//Agrega canDelete a POJO
		List<SmparepRepuestoApi> listApi = new ArrayList<SmparepRepuestoApi>();
		for (SmparepRepuesto itemDb : list) {
			SmparepRepuestoApi itemApi = RepuestosModelApiUtil.bindSmparepRepuestoDb2Api(itemDb);		
			listApi.add(itemApi);
		}	
		
		//TODO Agregar mas filtros y condicionale spara buscar por findEntriesRepuestosPorTipoVehiculo
		boolean buscarPorTipo = false;
		List<FilterItem> filterList2=new ArrayList<FilterItem>();
		if(parameter.getMarcaId() != null) {
			buscarPorTipo=true;
			filterList2.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			if(parameter.getSerieId() != null)
			filterList2.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
	
		}	
		if(buscarPorTipo) {
		List<SmparepRepuestosPorTipoVehiculo> listPorTipo = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList2, parameter.getPagination());			
		
		//Agrega canDelete a POJO
		List<SmparepRepuestosPorTipoVehiculoApi> listApiTipo = new ArrayList<SmparepRepuestosPorTipoVehiculoApi>();
			for (SmparepRepuestosPorTipoVehiculo itemDb2 : listPorTipo) {
			SmparepRepuestosPorTipoVehiculoApi itemApi2 = RepuestosModelApiUtil.bindSmparepRepuestosPorTipoVehiculoDb2Api(itemDb2);		
			listApiTipo.add(itemApi2);
			}
		
		List<SmparepRepuestoApi> listRepuestoxTipoApi = new ArrayList<SmparepRepuestoApi>();
		for (int i=0; i<listApiTipo.size();i++) {
			SmparepRepuestoApi repuesto = listApiTipo.get(i).getRepuesto();
			listRepuestoxTipoApi.add(repuesto);
			}	
	
			Set<SmparepRepuestoApi> union = new HashSet<>(listApi);
	        union.addAll(listRepuestoxTipoApi);
	        List<SmparepRepuestoApi> listCombined = new ArrayList<>(union);
	        listApi=new ArrayList<SmparepRepuestoApi>();
	        listApi=listCombined;
	}
		
		

		return new SmparepRepuestoListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmparepServicioListResponse buscarServicio(BuscarServicioParameter parameter) throws SmException {
		if(isDebug) logger.debug("buscarServicio:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_buscarServicio: ***

		List<FilterItem> filterList=new ArrayList<FilterItem>();
		List<SmparepServicio> list = new ArrayList<SmparepServicio>();
		if(parameter.getFiltro() != null) filterList.add(FindEntriesUtil.getFilterItemCommonFilter(parameter.getFiltro()));
		if(parameter.getSistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIO_SISTEMA, parameter.getSistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));		
		if(parameter.getSubsistemaId() != null) filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIO_SUBSISTEMA, parameter.getSubsistemaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
		
		if(parameter.getSubsistemaId() != null || parameter.getSistemaId() !=null) {
		list = repuestosService.findEntriesServicio(filterList, parameter.getPagination());
		}
		//Agrega canDelete a POJO
		List<SmparepServicioApi> listApi = new ArrayList<SmparepServicioApi>();
		for (SmparepServicio itemDb : list) {
			SmparepServicioApi itemApi = RepuestosModelApiUtil.bindSmparepServicioDb2Api(itemDb);		
			listApi.add(itemApi);
		}
		
		//TODO Agregar mas filtros y condicionale spara buscar por findEntriesRepuestosPorTipoVehiculo
				boolean buscarPorTipo = false;
				List<FilterItem> filterList2=new ArrayList<FilterItem>();
				if(parameter.getMarcaId() != null) {
					buscarPorTipo=true;
					filterList2.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA, parameter.getMarcaId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
					if(parameter.getSerieId() != null)
					filterList2.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE, parameter.getSerieId(), FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			
				}	
				if(buscarPorTipo) {
				List<SmparepServiciosPorTipoVehiculo> listPorTipo = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList2, parameter.getPagination());			
				
				//Agrega canDelete a POJO
				List<SmparepServiciosPorTipoVehiculoApi> listApiTipo = new ArrayList<SmparepServiciosPorTipoVehiculoApi>();
					for (SmparepServiciosPorTipoVehiculo itemDb2 : listPorTipo) {
						SmparepServiciosPorTipoVehiculoApi itemApi2 = RepuestosModelApiUtil.bindSmparepServiciosPorTipoVehiculoDb2Api(itemDb2);		
					listApiTipo.add(itemApi2);
					}
				
				List<SmparepServicioApi> listServicioxTipoApi = new ArrayList<SmparepServicioApi>();
				for (int i=0; i<listApiTipo.size();i++) {
					 SmparepServicioApi servicio = listApiTipo.get(i).getServicio();
					listServicioxTipoApi.add(servicio);
					}	
			
					Set<SmparepServicioApi> union = new HashSet<>(listApi);
			        union.addAll(listServicioxTipoApi);
			        List<SmparepServicioApi> listCombined = new ArrayList<>(union);
			        listApi=new ArrayList<SmparepServicioApi>();
			        listApi=listCombined;
			}
		
		return new SmparepServicioListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmparepRepuestoResponse getRepuestoPorCodigo(StringParameter parameter) throws SmException {
		if(isDebug) logger.debug("getRepuestoPorCodigo:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getRepuestoPorCodigo: ***
		
		SmparepRepuesto repuesto =repuestoRepository.findByCodigo(parameter.getData().toString());
		SmparepRepuestoApi value = RepuestosModelApiUtil.bindSmparepRepuestoDb2Api(repuesto);
return new SmparepRepuestoResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmparepServicioResponse getServicioPorCodigo(StringParameter parameter) throws SmException {
		if(isDebug) logger.debug("getServicioPorCodigo:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getServicioPorCodigo: ***

return new SmparepServicioResponse(null, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	@Async
	@Override
	public SmBaseResponse loadInitData(StringParameter parameter)  throws SmException, Exception{
		if(isDebug) logger.debug("loadInitData:"+parameter);
		
		if( ! repuestosCoreConfig.getTenantSmForced()) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());		
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadInitData: ***

		//TODO
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Async
	@Override
	public SmBaseResponse processTask(StringParameter parameter)  throws SmException, Exception{
		if(isDebug) logger.debug("processTask:"+parameter);
		
		if( ! repuestosCoreConfig.getTenantSmForced()) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
		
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
	public void smManagerSet(ManagerParameter parameter) throws SmException, Exception {
		if(isDebug) logger.debug("smManagerSet:"+parameter.getAction());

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
