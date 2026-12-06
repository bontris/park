package com.ospinternational.sm.smpa.api.util.seguridad;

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
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegDominioApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegDominio;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegRolApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegRol;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegOrganizacionApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegOrganizacion;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegUsuario;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermiso;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoRolApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermisoRol;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegAuditoriaUsuariosApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegAuditoriaUsuarios;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegCategoriaTallerApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegCategoriaTaller;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegDominioApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegDominio;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegRolApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegRol;

import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegCategoriaRol;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegCategoriaRolApi;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegOrganizacionApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegOrganizacion;

import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegCategoriaRol;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegCategoriaRolApi;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegUsuario;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermiso;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoRolApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermisoRol;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegAuditoriaUsuariosApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegAuditoriaUsuarios;

import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegAccion;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegAccionApi;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegCategoriaTallerApi;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegCategoriaTaller;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase de utilerias para conversion entre Entidades y Pojo del API
 * @author OSP international
 *
 */
public class SeguridadModelApiUtil {

	private SeguridadModelApiUtil() {
		throw new IllegalStateException("Utility class");
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public static  SmpasegDominio bindSmpasegDominioApi2Db(SmpasegDominioApi itemApi) throws SmException{
		return bindSmpasegDominioApi2Db(itemApi, 0);
	}


	public static  SmpasegDominio bindSmpasegDominioApi2Db(SmpasegDominioApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpasegDominio itemDb = new SmpasegDominio();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setNombre(itemApi.getNombre());
		itemDb.setHabilitado(itemApi.getHabilitado());
		itemDb.setCodigo(itemApi.getCodigo());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Dominio 
	 * ******************************************************************* */	
	 
	public static SmpasegDominioApi bindSmpasegDominioDb2Api(SmpasegDominio itemDb) throws SmException{
		return bindSmpasegDominioDb2Api(itemDb, 0);
	}	 

	public static SmpasegDominioApi bindSmpasegDominioDb2Api(SmpasegDominio itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpasegDominioApi itemApi = new SmpasegDominioApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setNombre(itemDb.getNombre());
		itemApi.setHabilitado(itemDb.getHabilitado());
		itemApi.setCodigo(itemDb.getCodigo());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpasegDominioApi bindSmpasegDominioMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpasegDominioApi itemApi = new SmpasegDominioApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setNombre( (String) map.get("nombre"));
		itemApi.setHabilitado( (Boolean) map.get("habilitado"));
		itemApi.setCodigo( (String) map.get("codigo"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpasegRol bindSmpasegRolApi2Db(SmpasegRolApi itemApi) throws SmException{
		return bindSmpasegRolApi2Db(itemApi, 0);
	}


	public static  SmpasegRol bindSmpasegRolApi2Db(SmpasegRolApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpasegRol itemDb = new SmpasegRol();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setNombre(itemApi.getNombre());
		if(itemApi.getCategoria() != null)itemDb.setCategoria(SmpasegCategoriaRol.valueOf(itemApi.getCategoria().name()));
		itemDb.setNivel(itemApi.getNivel());
		itemDb.setDescripcion(itemApi.getDescripcion());
		itemDb.setUltimoCambio(itemApi.getUltimoCambio());
		itemDb.setCreacion(itemApi.getCreacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Rol 
	 * ******************************************************************* */	
	 
	public static SmpasegRolApi bindSmpasegRolDb2Api(SmpasegRol itemDb) throws SmException{
		return bindSmpasegRolDb2Api(itemDb, 0);
	}	 

	public static SmpasegRolApi bindSmpasegRolDb2Api(SmpasegRol itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpasegRolApi itemApi = new SmpasegRolApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
		if(itemDb.getCategoria() != null)itemApi.setCategoria(SmpasegCategoriaRolApi.valueOf(itemDb.getCategoria().name()));
		itemApi.setNivel(itemDb.getNivel());
		itemApi.setDescripcion(itemDb.getDescripcion());
		itemApi.setUltimoCambio(itemDb.getUltimoCambio());
		itemApi.setCreacion(itemDb.getCreacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpasegRolApi bindSmpasegRolMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpasegRolApi itemApi = new SmpasegRolApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
		if(map.get("categoria") != null)itemApi.setCategoria(SmpasegCategoriaRolApi.valueOf( (String)map.get("categoria")));
		itemApi.setNivel( ConvertionUtils.objectToIntegerExceptionNull(map.get("nivel")));
		itemApi.setDescripcion( (String) map.get("descripcion"));
		itemApi.setUltimoCambio( DateTimeUtils.multiParseDateTimeString((String)map.get("ultimoCambio")));
		itemApi.setCreacion( DateTimeUtils.multiParseDateTimeString((String)map.get("creacion")));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpasegOrganizacion bindSmpasegOrganizacionApi2Db(SmpasegOrganizacionApi itemApi) throws SmException{
		return bindSmpasegOrganizacionApi2Db(itemApi, 0);
	}


	public static  SmpasegOrganizacion bindSmpasegOrganizacionApi2Db(SmpasegOrganizacionApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpasegOrganizacion itemDb = new SmpasegOrganizacion();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setNombre(itemApi.getNombre());
		if(itemApi.getCategoria() != null)itemDb.setCategoria(SmpasegCategoriaRol.valueOf(itemApi.getCategoria().name()));
		if(itemApi.getCategoriaTaller() != null){
			itemDb.setCategoriaTaller(bindSmpasegCategoriaTallerApi2Db(itemApi.getCategoriaTaller(), level));
			itemDb.setCategoriaTallerId(itemApi.getCategoriaTaller().getId());
		}
		
		itemDb.setLogo(itemApi.getLogo());
		itemDb.setEmail(itemApi.getEmail());
		itemDb.setDireccion(itemApi.getDireccion());
		itemDb.setNit(itemApi.getNit());
		itemDb.setObservaciones(itemApi.getObservaciones());
		itemDb.setCorreosNotificacion(itemApi.getCorreosNotificacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Organizacion 
	 * ******************************************************************* */	
	 
	public static SmpasegOrganizacionApi bindSmpasegOrganizacionDb2Api(SmpasegOrganizacion itemDb) throws SmException{
		return bindSmpasegOrganizacionDb2Api(itemDb, 0);
	}	 

	public static SmpasegOrganizacionApi bindSmpasegOrganizacionDb2Api(SmpasegOrganizacion itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpasegOrganizacionApi itemApi = new SmpasegOrganizacionApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
		if(itemDb.getCategoria() != null)itemApi.setCategoria(SmpasegCategoriaRolApi.valueOf(itemDb.getCategoria().name()));
		if(itemDb.getCategoriaTaller() != null){
			itemApi.setCategoriaTaller(bindSmpasegCategoriaTallerDb2Api(itemDb.getCategoriaTaller(), level));
		}
		itemApi.setLogo(itemDb.getLogo());
		itemApi.setEmail(itemDb.getEmail());
		itemApi.setDireccion(itemDb.getDireccion());
		itemApi.setNit(itemDb.getNit());
		itemApi.setObservaciones(itemDb.getObservaciones());
		itemApi.setCorreosNotificacion(itemDb.getCorreosNotificacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpasegOrganizacionApi bindSmpasegOrganizacionMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpasegOrganizacionApi itemApi = new SmpasegOrganizacionApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
		if(map.get("categoria") != null)itemApi.setCategoria(SmpasegCategoriaRolApi.valueOf( (String)map.get("categoria")));
		if(map.get("categoriaTaller") != null){
			itemApi.setCategoriaTaller(new SmpasegCategoriaTallerApi());
		itemApi.getCategoriaTaller().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("categoriaTaller")).get("id")));
		}
		itemApi.setLogo( (String) map.get("logo"));
		itemApi.setEmail( (String) map.get("email"));
		itemApi.setDireccion( (String) map.get("direccion"));
		itemApi.setNit( (String) map.get("nit"));
		itemApi.setObservaciones( (String) map.get("observaciones"));
		itemApi.setCorreosNotificacion( (String) map.get("correosNotificacion"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpasegUsuario bindSmpasegUsuarioApi2Db(SmpasegUsuarioApi itemApi) throws SmException{
		return bindSmpasegUsuarioApi2Db(itemApi, 0);
	}


	public static  SmpasegUsuario bindSmpasegUsuarioApi2Db(SmpasegUsuarioApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpasegUsuario itemDb = new SmpasegUsuario();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setEmail(itemApi.getEmail());
		if(itemApi.getRol() != null){
			itemDb.setRol(bindSmpasegRolApi2Db(itemApi.getRol(), level));
			itemDb.setRolId(itemApi.getRol().getId());
		}
		
		if(itemApi.getOrganizacion() != null){
			itemDb.setOrganizacion(bindSmpasegOrganizacionApi2Db(itemApi.getOrganizacion(), level));
			itemDb.setOrganizacionId(itemApi.getOrganizacion().getId());
		}
		
		itemDb.setPassword(itemApi.getPassword());
		itemDb.setHabilitar(itemApi.getHabilitar());
		itemDb.setNombre(itemApi.getNombre());
		itemDb.setApellidos(itemApi.getApellidos());
		itemDb.setCelular(itemApi.getCelular());
		itemDb.setExpiraPassword(itemApi.getExpiraPassword());
		itemDb.setFechaActualizacion(itemApi.getFechaActualizacion());
		itemDb.setFechaCreacion(itemApi.getFechaCreacion());
		itemDb.setArea(itemApi.getArea());
		if(itemApi.getDominio() != null){
			itemDb.setDominio(bindSmpasegDominioApi2Db(itemApi.getDominio(), level));
			itemDb.setDominioId(itemApi.getDominio().getId());
		}
		
		itemDb.setPushKey(itemApi.getPushKey());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbUsuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Usuario 
	 * ******************************************************************* */	
	 
	public static SmpasegUsuarioApi bindSmpasegUsuarioDb2Api(SmpasegUsuario itemDb) throws SmException{
		return bindSmpasegUsuarioDb2Api(itemDb, 0);
	}	 

	public static SmpasegUsuarioApi bindSmpasegUsuarioDb2Api(SmpasegUsuario itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpasegUsuarioApi itemApi = new SmpasegUsuarioApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setEmail(itemDb.getEmail());
		if(itemDb.getRol() != null){
			itemApi.setRol(bindSmpasegRolDb2Api(itemDb.getRol(), level));
		}
		if(itemDb.getOrganizacion() != null){
			itemApi.setOrganizacion(bindSmpasegOrganizacionDb2Api(itemDb.getOrganizacion(), level));
		}
		// R-03 (seguridad): NO exponer el hash de contraseña en las respuestas del API.
		// La edición de usuario conserva la clave en el lado del servidor (ver SeguridadCoreBusinessImpl.saveUsuario);
		// el cambio de clave va por el flujo dedicado change-password.
		itemApi.setPassword(null);
		itemApi.setHabilitar(itemDb.getHabilitar());
		itemApi.setNombre(itemDb.getNombre());
		itemApi.setApellidos(itemDb.getApellidos());
		itemApi.setCelular(itemDb.getCelular());
		itemApi.setExpiraPassword(itemDb.getExpiraPassword());
		itemApi.setFechaActualizacion(itemDb.getFechaActualizacion());
		itemApi.setFechaCreacion(itemDb.getFechaCreacion());
		itemApi.setArea(itemDb.getArea());
		if(itemDb.getDominio() != null){
			itemApi.setDominio(bindSmpasegDominioDb2Api(itemDb.getDominio(), level));
		}
		itemApi.setPushKey(itemDb.getPushKey());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiUsuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpasegUsuarioApi bindSmpasegUsuarioMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpasegUsuarioApi itemApi = new SmpasegUsuarioApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitUsuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setEmail( (String) map.get("email"));
		if(map.get("rol") != null){
			itemApi.setRol(new SmpasegRolApi());
		itemApi.getRol().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("rol")).get("id")));
		}
		if(map.get("organizacion") != null){
			itemApi.setOrganizacion(new SmpasegOrganizacionApi());
		itemApi.getOrganizacion().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("organizacion")).get("id")));
		}
		itemApi.setPassword( (String) map.get("password"));
		itemApi.setHabilitar( (Boolean) map.get("habilitar"));
		itemApi.setNombre( (String) map.get("nombre"));
		itemApi.setApellidos( (String) map.get("apellidos"));
		itemApi.setCelular( (String) map.get("celular"));
		itemApi.setExpiraPassword( DateTimeUtils.multiParseDateTimeString((String)map.get("expiraPassword")));
		itemApi.setFechaActualizacion( DateTimeUtils.multiParseDateTimeString((String)map.get("fechaActualizacion")));
		itemApi.setFechaCreacion( DateTimeUtils.multiParseDateTimeString((String)map.get("fechaCreacion")));
		itemApi.setArea( (String) map.get("area"));
		if(map.get("dominio") != null){
			itemApi.setDominio(new SmpasegDominioApi());
		itemApi.getDominio().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("dominio")).get("id")));
		}
		itemApi.setPushKey( (String) map.get("pushKey"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiUsuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpasegPermiso bindSmpasegPermisoApi2Db(SmpasegPermisoApi itemApi) throws SmException{
		return bindSmpasegPermisoApi2Db(itemApi, 0);
	}


	public static  SmpasegPermiso bindSmpasegPermisoApi2Db(SmpasegPermisoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpasegPermiso itemDb = new SmpasegPermiso();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setDescripcion(itemApi.getDescripcion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbPermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Permiso 
	 * ******************************************************************* */	
	 
	public static SmpasegPermisoApi bindSmpasegPermisoDb2Api(SmpasegPermiso itemDb) throws SmException{
		return bindSmpasegPermisoDb2Api(itemDb, 0);
	}	 

	public static SmpasegPermisoApi bindSmpasegPermisoDb2Api(SmpasegPermiso itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpasegPermisoApi itemApi = new SmpasegPermisoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setDescripcion(itemDb.getDescripcion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiPermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpasegPermisoApi bindSmpasegPermisoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpasegPermisoApi itemApi = new SmpasegPermisoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitPermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setDescripcion( (String) map.get("descripcion"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiPermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpasegPermisoRol bindSmpasegPermisoRolApi2Db(SmpasegPermisoRolApi itemApi) throws SmException{
		return bindSmpasegPermisoRolApi2Db(itemApi, 0);
	}


	public static  SmpasegPermisoRol bindSmpasegPermisoRolApi2Db(SmpasegPermisoRolApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpasegPermisoRol itemDb = new SmpasegPermisoRol();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		if(itemApi.getRol() != null){
			itemDb.setRol(bindSmpasegRolApi2Db(itemApi.getRol(), level));
			itemDb.setRolId(itemApi.getRol().getId());
		}
		
		if(itemApi.getPermiso() != null){
			itemDb.setPermiso(bindSmpasegPermisoApi2Db(itemApi.getPermiso(), level));
			itemDb.setPermisoId(itemApi.getPermiso().getId());
		}
		
		itemDb.setFechaCreacion(itemApi.getFechaCreacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbPermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos PermisoRol 
	 * ******************************************************************* */	
	 
	public static SmpasegPermisoRolApi bindSmpasegPermisoRolDb2Api(SmpasegPermisoRol itemDb) throws SmException{
		return bindSmpasegPermisoRolDb2Api(itemDb, 0);
	}	 

	public static SmpasegPermisoRolApi bindSmpasegPermisoRolDb2Api(SmpasegPermisoRol itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpasegPermisoRolApi itemApi = new SmpasegPermisoRolApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		if(itemDb.getRol() != null){
			itemApi.setRol(bindSmpasegRolDb2Api(itemDb.getRol(), level));
		}
		if(itemDb.getPermiso() != null){
			itemApi.setPermiso(bindSmpasegPermisoDb2Api(itemDb.getPermiso(), level));
		}
		itemApi.setFechaCreacion(itemDb.getFechaCreacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiPermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpasegPermisoRolApi bindSmpasegPermisoRolMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpasegPermisoRolApi itemApi = new SmpasegPermisoRolApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitPermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(map.get("rol") != null){
			itemApi.setRol(new SmpasegRolApi());
		itemApi.getRol().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("rol")).get("id")));
		}
		if(map.get("permiso") != null){
			itemApi.setPermiso(new SmpasegPermisoApi());
		itemApi.getPermiso().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("permiso")).get("id")));
		}
		itemApi.setFechaCreacion( DateTimeUtils.multiParseDateTimeString((String)map.get("fechaCreacion")));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiPermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpasegAuditoriaUsuarios bindSmpasegAuditoriaUsuariosApi2Db(SmpasegAuditoriaUsuariosApi itemApi) throws SmException{
		return bindSmpasegAuditoriaUsuariosApi2Db(itemApi, 0);
	}


	public static  SmpasegAuditoriaUsuarios bindSmpasegAuditoriaUsuariosApi2Db(SmpasegAuditoriaUsuariosApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpasegAuditoriaUsuarios itemDb = new SmpasegAuditoriaUsuarios();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		if(itemApi.getAccion() != null)itemDb.setAccion(SmpasegAccion.valueOf(itemApi.getAccion().name()));
		itemDb.setFecha(itemApi.getFecha());
		if(itemApi.getUsuario() != null){
			itemDb.setUsuario(bindSmpasegUsuarioApi2Db(itemApi.getUsuario(), level));
			itemDb.setUsuarioId(itemApi.getUsuario().getId());
		}
		
		itemDb.setDetalle(itemApi.getDetalle());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbAuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos AuditoriaUsuarios 
	 * ******************************************************************* */	
	 
	public static SmpasegAuditoriaUsuariosApi bindSmpasegAuditoriaUsuariosDb2Api(SmpasegAuditoriaUsuarios itemDb) throws SmException{
		return bindSmpasegAuditoriaUsuariosDb2Api(itemDb, 0);
	}	 

	public static SmpasegAuditoriaUsuariosApi bindSmpasegAuditoriaUsuariosDb2Api(SmpasegAuditoriaUsuarios itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpasegAuditoriaUsuariosApi itemApi = new SmpasegAuditoriaUsuariosApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		if(itemDb.getAccion() != null)itemApi.setAccion(SmpasegAccionApi.valueOf(itemDb.getAccion().name()));
		itemApi.setFecha(itemDb.getFecha());
		if(itemDb.getUsuario() != null){
			itemApi.setUsuario(bindSmpasegUsuarioDb2Api(itemDb.getUsuario(), level));
		}
		itemApi.setDetalle(itemDb.getDetalle());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiAuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpasegAuditoriaUsuariosApi bindSmpasegAuditoriaUsuariosMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpasegAuditoriaUsuariosApi itemApi = new SmpasegAuditoriaUsuariosApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitAuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(map.get("accion") != null)itemApi.setAccion(SmpasegAccionApi.valueOf( (String)map.get("accion")));
		itemApi.setFecha( DateTimeUtils.multiParseDateTimeString((String)map.get("fecha")));
		if(map.get("usuario") != null){
			itemApi.setUsuario(new SmpasegUsuarioApi());
		itemApi.getUsuario().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("usuario")).get("id")));
		}
		itemApi.setDetalle( (String) map.get("detalle"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiAuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpasegCategoriaTaller bindSmpasegCategoriaTallerApi2Db(SmpasegCategoriaTallerApi itemApi) throws SmException{
		return bindSmpasegCategoriaTallerApi2Db(itemApi, 0);
	}


	public static  SmpasegCategoriaTaller bindSmpasegCategoriaTallerApi2Db(SmpasegCategoriaTallerApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpasegCategoriaTaller itemDb = new SmpasegCategoriaTaller();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setDescripcion(itemApi.getDescripcion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos CategoriaTaller 
	 * ******************************************************************* */	
	 
	public static SmpasegCategoriaTallerApi bindSmpasegCategoriaTallerDb2Api(SmpasegCategoriaTaller itemDb) throws SmException{
		return bindSmpasegCategoriaTallerDb2Api(itemDb, 0);
	}	 

	public static SmpasegCategoriaTallerApi bindSmpasegCategoriaTallerDb2Api(SmpasegCategoriaTaller itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpasegCategoriaTallerApi itemApi = new SmpasegCategoriaTallerApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setDescripcion(itemDb.getDescripcion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpasegCategoriaTallerApi bindSmpasegCategoriaTallerMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpasegCategoriaTallerApi itemApi = new SmpasegCategoriaTallerApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setDescripcion( (String) map.get("descripcion"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}


}
