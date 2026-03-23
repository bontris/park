package com.ospinternational.sm.smpa.api.client.impl.entidades;

import java.util.List;
import java.util.ArrayList;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.api.client.entidades.EntidadesClient;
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

public class EntidadesClientDummyImpl extends SmBaseApiClientDummyImpl  implements EntidadesClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */

	private List<SmpaentEntidadApi> entidadApiList = new ArrayList<SmpaentEntidadApi>();

	@Override
	public SmpaentEntidadApi findEntidad(LongParameter parameter) throws SmException {
		logger.info(String.format("findEntidad: %s", parameter));
		
		return entidadApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaentEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesEntidad: %s", parameter));
		
		List<SmpaentEntidadApi> list = entidadApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesEntidad: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countEntidad(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countEntidad: %s", parameter));
		List<SmpaentEntidadApi> list = entidadApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countEntidad: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveEntidad(DataParameter<SmpaentEntidadApi> parameter) throws SmException {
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
	public Long createEntidad(SmpaentEntidadCreateParameter parameter) throws SmException {
		logger.info(String.format("createEntidad: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Entidad: ***

		return null;
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Vehiculo
	 * ******************************************************************* */

	private List<SmpaentVehiculoApi> vehiculoApiList = new ArrayList<SmpaentVehiculoApi>();

	@Override
	public SmpaentVehiculoApi findVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("findVehiculo: %s", parameter));
		
		return vehiculoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaentVehiculoApi> findEntriesVehiculo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesVehiculo: %s", parameter));
		
		List<SmpaentVehiculoApi> list = vehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesVehiculo: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countVehiculo(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countVehiculo: %s", parameter));
		List<SmpaentVehiculoApi> list = vehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countVehiculo: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveVehiculo(DataParameter<SmpaentVehiculoApi> parameter) throws SmException {
		logger.info(String.format("saveVehiculo: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (vehiculoApiList.size()+1));
			vehiculoApiList.add(parameter.getData());
		}else{
			vehiculoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteVehiculo(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteVehiculo: %s", parameter));
		
		vehiculoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public SmpaentVehiculoApi getVehiculoPorPlaca(StringParameter parameter) throws SmException {
		logger.info(String.format("getVehiculoPorPlaca: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getVehiculoPorPlaca: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
