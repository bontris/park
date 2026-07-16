package com.ospinternational.sm.smpa.api.util.parametros;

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
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparParametro;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparFestivosApi;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparFestivos;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparParametro;

import com.ospinternational.sm.smpa.api.data.parametros.SmpaparFestivosApi;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparFestivos;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase de utilerias para conversion entre Entidades y Pojo del API
 * @author OSP international
 *
 */
public class ParametrosModelApiUtil {

	private ParametrosModelApiUtil() {
		throw new IllegalStateException("Utility class");
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public static  SmpaparParametro bindSmpaparParametroApi2Db(SmpaparParametroApi itemApi) throws SmException{
		return bindSmpaparParametroApi2Db(itemApi, 0);
	}


	public static  SmpaparParametro bindSmpaparParametroApi2Db(SmpaparParametroApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaparParametro itemDb = new SmpaparParametro();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setValor(itemApi.getValor());
		itemDb.setDescripcion(itemApi.getDescripcion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Parametro 
	 * ******************************************************************* */	
	 
	public static SmpaparParametroApi bindSmpaparParametroDb2Api(SmpaparParametro itemDb) throws SmException{
		return bindSmpaparParametroDb2Api(itemDb, 0);
	}	 

	public static SmpaparParametroApi bindSmpaparParametroDb2Api(SmpaparParametro itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaparParametroApi itemApi = new SmpaparParametroApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setValor(itemDb.getValor());
		itemApi.setDescripcion(itemDb.getDescripcion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaparParametroApi bindSmpaparParametroMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaparParametroApi itemApi = new SmpaparParametroApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setValor( (String) map.get("valor"));
		itemApi.setDescripcion( (String) map.get("descripcion"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaparFestivos bindSmpaparFestivosApi2Db(SmpaparFestivosApi itemApi) throws SmException{
		return bindSmpaparFestivosApi2Db(itemApi, 0);
	}


	public static  SmpaparFestivos bindSmpaparFestivosApi2Db(SmpaparFestivosApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaparFestivos itemDb = new SmpaparFestivos();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setFecha(itemApi.getFecha());
		itemDb.setDescripcion(itemApi.getDescripcion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbFestivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Festivos 
	 * ******************************************************************* */	
	 
	public static SmpaparFestivosApi bindSmpaparFestivosDb2Api(SmpaparFestivos itemDb) throws SmException{
		return bindSmpaparFestivosDb2Api(itemDb, 0);
	}	 

	public static SmpaparFestivosApi bindSmpaparFestivosDb2Api(SmpaparFestivos itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaparFestivosApi itemApi = new SmpaparFestivosApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setFecha(itemDb.getFecha());
		itemApi.setDescripcion(itemDb.getDescripcion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiFestivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaparFestivosApi bindSmpaparFestivosMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaparFestivosApi itemApi = new SmpaparFestivosApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitFestivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setFecha( DateUtils.multiParseDateString((String)map.get("fecha")));
		itemApi.setDescripcion( (String) map.get("descripcion"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiFestivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}


}
