package com.ospinternational.sm.smpa.core.schedule;

import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import org.springframework.beans.factory.annotation.Autowired;
import com.ospinternational.sm.core.business.common.SmBaseCoreBusiness;
import com.ospinternational.sm.smpa.core.config.ParametrosCoreConfig;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.exception.SmApiException;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.client.parametros.ParametrosClient;
import com.ospinternational.sm.api.data.ApiHeader;

import com.ospinternational.sm.api.client.manager.ManagerClient;
import com.ospinternational.sm.api.client.impl.manager.ManagerClientImpl;
import com.ospinternational.sm.core.util.common.SmBaseCoreConstants;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Tareas periodicas
 * @author OSP International
 *
 */
@Component
public class ParametrosScheduleTasks extends SmBaseCoreBusiness{

	@Autowired
	private ParametrosCoreConfig parametrosCoreConfig;
	
	@Autowired
	private ManagerClient selfManagerClient;	
	
	/** Codigo de la tarea */
	public final String TASK1= "TASK1";
	
	private void callScheduleTaskFunction(String taskCode, ApiHeader header) throws SmApiException, SmException{
		logger.debug("callScheduleTaskFunction:"+taskCode+"-"+header);
		
		StringParameter stringParameter = new StringParameter(taskCode, header);
		selfManagerClient.processTask(stringParameter);
	}	

	/**
	 * Tarea programada.
	 * Si esta en modo multitenant consulta los dominios que aplican y llama la tarea por el api
	 */
	@Scheduled(cron = "${schedule.cron.task}")  //@Scheduled(fixedRate=5000)
	public void parametrosScheduleTask(){
	
		try {
			SmBaseParameter parameter = getSmBaseParameter(parametrosCoreConfig, parametrosCoreConfig.getTenantId());
			callScheduleTaskFunction(TASK1, parameter.getHeader());
		} catch (Exception e) {
			logger.error("Error procesando:"+e);
			return;
		}
	}
	
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}
