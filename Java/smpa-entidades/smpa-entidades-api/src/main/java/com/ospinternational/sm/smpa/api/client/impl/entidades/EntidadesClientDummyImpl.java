package com.ospinternational.sm.smpa.api.client.impl.entidades;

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
import com.ospinternational.sm.smpa.api.client.entidades.EntidadesClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.api.parameter.StringParameter;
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
	public SmpaentEntidadApi findEntidad(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntidad:"+parameter);
		
		return entidadApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaentEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesEntidad:"+parameter);
		
		List<SmpaentEntidadApi> list = entidadApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesEntidad: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countEntidad(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countEntidad:"+parameter);
		List<SmpaentEntidadApi> list = entidadApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countEntidad: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveEntidad(DataParameter<SmpaentEntidadApi> parameter) throws SmApiException, SmException {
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
	public Long createEntidad(SmpaentEntidadCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createEntidad:"+parameter);
		return null;
	}
	
	
	/* **********************************************************************
	 * Metodos Vehiculo
	 * ******************************************************************* */

	private List<SmpaentVehiculoApi> vehiculoApiList = new ArrayList<SmpaentVehiculoApi>();

	@Override
	public SmpaentVehiculoApi findVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findVehiculo:"+parameter);
		
		return vehiculoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaentVehiculoApi> findEntriesVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesVehiculo:"+parameter);
		
		List<SmpaentVehiculoApi> list = vehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesVehiculo: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countVehiculo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countVehiculo:"+parameter);
		List<SmpaentVehiculoApi> list = vehiculoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countVehiculo: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveVehiculo(DataParameter<SmpaentVehiculoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveVehiculo:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (vehiculoApiList.size()+1));
			vehiculoApiList.add(parameter.getData());
		}else{
			vehiculoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteVehiculo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteVehiculo:"+parameter);
		
		vehiculoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public SmpaentVehiculoApi getVehiculoPorPlaca(StringParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getVehiculoPorPlaca:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getVehiculoPorPlaca: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
