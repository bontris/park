package com.ospinternational.sm.smpa.api.util.ot;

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
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotOrdenTrabajo;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotEntidad;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTaller;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTipoMantenimientoApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTipoMantenimiento;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTrazabilidadOt;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioIngreso;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioSalida;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotRepuestosOt;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotServiciosOt;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotContratoApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotContrato;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotPresupuesto;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotOrdenTrabajo;

import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotPrioridadOt;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotPrioridadOtApi;

import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoOt;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotEstadoOtApi;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotEntidad;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTaller;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTipoMantenimientoApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTipoMantenimiento;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTrazabilidadOt;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioIngreso;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioSalida;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotRepuestosOt;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotServiciosOt;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotContratoApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotContrato;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotPresupuesto;

import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotCategoriaPresupuesto;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotCategoriaPresupuestoApi;

import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoPresupuesto;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotEstadoPresupuestoApi;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase de utilerias para conversion entre Entidades y Pojo del API
 * @author OSP international
 *
 */
public class OtModelApiUtil {

	private OtModelApiUtil() {
		throw new IllegalStateException("Utility class");
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public static  SmpaotOrdenTrabajo bindSmpaotOrdenTrabajoApi2Db(SmpaotOrdenTrabajoApi itemApi) throws SmException{
		return bindSmpaotOrdenTrabajoApi2Db(itemApi, 0);
	}


	public static  SmpaotOrdenTrabajo bindSmpaotOrdenTrabajoApi2Db(SmpaotOrdenTrabajoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaotOrdenTrabajo itemDb = new SmpaotOrdenTrabajo();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setPlaca(itemApi.getPlaca());
		itemDb.setAlias(itemApi.getAlias());
		itemDb.setMarca(itemApi.getMarca());
		itemDb.setSerie(itemApi.getSerie());
		itemDb.setClaseVehiculo(itemApi.getClaseVehiculo());
		itemDb.setDatosExtraVehiculo(itemApi.getDatosExtraVehiculo());
		if(itemApi.getTipoMantenimiento() != null){
			itemDb.setTipoMantenimiento(bindSmpaotTipoMantenimientoApi2Db(itemApi.getTipoMantenimiento(), level));
			itemDb.setTipoMantenimientoId(itemApi.getTipoMantenimiento().getId());
		}
		
		itemDb.setCreacion(itemApi.getCreacion());
		itemDb.setUsuarioCreacion(itemApi.getUsuarioCreacion());
		if(itemApi.getEntidad() != null){
			itemDb.setEntidad(bindSmpaotEntidadApi2Db(itemApi.getEntidad(), level));
			itemDb.setEntidadId(itemApi.getEntidad().getId());
		}
		
		if(itemApi.getPrioridad() != null)itemDb.setPrioridad(SmpaotPrioridadOt.valueOf(itemApi.getPrioridad().name()));
		if(itemApi.getEstado() != null)itemDb.setEstado(SmpaotEstadoOt.valueOf(itemApi.getEstado().name()));
		itemDb.setDescripcion(itemApi.getDescripcion());
		if(itemApi.getTaller() != null){
			itemDb.setTaller(bindSmpaotTallerApi2Db(itemApi.getTaller(), level));
			itemDb.setTallerId(itemApi.getTaller().getId());
		}
		
		if(itemApi.getContrato() != null){
			itemDb.setContrato(bindSmpaotContratoApi2Db(itemApi.getContrato(), level));
			itemDb.setContratoId(itemApi.getContrato().getId());
		}
		
		itemDb.setFormularioIngresoId(itemApi.getFormularioIngresoId());
		itemDb.setFormularioSalidaId(itemApi.getFormularioSalidaId());
		itemDb.setCierre(itemApi.getCierre());
		itemDb.setNotas(itemApi.getNotas());
		itemDb.setAlarma(itemApi.getAlarma());
		itemDb.setSubtotalRepuestos(itemApi.getSubtotalRepuestos());
		itemDb.setSubtotalServicios(itemApi.getSubtotalServicios());
		itemDb.setTotalCotizado(itemApi.getTotalCotizado());
		itemDb.setTotalCerrado(itemApi.getTotalCerrado());
		itemDb.setFacturaRepuestos(itemApi.getFacturaRepuestos());
		itemDb.setFacturaServicios(itemApi.getFacturaServicios());
		itemDb.setReincidente(itemApi.getReincidente());
		itemDb.setFechaAnsEstado(itemApi.getFechaAnsEstado());
		itemDb.setFechaAnsCancelacion(itemApi.getFechaAnsCancelacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbOrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos OrdenTrabajo 
	 * ******************************************************************* */	
	 
	public static SmpaotOrdenTrabajoApi bindSmpaotOrdenTrabajoDb2Api(SmpaotOrdenTrabajo itemDb) throws SmException{
		return bindSmpaotOrdenTrabajoDb2Api(itemDb, 0);
	}	 

	public static SmpaotOrdenTrabajoApi bindSmpaotOrdenTrabajoDb2Api(SmpaotOrdenTrabajo itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaotOrdenTrabajoApi itemApi = new SmpaotOrdenTrabajoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setPlaca(itemDb.getPlaca());
		itemApi.setAlias(itemDb.getAlias());
		itemApi.setMarca(itemDb.getMarca());
		itemApi.setSerie(itemDb.getSerie());
		itemApi.setModelo(itemDb.getModelo());
		itemApi.setClaseVehiculo(itemDb.getClaseVehiculo());
		itemApi.setDatosExtraVehiculo(itemDb.getDatosExtraVehiculo());
		if(itemDb.getTipoMantenimiento() != null){
			itemApi.setTipoMantenimiento(bindSmpaotTipoMantenimientoDb2Api(itemDb.getTipoMantenimiento(), level));
		}
		itemApi.setCreacion(itemDb.getCreacion());
		itemApi.setUsuarioCreacion(itemDb.getUsuarioCreacion());
		if(itemDb.getEntidad() != null){
			itemApi.setEntidad(bindSmpaotEntidadDb2Api(itemDb.getEntidad(), level));
		}
		if(itemDb.getPrioridad() != null)itemApi.setPrioridad(SmpaotPrioridadOtApi.valueOf(itemDb.getPrioridad().name()));
		if(itemDb.getEstado() != null)itemApi.setEstado(SmpaotEstadoOtApi.valueOf(itemDb.getEstado().name()));
		itemApi.setDescripcion(itemDb.getDescripcion());
		if(itemDb.getTaller() != null){
			itemApi.setTaller(bindSmpaotTallerDb2Api(itemDb.getTaller(), level));
		}
		if(itemDb.getContrato() != null){
			itemApi.setContrato(bindSmpaotContratoDb2Api(itemDb.getContrato(), level));
		}
		itemApi.setFormularioIngresoId(itemDb.getFormularioIngresoId());
		itemApi.setFormularioSalidaId(itemDb.getFormularioSalidaId());
		itemApi.setCierre(itemDb.getCierre());
		itemApi.setNotas(itemDb.getNotas());
		itemApi.setAlarma(itemDb.getAlarma());
		itemApi.setSubtotalRepuestos(itemDb.getSubtotalRepuestos());
		itemApi.setSubtotalServicios(itemDb.getSubtotalServicios());
		itemApi.setTotalCotizado(itemDb.getTotalCotizado());
		itemApi.setTotalCerrado(itemDb.getTotalCerrado());
		itemApi.setFacturaRepuestos(itemDb.getFacturaRepuestos());
		itemApi.setFacturaServicios(itemDb.getFacturaServicios());
		itemApi.setReincidente(itemDb.getReincidente());
		itemApi.setFechaAnsEstado(itemDb.getFechaAnsEstado());
		itemApi.setFechaAnsCancelacion(itemDb.getFechaAnsCancelacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiOrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaotOrdenTrabajoApi bindSmpaotOrdenTrabajoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaotOrdenTrabajoApi itemApi = new SmpaotOrdenTrabajoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitOrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setPlaca( (String) map.get("placa"));
		itemApi.setAlias( (String) map.get("alias"));
		itemApi.setMarca( (String) map.get("marca"));
		itemApi.setSerie( (String) map.get("serie"));
		itemApi.setClaseVehiculo( (String) map.get("claseVehiculo"));
		itemApi.setDatosExtraVehiculo( (String) map.get("datosExtraVehiculo"));
		if(map.get("tipoMantenimiento") != null){
			itemApi.setTipoMantenimiento(new SmpaotTipoMantenimientoApi());
		itemApi.getTipoMantenimiento().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("tipoMantenimiento")).get("id")));
		}
		itemApi.setCreacion( DateTimeUtils.multiParseDateTimeString((String)map.get("creacion")));
		itemApi.setUsuarioCreacion( (String) map.get("usuarioCreacion"));
		if(map.get("entidad") != null){
			itemApi.setEntidad(new SmpaotEntidadApi());
		itemApi.getEntidad().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("entidad")).get("id")));
		}
		if(map.get("prioridad") != null)itemApi.setPrioridad(SmpaotPrioridadOtApi.valueOf( (String)map.get("prioridad")));
		if(map.get("estado") != null)itemApi.setEstado(SmpaotEstadoOtApi.valueOf( (String)map.get("estado")));
		itemApi.setDescripcion( (String) map.get("descripcion"));
		if(map.get("taller") != null){
			itemApi.setTaller(new SmpaotTallerApi());
		itemApi.getTaller().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("taller")).get("id")));
		}
		if(map.get("contrato") != null){
			itemApi.setContrato(new SmpaotContratoApi());
		itemApi.getContrato().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("contrato")).get("id")));
		}
		itemApi.setFormularioIngresoId( ConvertionUtils.objectToLongExceptionNull(map.get("formularioIngresoId")));
		itemApi.setFormularioSalidaId( ConvertionUtils.objectToLongExceptionNull(map.get("formularioSalidaId")));
		itemApi.setCierre( DateTimeUtils.multiParseDateTimeString((String)map.get("cierre")));
		itemApi.setNotas( (String) map.get("notas"));
		itemApi.setAlarma( (Boolean) map.get("alarma"));
		itemApi.setSubtotalRepuestos( (Double) map.get("subtotalRepuestos"));
		itemApi.setSubtotalServicios( (Double) map.get("subtotalServicios"));
		itemApi.setTotalCotizado( (Double) map.get("totalCotizado"));
		itemApi.setTotalCerrado( (Double) map.get("totalCerrado"));
		itemApi.setFacturaRepuestos( (String) map.get("facturaRepuestos"));
		itemApi.setFacturaServicios( (String) map.get("facturaServicios"));
		itemApi.setReincidente( ConvertionUtils.objectToIntegerExceptionNull(map.get("reincidente")));
		itemApi.setFechaAnsEstado( DateTimeUtils.multiParseDateTimeString((String)map.get("fechaAnsEstado")));
		itemApi.setFechaAnsCancelacion( DateTimeUtils.multiParseDateTimeString((String)map.get("fechaAnsCancelacion")));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiOrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaotEntidad bindSmpaotEntidadApi2Db(SmpaotEntidadApi itemApi) throws SmException{
		return bindSmpaotEntidadApi2Db(itemApi, 0);
	}


	public static  SmpaotEntidad bindSmpaotEntidadApi2Db(SmpaotEntidadApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaotEntidad itemDb = new SmpaotEntidad();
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
	 
	public static SmpaotEntidadApi bindSmpaotEntidadDb2Api(SmpaotEntidad itemDb) throws SmException{
		return bindSmpaotEntidadDb2Api(itemDb, 0);
	}	 

	public static SmpaotEntidadApi bindSmpaotEntidadDb2Api(SmpaotEntidad itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaotEntidadApi itemApi = new SmpaotEntidadApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaotEntidadApi bindSmpaotEntidadMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaotEntidadApi itemApi = new SmpaotEntidadApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaotTaller bindSmpaotTallerApi2Db(SmpaotTallerApi itemApi) throws SmException{
		return bindSmpaotTallerApi2Db(itemApi, 0);
	}


	public static  SmpaotTaller bindSmpaotTallerApi2Db(SmpaotTallerApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaotTaller itemDb = new SmpaotTaller();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setNombre(itemApi.getNombre());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Taller 
	 * ******************************************************************* */	
	 
	public static SmpaotTallerApi bindSmpaotTallerDb2Api(SmpaotTaller itemDb) throws SmException{
		return bindSmpaotTallerDb2Api(itemDb, 0);
	}	 

	public static SmpaotTallerApi bindSmpaotTallerDb2Api(SmpaotTaller itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaotTallerApi itemApi = new SmpaotTallerApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaotTallerApi bindSmpaotTallerMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaotTallerApi itemApi = new SmpaotTallerApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaotTipoMantenimiento bindSmpaotTipoMantenimientoApi2Db(SmpaotTipoMantenimientoApi itemApi) throws SmException{
		return bindSmpaotTipoMantenimientoApi2Db(itemApi, 0);
	}


	public static  SmpaotTipoMantenimiento bindSmpaotTipoMantenimientoApi2Db(SmpaotTipoMantenimientoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaotTipoMantenimiento itemDb = new SmpaotTipoMantenimiento();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setNombre(itemApi.getNombre());
		itemDb.setAnsEnProceso(itemApi.getAnsEnProceso());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbTipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos TipoMantenimiento 
	 * ******************************************************************* */	
	 
	public static SmpaotTipoMantenimientoApi bindSmpaotTipoMantenimientoDb2Api(SmpaotTipoMantenimiento itemDb) throws SmException{
		return bindSmpaotTipoMantenimientoDb2Api(itemDb, 0);
	}	 

	public static SmpaotTipoMantenimientoApi bindSmpaotTipoMantenimientoDb2Api(SmpaotTipoMantenimiento itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaotTipoMantenimientoApi itemApi = new SmpaotTipoMantenimientoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setNombre(itemDb.getNombre());
		itemApi.setAnsEnProceso(itemDb.getAnsEnProceso());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiTipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaotTipoMantenimientoApi bindSmpaotTipoMantenimientoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaotTipoMantenimientoApi itemApi = new SmpaotTipoMantenimientoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitTipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setNombre( (String) map.get("nombre"));
		itemApi.setAnsEnProceso( ConvertionUtils.objectToIntegerExceptionNull(map.get("ansEnProceso")));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiTipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaotTrazabilidadOt bindSmpaotTrazabilidadOtApi2Db(SmpaotTrazabilidadOtApi itemApi) throws SmException{
		return bindSmpaotTrazabilidadOtApi2Db(itemApi, 0);
	}


	public static  SmpaotTrazabilidadOt bindSmpaotTrazabilidadOtApi2Db(SmpaotTrazabilidadOtApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaotTrazabilidadOt itemDb = new SmpaotTrazabilidadOt();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setOtId(itemApi.getOtId());
		itemDb.setFecha(itemApi.getFecha());
		itemDb.setFechaFin(itemApi.getFechaFin());
		itemDb.setUsuario(itemApi.getUsuario());
		itemDb.setDescripcion(itemApi.getDescripcion());
		itemDb.setNotas(itemApi.getNotas());
		itemDb.setFechaLimite(itemApi.getFechaLimite());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos TrazabilidadOt 
	 * ******************************************************************* */	
	 
	public static SmpaotTrazabilidadOtApi bindSmpaotTrazabilidadOtDb2Api(SmpaotTrazabilidadOt itemDb) throws SmException{
		return bindSmpaotTrazabilidadOtDb2Api(itemDb, 0);
	}	 

	public static SmpaotTrazabilidadOtApi bindSmpaotTrazabilidadOtDb2Api(SmpaotTrazabilidadOt itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaotTrazabilidadOtApi itemApi = new SmpaotTrazabilidadOtApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setOtId(itemDb.getOtId());
		itemApi.setFecha(itemDb.getFecha());
		itemApi.setFechaFin(itemDb.getFechaFin());
		itemApi.setUsuario(itemDb.getUsuario());
		itemApi.setDescripcion(itemDb.getDescripcion());
		itemApi.setNotas(itemDb.getNotas());
		itemApi.setFechaLimite(itemDb.getFechaLimite());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaotTrazabilidadOtApi bindSmpaotTrazabilidadOtMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaotTrazabilidadOtApi itemApi = new SmpaotTrazabilidadOtApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setOtId( ConvertionUtils.objectToLongExceptionNull(map.get("otId")));
		itemApi.setFecha( DateTimeUtils.multiParseDateTimeString((String)map.get("fecha")));
		itemApi.setFechaFin( DateTimeUtils.multiParseDateTimeString((String)map.get("fechaFin")));
		itemApi.setUsuario( (String) map.get("usuario"));
		itemApi.setDescripcion( (String) map.get("descripcion"));
		itemApi.setNotas( (String) map.get("notas"));
		itemApi.setFechaLimite( DateTimeUtils.multiParseDateTimeString((String)map.get("fechaLimite")));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaotFormularioIngreso bindSmpaotFormularioIngresoApi2Db(SmpaotFormularioIngresoApi itemApi) throws SmException{
		return bindSmpaotFormularioIngresoApi2Db(itemApi, 0);
	}


	public static  SmpaotFormularioIngreso bindSmpaotFormularioIngresoApi2Db(SmpaotFormularioIngresoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaotFormularioIngreso itemDb = new SmpaotFormularioIngreso();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setOtId(itemApi.getOtId());
		itemDb.setFecha(itemApi.getFecha());
		itemDb.setUsuario(itemApi.getUsuario());
		itemDb.setPlaca(itemApi.getPlaca());
		itemDb.setMarca(itemApi.getMarca());
		itemDb.setSerie(itemApi.getSerie());
		itemDb.setClaseVehiculo(itemApi.getClaseVehiculo());
		itemDb.setTipoCombustible(itemApi.getTipoCombustible());
		itemDb.setResponsable(itemApi.getResponsable());
		itemDb.setCelularResponsable(itemApi.getCelularResponsable());
		itemDb.setEmailResponsable(itemApi.getEmailResponsable());
		itemDb.setKilometraje(itemApi.getKilometraje());
		itemDb.setFotoPlaca(itemApi.getFotoPlaca());
		itemDb.setFotoKilometraje(itemApi.getFotoKilometraje());
		itemDb.setNotas(itemApi.getNotas());
		itemDb.setFirma(itemApi.getFirma());
		itemDb.setTieneHerramientas(itemApi.getTieneHerramientas());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos FormularioIngreso 
	 * ******************************************************************* */	
	 
	public static SmpaotFormularioIngresoApi bindSmpaotFormularioIngresoDb2Api(SmpaotFormularioIngreso itemDb) throws SmException{
		return bindSmpaotFormularioIngresoDb2Api(itemDb, 0);
	}	 

	public static SmpaotFormularioIngresoApi bindSmpaotFormularioIngresoDb2Api(SmpaotFormularioIngreso itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaotFormularioIngresoApi itemApi = new SmpaotFormularioIngresoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setOtId(itemDb.getOtId());
		itemApi.setFecha(itemDb.getFecha());
		itemApi.setUsuario(itemDb.getUsuario());
		itemApi.setPlaca(itemDb.getPlaca());
		itemApi.setMarca(itemDb.getMarca());
		itemApi.setSerie(itemDb.getSerie());
		itemApi.setClaseVehiculo(itemDb.getClaseVehiculo());
		itemApi.setTipoCombustible(itemDb.getTipoCombustible());
		itemApi.setResponsable(itemDb.getResponsable());
		itemApi.setCelularResponsable(itemDb.getCelularResponsable());
		itemApi.setEmailResponsable(itemDb.getEmailResponsable());
		itemApi.setKilometraje(itemDb.getKilometraje());
		itemApi.setFotoPlaca(itemDb.getFotoPlaca());
		itemApi.setFotoKilometraje(itemDb.getFotoKilometraje());
		itemApi.setNotas(itemDb.getNotas());
		itemApi.setFirma(itemDb.getFirma());
		itemApi.setTieneHerramientas(itemDb.getTieneHerramientas());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaotFormularioIngresoApi bindSmpaotFormularioIngresoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaotFormularioIngresoApi itemApi = new SmpaotFormularioIngresoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setOtId( ConvertionUtils.objectToLongExceptionNull(map.get("otId")));
		itemApi.setFecha( DateTimeUtils.multiParseDateTimeString((String)map.get("fecha")));
		itemApi.setUsuario( (String) map.get("usuario"));
		itemApi.setPlaca( (String) map.get("placa"));
		itemApi.setMarca( (String) map.get("marca"));
		itemApi.setSerie( (String) map.get("serie"));
		itemApi.setClaseVehiculo( (String) map.get("claseVehiculo"));
		itemApi.setTipoCombustible( (String) map.get("tipoCombustible"));
		itemApi.setResponsable( (String) map.get("responsable"));
		itemApi.setCelularResponsable( (String) map.get("celularResponsable"));
		itemApi.setEmailResponsable( (String) map.get("emailResponsable"));
		itemApi.setKilometraje( ConvertionUtils.objectToIntegerExceptionNull(map.get("kilometraje")));
		itemApi.setFotoPlaca( (String) map.get("fotoPlaca"));
		itemApi.setFotoKilometraje( (String) map.get("fotoKilometraje"));
		itemApi.setNotas( (String) map.get("notas"));
		itemApi.setFirma( (String) map.get("firma"));
		itemApi.setTieneHerramientas( (Boolean) map.get("tieneHerramientas"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaotFormularioSalida bindSmpaotFormularioSalidaApi2Db(SmpaotFormularioSalidaApi itemApi) throws SmException{
		return bindSmpaotFormularioSalidaApi2Db(itemApi, 0);
	}


	public static  SmpaotFormularioSalida bindSmpaotFormularioSalidaApi2Db(SmpaotFormularioSalidaApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaotFormularioSalida itemDb = new SmpaotFormularioSalida();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setOtId(itemApi.getOtId());
		itemDb.setFecha(itemApi.getFecha());
		itemDb.setUsuario(itemApi.getUsuario());
		if(itemApi.getFormularioIngreso() != null){
			itemDb.setFormularioIngreso(bindSmpaotFormularioIngresoApi2Db(itemApi.getFormularioIngreso(), level));
			itemDb.setFormularioIngresoId(itemApi.getFormularioIngreso().getId());
		}
		
		itemDb.setNotas(itemApi.getNotas());
		itemDb.setFirma(itemApi.getFirma());
		itemDb.setRecibeASatisfaccion(itemApi.getRecibeASatisfaccion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos FormularioSalida 
	 * ******************************************************************* */	
	 
	public static SmpaotFormularioSalidaApi bindSmpaotFormularioSalidaDb2Api(SmpaotFormularioSalida itemDb) throws SmException{
		return bindSmpaotFormularioSalidaDb2Api(itemDb, 0);
	}	 

	public static SmpaotFormularioSalidaApi bindSmpaotFormularioSalidaDb2Api(SmpaotFormularioSalida itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaotFormularioSalidaApi itemApi = new SmpaotFormularioSalidaApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setOtId(itemDb.getOtId());
		itemApi.setFecha(itemDb.getFecha());
		itemApi.setUsuario(itemDb.getUsuario());
		if(itemDb.getFormularioIngreso() != null){
			itemApi.setFormularioIngreso(bindSmpaotFormularioIngresoDb2Api(itemDb.getFormularioIngreso(), level));
		}
		itemApi.setNotas(itemDb.getNotas());
		itemApi.setFirma(itemDb.getFirma());
		itemApi.setRecibeASatisfaccion(itemDb.getRecibeASatisfaccion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaotFormularioSalidaApi bindSmpaotFormularioSalidaMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaotFormularioSalidaApi itemApi = new SmpaotFormularioSalidaApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setOtId( ConvertionUtils.objectToLongExceptionNull(map.get("otId")));
		itemApi.setFecha( DateTimeUtils.multiParseDateTimeString((String)map.get("fecha")));
		itemApi.setUsuario( (String) map.get("usuario"));
		if(map.get("formularioIngreso") != null){
			itemApi.setFormularioIngreso(new SmpaotFormularioIngresoApi());
		itemApi.getFormularioIngreso().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("formularioIngreso")).get("id")));
		}
		itemApi.setNotas( (String) map.get("notas"));
		itemApi.setFirma( (String) map.get("firma"));
		itemApi.setRecibeASatisfaccion( (Boolean) map.get("recibeASatisfaccion"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaotRepuestosOt bindSmpaotRepuestosOtApi2Db(SmpaotRepuestosOtApi itemApi) throws SmException{
		return bindSmpaotRepuestosOtApi2Db(itemApi, 0);
	}


	public static  SmpaotRepuestosOt bindSmpaotRepuestosOtApi2Db(SmpaotRepuestosOtApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaotRepuestosOt itemDb = new SmpaotRepuestosOt();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setOtId(itemApi.getOtId());
		itemDb.setFecha(itemApi.getFecha());
		itemDb.setUsuario(itemApi.getUsuario());
		itemDb.setCodigoRepuesto(itemApi.getCodigoRepuesto());
		itemDb.setNombreRepuesto(itemApi.getNombreRepuesto());
		itemDb.setUnidades(itemApi.getUnidades());
		itemDb.setValorSinIva(itemApi.getValorSinIva());
		itemDb.setValorIva(itemApi.getValorIva());
		itemDb.setFechaFinGarantia(itemApi.getFechaFinGarantia());
		itemDb.setNotas(itemApi.getNotas());
		itemDb.setAdicional(itemApi.getAdicional());
		itemDb.setAprobado(itemApi.getAprobado());
		itemDb.setEvidencia(itemApi.getEvidencia());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos RepuestosOt 
	 * ******************************************************************* */	
	 
	public static SmpaotRepuestosOtApi bindSmpaotRepuestosOtDb2Api(SmpaotRepuestosOt itemDb) throws SmException{
		return bindSmpaotRepuestosOtDb2Api(itemDb, 0);
	}	 

	public static SmpaotRepuestosOtApi bindSmpaotRepuestosOtDb2Api(SmpaotRepuestosOt itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaotRepuestosOtApi itemApi = new SmpaotRepuestosOtApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setOtId(itemDb.getOtId());
		itemApi.setFecha(itemDb.getFecha());
		itemApi.setUsuario(itemDb.getUsuario());
		itemApi.setCodigoRepuesto(itemDb.getCodigoRepuesto());
		itemApi.setNombreRepuesto(itemDb.getNombreRepuesto());
		itemApi.setUnidades(itemDb.getUnidades());
		itemApi.setValorSinIva(itemDb.getValorSinIva());
		itemApi.setValorIva(itemDb.getValorIva());
		itemApi.setFechaFinGarantia(itemDb.getFechaFinGarantia());
		itemApi.setNotas(itemDb.getNotas());
		itemApi.setAdicional(itemDb.getAdicional());
		itemApi.setAprobado(itemDb.getAprobado());
		itemApi.setEvidencia(itemDb.getEvidencia());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaotRepuestosOtApi bindSmpaotRepuestosOtMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaotRepuestosOtApi itemApi = new SmpaotRepuestosOtApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setOtId( ConvertionUtils.objectToLongExceptionNull(map.get("otId")));
		itemApi.setFecha( DateTimeUtils.multiParseDateTimeString((String)map.get("fecha")));
		itemApi.setUsuario( (String) map.get("usuario"));
		itemApi.setCodigoRepuesto( (String) map.get("codigoRepuesto"));
		itemApi.setNombreRepuesto( (String) map.get("nombreRepuesto"));
		itemApi.setUnidades( ConvertionUtils.objectToIntegerExceptionNull(map.get("unidades")));
		itemApi.setValorSinIva( (Double) map.get("valorSinIva"));
		itemApi.setValorIva( (Double) map.get("valorIva"));
		itemApi.setFechaFinGarantia( DateUtils.multiParseDateString((String)map.get("fechaFinGarantia")));
		itemApi.setNotas( (String) map.get("notas"));
		itemApi.setAdicional( (Boolean) map.get("adicional"));
		itemApi.setAprobado( (Boolean) map.get("aprobado"));
		itemApi.setEvidencia( (String) map.get("evidencia"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaotServiciosOt bindSmpaotServiciosOtApi2Db(SmpaotServiciosOtApi itemApi) throws SmException{
		return bindSmpaotServiciosOtApi2Db(itemApi, 0);
	}


	public static  SmpaotServiciosOt bindSmpaotServiciosOtApi2Db(SmpaotServiciosOtApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaotServiciosOt itemDb = new SmpaotServiciosOt();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setOtId(itemApi.getOtId());
		itemDb.setFecha(itemApi.getFecha());
		itemDb.setUsuario(itemApi.getUsuario());
		itemDb.setCodigoServicio(itemApi.getCodigoServicio());
		itemDb.setNombreServicio(itemApi.getNombreServicio());
		itemDb.setValorSinIva(itemApi.getValorSinIva());
		itemDb.setValorIva(itemApi.getValorIva());
		itemDb.setNotas(itemApi.getNotas());
		itemDb.setAdicional(itemApi.getAdicional());
		itemDb.setAprobado(itemApi.getAprobado());
		itemDb.setUnidades(itemApi.getUnidades());
		itemDb.setEvidencia(itemApi.getEvidencia());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos ServiciosOt 
	 * ******************************************************************* */	
	 
	public static SmpaotServiciosOtApi bindSmpaotServiciosOtDb2Api(SmpaotServiciosOt itemDb) throws SmException{
		return bindSmpaotServiciosOtDb2Api(itemDb, 0);
	}	 

	public static SmpaotServiciosOtApi bindSmpaotServiciosOtDb2Api(SmpaotServiciosOt itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaotServiciosOtApi itemApi = new SmpaotServiciosOtApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setOtId(itemDb.getOtId());
		itemApi.setFecha(itemDb.getFecha());
		itemApi.setUsuario(itemDb.getUsuario());
		itemApi.setCodigoServicio(itemDb.getCodigoServicio());
		itemApi.setNombreServicio(itemDb.getNombreServicio());
		itemApi.setValorSinIva(itemDb.getValorSinIva());
		itemApi.setValorIva(itemDb.getValorIva());
		itemApi.setNotas(itemDb.getNotas());
		itemApi.setAdicional(itemDb.getAdicional());
		itemApi.setAprobado(itemDb.getAprobado());
		itemApi.setUnidades(itemDb.getUnidades());
		itemApi.setEvidencia(itemDb.getEvidencia());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaotServiciosOtApi bindSmpaotServiciosOtMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaotServiciosOtApi itemApi = new SmpaotServiciosOtApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setOtId( ConvertionUtils.objectToLongExceptionNull(map.get("otId")));
		itemApi.setFecha( DateTimeUtils.multiParseDateTimeString((String)map.get("fecha")));
		itemApi.setUsuario( (String) map.get("usuario"));
		itemApi.setCodigoServicio( (String) map.get("codigoServicio"));
		itemApi.setNombreServicio( (String) map.get("nombreServicio"));
		itemApi.setValorSinIva( (Double) map.get("valorSinIva"));
		itemApi.setValorIva( (Double) map.get("valorIva"));
		itemApi.setNotas( (String) map.get("notas"));
		itemApi.setAdicional( (Boolean) map.get("adicional"));
		itemApi.setAprobado( (Boolean) map.get("aprobado"));
		itemApi.setUnidades( ConvertionUtils.objectToIntegerExceptionNull(map.get("unidades")));
		itemApi.setEvidencia( (String) map.get("evidencia"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaotContrato bindSmpaotContratoApi2Db(SmpaotContratoApi itemApi) throws SmException{
		return bindSmpaotContratoApi2Db(itemApi, 0);
	}


	public static  SmpaotContrato bindSmpaotContratoApi2Db(SmpaotContratoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaotContrato itemDb = new SmpaotContrato();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		itemDb.setCodigo(itemApi.getCodigo());
		itemDb.setDescripcion(itemApi.getDescripcion());
		itemDb.setFechaInicio(itemApi.getFechaInicio());
		itemDb.setFechaFin(itemApi.getFechaFin());
		itemDb.setActivo(itemApi.getActivo());
		itemDb.setCorreosNotificacion(itemApi.getCorreosNotificacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbContrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Contrato 
	 * ******************************************************************* */	
	 
	public static SmpaotContratoApi bindSmpaotContratoDb2Api(SmpaotContrato itemDb) throws SmException{
		return bindSmpaotContratoDb2Api(itemDb, 0);
	}	 

	public static SmpaotContratoApi bindSmpaotContratoDb2Api(SmpaotContrato itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaotContratoApi itemApi = new SmpaotContratoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		itemApi.setCodigo(itemDb.getCodigo());
		itemApi.setDescripcion(itemDb.getDescripcion());
		itemApi.setFechaInicio(itemDb.getFechaInicio());
		itemApi.setFechaFin(itemDb.getFechaFin());
		itemApi.setActivo(itemDb.getActivo());
		itemApi.setCorreosNotificacion(itemDb.getCorreosNotificacion());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiContrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaotContratoApi bindSmpaotContratoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaotContratoApi itemApi = new SmpaotContratoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitContrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		itemApi.setCodigo( (String) map.get("codigo"));
		itemApi.setDescripcion( (String) map.get("descripcion"));
		itemApi.setFechaInicio( DateUtils.multiParseDateString((String)map.get("fechaInicio")));
		itemApi.setFechaFin( DateUtils.multiParseDateString((String)map.get("fechaFin")));
		itemApi.setActivo( (Boolean) map.get("activo"));
		itemApi.setCorreosNotificacion( (String) map.get("correosNotificacion"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiContrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}
	public static  SmpaotPresupuesto bindSmpaotPresupuestoApi2Db(SmpaotPresupuestoApi itemApi) throws SmException{
		return bindSmpaotPresupuestoApi2Db(itemApi, 0);
	}


	public static  SmpaotPresupuesto bindSmpaotPresupuestoApi2Db(SmpaotPresupuestoApi itemApi, int level) throws SmException{
		if(itemApi==null)return null;
		SmpaotPresupuesto itemDb = new SmpaotPresupuesto();
		itemDb.setId(itemApi.getId());
		if(level++ > 2) return itemDb;
		
		if(itemApi.getContrato() != null){
			itemDb.setContrato(bindSmpaotContratoApi2Db(itemApi.getContrato(), level));
			itemDb.setContratoId(itemApi.getContrato().getId());
		}
		
		if(itemApi.getCategoria() != null)itemDb.setCategoria(SmpaotCategoriaPresupuesto.valueOf(itemApi.getCategoria().name()));
		if(itemApi.getEntidad() != null){
			itemDb.setEntidad(bindSmpaotEntidadApi2Db(itemApi.getEntidad(), level));
			itemDb.setEntidadId(itemApi.getEntidad().getId());
		}
		
		if(itemApi.getTaller() != null){
			itemDb.setTaller(bindSmpaotTallerApi2Db(itemApi.getTaller(), level));
			itemDb.setTallerId(itemApi.getTaller().getId());
		}
		
		itemDb.setValorPresupuesto(itemApi.getValorPresupuesto());
		if(itemApi.getEstado() != null)itemDb.setEstado(SmpaotEstadoPresupuesto.valueOf(itemApi.getEstado().name()));
		itemDb.setNotas(itemApi.getNotas());
		itemDb.setUltimaActualizacion(itemApi.getUltimaActualizacion());
		itemDb.setValorCerrado(itemApi.getValorCerrado());
		itemDb.setValorReservado(itemApi.getValorReservado());
		itemDb.setMensajesSistema(itemApi.getMensajesSistema());
		itemDb.setAlarmaGenerada(itemApi.getAlarmaGenerada());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:api2dbPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemDb;
	}
	/* **********************************************************************
	 * Metodos Presupuesto 
	 * ******************************************************************* */	
	 
	public static SmpaotPresupuestoApi bindSmpaotPresupuestoDb2Api(SmpaotPresupuesto itemDb) throws SmException{
		return bindSmpaotPresupuestoDb2Api(itemDb, 0);
	}	 

	public static SmpaotPresupuestoApi bindSmpaotPresupuestoDb2Api(SmpaotPresupuesto itemDb, int level) throws SmException{
		if(itemDb==null)return null;
		SmpaotPresupuestoApi itemApi = new SmpaotPresupuestoApi();
		itemApi.setId(itemDb.getId());
		if(level++ > 2) return itemApi;
		if(itemDb.getContrato() != null){
			itemApi.setContrato(bindSmpaotContratoDb2Api(itemDb.getContrato(), level));
		}
		if(itemDb.getCategoria() != null)itemApi.setCategoria(SmpaotCategoriaPresupuestoApi.valueOf(itemDb.getCategoria().name()));
		if(itemDb.getEntidad() != null){
			itemApi.setEntidad(bindSmpaotEntidadDb2Api(itemDb.getEntidad(), level));
		}
		if(itemDb.getTaller() != null){
			itemApi.setTaller(bindSmpaotTallerDb2Api(itemDb.getTaller(), level));
		}
		itemApi.setValorPresupuesto(itemDb.getValorPresupuesto());
		if(itemDb.getEstado() != null)itemApi.setEstado(SmpaotEstadoPresupuestoApi.valueOf(itemDb.getEstado().name()));
		itemApi.setNotas(itemDb.getNotas());
		itemApi.setUltimaActualizacion(itemDb.getUltimaActualizacion());
		itemApi.setValorCerrado(itemDb.getValorCerrado());
		itemApi.setValorReservado(itemDb.getValorReservado());
		itemApi.setMensajesSistema(itemDb.getMensajesSistema());
		itemApi.setAlarmaGenerada(itemDb.getAlarmaGenerada());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:db2apiPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}

	public static SmpaotPresupuestoApi bindSmpaotPresupuestoMap2Api(Map<String, Object> map) throws Exception{
		if(map == null) return null;
		SmpaotPresupuestoApi itemApi = new SmpaotPresupuestoApi();
		itemApi.setId(ConvertionUtils.objectToLongExceptionNull( map.get("id")));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiInitPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(map.get("contrato") != null){
			itemApi.setContrato(new SmpaotContratoApi());
		itemApi.getContrato().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("contrato")).get("id")));
		}
		if(map.get("categoria") != null)itemApi.setCategoria(SmpaotCategoriaPresupuestoApi.valueOf( (String)map.get("categoria")));
		if(map.get("entidad") != null){
			itemApi.setEntidad(new SmpaotEntidadApi());
		itemApi.getEntidad().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("entidad")).get("id")));
		}
		if(map.get("taller") != null){
			itemApi.setTaller(new SmpaotTallerApi());
		itemApi.getTaller().setId(ConvertionUtils.objectToLongExceptionNull( ((Map<String, Object>)map.get("taller")).get("id")));
		}
		itemApi.setValorPresupuesto( (Double) map.get("valorPresupuesto"));
		if(map.get("estado") != null)itemApi.setEstado(SmpaotEstadoPresupuestoApi.valueOf( (String)map.get("estado")));
		itemApi.setNotas( (String) map.get("notas"));
		itemApi.setUltimaActualizacion( DateTimeUtils.multiParseDateTimeString((String)map.get("ultimaActualizacion")));
		itemApi.setValorCerrado( (Double) map.get("valorCerrado"));
		itemApi.setValorReservado( (Double) map.get("valorReservado"));
		itemApi.setMensajesSistema( (String) map.get("mensajesSistema"));
		itemApi.setAlarmaGenerada( (Boolean) map.get("alarmaGenerada"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:map2apiPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return itemApi;
	}


}
