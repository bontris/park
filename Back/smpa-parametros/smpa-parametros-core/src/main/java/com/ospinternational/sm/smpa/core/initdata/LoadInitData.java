package com.ospinternational.sm.smpa.core.initdata;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.ospinternational.sm.exception.SmException;

import com.ospinternational.sm.smpa.core.config.ParametrosCoreConfig;
import com.ospinternational.sm.core.business.common.SmBaseCoreBusiness;
import com.ospinternational.sm.smpa.api.client.parametros.ParametrosClient;

import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.client.manager.ManagerClient;
import com.ospinternational.sm.api.client.impl.manager.ManagerClientImpl;
import com.ospinternational.sm.core.util.common.SmBaseCoreConstants;
import com.ospinternational.sm.api.exception.SmApiException;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Componente para cargar los datos por defecto del CORE
 * @author OSP International
 */
@Component
public class LoadInitData extends SmBaseCoreBusiness {
	
	@Autowired
	private ParametrosCoreConfig parametrosCoreConfig;	
	
	@Autowired
	private ManagerClient selfManagerClient;	
		

	private void callLoadInitDataFunction(ApiHeader header) throws SmException{
		if(logger.isDebugEnabled())logger.debug("callLoadInitDataFunction:"+header);
		
		StringParameter stringParameter = new StringParameter();
		stringParameter.setHeader(header);
		selfManagerClient.loadInitData(stringParameter );
	}

	/**
	 * Carga Datos Por defecto	
	 * @param includeDevData true: crea registros de prueba para desarrollo
	 */
	public void loadInitData(boolean includeDevData){
		logger.info("loadInitData:"+includeDevData);
		
		try {
			callLoadInitDataFunction(new ApiHeader(parametrosCoreConfig.getCoreName(), parametrosCoreConfig.getSystemUserId(), parametrosCoreConfig.getTenantId()));
		} catch (Exception e) {
			logger.error("Error loadInitData:"+e);
			return;
		}	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:LoadInitDataEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
