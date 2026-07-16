package com.ospinternational.sm.smpa.api.util.repuestos;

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
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSistema;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSubsistema;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoRepuesto;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepCategoriaTallerApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepCategoriaTaller;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepMarca;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSerie;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoVehiculo;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuesto;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuestosPorTipoVehiculo;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServicio;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServiciosPorTipoVehiculo;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSistema;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSubsistema;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoRepuesto;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepCategoriaTallerApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepCategoriaTaller;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepMarca;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSerie;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoVehiculo;

import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepClaseVehiculo;
import com.ospinternational.sm.smpa.api.data.enums.repuestos.SmparepClaseVehiculoApi;

import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepTipoCombustible;
import com.ospinternational.sm.smpa.api.data.enums.repuestos.SmparepTipoCombustibleApi;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuesto;

import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepUnidades;
import com.ospinternational.sm.smpa.api.data.enums.repuestos.SmparepUnidadesApi;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuestosPorTipoVehiculo;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServicio;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServiciosPorTipoVehiculo;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase de utilerias para conversion entre Entidades y Pojo del API
 * @author OSP international
 *
 */
public class RepuestosModelApiUtil {

	private RepuestosModelApiUtil() {
		throw new IllegalStateException("Utility class");
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public static  SmparepSistema bindSmparepSistemaApi2Db(SmparepSistemaApi itemApi) throws SmException{
		return bindSmparepSistemaApi2Db(itemApi, 0);
	}


	public static  SmparepSistema bindSmparepSistemaApi2Db(SmparepSistemaApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmparepSistema itemDb = new SmparepSistema();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setNombre(itemApi.getNombre());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Sistema 
	 * ******************************************************************* */	
	 
	public static SmparepSistemaApi bindSmparepSistemaDb2Api(SmparepSistema itemDb) throws SmException{
		return bindSmparepSistemaDb2Api(itemDb, 0);
	}	 

	public static SmparepSistemaApi bindSmparepSistemaDb2Api(SmparepSistema itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmparepSistemaApi itemApi = new SmparepSistemaApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmparepSistemaApi bindSmparepSistemaMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmparepSistemaApi itemApi = new SmparepSistemaApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmparepSubsistema bindSmparepSubsistemaApi2Db(SmparepSubsistemaApi itemApi) throws SmException{
		return bindSmparepSubsistemaApi2Db(itemApi, 0);
	}


	public static  SmparepSubsistema bindSmparepSubsistemaApi2Db(SmparepSubsistemaApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmparepSubsistema itemDb = new SmparepSubsistema();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setNombre(itemApi.getNombre());
		if(itemApi.getSistema() != null){
			itemDb.setSistema(bindSmparepSistemaApi2Db(itemApi.getSistema(), level));
			itemDb.setSistemaId(itemApi.getSistema().getId());
		}
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Subsistema 
	 * ******************************************************************* */	
	 
	public static SmparepSubsistemaApi bindSmparepSubsistemaDb2Api(SmparepSubsistema itemDb) throws SmException{
		return bindSmparepSubsistemaDb2Api(itemDb, 0);
	}	 

	public static SmparepSubsistemaApi bindSmparepSubsistemaDb2Api(SmparepSubsistema itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmparepSubsistemaApi itemApi = new SmparepSubsistemaApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
		if(itemDb.getSistema() != null){
			itemApi.setSistema(bindSmparepSistemaDb2Api(itemDb.getSistema(), level));
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmparepSubsistemaApi bindSmparepSubsistemaMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmparepSubsistemaApi itemApi = new SmparepSubsistemaApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
		if(map.get("sistema") != null){
			itemApi.setSistema(new SmparepSistemaApi());
		itemApi.getSistema().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("sistema")).get("id")));
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmparepTipoRepuesto bindSmparepTipoRepuestoApi2Db(SmparepTipoRepuestoApi itemApi) throws SmException{
		return bindSmparepTipoRepuestoApi2Db(itemApi, 0);
	}


	public static  SmparepTipoRepuesto bindSmparepTipoRepuestoApi2Db(SmparepTipoRepuestoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmparepTipoRepuesto itemDb = new SmparepTipoRepuesto();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setNombre(itemApi.getNombre());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos TipoRepuesto 
	 * ******************************************************************* */	
	 
	public static SmparepTipoRepuestoApi bindSmparepTipoRepuestoDb2Api(SmparepTipoRepuesto itemDb) throws SmException{
		return bindSmparepTipoRepuestoDb2Api(itemDb, 0);
	}	 

	public static SmparepTipoRepuestoApi bindSmparepTipoRepuestoDb2Api(SmparepTipoRepuesto itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmparepTipoRepuestoApi itemApi = new SmparepTipoRepuestoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmparepTipoRepuestoApi bindSmparepTipoRepuestoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmparepTipoRepuestoApi itemApi = new SmparepTipoRepuestoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmparepCategoriaTaller bindSmparepCategoriaTallerApi2Db(SmparepCategoriaTallerApi itemApi) throws SmException{
		return bindSmparepCategoriaTallerApi2Db(itemApi, 0);
	}


	public static  SmparepCategoriaTaller bindSmparepCategoriaTallerApi2Db(SmparepCategoriaTallerApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmparepCategoriaTaller itemDb = new SmparepCategoriaTaller();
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
	 
	public static SmparepCategoriaTallerApi bindSmparepCategoriaTallerDb2Api(SmparepCategoriaTaller itemDb) throws SmException{
		return bindSmparepCategoriaTallerDb2Api(itemDb, 0);
	}	 

	public static SmparepCategoriaTallerApi bindSmparepCategoriaTallerDb2Api(SmparepCategoriaTaller itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmparepCategoriaTallerApi itemApi = new SmparepCategoriaTallerApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setDescripcion(itemDb.getDescripcion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmparepCategoriaTallerApi bindSmparepCategoriaTallerMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmparepCategoriaTallerApi itemApi = new SmparepCategoriaTallerApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setDescripcion( (String) map.get("descripcion"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmparepMarca bindSmparepMarcaApi2Db(SmparepMarcaApi itemApi) throws SmException{
		return bindSmparepMarcaApi2Db(itemApi, 0);
	}


	public static  SmparepMarca bindSmparepMarcaApi2Db(SmparepMarcaApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmparepMarca itemDb = new SmparepMarca();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setNombre(itemApi.getNombre());
		itemDb.setCodigo(itemApi.getCodigo());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Marca 
	 * ******************************************************************* */	
	 
	public static SmparepMarcaApi bindSmparepMarcaDb2Api(SmparepMarca itemDb) throws SmException{
		return bindSmparepMarcaDb2Api(itemDb, 0);
	}	 

	public static SmparepMarcaApi bindSmparepMarcaDb2Api(SmparepMarca itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmparepMarcaApi itemApi = new SmparepMarcaApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setNombre(itemDb.getNombre());
		itemApi.setCodigo(itemDb.getCodigo());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmparepMarcaApi bindSmparepMarcaMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmparepMarcaApi itemApi = new SmparepMarcaApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setNombre( (String) map.get("nombre"));
		itemApi.setCodigo( (String) map.get("codigo"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmparepSerie bindSmparepSerieApi2Db(SmparepSerieApi itemApi) throws SmException{
		return bindSmparepSerieApi2Db(itemApi, 0);
	}


	public static  SmparepSerie bindSmparepSerieApi2Db(SmparepSerieApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmparepSerie itemDb = new SmparepSerie();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setNombre(itemApi.getNombre());
		itemDb.setCodigo(itemApi.getCodigo());
		if(itemApi.getMarca() != null){
			itemDb.setMarca(bindSmparepMarcaApi2Db(itemApi.getMarca(), level));
			itemDb.setMarcaId(itemApi.getMarca().getId());
		}
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Serie 
	 * ******************************************************************* */	
	 
	public static SmparepSerieApi bindSmparepSerieDb2Api(SmparepSerie itemDb) throws SmException{
		return bindSmparepSerieDb2Api(itemDb, 0);
	}	 

	public static SmparepSerieApi bindSmparepSerieDb2Api(SmparepSerie itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmparepSerieApi itemApi = new SmparepSerieApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setNombre(itemDb.getNombre());
		itemApi.setCodigo(itemDb.getCodigo());
		if(itemDb.getMarca() != null){
			itemApi.setMarca(bindSmparepMarcaDb2Api(itemDb.getMarca(), level));
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmparepSerieApi bindSmparepSerieMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmparepSerieApi itemApi = new SmparepSerieApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setNombre( (String) map.get("nombre"));
		itemApi.setCodigo( (String) map.get("codigo"));
		if(map.get("marca") != null){
			itemApi.setMarca(new SmparepMarcaApi());
		itemApi.getMarca().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("marca")).get("id")));
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmparepTipoVehiculo bindSmparepTipoVehiculoApi2Db(SmparepTipoVehiculoApi itemApi) throws SmException{
		return bindSmparepTipoVehiculoApi2Db(itemApi, 0);
	}


	public static  SmparepTipoVehiculo bindSmparepTipoVehiculoApi2Db(SmparepTipoVehiculoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmparepTipoVehiculo itemDb = new SmparepTipoVehiculo();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		if(itemApi.getMarca() != null){
			itemDb.setMarca(bindSmparepMarcaApi2Db(itemApi.getMarca(), level));
			itemDb.setMarcaId(itemApi.getMarca().getId());
		}
		
		if(itemApi.getSerie() != null){
			itemDb.setSerie(bindSmparepSerieApi2Db(itemApi.getSerie(), level));
			itemDb.setSerieId(itemApi.getSerie().getId());
		}
		
		itemDb.setModelo(itemApi.getModelo());
		if(itemApi.getClase() != null)itemDb.setClase(SmparepClaseVehiculo.valueOf(itemApi.getClase().name()));
		if(itemApi.getTipoCombustible() != null)itemDb.setTipoCombustible(SmparepTipoCombustible.valueOf(itemApi.getTipoCombustible().name()));
		itemDb.setCilindraje(itemApi.getCilindraje());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos TipoVehiculo 
	 * ******************************************************************* */	
	 
	public static SmparepTipoVehiculoApi bindSmparepTipoVehiculoDb2Api(SmparepTipoVehiculo itemDb) throws SmException{
		return bindSmparepTipoVehiculoDb2Api(itemDb, 0);
	}	 

	public static SmparepTipoVehiculoApi bindSmparepTipoVehiculoDb2Api(SmparepTipoVehiculo itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmparepTipoVehiculoApi itemApi = new SmparepTipoVehiculoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		if(itemDb.getMarca() != null){
			itemApi.setMarca(bindSmparepMarcaDb2Api(itemDb.getMarca(), level));
		}
		if(itemDb.getSerie() != null){
			itemApi.setSerie(bindSmparepSerieDb2Api(itemDb.getSerie(), level));
		}
		itemApi.setModelo(itemDb.getModelo());
		if(itemDb.getClase() != null)itemApi.setClase(SmparepClaseVehiculoApi.valueOf(itemDb.getClase().name()));
		if(itemDb.getTipoCombustible() != null)itemApi.setTipoCombustible(SmparepTipoCombustibleApi.valueOf(itemDb.getTipoCombustible().name()));
		itemApi.setCilindraje(itemDb.getCilindraje());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmparepTipoVehiculoApi bindSmparepTipoVehiculoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmparepTipoVehiculoApi itemApi = new SmparepTipoVehiculoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		if(map.get("marca") != null){
			itemApi.setMarca(new SmparepMarcaApi());
		itemApi.getMarca().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("marca")).get("id")));
		}
		if(map.get("serie") != null){
			itemApi.setSerie(new SmparepSerieApi());
		itemApi.getSerie().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("serie")).get("id")));
		}
		itemApi.setModelo( ConvertionUtils.objectToIntegerExceptionNull(map.get("modelo")));
		if(map.get("clase") != null)itemApi.setClase(SmparepClaseVehiculoApi.valueOf( (String)map.get("clase")));
		if(map.get("tipoCombustible") != null)itemApi.setTipoCombustible(SmparepTipoCombustibleApi.valueOf( (String)map.get("tipoCombustible")));
		itemApi.setCilindraje( ConvertionUtils.objectToIntegerExceptionNull(map.get("cilindraje")));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmparepRepuesto bindSmparepRepuestoApi2Db(SmparepRepuestoApi itemApi) throws SmException{
		return bindSmparepRepuestoApi2Db(itemApi, 0);
	}


	public static  SmparepRepuesto bindSmparepRepuestoApi2Db(SmparepRepuestoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmparepRepuesto itemDb = new SmparepRepuesto();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setNombre(itemApi.getNombre());
		if(itemApi.getSistema() != null){
			itemDb.setSistema(bindSmparepSistemaApi2Db(itemApi.getSistema(), level));
			itemDb.setSistemaId(itemApi.getSistema().getId());
		}
		
		if(itemApi.getSubsistema() != null){
			itemDb.setSubsistema(bindSmparepSubsistemaApi2Db(itemApi.getSubsistema(), level));
			itemDb.setSubsistemaId(itemApi.getSubsistema().getId());
		}
		
		if(itemApi.getTipo() != null){
			itemDb.setTipo(bindSmparepTipoRepuestoApi2Db(itemApi.getTipo(), level));
			itemDb.setTipoId(itemApi.getTipo().getId());
		}
		
		if(itemApi.getCategoriaTaller() != null){
			itemDb.setCategoriaTaller(bindSmparepCategoriaTallerApi2Db(itemApi.getCategoriaTaller(), level));
			itemDb.setCategoriaTallerId(itemApi.getCategoriaTaller().getId());
		}
		
		if(itemApi.getUnidad() != null)itemDb.setUnidad(SmparepUnidades.valueOf(itemApi.getUnidad().name()));
		itemDb.setPrecioUnidad(itemApi.getPrecioUnidad());
		itemDb.setPorcentajeIva(itemApi.getPorcentajeIva());
		itemDb.setPeriodoGarantia(itemApi.getPeriodoGarantia());
		itemDb.setNotas(itemApi.getNotas());
		itemDb.setAprobado(itemApi.getAprobado());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Repuesto 
	 * ******************************************************************* */	
	 
	public static SmparepRepuestoApi bindSmparepRepuestoDb2Api(SmparepRepuesto itemDb) throws SmException{
		return bindSmparepRepuestoDb2Api(itemDb, 0);
	}	 

	public static SmparepRepuestoApi bindSmparepRepuestoDb2Api(SmparepRepuesto itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmparepRepuestoApi itemApi = new SmparepRepuestoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
		if(itemDb.getSistema() != null){
			itemApi.setSistema(bindSmparepSistemaDb2Api(itemDb.getSistema(), level));
		}
		if(itemDb.getSubsistema() != null){
			itemApi.setSubsistema(bindSmparepSubsistemaDb2Api(itemDb.getSubsistema(), level));
		}
		if(itemDb.getTipo() != null){
			itemApi.setTipo(bindSmparepTipoRepuestoDb2Api(itemDb.getTipo(), level));
		}
		if(itemDb.getCategoriaTaller() != null){
			itemApi.setCategoriaTaller(bindSmparepCategoriaTallerDb2Api(itemDb.getCategoriaTaller(), level));
		}
		if(itemDb.getUnidad() != null)itemApi.setUnidad(SmparepUnidadesApi.valueOf(itemDb.getUnidad().name()));
		itemApi.setPrecioUnidad(itemDb.getPrecioUnidad());
		itemApi.setPorcentajeIva(itemDb.getPorcentajeIva());
		itemApi.setPeriodoGarantia(itemDb.getPeriodoGarantia());
		itemApi.setNotas(itemDb.getNotas());
		itemApi.setAprobado(itemDb.getAprobado());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmparepRepuestoApi bindSmparepRepuestoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmparepRepuestoApi itemApi = new SmparepRepuestoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
		if(map.get("sistema") != null){
			itemApi.setSistema(new SmparepSistemaApi());
		itemApi.getSistema().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("sistema")).get("id")));
		}
		if(map.get("subsistema") != null){
			itemApi.setSubsistema(new SmparepSubsistemaApi());
		itemApi.getSubsistema().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("subsistema")).get("id")));
		}
		if(map.get("tipo") != null){
			itemApi.setTipo(new SmparepTipoRepuestoApi());
		itemApi.getTipo().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("tipo")).get("id")));
		}
		if(map.get("categoriaTaller") != null){
			itemApi.setCategoriaTaller(new SmparepCategoriaTallerApi());
		itemApi.getCategoriaTaller().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("categoriaTaller")).get("id")));
		}
		if(map.get("unidad") != null)itemApi.setUnidad(SmparepUnidadesApi.valueOf( (String)map.get("unidad")));
		itemApi.setPrecioUnidad( (Double) map.get("precioUnidad"));
		itemApi.setPorcentajeIva( (Double) map.get("porcentajeIva"));
		itemApi.setPeriodoGarantia( ConvertionUtils.objectToIntegerExceptionNull(map.get("periodoGarantia")));
		itemApi.setNotas( (String) map.get("notas"));
		itemApi.setAprobado( (Boolean) map.get("aprobado"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmparepRepuestosPorTipoVehiculo bindSmparepRepuestosPorTipoVehiculoApi2Db(SmparepRepuestosPorTipoVehiculoApi itemApi) throws SmException{
		return bindSmparepRepuestosPorTipoVehiculoApi2Db(itemApi, 0);
	}


	public static  SmparepRepuestosPorTipoVehiculo bindSmparepRepuestosPorTipoVehiculoApi2Db(SmparepRepuestosPorTipoVehiculoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmparepRepuestosPorTipoVehiculo itemDb = new SmparepRepuestosPorTipoVehiculo();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		if(itemApi.getTipoVehiculo() != null){
			itemDb.setTipoVehiculo(bindSmparepTipoVehiculoApi2Db(itemApi.getTipoVehiculo(), level));
			itemDb.setTipoVehiculoId(itemApi.getTipoVehiculo().getId());
		}
		
		if(itemApi.getRepuesto() != null){
			itemDb.setRepuesto(bindSmparepRepuestoApi2Db(itemApi.getRepuesto(), level));
			itemDb.setRepuestoId(itemApi.getRepuesto().getId());
		}
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo 
	 * ******************************************************************* */	
	 
	public static SmparepRepuestosPorTipoVehiculoApi bindSmparepRepuestosPorTipoVehiculoDb2Api(SmparepRepuestosPorTipoVehiculo itemDb) throws SmException{
		return bindSmparepRepuestosPorTipoVehiculoDb2Api(itemDb, 0);
	}	 

	public static SmparepRepuestosPorTipoVehiculoApi bindSmparepRepuestosPorTipoVehiculoDb2Api(SmparepRepuestosPorTipoVehiculo itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmparepRepuestosPorTipoVehiculoApi itemApi = new SmparepRepuestosPorTipoVehiculoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		if(itemDb.getTipoVehiculo() != null){
			itemApi.setTipoVehiculo(bindSmparepTipoVehiculoDb2Api(itemDb.getTipoVehiculo(), level));
		}
		if(itemDb.getRepuesto() != null){
			itemApi.setRepuesto(bindSmparepRepuestoDb2Api(itemDb.getRepuesto(), level));
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmparepRepuestosPorTipoVehiculoApi bindSmparepRepuestosPorTipoVehiculoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmparepRepuestosPorTipoVehiculoApi itemApi = new SmparepRepuestosPorTipoVehiculoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(map.get("tipoVehiculo") != null){
			itemApi.setTipoVehiculo(new SmparepTipoVehiculoApi());
		itemApi.getTipoVehiculo().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("tipoVehiculo")).get("id")));
		}
		if(map.get("repuesto") != null){
			itemApi.setRepuesto(new SmparepRepuestoApi());
		itemApi.getRepuesto().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("repuesto")).get("id")));
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmparepServicio bindSmparepServicioApi2Db(SmparepServicioApi itemApi) throws SmException{
		return bindSmparepServicioApi2Db(itemApi, 0);
	}


	public static  SmparepServicio bindSmparepServicioApi2Db(SmparepServicioApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmparepServicio itemDb = new SmparepServicio();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setNombre(itemApi.getNombre());
		if(itemApi.getSistema() != null){
			itemDb.setSistema(bindSmparepSistemaApi2Db(itemApi.getSistema(), level));
			itemDb.setSistemaId(itemApi.getSistema().getId());
		}
		
		if(itemApi.getSubsistema() != null){
			itemDb.setSubsistema(bindSmparepSubsistemaApi2Db(itemApi.getSubsistema(), level));
			itemDb.setSubsistemaId(itemApi.getSubsistema().getId());
		}
		
		if(itemApi.getCategoriaTaller() != null){
			itemDb.setCategoriaTaller(bindSmparepCategoriaTallerApi2Db(itemApi.getCategoriaTaller(), level));
			itemDb.setCategoriaTallerId(itemApi.getCategoriaTaller().getId());
		}
		
		itemDb.setPrecio(itemApi.getPrecio());
		itemDb.setPorcentajeIva(itemApi.getPorcentajeIva());
		itemDb.setNotas(itemApi.getNotas());
		itemDb.setAprobado(itemApi.getAprobado());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Servicio 
	 * ******************************************************************* */	
	 
	public static SmparepServicioApi bindSmparepServicioDb2Api(SmparepServicio itemDb) throws SmException{
		return bindSmparepServicioDb2Api(itemDb, 0);
	}	 

	public static SmparepServicioApi bindSmparepServicioDb2Api(SmparepServicio itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmparepServicioApi itemApi = new SmparepServicioApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
		if(itemDb.getSistema() != null){
			itemApi.setSistema(bindSmparepSistemaDb2Api(itemDb.getSistema(), level));
		}
		if(itemDb.getSubsistema() != null){
			itemApi.setSubsistema(bindSmparepSubsistemaDb2Api(itemDb.getSubsistema(), level));
		}
		if(itemDb.getCategoriaTaller() != null){
			itemApi.setCategoriaTaller(bindSmparepCategoriaTallerDb2Api(itemDb.getCategoriaTaller(), level));
		}
		itemApi.setPrecio(itemDb.getPrecio());
		itemApi.setPorcentajeIva(itemDb.getPorcentajeIva());
		itemApi.setNotas(itemDb.getNotas());
		itemApi.setAprobado(itemDb.getAprobado());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmparepServicioApi bindSmparepServicioMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmparepServicioApi itemApi = new SmparepServicioApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
		if(map.get("sistema") != null){
			itemApi.setSistema(new SmparepSistemaApi());
		itemApi.getSistema().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("sistema")).get("id")));
		}
		if(map.get("subsistema") != null){
			itemApi.setSubsistema(new SmparepSubsistemaApi());
		itemApi.getSubsistema().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("subsistema")).get("id")));
		}
		if(map.get("categoriaTaller") != null){
			itemApi.setCategoriaTaller(new SmparepCategoriaTallerApi());
		itemApi.getCategoriaTaller().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("categoriaTaller")).get("id")));
		}
		itemApi.setPrecio( (Double) map.get("precio"));
		itemApi.setPorcentajeIva( (Double) map.get("porcentajeIva"));
		itemApi.setNotas( (String) map.get("notas"));
		itemApi.setAprobado( (Boolean) map.get("aprobado"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmparepServiciosPorTipoVehiculo bindSmparepServiciosPorTipoVehiculoApi2Db(SmparepServiciosPorTipoVehiculoApi itemApi) throws SmException{
		return bindSmparepServiciosPorTipoVehiculoApi2Db(itemApi, 0);
	}


	public static  SmparepServiciosPorTipoVehiculo bindSmparepServiciosPorTipoVehiculoApi2Db(SmparepServiciosPorTipoVehiculoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmparepServiciosPorTipoVehiculo itemDb = new SmparepServiciosPorTipoVehiculo();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		if(itemApi.getTipoVehiculo() != null){
			itemDb.setTipoVehiculo(bindSmparepTipoVehiculoApi2Db(itemApi.getTipoVehiculo(), level));
			itemDb.setTipoVehiculoId(itemApi.getTipoVehiculo().getId());
		}
		
		if(itemApi.getServicio() != null){
			itemDb.setServicio(bindSmparepServicioApi2Db(itemApi.getServicio(), level));
			itemDb.setServicioId(itemApi.getServicio().getId());
		}
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo 
	 * ******************************************************************* */	
	 
	public static SmparepServiciosPorTipoVehiculoApi bindSmparepServiciosPorTipoVehiculoDb2Api(SmparepServiciosPorTipoVehiculo itemDb) throws SmException{
		return bindSmparepServiciosPorTipoVehiculoDb2Api(itemDb, 0);
	}	 

	public static SmparepServiciosPorTipoVehiculoApi bindSmparepServiciosPorTipoVehiculoDb2Api(SmparepServiciosPorTipoVehiculo itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmparepServiciosPorTipoVehiculoApi itemApi = new SmparepServiciosPorTipoVehiculoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		if(itemDb.getTipoVehiculo() != null){
			itemApi.setTipoVehiculo(bindSmparepTipoVehiculoDb2Api(itemDb.getTipoVehiculo(), level));
		}
		if(itemDb.getServicio() != null){
			itemApi.setServicio(bindSmparepServicioDb2Api(itemDb.getServicio(), level));
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmparepServiciosPorTipoVehiculoApi bindSmparepServiciosPorTipoVehiculoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmparepServiciosPorTipoVehiculoApi itemApi = new SmparepServiciosPorTipoVehiculoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(map.get("tipoVehiculo") != null){
			itemApi.setTipoVehiculo(new SmparepTipoVehiculoApi());
		itemApi.getTipoVehiculo().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("tipoVehiculo")).get("id")));
		}
		if(map.get("servicio") != null){
			itemApi.setServicio(new SmparepServicioApi());
		itemApi.getServicio().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("servicio")).get("id")));
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}


}
