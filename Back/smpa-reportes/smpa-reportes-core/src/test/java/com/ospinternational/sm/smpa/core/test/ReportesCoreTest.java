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

import com.ospinternational.sm.smpa.core.config.ReportesCoreConfig;
import com.ospinternational.sm.smpa.core.business.ReportesCoreBusiness;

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
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataReportesApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataReportesResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataReportesListResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionesData;
import com.ospinternational.sm.smpa.api.response.reportes.SuscripcionesDataResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.ActualizarSuscripcionesParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionListResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.CambiarEstadoNotificacionesParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.GenerarReporteParameter;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.GenerarReporteData;
import com.ospinternational.sm.smpa.api.response.reportes.GenerarReporteDataResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.EnviarNotificacionEmailParameter;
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
	
	//Datos para apiHeader
	private Long userId = 1L;	
	private String source="junit";
	private String tenandId="sm";	
	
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
	public void crudTemaTest() {
		if(logger.isDebugEnabled())logger.debug("crudTemaTest:");
		
		try {
			SmpadataTemaApi tema = new SmpadataTemaApi();	
			DataParameter<SmpadataTemaApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(tema);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Tema: ***
			tema.setCodigo("TEMA1");
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = reportesCoreBusiness.saveTema(parameter).getData();	
			Assert.assertNotNull("save tema:", id);
			
			tema = reportesCoreBusiness.findTema(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", tema);
			
			//prueba update		
			parameter.setData(tema);	
			reportesCoreBusiness.saveTema(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = reportesCoreBusiness.countTema(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpadataTemaApi> list = reportesCoreBusiness.findEntriesTema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTema", list);
					
			listPageParameter.setFastQuery(false);
			list = reportesCoreBusiness.findEntriesTema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTemaFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = reportesCoreBusiness.findEntriesTema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTemaFastQueryTrue", list);
			
			
			reportesCoreBusiness.deleteTema(new LongParameter(tema.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud tema:", e);
			Assert.assertTrue("Excepcion en crud tema:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void createTemaTest() {
		if(logger.isDebugEnabled())logger.debug("createTemaTest:");
		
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
	public void findEntriesSuscripcionTemaTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesSuscripcionTemaTest:");
		
		try {
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = reportesCoreBusiness.countSuscripcionTema(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpadataSuscripcionTemaApi> list = reportesCoreBusiness.findEntriesSuscripcionTema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSuscripcionTema", list);
					
			listPageParameter.setFastQuery(false);
			list = reportesCoreBusiness.findEntriesSuscripcionTema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSuscripcionTemaFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = reportesCoreBusiness.findEntriesSuscripcionTema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSuscripcionTemaFastQueryTrue", list);
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertTrue("Consultas OK", true);	
		} catch (Exception e) {
			logger.error("SmException findEntriesSuscripcionTema "+e);
			Assert.assertTrue("Falla findEntriesSuscripcionTema:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudMensajeTest() {
		if(logger.isDebugEnabled())logger.debug("crudMensajeTest:");
		
		try {
			SmpadataMensajeApi mensaje = new SmpadataMensajeApi();	
			DataParameter<SmpadataMensajeApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(mensaje);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Mensaje: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = reportesCoreBusiness.saveMensaje(parameter).getData();	
			Assert.assertNotNull("save mensaje:", id);
			
			mensaje = reportesCoreBusiness.findMensaje(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", mensaje);
			
			//prueba update		
			parameter.setData(mensaje);	
			reportesCoreBusiness.saveMensaje(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = reportesCoreBusiness.countMensaje(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpadataMensajeApi> list = reportesCoreBusiness.findEntriesMensaje(listPageParameter).getData();
			Assert.assertNotNull("findEntriesMensaje", list);
					
			listPageParameter.setFastQuery(false);
			list = reportesCoreBusiness.findEntriesMensaje(listPageParameter).getData();
			Assert.assertNotNull("findEntriesMensajeFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = reportesCoreBusiness.findEntriesMensaje(listPageParameter).getData();
			Assert.assertNotNull("findEntriesMensajeFastQueryTrue", list);
			
			
			reportesCoreBusiness.deleteMensaje(new LongParameter(mensaje.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Mensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud mensaje:", e);
			Assert.assertTrue("Excepcion en crud mensaje:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void createMensajeTest() {
		if(logger.isDebugEnabled())logger.debug("createMensajeTest:");
		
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
	

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesNotificacionTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesNotificacionTest:");
		
		try {
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = reportesCoreBusiness.countNotificacion(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpadataNotificacionApi> list = reportesCoreBusiness.findEntriesNotificacion(listPageParameter).getData();
			Assert.assertNotNull("findEntriesNotificacion", list);
					
			listPageParameter.setFastQuery(false);
			list = reportesCoreBusiness.findEntriesNotificacion(listPageParameter).getData();
			Assert.assertNotNull("findEntriesNotificacionFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = reportesCoreBusiness.findEntriesNotificacion(listPageParameter).getData();
			Assert.assertNotNull("findEntriesNotificacionFastQueryTrue", list);
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertTrue("Consultas OK", true);	
		} catch (Exception e) {
			logger.error("SmException findEntriesNotificacion "+e);
			Assert.assertTrue("Falla findEntriesNotificacion:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesReportesTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesReportesTest:");
		
		try {
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = reportesCoreBusiness.countReportes(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpadataReportesApi> list = reportesCoreBusiness.findEntriesReportes(listPageParameter).getData();
			Assert.assertNotNull("findEntriesReportes", list);
					
			listPageParameter.setFastQuery(false);
			list = reportesCoreBusiness.findEntriesReportes(listPageParameter).getData();
			Assert.assertNotNull("findEntriesReportesFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = reportesCoreBusiness.findEntriesReportes(listPageParameter).getData();
			Assert.assertNotNull("findEntriesReportesFastQueryTrue", list);
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Reportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertTrue("Consultas OK", true);	
		} catch (Exception e) {
			logger.error("SmException findEntriesReportes "+e);
			Assert.assertTrue("Falla findEntriesReportes:", false);
		}
	}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_consultaSuscripcionesNotificacionesTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void consultaSuscripcionesNotificacionesTest() {
		if(logger.isDebugEnabled())logger.debug("consultaSuscripcionesNotificacionesTest:");
		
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
		if(logger.isDebugEnabled())logger.debug("actualizarSuscripcionesTest:");
		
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
		if(logger.isDebugEnabled())logger.debug("consultarNotificacionesTest:");
		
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
		if(logger.isDebugEnabled())logger.debug("cambiarEstadoNotificacionesTest:");
		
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
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_generarReporteTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void generarReporteTest() {
		if(logger.isDebugEnabled())logger.debug("generarReporteTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_generarReporteTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			GenerarReporteParameter parameter = new GenerarReporteParameter();
			parameter.setHeader(getApiHeader());
			
			GenerarReporteDataResponse r = reportesCoreBusiness.generarReporte(parameter); 
			logger.debug("generarReporte r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en generarReporteTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en generarReporteTest:", e);
			Assert.fail("Excepcion en generarReporteTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_enviarNotificacionEmailTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void enviarNotificacionEmailTest() {
		if(logger.isDebugEnabled())logger.debug("enviarNotificacionEmailTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_enviarNotificacionEmailTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			EnviarNotificacionEmailParameter parameter = new EnviarNotificacionEmailParameter();
			parameter.setHeader(getApiHeader());
			
			SmBaseResponse r = reportesCoreBusiness.enviarNotificacionEmail(parameter); 
			if(logger.isDebugEnabled())logger.debug("enviarNotificacionEmail r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en enviarNotificacionEmailTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en enviarNotificacionEmailTest:", e);
			Assert.fail("Excepcion en enviarNotificacionEmailTest: "+e);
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
			String r = reportesCoreBusiness.smManagerGet(ManagerGetOptions.CONFIG.name());
			Assert.assertNotNull("Respuesta encontrada", r);
			
			r = reportesCoreBusiness.smManagerGet(ManagerGetOptions.STATUS.name());
			Assert.assertNotNull("Respuesta encontrada", r);			
		
			ManagerParameter smManagerSetParameter=new ManagerParameter();
			smManagerSetParameter.setAction(ManagerSetOptions.SET_VAL.name());
			Map<String, String> parameters=new HashMap<>();
			smManagerSetParameter.setParameters(parameters);
			reportesCoreBusiness.smManagerSet(smManagerSetParameter);
			
			StringParameter parameter1=new StringParameter(null, getApiHeader());
			reportesCoreBusiness.loadInitData(parameter1);
			reportesCoreBusiness.processTask(parameter1);
			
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
