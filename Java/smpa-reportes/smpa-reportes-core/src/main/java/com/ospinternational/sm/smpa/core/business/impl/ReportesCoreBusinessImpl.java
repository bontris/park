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
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataTemaRepository;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataSuscripcionTemaRepository;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataReportesRepository;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataNotificacionRepository;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataMensajeRepository;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataReportes;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;
import com.ospinternational.sm.smpa.service.bean.reportes.ReportesService;
import com.ospinternational.sm.smpa.core.config.ReportesCoreConfig;
import com.ospinternational.sm.smpa.core.business.ReportesCoreBusiness;
import com.ospinternational.sm.smpa.api.util.reportes.ReportesModelApiUtil;
import com.ospinternational.sm.smpa.api.response.reportes.SuscripcionesDataResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionListResponse;
import com.ospinternational.sm.smpa.api.response.reportes.GenerarReporteDataResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.GenerarReporteParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.EnviarNotificacionEmailParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.CambiarEstadoNotificacionesParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.ActualizarSuscripcionesParameter;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataReportesApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionesData;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.GenerarReporteData;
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

import com.ospinternational.sm.smpa.api.parameter.media.SmpamedArchivoCreateParameter;
import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.api.data.list.FilterCondition;
import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEnumTypeEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;
import com.ospinternational.sm.api.parameter.SmUploadFileParameter;

import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.api.client.media.MediaClient;
import com.ospinternational.sm.smpa.api.client.ot.OtClient;
import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotEstadoOtApi;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegCategoriaRolApi;
import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.api.parameter.ot.GetTrazabilidadOtParameter;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionData;
import com.ospinternational.sm.smpa.service.domain.enums.reportes.SmpadataTipoNotificacion;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.aws.ses.AwsEmailInterface;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.core.io.FileSystemResource;

import java.util.Arrays;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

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
	
	@Autowired
	private OtClient otClient;
	
	@Autowired
	private MediaClient mediaClient;
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Tema
	 * ******************************************************************* */

	@Autowired
	private SmpadataTemaRepository temaRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpadataTemaApi> findTema(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findTema: %s", parameter));
		
		SmpadataTema tema = reportesService.getTemaById(parameter.getData());		
		SmpadataTemaApi value = ReportesModelApiUtil.bindSmpadataTemaDb2Api(tema);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countTema(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countTema: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = reportesService.countTema(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpadataTemaApi> findEntriesTema(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTema: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpadataTema> list = reportesService.findEntriesTema(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpadataTemaApi> listApi = new ArrayList<>();
		for (SmpadataTema itemDb : list) {
			SmpadataTemaApi itemApi = ReportesModelApiUtil.bindSmpadataTemaDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("saveTema: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Tema: ***


		SmpadataTema tema = ReportesModelApiUtil.bindSmpadataTemaApi2Db(parameter.getData());
		reportesService.saveTema(tema);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(tema.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteTema(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteTema: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		reportesService.deleteTema(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createTema(SmpadataTemaCreateParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("createTema: %s", parameter));
		
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("findSuscripcionTema: %s", parameter));
		
		SmpadataSuscripcionTema suscripcionTema = reportesService.getSuscripcionTemaById(parameter.getData());		
		SmpadataSuscripcionTemaApi value = ReportesModelApiUtil.bindSmpadataSuscripcionTemaDb2Api(suscripcionTema);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countSuscripcionTema(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countSuscripcionTema: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = reportesService.countSuscripcionTema(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesSuscripcionTema: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpadataSuscripcionTema> list = reportesService.findEntriesSuscripcionTema(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpadataSuscripcionTemaApi> listApi = new ArrayList<>();
		for (SmpadataSuscripcionTema itemDb : list) {
			SmpadataSuscripcionTemaApi itemApi = ReportesModelApiUtil.bindSmpadataSuscripcionTemaDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("findMensaje: %s", parameter));
		
		SmpadataMensaje mensaje = reportesService.getMensajeById(parameter.getData());		
		SmpadataMensajeApi value = ReportesModelApiUtil.bindSmpadataMensajeDb2Api(mensaje);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countMensaje(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countMensaje: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = reportesService.countMensaje(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpadataMensajeApi> findEntriesMensaje(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesMensaje: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpadataMensaje> list = reportesService.findEntriesMensaje(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpadataMensajeApi> listApi = new ArrayList<>();
		for (SmpadataMensaje itemDb : list) {
			SmpadataMensajeApi itemApi = ReportesModelApiUtil.bindSmpadataMensajeDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("saveMensaje: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Mensaje: ***


		SmpadataMensaje mensaje = ReportesModelApiUtil.bindSmpadataMensajeApi2Db(parameter.getData());
		reportesService.saveMensaje(mensaje);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(mensaje.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteMensaje(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteMensaje: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		reportesService.deleteMensaje(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createMensaje(SmpadataMensajeCreateParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("createMensaje: %s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Mensaje: ***

		Long id = reportesService.createMensaje(
			parameter.getTema() 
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
		if(logger.isDebugEnabled())logger.debug(String.format("findNotificacion: %s", parameter));
		
		SmpadataNotificacion notificacion = reportesService.getNotificacionById(parameter.getData());		
		SmpadataNotificacionApi value = ReportesModelApiUtil.bindSmpadataNotificacionDb2Api(notificacion);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countNotificacion(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countNotificacion: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = reportesService.countNotificacion(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpadataNotificacionApi> findEntriesNotificacion(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesNotificacion: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpadataNotificacion> list = reportesService.findEntriesNotificacion(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpadataNotificacionApi> listApi = new ArrayList<>();
		for (SmpadataNotificacion itemDb : list) {
			SmpadataNotificacionApi itemApi = ReportesModelApiUtil.bindSmpadataNotificacionDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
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
		if(logger.isDebugEnabled())logger.debug(String.format("deleteNotificacion: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		reportesService.deleteNotificacion(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos Reportes
	 * ******************************************************************* */

	@Autowired
	private SmpadataReportesRepository reportesRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpadataReportesApi> findReportes(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findReportes: %s", parameter));
		
		SmpadataReportes reportes = reportesService.getReportesById(parameter.getData());		
		SmpadataReportesApi value = ReportesModelApiUtil.bindSmpadataReportesDb2Api(reportes);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findReportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countReportes(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countReportes: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countReportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = reportesService.countReportes(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpadataReportesApi> findEntriesReportes(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesReportes: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesReportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpadataReportes> list = reportesService.findEntriesReportes(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpadataReportesApi> listApi = new ArrayList<>();
		for (SmpadataReportes itemDb : list) {
			SmpadataReportesApi itemApi = ReportesModelApiUtil.bindSmpadataReportesDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(reportesService.canDeleteReportes(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesReportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	

	
	@Override
	public SmBaseResponse deleteReportes(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteReportes: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteReportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		reportesService.deleteReportes(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteReportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	@Override
	public SuscripcionesDataResponse consultaSuscripcionesNotificaciones(StringParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("consultaSuscripcionesNotificaciones:%s", parameter));
		
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("actualizarSuscripciones:%s", parameter));
		
	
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
		if(logger.isDebugEnabled())logger.debug(String.format("consultarNotificaciones:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_consultarNotificaciones: ***


		List<SmpadataNotificacion> list = notificacionRepository.findTop5ByUsuarioIdAndEntregadoFalseAndTipoNotificacionOrderByFechaAsc(parameter.getHeader().getUserId(), SmpadataTipoNotificacion.WEB);
		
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
		if(logger.isDebugEnabled())logger.debug(String.format("cambiarEstadoNotificaciones:%s", parameter));
		
	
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
	public GenerarReporteDataResponse generarReporte(GenerarReporteParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("generarReporte:%s", parameter));
		
		if( ! reportesCoreConfig.getTenantSmForced()) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_generarReporte: ***
		
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHH");
		String codigo = "";
		if( parameter.getFilterList() == null ) {
			codigo = parameter.getTipo()+DateTimeUtils.now().format(formatter);
		} else {
			String nameFilter = "";
			for (FilterItem item : parameter.getFilterList()) {
				if( item.getField().equals("creacion") || item.getField().equals("cierre") ) {
					String[] fecha = item.getValue().toString().split(",");
					nameFilter += "_" + item.getField() + fecha[0].substring(0, fecha[0].indexOf("T")) + "_" + fecha[1].substring(0, fecha[1].indexOf("T"));
				} else {
					nameFilter += "_" + item.getField() + item.getValue();
				}
				
			}
			codigo = parameter.getTipo()+DateTimeUtils.now().format(formatter)+nameFilter;
		}
		SmpadataReportes reporte = reportesRepository.findByCodigo(codigo);
		
		GenerarReporteData data = new GenerarReporteData();
		ApiHeader header = parameter.getHeader();
		if( reporte == null || parameter.isOverride() ) {
			logger.debug("Construye el archivo desde cero...");
			//Arma el filterList 
			ArrayList<FilterItem> filterList = new ArrayList<FilterItem>();
			for (FilterItem item : parameter.getFilterList()) {
				switch (item.getField()) {
				case "entidadId":
					List<Long> valueEntidadIdList = new ArrayList<>();
					//Busca todas las entidades
					if( item.getValue().equals( "TODAS" ) ) {
						List<SmpaotEntidadApi> entidadesList = otClient.findAllEntidad( new SmBaseParameter(header) );
						for (SmpaotEntidadApi itemEntidad : entidadesList) {
							valueEntidadIdList.add( itemEntidad.getId() );
						}
					} else {						
						valueEntidadIdList.add( Long.parseLong( item.getValue().toString() ) );
					}
					
					filterList.add(
						FindEntriesUtil.getFilterItemEntityIdList(item.getField(), valueEntidadIdList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE)
					);
					break;
				case "creacion":
					String[] fecha = item.getValue().toString().split(",");
					filterList.add(
						FindEntriesUtil.getFilterItemDateTimeBetween(item.getField(), LocalDateTime.parse( fecha[0] ), LocalDateTime.parse( fecha[1] ) )
					);
					break;

				case "cierre":
					String[] fechaCierre = item.getValue().toString().split(",");
					filterList.add(
						FindEntriesUtil.getFilterItemDateTimeBetween(item.getField(), LocalDateTime.parse( fechaCierre[0] ), LocalDateTime.parse( fechaCierre[1] ) )
					);
					break;

				case "contratoId":
					List<Long> valueContratoIdList = new ArrayList<>();
					valueContratoIdList.add( Long.parseLong( item.getValue().toString() ) );
					filterList.add(
						FindEntriesUtil.getFilterItemEntityIdList(item.getField(), valueContratoIdList, FilterConditionEntityEnum.FIRST_ONE_OR_MORE)
					);
					break;

				default:
					logger.error("No existe el campo " + item.getField() + " relacionado ");
					break;
				}
			}
			if ( parameter.getTipo().toUpperCase().equals("CERRADAS") ) {
				List<String> valueList = new ArrayList<String>();
				valueList.add( SmpaotEstadoOtApi.CERRADA.name() );
				valueList.add( SmpaotEstadoOtApi.FACTURADA.name() );
				filterList.add( 
					FindEntriesUtil.getFilterItemEnumCodeList("estado", valueList, FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE)
				);
			} 
			
			
			//cree el reporte
			if( reporte == null) reporte = new SmpadataReportes();
			//TODO: Hacer mejora cuando se chequea el override pero ya hay un proceso en ejecución
			reporte.setCodigo( codigo );
			reporte.setParametros( parameter.getParametros() );
			reporte.setTipo( parameter.getTipo() );
			data.setCodigoReporte( codigo );
			try {
				List<SmpaotOrdenTrabajoApi> otList = getOrdenTrabajo(filterList, header);
				if( otList == null || otList.size() == 0 ) {
					data.setReporteOK(false);
					data.setError("No existe datos relacionados con los filtros ingresados");
				} else {
					if( "TRAZABILIDAD".equals(parameter.getTipo().toUpperCase()) ) {
						generaCsvTrazabilidad( codigo, otList, reporte, parameter.getHeader() );
					} else {
						generaCsv( codigo, otList, reporte, parameter.getHeader() );
					}
					//suba a media
					boolean isCreateMedia = crearArchivoYSubidaMedia(codigo, pathArchiver(codigo), header);
					if( isCreateMedia ) {
						data.setReporteCodigoMedia( codigo );
						reporte.setCodigoMedia( codigo );
						data.setReporteOK(true);
						data.setError(null);
						data.setAvance(100);
						//Elimina el archivo localmente
						deleteArchivo( codigo );
					} else {
						data.setError("No se creo el archivo");
						data.setReporteOK(false);
						
						reporte.setError("No se creo el archivo");
					}
				}
			} catch (SmException e) {
				throw new SmException(SmExceptionCodes.DATA_ERROR,
						getMessage("Error al generar reporte CSV. Tipo de eror " + e.getMessage()));
			} catch (IOException e) {
				throw new SmException(SmExceptionCodes.DATA_ERROR,
						getMessage("Error al generar reporte CSV. Tipo de eror " + e.getMessage()));
			}
			data.setCodigoReporte( reporte.getCodigo() );
			reportesRepository.save(reporte);
		}else if(reporte.getCodigoMedia() != null) {
			logger.debug("Ya existe archivo");
			data.setReporteOK(true);
			data.setReporteCodigoMedia(reporte.getCodigoMedia());			
			data.setAvance( reporte.getAvance() );
			data.setCodigoReporte( reporte.getCodigo() );
		}else if( reporte.getCodigoMedia() == null) {
			data.setReporteOK(false);
			data.setError("El archivo a consultar tiene problemas de formato, por favor sobreescriba el archivo");
		} else {
			data.setReporteOK(false);
			data.setError(reporte.getError());
		}
		return new GenerarReporteDataResponse(data, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmBaseResponse enviarNotificacionEmail(EnviarNotificacionEmailParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("enviarNotificacionEmail:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_enviarNotificacionEmail: ***
		
		Long idMsg = reportesService.createMensaje(
				parameter.getTema() 
				, parameter.getAsunto()
				, parameter.getContenido()
				, parameter.getFechaEnvio()
				, parameter.getUsuarioCreacion()
			);		
		SmpadataMensaje mensaje = reportesService.getMensajeById(idMsg);
					
		String textBody=parameter.getContenido();
		AwsEmailInterface awsEmailInterface = new AwsEmailInterface("parqueautomotor@esu.com.co");
		for(String correoDestino:parameter.getCorreos()) {		
			Long idNot=reportesService.createNotificacion(idMsg, SmpadataTipoNotificacion.EMAIL, null, correoDestino);
			 SmpadataNotificacion notificacion = reportesService.getNotificacionById(idNot);
			try{
				awsEmailInterface.sendEmail(correoDestino, parameter.getAsunto(), parameter.getContenido(), textBody);			
			}catch(Exception e) {
				logger.warn("Error enviando correo "+e);
				notificacion.setLog(e.getMessage());
			}
			notificacion.setEntregado(true);
			notificacion.setFechaEntregado(DateTimeUtils.now());
			reportesService.saveNotificacion(notificacion);
		}
			
		mensaje.setProcesado(true);	
		reportesService.saveMensaje(mensaje);

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	@Async
	@Override
	public SmBaseResponse loadInitData(StringParameter parameter)  throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("loadInitData: %s", parameter));	
		
		if(Boolean.FALSE.equals(reportesCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadInitData: ***

		//TODO
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Async
	@Override
	public SmBaseResponse processTask(StringParameter parameter) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("processTask: %s", parameter));
				
		if(Boolean.FALSE.equals(reportesCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:processTask: ***

		List<SmpadataMensaje> mensajes = mensajeRepository.findTop5ByFechaEnvioBetweenAndProcesadoOrderByFechaEnvioAsc(DateTimeUtils.now().minusDays(1), DateTimeUtils.now(), false);
		for (SmpadataMensaje smpadataMensaje : mensajes) {
			logger.debug("Procesa mensaje:"+smpadataMensaje);
			List<SmpadataSuscripcionTema> suscripciones = suscripcionTemaRepository.findByTemaId(smpadataMensaje.getTemaId());
			for (SmpadataSuscripcionTema suscripcion : suscripciones) {
				reportesService.createNotificacion(smpadataMensaje.getId(), SmpadataTipoNotificacion.WEB, suscripcion.getUsuarioId(), null);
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
	public void smManagerSet(ManagerParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("smManagerSet: %s", parameter));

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
	
	private String pathArchiver( String nameFile ) throws SmException {
		String path = "";
		try {
			String pathWindows = "";
			//Verifica el sistema operativo
			if (System.getProperty("os.name").contains("Windows")) {
				pathWindows = "D:";
			}
			logger.debug("Sistema Operativo " + System.getProperty("os.name"));
			crearCarpeta( pathWindows + reportesCoreConfig.getUrlPathExportCsv() );
			path = pathWindows + reportesCoreConfig.getUrlPathExportCsv() + nameFile + ".csv";
		} catch (Exception e) {
			throw new SmException(SmExceptionCodes.DATA_ERROR,
					getMessage("Error al consultar el sistema operativo. Tipo de eror " + e.getMessage()));
		}
		return path;
	}
	
	private void crearCarpeta( String path ) throws SmException {
		try {			
			File directorio = new File( path );
			if (!directorio.exists()) {
				if (directorio.mkdirs()) {
					logger.debug("Directorio creado");
				} else {
					logger.error("Error al crear directorio");
				}
			}
		} catch (Exception e) {
			throw new SmException(SmExceptionCodes.DATA_ERROR,
					getMessage("Error al crear carpeta. Tipo de error " + e.getMessage()));
		}
	}
	
	private List<SmpaotOrdenTrabajoApi> getOrdenTrabajo(List<FilterItem> filterList, ApiHeader header) throws SmException {
		Integer countOT = 0;
		List<SmpaotOrdenTrabajoApi> otList = new ArrayList<SmpaotOrdenTrabajoApi>();
		try {
			SmPagination pagination = null;
			ListPageParameter parameter = new ListPageParameter(pagination, filterList, header); 
			countOT = otClient.countOrdenTrabajo(parameter);
			logger.debug("countOT: " + countOT);
			
			//Realiza consulta de las OT
			String[] id = { "id" };
			int limit = 500;
			if( countOT > limit ) {
				double maxRecordPerPage = Math.ceil( ( countOT / (double) limit ) );
				
				for (int index = 0; index < maxRecordPerPage; index++) {
					pagination = new SmPagination(0, limit, index, id, "DESC");
					parameter = new ListPageParameter(pagination, filterList, header); 
					List<SmpaotOrdenTrabajoApi> data = otClient.findEntriesOrdenTrabajo(parameter);
					for (SmpaotOrdenTrabajoApi smpaotOrdenTrabajoApi : data) {
						otList.add( smpaotOrdenTrabajoApi );
					}
				}
			} else {
				pagination = new SmPagination(0, limit, 0, id, "DESC");
				parameter = new ListPageParameter(pagination, filterList, header); 
				otList = otClient.findEntriesOrdenTrabajo(parameter);
			}
			
			logger.debug("otList: " + otList);
		} catch (Exception e) {
			throw new SmException(SmExceptionCodes.DATA_ERROR,
					getMessage("Error al consultar las OT. Tipo de error " + e.getMessage()));
		}
		
		return otList;
	}

	private void generaCsv( String nameFile, List<SmpaotOrdenTrabajoApi> otList, SmpadataReportes reporte, ApiHeader header ) throws SmException, IOException {
		
		
		//Llena los datos en un archivo CSV
		FileWriter csvWriter = null;
		try {
			String SEPARATOR=";";
			csvWriter = new FileWriter( pathArchiver(nameFile) );
			csvWriter.append("Id").append(SEPARATOR);
			csvWriter.append("Placa").append(SEPARATOR);
			csvWriter.append("Alias").append(SEPARATOR);
			csvWriter.append("Marca").append(SEPARATOR);
			csvWriter.append("Serie").append(SEPARATOR);
			csvWriter.append("Estado").append(SEPARATOR);
			csvWriter.append("Nombre Entidad").append(SEPARATOR);
			csvWriter.append("Taller").append(SEPARATOR);
			csvWriter.append("Clase Vehículo").append(SEPARATOR);
			csvWriter.append("Datos Extra Vehículo").append(SEPARATOR);
			csvWriter.append("Creación").append(SEPARATOR);
			csvWriter.append("Usuario Creación").append(SEPARATOR);
			csvWriter.append("Prioridad").append(SEPARATOR);
			csvWriter.append("Formulario Ingreso Id").append(SEPARATOR);
			csvWriter.append("Formulario Salida Id").append(SEPARATOR);
			csvWriter.append("Cierre").append(SEPARATOR);
			csvWriter.append("Alarma").append(SEPARATOR);
			csvWriter.append("Subtotal Repuestos").append(SEPARATOR);
			csvWriter.append("Subtotal Servicios").append(SEPARATOR);
			csvWriter.append("Total Cotizado").append(SEPARATOR);
			csvWriter.append("Total Cerrado").append(SEPARATOR);
			csvWriter.append("Factura Repuestos").append(SEPARATOR);
			csvWriter.append("Factura Servicios").append(SEPARATOR);
			csvWriter.append("Notas").append(SEPARATOR);
			csvWriter.append("Descripción").append(SEPARATOR);
			csvWriter.append("Reincidente").append(SEPARATOR);
			csvWriter.append("\n");
			Integer index = 0;
			for (SmpaotOrdenTrabajoApi item : otList) {
				logger.debug("item: " + item);
				csvWriter.append( item.getId().toString() ).append(SEPARATOR);
				csvWriter.append( item.getPlaca() ).append(SEPARATOR);
				csvWriter.append( item.getAlias() == null ? "" : item.getAlias() ).append(SEPARATOR);
				csvWriter.append( item.getMarca() == null ? "" : item.getMarca() ).append(SEPARATOR);
				csvWriter.append( item.getSerie() == null ? "" : item.getSerie() ).append(SEPARATOR);
				csvWriter.append( item.getEstado().name()  ).append(SEPARATOR);
				csvWriter.append( item.getEntidad() == null ? "ND" : 
					item.getEntidad().getNombre() ).append(SEPARATOR);
				csvWriter.append( item.getTaller() == null ? "ND" : 
					item.getTaller().getNombre() ).append(SEPARATOR);
				csvWriter.append( item.getClaseVehiculo() == null ? "" : item.getClaseVehiculo() ).append(SEPARATOR);
				csvWriter.append( item.getDatosExtraVehiculo() ).append(SEPARATOR);
				csvWriter.append( item.getCreacion().toString() ).append(SEPARATOR);
				csvWriter.append( item.getUsuarioCreacion() ).append(SEPARATOR);
				csvWriter.append( item.getPrioridad() == null ? "ND" : 
					 item.getPrioridad().name() ).append(SEPARATOR);
				csvWriter.append( item.getFormularioIngresoId() == null ? "ND" : 
					item.getFormularioIngresoId().toString() ).append(SEPARATOR);
				csvWriter.append( item.getFormularioSalidaId() == null ? "ND" : 
					item.getFormularioSalidaId().toString() ).append(SEPARATOR);
				csvWriter.append( item.getCierre()== null ? "" : item.getCierre().toString() ).append(SEPARATOR);
				csvWriter.append( item.getAlarma() == null ? "No" : item.getAlarma() == true ? "Si" : "No" ).append(SEPARATOR);
				csvWriter.append( item.getSubtotalRepuestos() == null ? "0" : 
					item.getSubtotalRepuestos().toString() ).append(SEPARATOR);
				csvWriter.append( item.getSubtotalServicios() == null ? "0" : 
					item.getSubtotalServicios().toString() ).append(SEPARATOR);
				csvWriter.append( item.getTotalCotizado() == null ? "0" : 
					item.getTotalCotizado().toString() ).append(SEPARATOR);
				csvWriter.append( item.getTotalCerrado() == null ? "0" : 
					item.getTotalCerrado().toString() ).append(SEPARATOR);
				csvWriter.append( item.getFacturaRepuestos() == null ? "" :
					item.getFacturaRepuestos() ).append(SEPARATOR);
				csvWriter.append( item.getFacturaServicios() == null ? "" :
					item.getFacturaServicios() ).append(SEPARATOR);
				csvWriter.append( item.getNotas() == null ? "" : item.getNotas() ).append(SEPARATOR);
				csvWriter.append( item.getDescripcion() == null ? "" : item.getDescripcion() ).append(SEPARATOR);
				csvWriter.append( item.getReincidente() == null ? "" : item.getReincidente().toString() ).append(SEPARATOR);
				csvWriter.append("\n");
				index++;
				//Actualiza el % de avance del archivo
				reporte.setAvance( ( 100 * index ) / otList.size() );
				reportesService.saveReportes(reporte);
			}

		} catch (Exception e) {
			logger.error("Error al generar reporte CSV. Tipo error: " + e.getMessage());
			//TODO: ACtualiza reporte
			reporte.setError("Error al crear el archivo. Tipo de error " + e.getMessage());
			reportesService.saveReportes(reporte);
		} finally {
			csvWriter.flush();
			csvWriter.close();
		}

	}

	private void generaCsvTrazabilidad( String nameFile, List<SmpaotOrdenTrabajoApi> otList, SmpadataReportes reporte, ApiHeader header ) throws SmException, IOException {
		FileWriter csvWriter = null;
		try {
			String SEPARATOR=";";
			csvWriter = new FileWriter( pathArchiver(nameFile) );
			csvWriter.append("OT Id").append(SEPARATOR);
			csvWriter.append("Placa").append(SEPARATOR);
			csvWriter.append("Estado").append(SEPARATOR);
			csvWriter.append("Entidad").append(SEPARATOR);
			csvWriter.append("Taller").append(SEPARATOR);
			csvWriter.append("Contrato").append(SEPARATOR);
			csvWriter.append("Fecha Trazabilidad").append(SEPARATOR);
			csvWriter.append("Fecha Fin").append(SEPARATOR);
			csvWriter.append("Usuario").append(SEPARATOR);
			csvWriter.append("Descripción").append(SEPARATOR);
			csvWriter.append("Notas").append(SEPARATOR);
			csvWriter.append("\n");
			Integer index = 0;
			for (SmpaotOrdenTrabajoApi item : otList) {
				// Obtener trazabilidad de cada OT
				try {
					GetTrazabilidadOtParameter trazParam = new GetTrazabilidadOtParameter();
					trazParam.setHeader(header);
					trazParam.setOtId(item.getId());
					List<SmpaotTrazabilidadOtApi> trazList = otClient.getTrazabilidadOt(trazParam);
					if(trazList != null) {
						for(SmpaotTrazabilidadOtApi traz : trazList) {
							csvWriter.append( item.getId().toString() ).append(SEPARATOR);
							csvWriter.append( item.getPlaca() == null ? "" : item.getPlaca() ).append(SEPARATOR);
							csvWriter.append( item.getEstado() == null ? "" : item.getEstado().name() ).append(SEPARATOR);
							csvWriter.append( item.getEntidad() == null ? "ND" : item.getEntidad().getNombre() ).append(SEPARATOR);
							csvWriter.append( item.getTaller() == null ? "ND" : item.getTaller().getNombre() ).append(SEPARATOR);
							csvWriter.append( item.getContrato() == null ? "ND" : item.getContrato().getCodigo() ).append(SEPARATOR);
							csvWriter.append( traz.getFecha() == null ? "" : traz.getFecha().toString() ).append(SEPARATOR);
							csvWriter.append( traz.getFechaFin() == null ? "" : traz.getFechaFin().toString() ).append(SEPARATOR);
							csvWriter.append( traz.getUsuario() == null ? "" : traz.getUsuario() ).append(SEPARATOR);
							csvWriter.append( traz.getDescripcion() == null ? "" : traz.getDescripcion().replace("\n", " ").replace(";", ",") ).append(SEPARATOR);
							csvWriter.append( traz.getNotas() == null ? "" : traz.getNotas().replace("\n", " ").replace(";", ",") ).append(SEPARATOR);
							csvWriter.append("\n");
						}
					}
				} catch (Exception e) {
					logger.warn("Error al obtener trazabilidad de OT " + item.getId() + ": " + e.getMessage());
				}
				index++;
				reporte.setAvance( ( 100 * index ) / otList.size() );
				reportesService.saveReportes(reporte);
			}
		} catch (Exception e) {
			logger.error("Error al generar reporte CSV Trazabilidad. Tipo error: " + e.getMessage());
			reporte.setError("Error al crear el archivo. Tipo de error " + e.getMessage());
			reportesService.saveReportes(reporte);
		} finally {
			csvWriter.flush();
			csvWriter.close();
		}
	}

	private boolean crearArchivoYSubidaMedia( String code, String path, ApiHeader header ) throws SmException {
		try {
			//Se busca el archivo si ya existe no se crea el archivo
			List<FilterItem> filterList = new ArrayList<FilterItem>();
			filterList.add( FindEntriesUtil.getFilterItemString("codigo", code, FilterConditionStringEnum.FIRST_EQUAL));
			List<SmpamedArchivoApi> mediaArchivo = mediaClient.findEntriesArchivo( new ListPageParameter(FindEntriesUtil.getPagination(10), filterList, header) );
			if(mediaArchivo == null || mediaArchivo.size() == 0) {
				//Crea archivo en media
				SmpamedArchivoCreateParameter archivoCreateParameter = new SmpamedArchivoCreateParameter();
				archivoCreateParameter.setHeader(header);
				archivoCreateParameter.setNombre( code );
				archivoCreateParameter.setCodigo( code );
				archivoCreateParameter.setUsuario( header.getUserId().toString() );
				archivoCreateParameter.setPublico(false);
				mediaClient.createArchivo( archivoCreateParameter );
			} else {
				mediaArchivo.get(0).getId();
			}
			//Carga el archivo en media
			SmUploadFileParameter parameter = new SmUploadFileParameter();
			parameter.setHeader(header);
			MultiValueMap<String, Object> multiValueMap = new LinkedMultiValueMap<String, Object>();
            FileSystemResource fileResource = new FileSystemResource(path);
            multiValueMap.add("uploadingFiles", fileResource);
			
			parameter.setHeader( header );
			parameter.setOption("cod");
			parameter.setId( code );
			mediaClient.cargaArchivo(parameter, multiValueMap);
			return true;
		
		} catch (Exception e) {
			throw new SmException(SmExceptionCodes.DATA_ERROR,
					getMessage("Error al crear el archivo media. Tipo de error " + e.getMessage()));
		}
	
	}
	
	private boolean deleteArchivo(String name) throws SmException {
		File file = new File( pathArchiver( name ) );
		if (file.delete()) {			
			logger.debug("El fichero ha sido borrado satisfactoriamente");
			return true;
		} else {
			logger.error("El fichero no puede ser borrado");
			return false;
		}
	}

	@Override
	public GenerarReporteData verificarReporte(GenerarReporteParameter parameter) throws SmException {
		logger.debug("verificarReporte:");
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHH");
		String codigo = "";
		if( parameter.getFilterList() == null ) {
			codigo = parameter.getTipo()+DateTimeUtils.now().format(formatter);
		} else {
			String nameFilter = "";
			for (FilterItem item : parameter.getFilterList()) {
				if( item.getField().equals("creacion") || item.getField().equals("cierre") ) {
					String[] fecha = item.getValue().toString().split(",");
					nameFilter += "_" + item.getField() + fecha[0].substring(0, fecha[0].indexOf("T")) + "_" + fecha[1].substring(0, fecha[1].indexOf("T"));
				} else {
					nameFilter += "_" + item.getField() + item.getValue();
				}
				
			}
			codigo = parameter.getTipo()+DateTimeUtils.now().format(formatter)+nameFilter;
		}
		SmpadataReportes reporte = reportesRepository.findByCodigo(codigo);
		
		GenerarReporteData data = new GenerarReporteData();
		
		if( reporte == null || parameter.isOverride() ) { //Archivo comienza creacion
			logger.debug("Construye el archivo desde cero...");
			data.setReporteOK(false);
			data.setAvance( 0 );
			data.setCodigoReporte( codigo );
		}else if(reporte.getCodigoMedia() != null) { //Archivo listo
			logger.debug("Ya existe archivo");
			data.setReporteOK(true);
			data.setReporteCodigoMedia(reporte.getCodigoMedia());			
			data.setAvance( reporte.getAvance() );
			data.setCodigoReporte( reporte.getCodigo() );
		}else if( reporte.getCodigoMedia() == null && reporte.getError() == null) { // Archivo en proceso
			data.setReporteOK(false);
			data.setError("Espere unos minutos, Se esta generando el reporte");
			data.setAvance( reporte.getAvance() );
		} else { //Archivo con error
			data.setCodigoReporte(reporte.getCodigo());
			data.setReporteOK(false);
			data.setAvance( reporte.getAvance() );
			data.setError(reporte.getError());
		}
		return data;
	}
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
