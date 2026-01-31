package com.ospinternational.sm.smpa.api.client.impl.repuestos;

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
import com.ospinternational.sm.smpa.api.client.repuestos.RepuestosClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

public class RepuestosClientDummyImpl extends SmBaseApiClientDummyImpl  implements RepuestosClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Sistema
	 * ******************************************************************* */

	private List<SmparepSistemaApi> sistemaApiList = new ArrayList<SmparepSistemaApi>();

	@Override
	public SmparepSistemaApi findSistema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findSistema:"+parameter);
		
		return sistemaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepSistemaApi> findEntriesSistema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesSistema:"+parameter);
		
		List<SmparepSistemaApi> list = sistemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSistema: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countSistema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countSistema:"+parameter);
		List<SmparepSistemaApi> list = sistemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSistema: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveSistema(DataParameter<SmparepSistemaApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveSistema:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (sistemaApiList.size()+1));
			sistemaApiList.add(parameter.getData());
		}else{
			sistemaApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteSistema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteSistema:"+parameter);
		
		sistemaApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmparepSistemaApi> findAllSistema(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllSistema:"+parameter);
		return sistemaApiList;
	}

	
	/* **********************************************************************
	 * Metodos Subsistema
	 * ******************************************************************* */

	private List<SmparepSubsistemaApi> subsistemaApiList = new ArrayList<SmparepSubsistemaApi>();

	@Override
	public SmparepSubsistemaApi findSubsistema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findSubsistema:"+parameter);
		
		return subsistemaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepSubsistemaApi> findEntriesSubsistema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesSubsistema:"+parameter);
		
		List<SmparepSubsistemaApi> list = subsistemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSubsistema: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countSubsistema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countSubsistema:"+parameter);
		List<SmparepSubsistemaApi> list = subsistemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSubsistema: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveSubsistema(DataParameter<SmparepSubsistemaApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveSubsistema:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (subsistemaApiList.size()+1));
			subsistemaApiList.add(parameter.getData());
		}else{
			subsistemaApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteSubsistema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteSubsistema:"+parameter);
		
		subsistemaApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos TipoRepuesto
	 * ******************************************************************* */

	private List<SmparepTipoRepuestoApi> tipoRepuestoApiList = new ArrayList<SmparepTipoRepuestoApi>();

	@Override
	public SmparepTipoRepuestoApi findTipoRepuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findTipoRepuesto:"+parameter);
		
		return tipoRepuestoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesTipoRepuesto:"+parameter);
		
		List<SmparepTipoRepuestoApi> list = tipoRepuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTipoRepuesto: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countTipoRepuesto(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countTipoRepuesto:"+parameter);
		List<SmparepTipoRepuestoApi> list = tipoRepuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTipoRepuesto: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveTipoRepuesto(DataParameter<SmparepTipoRepuestoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveTipoRepuesto:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (tipoRepuestoApiList.size()+1));
			tipoRepuestoApiList.add(parameter.getData());
		}else{
			tipoRepuestoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteTipoRepuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteTipoRepuesto:"+parameter);
		
		tipoRepuestoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmparepTipoRepuestoApi> findAllTipoRepuesto(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllTipoRepuesto:"+parameter);
		return tipoRepuestoApiList;
	}

	
	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */

	private List<SmparepMarcaApi> marcaApiList = new ArrayList<SmparepMarcaApi>();

	@Override
	public SmparepMarcaApi findMarca(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findMarca:"+parameter);
		
		return marcaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepMarcaApi> findEntriesMarca(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesMarca:"+parameter);
		
		List<SmparepMarcaApi> list = marcaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesMarca: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countMarca(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countMarca:"+parameter);
		List<SmparepMarcaApi> list = marcaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countMarca: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveMarca(DataParameter<SmparepMarcaApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveMarca:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (marcaApiList.size()+1));
			marcaApiList.add(parameter.getData());
		}else{
			marcaApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteMarca(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteMarca:"+parameter);
		
		marcaApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmparepMarcaApi> findAllMarca(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllMarca:"+parameter);
		return marcaApiList;
	}

	
	/* **********************************************************************
	 * Metodos Serie
	 * ******************************************************************* */

	private List<SmparepSerieApi> serieApiList = new ArrayList<SmparepSerieApi>();

	@Override
	public SmparepSerieApi findSerie(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findSerie:"+parameter);
		
		return serieApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepSerieApi> findEntriesSerie(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesSerie:"+parameter);
		
		List<SmparepSerieApi> list = serieApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSerie: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countSerie(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countSerie:"+parameter);
		List<SmparepSerieApi> list = serieApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSerie: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveSerie(DataParameter<SmparepSerieApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveSerie:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (serieApiList.size()+1));
			serieApiList.add(parameter.getData());
		}else{
			serieApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteSerie(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteSerie:"+parameter);
		
		serieApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos TipoVehiculo
	 * ******************************************************************* */

	private List<SmparepTipoVehiculoApi> tipoVehiculoApiList = new ArrayList<SmparepTipoVehiculoApi>();

	@Override
	public SmparepTipoVehiculoApi findTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findTipoVehiculo:"+parameter);
		
		return tipoVehiculoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesTipoVehiculo:"+parameter);
		
		List<SmparepTipoVehiculoApi> list = tipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTipoVehiculo: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countTipoVehiculo:"+parameter);
		List<SmparepTipoVehiculoApi> list = tipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTipoVehiculo: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveTipoVehiculo(DataParameter<SmparepTipoVehiculoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveTipoVehiculo:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (tipoVehiculoApiList.size()+1));
			tipoVehiculoApiList.add(parameter.getData());
		}else{
			tipoVehiculoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteTipoVehiculo:"+parameter);
		
		tipoVehiculoApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */

	private List<SmparepRepuestoApi> repuestoApiList = new ArrayList<SmparepRepuestoApi>();

	@Override
	public SmparepRepuestoApi findRepuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findRepuesto:"+parameter);
		
		return repuestoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepRepuestoApi> findEntriesRepuesto(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesRepuesto:"+parameter);
		
		List<SmparepRepuestoApi> list = repuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRepuesto: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countRepuesto(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countRepuesto:"+parameter);
		List<SmparepRepuestoApi> list = repuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuesto: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveRepuesto(DataParameter<SmparepRepuestoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveRepuesto:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (repuestoApiList.size()+1));
			repuestoApiList.add(parameter.getData());
		}else{
			repuestoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteRepuesto(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteRepuesto:"+parameter);
		
		repuestoApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo
	 * ******************************************************************* */

	private List<SmparepRepuestosPorTipoVehiculoApi> repuestosPorTipoVehiculoApiList = new ArrayList<SmparepRepuestosPorTipoVehiculoApi>();

	@Override
	public SmparepRepuestosPorTipoVehiculoApi findRepuestosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findRepuestosPorTipoVehiculo:"+parameter);
		
		return repuestosPorTipoVehiculoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesRepuestosPorTipoVehiculo:"+parameter);
		
		List<SmparepRepuestosPorTipoVehiculoApi> list = repuestosPorTipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRepuestosPorTipoVehiculo: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countRepuestosPorTipoVehiculo:"+parameter);
		List<SmparepRepuestosPorTipoVehiculoApi> list = repuestosPorTipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuestosPorTipoVehiculo: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveRepuestosPorTipoVehiculo(DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveRepuestosPorTipoVehiculo:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (repuestosPorTipoVehiculoApiList.size()+1));
			repuestosPorTipoVehiculoApiList.add(parameter.getData());
		}else{
			repuestosPorTipoVehiculoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteRepuestosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteRepuestosPorTipoVehiculo:"+parameter);
		
		repuestosPorTipoVehiculoApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos Servicio
	 * ******************************************************************* */

	private List<SmparepServicioApi> servicioApiList = new ArrayList<SmparepServicioApi>();

	@Override
	public SmparepServicioApi findServicio(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findServicio:"+parameter);
		
		return servicioApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepServicioApi> findEntriesServicio(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesServicio:"+parameter);
		
		List<SmparepServicioApi> list = servicioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesServicio: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countServicio(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countServicio:"+parameter);
		List<SmparepServicioApi> list = servicioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServicio: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveServicio(DataParameter<SmparepServicioApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveServicio:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (servicioApiList.size()+1));
			servicioApiList.add(parameter.getData());
		}else{
			servicioApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteServicio(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteServicio:"+parameter);
		
		servicioApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo
	 * ******************************************************************* */

	private List<SmparepServiciosPorTipoVehiculoApi> serviciosPorTipoVehiculoApiList = new ArrayList<SmparepServiciosPorTipoVehiculoApi>();

	@Override
	public SmparepServiciosPorTipoVehiculoApi findServiciosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findServiciosPorTipoVehiculo:"+parameter);
		
		return serviciosPorTipoVehiculoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesServiciosPorTipoVehiculo:"+parameter);
		
		List<SmparepServiciosPorTipoVehiculoApi> list = serviciosPorTipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesServiciosPorTipoVehiculo: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countServiciosPorTipoVehiculo:"+parameter);
		List<SmparepServiciosPorTipoVehiculoApi> list = serviciosPorTipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServiciosPorTipoVehiculo: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveServiciosPorTipoVehiculo(DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveServiciosPorTipoVehiculo:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (serviciosPorTipoVehiculoApiList.size()+1));
			serviciosPorTipoVehiculoApiList.add(parameter.getData());
		}else{
			serviciosPorTipoVehiculoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteServiciosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteServiciosPorTipoVehiculo:"+parameter);
		
		serviciosPorTipoVehiculoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmparepRepuestoApi> buscarRepuesto(BuscarRepuestoParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("buscarRepuesto:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_buscarRepuesto: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmparepServicioApi> buscarServicio(BuscarServicioParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("buscarServicio:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_buscarServicio: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmparepRepuestoApi getRepuestoPorCodigo(StringParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getRepuestoPorCodigo:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getRepuestoPorCodigo: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmparepServicioApi getServicioPorCodigo(StringParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getServicioPorCodigo:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getServicioPorCodigo: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
