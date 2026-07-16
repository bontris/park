package com.ospinternational.sm.smpa.api.util.reportes;

import java.util.Map;
import java.time.LocalDate;
import java.time.LocalDateTime;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;

import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.json.common.JsonUtil;
import org.json.JSONObject;

import com.ospinternational.sm.util.cipher.Cipher;
import com.ospinternational.sm.util.string.SmStringUtils;
import com.ospinternational.sm.util.string.ConvertionUtils;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataReportesApi;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataReportes;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;

import com.ospinternational.sm.smpa.service.domain.enums.reportes.SmpadataTipoNotificacion;
import com.ospinternational.sm.smpa.api.data.enums.reportes.SmpadataTipoNotificacionApi;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataReportesApi;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataReportes;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase de utilerias para conversion entre Entidades y Pojo del API
 * @author OSP international
 *
 */
public class ReportesModelApiUtil {

	private ReportesModelApiUtil() {
		throw new IllegalStateException("Utility class");
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public static  SmpadataTema bindSmpadataTemaApi2Db(SmpadataTemaApi itemApi) throws SmException{
		return bindSmpadataTemaApi2Db(itemApi, 0);
	}


	public static  SmpadataTema bindSmpadataTemaApi2Db(SmpadataTemaApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpadataTema itemDb = new SmpadataTema();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setNombre(itemApi.getNombre());
		itemDb.setHabilitado(itemApi.getHabilitado());
		itemDb.setHabilitadoPerfilAdministrador(itemApi.getHabilitadoPerfilAdministrador());
		itemDb.setHabilitadoPerfilSupervisor(itemApi.getHabilitadoPerfilSupervisor());
		itemDb.setHabilitadoPerfilEntidad(itemApi.getHabilitadoPerfilEntidad());
		itemDb.setHabilitadoPerfilTaller(itemApi.getHabilitadoPerfilTaller());
		itemDb.setHabilitadoEmail(itemApi.getHabilitadoEmail());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Tema 
	 * ******************************************************************* */	
	 
	public static SmpadataTemaApi bindSmpadataTemaDb2Api(SmpadataTema itemDb) throws SmException{
		return bindSmpadataTemaDb2Api(itemDb, 0);
	}	 

	public static SmpadataTemaApi bindSmpadataTemaDb2Api(SmpadataTema itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpadataTemaApi itemApi = new SmpadataTemaApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
		itemApi.setHabilitado(itemDb.getHabilitado());
		itemApi.setHabilitadoPerfilAdministrador(itemDb.getHabilitadoPerfilAdministrador());
		itemApi.setHabilitadoPerfilSupervisor(itemDb.getHabilitadoPerfilSupervisor());
		itemApi.setHabilitadoPerfilEntidad(itemDb.getHabilitadoPerfilEntidad());
		itemApi.setHabilitadoPerfilTaller(itemDb.getHabilitadoPerfilTaller());
		itemApi.setHabilitadoEmail(itemDb.getHabilitadoEmail());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpadataTemaApi bindSmpadataTemaMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpadataTemaApi itemApi = new SmpadataTemaApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
		itemApi.setHabilitado( (Boolean) map.get("habilitado"));
		itemApi.setHabilitadoPerfilAdministrador( (Boolean) map.get("habilitadoPerfilAdministrador"));
		itemApi.setHabilitadoPerfilSupervisor( (Boolean) map.get("habilitadoPerfilSupervisor"));
		itemApi.setHabilitadoPerfilEntidad( (Boolean) map.get("habilitadoPerfilEntidad"));
		itemApi.setHabilitadoPerfilTaller( (Boolean) map.get("habilitadoPerfilTaller"));
		itemApi.setHabilitadoEmail( (Boolean) map.get("habilitadoEmail"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpadataSuscripcionTema bindSmpadataSuscripcionTemaApi2Db(SmpadataSuscripcionTemaApi itemApi) throws SmException{
		return bindSmpadataSuscripcionTemaApi2Db(itemApi, 0);
	}


	public static  SmpadataSuscripcionTema bindSmpadataSuscripcionTemaApi2Db(SmpadataSuscripcionTemaApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpadataSuscripcionTema itemDb = new SmpadataSuscripcionTema();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		if(itemApi.getTema() != null){
			itemDb.setTema(bindSmpadataTemaApi2Db(itemApi.getTema(), level));
			itemDb.setTemaId(itemApi.getTema().getId());
		}
		
		itemDb.setUsuarioId(itemApi.getUsuarioId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos SuscripcionTema 
	 * ******************************************************************* */	
	 
	public static SmpadataSuscripcionTemaApi bindSmpadataSuscripcionTemaDb2Api(SmpadataSuscripcionTema itemDb) throws SmException{
		return bindSmpadataSuscripcionTemaDb2Api(itemDb, 0);
	}	 

	public static SmpadataSuscripcionTemaApi bindSmpadataSuscripcionTemaDb2Api(SmpadataSuscripcionTema itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpadataSuscripcionTemaApi itemApi = new SmpadataSuscripcionTemaApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		if(itemDb.getTema() != null){
			itemApi.setTema(bindSmpadataTemaDb2Api(itemDb.getTema(), level));
		}
		itemApi.setUsuarioId(itemDb.getUsuarioId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpadataSuscripcionTemaApi bindSmpadataSuscripcionTemaMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpadataSuscripcionTemaApi itemApi = new SmpadataSuscripcionTemaApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(map.get("tema") != null){
			itemApi.setTema(new SmpadataTemaApi());
		itemApi.getTema().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("tema")).get("id")));
		}
		itemApi.setUsuarioId( ConvertionUtils.objectToLongExceptionNull(map.get("usuarioId")));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpadataMensaje bindSmpadataMensajeApi2Db(SmpadataMensajeApi itemApi) throws SmException{
		return bindSmpadataMensajeApi2Db(itemApi, 0);
	}


	public static  SmpadataMensaje bindSmpadataMensajeApi2Db(SmpadataMensajeApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpadataMensaje itemDb = new SmpadataMensaje();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		if(itemApi.getTema() != null){
			itemDb.setTema(bindSmpadataTemaApi2Db(itemApi.getTema(), level));
			itemDb.setTemaId(itemApi.getTema().getId());
		}
		
		itemDb.setAsunto(itemApi.getAsunto());
		itemDb.setContenido(itemApi.getContenido());
		itemDb.setFechaEnvio(itemApi.getFechaEnvio());
		itemDb.setCreacion(itemApi.getCreacion());
		itemDb.setUsuarioCreacion(itemApi.getUsuarioCreacion());
		itemDb.setProcesado(itemApi.getProcesado());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Mensaje 
	 * ******************************************************************* */	
	 
	public static SmpadataMensajeApi bindSmpadataMensajeDb2Api(SmpadataMensaje itemDb) throws SmException{
		return bindSmpadataMensajeDb2Api(itemDb, 0);
	}	 

	public static SmpadataMensajeApi bindSmpadataMensajeDb2Api(SmpadataMensaje itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpadataMensajeApi itemApi = new SmpadataMensajeApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		if(itemDb.getTema() != null){
			itemApi.setTema(bindSmpadataTemaDb2Api(itemDb.getTema(), level));
		}
		itemApi.setAsunto(itemDb.getAsunto());
		itemApi.setContenido(itemDb.getContenido());
		itemApi.setFechaEnvio(itemDb.getFechaEnvio());
		itemApi.setCreacion(itemDb.getCreacion());
		itemApi.setUsuarioCreacion(itemDb.getUsuarioCreacion());
		itemApi.setProcesado(itemDb.getProcesado());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpadataMensajeApi bindSmpadataMensajeMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpadataMensajeApi itemApi = new SmpadataMensajeApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(map.get("tema") != null){
			itemApi.setTema(new SmpadataTemaApi());
		itemApi.getTema().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("tema")).get("id")));
		}
		itemApi.setAsunto( (String) map.get("asunto"));
		itemApi.setContenido( (String) map.get("contenido"));
		itemApi.setFechaEnvio( DateTimeUtils.multiParseDateTimeString((String)map.get("fechaEnvio")));
		itemApi.setCreacion( DateTimeUtils.multiParseDateTimeString((String)map.get("creacion")));
		itemApi.setUsuarioCreacion( (String) map.get("usuarioCreacion"));
		itemApi.setProcesado( (Boolean) map.get("procesado"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpadataNotificacion bindSmpadataNotificacionApi2Db(SmpadataNotificacionApi itemApi) throws SmException{
		return bindSmpadataNotificacionApi2Db(itemApi, 0);
	}


	public static  SmpadataNotificacion bindSmpadataNotificacionApi2Db(SmpadataNotificacionApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpadataNotificacion itemDb = new SmpadataNotificacion();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		if(itemApi.getMensaje() != null){
			itemDb.setMensaje(bindSmpadataMensajeApi2Db(itemApi.getMensaje(), level));
			itemDb.setMensajeId(itemApi.getMensaje().getId());
		}
		
		if(itemApi.getTipoNotificacion() != null)itemDb.setTipoNotificacion(SmpadataTipoNotificacion.valueOf(itemApi.getTipoNotificacion().name()));
		itemDb.setUsuarioId(itemApi.getUsuarioId());
		itemDb.setCorreo(itemApi.getCorreo());
		itemDb.setFecha(itemApi.getFecha());
		itemDb.setEntregado(itemApi.getEntregado());
		itemDb.setFechaEntregado(itemApi.getFechaEntregado());
		itemDb.setLeido(itemApi.getLeido());
		itemDb.setFechaLeido(itemApi.getFechaLeido());
		itemDb.setLog(itemApi.getLog());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Notificacion 
	 * ******************************************************************* */	
	 
	public static SmpadataNotificacionApi bindSmpadataNotificacionDb2Api(SmpadataNotificacion itemDb) throws SmException{
		return bindSmpadataNotificacionDb2Api(itemDb, 0);
	}	 

	public static SmpadataNotificacionApi bindSmpadataNotificacionDb2Api(SmpadataNotificacion itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpadataNotificacionApi itemApi = new SmpadataNotificacionApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		if(itemDb.getMensaje() != null){
			itemApi.setMensaje(bindSmpadataMensajeDb2Api(itemDb.getMensaje(), level));
		}
		if(itemDb.getTipoNotificacion() != null)itemApi.setTipoNotificacion(SmpadataTipoNotificacionApi.valueOf(itemDb.getTipoNotificacion().name()));
		itemApi.setUsuarioId(itemDb.getUsuarioId());
		itemApi.setCorreo(itemDb.getCorreo());
		itemApi.setFecha(itemDb.getFecha());
		itemApi.setEntregado(itemDb.getEntregado());
		itemApi.setFechaEntregado(itemDb.getFechaEntregado());
		itemApi.setLeido(itemDb.getLeido());
		itemApi.setFechaLeido(itemDb.getFechaLeido());
		itemApi.setLog(itemDb.getLog());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpadataNotificacionApi bindSmpadataNotificacionMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpadataNotificacionApi itemApi = new SmpadataNotificacionApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(map.get("mensaje") != null){
			itemApi.setMensaje(new SmpadataMensajeApi());
		itemApi.getMensaje().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("mensaje")).get("id")));
		}
		if(map.get("tipoNotificacion") != null)itemApi.setTipoNotificacion(SmpadataTipoNotificacionApi.valueOf( (String)map.get("tipoNotificacion")));
		itemApi.setUsuarioId( ConvertionUtils.objectToLongExceptionNull(map.get("usuarioId")));
		itemApi.setCorreo( (String) map.get("correo"));
		itemApi.setFecha( DateTimeUtils.multiParseDateTimeString((String)map.get("fecha")));
		itemApi.setEntregado( (Boolean) map.get("entregado"));
		itemApi.setFechaEntregado( DateTimeUtils.multiParseDateTimeString((String)map.get("fechaEntregado")));
		itemApi.setLeido( (Boolean) map.get("leido"));
		itemApi.setFechaLeido( DateTimeUtils.multiParseDateTimeString((String)map.get("fechaLeido")));
		itemApi.setLog( (String) map.get("log"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpadataReportes bindSmpadataReportesApi2Db(SmpadataReportesApi itemApi) throws SmException{
		return bindSmpadataReportesApi2Db(itemApi, 0);
	}


	public static  SmpadataReportes bindSmpadataReportesApi2Db(SmpadataReportesApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpadataReportes itemDb = new SmpadataReportes();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setTipo(itemApi.getTipo());
		itemDb.setParametros(itemApi.getParametros());
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setCreacion(itemApi.getCreacion());
		itemDb.setAvance(itemApi.getAvance());
		itemDb.setCodigoMedia(itemApi.getCodigoMedia());
		itemDb.setError(itemApi.getError());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbReportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Reportes 
	 * ******************************************************************* */	
	 
	public static SmpadataReportesApi bindSmpadataReportesDb2Api(SmpadataReportes itemDb) throws SmException{
		return bindSmpadataReportesDb2Api(itemDb, 0);
	}	 

	public static SmpadataReportesApi bindSmpadataReportesDb2Api(SmpadataReportes itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpadataReportesApi itemApi = new SmpadataReportesApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setTipo(itemDb.getTipo());
		itemApi.setParametros(itemDb.getParametros());
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setCreacion(itemDb.getCreacion());
		itemApi.setAvance(itemDb.getAvance());
		itemApi.setCodigoMedia(itemDb.getCodigoMedia());
		itemApi.setError(itemDb.getError());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiReportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpadataReportesApi bindSmpadataReportesMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpadataReportesApi itemApi = new SmpadataReportesApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitReportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setTipo( (String) map.get("tipo"));
		itemApi.setParametros( (String) map.get("parametros"));
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setCreacion( DateTimeUtils.multiParseDateTimeString((String)map.get("creacion")));
		itemApi.setAvance( ConvertionUtils.objectToIntegerExceptionNull(map.get("avance")));
		itemApi.setCodigoMedia( (String) map.get("codigoMedia"));
		itemApi.setError( (String) map.get("error"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiReportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}


}
