package com.ospinternational.sm.smpa.api.util.entidades;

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
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentEntidad;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentVehiculo;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentEntidad;

import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentVehiculo;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase de utilerias para conversion entre Entidades y Pojo del API
 * @author OSP international
 *
 */
public class EntidadesModelApiUtil {

	private EntidadesModelApiUtil() {
		throw new IllegalStateException("Utility class");
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public static  SmpaentEntidad bindSmpaentEntidadApi2Db(SmpaentEntidadApi itemApi) throws SmException{
		return bindSmpaentEntidadApi2Db(itemApi, 0);
	}


	public static  SmpaentEntidad bindSmpaentEntidadApi2Db(SmpaentEntidadApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaentEntidad itemDb = new SmpaentEntidad();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setNombre(itemApi.getNombre());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Entidad 
	 * ******************************************************************* */	
	 
	public static SmpaentEntidadApi bindSmpaentEntidadDb2Api(SmpaentEntidad itemDb) throws SmException{
		return bindSmpaentEntidadDb2Api(itemDb, 0);
	}	 

	public static SmpaentEntidadApi bindSmpaentEntidadDb2Api(SmpaentEntidad itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaentEntidadApi itemApi = new SmpaentEntidadApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaentEntidadApi bindSmpaentEntidadMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaentEntidadApi itemApi = new SmpaentEntidadApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaentVehiculo bindSmpaentVehiculoApi2Db(SmpaentVehiculoApi itemApi) throws SmException{
		return bindSmpaentVehiculoApi2Db(itemApi, 0);
	}


	public static  SmpaentVehiculo bindSmpaentVehiculoApi2Db(SmpaentVehiculoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaentVehiculo itemDb = new SmpaentVehiculo();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setPlaca(itemApi.getPlaca());
		if(itemApi.getEntidad() != null){
			itemDb.setEntidad(bindSmpaentEntidadApi2Db(itemApi.getEntidad(), level));
			itemDb.setEntidadId(itemApi.getEntidad().getId());
		}
		
		itemDb.setAlias(itemApi.getAlias());
		itemDb.setMarca(itemApi.getMarca());
		itemDb.setSerie(itemApi.getSerie());
		itemDb.setModelo(itemApi.getModelo());
		itemDb.setClaseVehiculo(itemApi.getClaseVehiculo());
		itemDb.setTipoCombustible(itemApi.getTipoCombustible());
		itemDb.setActivo(itemApi.getActivo());
		itemDb.setCreacion(itemApi.getCreacion());
		itemDb.setInicioServicio(itemApi.getInicioServicio());
		itemDb.setFinServicio(itemApi.getFinServicio());
		itemDb.setObservaciones(itemApi.getObservaciones());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Vehiculo 
	 * ******************************************************************* */	
	 
	public static SmpaentVehiculoApi bindSmpaentVehiculoDb2Api(SmpaentVehiculo itemDb) throws SmException{
		return bindSmpaentVehiculoDb2Api(itemDb, 0);
	}	 

	public static SmpaentVehiculoApi bindSmpaentVehiculoDb2Api(SmpaentVehiculo itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaentVehiculoApi itemApi = new SmpaentVehiculoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setPlaca(itemDb.getPlaca());
		if(itemDb.getEntidad() != null){
			itemApi.setEntidad(bindSmpaentEntidadDb2Api(itemDb.getEntidad(), level));
		}
		itemApi.setAlias(itemDb.getAlias());
		itemApi.setMarca(itemDb.getMarca());
		itemApi.setSerie(itemDb.getSerie());
		itemApi.setModelo(itemDb.getModelo());
		itemApi.setClaseVehiculo(itemDb.getClaseVehiculo());
		itemApi.setTipoCombustible(itemDb.getTipoCombustible());
		itemApi.setActivo(itemDb.getActivo());
		itemApi.setCreacion(itemDb.getCreacion());
		itemApi.setInicioServicio(itemDb.getInicioServicio());
		itemApi.setFinServicio(itemDb.getFinServicio());
		itemApi.setObservaciones(itemDb.getObservaciones());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaentVehiculoApi bindSmpaentVehiculoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaentVehiculoApi itemApi = new SmpaentVehiculoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setPlaca( (String) map.get("placa"));
		if(map.get("entidad") != null){
			itemApi.setEntidad(new SmpaentEntidadApi());
		itemApi.getEntidad().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("entidad")).get("id")));
		}
		itemApi.setAlias( (String) map.get("alias"));
		itemApi.setMarca( (String) map.get("marca"));
		itemApi.setSerie( (String) map.get("serie"));
		itemApi.setModelo( ConvertionUtils.objectToIntegerExceptionNull(map.get("modelo")));
		itemApi.setClaseVehiculo( (String) map.get("claseVehiculo"));
		itemApi.setTipoCombustible( (String) map.get("tipoCombustible"));
		itemApi.setActivo( (Boolean) map.get("activo"));
		itemApi.setCreacion( DateTimeUtils.multiParseDateTimeString((String)map.get("creacion")));
		itemApi.setInicioServicio( DateUtils.multiParseDateString((String)map.get("inicioServicio")));
		itemApi.setFinServicio( DateUtils.multiParseDateString((String)map.get("finServicio")));
		itemApi.setObservaciones( (String) map.get("observaciones"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}


}
