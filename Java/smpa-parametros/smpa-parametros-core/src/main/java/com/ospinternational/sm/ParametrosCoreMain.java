package com.ospinternational.sm;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.core.config.ParametrosCoreConfig;
import com.ospinternational.sm.smpa.core.initdata.LoadInitData;
import com.ospinternational.sm.application.common.ContextUtil;
import com.ospinternational.sm.application.security.common.SecurityUtil;
import com.ospinternational.sm.exception.SmException;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@SpringBootApplication
@EnableScheduling
@EnableJpaRepositories(
		basePackages = {"com.ospinternational.sm.service.repository","com.ospinternational.sm.smpa.service.repository"},
        entityManagerFactoryRef = "customEntityManagerFactory",
        transactionManagerRef = "customTransactionManager")
public class ParametrosCoreMain {
	
	private static final Logger logger = LoggerFactory.getLogger(ParametrosCoreMain.class);
	
	private static ApplicationContext ctx;
	
	private static ParametrosCoreConfig parametrosCoreConfig;


    public static void main(String[] args) {
    	  	 
    	// Inicia Aplicacion Spring-boot 
        ctx=SpringApplication.run(ParametrosCoreMain.class, args); 
        ContextUtil.setContext(ctx);  
        
        // Inicia Configuracion especifica de la aplicacion
    	try {
			startup();
			setCoreEnable();
			notifyStartEvent(null);
		} catch (SmException e) {
			logger.error("Error iniciando Microservicio:"+e);
			notifyStartEvent(e.toString());
		} catch (Exception e) {
			logger.error("Error iniciando Microservicio:",e);
			notifyStartEvent(e.getMessage());
		}
    	logger.info("********** "+parametrosCoreConfig.getCoreName()+"-("+parametrosCoreConfig.getCoreVersion()+") STARTED!!! **********");
        
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:main: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	/**
     * Acciones de configuracion e inicio de la funcionalidad del microservicio
     * @throws SmException
     * @throws Exception
     */
	private static void startup() throws SmException{
		
		//Deshabilita Veroificacion Certificado SSL
		SecurityUtil.disableSslVerification();
		
		//Muestra Beans Detectados ppor spring
		ContextUtil.printBeans(ctx);
		
		//Carga Bean de configuracion
		parametrosCoreConfig = (ParametrosCoreConfig) ctx.getBean("parametrosCoreConfig");	
		
		//Carga Datos iniciales
		LoadInitData loadInitData = (LoadInitData) ctx.getBean("loadInitData");
		loadInitData.loadInitData(parametrosCoreConfig.getLoadTestData());			
	} 
	
	/**
	 * Habilita el CORE para desarrollar sus funcionalidades
	 * @throws SmException
	 * @throws Exception
	 */
    private static void setCoreEnable() throws SmException{
		//TODO Realiza alguna validacion para habilitar o no el CORE
    	parametrosCoreConfig.setCoreEnable(true);
	}	
	
	/**
	 * Notifica una alarma tipo INFO indicando arramque de la aplicacion
	 */
	private static void notifyStartEvent(String error) {
		//TODO notifica a algun servicio
	}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:methods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
