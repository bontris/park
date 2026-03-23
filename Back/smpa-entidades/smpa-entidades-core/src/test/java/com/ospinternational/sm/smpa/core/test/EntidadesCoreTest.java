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

import com.ospinternational.sm.smpa.core.config.EntidadesCoreConfig;
import com.ospinternational.sm.smpa.core.business.EntidadesCoreBusiness;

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
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentEntidadResponse;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentEntidadListResponse;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoListResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoResponse;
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
	
	//Datos para apiHeader
	private Long userId = 1L;	
	private String source="junit";
	private String tenandId="sm";	
	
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
	public void crudEntidadTest() {
		if(logger.isDebugEnabled())logger.debug("crudEntidadTest:");
		
		try {
			SmpaentEntidadApi entidad = new SmpaentEntidadApi();	
			DataParameter<SmpaentEntidadApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(entidad);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Entidad: ***
			entidad.setCodigo("ENTIDAD1");
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = entidadesCoreBusiness.saveEntidad(parameter).getData();	
			Assert.assertNotNull("save entidad:", id);
			
			entidad = entidadesCoreBusiness.findEntidad(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", entidad);
			
			//prueba update		
			parameter.setData(entidad);	
			entidadesCoreBusiness.saveEntidad(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = entidadesCoreBusiness.countEntidad(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaentEntidadApi> list = entidadesCoreBusiness.findEntriesEntidad(listPageParameter).getData();
			Assert.assertNotNull("findEntriesEntidad", list);
					
			listPageParameter.setFastQuery(false);
			list = entidadesCoreBusiness.findEntriesEntidad(listPageParameter).getData();
			Assert.assertNotNull("findEntriesEntidadFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = entidadesCoreBusiness.findEntriesEntidad(listPageParameter).getData();
			Assert.assertNotNull("findEntriesEntidadFastQueryTrue", list);
			
			
			entidadesCoreBusiness.deleteEntidad(new LongParameter(entidad.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud entidad:", e);
			Assert.assertTrue("Excepcion en crud entidad:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void createEntidadTest() {
		if(logger.isDebugEnabled())logger.debug("createEntidadTest:");
		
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
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("crudVehiculoTest:");
		
		try {
			SmpaentVehiculoApi vehiculo = new SmpaentVehiculoApi();	
			DataParameter<SmpaentVehiculoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(vehiculo);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Vehiculo: ***
			vehiculo.setPlaca("PLACA1");
			vehiculo.setMarca("MARCA1");
			vehiculo.setSerie("SERIE1");
			
			SmpaentEntidadApi entidad = new SmpaentEntidadApi();	
			DataParameter<SmpaentEntidadApi> parameter2 = new DataParameter<SmpaentEntidadApi>();
			parameter2.setHeader(getApiHeader());
			parameter2.setData(entidad);	
			entidad.setCodigo("ENTIDAD1");
			Long id2 = entidadesCoreBusiness.saveEntidad(parameter2).getData();	
			Assert.assertNotNull("save entidad:", id2);			
			entidad = entidadesCoreBusiness.findEntidad(new LongParameter(id2, getApiHeader())).getData();	
			vehiculo.setEntidad(entidad);
			
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = entidadesCoreBusiness.saveVehiculo(parameter).getData();	
			Assert.assertNotNull("save vehiculo:", id);
			
			vehiculo = entidadesCoreBusiness.findVehiculo(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", vehiculo);
			
			//prueba update		
			parameter.setData(vehiculo);	
			entidadesCoreBusiness.saveVehiculo(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = entidadesCoreBusiness.countVehiculo(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaentVehiculoApi> list = entidadesCoreBusiness.findEntriesVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesVehiculo", list);
					
			listPageParameter.setFastQuery(false);
			list = entidadesCoreBusiness.findEntriesVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesVehiculoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = entidadesCoreBusiness.findEntriesVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesVehiculoFastQueryTrue", list);
			
			
			entidadesCoreBusiness.deleteVehiculo(new LongParameter(vehiculo.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Vehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud vehiculo:", e);
			Assert.assertTrue("Excepcion en crud vehiculo:", false);
		}
	}	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getVehiculoPorPlacaTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getVehiculoPorPlacaTest() {
		if(logger.isDebugEnabled())logger.debug("getVehiculoPorPlacaTest:");
		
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
	// Prueba metodos base core
	/* *******************************************************************/
	
	@Test
	@Transactional
	@Rollback(true)		
	public void testBaseMet() {
		if(logger.isDebugEnabled())logger.debug("testBaseMet:");
		
		try {
			String r = entidadesCoreBusiness.smManagerGet(ManagerGetOptions.CONFIG.name());
			Assert.assertNotNull("Respuesta encontrada", r);
			
			r = entidadesCoreBusiness.smManagerGet(ManagerGetOptions.STATUS.name());
			Assert.assertNotNull("Respuesta encontrada", r);			
		
			ManagerParameter smManagerSetParameter=new ManagerParameter();
			smManagerSetParameter.setAction(ManagerSetOptions.SET_VAL.name());
			Map<String, String> parameters=new HashMap<>();
			smManagerSetParameter.setParameters(parameters);
			entidadesCoreBusiness.smManagerSet(smManagerSetParameter);
			
			StringParameter parameter1=new StringParameter(null, getApiHeader());
			entidadesCoreBusiness.loadInitData(parameter1);
			entidadesCoreBusiness.processTask(parameter1);
			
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
