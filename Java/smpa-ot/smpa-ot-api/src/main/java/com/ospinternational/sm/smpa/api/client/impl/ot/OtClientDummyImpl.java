package com.ospinternational.sm.smpa.api.client.impl.ot;

import java.util.List;
import java.util.ArrayList;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotTallerCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotEntidadCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetTrazabilidadOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetServiciosOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetRepuestosOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetDataTableroControlParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.EditarOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearSalidaParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearIngresoParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ConsultarContratosParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CargaMasivaFacturasParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarServicioParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarRepuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarPresupuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarDatosVehiculoParameter;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTipoMantenimientoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotContratoApi;
import com.ospinternational.sm.smpa.api.client.ot.OtClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.data.SmDashboardData;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.data.ComboItem;
import com.ospinternational.sm.api.client.SmBaseApiClientDummyImpl;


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
	public SmpaotOrdenTrabajoApi findOrdenTrabajo(LongParameter parameter) throws SmException {
		logger.info(String.format("findOrdenTrabajo: %s", parameter));
		
		return ordenTrabajoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesOrdenTrabajo: %s", parameter));
		
		List<SmpaotOrdenTrabajoApi> list = ordenTrabajoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesOrdenTrabajo: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countOrdenTrabajo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countOrdenTrabajo: %s", parameter));
		List<SmpaotOrdenTrabajoApi> list = ordenTrabajoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countOrdenTrabajo: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public ValidationField validateFieldOrdenTrabajo(ValidateFieldParameter parameter) throws SmException {
		logger.info(String.format("validateFieldOrdenTrabajo: %s", parameter));
	
		return new ValidationField(true);
	}	
	
	
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */

	private List<SmpaotEntidadApi> entidadApiList = new ArrayList<SmpaotEntidadApi>();

	@Override
	public SmpaotEntidadApi findEntidad(LongParameter parameter) throws SmException {
		logger.info(String.format("findEntidad: %s", parameter));
		
		return entidadApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesEntidad: %s", parameter));
		
		List<SmpaotEntidadApi> list = entidadApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesEntidad: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countEntidad(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countEntidad: %s", parameter));
		List<SmpaotEntidadApi> list = entidadApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countEntidad: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveEntidad(DataParameter<SmpaotEntidadApi> parameter) throws SmException {
		logger.info(String.format("saveEntidad: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (entidadApiList.size()+1));
			entidadApiList.add(parameter.getData());
		}else{
			entidadApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteEntidad(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteEntidad: %s", parameter));
		
		entidadApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createEntidad(SmpaotEntidadCreateParameter parameter) throws SmException {
		logger.info(String.format("createEntidad: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Entidad: ***

		return null;
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpaotEntidadApi> findAllEntidad(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllEntidad: %s", parameter));
		return entidadApiList;
	}

	
	/* **********************************************************************
	 * Metodos Taller
	 * ******************************************************************* */

	private List<SmpaotTallerApi> tallerApiList = new ArrayList<SmpaotTallerApi>();

	@Override
	public SmpaotTallerApi findTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("findTaller: %s", parameter));
		
		return tallerApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotTallerApi> findEntriesTaller(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesTaller: %s", parameter));
		
		List<SmpaotTallerApi> list = tallerApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTaller: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countTaller(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTaller: %s", parameter));
		List<SmpaotTallerApi> list = tallerApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTaller: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveTaller(DataParameter<SmpaotTallerApi> parameter) throws SmException {
		logger.info(String.format("saveTaller: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (tallerApiList.size()+1));
			tallerApiList.add(parameter.getData());
		}else{
			tallerApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteTaller: %s", parameter));
		
		tallerApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createTaller(SmpaotTallerCreateParameter parameter) throws SmException {
		logger.info(String.format("createTaller: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Taller: ***

		return null;
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpaotTallerApi> findAllTaller(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllTaller: %s", parameter));
		return tallerApiList;
	}

	
	/* **********************************************************************
	 * Metodos TipoMantenimiento
	 * ******************************************************************* */

	private List<SmpaotTipoMantenimientoApi> tipoMantenimientoApiList = new ArrayList<SmpaotTipoMantenimientoApi>();

	@Override
	public SmpaotTipoMantenimientoApi findTipoMantenimiento(LongParameter parameter) throws SmException {
		logger.info(String.format("findTipoMantenimiento: %s", parameter));
		
		return tipoMantenimientoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotTipoMantenimientoApi> findEntriesTipoMantenimiento(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesTipoMantenimiento: %s", parameter));
		
		List<SmpaotTipoMantenimientoApi> list = tipoMantenimientoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTipoMantenimiento: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countTipoMantenimiento(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTipoMantenimiento: %s", parameter));
		List<SmpaotTipoMantenimientoApi> list = tipoMantenimientoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTipoMantenimiento: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveTipoMantenimiento(DataParameter<SmpaotTipoMantenimientoApi> parameter) throws SmException {
		logger.info(String.format("saveTipoMantenimiento: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (tipoMantenimientoApiList.size()+1));
			tipoMantenimientoApiList.add(parameter.getData());
		}else{
			tipoMantenimientoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteTipoMantenimiento(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteTipoMantenimiento: %s", parameter));
		
		tipoMantenimientoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmpaotTipoMantenimientoApi> findAllTipoMantenimiento(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllTipoMantenimiento: %s", parameter));
		return tipoMantenimientoApiList;
	}

	
	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */

	private List<SmpaotTrazabilidadOtApi> trazabilidadOtApiList = new ArrayList<SmpaotTrazabilidadOtApi>();

	@Override
	public SmpaotTrazabilidadOtApi findTrazabilidadOt(LongParameter parameter) throws SmException {
		logger.info(String.format("findTrazabilidadOt: %s", parameter));
		
		return trazabilidadOtApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesTrazabilidadOt: %s", parameter));
		
		List<SmpaotTrazabilidadOtApi> list = trazabilidadOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTrazabilidadOt: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countTrazabilidadOt(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTrazabilidadOt: %s", parameter));
		List<SmpaotTrazabilidadOtApi> list = trazabilidadOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTrazabilidadOt: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos FormularioIngreso
	 * ******************************************************************* */

	private List<SmpaotFormularioIngresoApi> formularioIngresoApiList = new ArrayList<SmpaotFormularioIngresoApi>();

	@Override
	public SmpaotFormularioIngresoApi findFormularioIngreso(LongParameter parameter) throws SmException {
		logger.info(String.format("findFormularioIngreso: %s", parameter));
		
		return formularioIngresoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesFormularioIngreso: %s", parameter));
		
		List<SmpaotFormularioIngresoApi> list = formularioIngresoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesFormularioIngreso: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countFormularioIngreso(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countFormularioIngreso: %s", parameter));
		List<SmpaotFormularioIngresoApi> list = formularioIngresoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countFormularioIngreso: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveFormularioIngreso(DataParameter<SmpaotFormularioIngresoApi> parameter) throws SmException {
		logger.info(String.format("saveFormularioIngreso: %s", parameter));
		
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
	public SmpaotFormularioSalidaApi findFormularioSalida(LongParameter parameter) throws SmException {
		logger.info(String.format("findFormularioSalida: %s", parameter));
		
		return formularioSalidaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesFormularioSalida: %s", parameter));
		
		List<SmpaotFormularioSalidaApi> list = formularioSalidaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesFormularioSalida: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countFormularioSalida(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countFormularioSalida: %s", parameter));
		List<SmpaotFormularioSalidaApi> list = formularioSalidaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countFormularioSalida: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveFormularioSalida(DataParameter<SmpaotFormularioSalidaApi> parameter) throws SmException {
		logger.info(String.format("saveFormularioSalida: %s", parameter));
		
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
	public SmpaotRepuestosOtApi findRepuestosOt(LongParameter parameter) throws SmException {
		logger.info(String.format("findRepuestosOt: %s", parameter));
		
		return repuestosOtApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotRepuestosOtApi> findEntriesRepuestosOt(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesRepuestosOt: %s", parameter));
		
		List<SmpaotRepuestosOtApi> list = repuestosOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRepuestosOt: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countRepuestosOt(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countRepuestosOt: %s", parameter));
		List<SmpaotRepuestosOtApi> list = repuestosOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuestosOt: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveRepuestosOt(DataParameter<SmpaotRepuestosOtApi> parameter) throws SmException {
		logger.info(String.format("saveRepuestosOt: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (repuestosOtApiList.size()+1));
			repuestosOtApiList.add(parameter.getData());
		}else{
			repuestosOtApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteRepuestosOt(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteRepuestosOt: %s", parameter));
		
		repuestosOtApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos ServiciosOt
	 * ******************************************************************* */

	private List<SmpaotServiciosOtApi> serviciosOtApiList = new ArrayList<SmpaotServiciosOtApi>();

	@Override
	public SmpaotServiciosOtApi findServiciosOt(LongParameter parameter) throws SmException {
		logger.info(String.format("findServiciosOt: %s", parameter));
		
		return serviciosOtApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotServiciosOtApi> findEntriesServiciosOt(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesServiciosOt: %s", parameter));
		
		List<SmpaotServiciosOtApi> list = serviciosOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesServiciosOt: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countServiciosOt(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countServiciosOt: %s", parameter));
		List<SmpaotServiciosOtApi> list = serviciosOtApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServiciosOt: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveServiciosOt(DataParameter<SmpaotServiciosOtApi> parameter) throws SmException {
		logger.info(String.format("saveServiciosOt: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (serviciosOtApiList.size()+1));
			serviciosOtApiList.add(parameter.getData());
		}else{
			serviciosOtApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteServiciosOt(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteServiciosOt: %s", parameter));
		
		serviciosOtApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos Contrato
	 * ******************************************************************* */

	private List<SmpaotContratoApi> contratoApiList = new ArrayList<SmpaotContratoApi>();

	@Override
	public SmpaotContratoApi findContrato(LongParameter parameter) throws SmException {
		logger.info(String.format("findContrato: %s", parameter));
		
		return contratoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotContratoApi> findEntriesContrato(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesContrato: %s", parameter));
		
		List<SmpaotContratoApi> list = contratoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesContrato: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countContrato(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countContrato: %s", parameter));
		List<SmpaotContratoApi> list = contratoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countContrato: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveContrato(DataParameter<SmpaotContratoApi> parameter) throws SmException {
		logger.info(String.format("saveContrato: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (contratoApiList.size()+1));
			contratoApiList.add(parameter.getData());
		}else{
			contratoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteContrato(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteContrato: %s", parameter));
		
		contratoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmpaotContratoApi> findAllContrato(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllContrato: %s", parameter));
		return contratoApiList;
	}

	
	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */

	private List<SmpaotPresupuestoApi> presupuestoApiList = new ArrayList<SmpaotPresupuestoApi>();

	@Override
	public SmpaotPresupuestoApi findPresupuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("findPresupuesto: %s", parameter));
		
		return presupuestoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaotPresupuestoApi> findEntriesPresupuesto(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesPresupuesto: %s", parameter));
		
		List<SmpaotPresupuestoApi> list = presupuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesPresupuesto: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countPresupuesto(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countPresupuesto: %s", parameter));
		List<SmpaotPresupuestoApi> list = presupuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countPresupuesto: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long savePresupuesto(DataParameter<SmpaotPresupuestoApi> parameter) throws SmException {
		logger.info(String.format("savePresupuesto: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (presupuestoApiList.size()+1));
			presupuestoApiList.add(parameter.getData());
		}else{
			presupuestoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deletePresupuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("deletePresupuesto: %s", parameter));
		
		presupuestoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public CreateItemData crearOT(CrearOtParameter parameter) throws SmException {
		logger.info(String.format("crearOT: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_crearOT: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void editarOt(EditarOtParameter parameter) throws SmException {
		logger.info(String.format("editarOt: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_editarOt: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public CreateItemData actualizarOT(ActualizarOtParameter parameter) throws SmException {
		logger.info(String.format("actualizarOT: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_actualizarOT: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public CreateItemData crearIngreso(CrearIngresoParameter parameter) throws SmException {
		logger.info(String.format("crearIngreso: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_crearIngreso: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public CreateItemData agregarRepuesto(AgregarRepuestoParameter parameter) throws SmException {
		logger.info(String.format("agregarRepuesto: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_agregarRepuesto: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public CreateItemData agregarServicio(AgregarServicioParameter parameter) throws SmException {
		logger.info(String.format("agregarServicio: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_agregarServicio: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public CreateItemData crearSalida(CrearSalidaParameter parameter) throws SmException {
		logger.info(String.format("crearSalida: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_crearSalida: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpaotTrazabilidadOtApi> getTrazabilidadOt(GetTrazabilidadOtParameter parameter) throws SmException {
		logger.info(String.format("getTrazabilidadOt: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getTrazabilidadOt: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpaotRepuestosOtApi> getRepuestosOT(GetRepuestosOtParameter parameter) throws SmException {
		logger.info(String.format("getRepuestosOT: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getRepuestosOT: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpaotServiciosOtApi> getServiciosOT(GetServiciosOtParameter parameter) throws SmException {
		logger.info(String.format("getServiciosOT: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getServiciosOT: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<ComboItem> getNuevosEstadoValidos(LongParameter parameter) throws SmException {
		logger.info(String.format("getNuevosEstadoValidos: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getNuevosEstadoValidos: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmDashboardData getDataTableroControl(GetDataTableroControlParameter parameter) throws SmException {
		logger.info(String.format("getDataTableroControl: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getDataTableroControl: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public String cargaMasivaFacturas(CargaMasivaFacturasParameter parameter) throws SmException {
		logger.info(String.format("cargaMasivaFacturas: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_cargaMasivaFacturas: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void actualizarDatosVehiculo(ActualizarDatosVehiculoParameter parameter) throws SmException {
		logger.info(String.format("actualizarDatosVehiculo: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_actualizarDatosVehiculo: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpaotContratoApi> consultarContratos(ConsultarContratosParameter parameter) throws SmException {
		logger.info(String.format("consultarContratos: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_consultarContratos: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void actualizaPresupuesto(ActualizarPresupuestoParameter parameter) throws SmException {
		logger.info(String.format("actualizaPresupuesto: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_actualizaPresupuesto: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
