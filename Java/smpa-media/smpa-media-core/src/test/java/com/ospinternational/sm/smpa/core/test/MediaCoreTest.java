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

import com.ospinternational.sm.smpa.core.config.MediaCoreConfig;
import com.ospinternational.sm.smpa.core.business.MediaCoreBusiness;
import com.ospinternational.sm.application.security.common.SecurityUtil;

import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.exception.SmException;

import com.ospinternational.sm.smpa.core.business.MediaCoreBusiness;
import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;
import com.ospinternational.sm.smpa.api.response.media.SmpamedArchivoResponse;
import com.ospinternational.sm.smpa.api.response.media.SmpamedArchivoListResponse;
import com.ospinternational.sm.smpa.api.parameter.media.SmpamedArchivoCreateParameter;

import com.ospinternational.sm.smpa.api.parameter.media.CrearArchivoParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.api.parameter.SmUploadFileParameter;
import com.ospinternational.sm.api.parameter.SmDownloadFileParameter;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.api.response.SmFileDataResponse;
import com.ospinternational.sm.api.parameter.SmDownloadFileParameter;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.api.response.SmFileDataResponse;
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
public class MediaCoreTest 
{
		
	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	
	@Autowired
	private MediaCoreBusiness mediaCoreBusiness;
	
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
	public void createArchivoTest() {
		logger.debug("createArchivoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Archivo: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmpamedArchivoCreateParameter parameter = new SmpamedArchivoCreateParameter();
			parameter.setHeader(getApiHeader());
			//Agregar parametros para crear entidad
			
			IdResponse r = mediaCoreBusiness.createArchivo(parameter); 
			logger.debug("createArchivo r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en createArchivoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en createArchivoTest:", e);
			Assert.fail("Excepcion en createArchivoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_crearArchivoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void crearArchivoTest() {
		logger.debug("crearArchivoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_crearArchivoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			CrearArchivoParameter parameter = new CrearArchivoParameter();
			parameter.setHeader(getApiHeader());
			
			CreateItemDataResponse r = mediaCoreBusiness.crearArchivo(parameter); 
			logger.debug("crearArchivo r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en crearArchivoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en crearArchivoTest:", e);
			Assert.fail("Excepcion en crearArchivoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_cargaArchivoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void cargaArchivoTest() {
		logger.debug("cargaArchivoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_cargaArchivoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmUploadFileParameter parameter = new SmUploadFileParameter();
			parameter.setHeader(getApiHeader());
			
			SmBaseResponse r = mediaCoreBusiness.cargaArchivo(parameter); 
			logger.debug("cargaArchivo r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en cargaArchivoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en cargaArchivoTest:", e);
			Assert.fail("Excepcion en cargaArchivoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_descargaArchivoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void descargaArchivoTest() {
		logger.debug("descargaArchivoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_descargaArchivoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmDownloadFileParameter parameter = new SmDownloadFileParameter();
			parameter.setHeader(getApiHeader());
			
			SmFileDataResponse r = mediaCoreBusiness.descargaArchivo(parameter); 
			logger.debug("descargaArchivo r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en descargaArchivoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en descargaArchivoTest:", e);
			Assert.fail("Excepcion en descargaArchivoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_descargaArchivoPublicoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void descargaArchivoPublicoTest() {
		logger.debug("descargaArchivoPublicoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_descargaArchivoPublicoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmDownloadFileParameter parameter = new SmDownloadFileParameter();
			parameter.setHeader(getApiHeader());
			
			SmFileDataResponse r = mediaCoreBusiness.descargaArchivoPublico(parameter); 
			logger.debug("descargaArchivoPublico r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en descargaArchivoPublicoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en descargaArchivoPublicoTest:", e);
			Assert.fail("Excepcion en descargaArchivoPublicoTest: "+e);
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
