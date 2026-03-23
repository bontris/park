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
import com.ospinternational.sm.smpa.api.util.reportes.ReportesModelApiUtil;
import com.ospinternational.sm.smpa.core.business.ReportesCoreBusiness;
import com.ospinternational.sm.smpa.core.config.ReportesCoreConfig;
import com.ospinternational.sm.smpa.service.bean.reportes.ReportesService;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataTemaResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataTemaListResponse;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataTemaRepository;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataSuscripcionTemaResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataSuscripcionTemaListResponse;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataSuscripcionTemaRepository;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataMensajeResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataMensajeListResponse;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataMensajeRepository;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionListResponse;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataNotificacionRepository;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionesData;
import com.ospinternational.sm.smpa.api.response.reportes.SuscripcionesDataResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.ActualizarSuscripcionesParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.CambiarEstadoNotificacionesParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegCategoriaRolApi;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionData;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.aws.ses.AwsEmailInterface;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Component("reportesCoreBusiness")
@EnableAsync
public class ReportesCoreBusinessImpl extends SmBaseCoreBusiness implements ReportesCoreBusiness {
	
	@Autowired
	private ReportesService reportesService;	
	
	@Autowired
	private ReportesCoreConfig reportesCoreConfig;	
	
	@Autowired
	private SpringLiquibase liquibase;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

	@Autowired
	private SeguridadClient seguridadClient;
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Tema
	 * ******************************************************************* */

	@Autowired
	private SmpadataTemaRepository temaRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpadataTemaApi> findTema(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findTema:"+parameter);
		
		SmpadataTema tema = reportesService.getTemaById(parameter.getData());		
		SmpadataTemaApi value = ReportesModelApiUtil.bindSmpadataTemaDb2Api(tema);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countTema(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countTema:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = reportesService.countTema(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpadataTemaApi> findEntriesTema(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesTema:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpadataTema> list = reportesService.findEntriesTema(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpadataTemaApi> listApi = new ArrayList<SmpadataTemaApi>();
		for (SmpadataTema itemDb : list) {
			SmpadataTemaApi itemApi = ReportesModelApiUtil.bindSmpadataTemaDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(reportesService.canDeleteTema(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveTema(DataParameter<SmpadataTemaApi> parameter) throws SmException  {
		if(isDebug) logger.debug("saveTema:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Tema: ***


		SmpadataTema tema = ReportesModelApiUtil.bindSmpadataTemaApi2Db(parameter.getData());
		reportesService.saveTema(tema);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(tema.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteTema(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteTema:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		reportesService.deleteTema(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createTema(SmpadataTemaCreateParameter parameter) throws SmException {
		if(isDebug) logger.debug("createTema:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Tema: ***

		Long id = reportesService.createTema(
			parameter.getCodigo()
			, parameter.getNombre()
			, parameter.getHabilitado()
			, parameter.getHabilitadoPerfilAdministrador()
			, parameter.getHabilitadoPerfilSupervisor()
			, parameter.getHabilitadoPerfilEntidad()
			, parameter.getHabilitadoPerfilTaller()
		);
		return new IdResponse(id, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}
	
	/* **********************************************************************
	 * Metodos SuscripcionTema
	 * ******************************************************************* */

	@Autowired
	private SmpadataSuscripcionTemaRepository suscripcionTemaRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpadataSuscripcionTemaApi> findSuscripcionTema(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findSuscripcionTema:"+parameter);
		
		SmpadataSuscripcionTema suscripcionTema = reportesService.getSuscripcionTemaById(parameter.getData());		
		SmpadataSuscripcionTemaApi value = ReportesModelApiUtil.bindSmpadataSuscripcionTemaDb2Api(suscripcionTema);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countSuscripcionTema(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countSuscripcionTema:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = reportesService.countSuscripcionTema(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesSuscripcionTema:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpadataSuscripcionTema> list = reportesService.findEntriesSuscripcionTema(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpadataSuscripcionTemaApi> listApi = new ArrayList<SmpadataSuscripcionTemaApi>();
		for (SmpadataSuscripcionTema itemDb : list) {
			SmpadataSuscripcionTemaApi itemApi = ReportesModelApiUtil.bindSmpadataSuscripcionTemaDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(reportesService.canDeleteSuscripcionTema(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	/* **********************************************************************
	 * Metodos Mensaje
	 * ******************************************************************* */

	@Autowired
	private SmpadataMensajeRepository mensajeRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpadataMensajeApi> findMensaje(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findMensaje:"+parameter);
		
		SmpadataMensaje mensaje = reportesService.getMensajeById(parameter.getData());		
		SmpadataMensajeApi value = ReportesModelApiUtil.bindSmpadataMensajeDb2Api(mensaje);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countMensaje(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countMensaje:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = reportesService.countMensaje(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpadataMensajeApi> findEntriesMensaje(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesMensaje:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpadataMensaje> list = reportesService.findEntriesMensaje(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpadataMensajeApi> listApi = new ArrayList<SmpadataMensajeApi>();
		for (SmpadataMensaje itemDb : list) {
			SmpadataMensajeApi itemApi = ReportesModelApiUtil.bindSmpadataMensajeDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(reportesService.canDeleteMensaje(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveMensaje(DataParameter<SmpadataMensajeApi> parameter) throws SmException  {
		if(isDebug) logger.debug("saveMensaje:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Mensaje: ***


		SmpadataMensaje mensaje = ReportesModelApiUtil.bindSmpadataMensajeApi2Db(parameter.getData());
		reportesService.saveMensaje(mensaje);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(mensaje.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteMensaje(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteMensaje:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		reportesService.deleteMensaje(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createMensaje(SmpadataMensajeCreateParameter parameter) throws SmException {
		if(isDebug) logger.debug("createMensaje:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Mensaje: ***

		Long id = reportesService.createMensaje(
			parameter.getTema() //TODO Implementar ajuste: Tipo de campo: Entity
			, parameter.getAsunto()
			, parameter.getContenido()
			, parameter.getFechaEnvio()
			, parameter.getUsuarioCreacion()
		);
		return new IdResponse(id, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}
	
	/* **********************************************************************
	 * Metodos Notificacion
	 * ******************************************************************* */

	@Autowired
	private SmpadataNotificacionRepository notificacionRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpadataNotificacionApi> findNotificacion(LongParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findNotificacion:"+parameter);
		
		SmpadataNotificacion notificacion = reportesService.getNotificacionById(parameter.getData());		
		SmpadataNotificacionApi value = ReportesModelApiUtil.bindSmpadataNotificacionDb2Api(notificacion);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countNotificacion(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("countNotificacion:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = reportesService.countNotificacion(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpadataNotificacionApi> findEntriesNotificacion(ListPageParameter parameter) throws SmException  {
		if(isDebug) logger.debug("findEntriesNotificacion:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpadataNotificacion> list = reportesService.findEntriesNotificacion(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpadataNotificacionApi> listApi = new ArrayList<SmpadataNotificacionApi>();
		for (SmpadataNotificacion itemDb : list) {
			SmpadataNotificacionApi itemApi = ReportesModelApiUtil.bindSmpadataNotificacionDb2Api(itemDb);
			if(!parameter.getFastQuery()) {
				itemApi.setCanDelete(reportesService.canDeleteNotificacion(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	

	
	@Override
	public SmBaseResponse deleteNotificacion(LongParameter parameter) throws SmException {
		if(isDebug) logger.debug("deleteNotificacion:"+parameter);
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		reportesService.deleteNotificacion(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	@Override
	public SuscripcionesDataResponse consultaSuscripcionesNotificaciones(StringParameter parameter) throws SmException {
		if(isDebug) logger.debug("consultaSuscripcionesNotificaciones:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_consultaSuscripcionesNotificaciones: ***
		SuscripcionesData suscripcionesData = new SuscripcionesData();
		List<SuscripcionData> listaSuscripciones = new ArrayList<SuscripcionData>();
		suscripcionesData.setListaSuscripciones(listaSuscripciones);
		
		
		List<SmpadataTema> temas = new ArrayList<SmpadataTema>(); // temaRepository.findAll();//TODO CAMBIAR POR PERFIL
		String rolCode = parameter.getData();
		
		//Busco los temas por el rol
		if ( SmpasegCategoriaRolApi.ADMINISTRADOR.name().equals( rolCode ) ) {
			temas = temaRepository.findByHabilitadoPerfilAdministrador(true);
		} else if ( SmpasegCategoriaRolApi.SUPERVISOR.name().equals( rolCode ) ) {
			temas = temaRepository.findByHabilitadoPerfilSupervisor(true);
		} else if ( SmpasegCategoriaRolApi.TALLER.name().equals( rolCode ) ) {
			temas = temaRepository.findByHabilitadoPerfilTaller( true );
			//Busco el usuario para teler el codigo d ela organizacion (entidad)
			SmpasegUsuarioApi usuario = seguridadClient.findUsuario( new LongParameter( parameter.getHeader().getUserId(), parameter.getHeader() ) );			
			SmpadataTema tema = temaRepository.findByCodigo("TALLER-"+usuario.getOrganizacion().getCodigo());
			if(tema != null) temas.add(tema);
		} else if ( SmpasegCategoriaRolApi.ENTIDAD.name().equals( rolCode ) ) {
			temas = temaRepository.findByHabilitadoPerfilEntidad( true );
			//Busco el usuario para teler el codigo d ela organizacion (entidad)
			SmpasegUsuarioApi usuario = seguridadClient.findUsuario( new LongParameter( parameter.getHeader().getUserId(), parameter.getHeader() ) );			
			SmpadataTema tema = temaRepository.findByCodigo("ENTIDAD-"+usuario.getOrganizacion().getCodigo());
			if(tema != null) temas.add(tema);			
		}
		
		for (SmpadataTema smpadataTema : temas) {
			Boolean activo= suscripcionTemaRepository.existsByTemaIdAndUsuarioId(smpadataTema.getId(), parameter.getHeader().getUserId());
			listaSuscripciones.add(new SuscripcionData(smpadataTema.getId(), smpadataTema.getNombre(), activo));
		}

		return new SuscripcionesDataResponse(suscripcionesData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmBaseResponse actualizarSuscripciones(ActualizarSuscripcionesParameter parameter) throws SmException {
		if(isDebug) logger.debug("actualizarSuscripciones:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_actualizarSuscripciones: ***
		
		for( SuscripcionData suscripcion : parameter.getListaSuscripciones()) {
			Boolean activo= suscripcionTemaRepository.existsByTemaIdAndUsuarioId(suscripcion.getIdTema(), parameter.getHeader().getUserId());
			if(suscripcion.getActiva() && !activo) {
				reportesService.createSuscripcionTema(suscripcion.getIdTema(), parameter.getHeader().getUserId());
			}else
			if(!suscripcion.getActiva() && activo) {
				suscripcionTemaRepository.deleteByTemaIdAndUsuarioId(suscripcion.getIdTema(), parameter.getHeader().getUserId());
			}			
		}

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmpadataNotificacionListResponse consultarNotificaciones(SmBaseParameter parameter) throws SmException {
		if(isDebug) logger.debug("consultarNotificaciones:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_consultarNotificaciones: ***


		List<SmpadataNotificacion> list = notificacionRepository.findTop5ByUsuarioIdAndEntregadoFalseOrderByFechaAsc(parameter.getHeader().getUserId());
		
		//Agrega canDelete a POJO
		List<SmpadataNotificacionApi> listApi = new ArrayList<SmpadataNotificacionApi>();
		for (SmpadataNotificacion itemDb : list) {
			SmpadataNotificacionApi itemApi = ReportesModelApiUtil.bindSmpadataNotificacionDb2Api(itemDb);	
			listApi.add(itemApi);			
			notificacionRepository.updateEntregado(itemDb.getId(), true, DateTimeUtils.now());
		}
		
		return new SmpadataNotificacionListResponse(listApi , ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmBaseResponse cambiarEstadoNotificaciones(CambiarEstadoNotificacionesParameter parameter) throws SmException {
		if(isDebug) logger.debug("cambiarEstadoNotificaciones:"+parameter);
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_cambiarEstadoNotificaciones: ***
		
		SmpadataNotificacion notificacion = notificacionRepository.findOne(parameter.getNotificationId());
		//TODO agregar validaciones. no cualquier cambio debe ser valido
		if(parameter.getEntregado() != null) notificacion.setEntregado(parameter.getEntregado());
		if(parameter.getLeido() != null) {
			notificacion.setLeido(parameter.getLeido());
			if(parameter.getLeido()) notificacion.setFechaLeido(DateTimeUtils.now());
			else notificacion.setFechaLeido(null);
		}
		reportesService.saveNotificacion(notificacion);

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	@Async
	@Override
	public SmBaseResponse loadInitData(StringParameter parameter)  throws SmException, Exception{
		if(isDebug) logger.debug("loadInitData:"+parameter);
		
		if( ! reportesCoreConfig.getTenantSmForced()) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());		
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadInitData: ***

		//TODO
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Async
	@Override
	public SmBaseResponse processTask(StringParameter parameter)  throws SmException, Exception{
		if(isDebug) logger.debug("processTask:"+parameter);
		
		if( ! reportesCoreConfig.getTenantSmForced()) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:processTask: ***

		List<SmpadataMensaje> mensajes = mensajeRepository.findTop5ByFechaEnvioBetweenAndProcesadoOrderByFechaEnvioAsc(DateTimeUtils.now().minusDays(1), DateTimeUtils.now(), false);
		for (SmpadataMensaje smpadataMensaje : mensajes) {
			logger.debug("Procesa mensaje:"+smpadataMensaje);
			List<SmpadataSuscripcionTema> suscripciones = suscripcionTemaRepository.findByTemaId(smpadataMensaje.getTemaId());
			for (SmpadataSuscripcionTema suscripcion : suscripciones) {
				reportesService.createNotificacion(smpadataMensaje.getId(), suscripcion.getUsuarioId());
			}
			smpadataMensaje.setProcesado(true);
			reportesService.saveMensaje(smpadataMensaje);
			//Loop independiente para envio email
			try {
				for (SmpadataSuscripcionTema suscripcion : suscripciones) {
					if(!Boolean.TRUE.equals(suscripcion.getTema().getHabilitadoEmail())) continue;
					sendEmail(suscripcion.getUsuarioId(), smpadataMensaje.getAsunto(), smpadataMensaje.getContenido(), parameter.getHeader());
				}				
			}catch(Exception e) {
				logger.error("Error enviando email:"+e);
			}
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
			map.put("coreName", reportesCoreConfig.getCoreName());
			map.put("coreVersion", reportesCoreConfig.getCoreVersion());
			map.put("loadTestData", reportesCoreConfig.getLoadTestData());
			map.put("systemUserId", reportesCoreConfig.getSystemUserId());
			map.put("systemUserName", reportesCoreConfig.getSystemUserName());
			map.put("multitenantMode", reportesCoreConfig.getMultiTenantMode());			
			map.put("tenantId", reportesCoreConfig.getTenantId());
			map.put("tenantSmForced", reportesCoreConfig.getTenantSmForced());	
		}else
		if(ManagerGetOptions.STATUS.name().equals(option)) {			
			map.put("coreName", reportesCoreConfig.getCoreName());
			map.put("enable", reportesCoreConfig.getCoreEnable());
			map.put("dataRepoEnable", reportesCoreConfig.getDatarepoEnable());	
		}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerGet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return JsonUtil.mapObjects2Json(map);
	}

	@Override
	public void smManagerSet(ManagerParameter parameter) throws SmException, Exception {
		if(isDebug) logger.debug("smManagerSet:"+parameter.getAction());

		if(ManagerSetOptions.SET_VAL.name().equals(parameter.getAction())) {				
			reportesCoreConfig.setMultiTenantMode(Boolean.valueOf(parameter.getParameters().getOrDefault("multiTenantMode", reportesCoreConfig.getMultiTenantMode().toString())));		
			reportesCoreConfig.setTenantId(parameter.getParameters().getOrDefault("tenantId", reportesCoreConfig.getTenantId()));
			reportesCoreConfig.setTenantSmForced(Boolean.valueOf(parameter.getParameters().getOrDefault("tenantSmForced", reportesCoreConfig.getTenantSmForced().toString())));
			reportesCoreConfig.setSystemUserName(parameter.getParameters().getOrDefault("systemUserName", reportesCoreConfig.getSystemUserName()));
			reportesCoreConfig.setSystemUserId(Long.valueOf(parameter.getParameters().getOrDefault("systemUserId", reportesCoreConfig.getSystemUserId().toString())));
		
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
	
	private void sendEmail(Long usuarioId, String asunto, String contenido, ApiHeader header) throws SmException {

		SmpasegUsuarioApi usuario = seguridadClient.findUsuario( new LongParameter( usuarioId, header ) );
				
		String htmlBody= ""
				+ " <h2>" + asunto + "</h2>\r\n" + 
				"\r\n" + 
				"    <p>\r\n" + contenido +
				"        \r\n" + 
				"    </p>";
		String textBody= contenido;		
		
		//TODO PASARLO A PROPERTIES
		AwsEmailInterface awsEmailInterface = new AwsEmailInterface("parqueautomotor@esu.com.co");
		awsEmailInterface.sendEmail(usuario.getEmail(), asunto, htmlBody, textBody);		
	}

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
