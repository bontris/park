package com.ospinternational.sm.smpa.api.client.impl.repuestos;

import java.util.List;
import java.util.ArrayList;
import com.ospinternational.sm.smpa.api.parameter.repuestos.SmparepCategoriaTallerCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarSubsistemaPorSistemaParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarSeriesPorMarcaParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepCategoriaTallerApi;
import com.ospinternational.sm.smpa.api.client.repuestos.RepuestosClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.client.SmBaseApiClientDummyImpl;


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
	public SmparepSistemaApi findSistema(LongParameter parameter) throws SmException {
		logger.info(String.format("findSistema: %s", parameter));
		
		return sistemaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepSistemaApi> findEntriesSistema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesSistema: %s", parameter));
		
		List<SmparepSistemaApi> list = sistemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSistema: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countSistema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countSistema: %s", parameter));
		List<SmparepSistemaApi> list = sistemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSistema: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveSistema(DataParameter<SmparepSistemaApi> parameter) throws SmException {
		logger.info(String.format("saveSistema: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (sistemaApiList.size()+1));
			sistemaApiList.add(parameter.getData());
		}else{
			sistemaApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteSistema(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteSistema: %s", parameter));
		
		sistemaApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmparepSistemaApi> findAllSistema(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllSistema: %s", parameter));
		return sistemaApiList;
	}

	
	/* **********************************************************************
	 * Metodos Subsistema
	 * ******************************************************************* */

	private List<SmparepSubsistemaApi> subsistemaApiList = new ArrayList<SmparepSubsistemaApi>();

	@Override
	public SmparepSubsistemaApi findSubsistema(LongParameter parameter) throws SmException {
		logger.info(String.format("findSubsistema: %s", parameter));
		
		return subsistemaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepSubsistemaApi> findEntriesSubsistema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesSubsistema: %s", parameter));
		
		List<SmparepSubsistemaApi> list = subsistemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSubsistema: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countSubsistema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countSubsistema: %s", parameter));
		List<SmparepSubsistemaApi> list = subsistemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSubsistema: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveSubsistema(DataParameter<SmparepSubsistemaApi> parameter) throws SmException {
		logger.info(String.format("saveSubsistema: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (subsistemaApiList.size()+1));
			subsistemaApiList.add(parameter.getData());
		}else{
			subsistemaApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteSubsistema(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteSubsistema: %s", parameter));
		
		subsistemaApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos TipoRepuesto
	 * ******************************************************************* */

	private List<SmparepTipoRepuestoApi> tipoRepuestoApiList = new ArrayList<SmparepTipoRepuestoApi>();

	@Override
	public SmparepTipoRepuestoApi findTipoRepuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("findTipoRepuesto: %s", parameter));
		
		return tipoRepuestoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesTipoRepuesto: %s", parameter));
		
		List<SmparepTipoRepuestoApi> list = tipoRepuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTipoRepuesto: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countTipoRepuesto(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTipoRepuesto: %s", parameter));
		List<SmparepTipoRepuestoApi> list = tipoRepuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTipoRepuesto: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveTipoRepuesto(DataParameter<SmparepTipoRepuestoApi> parameter) throws SmException {
		logger.info(String.format("saveTipoRepuesto: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (tipoRepuestoApiList.size()+1));
			tipoRepuestoApiList.add(parameter.getData());
		}else{
			tipoRepuestoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteTipoRepuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteTipoRepuesto: %s", parameter));
		
		tipoRepuestoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmparepTipoRepuestoApi> findAllTipoRepuesto(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllTipoRepuesto: %s", parameter));
		return tipoRepuestoApiList;
	}

	
	/* **********************************************************************
	 * Metodos CategoriaTaller
	 * ******************************************************************* */

	private List<SmparepCategoriaTallerApi> categoriaTallerApiList = new ArrayList<SmparepCategoriaTallerApi>();

	@Override
	public SmparepCategoriaTallerApi findCategoriaTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("findCategoriaTaller: %s", parameter));
		
		return categoriaTallerApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepCategoriaTallerApi> findEntriesCategoriaTaller(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesCategoriaTaller: %s", parameter));
		
		List<SmparepCategoriaTallerApi> list = categoriaTallerApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesCategoriaTaller: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countCategoriaTaller(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countCategoriaTaller: %s", parameter));
		List<SmparepCategoriaTallerApi> list = categoriaTallerApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countCategoriaTaller: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveCategoriaTaller(DataParameter<SmparepCategoriaTallerApi> parameter) throws SmException {
		logger.info(String.format("saveCategoriaTaller: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (categoriaTallerApiList.size()+1));
			categoriaTallerApiList.add(parameter.getData());
		}else{
			categoriaTallerApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteCategoriaTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteCategoriaTaller: %s", parameter));
		
		categoriaTallerApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createCategoriaTaller(SmparepCategoriaTallerCreateParameter parameter) throws SmException {
		logger.info(String.format("createCategoriaTaller: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_CategoriaTaller: ***

		return null;
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmparepCategoriaTallerApi> findAllCategoriaTaller(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllCategoriaTaller: %s", parameter));
		return categoriaTallerApiList;
	}

	
	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */

	private List<SmparepMarcaApi> marcaApiList = new ArrayList<SmparepMarcaApi>();

	@Override
	public SmparepMarcaApi findMarca(LongParameter parameter) throws SmException {
		logger.info(String.format("findMarca: %s", parameter));
		
		return marcaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepMarcaApi> findEntriesMarca(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesMarca: %s", parameter));
		
		List<SmparepMarcaApi> list = marcaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesMarca: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countMarca(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countMarca: %s", parameter));
		List<SmparepMarcaApi> list = marcaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countMarca: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveMarca(DataParameter<SmparepMarcaApi> parameter) throws SmException {
		logger.info(String.format("saveMarca: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (marcaApiList.size()+1));
			marcaApiList.add(parameter.getData());
		}else{
			marcaApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteMarca(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteMarca: %s", parameter));
		
		marcaApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmparepMarcaApi> findAllMarca(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllMarca: %s", parameter));
		return marcaApiList;
	}

	
	/* **********************************************************************
	 * Metodos Serie
	 * ******************************************************************* */

	private List<SmparepSerieApi> serieApiList = new ArrayList<SmparepSerieApi>();

	@Override
	public SmparepSerieApi findSerie(LongParameter parameter) throws SmException {
		logger.info(String.format("findSerie: %s", parameter));
		
		return serieApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepSerieApi> findEntriesSerie(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesSerie: %s", parameter));
		
		List<SmparepSerieApi> list = serieApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSerie: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countSerie(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countSerie: %s", parameter));
		List<SmparepSerieApi> list = serieApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSerie: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveSerie(DataParameter<SmparepSerieApi> parameter) throws SmException {
		logger.info(String.format("saveSerie: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (serieApiList.size()+1));
			serieApiList.add(parameter.getData());
		}else{
			serieApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteSerie(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteSerie: %s", parameter));
		
		serieApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos TipoVehiculo
	 * ******************************************************************* */

	private List<SmparepTipoVehiculoApi> tipoVehiculoApiList = new ArrayList<SmparepTipoVehiculoApi>();

	@Override
	public SmparepTipoVehiculoApi findTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("findTipoVehiculo: %s", parameter));
		
		return tipoVehiculoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesTipoVehiculo: %s", parameter));
		
		List<SmparepTipoVehiculoApi> list = tipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTipoVehiculo: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTipoVehiculo: %s", parameter));
		List<SmparepTipoVehiculoApi> list = tipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTipoVehiculo: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveTipoVehiculo(DataParameter<SmparepTipoVehiculoApi> parameter) throws SmException {
		logger.info(String.format("saveTipoVehiculo: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (tipoVehiculoApiList.size()+1));
			tipoVehiculoApiList.add(parameter.getData());
		}else{
			tipoVehiculoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteTipoVehiculo: %s", parameter));
		
		tipoVehiculoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmparepTipoVehiculoApi> findAllTipoVehiculo(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllTipoVehiculo: %s", parameter));
		return tipoVehiculoApiList;
	}

	
	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */

	private List<SmparepRepuestoApi> repuestoApiList = new ArrayList<SmparepRepuestoApi>();

	@Override
	public SmparepRepuestoApi findRepuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("findRepuesto: %s", parameter));
		
		return repuestoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepRepuestoApi> findEntriesRepuesto(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesRepuesto: %s", parameter));
		
		List<SmparepRepuestoApi> list = repuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRepuesto: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countRepuesto(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countRepuesto: %s", parameter));
		List<SmparepRepuestoApi> list = repuestoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuesto: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveRepuesto(DataParameter<SmparepRepuestoApi> parameter) throws SmException {
		logger.info(String.format("saveRepuesto: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (repuestoApiList.size()+1));
			repuestoApiList.add(parameter.getData());
		}else{
			repuestoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteRepuesto(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteRepuesto: %s", parameter));
		
		repuestoApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo
	 * ******************************************************************* */

	private List<SmparepRepuestosPorTipoVehiculoApi> repuestosPorTipoVehiculoApiList = new ArrayList<SmparepRepuestosPorTipoVehiculoApi>();

	@Override
	public SmparepRepuestosPorTipoVehiculoApi findRepuestosPorTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("findRepuestosPorTipoVehiculo: %s", parameter));
		
		return repuestosPorTipoVehiculoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesRepuestosPorTipoVehiculo: %s", parameter));
		
		List<SmparepRepuestosPorTipoVehiculoApi> list = repuestosPorTipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRepuestosPorTipoVehiculo: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countRepuestosPorTipoVehiculo: %s", parameter));
		List<SmparepRepuestosPorTipoVehiculoApi> list = repuestosPorTipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRepuestosPorTipoVehiculo: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveRepuestosPorTipoVehiculo(DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) throws SmException {
		logger.info(String.format("saveRepuestosPorTipoVehiculo: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (repuestosPorTipoVehiculoApiList.size()+1));
			repuestosPorTipoVehiculoApiList.add(parameter.getData());
		}else{
			repuestosPorTipoVehiculoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteRepuestosPorTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteRepuestosPorTipoVehiculo: %s", parameter));
		
		repuestosPorTipoVehiculoApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos Servicio
	 * ******************************************************************* */

	private List<SmparepServicioApi> servicioApiList = new ArrayList<SmparepServicioApi>();

	@Override
	public SmparepServicioApi findServicio(LongParameter parameter) throws SmException {
		logger.info(String.format("findServicio: %s", parameter));
		
		return servicioApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepServicioApi> findEntriesServicio(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesServicio: %s", parameter));
		
		List<SmparepServicioApi> list = servicioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesServicio: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countServicio(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countServicio: %s", parameter));
		List<SmparepServicioApi> list = servicioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServicio: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveServicio(DataParameter<SmparepServicioApi> parameter) throws SmException {
		logger.info(String.format("saveServicio: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (servicioApiList.size()+1));
			servicioApiList.add(parameter.getData());
		}else{
			servicioApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteServicio(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteServicio: %s", parameter));
		
		servicioApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo
	 * ******************************************************************* */

	private List<SmparepServiciosPorTipoVehiculoApi> serviciosPorTipoVehiculoApiList = new ArrayList<SmparepServiciosPorTipoVehiculoApi>();

	@Override
	public SmparepServiciosPorTipoVehiculoApi findServiciosPorTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("findServiciosPorTipoVehiculo: %s", parameter));
		
		return serviciosPorTipoVehiculoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesServiciosPorTipoVehiculo: %s", parameter));
		
		List<SmparepServiciosPorTipoVehiculoApi> list = serviciosPorTipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesServiciosPorTipoVehiculo: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countServiciosPorTipoVehiculo: %s", parameter));
		List<SmparepServiciosPorTipoVehiculoApi> list = serviciosPorTipoVehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countServiciosPorTipoVehiculo: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveServiciosPorTipoVehiculo(DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) throws SmException {
		logger.info(String.format("saveServiciosPorTipoVehiculo: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (serviciosPorTipoVehiculoApiList.size()+1));
			serviciosPorTipoVehiculoApiList.add(parameter.getData());
		}else{
			serviciosPorTipoVehiculoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteServiciosPorTipoVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteServiciosPorTipoVehiculo: %s", parameter));
		
		serviciosPorTipoVehiculoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmparepRepuestoApi> buscarRepuesto(BuscarRepuestoParameter parameter) throws SmException {
		logger.info(String.format("buscarRepuesto: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_buscarRepuesto: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countBuscarRepuesto(BuscarRepuestoParameter parameter) throws SmException {
		logger.info(String.format("countBuscarRepuesto: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_countBuscarRepuesto: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmparepServicioApi> buscarServicio(BuscarServicioParameter parameter) throws SmException {
		logger.info(String.format("buscarServicio: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_buscarServicio: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countBuscarServicio(BuscarServicioParameter parameter) throws SmException {
		logger.info(String.format("countBuscarServicio: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_countBuscarServicio: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmparepServicioApi getServicioPorCodigo(StringParameter parameter) throws SmException {
		logger.info(String.format("getServicioPorCodigo: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getServicioPorCodigo: ***
		SmparepServicioApi a = new SmparepServicioApi();
		a.setId(99L);
		a.setCodigo(parameter.getData());
		a.setAprobado(true);
		a.setPrecio(25000.0);
		a.setPorcentajeIva(0.0);

		return a; 
		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmparepSerieApi> buscarSeriesPorMarca(BuscarSeriesPorMarcaParameter parameter) throws SmException {
		logger.info(String.format("buscarSeriesPorMarca: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_buscarSeriesPorMarca: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmparepSubsistemaApi> buscarSubsistemaPorSistema(BuscarSubsistemaPorSistemaParameter parameter) throws SmException {
		logger.info(String.format("buscarSubsistemaPorSistema: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_buscarSubsistemaPorSistema: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmparepRepuestoApi getRepuestoPorCodigo(StringParameter parameter) throws SmException {
		logger.info(String.format("getRepuestoPorCodigo: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getRepuestoPorCodigo: ***
		SmparepRepuestoApi a = new SmparepRepuestoApi();
		a.setId(99L);
		a.setCodigo(parameter.getData());
		a.setAprobado(true);
		a.setPrecioUnidad(25000.0);
		a.setPorcentajeIva(19.0);

		return a;
		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
