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

import com.ospinternational.sm.smpa.core.config.RepuestosCoreConfig;
import com.ospinternational.sm.smpa.core.business.RepuestosCoreBusiness;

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
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepCategoriaTallerApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepCategoriaTallerResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepCategoriaTallerListResponse;
import com.ospinternational.sm.smpa.api.parameter.repuestos.SmparepCategoriaTallerCreateParameter;

import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoListResponse;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.api.response.IntegerResponse;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioListResponse;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.api.response.IntegerResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioResponse;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarSeriesPorMarcaParameter;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieListResponse;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarSubsistemaPorSistemaParameter;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaListResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoResponse;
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
public class RepuestosCoreTest 
{
		
	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	//Datos para apiHeader
	private Long userId = 1L;	
	private String source="junit";
	private String tenandId="sm";	
	
	@Autowired
	private RepuestosCoreBusiness repuestosCoreBusiness;
	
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
	public void crudSistemaTest() {
		if(logger.isDebugEnabled())logger.debug("crudSistemaTest:");
		
		try {
			SmparepSistemaApi sistema = new SmparepSistemaApi();	
			DataParameter<SmparepSistemaApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(sistema);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Sistema: ***
			sistema.setCodigo("SISTEMA1");

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = repuestosCoreBusiness.saveSistema(parameter).getData();	
			Assert.assertNotNull("save sistema:", id);
			
			sistema = repuestosCoreBusiness.findSistema(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", sistema);
			
			//prueba update		
			parameter.setData(sistema);	
			repuestosCoreBusiness.saveSistema(parameter);
																
			List<SmparepSistemaApi> listFindAll = repuestosCoreBusiness.findAllSistema(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = repuestosCoreBusiness.countSistema(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmparepSistemaApi> list = repuestosCoreBusiness.findEntriesSistema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSistema", list);
					
			listPageParameter.setFastQuery(false);
			list = repuestosCoreBusiness.findEntriesSistema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSistemaFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = repuestosCoreBusiness.findEntriesSistema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSistemaFastQueryTrue", list);
			
			
			repuestosCoreBusiness.deleteSistema(new LongParameter(sistema.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Sistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud sistema:", e);
			Assert.assertTrue("Excepcion en crud sistema:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudSubsistemaTest() {
		if(logger.isDebugEnabled())logger.debug("crudSubsistemaTest:");
		
		try {
			SmparepSubsistemaApi subsistema = new SmparepSubsistemaApi();	
			DataParameter<SmparepSubsistemaApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(subsistema);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Subsistema: ***
			subsistema.setCodigo("SUBSISTEMA1");

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = repuestosCoreBusiness.saveSubsistema(parameter).getData();	
			Assert.assertNotNull("save subsistema:", id);
			
			subsistema = repuestosCoreBusiness.findSubsistema(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", subsistema);
			
			//prueba update		
			parameter.setData(subsistema);	
			repuestosCoreBusiness.saveSubsistema(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = repuestosCoreBusiness.countSubsistema(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmparepSubsistemaApi> list = repuestosCoreBusiness.findEntriesSubsistema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSubsistema", list);
					
			listPageParameter.setFastQuery(false);
			list = repuestosCoreBusiness.findEntriesSubsistema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSubsistemaFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = repuestosCoreBusiness.findEntriesSubsistema(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSubsistemaFastQueryTrue", list);
			
			
			repuestosCoreBusiness.deleteSubsistema(new LongParameter(subsistema.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Subsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud subsistema:", e);
			Assert.assertTrue("Excepcion en crud subsistema:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudTipoRepuestoTest() {
		if(logger.isDebugEnabled())logger.debug("crudTipoRepuestoTest:");
		
		try {
			SmparepTipoRepuestoApi tipoRepuesto = new SmparepTipoRepuestoApi();	
			DataParameter<SmparepTipoRepuestoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(tipoRepuesto);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_TipoRepuesto: ***
			tipoRepuesto.setCodigo("TIPO1");

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = repuestosCoreBusiness.saveTipoRepuesto(parameter).getData();	
			Assert.assertNotNull("save tipoRepuesto:", id);
			
			tipoRepuesto = repuestosCoreBusiness.findTipoRepuesto(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", tipoRepuesto);
			
			//prueba update		
			parameter.setData(tipoRepuesto);	
			repuestosCoreBusiness.saveTipoRepuesto(parameter);
																
			List<SmparepTipoRepuestoApi> listFindAll = repuestosCoreBusiness.findAllTipoRepuesto(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = repuestosCoreBusiness.countTipoRepuesto(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmparepTipoRepuestoApi> list = repuestosCoreBusiness.findEntriesTipoRepuesto(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTipoRepuesto", list);
					
			listPageParameter.setFastQuery(false);
			list = repuestosCoreBusiness.findEntriesTipoRepuesto(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTipoRepuestoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = repuestosCoreBusiness.findEntriesTipoRepuesto(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTipoRepuestoFastQueryTrue", list);
			
			
			repuestosCoreBusiness.deleteTipoRepuesto(new LongParameter(tipoRepuesto.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_TipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud tipoRepuesto:", e);
			Assert.assertTrue("Excepcion en crud tipoRepuesto:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudCategoriaTallerTest() {
		if(logger.isDebugEnabled())logger.debug("crudCategoriaTallerTest:");
		
		try {
			SmparepCategoriaTallerApi categoriaTaller = new SmparepCategoriaTallerApi();	
			DataParameter<SmparepCategoriaTallerApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(categoriaTaller);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_CategoriaTaller: ***
			categoriaTaller.setCodigo("CATTALLER1");

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = repuestosCoreBusiness.saveCategoriaTaller(parameter).getData();	
			Assert.assertNotNull("save categoriaTaller:", id);
			
			categoriaTaller = repuestosCoreBusiness.findCategoriaTaller(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", categoriaTaller);
			
			//prueba update		
			parameter.setData(categoriaTaller);	
			repuestosCoreBusiness.saveCategoriaTaller(parameter);
																
			List<SmparepCategoriaTallerApi> listFindAll = repuestosCoreBusiness.findAllCategoriaTaller(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = repuestosCoreBusiness.countCategoriaTaller(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmparepCategoriaTallerApi> list = repuestosCoreBusiness.findEntriesCategoriaTaller(listPageParameter).getData();
			Assert.assertNotNull("findEntriesCategoriaTaller", list);
					
			listPageParameter.setFastQuery(false);
			list = repuestosCoreBusiness.findEntriesCategoriaTaller(listPageParameter).getData();
			Assert.assertNotNull("findEntriesCategoriaTallerFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = repuestosCoreBusiness.findEntriesCategoriaTaller(listPageParameter).getData();
			Assert.assertNotNull("findEntriesCategoriaTallerFastQueryTrue", list);
			
			
			repuestosCoreBusiness.deleteCategoriaTaller(new LongParameter(categoriaTaller.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_CategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud categoriaTaller:", e);
			Assert.assertTrue("Excepcion en crud categoriaTaller:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void createCategoriaTallerTest() {
		if(logger.isDebugEnabled())logger.debug("createCategoriaTallerTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_CategoriaTaller: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmparepCategoriaTallerCreateParameter parameter = new SmparepCategoriaTallerCreateParameter();
			parameter.setHeader(getApiHeader());
			//Agregar parametros para crear entidad
			
			IdResponse r = repuestosCoreBusiness.createCategoriaTaller(parameter); 
			if(logger.isDebugEnabled())logger.debug("createCategoriaTaller r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en createCategoriaTallerTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en createCategoriaTallerTest:", e);
			Assert.fail("Excepcion en createCategoriaTallerTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudMarcaTest() {
		if(logger.isDebugEnabled())logger.debug("crudMarcaTest:");
		
		try {
			SmparepMarcaApi marca = new SmparepMarcaApi();	
			DataParameter<SmparepMarcaApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(marca);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Marca: ***
			marca.setCodigo("MARCA1");
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = repuestosCoreBusiness.saveMarca(parameter).getData();	
			Assert.assertNotNull("save marca:", id);
			
			marca = repuestosCoreBusiness.findMarca(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", marca);
			
			//prueba update		
			parameter.setData(marca);	
			repuestosCoreBusiness.saveMarca(parameter);
																
			List<SmparepMarcaApi> listFindAll = repuestosCoreBusiness.findAllMarca(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = repuestosCoreBusiness.countMarca(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmparepMarcaApi> list = repuestosCoreBusiness.findEntriesMarca(listPageParameter).getData();
			Assert.assertNotNull("findEntriesMarca", list);
					
			listPageParameter.setFastQuery(false);
			list = repuestosCoreBusiness.findEntriesMarca(listPageParameter).getData();
			Assert.assertNotNull("findEntriesMarcaFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = repuestosCoreBusiness.findEntriesMarca(listPageParameter).getData();
			Assert.assertNotNull("findEntriesMarcaFastQueryTrue", list);
			
			
			repuestosCoreBusiness.deleteMarca(new LongParameter(marca.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Marca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud marca:", e);
			Assert.assertTrue("Excepcion en crud marca:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudSerieTest() {
		if(logger.isDebugEnabled())logger.debug("crudSerieTest:");
		
		try {
			SmparepSerieApi serie = new SmparepSerieApi();	
			DataParameter<SmparepSerieApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(serie);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Serie: ***
			serie.setCodigo("SERIE1");
			
			SmparepMarcaApi marca = new SmparepMarcaApi();	
			DataParameter<SmparepMarcaApi> parameter2 = new DataParameter<SmparepMarcaApi>();
			parameter2.setHeader(getApiHeader());
			parameter2.setData(marca);	
			marca.setCodigo("MARCA1");
			Long id2 = repuestosCoreBusiness.saveMarca(parameter2).getData();
			marca = repuestosCoreBusiness.findMarca(new LongParameter(id2, getApiHeader())).getData();
			
			serie.setMarca(marca);
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = repuestosCoreBusiness.saveSerie(parameter).getData();	
			Assert.assertNotNull("save serie:", id);
			
			serie = repuestosCoreBusiness.findSerie(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", serie);
			
			//prueba update		
			parameter.setData(serie);	
			repuestosCoreBusiness.saveSerie(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = repuestosCoreBusiness.countSerie(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmparepSerieApi> list = repuestosCoreBusiness.findEntriesSerie(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSerie", list);
					
			listPageParameter.setFastQuery(false);
			list = repuestosCoreBusiness.findEntriesSerie(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSerieFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = repuestosCoreBusiness.findEntriesSerie(listPageParameter).getData();
			Assert.assertNotNull("findEntriesSerieFastQueryTrue", list);
			
			
			repuestosCoreBusiness.deleteSerie(new LongParameter(serie.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Serie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud serie:", e);
			Assert.assertTrue("Excepcion en crud serie:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudTipoVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("crudTipoVehiculoTest:");
		
		try {
			SmparepTipoVehiculoApi tipoVehiculo = new SmparepTipoVehiculoApi();	
			DataParameter<SmparepTipoVehiculoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(tipoVehiculo);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_TipoVehiculo: ***
			tipoVehiculo.setCodigo("tipo1");
			
			SmparepSerieApi serie = new SmparepSerieApi();	
			DataParameter<SmparepSerieApi> parameter3 = new DataParameter<SmparepSerieApi>();
			parameter3.setHeader(getApiHeader());
			parameter3.setData(serie);	
			serie.setCodigo("SERIE1");
			
			SmparepMarcaApi marca = new SmparepMarcaApi();	
			DataParameter<SmparepMarcaApi> parameter2 = new DataParameter<SmparepMarcaApi>();
			parameter2.setHeader(getApiHeader());
			parameter2.setData(marca);	
			marca.setCodigo("MARCA1");
			Long id2 = repuestosCoreBusiness.saveMarca(parameter2).getData();
			marca = repuestosCoreBusiness.findMarca(new LongParameter(id2, getApiHeader())).getData();
			
			serie.setMarca(marca);
			Long id3 = repuestosCoreBusiness.saveSerie(parameter3).getData();	
			Assert.assertNotNull("save serie:", id3);
			
			serie = repuestosCoreBusiness.findSerie(new LongParameter(id3, getApiHeader())).getData();		
			
			tipoVehiculo.setMarca(marca);
			tipoVehiculo.setSerie(serie);

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = repuestosCoreBusiness.saveTipoVehiculo(parameter).getData();	
			Assert.assertNotNull("save tipoVehiculo:", id);
			
			tipoVehiculo = repuestosCoreBusiness.findTipoVehiculo(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", tipoVehiculo);
			
			//prueba update		
			parameter.setData(tipoVehiculo);	
			repuestosCoreBusiness.saveTipoVehiculo(parameter);
																
			List<SmparepTipoVehiculoApi> listFindAll = repuestosCoreBusiness.findAllTipoVehiculo(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = repuestosCoreBusiness.countTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmparepTipoVehiculoApi> list = repuestosCoreBusiness.findEntriesTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTipoVehiculo", list);
					
			listPageParameter.setFastQuery(false);
			list = repuestosCoreBusiness.findEntriesTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTipoVehiculoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = repuestosCoreBusiness.findEntriesTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTipoVehiculoFastQueryTrue", list);
			
			
			repuestosCoreBusiness.deleteTipoVehiculo(new LongParameter(tipoVehiculo.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_TipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud tipoVehiculo:", e);
			Assert.assertTrue("Excepcion en crud tipoVehiculo:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudRepuestoTest() {
		if(logger.isDebugEnabled())logger.debug("crudRepuestoTest:");
		
		try {
			SmparepRepuestoApi repuesto = new SmparepRepuestoApi();	
			DataParameter<SmparepRepuestoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(repuesto);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Repuesto: ***
			repuesto.setCodigo("REP1");
			
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = repuestosCoreBusiness.saveRepuesto(parameter).getData();	
			Assert.assertNotNull("save repuesto:", id);
			
			repuesto = repuestosCoreBusiness.findRepuesto(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", repuesto);
			
			//prueba update		
			parameter.setData(repuesto);	
			repuestosCoreBusiness.saveRepuesto(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = repuestosCoreBusiness.countRepuesto(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmparepRepuestoApi> list = repuestosCoreBusiness.findEntriesRepuesto(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRepuesto", list);
					
			listPageParameter.setFastQuery(false);
			list = repuestosCoreBusiness.findEntriesRepuesto(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRepuestoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = repuestosCoreBusiness.findEntriesRepuesto(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRepuestoFastQueryTrue", list);
			
			
			repuestosCoreBusiness.deleteRepuesto(new LongParameter(repuesto.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Repuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud repuesto:", e);
			Assert.assertTrue("Excepcion en crud repuesto:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudRepuestosPorTipoVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("crudRepuestosPorTipoVehiculoTest:");
		
		try {
			SmparepRepuestosPorTipoVehiculoApi repuestosPorTipoVehiculo = new SmparepRepuestosPorTipoVehiculoApi();	
			DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(repuestosPorTipoVehiculo);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_RepuestosPorTipoVehiculo: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = repuestosCoreBusiness.saveRepuestosPorTipoVehiculo(parameter).getData();	
			Assert.assertNotNull("save repuestosPorTipoVehiculo:", id);
			
			repuestosPorTipoVehiculo = repuestosCoreBusiness.findRepuestosPorTipoVehiculo(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", repuestosPorTipoVehiculo);
			
			//prueba update		
			parameter.setData(repuestosPorTipoVehiculo);	
			repuestosCoreBusiness.saveRepuestosPorTipoVehiculo(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = repuestosCoreBusiness.countRepuestosPorTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmparepRepuestosPorTipoVehiculoApi> list = repuestosCoreBusiness.findEntriesRepuestosPorTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRepuestosPorTipoVehiculo", list);
					
			listPageParameter.setFastQuery(false);
			list = repuestosCoreBusiness.findEntriesRepuestosPorTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRepuestosPorTipoVehiculoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = repuestosCoreBusiness.findEntriesRepuestosPorTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRepuestosPorTipoVehiculoFastQueryTrue", list);
			
			
			repuestosCoreBusiness.deleteRepuestosPorTipoVehiculo(new LongParameter(repuestosPorTipoVehiculo.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_RepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud repuestosPorTipoVehiculo:", e);
			Assert.assertTrue("Excepcion en crud repuestosPorTipoVehiculo:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudServicioTest() {
		if(logger.isDebugEnabled())logger.debug("crudServicioTest:");
		
		try {
			SmparepServicioApi servicio = new SmparepServicioApi();	
			DataParameter<SmparepServicioApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(servicio);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Servicio: ***

			//TODO Completar asigancion campos para pruebas unitarias
			servicio.setCodigo("COD1");
			servicio.setPrecio(1000.0);
			servicio.setPorcentajeIva(19.0);
			servicio.setAprobado(false);
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = repuestosCoreBusiness.saveServicio(parameter).getData();	
			Assert.assertNotNull("save servicio:", id);
			
			servicio = repuestosCoreBusiness.findServicio(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", servicio);
			
			//prueba update		
			parameter.setData(servicio);	
			repuestosCoreBusiness.saveServicio(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = repuestosCoreBusiness.countServicio(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmparepServicioApi> list = repuestosCoreBusiness.findEntriesServicio(listPageParameter).getData();
			Assert.assertNotNull("findEntriesServicio", list);
					
			listPageParameter.setFastQuery(false);
			list = repuestosCoreBusiness.findEntriesServicio(listPageParameter).getData();
			Assert.assertNotNull("findEntriesServicioFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = repuestosCoreBusiness.findEntriesServicio(listPageParameter).getData();
			Assert.assertNotNull("findEntriesServicioFastQueryTrue", list);
			
			
			repuestosCoreBusiness.deleteServicio(new LongParameter(servicio.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Servicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud servicio:", e);
			Assert.assertTrue("Excepcion en crud servicio:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudServiciosPorTipoVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("crudServiciosPorTipoVehiculoTest:");
		
		try {
			SmparepServiciosPorTipoVehiculoApi serviciosPorTipoVehiculo = new SmparepServiciosPorTipoVehiculoApi();	
			DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(serviciosPorTipoVehiculo);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_ServiciosPorTipoVehiculo: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = repuestosCoreBusiness.saveServiciosPorTipoVehiculo(parameter).getData();	
			Assert.assertNotNull("save serviciosPorTipoVehiculo:", id);
			
			serviciosPorTipoVehiculo = repuestosCoreBusiness.findServiciosPorTipoVehiculo(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", serviciosPorTipoVehiculo);
			
			//prueba update		
			parameter.setData(serviciosPorTipoVehiculo);	
			repuestosCoreBusiness.saveServiciosPorTipoVehiculo(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = repuestosCoreBusiness.countServiciosPorTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmparepServiciosPorTipoVehiculoApi> list = repuestosCoreBusiness.findEntriesServiciosPorTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesServiciosPorTipoVehiculo", list);
					
			listPageParameter.setFastQuery(false);
			list = repuestosCoreBusiness.findEntriesServiciosPorTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesServiciosPorTipoVehiculoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = repuestosCoreBusiness.findEntriesServiciosPorTipoVehiculo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesServiciosPorTipoVehiculoFastQueryTrue", list);
			
			
			repuestosCoreBusiness.deleteServiciosPorTipoVehiculo(new LongParameter(serviciosPorTipoVehiculo.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_ServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud serviciosPorTipoVehiculo:", e);
			Assert.assertTrue("Excepcion en crud serviciosPorTipoVehiculo:", false);
		}
	}	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_buscarRepuestoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void buscarRepuestoTest() {
		if(logger.isDebugEnabled())logger.debug("buscarRepuestoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_buscarRepuestoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			BuscarRepuestoParameter parameter = new BuscarRepuestoParameter();
			parameter.setHeader(getApiHeader());
			
			SmparepRepuestoListResponse r = repuestosCoreBusiness.buscarRepuesto(parameter); 
			logger.debug("buscarRepuesto r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en buscarRepuestoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en buscarRepuestoTest:", e);
			Assert.fail("Excepcion en buscarRepuestoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_countBuscarRepuestoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void countBuscarRepuestoTest() {
		if(logger.isDebugEnabled())logger.debug("countBuscarRepuestoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_countBuscarRepuestoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			BuscarRepuestoParameter parameter = new BuscarRepuestoParameter();
			parameter.setHeader(getApiHeader());
			
			IntegerResponse r = repuestosCoreBusiness.countBuscarRepuesto(parameter); 
			logger.debug("countBuscarRepuesto r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en countBuscarRepuestoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en countBuscarRepuestoTest:", e);
			Assert.fail("Excepcion en countBuscarRepuestoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_buscarServicioTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void buscarServicioTest() {
		if(logger.isDebugEnabled())logger.debug("buscarServicioTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_buscarServicioTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			BuscarServicioParameter parameter = new BuscarServicioParameter();
			parameter.setHeader(getApiHeader());
			
			SmparepServicioListResponse r = repuestosCoreBusiness.buscarServicio(parameter); 
			logger.debug("buscarServicio r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en buscarServicioTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en buscarServicioTest:", e);
			Assert.fail("Excepcion en buscarServicioTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_countBuscarServicioTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void countBuscarServicioTest() {
		if(logger.isDebugEnabled())logger.debug("countBuscarServicioTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_countBuscarServicioTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			BuscarServicioParameter parameter = new BuscarServicioParameter();
			parameter.setHeader(getApiHeader());
			
			IntegerResponse r = repuestosCoreBusiness.countBuscarServicio(parameter); 
			logger.debug("countBuscarServicio r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en countBuscarServicioTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en countBuscarServicioTest:", e);
			Assert.fail("Excepcion en countBuscarServicioTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getServicioPorCodigoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getServicioPorCodigoTest() {
		if(logger.isDebugEnabled())logger.debug("getServicioPorCodigoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getServicioPorCodigoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			StringParameter parameter = new StringParameter();
			parameter.setHeader(getApiHeader());
			
			SmparepServicioResponse r = repuestosCoreBusiness.getServicioPorCodigo(parameter); 
			logger.debug("getServicioPorCodigo r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en getServicioPorCodigoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getServicioPorCodigoTest:", e);
			Assert.fail("Excepcion en getServicioPorCodigoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_buscarSeriesPorMarcaTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void buscarSeriesPorMarcaTest() {
		if(logger.isDebugEnabled())logger.debug("buscarSeriesPorMarcaTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_buscarSeriesPorMarcaTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			BuscarSeriesPorMarcaParameter parameter = new BuscarSeriesPorMarcaParameter();
			parameter.setHeader(getApiHeader());
			
			SmparepSerieListResponse r = repuestosCoreBusiness.buscarSeriesPorMarca(parameter); 
			logger.debug("buscarSeriesPorMarca r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en buscarSeriesPorMarcaTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en buscarSeriesPorMarcaTest:", e);
			Assert.fail("Excepcion en buscarSeriesPorMarcaTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_buscarSubsistemaPorSistemaTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void buscarSubsistemaPorSistemaTest() {
		if(logger.isDebugEnabled())logger.debug("buscarSubsistemaPorSistemaTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_buscarSubsistemaPorSistemaTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			BuscarSubsistemaPorSistemaParameter parameter = new BuscarSubsistemaPorSistemaParameter();
			parameter.setHeader(getApiHeader());
			
			SmparepSubsistemaListResponse r = repuestosCoreBusiness.buscarSubsistemaPorSistema(parameter); 
			logger.debug("buscarSubsistemaPorSistema r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en buscarSubsistemaPorSistemaTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en buscarSubsistemaPorSistemaTest:", e);
			Assert.fail("Excepcion en buscarSubsistemaPorSistemaTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getRepuestoPorCodigoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getRepuestoPorCodigoTest() {
		if(logger.isDebugEnabled())logger.debug("getRepuestoPorCodigoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getRepuestoPorCodigoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			StringParameter parameter = new StringParameter();
			parameter.setHeader(getApiHeader());
			
			SmparepRepuestoResponse r = repuestosCoreBusiness.getRepuestoPorCodigo(parameter); 
			logger.debug("getRepuestoPorCodigo r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en getRepuestoPorCodigoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getRepuestoPorCodigoTest:", e);
			Assert.fail("Excepcion en getRepuestoPorCodigoTest: "+e);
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
			String r = repuestosCoreBusiness.smManagerGet(ManagerGetOptions.CONFIG.name());
			Assert.assertNotNull("Respuesta encontrada", r);
			
			r = repuestosCoreBusiness.smManagerGet(ManagerGetOptions.STATUS.name());
			Assert.assertNotNull("Respuesta encontrada", r);			
		
			ManagerParameter smManagerSetParameter=new ManagerParameter();
			smManagerSetParameter.setAction(ManagerSetOptions.SET_VAL.name());
			Map<String, String> parameters=new HashMap<>();
			smManagerSetParameter.setParameters(parameters);
			repuestosCoreBusiness.smManagerSet(smManagerSetParameter);
			
			StringParameter parameter1=new StringParameter(null, getApiHeader());
			repuestosCoreBusiness.loadInitData(parameter1);
			repuestosCoreBusiness.processTask(parameter1);
			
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
