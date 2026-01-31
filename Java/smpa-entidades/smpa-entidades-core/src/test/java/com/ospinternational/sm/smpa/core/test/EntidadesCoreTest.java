package com.ospinternational.sm.smpa.core.test;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import com.ospinternational.sm.smpa.core.config.EntidadesCoreConfig;
import com.ospinternational.sm.smpa.core.business.EntidadesCoreBusiness;
import com.ospinternational.sm.application.security.common.SecurityUtil;

import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.exception.SmException;

import com.ospinternational.sm.smpa.core.business.EntidadesCoreBusiness;
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentEntidadResponse;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentEntidadListResponse;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoListResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Pruebas unitarias del CORE
 * @author OSP International
 *
 */


@RunWith(SpringRunner.class)
@ContextConfiguration(classes={TestContextConfiguration.class})
public class EntidadesCoreTest 
{
		
	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	
	@Autowired
	private EntidadesCoreBusiness entidadesCoreBusiness;
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:attributes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Configuracion antes de cualquier TEST
	 */
	@Before
	public void before(){
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:beforeMethod: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Test
	@Transactional
	@Rollback(true)
	public void createEntidadTest() {
		logger.debug("createEntidadTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Entidad: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmpaentEntidadCreateParameter parameter = new SmpaentEntidadCreateParameter();
			parameter.setHeader(getApiHeader());
			//Agregar parametros para crear entidad
			
			IdResponse r = entidadesCoreBusiness.createEntidad(parameter); 
			logger.debug("createEntidad r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en createEntidadTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en createEntidadTest:", e);
			Assert.fail("Excepcion en createEntidadTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getVehiculoPorPlacaTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getVehiculoPorPlacaTest() {
		logger.debug("getVehiculoPorPlacaTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getVehiculoPorPlacaTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			StringParameter parameter = new StringParameter();
			parameter.setHeader(getApiHeader());
			
			SmpaentVehiculoResponse r = entidadesCoreBusiness.getVehiculoPorPlaca(parameter); 
			logger.debug("getVehiculoPorPlaca r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en getVehiculoPorPlacaTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getVehiculoPorPlacaTest:", e);
			Assert.fail("Excepcion en getVehiculoPorPlacaTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:customJunitMethods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* *******************************************************************/
	// Metodos base de pruebas unitarias
	/* *******************************************************************/
	
	@Test
	public void testDummy() {
		Assert.assertTrue(true);
	}	
	
	private ApiHeader getApiHeader() {
		String source="junit";
		Long userId=1L;
		String tenandId="sm";
		return new ApiHeader(source, userId, tenandId);
	}
	
}
