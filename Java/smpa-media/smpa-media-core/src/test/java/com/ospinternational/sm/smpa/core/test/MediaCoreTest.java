package com.ospinternational.sm.smpa.core.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import org.springframework.transaction.annotation.Transactional;

import com.ospinternational.sm.smpa.core.config.MediaCoreConfig;
import com.ospinternational.sm.smpa.core.business.MediaCoreBusiness;

import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.util.date.DateTimeUtils;

import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.enums.manager.ManagerGetOptions;
import com.ospinternational.sm.api.enums.manager.ManagerSetOptions;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.parameter.manager.ManagerParameter;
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
	
	//Datos para apiHeader
	private Long userId = 1L;	
	private String source="junit";
	private String tenandId="sm";	
	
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
	public void crudArchivoTest() {
		if(logger.isDebugEnabled())logger.debug("crudArchivoTest:");
		
		try {
			SmpamedArchivoApi archivo = new SmpamedArchivoApi();	
			DataParameter<SmpamedArchivoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(archivo);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Archivo: ***
			archivo.setCodigo("ARCH1");
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = mediaCoreBusiness.saveArchivo(parameter).getData();	
			Assert.assertNotNull("save archivo:", id);
			
			archivo = mediaCoreBusiness.findArchivo(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", archivo);
			
			//prueba update		
			parameter.setData(archivo);	
			mediaCoreBusiness.saveArchivo(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = mediaCoreBusiness.countArchivo(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpamedArchivoApi> list = mediaCoreBusiness.findEntriesArchivo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesArchivo", list);
					
			listPageParameter.setFastQuery(false);
			list = mediaCoreBusiness.findEntriesArchivo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesArchivoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = mediaCoreBusiness.findEntriesArchivo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesArchivoFastQueryTrue", list);
			
			
			mediaCoreBusiness.deleteArchivo(new LongParameter(archivo.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Archivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud archivo:", e);
			Assert.assertTrue("Excepcion en crud archivo:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void createArchivoTest() {
		if(logger.isDebugEnabled())logger.debug("createArchivoTest:");
		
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
		if(logger.isDebugEnabled())logger.debug("crearArchivoTest:");
		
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
		if(logger.isDebugEnabled())logger.debug("cargaArchivoTest:");
		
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
		if(logger.isDebugEnabled())logger.debug("descargaArchivoTest:");
		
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
		if(logger.isDebugEnabled())logger.debug("descargaArchivoPublicoTest:");
		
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
	// Prueba metodos base core
	/* *******************************************************************/
	
	@Test
	@Transactional
	@Rollback(true)		
	public void testBaseMet() {
		if(logger.isDebugEnabled())logger.debug("testBaseMet:");
		
		try {
			String r = mediaCoreBusiness.smManagerGet(ManagerGetOptions.CONFIG.name());
			Assert.assertNotNull("Respuesta encontrada", r);
			
			r = mediaCoreBusiness.smManagerGet(ManagerGetOptions.STATUS.name());
			Assert.assertNotNull("Respuesta encontrada", r);			
		
			ManagerParameter smManagerSetParameter=new ManagerParameter();
			smManagerSetParameter.setAction(ManagerSetOptions.SET_VAL.name());
			Map<String, String> parameters=new HashMap<>();
			smManagerSetParameter.setParameters(parameters);
			mediaCoreBusiness.smManagerSet(smManagerSetParameter);
			
			StringParameter parameter1=new StringParameter(null, getApiHeader());
			mediaCoreBusiness.loadInitData(parameter1);
			mediaCoreBusiness.processTask(parameter1);
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:testBaseMet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertTrue(true);
		} catch (SmException e) {
			logger.error("SmExcepcion en testBaseMet:", e);
			Assert.fail("SmExcepcion en testBaseMet: "+e);
		}		
	}

	/* *******************************************************************/
	// Metodos base de pruebas unitarias
	/* *******************************************************************/
	
	private ApiHeader getApiHeader() {
		return new ApiHeader(source, userId, tenandId);
	}
	
}
