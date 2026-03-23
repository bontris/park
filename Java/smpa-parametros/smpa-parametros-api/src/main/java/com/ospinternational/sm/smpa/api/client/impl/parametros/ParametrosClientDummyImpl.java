package com.ospinternational.sm.smpa.api.client.impl.parametros;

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
import com.ospinternational.sm.smpa.api.client.parametros.ParametrosClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;

import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.response.StringResponse;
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
	public SmpaparParametroApi findParametro(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findParametro:"+parameter);
		
		return parametroApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpaparParametroApi> findEntriesParametro(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesParametro:"+parameter);
		
		List<SmpaparParametroApi> list = parametroApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesParametro: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countParametro(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countParametro:"+parameter);
		List<SmpaparParametroApi> list = parametroApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countParametro: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveParametro(DataParameter<SmpaparParametroApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveParametro:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (parametroApiList.size()+1));
			parametroApiList.add(parameter.getData());
		}else{
			parametroApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteParametro(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteParametro:"+parameter);
		
		parametroApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createParametro(SmpaparParametroCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createParametro:"+parameter);
		return null;
	}
	

	@Override
	public String getValorParametroByCodigo(StringParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getValorParametroByCodigo:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getValorParametroByCodigo: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
