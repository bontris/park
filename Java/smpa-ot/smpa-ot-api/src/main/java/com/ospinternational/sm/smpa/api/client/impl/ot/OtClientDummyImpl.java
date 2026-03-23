package com.ospinternational.sm.smpa.api.client.impl.ot;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

import org.springframework.util.MultiValueMap;

import com.ospinternational.sm.api.client.SmBaseApiClientDummyImpl;
import com.ospinternational.sm.api.exception.SmApiException;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.smpa.api.client.ot.OtClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotTallerCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearOtParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.EditarOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarOtParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearIngresoParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarRepuestoParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarServicioParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearSalidaParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.GetTrazabilidadOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetRepuestosOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetServiciosOtParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.response.ComboItemListResponse;
import com.ospinternational.sm.api.data.ComboItem;
import com.ospinternational.sm.smpa.api.parameter.ot.GetDataTableroControlParameter;
import com.ospinternational.sm.api.data.SmDashboardData;
import com.ospinternational.sm.api.response.SmDashboardDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CargaMasivaFacturasParameter;
import com.ospinternational.sm.api.response.StringResponse;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

public class OtClientDummyImpl extends SmBaseApiClientDummyImpl  implements OtClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos OrdenTrabajo
	 * ******************************************************************* */

	private List<SmpaotOrdenTrabajoApi> ordenTrabajoApiList = new ArrayList<SmpaotOrdenTrabajoApi>();

	@Override
	public SmpaotOrdenTrabajoApi findOrdenTrabajo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findOrdenTrabajo:"+parameter);
		
		return ordenTrabajoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesOrdenTrabajo:"+parameter);
		
		List<SmpaotOrdenTrabajoApi> list = ordenTrabajoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesOrdenTrabajo: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countOrdenTrabajo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countOrdenTrabajo:"+parameter);
		List<SmpaotOrdenTrabajoApi> list = ordenTrabajoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countOrdenTrabajo: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */

	private List<SmpaotEntidadApi> entidadApiList = new ArrayList<SmpaotEntidadApi>();

	@Override
	public SmpaotEntidadApi findEntidad(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntidad:"+parameter);
		
		return entidadApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesEntidad:"+parameter);
		
		List<SmpaotEntidadApi> list = entidadApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesEntidad: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countEntidad(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countEntidad:"+parameter);
		List<SmpaotEntidadApi> list = entidadApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countEntidad: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveEntidad(DataParameter<SmpaotEntidadApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveEntidad:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (entidadApiList.size()+1));
			entidadApiList.add(parameter.getData());
		}else{
			entidadApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteEntidad(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteEntidad:"+parameter);
		
		entidadApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createEntidad(SmpaotEntidadCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createEntidad:"+parameter);
		return null;
	}
	

	@Override
	public List<SmpaotEntidadApi> findAllEntidad(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllEntidad:"+parameter);
		return entidadApiList;
	}

	
	/* **********************************************************************
	 * Metodos Taller
	 * ******************************************************************* */

	private List<SmpaotTallerApi> tallerApiList = new ArrayList<SmpaotTallerApi>();

	@Override
	public SmpaotTallerApi findTaller(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findTaller:"+parameter);
		
		return tallerApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotTallerApi> findEntriesTaller(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesTaller:"+parameter);
		
		List<SmpaotTallerApi> list = tallerApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTaller: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countTaller(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countTaller:"+parameter);
		List<SmpaotTallerApi> list = tallerApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTaller: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveTaller(DataParameter<SmpaotTallerApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveTaller:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (tallerApiList.size()+1));
			tallerApiList.add(parameter.getData());
		}else{
			tallerApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteTaller(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteTaller:"+parameter);
		
		tallerApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createTaller(SmpaotTallerCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createTaller:"+parameter);
		return null;
	}
	

	@Override
	public List<SmpaotTallerApi> findAllTaller(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllTaller:"+parameter);
		return tallerApiList;
	}

	
	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */

	private List<SmpaotTrazabilidadOtApi> trazabilidadOtApiList = new ArrayList<SmpaotTrazabilidadOtApi>();

	@Override
	public SmpaotTrazabilidadOtApi findTrazabilidadOt(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findTrazabilidadOt:"+parameter);
		
		return trazabilidadOtApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesTrazabilidadOt:"+parameter);
		
		List<SmpaotTrazabilidadOtApi> list = trazabilidadOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTrazabilidadOt: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countTrazabilidadOt(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countTrazabilidadOt:"+parameter);
		List<SmpaotTrazabilidadOtApi> list = trazabilidadOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTrazabilidadOt: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos FormularioIngreso
	 * ******************************************************************* */

	private List<SmpaotFormularioIngresoApi> formularioIngresoApiList = new ArrayList<SmpaotFormularioIngresoApi>();

	@Override
	public SmpaotFormularioIngresoApi findFormularioIngreso(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findFormularioIngreso:"+parameter);
		
		return formularioIngresoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesFormularioIngreso:"+parameter);
		
		List<SmpaotFormularioIngresoApi> list = formularioIngresoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesFormularioIngreso: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countFormularioIngreso(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countFormularioIngreso:"+parameter);
		List<SmpaotFormularioIngresoApi> list = formularioIngresoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countFormularioIngreso: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveFormularioIngreso(DataParameter<SmpaotFormularioIngresoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveFormularioIngreso:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (formularioIngresoApiList.size()+1));
			formularioIngresoApiList.add(parameter.getData());
		}else{
			formularioIngresoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	
	
	/* **********************************************************************
	 * Metodos FormularioSalida
	 * ******************************************************************* */

	private List<SmpaotFormularioSalidaApi> formularioSalidaApiList = new ArrayList<SmpaotFormularioSalidaApi>();

	@Override
	public SmpaotFormularioSalidaApi findFormularioSalida(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findFormularioSalida:"+parameter);
		
		return formularioSalidaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesFormularioSalida:"+parameter);
		
		List<SmpaotFormularioSalidaApi> list = formularioSalidaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesFormularioSalida: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countFormularioSalida(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countFormularioSalida:"+parameter);
		List<SmpaotFormularioSalidaApi> list = formularioSalidaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countFormularioSalida: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveFormularioSalida(DataParameter<SmpaotFormularioSalidaApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveFormularioSalida:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (formularioSalidaApiList.size()+1));
			formularioSalidaApiList.add(parameter.getData());
		}else{
			formularioSalidaApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	
	
	/* **********************************************************************
	 * Metodos RepuestosOt
	 * ******************************************************************* */

	private List<SmpaotRepuestosOtApi> repuestosOtApiList = new ArrayList<SmpaotRepuestosOtApi>();

	@Override
	public SmpaotRepuestosOtApi findRepuestosOt(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findRepuestosOt:"+parameter);
		
		return repuestosOtApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotRepuestosOtApi> findEntriesRepuestosOt(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesRepuestosOt:"+parameter);
		
		List<SmpaotRepuestosOtApi> list = repuestosOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRepuestosOt: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countRepuestosOt(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countRepuestosOt:"+parameter);
		List<SmpaotRepuestosOtApi> list = repuestosOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuestosOt: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveRepuestosOt(DataParameter<SmpaotRepuestosOtApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveRepuestosOt:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (repuestosOtApiList.size()+1));
			repuestosOtApiList.add(parameter.getData());
		}else{
			repuestosOtApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteRepuestosOt(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteRepuestosOt:"+parameter);
		
		repuestosOtApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos ServiciosOt
	 * ******************************************************************* */

	private List<SmpaotServiciosOtApi> serviciosOtApiList = new ArrayList<SmpaotServiciosOtApi>();

	@Override
	public SmpaotServiciosOtApi findServiciosOt(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findServiciosOt:"+parameter);
		
		return serviciosOtApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotServiciosOtApi> findEntriesServiciosOt(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesServiciosOt:"+parameter);
		
		List<SmpaotServiciosOtApi> list = serviciosOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesServiciosOt: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countServiciosOt(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countServiciosOt:"+parameter);
		List<SmpaotServiciosOtApi> list = serviciosOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServiciosOt: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveServiciosOt(DataParameter<SmpaotServiciosOtApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveServiciosOt:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (serviciosOtApiList.size()+1));
			serviciosOtApiList.add(parameter.getData());
		}else{
			serviciosOtApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteServiciosOt(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteServiciosOt:"+parameter);
		
		serviciosOtApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */

	private List<SmpaotPresupuestoApi> presupuestoApiList = new ArrayList<SmpaotPresupuestoApi>();

	@Override
	public SmpaotPresupuestoApi findPresupuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findPresupuesto:"+parameter);
		
		return presupuestoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotPresupuestoApi> findEntriesPresupuesto(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesPresupuesto:"+parameter);
		
		List<SmpaotPresupuestoApi> list = presupuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesPresupuesto: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countPresupuesto(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countPresupuesto:"+parameter);
		List<SmpaotPresupuestoApi> list = presupuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countPresupuesto: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long savePresupuesto(DataParameter<SmpaotPresupuestoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("savePresupuesto:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (presupuestoApiList.size()+1));
			presupuestoApiList.add(parameter.getData());
		}else{
			presupuestoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deletePresupuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deletePresupuesto:"+parameter);
		
		presupuestoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public CreateItemData crearOT(CrearOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("crearOT:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_crearOT: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void editarOt(EditarOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("editarOt:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_editarOt: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public CreateItemData actualizarOT(ActualizarOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("actualizarOT:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_actualizarOT: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public CreateItemData crearIngreso(CrearIngresoParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("crearIngreso:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_crearIngreso: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public CreateItemData agregarRepuesto(AgregarRepuestoParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("agregarRepuesto:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_agregarRepuesto: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public CreateItemData agregarServicio(AgregarServicioParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("agregarServicio:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_agregarServicio: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public CreateItemData crearSalida(CrearSalidaParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("crearSalida:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_crearSalida: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpaotTrazabilidadOtApi> getTrazabilidadOt(GetTrazabilidadOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getTrazabilidadOt:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getTrazabilidadOt: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpaotRepuestosOtApi> getRepuestosOT(GetRepuestosOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getRepuestosOT:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getRepuestosOT: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpaotServiciosOtApi> getServiciosOT(GetServiciosOtParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getServiciosOT:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getServiciosOT: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<ComboItem> getNuevosEstadoValidos(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getNuevosEstadoValidos:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getNuevosEstadoValidos: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmDashboardData getDataTableroControl(GetDataTableroControlParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getDataTableroControl:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getDataTableroControl: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public String cargaMasivaFacturas(CargaMasivaFacturasParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("cargaMasivaFacturas:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_cargaMasivaFacturas: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
