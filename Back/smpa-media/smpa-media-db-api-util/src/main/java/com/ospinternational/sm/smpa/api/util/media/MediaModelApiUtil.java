package com.ospinternational.sm.smpa.api.util.media;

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
import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;
import com.ospinternational.sm.smpa.service.domain.media.SmpamedArchivo;
import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;
import com.ospinternational.sm.smpa.service.domain.media.SmpamedArchivo;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase de utilerias para conversion entre Entidades y Pojo del API
 * @author OSP international
 *
 */
public class MediaModelApiUtil {

	private MediaModelApiUtil() {
		throw new IllegalStateException("Utility class");
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public static  SmpamedArchivo bindSmpamedArchivoApi2Db(SmpamedArchivoApi itemApi) throws SmException{
		return bindSmpamedArchivoApi2Db(itemApi, 0);
	}


	public static  SmpamedArchivo bindSmpamedArchivoApi2Db(SmpamedArchivoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpamedArchivo itemDb = new SmpamedArchivo();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setNombre(itemApi.getNombre());
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setTipo(itemApi.getTipo());
		itemDb.setPublico(itemApi.getPublico());
		itemDb.setDescripcion(itemApi.getDescripcion());
		itemDb.setUsuario(itemApi.getUsuario());
		itemDb.setRuta(itemApi.getRuta());
		itemDb.setCreacion(itemApi.getCreacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Archivo 
	 * ******************************************************************* */	
	 
	public static SmpamedArchivoApi bindSmpamedArchivoDb2Api(SmpamedArchivo itemDb) throws SmException{
		return bindSmpamedArchivoDb2Api(itemDb, 0);
	}	 

	public static SmpamedArchivoApi bindSmpamedArchivoDb2Api(SmpamedArchivo itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpamedArchivoApi itemApi = new SmpamedArchivoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setNombre(itemDb.getNombre());
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setTipo(itemDb.getTipo());
		itemApi.setPublico(itemDb.getPublico());
		itemApi.setDescripcion(itemDb.getDescripcion());
		itemApi.setUsuario(itemDb.getUsuario());
		itemApi.setRuta(itemDb.getRuta());
		itemApi.setCreacion(itemDb.getCreacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpamedArchivoApi bindSmpamedArchivoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpamedArchivoApi itemApi = new SmpamedArchivoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setNombre( (String) map.get("nombre"));
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setTipo( (String) map.get("tipo"));
		itemApi.setPublico( (Boolean) map.get("publico"));
		itemApi.setDescripcion( (String) map.get("descripcion"));
		itemApi.setUsuario( (String) map.get("usuario"));
		itemApi.setRuta( (String) map.get("ruta"));
		itemApi.setCreacion( DateTimeUtils.multiParseDateTimeString((String)map.get("creacion")));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}


}
