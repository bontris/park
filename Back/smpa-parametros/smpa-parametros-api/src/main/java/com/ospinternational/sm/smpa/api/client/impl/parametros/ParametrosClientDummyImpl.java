package com.ospinternational.sm.smpa.api.client.impl.parametros;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.parametros.CalcularAnsParameter;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparFestivosApi;
import com.ospinternational.sm.smpa.api.client.parametros.ParametrosClient;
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

public class ParametrosClientDummyImpl extends SmBaseApiClientDummyImpl  implements ParametrosClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Parametro
	 * ******************************************************************* */

	private List<SmpaparParametroApi> parametroApiList = new ArrayList<SmpaparParametroApi>();

	@Override
	public SmpaparParametroApi findParametro(LongParameter parameter) throws SmException {
		logger.info(String.format("findParametro: %s", parameter));
		
		return parametroApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaparParametroApi> findEntriesParametro(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesParametro: %s", parameter));
		
		List<SmpaparParametroApi> list = parametroApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesParametro: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countParametro(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countParametro: %s", parameter));
		List<SmpaparParametroApi> list = parametroApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countParametro: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveParametro(DataParameter<SmpaparParametroApi> parameter) throws SmException {
		logger.info(String.format("saveParametro: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (parametroApiList.size()+1));
			parametroApiList.add(parameter.getData());
		}else{
			parametroApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteParametro(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteParametro: %s", parameter));
		
		parametroApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createParametro(SmpaparParametroCreateParameter parameter) throws SmException {
		logger.info(String.format("createParametro: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Parametro: ***

		return null;
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Festivos
	 * ******************************************************************* */

	private List<SmpaparFestivosApi> festivosApiList = new ArrayList<SmpaparFestivosApi>();

	@Override
	public SmpaparFestivosApi findFestivos(LongParameter parameter) throws SmException {
		logger.info(String.format("findFestivos: %s", parameter));
		
		return festivosApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaparFestivosApi> findEntriesFestivos(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesFestivos: %s", parameter));
		
		List<SmpaparFestivosApi> list = festivosApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesFestivos: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countFestivos(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countFestivos: %s", parameter));
		List<SmpaparFestivosApi> list = festivosApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countFestivos: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveFestivos(DataParameter<SmpaparFestivosApi> parameter) throws SmException {
		logger.info(String.format("saveFestivos: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (festivosApiList.size()+1));
			festivosApiList.add(parameter.getData());
		}else{
			festivosApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteFestivos(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteFestivos: %s", parameter));
		
		festivosApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public String getValorParametroByCodigo(StringParameter parameter) throws SmException {
		logger.info(String.format("getValorParametroByCodigo: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getValorParametroByCodigo: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public LocalDateTime calcularAns(CalcularAnsParameter parameter) throws SmException {
		logger.info(String.format("calcularAns: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_calcularAns: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
