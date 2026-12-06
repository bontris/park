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
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotTrazabilidadOtRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotTipoMantenimientoRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotTallerRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotServiciosOtRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotRepuestosOtRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotPresupuestoRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotOrdenTrabajoRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotFormularioSalidaRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotFormularioIngresoRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotEntidadRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotContratoRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotContratoSlaRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotContratoSla;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotContratoSlaApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotContratoSlaListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.SaveSlaListParameter;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTrazabilidadOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTipoMantenimiento;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTaller;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotServiciosOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotRepuestosOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotPresupuesto;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotOrdenTrabajo;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioSalida;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioIngreso;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotEntidad;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotContrato;
import com.ospinternational.sm.smpa.service.bean.ot.OtService;
import com.ospinternational.sm.smpa.core.config.OtCoreConfig;
import com.ospinternational.sm.smpa.core.business.OtCoreBusiness;
import com.ospinternational.sm.smpa.api.util.ot.OtModelApiUtil;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTipoMantenimientoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotContratoListResponse;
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
import com.ospinternational.sm.json.common.JsonUtil;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.config.multitenant.async.TenantContext;
import com.ospinternational.sm.core.business.common.SmBaseCoreBusiness;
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
import com.ospinternational.sm.api.data.SmDashboardData;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.data.ComboItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.dao.DataIntegrityViolationException;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

import com.ospinternational.sm.api.parameter.SmDownloadFileParameter;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.util.filesystem.SmFileUtils;
import com.ospinternational.sm.util.string.SmStringUtils;
import com.ospinternational.sm.api.util.DashboardChartDataUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionNumberEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.chart.common.SmChartData;
import com.ospinternational.sm.chart.common.SmChartType;
import com.ospinternational.sm.api.enums.DatePeriodEnum;
import com.ospinternational.sm.api.enums.TypeValueConverter;
import com.ospinternational.sm.SmFileSystemMng;
import com.ospinternational.sm.api.data.AgregatedData;
import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.data.list.SmPagination;

import java.util.stream.Collectors;

import com.ospinternational.sm.smpa.api.client.entidades.EntidadesClient;
import com.ospinternational.sm.smpa.api.client.media.MediaClient;
import com.ospinternational.sm.smpa.api.client.ot.OtClient;
import com.ospinternational.sm.smpa.api.client.parametros.ParametrosClient;
import com.ospinternational.sm.smpa.api.client.reportes.ReportesClient;
import com.ospinternational.sm.smpa.api.client.repuestos.RepuestosClient;
import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotEstadoOtApi;
import com.ospinternational.sm.smpa.api.data.enums.reportes.SmpadataTipoNotificacionApi;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegCategoriaRolApi;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotCategoriaPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoOt;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotPrioridadOt;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegOrganizacionApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.api.defaults.enums.ot.FilterOtApi;
import com.ospinternational.sm.smpa.api.defaults.enums.seguridad.FilterSeguridadApi;
import com.ospinternational.sm.smpa.core.config.UserIdentityContext;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.smpa.api.defaults.enums.repuestos.FilterRepuestosApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;

import com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorEstado;
import com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorMes;

import com.ospinternational.sm.api.exception.SmApiException;
import com.ospinternational.sm.smpa.core.initdata.TemasNotificaciones;
import com.ospinternational.sm.smpa.api.parameter.reportes.EnviarNotificacionEmailParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.parametros.CalcularAnsParameter;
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
	private OtClient otClient;	
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("findOrdenTrabajo: %s", parameter));
		
		SmpaotOrdenTrabajo ordenTrabajo = otService.getOrdenTrabajoById(parameter.getData());		
		SmpaotOrdenTrabajoApi value = OtModelApiUtil.bindSmpaotOrdenTrabajoDb2Api(ordenTrabajo);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findOrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	/**
	 * R-02: fuerza el aislamiento por organizacion en los listados de ordenes de trabajo.
	 * Resuelve la organizacion del USUARIO AUTENTICADO (username del token via
	 * UserIdentityContext) consultando a seguridad, mapea su codigo al taller/entidad en el
	 * espacio de ids de OT y reemplaza cualquier filtro de taller/entidad enviado por el
	 * cliente por el de su propia organizacion. Roles amplios (ADMIN_DOMINIO/ADMINISTRADOR/
	 * SUPERVISOR) no se restringen. Si no hay identidad o no se puede resolver, no fuerza
	 * nada (fail-open) para no romper el trafico interno core-&gt;core ni la operacion.
	 */
	private void enforceOrganizacionScope(ListPageParameter parameter) {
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
			String scopeField;
			Long scopeId;
			if ("TALLER".equals(cat)) {
				SmpaotTaller t = tallerRepository.findByCodigo(codigo);
				if (t == null || t.getId() == null) {
					return;
				}
				scopeField = FilterOtApi.FIELD_TALLER;
				scopeId = t.getId();
			} else if ("ENTIDAD".equals(cat)) {
				SmpaotEntidad e = entidadRepository.findByCodigo(codigo);
				if (e == null || e.getId() == null) {
					return;
				}
				scopeField = FilterOtApi.FIELD_ENTIDAD;
				scopeId = e.getId();
			} else {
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
			fl.add(FindEntriesUtil.getFilterItemEntityId(scopeField, scopeId, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			parameter.setFilterList(fl);
			if (logger.isInfoEnabled()) {
				logger.info("R-02 scope OT: {}={} cat={} user={}", scopeField, scopeId, cat, username);
			}
		} catch (Exception ex) {
			if (logger.isWarnEnabled()) {
				logger.warn("R-02 scope OT: no se pudo resolver organizacion (fail-open): {}", ex.getClass().getSimpleName());
			}
		}
	}

	@Override
	public CountResponse countOrdenTrabajo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countOrdenTrabajo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countOrdenTrabajo: ***
		enforceOrganizacionScope(parameter);
//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countOrdenTrabajo(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesOrdenTrabajo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesOrdenTrabajo: ***
		enforceOrganizacionScope(parameter);
//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotOrdenTrabajo> list = otService.findEntriesOrdenTrabajo(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotOrdenTrabajoApi> listApi = new ArrayList<>();
		for (SmpaotOrdenTrabajo itemDb : list) {
			SmpaotOrdenTrabajoApi itemApi = OtModelApiUtil.bindSmpaotOrdenTrabajoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(otService.canDeleteOrdenTrabajo(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesOrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
		
	@Override
	public ValidationFieldResponse validateFieldOrdenTrabajo(ValidateFieldParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateFieldOrdenTrabajo: %s", parameter));
		
		ValidationField data = new ValidationField(true);
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateField_OrdenTrabajo: ***
		
		if("placa".equals(parameter.getField())) {		
			if(ordenTrabajoRepository.countByPlacaAndCierreIsNull(parameter.getValue()) > 0) {
				data.setOk(true);//TODO CAMBIO TEMPORAL PARA QUITAR VALIDACION D ECERACION
				data.setErrorCode(SmExceptionCodes.CODE_DUPLICATED.getCode());
				data.setErrorDetail("Ya existe una orden de trabajo para esa placa");
			}
		}

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new ValidationFieldResponse(data, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */

	@Autowired
	private SmpaotEntidadRepository entidadRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotEntidadApi> findEntidad(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntidad: %s", parameter));
		
		SmpaotEntidad entidad = otService.getEntidadById(parameter.getData());		
		SmpaotEntidadApi value = OtModelApiUtil.bindSmpaotEntidadDb2Api(entidad);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countEntidad(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countEntidad: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countEntidad(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesEntidad: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotEntidad> list = otService.findEntriesEntidad(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotEntidadApi> listApi = new ArrayList<>();
		for (SmpaotEntidad itemDb : list) {
			SmpaotEntidadApi itemApi = OtModelApiUtil.bindSmpaotEntidadDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("saveEntidad: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Entidad: ***


		SmpaotEntidad entidad = OtModelApiUtil.bindSmpaotEntidadApi2Db(parameter.getData());
		otService.saveEntidad(entidad);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(entidad.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteEntidad(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteEntidad: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deleteEntidad(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createEntidad(SmpaotEntidadCreateParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("createEntidad: %s", parameter));
		
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("findAllEntidad: %s", parameter));
		
		List<SmpaotEntidadApi> listApi = new ArrayList<>();

		List<SmpaotEntidad> list = entidadRepository.findAll();
		
		for(SmpaotEntidad entidad: list){
			listApi.add(OtModelApiUtil.bindSmpaotEntidadDb2Api(entidad));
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
		if(logger.isDebugEnabled())logger.debug(String.format("findTaller: %s", parameter));
		
		SmpaotTaller taller = otService.getTallerById(parameter.getData());		
		SmpaotTallerApi value = OtModelApiUtil.bindSmpaotTallerDb2Api(taller);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countTaller(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countTaller: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countTaller(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotTallerApi> findEntriesTaller(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTaller: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotTaller> list = otService.findEntriesTaller(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotTallerApi> listApi = new ArrayList<>();
		for (SmpaotTaller itemDb : list) {
			SmpaotTallerApi itemApi = OtModelApiUtil.bindSmpaotTallerDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("saveTaller: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Taller: ***


		SmpaotTaller taller = OtModelApiUtil.bindSmpaotTallerApi2Db(parameter.getData());
		otService.saveTaller(taller);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(taller.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteTaller(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteTaller: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deleteTaller(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createTaller(SmpaotTallerCreateParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("createTaller: %s", parameter));
		
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("findAllTaller: %s", parameter));
		
		List<SmpaotTallerApi> listApi = new ArrayList<>();

		List<SmpaotTaller> list = tallerRepository.findAll();
		
		for(SmpaotTaller taller: list){
			listApi.add(OtModelApiUtil.bindSmpaotTallerDb2Api(taller));
		}	
		

		return new SmpaotTallerListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos TipoMantenimiento
	 * ******************************************************************* */

	@Autowired
	private SmpaotTipoMantenimientoRepository tipoMantenimientoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotTipoMantenimientoApi> findTipoMantenimiento(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findTipoMantenimiento: %s", parameter));
		
		SmpaotTipoMantenimiento tipoMantenimiento = otService.getTipoMantenimientoById(parameter.getData());		
		SmpaotTipoMantenimientoApi value = OtModelApiUtil.bindSmpaotTipoMantenimientoDb2Api(tipoMantenimiento);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findTipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countTipoMantenimiento(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countTipoMantenimiento: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countTipoMantenimiento(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotTipoMantenimientoApi> findEntriesTipoMantenimiento(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTipoMantenimiento: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesTipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotTipoMantenimiento> list = otService.findEntriesTipoMantenimiento(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotTipoMantenimientoApi> listApi = new ArrayList<>();
		for (SmpaotTipoMantenimiento itemDb : list) {
			SmpaotTipoMantenimientoApi itemApi = OtModelApiUtil.bindSmpaotTipoMantenimientoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(otService.canDeleteTipoMantenimiento(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveTipoMantenimiento(DataParameter<SmpaotTipoMantenimientoApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveTipoMantenimiento: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_TipoMantenimiento: ***


		SmpaotTipoMantenimiento tipoMantenimiento = OtModelApiUtil.bindSmpaotTipoMantenimientoApi2Db(parameter.getData());
		otService.saveTipoMantenimiento(tipoMantenimiento);
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(tipoMantenimiento.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteTipoMantenimiento(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteTipoMantenimiento: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteTipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deleteTipoMantenimiento(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteTipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmpaotTipoMantenimientoListResponse findAllTipoMantenimiento(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllTipoMantenimiento: %s", parameter));
		
		List<SmpaotTipoMantenimientoApi> listApi = new ArrayList<>();

		List<SmpaotTipoMantenimiento> list = tipoMantenimientoRepository.findAll();
		
		for(SmpaotTipoMantenimiento tipoMantenimiento: list){
			listApi.add(OtModelApiUtil.bindSmpaotTipoMantenimientoDb2Api(tipoMantenimiento));
		}	
		

		return new SmpaotTipoMantenimientoListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */

	@Autowired
	private SmpaotTrazabilidadOtRepository trazabilidadOtRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotTrazabilidadOtApi> findTrazabilidadOt(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findTrazabilidadOt: %s", parameter));
		
		SmpaotTrazabilidadOt trazabilidadOt = otService.getTrazabilidadOtById(parameter.getData());		
		SmpaotTrazabilidadOtApi value = OtModelApiUtil.bindSmpaotTrazabilidadOtDb2Api(trazabilidadOt);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countTrazabilidadOt(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countTrazabilidadOt: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countTrazabilidadOt(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTrazabilidadOt: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotTrazabilidadOt> list = otService.findEntriesTrazabilidadOt(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotTrazabilidadOtApi> listApi = new ArrayList<>();
		for (SmpaotTrazabilidadOt itemDb : list) {
			SmpaotTrazabilidadOtApi itemApi = OtModelApiUtil.bindSmpaotTrazabilidadOtDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("findFormularioIngreso: %s", parameter));
		
		SmpaotFormularioIngreso formularioIngreso = otService.getFormularioIngresoById(parameter.getData());		
		SmpaotFormularioIngresoApi value = OtModelApiUtil.bindSmpaotFormularioIngresoDb2Api(formularioIngreso);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countFormularioIngreso(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countFormularioIngreso: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countFormularioIngreso(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesFormularioIngreso: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotFormularioIngreso> list = otService.findEntriesFormularioIngreso(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotFormularioIngresoApi> listApi = new ArrayList<>();
		for (SmpaotFormularioIngreso itemDb : list) {
			SmpaotFormularioIngresoApi itemApi = OtModelApiUtil.bindSmpaotFormularioIngresoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("saveFormularioIngreso: %s", parameter));
		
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
		if(logger.isDebugEnabled())logger.debug(String.format("findFormularioSalida: %s", parameter));
		
		SmpaotFormularioSalida formularioSalida = otService.getFormularioSalidaById(parameter.getData());		
		SmpaotFormularioSalidaApi value = OtModelApiUtil.bindSmpaotFormularioSalidaDb2Api(formularioSalida);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countFormularioSalida(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countFormularioSalida: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countFormularioSalida(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesFormularioSalida: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotFormularioSalida> list = otService.findEntriesFormularioSalida(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotFormularioSalidaApi> listApi = new ArrayList<>();
		for (SmpaotFormularioSalida itemDb : list) {
			SmpaotFormularioSalidaApi itemApi = OtModelApiUtil.bindSmpaotFormularioSalidaDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("saveFormularioSalida: %s", parameter));
		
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
		if(logger.isDebugEnabled())logger.debug(String.format("findRepuestosOt: %s", parameter));
		
		SmpaotRepuestosOt repuestosOt = otService.getRepuestosOtById(parameter.getData());		
		SmpaotRepuestosOtApi value = OtModelApiUtil.bindSmpaotRepuestosOtDb2Api(repuestosOt);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countRepuestosOt(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countRepuestosOt: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countRepuestosOt(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotRepuestosOtApi> findEntriesRepuestosOt(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesRepuestosOt: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotRepuestosOt> list = otService.findEntriesRepuestosOt(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotRepuestosOtApi> listApi = new ArrayList<>();
		for (SmpaotRepuestosOt itemDb : list) {
			SmpaotRepuestosOtApi itemApi = OtModelApiUtil.bindSmpaotRepuestosOtDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("saveRepuestosOt: %s", parameter));
		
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
		otClient.actualizaPresupuesto(new ActualizarPresupuestoParameter(parameter.getHeader(), null, repuestosOt.getOtId()));
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(repuestosOt.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteRepuestosOt(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteRepuestosOt: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteRepuestosOt: ***
		SmpaotRepuestosOt re = repuestosOtRepository.findOne(parameter.getData());
		Long otid = re.getOtId();	
//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deleteRepuestosOt(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteRepuestosOt: ***
		otService.actualizarTotalesOt(otid);
		otClient.actualizaPresupuesto(new ActualizarPresupuestoParameter(parameter.getHeader(), null, re.getOtId()));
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
		if(logger.isDebugEnabled())logger.debug(String.format("findServiciosOt: %s", parameter));
		
		SmpaotServiciosOt serviciosOt = otService.getServiciosOtById(parameter.getData());		
		SmpaotServiciosOtApi value = OtModelApiUtil.bindSmpaotServiciosOtDb2Api(serviciosOt);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countServiciosOt(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countServiciosOt: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countServiciosOt(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotServiciosOtApi> findEntriesServiciosOt(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesServiciosOt: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotServiciosOt> list = otService.findEntriesServiciosOt(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotServiciosOtApi> listApi = new ArrayList<>();
		for (SmpaotServiciosOt itemDb : list) {
			SmpaotServiciosOtApi itemApi = OtModelApiUtil.bindSmpaotServiciosOtDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("saveServiciosOt: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_ServiciosOt: ***


		SmpaotServiciosOt serviciosOt = OtModelApiUtil.bindSmpaotServiciosOtApi2Db(parameter.getData());
		StringParameter codigo= new StringParameter();
		codigo.setData(parameter.getData().getCodigoServicio());
		codigo.setHeader(parameter.getHeader());
		logger.debug("codigo:::::::::: " +codigo);
		SmparepServicioApi servicio = repuestosClient.getServicioPorCodigo(codigo);
		Double valorSinIva = 0.0;
		Double valorIva = 0.0;
		if(servicio.getPrecio() != null && servicio.getPorcentajeIva()!=null) {
			valorSinIva = parameter.getData().getUnidades() * servicio.getPrecio();
			valorIva = valorSinIva * (servicio.getPorcentajeIva()/100.0);
		}else {
			logger.warn("No se pudo calcular precio de servicio: "+servicio);
		}
		
		serviciosOt.setValorSinIva(valorSinIva);
		serviciosOt.setValorIva(valorIva);
		
		logger.debug("serviciosOt:::::::::: " +serviciosOt);
		otService.saveServiciosOt(serviciosOt);	
		otService.actualizarTotalesOt(serviciosOt.getOtId());
		otClient.actualizaPresupuesto(new ActualizarPresupuestoParameter(parameter.getHeader(), null, serviciosOt.getOtId()));
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(serviciosOt.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteServiciosOt(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteServiciosOt: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteServiciosOt: ***
		 SmpaotServiciosOt ser = serviciosOtRepository.findOne(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deleteServiciosOt(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteServiciosOt: ***
		otService.actualizarTotalesOt(ser.getOtId());
		otClient.actualizaPresupuesto(new ActualizarPresupuestoParameter(parameter.getHeader(), null, ser.getOtId()));
//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos Contrato
	 * ******************************************************************* */

	@Autowired
	private SmpaotContratoRepository contratoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotContratoApi> findContrato(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findContrato: %s", parameter));
		
		SmpaotContrato contrato = otService.getContratoById(parameter.getData());		
		SmpaotContratoApi value = OtModelApiUtil.bindSmpaotContratoDb2Api(contrato);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findContrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countContrato(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countContrato: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countContrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countContrato(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotContratoApi> findEntriesContrato(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesContrato: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesContrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotContrato> list = otService.findEntriesContrato(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotContratoApi> listApi = new ArrayList<>();
		for (SmpaotContrato itemDb : list) {
			SmpaotContratoApi itemApi = OtModelApiUtil.bindSmpaotContratoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(otService.canDeleteContrato(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesContrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveContrato(DataParameter<SmpaotContratoApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveContrato: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Contrato: ***


		SmpaotContrato contrato = OtModelApiUtil.bindSmpaotContratoApi2Db(parameter.getData());
		otService.saveContrato(contrato);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(contrato.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteContrato(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteContrato: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteContrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deleteContrato(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteContrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmpaotContratoListResponse findAllContrato(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllContrato: %s", parameter));
		
		List<SmpaotContratoApi> listApi = new ArrayList<>();

		List<SmpaotContrato> list = contratoRepository.findAllByOrderByCodigoAsc();
		
		for(SmpaotContrato contrato: list){
			listApi.add(OtModelApiUtil.bindSmpaotContratoDb2Api(contrato));
		}	
		

		return new SmpaotContratoListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */

	@Autowired
	private SmpaotPresupuestoRepository presupuestoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpaotPresupuestoApi> findPresupuesto(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findPresupuesto: %s", parameter));
		
		SmpaotPresupuesto presupuesto = otService.getPresupuestoById(parameter.getData());		
		SmpaotPresupuestoApi value = OtModelApiUtil.bindSmpaotPresupuestoDb2Api(presupuesto);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countPresupuesto(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countPresupuesto: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = otService.countPresupuesto(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpaotPresupuestoApi> findEntriesPresupuesto(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesPresupuesto: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpaotPresupuesto> list = otService.findEntriesPresupuesto(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpaotPresupuestoApi> listApi = new ArrayList<>();
		for (SmpaotPresupuesto itemDb : list) {
			SmpaotPresupuestoApi itemApi = OtModelApiUtil.bindSmpaotPresupuestoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("savePresupuesto: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Presupuesto: ***

		SmpaotPresupuesto presupuesto = OtModelApiUtil.bindSmpaotPresupuestoApi2Db(parameter.getData());
		otService.savePresupuesto(presupuesto);		
		
//		if(SmpaotEstadoPresupuesto.ACTIVO.equals(presupuesto.getEstado())) {
//			ActualizarPresupuestoParameter actualizarPresupuestoParameter=new ActualizarPresupuestoParameter();
//			actualizarPresupuestoParameter.setHeader(parameter.getHeader());
//			actualizarPresupuestoParameter.setPresupuestoId(presupuesto.getId());
//			otClient.actualizaPresupuesto(actualizarPresupuestoParameter);			
//		}

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(presupuesto.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deletePresupuesto(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deletePresupuesto: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deletePresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		otService.deletePresupuesto(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeletePresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	@Override
	public CreateItemDataResponse crearOT(CrearOtParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("crearOT:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_crearOT: ***
		
		LongParameter longParameter= new LongParameter(parameter.getHeader().getUserId(), parameter.getHeader());
		SmpasegUsuarioApi usuario = seguridadClient.findUsuario(longParameter);
		if(usuario == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Usuario no encontrado");		
		
		StringParameter stringParameter = new StringParameter(parameter.getPlaca(), parameter.getHeader());
		SmpaentVehiculoApi vehiculo = entidadesClient.getVehiculoPorPlaca(stringParameter);
		if(vehiculo == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Vehiculo no encontrado");
		SmpaotEntidad entidad = entidadRepository.findByCodigo(vehiculo.getEntidad().getCodigo());
		if(entidad == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Entidad no encontrada");
		
		//** calculo de reicidencia de la placa*//
		LocalDate endD= LocalDate.now();
		LocalDate startD= endD.minusMonths(6);
		
		List<FilterItem> filterList=new ArrayList<FilterItem>();
		
		filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_PLACA, parameter.getPlaca(), FilterConditionStringEnum.FIRST_EQUAL));
		filterList.add(FindEntriesUtil.getFilterItemDateBetween(FilterOtApi.FIELD_CREACION, startD, endD));
		
		Integer reincidencia= otService.countOrdenTrabajo(filterList);
		
		
		SmpaotOrdenTrabajo ot = new SmpaotOrdenTrabajo();
		ot.setPlaca(parameter.getPlaca());
		ot.setDescripcion(parameter.getDescripcion());
		ot.setUsuarioCreacion(usuario.getEmail());
		if(parameter.getPrioridad() != null)ot.setPrioridad(SmpaotPrioridadOt.valueOf(parameter.getPrioridad().name()));
		ot.setEntidadId(entidad.getId());
		
		ot.setAlias(vehiculo.getAlias());
		ot.setMarca(vehiculo.getMarca());
		ot.setSerie(vehiculo.getSerie());
		ot.setModelo(vehiculo.getModelo());
		ot.setClaseVehiculo(vehiculo.getClaseVehiculo());
		ot.setDatosExtraVehiculo(vehiculo.getModelo() +" "+vehiculo.getTipoCombustible());
		ot.setReincidente(reincidencia);
		ot.setFechaAnsEstado(calcularFechaLimite(ot, SmpaotEstadoOtApi.CREACION, parameter.getHeader()));
		try {
			otService.saveOrdenTrabajo(ot);
			otService.createTrazabilidadOt(ot.getId(), usuario.getEmail(), "OT nueva Creacion", "Creacion", ot.getFechaAnsEstado());
			
		}catch(DataIntegrityViolationException e){
			throw new SmException(SmExceptionCodes.CODE_DUPLICATED, "OT ya existe, espere un minuto para crearla nuevamente");
		}

		CreateItemData createItemData= new CreateItemData();
		createItemData.setSuccess(true);
		createItemData.setId(ot.getId());
		createItemData.setCode(ot.getPlaca());
		createItemData.setMsg("OT creada con exito");
		
		//Se crea mensaje para la creación de la ot
		crearMensajeNotificacion(TemasNotificaciones.NUEVA_ORDEN_DE_TRABAJO, ot, null, parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
		return new CreateItemDataResponse(createItemData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmBaseResponse editarOt(EditarOtParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("editarOt:%s", parameter));
		
	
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
		if(parameter.getTipoMantenimientoId()!=null)
		ot.setTipoMantenimientoId(parameter.getTipoMantenimientoId());
		otService.saveOrdenTrabajo(ot);	
			
		otService.createTrazabilidadOt(parameter.getOtId(), usuario.getEmail(), "Se cambia descripción de la OT", parameter.getDescripcion(), null);

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public CreateItemDataResponse actualizarOT(ActualizarOtParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("actualizarOT:%s", parameter));
		
	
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
		}else if(ot.getCierre()!=null && !(parameter.getNuevoEstado().equals(SmpaotEstadoOtApi.CERRADA) || parameter.getNuevoEstado().equals(SmpaotEstadoOtApi.CANCELADA))) {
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
				crearMensajeNotificacion(TemasNotificaciones.TALLER_BASE+ot.getTaller().getCodigo(), ot, "OT asignada", parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
			} 
			String contratoCode = parameter.getParametros().getOrDefault("contratoCode", null);
			if(contratoCode == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Falta codigo del contrato");
			 SmpaotContrato contrato = contratoRepository.findByCodigo(contratoCode);
			if(contrato == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "contrato no encontrado");
			ot.setContratoId(contrato.getId());
			String tipoMantenimientoCode = parameter.getParametros().getOrDefault("tipoMantenimientoCode", null);
			if(tipoMantenimientoCode == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Falta codigo del Tipo de manteniminento");
			SmpaotTipoMantenimiento tipoMantenimiento = tipoMantenimientoRepository.findByCodigo(tipoMantenimientoCode);
			if(tipoMantenimiento == null) throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Tipo de manteniminento no encontrado");
			ot.setTipoMantenimientoId(tipoMantenimiento.getId());
			
			break;
		case DIAGNOSTICO:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			break;
		case PENDIENTE_APROBAR:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			crearMensajeNotificacion(TemasNotificaciones.SOLICITA_APROBACION, ot, null, parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
			break;	
		case PENDIENTE_APROBAR_ENTIDAD:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			crearMensajeNotificacion(TemasNotificaciones.SOLICITA_APROBACION, ot, null, parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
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
			crearMensajeNotificacion(TemasNotificaciones.TALLER_BASE+ot.getTaller().getCodigo(), ot, "OT aprobada", parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
			break;			
		case EN_PROCESO:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			break;
		case LISTO_PARA_ENTREGA:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			crearMensajeNotificacion(TemasNotificaciones.ENTIDAD_BASE+ot.getEntidad().getCodigo(), ot, "Vehiculo listo para entrega", parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
			break;			
		case CERRADA:
			if(ot.getFormularioIngresoId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de ingreso");
			if(ot.getFormularioSalidaId()==null) throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "OT no tiene formulario de salida");
			
			//*Se setea la fecha de garantia para los repuesto en la OT */
			logger.debug("Calcula garantia!!!!");
			logger.debug("parameter.getOtId() : "+parameter.getOtId());
			List<SmpaotRepuestosOt> list = repuestosOtRepository.findByOtIdOrderByFecha(parameter.getOtId());
			try {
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
			} catch (Exception e) {
				logger.warn("No se encuentra el codigo del repuesto, Continua el proceso.");
			}
			
			crearMensajeNotificacion(TemasNotificaciones.ORDEN_DE_TRABAJO_CERRADA, ot, null, parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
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
		LocalDateTime fechaAnsCancelacion=null;
		if(SmpaotEstadoOt.ASIGNADA.equals(nuevoEstado)) fechaAnsCancelacion=calcularFechaCancelacionAutomatica(ot, parameter.getNuevoEstado(), parameter.getHeader());	
		ot.setEstado(nuevoEstado);
		ot.setAlarma(false); 
		ot.setFechaAnsEstado(fechaLimite);	
		ot.setFechaAnsCancelacion(fechaAnsCancelacion);
		otService.saveOrdenTrabajo(ot);		
		otService.createTrazabilidadOt(parameter.getOtId(), usuario.getEmail(), descripcion, parameter.getNotas(), fechaLimite);
		
		//Actualiza valores y presupuestos
		if(nuevoEstado.equals(SmpaotEstadoOt.CERRADA) || nuevoEstado.equals(SmpaotEstadoOt.CANCELADA)) {
			otService.actualizarTotalesOt(ot.getId());
			otClient.actualizaPresupuesto(new ActualizarPresupuestoParameter(parameter.getHeader(), null, ot.getId()));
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
		if(logger.isDebugEnabled())logger.debug(String.format("crearIngreso:%s", parameter));
		
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("agregarRepuesto:%s", parameter));
		
	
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
			
			//* verificar que el repuesto corresponda a la marca y serie del vehiculo  *//
		
			if(repuesto.getCategoriaTaller()==null) {
			
			List<FilterItem> filterList=new ArrayList<FilterItem>();
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_ID, repuesto.getId(), FilterConditionNumberEnum.FIRST_EQUAL));
			
			String[] id = { "id" };
			List<SmparepRepuestosPorTipoVehiculoApi> repuestosPorVehiculo = new ArrayList<>();
			ListPageParameter listpagepagination= new ListPageParameter();
			listpagepagination.setFilterList(filterList);
			listpagepagination.setPagination(new SmPagination(0,100,0,id, "DESC"));
			listpagepagination.setHeader(parameter.getHeader());
			
			repuestosPorVehiculo = repuestosClient.findEntriesRepuestosPorTipoVehiculo(listpagepagination);
			boolean existeRepuesto = false;
			
			logger.debug("el listado de los repuestosPorVehiculo es de ::::::::: "+repuestosPorVehiculo.size());
				for(SmparepRepuestosPorTipoVehiculoApi repuestoVehiculo:repuestosPorVehiculo) {
				
				 String marcaRepTipVehiculo = repuestoVehiculo.getTipoVehiculo().getMarca().getCodigo();
				 String serieRepTipVehiculo = repuestoVehiculo.getTipoVehiculo().getSerie().getCodigo();
				 
				 if(marcaRepTipVehiculo.equals(ot.getMarca()) && serieRepTipVehiculo.equals(ot.getSerie())) {					 
					 logger.debug("el repuestoVehiculo ::::::::: "+repuestoVehiculo.getRepuesto().getCodigo()+"-"+repuestoVehiculo.getRepuesto().getNombre()+" existe para la marca="+ot.getMarca() +"  y serie="+ot.getSerie()+" Continua el proceso...");
					 existeRepuesto=true;
				 }
				}
				
				if(!existeRepuesto) {					
						 logger.debug("el repuestoVehiculo ::::::::: "+repuesto.getCodigo()+" NO existe para esa marca y serie del vehiculo de la OT::::");
						 throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "El Repuesto de codigo="+repuesto.getCodigo()+ ". No se puede agregar porque no pertenece a la marca y serie del vehiculo de la OT ");
								
					 }
			}
			
			//*fin*//
			if(repuesto.getPrecioUnidad() != null && repuesto.getPorcentajeIva()!=null) {
				valorSinIva = parameter.getUnidades() * repuesto.getPrecioUnidad();
				valorIva = valorSinIva * (repuesto.getPorcentajeIva()/100.0);
			}else {
				logger.warn("No se pudo calcular precio de respuesto: "+repuesto);
			}
		}
		
		if(otService.validaPresupuesto(ot.getId(), valorSinIva+valorIva)==false) {
			CreateItemData createItemData= new CreateItemData();
			createItemData.setSuccess(false);
			createItemData.setId(null);
			createItemData.setCode(ot.getPlaca());
			createItemData.setMsg("No se puede agregar repuesto porque no hay presupuesto disponible");			
			return new CreateItemDataResponse(createItemData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());			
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
		otClient.actualizaPresupuesto(new ActualizarPresupuestoParameter(parameter.getHeader(), null, ot.getId()));
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("agregarServicio:%s", parameter));
		
	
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
		if(parameter.getUnidades() == null) parameter.setUnidades(1);
		if(parameter.getIdServicio() != null) {
			SmparepServicioApi servicio = repuestosClient.findServicio(new LongParameter(parameter.getIdServicio(), parameter.getHeader()));	
			if(servicio.getPrecio() != null && servicio.getPorcentajeIva()!=null) {
				valorSinIva = parameter.getUnidades() * servicio.getPrecio();
				valorIva = valorSinIva * (servicio.getPorcentajeIva()/100.0);
			}else {
				logger.warn("No se pudo calcular precio de servicio: "+servicio);
			}
		}	
		
		if(otService.validaPresupuesto(ot.getId(), valorSinIva+valorIva)==false) {
			CreateItemData createItemData= new CreateItemData();
			createItemData.setSuccess(false);
			createItemData.setId(null);
			createItemData.setCode(ot.getPlaca());
			createItemData.setMsg("No se puede agregar servicio porque no hay presupuesto disponible");			
			return new CreateItemDataResponse(createItemData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());			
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
				parameter.getAdicional(),
				parameter.getUnidades()
			);
		
		otService.actualizarTotalesOt(ot.getId());
		otClient.actualizaPresupuesto(new ActualizarPresupuestoParameter(parameter.getHeader(), null, ot.getId()));
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("crearSalida:%s", parameter));
		
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("getTrazabilidadOt:%s", parameter));
		
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("getRepuestosOT:%s", parameter));
		
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("getServiciosOT:%s", parameter));
		
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("getNuevosEstadoValidos:%s", parameter));
		
	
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
			list.add(new ComboItem("Creación", SmpaotEstadoOt.CREACION.name()));
			break;
		case DIAGNOSTICO:
			list.add(new ComboItem("Pendiente Aprobar", SmpaotEstadoOt.PENDIENTE_APROBAR.name()));	
			list.add(new ComboItem("Pendiente Aprobar Entidad", SmpaotEstadoOt.PENDIENTE_APROBAR_ENTIDAD.name()));
			list.add(new ComboItem("Diagnostico", SmpaotEstadoOt.DIAGNOSTICO.name()));
			list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));
			if(esAdminOSupervisor) list.add(new ComboItem("Asignar", SmpaotEstadoOt.ASIGNADA.name()));
			break;
		case PENDIENTE_APROBAR:
			if(esAdminOSupervisor) list.add(new ComboItem("Aprobado", SmpaotEstadoOt.APROBADO.name()));			
			list.add(new ComboItem("Pendiente Aprobar", SmpaotEstadoOt.PENDIENTE_APROBAR.name()));
			list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));
			list.add(new ComboItem("Diagnostico", SmpaotEstadoOt.DIAGNOSTICO.name()));
			break;	
		case PENDIENTE_APROBAR_ENTIDAD:
			if(esAdminOSupervisor) list.add(new ComboItem("Aprobado", SmpaotEstadoOt.APROBADO.name()));			
			list.add(new ComboItem("Pendiente Aprobar Entidad", SmpaotEstadoOt.PENDIENTE_APROBAR_ENTIDAD.name()));
			list.add(new ComboItem("Pendiente Aprobar", SmpaotEstadoOt.PENDIENTE_APROBAR.name()));
			list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));
			list.add(new ComboItem("Diagnostico", SmpaotEstadoOt.DIAGNOSTICO.name()));
			break;		
		case APROBADO:
			list.add(new ComboItem("En proceso", SmpaotEstadoOt.EN_PROCESO.name()));			
			if(esAdminOSupervisor) list.add(new ComboItem("Aprobado", SmpaotEstadoOt.APROBADO.name()));
			list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));
			list.add(new ComboItem("Pendiente Aprobar", SmpaotEstadoOt.PENDIENTE_APROBAR.name()));
			break;			
		case EN_PROCESO:
			list.add(new ComboItem("Listo para entrega", SmpaotEstadoOt.LISTO_PARA_ENTREGA.name()));			
			list.add(new ComboItem("Pendiente Aprobar", SmpaotEstadoOt.PENDIENTE_APROBAR.name()));
			list.add(new ComboItem("En proceso", SmpaotEstadoOt.EN_PROCESO.name()));
			list.add(new ComboItem("Cancelar", SmpaotEstadoOt.CANCELADA.name()));			
			break;
		case LISTO_PARA_ENTREGA:
			list.add(new ComboItem("Listo para entrega", SmpaotEstadoOt.LISTO_PARA_ENTREGA.name()));
			list.add(new ComboItem("En proceso", SmpaotEstadoOt.EN_PROCESO.name()));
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
			if(usuario.getRol().getCategoria().equals(SmpasegCategoriaRolApi.ADMINISTRADOR)) {
				list.add(new ComboItem("Creación", SmpaotEstadoOt.CREACION.name()));
			}			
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
		if(logger.isDebugEnabled())logger.debug(String.format("getDataTableroControl:%s", parameter));
		
	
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
			indicadores.put("VALOR DISPONIBLE", null);
			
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
			//Conversion calculo valores presupuesto. Del valor reservado se quita lo cerrado. Se calcula valor disponible
			if(indicadores.get("VALOR_RESERVADO")!=null && indicadores.get("VALOR_CERRADO")!=null) {
				double disponible = (double)indicadores.get("VALOR_PRESUPUESTO")-(double)indicadores.get("VALOR_RESERVADO");
				//el servervado, incluye lo cerrado, se resta para indicadores
				double reservado = (double)indicadores.get("VALOR_RESERVADO")-(double)indicadores.get("VALOR_CERRADO");				
				indicadores.put("VALOR_RESERVADO", reservado);
				indicadores.put("VALOR DISPONIBLE", disponible);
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
			else
				if(parameter.getTipoDatos().equals("PRESUPUESTO_POR_TALLER")) {
						List<AgregatedData> datos = ordenTrabajoRepository.presupuestoTalleres();
						List<String> seriesList = datos.stream().map(AgregatedData::getLabel).collect(Collectors.toList());		
						List<Object> xItems=  new ArrayList<Object>();
																		
						
						DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, TypeValueConverter.LONG, xItems);
						util.setInitContainerWith0(true);
						util.createContainer();
						
						for (AgregatedData dato : datos) {
							logger.debug(dato.toString());
							
							util.setValueDataMap("Valor Presupuesto", dato.getLabel(),  dato.getValue1());
							util.setValueDataMap("Valor Reservado", dato.getLabel(), dato.getValue2());
							util.setValueDataMap("Valor Cerrado", dato.getLabel(),  dato.getValue3());
						}				
						
						
						util.initializeChartData( "presupuestoTaller", "Presupuesto por Taller", "Taller", "Valor", SmChartType.BAR) ;
						SmChartData chartData = util.getDataInMultiMap();
						dashBoardData.setChartData(chartData);			
					}
				else
					if(parameter.getTipoDatos().equals("PRESUPUESTO_POR_ENTIDAD")) {
						List<AgregatedData> datos = ordenTrabajoRepository.presupuestoEntidades();
						List<String> seriesList = datos.stream().map(AgregatedData::getLabel).collect(Collectors.toList());		
						List<Object> xItems=  new ArrayList<Object>();
						
						
						DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, TypeValueConverter.LONG, xItems);
						util.setInitContainerWith0(true);
						util.createContainer();
						
						for (AgregatedData dato : datos) {
							logger.debug(dato.toString());
							util.setValueDataMap("Valor Presupuesto", dato.getLabel(),  dato.getValue1());
							util.setValueDataMap("Valor Reservado", dato.getLabel(), dato.getValue2());
							util.setValueDataMap("Valor Cerrado", dato.getLabel(),  dato.getValue3());
						}			
						
						
						util.initializeChartData( "presupuestoEntidad", "Presupuesto por Entidad", "Entidad", "Valor", SmChartType.BAR) ;
						SmChartData chartData = util.getDataInMultiMap();
						dashBoardData.setChartData(chartData);		
					}else
						if(parameter.getTipoDatos().equals("PRESUPUESTO_POR_CONTRATO")) {
							List<AgregatedData> datos = ordenTrabajoRepository.presupuestoContratos();
							List<String> seriesList = datos.stream().map(AgregatedData::getLabel).collect(Collectors.toList());		
							List<Object> xItems=  new ArrayList<Object>();
																			
							
							DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, TypeValueConverter.LONG, xItems);
							util.setInitContainerWith0(true);
							util.createContainer();
							
							for (AgregatedData dato : datos) {
								logger.debug(dato.toString());
								
								util.setValueDataMap("Valor Presupuesto", dato.getLabel(),  dato.getValue1());
								util.setValueDataMap("Valor Reservado", dato.getLabel(), dato.getValue2());
								util.setValueDataMap("Valor Cerrado", dato.getLabel(),  dato.getValue3());
							}				
							
							
							util.initializeChartData( "presupuestoContrato", "Presupuesto por Contrato", "Contrato", "Valor", SmChartType.BAR) ;
							SmChartData chartData = util.getDataInMultiMap();
							dashBoardData.setChartData(chartData);			
						}
					else
						if(parameter.getTipoDatos().equals("PRESUPUESTO_POR_ENTIDADID")) {
							List<AgregatedData> datos = ordenTrabajoRepository.presupuestoEntidadId(parameter.getEntidadId());
							List<String> seriesList = datos.stream().map(AgregatedData::getLabel).collect(Collectors.toList());		
							List<Object> xItems=  new ArrayList<Object>();
							
							
							DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, TypeValueConverter.LONG, xItems);
							util.setInitContainerWith0(true);
							util.createContainer();
							
							for (AgregatedData dato : datos) {
								logger.debug(dato.toString());
								
								util.setValueDataMap("Valor Presupuesto", dato.getLabel(),  dato.getValue1());
								util.setValueDataMap("Valor Reservado", dato.getLabel(), dato.getValue2());
								util.setValueDataMap("Valor Cerrado", dato.getLabel(),  dato.getValue3());
							}			
							
							
							util.initializeChartData( "presupuestoEntidadId", "Presupuesto por Entidad", "Entidad", "Valor", SmChartType.BAR) ;
							SmChartData chartData = util.getDataInMultiMap();
							dashBoardData.setChartData(chartData);	
					}
					else
						if(parameter.getTipoDatos().equals("PRESUPUESTO_POR_TALLERID")) {
							List<AgregatedData> datos = ordenTrabajoRepository.presupuestoTallerId(parameter.getTallerId());
							List<String> seriesList = datos.stream().map(AgregatedData::getLabel).collect(Collectors.toList());		
							List<Object> xItems=  new ArrayList<Object>();
							
							
							DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, TypeValueConverter.LONG, xItems);
							util.setInitContainerWith0(true);
							util.createContainer();
							
							for (AgregatedData dato : datos) {
								logger.debug(dato.toString());
								util.setValueDataMap("Valor Presupuesto", dato.getLabel(),  dato.getValue1());
								util.setValueDataMap("Valor Reservado", dato.getLabel(), dato.getValue2());
								util.setValueDataMap("Valor Cerrado", dato.getLabel(),  dato.getValue3());
							}		
								
								util.initializeChartData( "presupuestoTallerId", "Presupuesto por Taller", "Taller", "Valor", SmChartType.BAR) ;
								SmChartData chartData = util.getDataInMultiMap();
								dashBoardData.setChartData(chartData);		
					}else
						if(parameter.getTipoDatos().equals("PRESUPUESTO_POR_CONTRATOID")) {
							List<AgregatedData> datos = ordenTrabajoRepository.presupuestoContratosId(parameter.getContratoId());
							List<String> seriesList = datos.stream().map(AgregatedData::getLabel).collect(Collectors.toList());		
							List<Object> xItems=  new ArrayList<Object>();
																			
							
							DashboardChartDataUtil util = new DashboardChartDataUtil(seriesList, TypeValueConverter.LONG, xItems);
							util.setInitContainerWith0(true);
							util.createContainer();
							
							for (AgregatedData dato : datos) {
								logger.debug(dato.toString());
								
								util.setValueDataMap("Valor Presupuesto", dato.getLabel(),  dato.getValue1());
								util.setValueDataMap("Valor Reservado", dato.getLabel(), dato.getValue2());
								util.setValueDataMap("Valor Cerrado", dato.getLabel(),  dato.getValue3());
							}				
							
							
							util.initializeChartData( "presupuestoContratoId", "Presupuesto por Contrato", "Contrato", "Valor", SmChartType.BAR) ;
							SmChartData chartData = util.getDataInMultiMap();
							dashBoardData.setChartData(chartData);			
					}
				
		
		return new SmDashboardDataResponse(dashBoardData , ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public StringResponse cargaMasivaFacturas(CargaMasivaFacturasParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("cargaMasivaFacturas:%s", parameter));
		
	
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
							if( parts.length < tam ) { 
								result += "Linea: "+line;
								result+= " [Faltan datos para procesar]\n";
								numFilas ++;
							}else {
								for (int i = 0; i < tam; i++) {
									if(parts[i] == null) parts[i] = "0";
									//solo haga el proceso cuando encuentre el valor del id de la ot 
									if(i == 0) {
										SmpaotOrdenTrabajo ordenTrabajo = ordenTrabajoRepository.findOne(Long.parseLong(parts[i].trim()));
										if(ordenTrabajo == null) {
											result += "Linea: "+line;
											result += " [OT no encontrada]\n";
										} else {
											if(ordenTrabajo.getEstado().equals(SmpaotEstadoOt.FACTURADA)) {
												result += "Linea: "+line;
												result += " [la OT:"+ordenTrabajo.getId()+", se encuentra en estado FACTURADA]\n";
											} else {
												//verificando la placa del vehiculo
												//StringParameter stringParameter = new StringParameter(parts[1], parameter.getHeader());
												//SmpaentVehiculoApi vehiculo = entidadesClient.getVehiculoPorPlaca(stringParameter);
												String placa = parts[1].trim();
												if(!placa.equals(ordenTrabajo.getPlaca())) {
													result += "Linea: "+line;
													result += " [placa no coincide] "+ordenTrabajo.getPlaca()+" <> "+placa+"\n";
												}else {
													String descripcion = "";

													if ((parts[5].trim().compareToIgnoreCase("CERRADA") == 0)) {
														ordenTrabajo.setEstado(SmpaotEstadoOt.CERRADA);
													} else {
														if ((parts[5].trim().compareToIgnoreCase("FACTURADA") == 0)) {
															ordenTrabajo.setEstado(SmpaotEstadoOt.FACTURADA);
														} else {
															ordenTrabajo.setEstado(ordenTrabajo.getEstado());
														}
													}
													
													ordenTrabajo.setFacturaRepuestos(parts[3].trim());
													ordenTrabajo.setFacturaServicios(parts[4].trim());
													otService.saveOrdenTrabajo(ordenTrabajo); 
													
													//creando trazabilidad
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

		return new StringResponse(result, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmBaseResponse actualizarDatosVehiculo(ActualizarDatosVehiculoParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("actualizarDatosVehiculo:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_actualizarDatosVehiculo: ***
		
		List<SmpaotOrdenTrabajo> list = ordenTrabajoRepository.findByPlacaAndCierreIsNull(parameter.getPlaca());
		for (SmpaotOrdenTrabajo smpaotOrdenTrabajo : list) {
			smpaotOrdenTrabajo.setMarca(parameter.getMarca());
			smpaotOrdenTrabajo.setSerie(parameter.getSerie());
			smpaotOrdenTrabajo.setAlias(parameter.getAlias());
			smpaotOrdenTrabajo.setClaseVehiculo(parameter.getClaseVehiculo());
			smpaotOrdenTrabajo.setDatosExtraVehiculo(parameter.getDatosExtraVehiculo());
			otService.saveOrdenTrabajo(smpaotOrdenTrabajo);
			logger.info("Update datos "+smpaotOrdenTrabajo);
		}

return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmpaotContratoListResponse consultarContratos(ConsultarContratosParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("consultarContratos:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_consultarContratos: ***
		List<SmpaotContratoApi> listApi = new ArrayList<>();

		List<SmpaotContrato> list;
		if(parameter.getOrganizacionId() != null && parameter.getOrganizacionId() > 0){
			list = contratoRepository.findByOrganizacionId(parameter.getOrganizacionId());
		} else {
			list = contratoRepository.findByActivoTrueOrderByCodigoAsc();
		}
		if(list != null && list.size() > 0){
			for(SmpaotContrato contrato: list){
				listApi.add(OtModelApiUtil.bindSmpaotContratoDb2Api(contrato));
			}
		}
		return new SmpaotContratoListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Async
	@Override
	public SmBaseResponse actualizaPresupuesto(ActualizarPresupuestoParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("actualizaPresupuesto:%s", parameter));
		
		if( ! otCoreConfig.getTenantSmForced()) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_actualizaPresupuesto: ***
		
		if(parameter.getContratoId() == null && parameter.getOtId()==null) {
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, "Falta contratoId u otId");
		}
		
		Long contratoId = null;
		Long tallerId = null;
		Long entidadId = null;
		if(parameter.getContratoId() != null) {
			SmpaotContrato contrato = otService.getContratoById(parameter.getContratoId());
			contratoId=contrato.getId();
		}else {
			SmpaotOrdenTrabajo ot = otService.getOrdenTrabajoById(parameter.getOtId());
			contratoId = ot.getContratoId();
			tallerId=ot.getTallerId();
			entidadId=ot.getEntidadId();
		}
		
		List<SmpaotPresupuesto> presupuestos = presupuestoRepository.findByEstadoAndContratoId(SmpaotEstadoPresupuesto.ACTIVO, contratoId);
		
		for (SmpaotPresupuesto presupuesto : presupuestos) {	
			if(presupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.ENTIDAD)) {
				if(entidadId != null && entidadId!=presupuesto.getEntidadId()) continue; //salta
				List<AgregatedData> suma = ordenTrabajoRepository.sumValoresOtPresupuestoEntidad(contratoId, presupuesto.getEntidadId());
				if(suma.size()>0) {
					logger.debug("suma:"+suma);
					presupuesto.setValorReservado(suma.get(0).getValue1());
					presupuesto.setValorCerrado(suma.get(0).getValue2());
					presupuesto.setMensajesSistema("Ultima actualizacion: ot:"+DateTimeUtils.now());
					otService.savePresupuesto(presupuesto);
				}
			}else if(presupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.TALLER)) {
				if(tallerId != null && tallerId!=presupuesto.getTallerId()) continue; //salta
				List<AgregatedData> suma = ordenTrabajoRepository.sumValoresOtPresupuestoTaller(contratoId, presupuesto.getTallerId());
				if(suma.size()>0) {
					logger.debug("suma:"+suma);
					presupuesto.setValorReservado(suma.get(0).getValue1());
					presupuesto.setValorCerrado(suma.get(0).getValue2());
					presupuesto.setMensajesSistema("Ultima actualizacion: ot:"+DateTimeUtils.now());
					otService.savePresupuesto(presupuesto);
				}				
			}else if(presupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.TALLER_ENTIDAD)) {
				if(entidadId != null && entidadId!=presupuesto.getEntidadId() && tallerId != null && tallerId!=presupuesto.getTallerId()) continue; 
				List<AgregatedData> suma = ordenTrabajoRepository.sumValoresOtPresupuestoTallerEntidad(contratoId, presupuesto.getTallerId(), presupuesto.getEntidadId());
				if(suma.size()>0) {
					logger.debug("suma:"+suma);
					presupuesto.setValorReservado(suma.get(0).getValue1());
					presupuesto.setValorCerrado(suma.get(0).getValue2());
					presupuesto.setMensajesSistema("Ultima actualizacion: ot:"+DateTimeUtils.now());
					otService.savePresupuesto(presupuesto);
				}				
			}			
		}
		

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	@Async
	@Override
	public SmBaseResponse loadInitData(StringParameter parameter)  throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("loadInitData: %s", parameter));	
		
		if(Boolean.FALSE.equals(otCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadInitData: ***
		
		crearTemasNotificacion( parameter.getHeader() );
		
		crearParametros( parameter.getHeader() );

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Async
	@Override
	public SmBaseResponse processTask(StringParameter parameter) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("processTask: %s", parameter));
				
		if(Boolean.FALSE.equals(otCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:processTask: ***
		
		//**************************************************************
		// Verifica ANS vencimientos: alarmas y notificaciones
		//**************************************************************
		try {
			//TODO verificar falla local multitenant??
			List<SmpaotOrdenTrabajo> vencimientosOt = ordenTrabajoRepository.findByCierreNullAndFechaAnsEstadoBefore(DateTimeUtils.now());
			
			 logger.debug("tamaño lista venciadasot con ANS::::"+vencimientosOt.size());
			
			for (SmpaotOrdenTrabajo smpaotAnsOt : vencimientosOt) {
				 logger.debug("smpaotAnsOt.getId() ANS::::"+smpaotAnsOt.getId());
				SmpaotOrdenTrabajo ot = ordenTrabajoRepository.findOne(smpaotAnsOt.getId());
				
				if(Boolean.FALSE.equals(ot.getAlarma())) {
					ordenTrabajoRepository.updateAlarma(ot.getId(), true);
					crearMensajeNotificacion(TemasNotificaciones.SUPERVISION, ot , "Estado OT llego a fecha limite", parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
					if(ot.getTaller()!=null) 
					crearMensajeNotificacion(TemasNotificaciones.TALLER_BASE+ot.getTaller().getCodigo(), ot , "Estado OT llego a fecha limite", parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);		
					//TODO CREAR MENSAJES EMAIL
					// se crea el tipo de notificacion mail
					crearMensajeNotificacion(TemasNotificaciones.SUPERVISION, ot , "Estado OT llego a fecha limite se requiere atención", parameter.getHeader(),SmpadataTipoNotificacionApi.EMAIL);		
					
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
					if(smpaotPresupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.TALLER) && !Boolean.TRUE.equals(smpaotPresupuesto.getAlarmaGenerada())) {
						String mensaje = "Presupuesto Taller supera umbral: "+smpaotPresupuesto.getTaller().getNombre();
						crearMensajeNotificacion(TemasNotificaciones.SUPERVISION, null , mensaje, parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
						crearMensajeNotificacion(TemasNotificaciones.TALLER_BASE+smpaotPresupuesto.getTaller().getCodigo(), null , mensaje, parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);		
						smpaotPresupuesto.setAlarmaGenerada(true);
						otService.savePresupuesto(smpaotPresupuesto);
					}else
					if(smpaotPresupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.ENTIDAD) && !Boolean.TRUE.equals(smpaotPresupuesto.getAlarmaGenerada())) {
						String mensaje = "Presupuesto organismo supera umbral: "+smpaotPresupuesto.getEntidad().getNombre();
						crearMensajeNotificacion(TemasNotificaciones.SUPERVISION, null , mensaje, parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
						crearMensajeNotificacion(TemasNotificaciones.ENTIDAD_BASE+smpaotPresupuesto.getEntidad().getCodigo(), null , mensaje, parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);	
						smpaotPresupuesto.setAlarmaGenerada(true);
						otService.savePresupuesto(smpaotPresupuesto);						
					}else
					if(smpaotPresupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.TALLER_ENTIDAD) && !Boolean.TRUE.equals(smpaotPresupuesto.getAlarmaGenerada())) {
						String mensaje = "Presupuesto taller-entidad supera umbral: "+smpaotPresupuesto.getTaller().getNombre()+"-"+smpaotPresupuesto.getEntidad().getNombre();
						crearMensajeNotificacion(TemasNotificaciones.SUPERVISION, null , mensaje, parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
						crearMensajeNotificacion(TemasNotificaciones.TALLER_BASE+smpaotPresupuesto.getTaller().getCodigo(), null , mensaje, parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);
						crearMensajeNotificacion(TemasNotificaciones.ENTIDAD_BASE+smpaotPresupuesto.getEntidad().getCodigo(), null , mensaje, parameter.getHeader(),SmpadataTipoNotificacionApi.WEB);	
						smpaotPresupuesto.setAlarmaGenerada(true);
						otService.savePresupuesto(smpaotPresupuesto);						
					}							
				}	
			}
		}catch(Exception e) {
			logger.error("Error al calcular alarmas presupuesto", e);
		}	
		
		//**************************************************************
		// Verifica ANS canecalciones de OT
		//**************************************************************
		try {
			//TODO verificar falla local multitenant??
			List<SmpaotOrdenTrabajo> cancelarOt = ordenTrabajoRepository.findByCierreNullAndFechaAnsCancelacionBefore(DateTimeUtils.now());
			
			 logger.debug("tamaño lista cancelaciones con ANS::::"+cancelarOt.size());
			
			for (SmpaotOrdenTrabajo smpaotAnsOt : cancelarOt) {
				logger.debug("Cancela OT por ANS:"+smpaotAnsOt.getId());
				
				ActualizarOtParameter actualizarOtParameter=new ActualizarOtParameter();
				actualizarOtParameter.setHeader(parameter.getHeader());
				actualizarOtParameter.setOtId(smpaotAnsOt.getId());
				actualizarOtParameter.setNuevoEstado(SmpaotEstadoOtApi.CANCELADA);
				actualizarOtParameter.setNotas("OT Cancelada por el sistema. Se cumple ANS para cierre en estado asignada.");
				actualizarOT(actualizarOtParameter);		
			}
		}catch(Exception e) {
			logger.error("Error al calcular alarmas ANS OT", e);
		}		
		
		
		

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
	public void smManagerSet(ManagerParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("smManagerSet: %s", parameter));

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
	
	
	
	private void crearMensajeNotificacion(String tema, SmpaotOrdenTrabajo ot, String contenido, ApiHeader header, SmpadataTipoNotificacionApi tipo) throws SmApiException, SmException {
		logger.debug("crearMensajeNotificacion:: " + tema + ":" + contenido+" tipo:"+tipo);
		if(tipo.equals(SmpadataTipoNotificacionApi.WEB)){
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
		}else {
						
			//*ver envio de correo por el core de seguridad
			String title = "La Orden de trabajo ha superado en el tiempo de atención";
			//String nameUser = usuario.getNombre() + " " + (usuario.getApellidos() != null ? usuario.getApellidos() : "");
			
			String htmlBody= ""
					+ "<h2>" + title + "</h2>\r\n" + 
					"\r\n" + 
					"    <p>\r\n" +
					"       Cordial Saludo\r\n" +   
					"        <br>\r\n" + 
					"        <br>\r\n" +
					"		 La OT "+ot.getId() +" del sistema de gestión de parque automotor ha superado el\r\n" + 
					"		 umbral de ANS para OTs en el estado " +ot.getEstado().name() +". "	+
					"        <br>\r\n" + 
					"       Por favor ingresar al sistema y gestionar la OT.\r\n" + 
					"        <br>\r\n" + 
					"    </p>";
		
					
			
			//listdo de correos segun el estado de la ot
			
			List<String> correos = new ArrayList<>();	
			SmpasegOrganizacionApi taller=new SmpasegOrganizacionApi();
			String[] emailsTaller=null;
			String[] emails=null;
			StringParameter parametro=new StringParameter();
			String mailParametro=null;
			
			switch (ot.getEstado()) {
			
			case CREACION :
				parametro.setHeader(header);
				parametro.setData("email.supervisor.secretaria");
				mailParametro = parametrosClient.getValorParametroByCodigo(parametro);
				correos.add(mailParametro);
			    break;
			
			case ASIGNADA :
				emails = ot.getContrato().getCorreosNotificacion().split(";");
				for(String email:emails) {
					correos.add(email);
				}	
				
			    break;
				
			case DIAGNOSTICO :
				
				
				emails = ot.getContrato().getCorreosNotificacion().split(";");
				for(String email:emails) {
					correos.add(email);
				}
				
				parametro.setData(ot.getTaller().getCodigo());
				parametro.setHeader(header);
				 taller = seguridadClient.getOrganizacionPorCodigo(parametro);
				 emailsTaller = taller.getCorreosNotificacion().split(";");
					for(String email:emailsTaller) {
						correos.add(email);
					}
				
			    break;
			  
			case PENDIENTE_APROBAR_ENTIDAD :
				
	
				emails = ot.getContrato().getCorreosNotificacion().split(";");
				for(String email:emails) {
					correos.add(email);
				}
				parametro.setData(ot.getTaller().getCodigo());
				parametro.setHeader(header);
				SmpasegOrganizacionApi entidad = seguridadClient.getOrganizacionPorCodigo(parametro);
				String[] emailsEntidad = entidad.getCorreosNotificacion().split(";");
					for(String email:emailsEntidad) {
						correos.add(email);
					}
				parametro.setData("email.supervisor.secretaria");
				mailParametro = parametrosClient.getValorParametroByCodigo(parametro);
				correos.add(mailParametro);
				
			    break;
			case PENDIENTE_APROBAR :
	
	
				emails = ot.getContrato().getCorreosNotificacion().split(";");
				for(String email:emails) {
					correos.add(email);
				}
				parametro.setData("email.supervisor.secretaria");
				parametro.setHeader(header);
				mailParametro = parametrosClient.getValorParametroByCodigo(parametro);
				correos.add(mailParametro);
			    break;
				
			case CERRADA :
			
				emails = ot.getContrato().getCorreosNotificacion().split(";");
				for(String email:emails) {
					correos.add(email);
				}
				
				parametro.setData(ot.getTaller().getCodigo());
				parametro.setHeader(header);
				taller = seguridadClient.getOrganizacionPorCodigo(parametro);
				emailsTaller = taller.getCorreosNotificacion().split(";");
					for(String email:emailsTaller) {
					correos.add(email);
				}
				logger.debug("correos"+correos);
				
				
			    break;
			default:
				break;		  
			  
			}
			
			EnviarNotificacionEmailParameter notEmailParameter=new EnviarNotificacionEmailParameter();
			notEmailParameter.setHeader(header);		
			notEmailParameter.setCorreos(correos);
			notEmailParameter.setTema(tema);
			notEmailParameter.setAsunto(title);
			notEmailParameter.setContenido(htmlBody);
			notEmailParameter.setFechaEnvio( LocalDateTime.now() );
			notEmailParameter.setUsuarioCreacion( buscarUsuarioCreacionNotificacion( header ) );		
			reportesClient.enviarNotificacionEmail(notEmailParameter);
			
			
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
			parameter.setValor("5");
			parameter.setDescripcion("Número de dias máximo de OT en estado Diagnostico. Ej: 3");
			parametrosClient.createParametro(parameter );		
			
			parameter.setCodigo("ot.ans.en_proceso");
			parameter.setValor("15");
			parameter.setDescripcion("Número de dias máximo de OT en estado En-Proceso. Ej: 15");
			parametrosClient.createParametro(parameter );	
			
			parameter.setCodigo("ot.ans.nueva");
			parameter.setValor("1");
			parameter.setDescripcion("Número de dias máximo de OT en estado Nueva. Ej: 15");
			parametrosClient.createParametro(parameter );	
			
			parameter.setCodigo("ot.ans.asignada");
			parameter.setValor("2");
			parameter.setDescripcion("Número de dias máximo de OT en estado Asignada. Ej: 15");
			parametrosClient.createParametro(parameter );	
			
			parameter.setCodigo("ot.ans.aprobar_entidad");
			parameter.setValor("3");
			parameter.setDescripcion("Número de dias máximo de OT en estado En pendiente Aprobar Entidad. Ej: 15");
			parametrosClient.createParametro(parameter );	
			
			parameter.setCodigo("ot.ans.aprobar");
			parameter.setValor("2");
			parameter.setDescripcion("Número de dias máximo de OT en estado En pendiente Aprobar. Ej: 15");
			parametrosClient.createParametro(parameter );
			
			parameter.setCodigo("ot.ans.aprobado");
			parameter.setValor("1");
			parameter.setDescripcion("Número de dias máximo de OT en estado Aprobado. Ej: 15");
			parametrosClient.createParametro(parameter );	
			
			parameter.setCodigo("ot.ans.listo_entrega");
			parameter.setValor("2");
			parameter.setDescripcion("Número de dias máximo de OT en estado Listo para entrega. Ej: 15");
			parametrosClient.createParametro(parameter );	
			
			parameter.setCodigo("email.supervisor.secretaria");
			parameter.setValor("andresf.garcia@medellin.gov.co");
			parameter.setDescripcion("Correo electrónico supervisor secretaria");
			parametrosClient.createParametro(parameter );
			
			parameter.setCodigo("ot.asignada.ans_cancelacion");
			parameter.setValor("3");
			parameter.setDescripcion("Número de dias máximo de OT en estado Asignada antes de proceder a cancelación automatica. Ej: 3");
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
			String parametroCode=null;
			if( SmpaotEstadoOtApi.EN_PROCESO.equals(nuevoEstado) && !ot.getEstado().equals(SmpaotEstadoOt.EN_PROCESO)) {
				parametroCode="ot.ans.en_proceso";
			}else			
			if( SmpaotEstadoOtApi.DIAGNOSTICO.equals(nuevoEstado) && !ot.getEstado().equals(SmpaotEstadoOt.DIAGNOSTICO)) {
				parametroCode="ot.ans.diagnostico";
			}else
			if( SmpaotEstadoOtApi.CREACION.equals(nuevoEstado) ) {
				parametroCode="ot.ans.nueva";
			}else
			if( SmpaotEstadoOtApi.ASIGNADA.equals(nuevoEstado) && !ot.getEstado().equals(SmpaotEstadoOt.ASIGNADA)) {
				parametroCode="ot.ans.asignada";
			}else
			if( SmpaotEstadoOtApi.PENDIENTE_APROBAR.equals(nuevoEstado) && !ot.getEstado().equals(SmpaotEstadoOt.PENDIENTE_APROBAR)) {
				parametroCode="ot.ans.aprobar";
			}else
			if( SmpaotEstadoOtApi.PENDIENTE_APROBAR_ENTIDAD.equals(nuevoEstado) && !ot.getEstado().equals(SmpaotEstadoOt.PENDIENTE_APROBAR_ENTIDAD)) {
				parametroCode="ot.ans.aprobar_entidad";
			}else
			if( SmpaotEstadoOtApi.APROBADO.equals(nuevoEstado) && !ot.getEstado().equals(SmpaotEstadoOt.APROBADO)) {
				parametroCode="ot.ans.aprobado";
			}else
			if( SmpaotEstadoOtApi.LISTO_PARA_ENTREGA.equals(nuevoEstado) && !ot.getEstado().equals(SmpaotEstadoOt.LISTO_PARA_ENTREGA)) {
					parametroCode="ot.ans.listo_entrega";
			}
			
			if(parametroCode!=null) {
				String valor ="0";
				if (parametroCode.equals("ot.ans.en_proceso")) {
					
					if(ot.getTipoMantenimiento().getAnsEnProceso()!=null) {
						
						 valor =ot.getTipoMantenimiento().getAnsEnProceso().toString();
					}else {
						 valor = parametrosClient.getValorParametroByCodigo(new StringParameter(parametroCode, header));
					}
					
				}else {
					 valor = parametrosClient.getValorParametroByCodigo(new StringParameter(parametroCode, header));
					
				}
					
				Long days = Long.valueOf(valor);
				CalcularAnsParameter parameter=new CalcularAnsParameter();
				parameter.setDias(days);
				parameter.setHeader(header);
				logger.debug("Fecha calculada para ANS::"+parametrosClient.calcularAns(parameter));
				return parametrosClient.calcularAns(parameter);							
			}

		}catch(Exception e) {
			logger.error("Error en calcularFechaLimite:", e);
		}
		logger.warn("calcularFechaLimite retorna null:"+ot);
		return null;
	}	
	
	private LocalDateTime calcularFechaCancelacionAutomatica(SmpaotOrdenTrabajo ot, SmpaotEstadoOtApi nuevoEstado, ApiHeader header) {
		try {
			
			if( SmpaotEstadoOtApi.ASIGNADA.equals(nuevoEstado) && !ot.getEstado().equals(SmpaotEstadoOt.ASIGNADA)) {
				String valor = parametrosClient.getValorParametroByCodigo(new StringParameter("ot.asignada.ans_cancelacion", header));				
				Long days = Long.valueOf(valor);
				CalcularAnsParameter parameter=new CalcularAnsParameter();
				parameter.setDias(days);
				parameter.setHeader(header);
				logger.debug("Fecha calculada para ANS::"+parametrosClient.calcularAns(parameter));
				return parametrosClient.calcularAns(parameter);		
			}

		}catch(Exception e) {
			logger.error("Error en calcularFechaCancelacionAutomatica:", e);
		}
		logger.warn("calcularFechaCancelacionAutomatica retorna null:"+ot);
		return null;
	}




//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos ContratoSla
	 * ******************************************************************* */

	@Autowired
	private SmpaotContratoSlaRepository contratoSlaRepository;

	@Override
	public SmpaotContratoSlaListResponse findSlaByContrato(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findSlaByContrato: %s", parameter));

		List<SmpaotContratoSlaApi> listApi = new ArrayList<>();
		List<SmpaotContratoSla> list = contratoSlaRepository.findByContratoIdOrderByActividadAsc(parameter.getData());
		if(list != null) {
			for(SmpaotContratoSla sla : list){
				listApi.add(bindSlaDb2Api(sla));
			}
		}
		return new SmpaotContratoSlaListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}

	@Override
	public SmBaseResponse saveSlaList(SaveSlaListParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveSlaList: %s", parameter));

		Long contratoId = parameter.getContratoId();
		if(contratoId == null) {
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, "contratoId es requerido");
		}

		List<SmpaotContratoSlaApi> incoming = parameter.getSlaList();
		if(incoming == null || incoming.isEmpty()) {
			return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		}

		for(SmpaotContratoSlaApi item : incoming) {
			if(item.getActividad() == null || item.getActividad().isEmpty()) continue;

			// upsert por (contratoId, actividad)
			SmpaotContratoSla existing = contratoSlaRepository.findByContratoIdAndActividad(contratoId, item.getActividad());
			SmpaotContratoSla entity = (existing != null) ? existing : new SmpaotContratoSla();
			entity.setContratoId(contratoId);
			entity.setActividad(item.getActividad());
			entity.setMinimo(item.getMinimo());
			entity.setUnidadMinimo(item.getUnidadMinimo());
			entity.setMaximo(item.getMaximo());
			entity.setUnidadMaximo(item.getUnidadMaximo());
			entity.setNotas(item.getNotas());
			entity.setDeleted(false);
			contratoSlaRepository.save(entity);
		}

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}

	private SmpaotContratoSlaApi bindSlaDb2Api(SmpaotContratoSla db) {
		if(db == null) return null;
		SmpaotContratoSlaApi api = new SmpaotContratoSlaApi();
		api.setId(db.getId());
		api.setContratoId(db.getContratoId());
		api.setActividad(db.getActividad());
		api.setMinimo(db.getMinimo());
		api.setUnidadMinimo(db.getUnidadMinimo());
		api.setMaximo(db.getMaximo());
		api.setUnidadMaximo(db.getUnidadMaximo());
		api.setNotas(db.getNotas());
		return api;
	}

}
