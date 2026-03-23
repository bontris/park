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

import com.ospinternational.sm.smpa.core.config.ParametrosCoreConfig;
import com.ospinternational.sm.smpa.core.business.ParametrosCoreBusiness;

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
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparParametroResponse;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparParametroListResponse;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;

import com.ospinternational.sm.smpa.api.data.parametros.SmpaparFestivosApi;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparFestivosResponse;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparFestivosListResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.smpa.api.parameter.parametros.CalcularAnsParameter;
import com.ospinternational.sm.api.response.LocalDateTimeResponse;
import java.time.LocalDateTime;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.time.LocalDate;
//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Pruebas unitarias del CORE
 * @author OSP International
 *
 */


@RunWith(SpringRunner.class)
@ContextConfiguration(classes={TestContextConfiguration.class})
public class ParametrosCoreTest 
{
		
	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	//Datos para apiHeader
	private Long userId = 1L;	
	private String source="junit";
	private String tenandId="sm";	
	
	@Autowired
	private ParametrosCoreBusiness parametrosCoreBusiness;
	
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
	public void crudParametroTest() {
		if(logger.isDebugEnabled())logger.debug("crudParametroTest:");
		
		try {
			SmpaparParametroApi parametro = new SmpaparParametroApi();	
			DataParameter<SmpaparParametroApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(parametro);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Parametro: ***

			parametro.setCodigo("COD1");
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = parametrosCoreBusiness.saveParametro(parameter).getData();	
			Assert.assertNotNull("save parametro:", id);
			
			parametro = parametrosCoreBusiness.findParametro(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", parametro);
			
			//prueba update		
			parameter.setData(parametro);	
			parametrosCoreBusiness.saveParametro(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = parametrosCoreBusiness.countParametro(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaparParametroApi> list = parametrosCoreBusiness.findEntriesParametro(listPageParameter).getData();
			Assert.assertNotNull("findEntriesParametro", list);
					
			listPageParameter.setFastQuery(false);
			list = parametrosCoreBusiness.findEntriesParametro(listPageParameter).getData();
			Assert.assertNotNull("findEntriesParametroFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = parametrosCoreBusiness.findEntriesParametro(listPageParameter).getData();
			Assert.assertNotNull("findEntriesParametroFastQueryTrue", list);
			
			
			parametrosCoreBusiness.deleteParametro(new LongParameter(parametro.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Parametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud parametro:", e);
			Assert.assertTrue("Excepcion en crud parametro:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void createParametroTest() {
		if(logger.isDebugEnabled())logger.debug("createParametroTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Parametro: ***


			SmpaparParametroCreateParameter parameter = new SmpaparParametroCreateParameter();
			parameter.setHeader(getApiHeader());
			//Agregar parametros para crear entidad
			parameter.setCodigo("COD1");
			parameter.setValor("12");
			
			IdResponse r = parametrosCoreBusiness.createParametro(parameter); 
			logger.debug("createParametro r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en createParametroTest:" + e);	
			Assert.fail("SmExcepcion en createParametroTest: "+e);
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en createParametroTest:", e);
			Assert.fail("Excepcion en createParametroTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudFestivosTest() {
		if(logger.isDebugEnabled())logger.debug("crudFestivosTest:");
		
		try {
			SmpaparFestivosApi festivos = new SmpaparFestivosApi();	
			DataParameter<SmpaparFestivosApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(festivos);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Festivos: ***

			festivos.setFecha(LocalDate.of(2023, 5, 30));
			festivos.setDescripcion("festivo1");
			festivos.setCodigo("FESTI1-2023");

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = parametrosCoreBusiness.saveFestivos(parameter).getData();	
			Assert.assertNotNull("save festivos:", id);
			
			festivos = parametrosCoreBusiness.findFestivos(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", festivos);
			
			//prueba update		
			parameter.setData(festivos);	
			parametrosCoreBusiness.saveFestivos(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = parametrosCoreBusiness.countFestivos(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaparFestivosApi> list = parametrosCoreBusiness.findEntriesFestivos(listPageParameter).getData();
			Assert.assertNotNull("findEntriesFestivos", list);
					
			listPageParameter.setFastQuery(false);
			list = parametrosCoreBusiness.findEntriesFestivos(listPageParameter).getData();
			Assert.assertNotNull("findEntriesFestivosFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = parametrosCoreBusiness.findEntriesFestivos(listPageParameter).getData();
			Assert.assertNotNull("findEntriesFestivosFastQueryTrue", list);
			
			
			parametrosCoreBusiness.deleteFestivos(new LongParameter(festivos.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Festivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud festivos:", e);
			Assert.assertTrue("Excepcion en crud festivos:", false);
		}
	}	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getValorParametroByCodigoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getValorParametroByCodigoTest() {
		if(logger.isDebugEnabled())logger.debug("getValorParametroByCodigoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getValorParametroByCodigoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			StringParameter parameter = new StringParameter();
			parameter.setHeader(getApiHeader());
			
			StringResponse r = parametrosCoreBusiness.getValorParametroByCodigo(parameter); 
			logger.debug("getValorParametroByCodigo r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en getValorParametroByCodigoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getValorParametroByCodigoTest:", e);
			Assert.fail("Excepcion en getValorParametroByCodigoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_calcularAnsTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void calcularAnsTest() {
		if(logger.isDebugEnabled())logger.debug("calcularAnsTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_calcularAnsTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			CalcularAnsParameter parameter = new CalcularAnsParameter();
			parameter.setHeader(getApiHeader());
			
			LocalDateTimeResponse r = parametrosCoreBusiness.calcularAns(parameter); 
			if(logger.isDebugEnabled())logger.debug("calcularAns r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en calcularAnsTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en calcularAnsTest:", e);
			Assert.fail("Excepcion en calcularAnsTest: "+e);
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
			String r = parametrosCoreBusiness.smManagerGet(ManagerGetOptions.CONFIG.name());
			Assert.assertNotNull("Respuesta encontrada", r);
			
			r = parametrosCoreBusiness.smManagerGet(ManagerGetOptions.STATUS.name());
			Assert.assertNotNull("Respuesta encontrada", r);			
		
			ManagerParameter smManagerSetParameter=new ManagerParameter();
			smManagerSetParameter.setAction(ManagerSetOptions.SET_VAL.name());
			Map<String, String> parameters=new HashMap<>();
			smManagerSetParameter.setParameters(parameters);
			parametrosCoreBusiness.smManagerSet(smManagerSetParameter);
			
			StringParameter parameter1=new StringParameter(null, getApiHeader());
			parametrosCoreBusiness.loadInitData(parameter1);
			parametrosCoreBusiness.processTask(parameter1);
			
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
