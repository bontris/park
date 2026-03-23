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

import com.ospinternational.sm.smpa.core.config.ReportesCoreConfig;
import com.ospinternational.sm.smpa.core.business.ReportesCoreBusiness;
import com.ospinternational.sm.application.security.common.SecurityUtil;

import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.exception.SmException;

import com.ospinternational.sm.smpa.core.business.ReportesCoreBusiness;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataTemaResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataTemaListResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataSuscripcionTemaResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataSuscripcionTemaListResponse;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataMensajeResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataMensajeListResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionListResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionesData;
import com.ospinternational.sm.smpa.api.response.reportes.SuscripcionesDataResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.ActualizarSuscripcionesParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.CambiarEstadoNotificacionesParameter;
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
public class ReportesCoreTest 
{
		
	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	
	@Autowired
	private ReportesCoreBusiness reportesCoreBusiness;
	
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
	public void createTemaTest() {
		logger.debug("createTemaTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Tema: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmpadataTemaCreateParameter parameter = new SmpadataTemaCreateParameter();
			parameter.setHeader(getApiHeader());
			//Agregar parametros para crear entidad
			
			IdResponse r = reportesCoreBusiness.createTema(parameter); 
			logger.debug("createTema r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en createTemaTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en createTemaTest:", e);
			Assert.fail("Excepcion en createTemaTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void createMensajeTest() {
		logger.debug("createMensajeTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Mensaje: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmpadataMensajeCreateParameter parameter = new SmpadataMensajeCreateParameter();
			parameter.setHeader(getApiHeader());
			//Agregar parametros para crear entidad
			
			IdResponse r = reportesCoreBusiness.createMensaje(parameter); 
			logger.debug("createMensaje r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en createMensajeTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en createMensajeTest:", e);
			Assert.fail("Excepcion en createMensajeTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_consultaSuscripcionesNotificacionesTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void consultaSuscripcionesNotificacionesTest() {
		logger.debug("consultaSuscripcionesNotificacionesTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_consultaSuscripcionesNotificacionesTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			StringParameter parameter = new StringParameter();
			parameter.setHeader(getApiHeader());
			
			SuscripcionesDataResponse r = reportesCoreBusiness.consultaSuscripcionesNotificaciones(parameter); 
			logger.debug("consultaSuscripcionesNotificaciones r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en consultaSuscripcionesNotificacionesTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en consultaSuscripcionesNotificacionesTest:", e);
			Assert.fail("Excepcion en consultaSuscripcionesNotificacionesTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_actualizarSuscripcionesTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void actualizarSuscripcionesTest() {
		logger.debug("actualizarSuscripcionesTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_actualizarSuscripcionesTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			ActualizarSuscripcionesParameter parameter = new ActualizarSuscripcionesParameter();
			parameter.setHeader(getApiHeader());
			
			SmBaseResponse r = reportesCoreBusiness.actualizarSuscripciones(parameter); 
			logger.debug("actualizarSuscripciones r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en actualizarSuscripcionesTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en actualizarSuscripcionesTest:", e);
			Assert.fail("Excepcion en actualizarSuscripcionesTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_consultarNotificacionesTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void consultarNotificacionesTest() {
		logger.debug("consultarNotificacionesTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_consultarNotificacionesTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmBaseParameter parameter = new SmBaseParameter();
			parameter.setHeader(getApiHeader());
			
			SmpadataNotificacionListResponse r = reportesCoreBusiness.consultarNotificaciones(parameter); 
			logger.debug("consultarNotificaciones r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en consultarNotificacionesTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en consultarNotificacionesTest:", e);
			Assert.fail("Excepcion en consultarNotificacionesTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_cambiarEstadoNotificacionesTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void cambiarEstadoNotificacionesTest() {
		logger.debug("cambiarEstadoNotificacionesTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_cambiarEstadoNotificacionesTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			CambiarEstadoNotificacionesParameter parameter = new CambiarEstadoNotificacionesParameter();
			parameter.setHeader(getApiHeader());
			
			SmBaseResponse r = reportesCoreBusiness.cambiarEstadoNotificaciones(parameter); 
			logger.debug("cambiarEstadoNotificaciones r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en cambiarEstadoNotificacionesTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en cambiarEstadoNotificacionesTest:", e);
			Assert.fail("Excepcion en cambiarEstadoNotificacionesTest: "+e);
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
