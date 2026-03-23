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
import com.ospinternational.sm.smpa.api.util.ot.OtModelApiUtil;
import com.ospinternational.sm.smpa.core.business.OtCoreBusiness;
import com.ospinternational.sm.smpa.core.config.OtCoreConfig;
import com.ospinternational.sm.smpa.service.bean.ot.OtService;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotOrdenTrabajoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotOrdenTrabajoListResponse;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotOrdenTrabajo;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotOrdenTrabajoRepository;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadListResponse;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotEntidad;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotEntidadRepository;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerListResponse;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTaller;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotTallerRepository;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotTallerCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtListResponse;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTrazabilidadOt;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotTrazabilidadOtRepository;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioIngresoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioIngresoListResponse;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioIngreso;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotFormularioIngresoRepository;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioSalidaResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioSalidaListResponse;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioSalida;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotFormularioSalidaRepository;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtListResponse;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotRepuestosOt;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotRepuestosOtRepository;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtListResponse;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotServiciosOt;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotServiciosOtRepository;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotPresupuestoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotPresupuestoListResponse;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotPresupuesto;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotPresupuestoRepository;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearOtParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.EditarOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarOtParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearIngresoParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarRepuestoParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarServicioParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearSalidaParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.GetTrazabilidadOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetRepuestosOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetServiciosOtParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.response.ComboItemListResponse;
import com.ospinternational.sm.api.data.ComboItem;
import com.ospinternational.sm.smpa.api.parameter.ot.GetDataTableroControlParameter;
import com.ospinternational.sm.api.data.SmDashboardData;
import com.ospinternational.sm.api.response.SmDashboardDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CargaMasivaFacturasParameter;
import com.ospinternational.sm.api.response.StringResponse;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

import com.ospinternational.sm.api.parameter.SmDownloadFileParameter;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.util.filesystem.SmFileUtils;
import com.ospinternational.sm.util.string.SmStringUtils;
import com.ospinternational.sm.api.util.DashboardChartDataUtil;
import com.ospinternational.sm.chart.common.SmChartData;
import com.ospinternational.sm.chart.common.SmChartType;
import com.ospinternational.sm.api.enums.DatePeriodEnum;
import com.ospinternational.sm.api.enums.TypeValueConverter;
import com.ospinternational.sm.api.data.AgregatedData;
import java.util.stream.Collectors;

import com.ospinternational.sm.smpa.api.client.entidades.EntidadesClient;
import com.ospinternational.sm.smpa.api.client.media.MediaClient;
import com.ospinternational.sm.smpa.api.client.parametros.ParametrosClient;
import com.ospinternational.sm.smpa.api.client.reportes.ReportesClient;
import com.ospinternational.sm.smpa.api.client.repuestos.RepuestosClient;
import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotEstadoOtApi;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegCategoriaRolApi;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotCategoriaPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoOt;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotPrioridadOt;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;

import com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorEstado;
import com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorMes;

import com.ospinternational.sm.api.exception.SmApiException;
import com.ospinternational.sm.smpa.core.initdata.TemasNotificaciones;
import com.ospinternational.sm.smpa.api.parameter.reportes.ActualizarSuscripcionesParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Component("otCoreBusiness")
@EnableAsync
public class OtCoreBusinessImpl extends SmBaseCoreBusiness implements OtCoreBusiness {
	
	@Autowired
	private OtService otService;	
	
	@Autowired
	private OtCoreConfig otCoreConfig;	
	
	@Autowired
	private SpringLiquibase liquibase;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	@Autowired
	private RepuestosClient repuestosClient;	
	
	@Autowired
	private EntidadesClient entidadesClient;
	
	@Autowired
	private SeguridadClient seguridadClient;
	
	@Autowired
	private ReportesClient reportesClient;	
	
	@Autowired
	private ParametrosClient parametrosClient;	
	
	@Autowired
	private MediaClient mediaClient;		

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos OrdenTrabajo
	 * ******************************************************************* */

	@Autowired
	private SmpaotOrdenTrabajoRepository ordenTrabajoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotOrdenTrabajoApi> findOrdenTrabajo(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findOrdenTrabajo:"+parameter);
		
		SmpaotOrdenTrabajo ordenTrabajo = otService.getOrdenTrabajoById(parameter.getData());		
		SmpaotOrdenTrabajoApi value = OtModelApiUtil.bindSmpaotOrdenTrabajoDb2Api(ordenTrabajo);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findOrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countOrdenTrabajo(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countOrdenTrabajo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countOrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countOrdenTrabajo(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesOrdenTrabajo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesOrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotOrdenTrabajo> list = otService.findEntriesOrdenTrabajo(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotOrdenTrabajoApi> listApi = new ArrayList<SmpaotOrdenTrabajoApi>();
		for (SmpaotOrdenTrabajo itemDb : list) {
			SmpaotOrdenTrabajoApi itemApi = OtModelApiUtil.bindSmpaotOrdenTrabajoDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(otService.canDeleteOrdenTrabajo(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesOrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */

	@Autowired
	private SmpaotEntidadRepository entidadRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotEntidadApi> findEntidad(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntidad:"+parameter);
		
		SmpaotEntidad entidad = otService.getEntidadById(parameter.getData());		
		SmpaotEntidadApi value = OtModelApiUtil.bindSmpaotEntidadDb2Api(entidad);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countEntidad(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countEntidad:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countEntidad(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesEntidad:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotEntidad> list = otService.findEntriesEntidad(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotEntidadApi> listApi = new ArrayList<SmpaotEntidadApi>();
		for (SmpaotEntidad itemDb : list) {
			SmpaotEntidadApi itemApi = OtModelApiUtil.bindSmpaotEntidadDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(otService.canDeleteEntidad(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveEntidad(DataParameter<SmpaotEntidadApi> parameter) throws SmException  {
		if(isDebug) logger.debug("saveEntidad:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Entidad: ***


		SmpaotEntidad entidad = OtModelApiUtil.bindSmpaotEntidadApi2Db(parameter.getData());
		otService.saveEntidad(entidad);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(entidad.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteEntidad(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteEntidad:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deleteEntidad(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createEntidad(SmpaotEntidadCreateParameter parameter) throws SmException {
		if(isDebug) logger.debug("createEntidad:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Entidad: ***

		Long id = otService.createEntidad(
			parameter.getCodigo()
			, parameter.getNombre()
		);
		return new IdResponse(id, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}


	@Override
	public SmpaotEntidadListResponse findAllEntidad(SmBaseParameter parameter) throws SmException {
		if(isDebug) logger.debug("findAllEntidad:"+parameter);
		
		List<SmpaotEntidadApi> listApi = new ArrayList<>();

		List<SmpaotEntidad> list = entidadRepository.findAll();
		
		if(list != null && list.size() > 0){
			for(SmpaotEntidad entidad: list){
				listApi.add(OtModelApiUtil.bindSmpaotEntidadDb2Api(entidad));
			}
		}	
		

		return new SmpaotEntidadListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos Taller
	 * ******************************************************************* */

	@Autowired
	private SmpaotTallerRepository tallerRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotTallerApi> findTaller(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findTaller:"+parameter);
		
		SmpaotTaller taller = otService.getTallerById(parameter.getData());		
		SmpaotTallerApi value = OtModelApiUtil.bindSmpaotTallerDb2Api(taller);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countTaller(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countTaller:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countTaller(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotTallerApi> findEntriesTaller(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesTaller:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotTaller> list = otService.findEntriesTaller(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotTallerApi> listApi = new ArrayList<SmpaotTallerApi>();
		for (SmpaotTaller itemDb : list) {
			SmpaotTallerApi itemApi = OtModelApiUtil.bindSmpaotTallerDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(otService.canDeleteTaller(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveTaller(DataParameter<SmpaotTallerApi> parameter) throws SmException  {
		if(isDebug) logger.debug("saveTaller:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Taller: ***


		SmpaotTaller taller = OtModelApiUtil.bindSmpaotTallerApi2Db(parameter.getData());
		otService.saveTaller(taller);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(taller.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteTaller(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteTaller:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deleteTaller(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createTaller(SmpaotTallerCreateParameter parameter) throws SmException {
		if(isDebug) logger.debug("createTaller:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Taller: ***

		Long id = otService.createTaller(
			parameter.getCodigo()
			, parameter.getNombre()
		);
		
		return new IdResponse(id, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}


	@Override
	public SmpaotTallerListResponse findAllTaller(SmBaseParameter parameter) throws SmException {
		if(isDebug) logger.debug("findAllTaller:"+parameter);
		
		List<SmpaotTallerApi> listApi = new ArrayList<>();

		List<SmpaotTaller> list = tallerRepository.findAll();
		
		if(list != null && list.size() > 0){
			for(SmpaotTaller taller: list){
				listApi.add(OtModelApiUtil.bindSmpaotTallerDb2Api(taller));
			}
		}	
		

		return new SmpaotTallerListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */

	@Autowired
	private SmpaotTrazabilidadOtRepository trazabilidadOtRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotTrazabilidadOtApi> findTrazabilidadOt(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findTrazabilidadOt:"+parameter);
		
		SmpaotTrazabilidadOt trazabilidadOt = otService.getTrazabilidadOtById(parameter.getData());		
		SmpaotTrazabilidadOtApi value = OtModelApiUtil.bindSmpaotTrazabilidadOtDb2Api(trazabilidadOt);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countTrazabilidadOt(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countTrazabilidadOt:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countTrazabilidadOt(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesTrazabilidadOt:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotTrazabilidadOt> list = otService.findEntriesTrazabilidadOt(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotTrazabilidadOtApi> listApi = new ArrayList<SmpaotTrazabilidadOtApi>();
		for (SmpaotTrazabilidadOt itemDb : list) {
			SmpaotTrazabilidadOtApi itemApi = OtModelApiUtil.bindSmpaotTrazabilidadOtDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(otService.canDeleteTrazabilidadOt(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	/* **********************************************************************
	 * Metodos FormularioIngreso
	 * ******************************************************************* */

	@Autowired
	private SmpaotFormularioIngresoRepository formularioIngresoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotFormularioIngresoApi> findFormularioIngreso(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findFormularioIngreso:"+parameter);
		
		SmpaotFormularioIngreso formularioIngreso = otService.getFormularioIngresoById(parameter.getData());		
		SmpaotFormularioIngresoApi value = OtModelApiUtil.bindSmpaotFormularioIngresoDb2Api(formularioIngreso);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countFormularioIngreso(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countFormularioIngreso:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countFormularioIngreso(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesFormularioIngreso:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotFormularioIngreso> list = otService.findEntriesFormularioIngreso(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotFormularioIngresoApi> listApi = new ArrayList<SmpaotFormularioIngresoApi>();
		for (SmpaotFormularioIngreso itemDb : list) {
			SmpaotFormularioIngresoApi itemApi = OtModelApiUtil.bindSmpaotFormularioIngresoDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(otService.canDeleteFormularioIngreso(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveFormularioIngreso(DataParameter<SmpaotFormularioIngresoApi> parameter) throws SmException  {
		if(isDebug) logger.debug("saveFormularioIngreso:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_FormularioIngreso: ***


		SmpaotFormularioIngreso formularioIngreso = OtModelApiUtil.bindSmpaotFormularioIngresoApi2Db(parameter.getData());
		otService.saveFormularioIngreso(formularioIngreso);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(formularioIngreso.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		
	
	/* **********************************************************************
	 * Metodos FormularioSalida
	 * ******************************************************************* */

	@Autowired
	private SmpaotFormularioSalidaRepository formularioSalidaRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotFormularioSalidaApi> findFormularioSalida(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findFormularioSalida:"+parameter);
		
		SmpaotFormularioSalida formularioSalida = otService.getFormularioSalidaById(parameter.getData());		
		SmpaotFormularioSalidaApi value = OtModelApiUtil.bindSmpaotFormularioSalidaDb2Api(formularioSalida);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countFormularioSalida(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countFormularioSalida:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countFormularioSalida(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesFormularioSalida:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotFormularioSalida> list = otService.findEntriesFormularioSalida(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotFormularioSalidaApi> listApi = new ArrayList<SmpaotFormularioSalidaApi>();
		for (SmpaotFormularioSalida itemDb : list) {
			SmpaotFormularioSalidaApi itemApi = OtModelApiUtil.bindSmpaotFormularioSalidaDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(otService.canDeleteFormularioSalida(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveFormularioSalida(DataParameter<SmpaotFormularioSalidaApi> parameter) throws SmException  {
		if(isDebug) logger.debug("saveFormularioSalida:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_FormularioSalida: ***


		SmpaotFormularioSalida formularioSalida = OtModelApiUtil.bindSmpaotFormularioSalidaApi2Db(parameter.getData());
		otService.saveFormularioSalida(formularioSalida);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(formularioSalida.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		
	
	/* **********************************************************************
	 * Metodos RepuestosOt
	 * ******************************************************************* */

	@Autowired
	private SmpaotRepuestosOtRepository repuestosOtRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotRepuestosOtApi> findRepuestosOt(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findRepuestosOt:"+parameter);
		
		SmpaotRepuestosOt repuestosOt = otService.getRepuestosOtById(parameter.getData());		
		SmpaotRepuestosOtApi value = OtModelApiUtil.bindSmpaotRepuestosOtDb2Api(repuestosOt);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countRepuestosOt(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countRepuestosOt:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countRepuestosOt(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotRepuestosOtApi> findEntriesRepuestosOt(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesRepuestosOt:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotRepuestosOt> list = otService.findEntriesRepuestosOt(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotRepuestosOtApi> listApi = new ArrayList<SmpaotRepuestosOtApi>();
		for (SmpaotRepuestosOt itemDb : list) {
			SmpaotRepuestosOtApi itemApi = OtModelApiUtil.bindSmpaotRepuestosOtDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(otService.canDeleteRepuestosOt(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveRepuestosOt(DataParameter<SmpaotRepuestosOtApi> parameter) throws SmException  {
		if(isDebug) logger.debug("saveRepuestosOt:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_RepuestosOt: ***


		SmpaotRepuestosOt repuestosOt = OtModelApiUtil.bindSmpaotRepuestosOtApi2Db(parameter.getData());
		StringParameter codigo= new StringParameter();
		codigo.setData(parameter.getData().getCodigoRepuesto());
		codigo.setHeader(parameter.getHeader());
		SmparepRepuestoApi repuesto = repuestosClient.getRepuestoPorCodigo(codigo);
		Double valorSinIva = 0.0;
		Double valorIva = 0.0;
		if(repuesto.getPrecioUnidad() != null && repuesto.getPorcentajeIva()!=null) {
			valorSinIva = parameter.getData().getUnidades() * repuesto.getPrecioUnidad();
			valorIva = valorSinIva * (repuesto.getPorcentajeIva()/100.0);
		}else {
			logger.warn("No se pudo calcular precio de respuesto: "+repuesto);
		}
		
		repuestosOt.setValorSinIva(valorSinIva);
		repuestosOt.setValorIva(valorIva);
				
		otService.saveRepuestosOt(repuestosOt);		
		otService.actualizarTotalesOt(repuestosOt.getOtId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(repuestosOt.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteRepuestosOt(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteRepuestosOt:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteRepuestosOt: ***
		SmpaotRepuestosOt re = repuestosOtRepository.findOne(parameter.getData());
		Long otid = re.getOtId();	
//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deleteRepuestosOt(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteRepuestosOt: ***
		otService.actualizarTotalesOt(otid);
//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos ServiciosOt
	 * ******************************************************************* */

	@Autowired
	private SmpaotServiciosOtRepository serviciosOtRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotServiciosOtApi> findServiciosOt(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findServiciosOt:"+parameter);
		
		SmpaotServiciosOt serviciosOt = otService.getServiciosOtById(parameter.getData());		
		SmpaotServiciosOtApi value = OtModelApiUtil.bindSmpaotServiciosOtDb2Api(serviciosOt);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countServiciosOt(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countServiciosOt:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countServiciosOt(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotServiciosOtApi> findEntriesServiciosOt(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesServiciosOt:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotServiciosOt> list = otService.findEntriesServiciosOt(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotServiciosOtApi> listApi = new ArrayList<SmpaotServiciosOtApi>();
		for (SmpaotServiciosOt itemDb : list) {
			SmpaotServiciosOtApi itemApi = OtModelApiUtil.bindSmpaotServiciosOtDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(otService.canDeleteServiciosOt(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveServiciosOt(DataParameter<SmpaotServiciosOtApi> parameter) throws SmException  {
		if(isDebug) logger.debug("saveServiciosOt:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_ServiciosOt: ***


		SmpaotServiciosOt serviciosOt = OtModelApiUtil.bindSmpaotServiciosOtApi2Db(parameter.getData());
		otService.saveServiciosOt(serviciosOt);	
		otService.actualizarTotalesOt(serviciosOt.getOtId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(serviciosOt.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteServiciosOt(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteServiciosOt:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteServiciosOt: ***
		 SmpaotServiciosOt ser = serviciosOtRepository.findOne(parameter.getData());
		Long otid = ser.getOtId();
//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deleteServiciosOt(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteServiciosOt: ***
		otService.actualizarTotalesOt(otid);
//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */

	@Autowired
	private SmpaotPresupuestoRepository presupuestoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotPresupuestoApi> findPresupuesto(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findPresupuesto:"+parameter);
		
		SmpaotPresupuesto presupuesto = otService.getPresupuestoById(parameter.getData());		
		SmpaotPresupuestoApi value = OtModelApiUtil.bindSmpaotPresupuestoDb2Api(presupuesto);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countPresupuesto(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countPresupuesto:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countPresupuesto(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotPresupuestoApi> findEntriesPresupuesto(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesPresupuesto:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotPresupuesto> list = otService.findEntriesPresupuesto(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotPresupuestoApi> listApi = new ArrayList<SmpaotPresupuestoApi>();
		for (SmpaotPresupuesto itemDb : list) {
			SmpaotPresupuestoApi itemApi = OtModelApiUtil.bindSmpaotPresupuestoDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(otService.canDeletePresupuesto(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse savePresupuesto(DataParameter<SmpaotPresupuestoApi> parameter) throws SmException  {
		if(isDebug) logger.debug("savePresupuesto:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Presupuesto: ***


		SmpaotPresupuesto presupuesto = OtModelApiUtil.bindSmpaotPresupuestoApi2Db(parameter.getData());
		otService.savePresupuesto(presupuesto);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(presupuesto.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deletePresupuesto(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deletePresupuesto:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deletePresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deletePresupuesto(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeletePresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	@Override
	public CreateItemDataResponse crearOT(CrearOtParameter parameter) throws SmException {
		if(isDebug) logger.debug("crearOT:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_crearOT: ***
		
		LongParameter longParameter= new LongParameter(parameter.getHeader().getUserId(), parameter.getHeader());
		SmpasegUsuarioApi usuario = seguridadClient.findUsuario(longParameter);
		if(usuario == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Usuario no encontrado");		
		
		StringParameter stringParameter = new StringParameter(parameter.getPlaca(), parameter.getHeader());
		SmpaentVehiculoApi vehiculo = entidadesClient.getVehiculoPorPlaca(stringParameter);
		if(vehiculo == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Vehiculo no encontrado");
		SmpaotEntidad entidad = entidadRepository.findByCodigo(vehiculo.getEntidad().getCodigo());
		if(entidad == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Entidad no encontrada");
		
		
		
		SmpaotOrdenTrabajo ot = new SmpaotOrdenTrabajo();
		ot.setPlaca(parameter.getPlaca());
		ot.setDescripcion(parameter.getDescripcion());
		ot.setUsuarioCreacion(usuario.getEmail());
		if(parameter.getPrioridad() != null)ot.setPrioridad(SmpaotPrioridadOt.valueOf(parameter.getPrioridad().name()));
		ot.setEntidadId(entidad.getId());
		
		ot.setAlias(vehiculo.getAlias());
		ot.setMarca(vehiculo.getMarca());
		ot.setSerie(vehiculo.getSerie());
		ot.setClaseVehiculo(vehiculo.getClaseVehiculo());
		ot.setDatosExtraVehiculo(vehiculo.getModelo() +" "+vehiculo.getTipoCombustible());
		otService.saveOrdenTrabajo(ot);

		CreateItemData createItemData= new CreateItemData();
		createItemData.setSuccess(true);
		createItemData.setId(ot.getId());
		createItemData.setCode(ot.getPlaca());
		createItemData.setMsg("OT creada con exito");
		
		//Se crea mensaje para la creación de la ot
		crearMensajeNotificacion(TemasNotificaciones.NUEVA_ORDEN_DE_TRABAJO, ot, null, parameter.getHeader());
		return new CreateItemDataResponse(createItemData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmBaseResponse editarOt(EditarOtParameter parameter) throws SmException {
		if(isDebug) logger.debug("editarOt:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_editarOt: ***
		
		if(parameter.getOtId() == null) throw new SmException(SmExceptionCodes.PARAMETER_MISSING, "Falta otId");	
		SmpaotOrdenTrabajo ot = ordenTrabajoRepository.findOne(parameter.getOtId());
		
		if(ot.getCierre()!=null) {
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "OT Cerrada");
		}
		
		LongParameter longParameter= new LongParameter(parameter.getHeader().getUserId(), parameter.getHeader());
		SmpasegUsuarioApi usuario = seguridadClient.findUsuario(longParameter);
		if(usuario == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Usuario no encontrado");		
		
		ot.setDescripcion(parameter.getDescripcion());
		otService.saveOrdenTrabajo(ot);	
			
		otService.createTrazabilidadOt(parameter.getOtId(), usuario.getEmail(), "Se cambia descripción de la OT", parameter.getDescripcion(), null);

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public CreateItemDataResponse actualizarOT(ActualizarOtParameter parameter) throws SmException {
		if(isDebug) logger.debug("actualizarOT:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_actualizarOT: ***
		if(parameter.getOtId() == null) throw new SmException(SmExceptionCodes.PARAMETER_MISSING, "Falta otId");
		if(parameter.getNuevoEstado() == null) throw new SmException(SmExceptionCodes.PARAMETER_MISSING, "Falta nuevoEstado");
		if(parameter.getParametros() == null) parameter.setParametros(new HashMap<String, String>());
		SmpaotOrdenTrabajo ot = ordenTrabajoRepository.findOne(parameter.getOtId());
		
		
		if(ot == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "OT no encontrada");

		logger.debug("actualizarOT Datos iniciales OT:"+ot);
		//***************************************************
		// Validaciones
		//***************************************************	
		
		LongParameter longParameter= new LongParameter(parameter.getHeader().getUserId(), parameter.getHeader());
		SmpasegUsuarioApi usuario = seguridadClient.findUsuario(longParameter);
		if(usuario == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Usuario no encontrado");
		
		SmpaotEstadoOt nuevoEstado = SmpaotEstadoOt.valueOf(parameter.getNuevoEstado().name());
		String descripcion = "Cambio a estado "+nuevoEstado.name(); //Descripcion de sistema del cambio
		
		//***************************************************
		// Si OT esta cerrada, valida si se puede cambiar. SOLO ADMINISTRADOR
		//***************************************************			
		
		if(parameter.getNuevoEstado().equals(SmpaotEstadoOtApi.FACTURADA)) {
			if( !ot.getEstado().equals(SmpaotEstadoOt.CERRADA)) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no esta cerrada");		
		}else if(ot.getCierre()!=null && !parameter.getNuevoEstado().equals(SmpaotEstadoOtApi.CERRADA)) {
			if(!usuario.getRol().getCategoria().equals(SmpasegCategoriaRolApi.ADMINISTRADOR)) {
				throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT cerrada");
			}
			
			//Reset de OT para que pase validaciones
			ot.setEstado(nuevoEstado);
			ot.setCierre(null);
			ordenTrabajoRepository.save(ot); //guarda sin validaciones
			logger.debug("actualizarOT reabre OT:"+ot);
		}
		
		//***************************************************
		// Acciones segun nuevo estado
		//***************************************************		
		switch(parameter.getNuevoEstado()) {
		case CREACION:
			logger.debug("Se crea la orden de trabajo");
			//crearMensajeNotificacion(TemasNotificaciones.NUEVA_ORDEN_DE_TRABAJO, "Nueva ", parameter.getHeader());
			break;
		case ASIGNADA:
			String tallerCode = parameter.getParametros().getOrDefault("tallerCode", null);
			if(tallerCode == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Falta codigo del taller");
			SmpaotTaller taller = tallerRepository.findByCodigo(tallerCode);
			if(taller == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Taller no encontrado");
			ot.setTallerId(taller.getId());
			descripcion += "\nAsigna taller "+taller.getNombre();
			if ( ot.getTaller() != null) {				
				crearMensajeNotificacion(TemasNotificaciones.TALLER_BASE+ot.getTaller().getCodigo(), ot, "OT asignada", parameter.getHeader());
			} 
			break;
		case DIAGNOSTICO:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			break;
		case PENDIENTE_APROBAR:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			crearMensajeNotificacion(TemasNotificaciones.SOLICITA_APROBACION, ot, null, parameter.getHeader());
			break;	
		case APROBADO:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			List<SmpaotRepuestosOt> repuestos = repuestosOtRepository.findByOtIdOrderByFecha(ot.getId());
			for (SmpaotRepuestosOt rep : repuestos) {
				rep.setAprobado(true);
				otService.saveRepuestosOt(rep);
			}
			List<SmpaotServiciosOt> servicios = serviciosOtRepository.findByOtIdOrderByFecha(ot.getId());
			for (SmpaotServiciosOt servicio : servicios) {
				servicio.setAprobado(true);
				otService.saveServiciosOt(servicio);
			}
			crearMensajeNotificacion(TemasNotificaciones.TALLER_BASE+ot.getTaller().getCodigo(), ot, "OT aprobada", parameter.getHeader());
			break;			
		case EN_PROCESO:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			break;
		case LISTO_PARA_ENTREGA:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			crearMensajeNotificacion(TemasNotificaciones.ENTIDAD_BASE+ot.getEntidad().getCodigo(), ot, "Vehiculo listo para entrega", parameter.getHeader());
			break;			
		case CERRADA:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			if(ot.getFormularioSalidaId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de salida");
			
			//*Se setea la fecha de garantia para los repuesto en la OT */
			logger.debug("Calcula garantia!!!!");
			List<SmpaotRepuestosOt> list = repuestosOtRepository.findByOtIdOrderByFecha(parameter.getOtId());
			for (SmpaotRepuestosOt itemDb : list) {
				SmpaotRepuestosOtApi itemApi = OtModelApiUtil.bindSmpaotRepuestosOtDb2Api(itemDb);	
				
				if(itemApi.getCodigoRepuesto() != null) {
					StringParameter codigo= new StringParameter();
					codigo.setData(itemApi.getCodigoRepuesto());
					codigo.setHeader(parameter.getHeader());
					SmparepRepuestoApi repuesto = repuestosClient.getRepuestoPorCodigo(codigo);
					if(repuesto.getPeriodoGarantia()!=null) {
						LocalDate fecha=DateUtils.now();
						fecha=fecha.plusDays(repuesto.getPeriodoGarantia());
						itemApi.setFechaFinGarantia(fecha);
						SmpaotRepuestosOt repuestoOt = new SmpaotRepuestosOt();
						repuestoOt = OtModelApiUtil.bindSmpaotRepuestosOtApi2Db(itemApi);
						logger.debug("repuestoOT:::"+repuestoOt);
						otService.saveRepuestosOt(repuestoOt);		
					}else {
						LocalDate fecha=DateUtils.now();
						itemApi.setFechaFinGarantia(fecha);
						SmpaotRepuestosOt repuestoOt = new SmpaotRepuestosOt();
						repuestoOt = OtModelApiUtil.bindSmpaotRepuestosOtApi2Db(itemApi);
						logger.debug("repuestoOT:::"+repuestoOt);
						otService.saveRepuestosOt(repuestoOt);								
						logger.warn("No se pudo calcular el periodo garantia de respuesto: "+repuesto +"se pone por defecto en 0");
					}
				}else {		
					throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "El repuesto no tiene un codigo valido en la OT");
				}
			}
			
			crearMensajeNotificacion(TemasNotificaciones.ORDEN_DE_TRABAJO_CERRADA, ot, null, parameter.getHeader());
			break;
		case FACTURADA:
			String facturaRepuestos = parameter.getParametros().getOrDefault("facturaRepuestos", null);
			String facturaServicios = parameter.getParametros().getOrDefault("facturaServicios", null);
			if(facturaRepuestos == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Falta facturaRepuestos");
			if(facturaServicios == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Falta facturaServicios");	
			ot.setFacturaRepuestos(facturaRepuestos);
			ot.setFacturaServicios(facturaServicios);
			break;			
		case CANCELADA:
			break;
		default:
			break;		
		}
		
		LocalDateTime fechaLimite=calcularFechaLimite(ot, parameter.getNuevoEstado(), parameter.getHeader());		
		ot.setEstado(nuevoEstado);
		ot.setAlarma(false); //Se deshabilita alarma con cambio de estado
		otService.saveOrdenTrabajo(ot);
		
		otService.createTrazabilidadOt(parameter.getOtId(), usuario.getEmail(), descripcion, parameter.getNotas(), fechaLimite);
		
		//Actualiza valores y presupuestos
		if(nuevoEstado.equals(SmpaotEstadoOt.CERRADA)) {
			otService.actualizarTotalesOt(ot.getId());
		}	
						
		CreateItemData createItemData= new CreateItemData();
		createItemData.setSuccess(true);
		createItemData.setId(ot.getId());
		createItemData.setCode(ot.getPlaca());
		ot.setUsuarioCreacion(usuario.getEmail());
		createItemData.setMsg("OT modificada con exito");
		return new CreateItemDataResponse(createItemData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public CreateItemDataResponse crearIngreso(CrearIngresoParameter parameter) throws SmException {
		if(isDebug) logger.debug("crearIngreso:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_crearIngreso: ***
		
		SmpaotOrdenTrabajo ot = ordenTrabajoRepository.findOne(parameter.getOtId());
		
		if(ot == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "No se encuentra OT");
		if(ot.getCierre() != null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "Orden esta cerrada");
		if(ot.getFormularioIngresoId() != null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "Ya tiene formulario");
		if( ! ( ot.getEstado().equals(SmpaotEstadoOt.CREACION) || ot.getEstado().equals(SmpaotEstadoOt.ASIGNADA) )) {
			throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "Estado no valido para agregar servicios: "+ot.getEstado());
		}		
		
		LongParameter longParameter= new LongParameter(parameter.getHeader().getUserId(), parameter.getHeader());
		SmpasegUsuarioApi usuario = seguridadClient.findUsuario(longParameter);		
		
		StringParameter stringParameter = new StringParameter(ot.getPlaca(), parameter.getHeader());
		SmpaentVehiculoApi vehiculo = entidadesClient.getVehiculoPorPlaca(stringParameter);		
		

		SmpaotFormularioIngreso f = new SmpaotFormularioIngreso();		
		f.setOtId(ot.getId());
		f.setUsuario(usuario.getEmail());
		f.setPlaca(vehiculo.getPlaca());
		f.setMarca(vehiculo.getMarca());
		f.setSerie(vehiculo.getSerie());
		f.setClaseVehiculo(vehiculo.getClaseVehiculo());
		f.setTipoCombustible(vehiculo.getTipoCombustible());
		otService.saveFormularioIngreso(f);
		
		ot.setFormularioIngresoId(f.getId());
		otService.saveOrdenTrabajo(ot);
		
		CreateItemData createItemData= new CreateItemData();
		createItemData.setSuccess(true);
		createItemData.setId(f.getId());
		createItemData.setCode(ot.getPlaca());
		createItemData.setMsg("Formulario ingreso creado con exito");		

		return new CreateItemDataResponse(createItemData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public CreateItemDataResponse agregarRepuesto(AgregarRepuestoParameter parameter) throws SmException {
		if(isDebug) logger.debug("agregarRepuesto:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_agregarRepuesto: ***
		
		SmpaotOrdenTrabajo ot = ordenTrabajoRepository.findOne(parameter.getOtId());
		
		if(ot == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "No se encuentra OT");
		if(ot.getCierre() != null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "Orden esta cerrada");
		if(ot.getFormularioIngresoId() == null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "No tiene formulario");
		if(! (ot.getEstado().equals(SmpaotEstadoOt.DIAGNOSTICO) || ot.getEstado().equals(SmpaotEstadoOt.EN_PROCESO))) {
			throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "Estado no valido para agregar repuestos: "+ot.getEstado());
		}
		
		LongParameter longParameter= new LongParameter(parameter.getHeader().getUserId(), parameter.getHeader());
		SmpasegUsuarioApi usuario = seguridadClient.findUsuario(longParameter);		
		
		Double valorSinIva = 0.0;
		Double valorIva = 0.0;
		if(parameter.getUnidades() == null) parameter.setUnidades(1);
		if(parameter.getIdRepuesto() != null) {
			SmparepRepuestoApi repuesto = repuestosClient.findRepuesto(new LongParameter(parameter.getIdRepuesto(), parameter.getHeader()));	
			if(repuesto.getPrecioUnidad() != null && repuesto.getPorcentajeIva()!=null) {
				valorSinIva = parameter.getUnidades() * repuesto.getPrecioUnidad();
				valorIva = valorSinIva * (repuesto.getPorcentajeIva()/100.0);
			}else {
				logger.warn("No se pudo calcular precio de respuesto: "+repuesto);
			}
		}
		
		//Si la orden ya esta en proceso es un adicional
		if(ot.getEstado().equals(SmpaotEstadoOt.EN_PROCESO)) {
			parameter.setAdicional(true);
		}
		
		Long id = otService.createRepuestosOt(
				ot.getId(), 
				usuario.getEmail(), 
				parameter.getCodigoRepuesto(), 
				parameter.getNombreRepuesto(), 
				parameter.getUnidades(), 
				valorSinIva,
				valorIva,
				parameter.getNotas(),
				parameter.getAdicional()
			);
	
		otService.actualizarTotalesOt(ot.getId());
	
		CreateItemData createItemData= new CreateItemData();
		createItemData.setSuccess(true);
		createItemData.setId(id);
		createItemData.setCode(ot.getPlaca());
		createItemData.setMsg("Repuesto agregado con exito");			

		return new CreateItemDataResponse(createItemData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public CreateItemDataResponse agregarServicio(AgregarServicioParameter parameter) throws SmException {
		if(isDebug) logger.debug("agregarServicio:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_agregarServicio: ***

		SmpaotOrdenTrabajo ot = ordenTrabajoRepository.findOne(parameter.getOtId());
		
		if(ot == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "No se encuentra OT");
		if(ot.getCierre() != null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "Orden esta cerrada");
		if(ot.getFormularioIngresoId() == null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "No tiene formulario");
		if(! (ot.getEstado().equals(SmpaotEstadoOt.DIAGNOSTICO) || ot.getEstado().equals(SmpaotEstadoOt.EN_PROCESO))) {
			throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "Estado no valido para agregar servicios: "+ot.getEstado());
		}
		
		LongParameter longParameter= new LongParameter(parameter.getHeader().getUserId(), parameter.getHeader());
		SmpasegUsuarioApi usuario = seguridadClient.findUsuario(longParameter);	
		
		Double valorSinIva = 0.0;
		Double valorIva = 0.0;
		if(parameter.getIdServicio() != null) {
			SmparepServicioApi servicio = repuestosClient.findServicio(new LongParameter(parameter.getIdServicio(), parameter.getHeader()));	
			if(servicio.getPrecio() != null && servicio.getPorcentajeIva()!=null) {
				valorSinIva = servicio.getPrecio();
				valorIva = valorSinIva * (servicio.getPorcentajeIva()/100.0);
			}else {
				logger.warn("No se pudo calcular precio de servicio: "+servicio);
			}
		}		
		
		//Si la orden ya esta en proceso es un adicional
		if(ot.getEstado().equals(SmpaotEstadoOt.EN_PROCESO)) {
			parameter.setAdicional(true);
		}
		
		Long id = otService.createServiciosOt(
				ot.getId(), 
				usuario.getEmail(), 
				parameter.getCodigoServicio(), 
				parameter.getNombreServicio(), 
				valorSinIva,
				valorIva,
				parameter.getNotas(),
				parameter.getAdicional()
			);
		
		otService.actualizarTotalesOt(ot.getId());
	
		CreateItemData createItemData= new CreateItemData();
		createItemData.setSuccess(true);
		createItemData.setId(id);
		createItemData.setCode(ot.getPlaca());
		createItemData.setMsg("Servicio agregado con exito");			

		return new CreateItemDataResponse(createItemData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public CreateItemDataResponse crearSalida(CrearSalidaParameter parameter) throws SmException {
		if(isDebug) logger.debug("crearSalida:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_crearSalida: ***

		
		SmpaotOrdenTrabajo ot = ordenTrabajoRepository.findOne(parameter.getOtId());
		
		if(ot == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "No se encuentra OT");
		if(ot.getCierre() != null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "Orden esta cerrada");
		if(ot.getFormularioIngresoId() == null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "No tiene formulario");
		if( !ot.getEstado().equals(SmpaotEstadoOt.LISTO_PARA_ENTREGA)) {
			throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "Estado no valido para formulario de salida: "+ot.getEstado());
		}		
		
		LongParameter longParameter= new LongParameter(parameter.getHeader().getUserId(), parameter.getHeader());
		SmpasegUsuarioApi usuario = seguridadClient.findUsuario(longParameter);		
	
		otService.actualizarTotalesOt(ot.getId());
		//recargo valores
		ot = otService.getOrdenTrabajoById(parameter.getOtId());
		Long id = otService.createFormularioSalida(ot.getId(), usuario.getEmail(), ot.getFormularioIngresoId());
		
		ot.setFormularioSalidaId(id);
		otService.saveOrdenTrabajo(ot);
		
		CreateItemData createItemData= new CreateItemData();
		createItemData.setSuccess(true);
		createItemData.setId(id);
		createItemData.setCode(ot.getPlaca());
		createItemData.setMsg("Formulario salida creado con exito");		

		return new CreateItemDataResponse(createItemData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmpaotTrazabilidadOtListResponse getTrazabilidadOt(GetTrazabilidadOtParameter parameter) throws SmException {
		if(isDebug) logger.debug("getTrazabilidadOt:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getTrazabilidadOt: ***
		List<SmpaotTrazabilidadOt> list = trazabilidadOtRepository.findByOtIdOrderByFechaDesc(parameter.getOtId());
		
		//Agrega canDelete a POJO
		List<SmpaotTrazabilidadOtApi> listApi = new ArrayList<SmpaotTrazabilidadOtApi>();
		for (SmpaotTrazabilidadOt itemDb : list) {
			SmpaotTrazabilidadOtApi itemApi = OtModelApiUtil.bindSmpaotTrazabilidadOtDb2Api(itemDb);		
			listApi.add(itemApi);
		}
		return new SmpaotTrazabilidadOtListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmpaotRepuestosOtListResponse getRepuestosOT(GetRepuestosOtParameter parameter) throws SmException {
		if(isDebug) logger.debug("getRepuestosOT:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getRepuestosOT: ***
		List<SmpaotRepuestosOt> list = repuestosOtRepository.findByOtIdOrderByFecha(parameter.getOtId());
		
		//Agrega canDelete a POJO
		List<SmpaotRepuestosOtApi> listApi = new ArrayList<SmpaotRepuestosOtApi>();
		for (SmpaotRepuestosOt itemDb : list) {
			SmpaotRepuestosOtApi itemApi = OtModelApiUtil.bindSmpaotRepuestosOtDb2Api(itemDb);		
			listApi.add(itemApi);
		}
		return new SmpaotRepuestosOtListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmpaotServiciosOtListResponse getServiciosOT(GetServiciosOtParameter parameter) throws SmException {
		if(isDebug) logger.debug("getServiciosOT:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getServiciosOT: ***
	
		List<SmpaotServiciosOt> list = serviciosOtRepository.findByOtIdOrderByFecha(parameter.getOtId());
		
		//Agrega canDelete a POJO
		List<SmpaotServiciosOtApi> listApi = new ArrayList<SmpaotServiciosOtApi>();
		for (SmpaotServiciosOt itemDb : list) {
			SmpaotServiciosOtApi itemApi = OtModelApiUtil.bindSmpaotServiciosOtDb2Api(itemDb);		
			listApi.add(itemApi);
		}		

		return new SmpaotServiciosOtListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public ComboItemListResponse getNuevosEstadoValidos(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("getNuevosEstadoValidos:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getNuevosEstadoValidos: ***
		
		SmpaotOrdenTrabajo ot = ordenTrabajoRepository.findOne(parameter.getData());
		if(ot == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "No se encuentra OT");
		
		LongParameter longParameter= new LongParameter(parameter.getHeader().getUserId(), parameter.getHeader());
		SmpasegUsuarioApi usuario = seguridadClient.findUsuario(longParameter);
		if(usuario == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Usuario no encontrado");
		
		boolean esAdminOSupervisor = false;
		if(usuario.getRol().getCategoria().equals(SmpasegCategoriaRolApi.SUPERVISOR) || usuario.getRol().getCategoria().equals(SmpasegCategoriaRolApi.ADMINISTRADOR)) {
			esAdminOSupervisor = true;
		}
		
		List<ComboItem> list = new ArrayList<ComboItem>();
		switch(ot.getEstado()){
		case CREACION:
			if(esAdminOSupervisor) list.add(new ComboItem("Asignar", SmpaotEstadoOt.ASIGNADA.name()));
			list.add(new ComboItem("Creación", SmpaotEstadoOt.CREACION.name()));			
			list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));			
			break;
		case ASIGNADA:			
			list.add(new ComboItem("Asignado", SmpaotEstadoOt.ASIGNADA.name()));
			list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));
			break;
		case DIAGNOSTICO:
			list.add(new ComboItem("Pendiente Aprobar", SmpaotEstadoOt.PENDIENTE_APROBAR.name()));			
			list.add(new ComboItem("Diagnostico", SmpaotEstadoOt.DIAGNOSTICO.name()));
			list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));
			break;
		case PENDIENTE_APROBAR:
			if(esAdminOSupervisor) list.add(new ComboItem("Aprobado", SmpaotEstadoOt.APROBADO.name()));			
			list.add(new ComboItem("Pendiente Aprobar", SmpaotEstadoOt.PENDIENTE_APROBAR.name()));
			list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));
			break;	
		case APROBADO:
			list.add(new ComboItem("En proceso", SmpaotEstadoOt.EN_PROCESO.name()));			
			if(esAdminOSupervisor) list.add(new ComboItem("Aprobado", SmpaotEstadoOt.APROBADO.name()));
			list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));			
			break;			
		case EN_PROCESO:
			list.add(new ComboItem("Listo para entrega", SmpaotEstadoOt.LISTO_PARA_ENTREGA.name()));			
			list.add(new ComboItem("Pendiente Aprobar", SmpaotEstadoOt.PENDIENTE_APROBAR.name()));
			list.add(new ComboItem("En proceso", SmpaotEstadoOt.EN_PROCESO.name()));
			list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));			
			break;
		case LISTO_PARA_ENTREGA:
			list.add(new ComboItem("Listo para entrega", SmpaotEstadoOt.LISTO_PARA_ENTREGA.name()));
			//list.add(new ComboItem("Cerrar", SmpaotEstadoOt.CERRADA.name()));
			//list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));
			break;			
		case CERRADA:
			list.add(new ComboItem("Facturada", SmpaotEstadoOt.FACTURADA.name()));			
			list.add(new ComboItem("Cerrada", SmpaotEstadoOt.CERRADA.name()));
			if(usuario.getRol().getCategoria().equals(SmpasegCategoriaRolApi.ADMINISTRADOR)) {
				list.add(new ComboItem("Listo para entrega", SmpaotEstadoOt.LISTO_PARA_ENTREGA.name()));
				list.add(new ComboItem("En proceso", SmpaotEstadoOt.EN_PROCESO.name()));
			}
			break;
		case CANCELADA:
			list.add(new ComboItem("Cancelada", SmpaotEstadoOt.CANCELADA.name()));
			break;
		case FACTURADA:
			break;
		default:
			break;		
		}
				
		return new ComboItemListResponse(list, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmDashboardDataResponse getDataTableroControl(GetDataTableroControlParameter parameter) throws SmException {
		if(isDebug) logger.debug("getDataTableroControl:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getDataTableroControl: ***

		if(SmStringUtils.isEmpty(parameter.getTipoDatos())) {
			throw new SmException(SmExceptionCodes.PARAMETER_MISSING, "Falta tipoDatos.");
		}
		
		SmDashboardData dashBoardData = new SmDashboardData();
		
		if(parameter.getTipoDatos().equals("INDICADORES")) {
			Map<String, Object> indicadores = new LinkedHashMap<String, Object>();
			dashBoardData.setValues(indicadores);
			
			//indicadores.put("ABIERTAS", ordenTrabajoRepository.countByCierreIsNull());
			indicadores.put("CREACION", 0);	
			indicadores.put("ASIGNADA", 0);		
			indicadores.put("DIAGNOSTICO", 0);
			indicadores.put("PENDIENTE_APROBAR", 0);		
			indicadores.put("APROBADO", 0);		
			indicadores.put("EN_PROCESO", 0);					
			indicadores.put("LISTO_PARA_ENTREGA", 0);
			List<DatosPorEstado> ordenesPorEstado = ordenTrabajoRepository.ordenesPorEstado();
			for (DatosPorEstado datosPorEstado : ordenesPorEstado) {
				indicadores.put(datosPorEstado.getEstado().name(), datosPorEstado.getCount());
			}
			
		}else
		if(parameter.getTipoDatos().equals("INDICADORES_ENTIDAD")) {
			Map<String, Object> indicadores = new LinkedHashMap<String, Object>();
			dashBoardData.setValues(indicadores);
			
			//indicadores.put("ABIERTAS", ordenTrabajoRepository.countByCierreIsNullAndEntidadId(parameter.getEntidadId()));
			indicadores.put("CREACION", 0);	
			indicadores.put("ASIGNADA", 0);		
			indicadores.put("DIAGNOSTICO", 0);
			indicadores.put("PENDIENTE_APROBAR", 0);		
			indicadores.put("APROBADO", 0);		
			indicadores.put("EN_PROCESO", 0);					
			indicadores.put("LISTO_PARA_ENTREGA", 0);
			/**nuevos indicadores presupuesto*/
			indicadores.put("VALOR_PRESUPUESTO", null);
			indicadores.put("VALOR_CERRADO", null);
			indicadores.put("VALOR_RESERVADO", null);
			
			List<DatosPorEstado> ordenesPorEstado = ordenTrabajoRepository.ordenesPorEstadoPorEntidad(parameter.getEntidadId());
			List<AgregatedData> presupuestoPorEstado = ordenTrabajoRepository.presupuestoxEntidad(parameter.getEntidadId());
			
			for (DatosPorEstado datosPorEstado : ordenesPorEstado) {
				indicadores.put(datosPorEstado.getEstado().name(), datosPorEstado.getCount());
			}
			for (AgregatedData prePorEstado : presupuestoPorEstado) {
				logger.debug(prePorEstado.toString());
				indicadores.put(prePorEstado.getLabel(), prePorEstado.getValue1());
				indicadores.put(prePorEstado.getLabel2(), prePorEstado.getValue2());
				indicadores.put(prePorEstado.getLabel3(), prePorEstado.getValue3());
			}
		}else
		if(parameter.getTipoDatos().equals("ABIERTOS_POR_MES")) {
			Map<String, Object> indicadores = new HashMap<String, Object>();
			dashBoardData.setValues(indicadores);
			
			if(parameter.getInicio() == null || parameter.getFin()==null) {
				throw new SmException(SmExceptionCodes.PARAMETER_MISSING, "Falta inicio y/o fin");
			}
			
			LocalDateTime inicio = parameter.getInicio().atStartOfDay();
			LocalDateTime fin = parameter.getFin().atStartOfDay();
			
			List<DatosPorMes> datos = ordenTrabajoRepository.cerradosPorMes(inicio, fin);
		
			
			try {
				List<String> seriesList = new ArrayList<String>();
				seriesList.add("Abiertas");
				seriesList.add("Cerradas");
				DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, inicio, fin, DatePeriodEnum.MONTH_1, TypeValueConverter.LONG);
				util.setInitContainerWith0(true);
				util.createContainer();
				
				for (DatosPorMes datosPorMes : datos) {
					logger.debug(datosPorMes.toString());
					util.setValueDataMap(datosPorMes.getPeriodo(), "Abiertas", datosPorMes.getCount());
					util.setValueDataMap(datosPorMes.getPeriodo(), "Cerradas", datosPorMes.getCount2());
				}				
				
				util.initializeChartData( "abiertosPorMes", "Abiertos por Mes", "Mes", "Count", SmChartType.LINEAR) ;
				SmChartData chartData = util.getDataInMultiMap();
				dashBoardData.setChartData(chartData);
			} catch (Exception e) {
				logger.error("Error ", e);
			}				
		}else
		if(parameter.getTipoDatos().equals("ABIERTOS_POR_TALLER")) {
			List<AgregatedData> datos = ordenTrabajoRepository.abiertosporTalleryEntidad();
			List<String> seriesList = datos.stream().map(AgregatedData::getLabel2).collect(Collectors.toList());			
			List<Object> xItems = datos.stream().map(AgregatedData::getLabel).collect(Collectors.toList());;
			DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, TypeValueConverter.LONG, xItems);
			util.setInitContainerWith0(true);
			util.createContainer();
			
			for (AgregatedData dato : datos) {
				logger.debug(dato.toString());
				util.setValueDataMap(dato.getLabel(), dato.getLabel2(), dato.getCount());
			}				
			
			util.initializeChartData( "abiertosPorTaller", "Abiertos por Taller", "Taller", "OTs Abiertas", SmChartType.BAR) ;
			SmChartData chartData = util.getDataInMultiMap();
			dashBoardData.setChartData(chartData);			
		}else if(parameter.getTipoDatos().equals("TOTAL_ALARMA")) {
			Map<String, Object> indicadores = new HashMap<String, Object>();
			dashBoardData.setValues(indicadores);
			
			//indicadores.put("ALARMA", ordenTrabajoRepository.countByIdNotNull());
			List<DatosPorEstado> ordenesPorEstado = ordenTrabajoRepository.totalenAlarmas();
			for (DatosPorEstado datosPorEstado : ordenesPorEstado) {
				indicadores.put(datosPorEstado.getAlarma(), datosPorEstado.getCount());
			}
		}else 
		if(parameter.getTipoDatos().equals("TOTAL_ALARMA_ENTIDAD")) {
				Map<String, Object> indicadores = new HashMap<String, Object>();
				dashBoardData.setValues(indicadores);
				
				//indicadores.put("ALARMA", ordenTrabajoRepository.countByIdNotNull());
				List<DatosPorEstado> ordenesPorEstado = ordenTrabajoRepository.totalenAlarmasxEntidad(parameter.getEntidadId());
				for (DatosPorEstado datosPorEstado : ordenesPorEstado) {
					indicadores.put(datosPorEstado.getAlarma(), datosPorEstado.getCount());
				}
		}else 
		if(parameter.getTipoDatos().equals("ABIERTOS_POR_TALLER_ENTIDAD")) {
				List<AgregatedData> datos = ordenTrabajoRepository.abiertosporTalleryEntidadxId(parameter.getEntidadId());
				List<String> seriesList = datos.stream().map(AgregatedData::getLabel2).collect(Collectors.toList());			
				List<Object> xItems = datos.stream().map(AgregatedData::getLabel).collect(Collectors.toList());;
				DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, TypeValueConverter.LONG, xItems);
				util.setInitContainerWith0(true);
				util.createContainer();
				
				for (AgregatedData dato : datos) {
					logger.debug(dato.toString());
					util.setValueDataMap(dato.getLabel(), dato.getLabel2(), dato.getCount());
				}				
				
				util.initializeChartData( "abiertosPorTaller", "Abiertos por Taller", "Taller", "OTs Abiertas", SmChartType.BAR) ;
				SmChartData chartData = util.getDataInMultiMap();
				dashBoardData.setChartData(chartData);			
		}else 
		if(parameter.getTipoDatos().equals("ABIERTOS_POR_MES_ENTIDAD")) {
				Map<String, Object> indicadores = new HashMap<String, Object>();
				dashBoardData.setValues(indicadores);
				
				if(parameter.getInicio() == null || parameter.getFin()==null) {
					throw new SmException(SmExceptionCodes.PARAMETER_MISSING, "Falta inicio y/o fin");
				}
				
				LocalDateTime inicio = parameter.getInicio().atStartOfDay();
				LocalDateTime fin = parameter.getFin().atStartOfDay();
				
				List<DatosPorMes> datos = ordenTrabajoRepository.cerradosPorMesxEntidad(inicio, fin,parameter.getEntidadId());
			
				
				try {
					List<String> seriesList = new ArrayList<String>();
					seriesList.add("Abiertas");
					seriesList.add("Cerradas");
					DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, inicio, fin, DatePeriodEnum.MONTH_1, TypeValueConverter.LONG);
					util.setInitContainerWith0(true);
					util.createContainer();
					
					for (DatosPorMes datosPorMes : datos) {
						logger.debug(datosPorMes.toString());
						util.setValueDataMap(datosPorMes.getPeriodo(), "Abiertas", datosPorMes.getCount());
						util.setValueDataMap(datosPorMes.getPeriodo(), "Cerradas", datosPorMes.getCount2());
					}				
					
					util.initializeChartData( "abiertosPorMes", "Abiertos por Mes", "Mes", "Count", SmChartType.LINEAR) ;
					SmChartData chartData = util.getDataInMultiMap();
					dashBoardData.setChartData(chartData);
				} catch (Exception e) {
					logger.error("Error ", e);
				}				
		}else
		if(parameter.getTipoDatos().equals("INDICADORES_TALLER")) {
				Map<String, Object> indicadores = new LinkedHashMap<String, Object>();
				dashBoardData.setValues(indicadores);
				
				//indicadores.put("ABIERTAS", ordenTrabajoRepository.countByCierreIsNullAndTallerId(parameter.getTallerId()));
				indicadores.put("CREACION", 0);	
				indicadores.put("ASIGNADA", 0);		
				indicadores.put("DIAGNOSTICO", 0);
				indicadores.put("PENDIENTE_APROBAR", 0);		
				indicadores.put("APROBADO", 0);		
				indicadores.put("EN_PROCESO", 0);					
				indicadores.put("LISTO_PARA_ENTREGA", 0);
				/**nuevos indicadores presupuesto*/
				indicadores.put("VALOR_PRESUPUESTO", null);
				indicadores.put("VALOR_CERRADO", null);
				indicadores.put("VALOR_RESERVADO", null);
				List<DatosPorEstado> ordenesPorEstado = ordenTrabajoRepository.ordenesPorEstadoPorTaller(parameter.getTallerId());
				List<AgregatedData> presupuestoPorEstado = ordenTrabajoRepository.presupuestoxTaller(parameter.getTallerId());
				
				for (DatosPorEstado datosPorEstado : ordenesPorEstado) {
					indicadores.put(datosPorEstado.getEstado().name(), datosPorEstado.getCount());
				}
				for (AgregatedData prePorEstado : presupuestoPorEstado) {
					logger.debug(prePorEstado.toString());
					indicadores.put(prePorEstado.getLabel(), prePorEstado.getValue1());
					indicadores.put(prePorEstado.getLabel2(), prePorEstado.getValue2());
					indicadores.put(prePorEstado.getLabel3(), prePorEstado.getValue3());
				}
		}else
		if(parameter.getTipoDatos().equals("TOTAL_ALARMA_TALLER")) {
				Map<String, Object> indicadores = new HashMap<String, Object>();
				dashBoardData.setValues(indicadores);
				
				//indicadores.put("ALARMA", ordenTrabajoRepository.countByIdNotNull());
				List<DatosPorEstado> ordenesPorEstado = ordenTrabajoRepository.totalenAlarmasxTaller(parameter.getTallerId());
				for (DatosPorEstado datosPorEstado : ordenesPorEstado) {
					indicadores.put(datosPorEstado.getAlarma(), datosPorEstado.getCount());
				}
		}else 	
		if(parameter.getTipoDatos().equals("ABIERTOS_POR_TALLER_ID")) {
				List<AgregatedData> datos = ordenTrabajoRepository.abiertosporTallerxId(parameter.getTallerId());
				List<String> seriesList = datos.stream().map(AgregatedData::getLabel2).collect(Collectors.toList());			
				List<Object> xItems = datos.stream().map(AgregatedData::getLabel).collect(Collectors.toList());;
				DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, TypeValueConverter.LONG, xItems);
				util.setInitContainerWith0(true);
				util.createContainer();
				
				for (AgregatedData dato : datos) {
					logger.debug(dato.toString());
					util.setValueDataMap(dato.getLabel(), dato.getLabel2(), dato.getCount());
				}				
				
				util.initializeChartData( "abiertosPorTaller", "Abiertos por el Taller", "Taller", "OTs Abiertas", SmChartType.BAR) ;
				SmChartData chartData = util.getDataInMultiMap();
				dashBoardData.setChartData(chartData);			
		}else
		if(parameter.getTipoDatos().equals("ABIERTOS_POR_MES_TALLER")) {
				Map<String, Object> indicadores = new HashMap<String, Object>();
				dashBoardData.setValues(indicadores);
				
				if(parameter.getInicio() == null || parameter.getFin()==null) {
					throw new SmException(SmExceptionCodes.PARAMETER_MISSING, "Falta inicio y/o fin");
				}
				
				LocalDateTime inicio = parameter.getInicio().atStartOfDay();
				LocalDateTime fin = parameter.getFin().atStartOfDay();
				
				List<DatosPorMes> datos = ordenTrabajoRepository.cerradosPorMesxTaller(inicio, fin,parameter.getTallerId());
			
				
				try {
					List<String> seriesList = new ArrayList<String>();
					seriesList.add("Abiertas");
					seriesList.add("Cerradas");
					DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, inicio, fin, DatePeriodEnum.MONTH_1, TypeValueConverter.LONG);
					util.setInitContainerWith0(true);
					util.createContainer();
					
					for (DatosPorMes datosPorMes : datos) {
						logger.debug(datosPorMes.toString());
						util.setValueDataMap(datosPorMes.getPeriodo(), "Abiertas", datosPorMes.getCount());
						util.setValueDataMap(datosPorMes.getPeriodo(), "Cerradas", datosPorMes.getCount2());
					}				
					
					util.initializeChartData( "abiertosPorMes", "Abiertos por Mes", "Mes", "Count", SmChartType.LINEAR) ;
					SmChartData chartData = util.getDataInMultiMap();
					dashBoardData.setChartData(chartData);
				} catch (Exception e) {
					logger.error("Error ", e);
				}				
		}else
			if(parameter.getTipoDatos().equals("PRESUPUESTO_CERRADO")) {
				List<AgregatedData> datos = ordenTrabajoRepository.presupuestoCerradoGeneral();
				List<String> seriesList = datos.stream().map(AgregatedData::getLabel2).collect(Collectors.toList());			
				List<Object> xItems = datos.stream().map(AgregatedData::getLabel).collect(Collectors.toList());;
				DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, TypeValueConverter.LONG, xItems);
				util.setInitContainerWith0(true);
				util.createContainer();
				
				for (AgregatedData dato : datos) {
					logger.debug(dato.toString());
					double valorC= dato.getCount().doubleValue();
					double valorT= dato.getCount1().doubleValue();
					double valor = (valorC/valorT)*100;
					logger.debug("valorC : "+valorC);
					logger.debug("valorT : "+valorT);
					logger.debug("valor : "+valor);
					util.setValueDataMap(dato.getLabel(), dato.getLabel2(), valor);
					util.setValueDataMap(dato.getLabel(), dato.getLabel2(), valor);
				}				
				
				util.initializeChartData( "presupuestoCerrado", "Presupuesto Cerrado", "Organizacion", "Valor", SmChartType.BAR) ;
				SmChartData chartData = util.getDataInMultiMap();
				dashBoardData.setChartData(chartData);			
			}else
				if(parameter.getTipoDatos().equals("PRESUPUESTO_DISPONIBLE_POR_TALLER")) {
					List<AgregatedData> datos = ordenTrabajoRepository.presupuestoxTaller(parameter.getTallerId());
					List<String> seriesList = datos.stream().map(AgregatedData::getLabel2).collect(Collectors.toList());			
					List<Object> xItems = datos.stream().map(AgregatedData::getLabel).collect(Collectors.toList());;
					DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, TypeValueConverter.LONG, xItems);
					util.setInitContainerWith0(true);
					util.createContainer();
					
					for (AgregatedData dato : datos) {
						logger.debug(dato.toString());
						double valorC= dato.getCount().doubleValue();
						double valorT= dato.getCount1().doubleValue();
						double valorCO= dato.getCount3().doubleValue();
						double valor = ((valorT-valorC-valorCO)/valorT)*100;
						logger.debug("valorC : "+valorC);
						logger.debug("valorT : "+valorT);
						logger.debug("valor : "+valor);
						util.setValueDataMap(dato.getLabel(), "disponible", valor);
					}				
					
					util.initializeChartData( "presupuestoDisponible", "Presupuesto Disponible", "Taller", "Valor", SmChartType.BAR) ;
					SmChartData chartData = util.getDataInMultiMap();
					dashBoardData.setChartData(chartData);			
				}
				
		
		return new SmDashboardDataResponse(dashBoardData , ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public StringResponse cargaMasivaFacturas(CargaMasivaFacturasParameter parameter) throws SmException {
		if(isDebug) logger.debug("cargaMasivaFacturas:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_cargaMasivaFacturas: ***
		String result = "OK";
		
		//**********************************
		// Descarga archivo
		//**********************************
		
		SmDownloadFileParameter smDownloadFileParameter= new SmDownloadFileParameter();
		smDownloadFileParameter.setHeader(parameter.getHeader());
		smDownloadFileParameter.setOption("cod");
		smDownloadFileParameter.setId(parameter.getFileCode());
		SmFileSystemMng mng = new SmFileSystemMng(SmFileSystemMng.DIRBASE_FILES_TMP_DEFAULT, parameter.getHeader().getTenantId());
		smDownloadFileParameter.setDownloadedFilePath(mng.getSmFinalFilePath(mng.getTempKey()).toString());
		mediaClient.descargaArchivo(smDownloadFileParameter);
		logger.debug("Archivo descargado: "+smDownloadFileParameter.getDownloadedFilePath());
		
		//**********************************
		// Abre archivo y proceso
		//**********************************
		String line=null;
		BufferedReader reader = null;
		try {
			reader = SmFileUtils.getFileReader(smDownloadFileParameter.getDownloadedFilePath());
		} catch (FileNotFoundException | UnsupportedEncodingException e) {
			logger.error("Error leyendo archivo:"+e);
			result = "Error procesando archivo: "+e;
		}
		
		//**********************************
		// procesa archivo
		//**********************************		
		if(reader != null) {			
			
			int numFilas = 0;
			int tam = 0;
			
			try {
				result = "";
				
				while ((line = reader.readLine()) != null) {
					logger.debug("line:"+line);
					line = line.trim();
					numFilas ++;
					
					String[] parts = line.split(";");
					if(numFilas == 1) tam = parts.length;
					if(numFilas > 1) {
						logger.debug("numFilas : "+numFilas);
						logger.debug("linea 1. : "+line.length());
						if (line.length() == 0) {
							numFilas ++;
							continue;
						}else {
							logger.debug("parts.length : "+parts.length);
							if( parts.length < tam ) { 
								result += "Linea: "+line;
								result+= " [Faltan datos para procesar]\n";
								numFilas ++;
							}else {
								for (int i = 0; i < tam; i++) {
									if(parts[i] == null) parts[i] = "0";
									//solo haga el proceso cuando encuentre el valor del id de la ot 
									if(i == 0) {
										SmpaotOrdenTrabajo ordenTrabajo = ordenTrabajoRepository.findOne(Long.parseLong(parts[i]));
										if(ordenTrabajo == null) {
											result += "Linea: "+line;
											result += " [OT no encontrada]\n";
										} else {
											if(ordenTrabajo.getEstado().equals(SmpaotEstadoOt.FACTURADA)) {
												result += "Linea: "+line;
												result += " [la OT:"+ordenTrabajo.getId()+", se encuentra en estado FACTURADA]\n";
											} else {
												//verificando la placa del vehiculo
												StringParameter stringParameter = new StringParameter(parts[1], parameter.getHeader());
												SmpaentVehiculoApi vehiculo = entidadesClient.getVehiculoPorPlaca(stringParameter);
												if(vehiculo == null) {
													result += "Linea: "+line;
													result += " [Vehículo no encontrado]\n";
												}else {
							
													ordenTrabajo.setFacturaRepuestos(parts[3]);
													ordenTrabajo.setFacturaServicios(parts[4]);
													ordenTrabajo.setEstado(SmpaotEstadoOt.FACTURADA);
													otService.saveOrdenTrabajo(ordenTrabajo); 
													
													//creando trazabilidad
													String descripcion = "Cambio a estado "+SmpaotEstadoOt.FACTURADA; //Descripcion de sistema del cambio
													String notas = "Se agrega factura a OT: "+ordenTrabajo.getId()+", por funcionalidad Factura Masiva.";
													otService.createTrazabilidadOt(ordenTrabajo.getId(), "", descripcion, notas, null);
													
													result += "Linea: "+line;
													result += " [OK]\n";
												}
											}
										}
										numFilas ++;
									}
								}
							}
						}
					}
				}
				
			}catch (Exception e) {
				logger.error("Error procesando archivo:", e);
				result = "Error al procesar archivo: "+e+" linea:"+line;
			}			
			
			// Cierra archivo ************************
			try {
				reader.close();
			} catch (IOException e) {
				logger.error("Error al cerrar archivo:"+e);
				result = "Error al cerrar archivo: "+e;
			}	
		}

		
		
		//file.

		return new StringResponse(result, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	@Async
	@Override
	public SmBaseResponse loadInitData(StringParameter parameter)  throws SmException, Exception{
		if(isDebug) logger.debug("loadInitData:"+parameter);
		
		if( ! otCoreConfig.getTenantSmForced()) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());		
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadInitData: ***
		
		crearTemasNotificacion( parameter.getHeader() );
		
		crearParametros( parameter.getHeader() );

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Async
	@Override
	public SmBaseResponse processTask(StringParameter parameter)  throws SmException, Exception{
		if(isDebug) logger.debug("processTask:"+parameter);
		
		if( ! otCoreConfig.getTenantSmForced()) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:processTask: ***
		
		//**************************************************************
		// Verifica ANS vencimientos: alarmas y notificaciones
		//**************************************************************
		try {
			List<SmpaotTrazabilidadOt> vencimientos = trazabilidadOtRepository.findByFechaFinNullAndFechaLimiteBefore(DateTimeUtils.now());
			for (SmpaotTrazabilidadOt smpaotTrazabilidadOt : vencimientos) {
				
				SmpaotOrdenTrabajo ot = ordenTrabajoRepository.findOne(smpaotTrazabilidadOt.getOtId());
				
				if(Boolean.FALSE.equals(ot.getAlarma())) {
					ordenTrabajoRepository.updateAlarma(ot.getId(), true);
					crearMensajeNotificacion(TemasNotificaciones.SUPERVISION, ot , "Estado OT llego a fecha limite", parameter.getHeader());
					crearMensajeNotificacion(TemasNotificaciones.TALLER_BASE+ot.getTaller().getCodigo(), ot , "Estado OT llego a fecha limite", parameter.getHeader());				
				}			
			}
		}catch(Exception e) {
			logger.error("Error al calcular alarmas ANS OT", e);
		}
		
		
		//**************************************************************
		// Verifica umbral presupuestos
		//**************************************************************
		try {
			String valor = parametrosClient.getValorParametroByCodigo(new StringParameter("presupuesto.umbral", parameter.getHeader()));
			if(!valor.contains(".")) valor+=".0";
			Double presupuestoUmbral = Double.valueOf(valor);
			List<SmpaotPresupuesto> presupuestos = presupuestoRepository.findByEstado(SmpaotEstadoPresupuesto.ACTIVO);
			for (SmpaotPresupuesto smpaotPresupuesto : presupuestos) {
				logger.debug("Calculo uso presupuesto:"+smpaotPresupuesto);
				Double porcentajeReservado = (smpaotPresupuesto.getValorReservado() / smpaotPresupuesto.getValorPresupuesto()) *100.0;			
				Double porcentajeCerrado = (smpaotPresupuesto.getValorCerrado() / smpaotPresupuesto.getValorPresupuesto()) *100.0;
				logger.debug("porcentajeReservado:"+porcentajeReservado);
				logger.debug("porcentajeCerrado:"+porcentajeCerrado);
				
				if(porcentajeReservado > presupuestoUmbral) {
					if(smpaotPresupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.TALLER)) {
						String mensaje = "Presupuesto Taller supera umbral: "+smpaotPresupuesto.getTaller();
						crearMensajeNotificacion(TemasNotificaciones.SUPERVISION, null , mensaje, parameter.getHeader());
						crearMensajeNotificacion(TemasNotificaciones.TALLER_BASE+smpaotPresupuesto.getTaller().getCodigo(), null , mensaje, parameter.getHeader());						
					}else
					if(smpaotPresupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.ENTIDAD)) {
						String mensaje = "Presupuesto organismo supera umbral: "+smpaotPresupuesto.getTaller();
						crearMensajeNotificacion(TemasNotificaciones.SUPERVISION, null , mensaje, parameter.getHeader());
						crearMensajeNotificacion(TemasNotificaciones.ENTIDAD_BASE+smpaotPresupuesto.getEntidad().getCodigo(), null , mensaje, parameter.getHeader());						
					}							
				}	
			}
		}catch(Exception e) {
			logger.error("Error al calcular alarmas presupuesto", e);
		}		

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
			map.put("coreName", otCoreConfig.getCoreName());
			map.put("coreVersion", otCoreConfig.getCoreVersion());
			map.put("loadTestData", otCoreConfig.getLoadTestData());
			map.put("systemUserId", otCoreConfig.getSystemUserId());
			map.put("systemUserName", otCoreConfig.getSystemUserName());
			map.put("multitenantMode", otCoreConfig.getMultiTenantMode());			
			map.put("tenantId", otCoreConfig.getTenantId());
			map.put("tenantSmForced", otCoreConfig.getTenantSmForced());	
		}else
		if(ManagerGetOptions.STATUS.name().equals(option)) {			
			map.put("coreName", otCoreConfig.getCoreName());
			map.put("enable", otCoreConfig.getCoreEnable());
			map.put("dataRepoEnable", otCoreConfig.getDatarepoEnable());	
		}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerGet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return JsonUtil.mapObjects2Json(map);
	}

	@Override
	public void smManagerSet(ManagerParameter parameter) throws SmException, Exception {
		if(isDebug) logger.debug("smManagerSet:"+parameter.getAction());

		if(ManagerSetOptions.SET_VAL.name().equals(parameter.getAction())) {				
			otCoreConfig.setMultiTenantMode(Boolean.valueOf(parameter.getParameters().getOrDefault("multiTenantMode", otCoreConfig.getMultiTenantMode().toString())));		
			otCoreConfig.setTenantId(parameter.getParameters().getOrDefault("tenantId", otCoreConfig.getTenantId()));
			otCoreConfig.setTenantSmForced(Boolean.valueOf(parameter.getParameters().getOrDefault("tenantSmForced", otCoreConfig.getTenantSmForced().toString())));
			otCoreConfig.setSystemUserName(parameter.getParameters().getOrDefault("systemUserName", otCoreConfig.getSystemUserName()));
			otCoreConfig.setSystemUserId(Long.valueOf(parameter.getParameters().getOrDefault("systemUserId", otCoreConfig.getSystemUserId().toString())));
		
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

	
	private void crearTemasNotificacion( ApiHeader header ) throws SmApiException, SmException {
		logger.debug("crearTemasNotificacion");
		
		try {
			SmpadataTemaCreateParameter temaParameter = new SmpadataTemaCreateParameter();
			temaParameter.setHeader( header );
	
			//******************************************************************************
			// TEMA PARA CREAR SOLICITUD
			//******************************************************************************	
	
			temaParameter.setCodigo(TemasNotificaciones.TODOS);
			temaParameter.setNombre("General");
			temaParameter.setHabilitado( true );
			temaParameter.setHabilitadoPerfilAdministrador(true); 
			temaParameter.setHabilitadoPerfilEntidad(true);
			temaParameter.setHabilitadoPerfilSupervisor(true);
			temaParameter.setHabilitadoPerfilTaller(true);		
			reportesClient.createTema(temaParameter);
			
			temaParameter.setCodigo(TemasNotificaciones.SISTEMA);
			temaParameter.setNombre("Sistema");
			temaParameter.setHabilitado( true );
			temaParameter.setHabilitadoPerfilAdministrador(true); 
			temaParameter.setHabilitadoPerfilEntidad(false);
			temaParameter.setHabilitadoPerfilSupervisor(false);
			temaParameter.setHabilitadoPerfilTaller(false);		
			reportesClient.createTema(temaParameter);			
			
			temaParameter.setCodigo(TemasNotificaciones.SUPERVISION);
			temaParameter.setNombre("Supervisión");
			temaParameter.setHabilitado( true );
			temaParameter.setHabilitadoPerfilAdministrador(true); 
			temaParameter.setHabilitadoPerfilEntidad(false);
			temaParameter.setHabilitadoPerfilSupervisor(true);
			temaParameter.setHabilitadoPerfilTaller(false);		
			reportesClient.createTema(temaParameter);			
			
			temaParameter.setCodigo(TemasNotificaciones.TALLERES);
			temaParameter.setNombre("Talleres");
			temaParameter.setHabilitado( true );
			temaParameter.setHabilitadoPerfilAdministrador(true); 
			temaParameter.setHabilitadoPerfilEntidad(false);
			temaParameter.setHabilitadoPerfilSupervisor(false);
			temaParameter.setHabilitadoPerfilTaller(true);		
			reportesClient.createTema(temaParameter);	
			
			//******************************************************************************
			// TEMA PARA NUEVA ORDEN DE TRABAJO
			//******************************************************************************
			temaParameter.setCodigo( TemasNotificaciones.NUEVA_ORDEN_DE_TRABAJO );
			temaParameter.setNombre("Nueva Orden de Trabajo");	
			temaParameter.setHabilitado( true );
			temaParameter.setHabilitadoPerfilAdministrador(true); 
			temaParameter.setHabilitadoPerfilEntidad(false);
			temaParameter.setHabilitadoPerfilSupervisor(true);
			temaParameter.setHabilitadoPerfilTaller(false);			
			reportesClient.createTema(temaParameter);	
			
			//******************************************************************************
			// TEMA PARA REVISAR Y ASIGNAR SOLICITUD
			//******************************************************************************
			temaParameter.setCodigo( TemasNotificaciones.SOLICITA_APROBACION );
			temaParameter.setNombre("Revisar y Asignar Solicitud");
			temaParameter.setHabilitado( true );
			temaParameter.setHabilitadoPerfilAdministrador(true); 
			temaParameter.setHabilitadoPerfilEntidad(false);
			temaParameter.setHabilitadoPerfilSupervisor(true);
			temaParameter.setHabilitadoPerfilTaller(false);			
			reportesClient.createTema(temaParameter);			
	
			//******************************************************************************
			// TEMA PARA RECOGER VEHICULO
			//******************************************************************************
			temaParameter.setCodigo(TemasNotificaciones.RECOGER_VEHICULO);
			temaParameter.setNombre("Recoger Vehiculo");
			temaParameter.setHabilitado( true );
			temaParameter.setHabilitadoPerfilAdministrador(true); 
			temaParameter.setHabilitadoPerfilEntidad(true);
			temaParameter.setHabilitadoPerfilSupervisor(true);
			temaParameter.setHabilitadoPerfilTaller(false);			
			reportesClient.createTema(temaParameter);
	
			//******************************************************************************
			// TEMA PARA RECIBIR NOTIFICACIÓN
			//******************************************************************************
			temaParameter.setCodigo( TemasNotificaciones.ORDEN_DE_TRABAJO_CERRADA );
			temaParameter.setNombre("Cierre OT");
			temaParameter.setHabilitado( true );
			temaParameter.setHabilitadoPerfilAdministrador(true); 
			temaParameter.setHabilitadoPerfilEntidad(true);
			temaParameter.setHabilitadoPerfilSupervisor(true);
			temaParameter.setHabilitadoPerfilTaller(false);			
			reportesClient.createTema(temaParameter);
	
			//******************************************************************************
			// TEMAS POR TALLER 
			//******************************************************************************
			List<SmpaotTaller> talleres = tallerRepository.findAll();
			for (SmpaotTaller smpaotTaller : talleres) {
				temaParameter.setCodigo( TemasNotificaciones.TALLER_BASE+smpaotTaller.getCodigo() );
				temaParameter.setNombre("Taller "+smpaotTaller.getNombre());
				temaParameter.setHabilitado( true );
				temaParameter.setHabilitadoPerfilAdministrador(true); 
				temaParameter.setHabilitadoPerfilEntidad(false);
				temaParameter.setHabilitadoPerfilSupervisor(false);
				temaParameter.setHabilitadoPerfilTaller(true);				
				reportesClient.createTema(temaParameter);			
			}
			
			List<SmpaotEntidad> entidades = entidadRepository.findAll();
			for (SmpaotEntidad smpaotEntidad : entidades) {
				temaParameter.setCodigo( TemasNotificaciones.ENTIDAD_BASE+smpaotEntidad.getCodigo() );
				temaParameter.setNombre("Organismo "+smpaotEntidad.getNombre());
				temaParameter.setHabilitado( true );
				temaParameter.setHabilitadoPerfilAdministrador(true); 
				temaParameter.setHabilitadoPerfilEntidad(true);
				temaParameter.setHabilitadoPerfilSupervisor(true);
				temaParameter.setHabilitadoPerfilTaller(false);				
				reportesClient.createTema(temaParameter);				
			}
		
		} catch (SmException e) {
			logger.error("Error creando tema notificacion:"+e);
		}		

	}
	
	
	
	private void crearMensajeNotificacion(String tema, SmpaotOrdenTrabajo ot, String contenido, ApiHeader header) throws SmApiException, SmException {
		logger.debug("crearMensajeNotificacion:: " + tema + ":" + contenido);
		
		try {
			String asunto = "Notificación del sistema";
			String mensajeId = "";
			if(ot != null) {
				String placaSigla = ot.getPlaca();
				if(!SmStringUtils.isEmpty(ot.getAlias()) && ot.getPlaca().equals(ot.getAlias())) {
					placaSigla = ot.getPlaca() +"/" + ot.getAlias();
				}
				
				mensajeId = " OT:" + ot.getId()+" Placa/Sigla:"+ placaSigla+" ";
			}
			
			if(TemasNotificaciones.TODOS.equals(tema) ) {
				asunto = "General"+mensajeId;
				contenido = contenido == null ? "Contenido para todos" : contenido;
			} else if(TemasNotificaciones.SUPERVISION.equals(tema) ) {
				asunto = "Supervisión"+mensajeId;
				contenido = contenido == null ? "Contenido para todos" : contenido;				
			} else if(TemasNotificaciones.TALLERES.equals(tema)) {
				asunto = "Notificación Taller"+mensajeId;
				contenido = contenido == null ? "Se ha creado una solicitud en el sistema" : contenido;
			} else if(TemasNotificaciones.RECOGER_VEHICULO.equals(tema)) {
				asunto = "Recoger Vehiculo"+mensajeId;
				contenido = contenido == null ? "El vehiculo esta listo para ser recogido" : contenido;
			} else if(TemasNotificaciones.NUEVA_ORDEN_DE_TRABAJO.equals(tema)) {
				asunto = "OT Nueva"+mensajeId;
				contenido = contenido == null ? "Se ha creado una orden de trabajo en el sistema" : contenido;
			} else if(TemasNotificaciones.ORDEN_DE_TRABAJO_CERRADA.equals(tema)) {
				asunto = "OT Cerrada"+mensajeId;
				contenido = contenido == null ? "Orden d etrabajo cerrada" : contenido;
			} else if(TemasNotificaciones.SOLICITA_APROBACION.equals(tema)) {
				asunto = "Solicita Aprobación"+mensajeId;
				contenido = contenido == null ? "OT en espera de aprobación de repuestos y/o mano de obra" : contenido;
			} else if(tema.startsWith(TemasNotificaciones.TALLER_BASE)) {
				asunto = "Notificación Taller"+mensajeId;
				contenido = contenido == null ? "Se ha actualizado una orden de trabajo en el sistema" : contenido;
			} else if(tema.startsWith(TemasNotificaciones.ENTIDAD_BASE)) {
				asunto = "Notificación Organismo"+mensajeId;
				contenido = contenido == null ? "Se ha actualizado una orden de trabajo en el sistema" : contenido;
			}
			
			
			SmpadataMensajeCreateParameter mensajeParameter = new SmpadataMensajeCreateParameter();
			mensajeParameter.setTema(tema);
			mensajeParameter.setAsunto(asunto);
			mensajeParameter.setContenido(contenido);
			mensajeParameter.setHeader(header);
			mensajeParameter.setFechaEnvio( LocalDateTime.now() );
			mensajeParameter.setUsuarioCreacion( buscarUsuarioCreacionNotificacion( header ) );
			reportesClient.createMensaje(mensajeParameter);
		} catch (SmException e) {
			logger.error("Error creando mensaje:"+e);
		}		
	}
	
	private String buscarUsuarioCreacionNotificacion( ApiHeader parameter ) throws SmApiException, SmException  {
		SmpasegUsuarioApi usuario = seguridadClient.findUsuario( new LongParameter( parameter.getUserId(), parameter ) );
		if( usuario != null ) {
			return usuario.getEmail();
		} else {
			return "Sistema";
		}
	}
	
	private void crearParametros(ApiHeader header) {
		logger.debug("crearParametros:");
		SmpaparParametroCreateParameter parameter = new SmpaparParametroCreateParameter();
		parameter.setHeader(header);
		try {
			parameter.setCodigo("presupuesto.umbral");
			parameter.setValor("90");
			parameter.setDescripcion("Porcentaje mínimo de uso del presupuesto para generar alarma. Ej: 90");
			parametrosClient.createParametro(parameter );
			
			parameter.setCodigo("ot.ans.diagnostico");
			parameter.setValor("3");
			parameter.setDescripcion("Número de dias máximo de OT en estado Diagnostico. Ej: 3");
			parametrosClient.createParametro(parameter );		
			
			parameter.setCodigo("ot.ans.en_proceso");
			parameter.setValor("15");
			parameter.setDescripcion("Número de dias máximo de OT en estado En-Proceso. Ej: 15");
			parametrosClient.createParametro(parameter );				
		} catch (SmException e) {
			logger.error("Error creando parametros:"+e);
		}
	}	
	
	/**
	 * Calcula la fecha limite del estado
	 * Debe ejecutarse antes d eactualizar el estado en la OT. para ver si es un estado nuevo
	 */
	private LocalDateTime calcularFechaLimite(SmpaotOrdenTrabajo ot, SmpaotEstadoOtApi nuevoEstado, ApiHeader header) {
		try {
			if( SmpaotEstadoOtApi.EN_PROCESO.equals(nuevoEstado) && !ot.getEstado().equals(SmpaotEstadoOt.EN_PROCESO)) {
				String valor = parametrosClient.getValorParametroByCodigo(new StringParameter("ot.ans.en_proceso", header));
				Long days = Long.valueOf(valor);
				return DateTimeUtils.now().plusDays(days);
			}
			
			if( SmpaotEstadoOtApi.DIAGNOSTICO.equals(nuevoEstado) && !ot.getEstado().equals(SmpaotEstadoOt.DIAGNOSTICO)) {
				String valor = parametrosClient.getValorParametroByCodigo(new StringParameter("ot.ans.diagnostico", header));
				Long days = Long.valueOf(valor);
				return DateTimeUtils.now().plusDays(days);
			}
			
		}catch(Exception e) {
			logger.error("Error en calcularFechaLimite:", e);
		}
		return null;
	}	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
