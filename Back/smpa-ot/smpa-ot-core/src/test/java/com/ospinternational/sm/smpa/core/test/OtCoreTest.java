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

import com.ospinternational.sm.smpa.core.config.OtCoreConfig;
import com.ospinternational.sm.smpa.core.business.OtCoreBusiness;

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
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotOrdenTrabajoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotOrdenTrabajoListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotTallerCreateParameter;

import com.ospinternational.sm.smpa.api.data.ot.SmpaotTipoMantenimientoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTipoMantenimientoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTipoMantenimientoListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioIngresoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioIngresoListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioSalidaResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotFormularioSalidaListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotContratoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotContratoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotContratoListResponse;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotPresupuestoResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotPresupuestoListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearOtParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.EditarOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarOtParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearIngresoParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarRepuestoParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarServicioParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearSalidaParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.GetTrazabilidadOtParameter;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.GetRepuestosOtParameter;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.GetServiciosOtParameter;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtListResponse;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.response.ComboItemListResponse;
import com.ospinternational.sm.api.data.ComboItem;
import com.ospinternational.sm.smpa.api.parameter.ot.GetDataTableroControlParameter;
import com.ospinternational.sm.api.data.SmDashboardData;
import com.ospinternational.sm.api.response.SmDashboardDataResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.CargaMasivaFacturasParameter;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarDatosVehiculoParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ConsultarContratosParameter;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotContratoListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarPresupuestoParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.smpa.service.bean.ot.OtService;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotContrato;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotEntidad;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotOrdenTrabajo;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTaller;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotCategoriaPresupuestoApi;
import com.ospinternational.sm.smpa.api.util.ot.OtModelApiUtil;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Pruebas unitarias del CORE
 * @author OSP International
 *
 */


@RunWith(SpringRunner.class)
@ContextConfiguration(classes={TestContextConfiguration.class})
public class OtCoreTest 
{
		
	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	//Datos para apiHeader
	private Long userId = 1L;	
	private String source="junit";
	private String tenandId="sm";	
	
	@Autowired
	private OtCoreBusiness otCoreBusiness;
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:attributes: ***
	
	@Autowired
	private OtService otService;	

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
	public void findEntriesOrdenTrabajoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesOrdenTrabajoTest:");
		
		try {
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = otCoreBusiness.countOrdenTrabajo(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaotOrdenTrabajoApi> list = otCoreBusiness.findEntriesOrdenTrabajo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
					
			listPageParameter.setFastQuery(false);
			list = otCoreBusiness.findEntriesOrdenTrabajo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesOrdenTrabajoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = otCoreBusiness.findEntriesOrdenTrabajo(listPageParameter).getData();
			Assert.assertNotNull("findEntriesOrdenTrabajoFastQueryTrue", list);
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_OrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertTrue("Consultas OK", true);	
		} catch (Exception e) {
			logger.error("SmException findEntriesOrdenTrabajo "+e);
			Assert.assertTrue("Falla findEntriesOrdenTrabajo:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudEntidadTest() {
		if(logger.isDebugEnabled())logger.debug("crudEntidadTest:");
		
		try {
			SmpaotEntidadApi entidad = new SmpaotEntidadApi();	
			DataParameter<SmpaotEntidadApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(entidad);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Entidad: ***

			//TODO Completar asigancion campos para pruebas unitarias
			entidad.setCodigo("COD1");
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = otCoreBusiness.saveEntidad(parameter).getData();	
			Assert.assertNotNull("save entidad:", id);
			
			entidad = otCoreBusiness.findEntidad(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", entidad);
			
			//prueba update		
			parameter.setData(entidad);	
			otCoreBusiness.saveEntidad(parameter);
																
			List<SmpaotEntidadApi> listFindAll = otCoreBusiness.findAllEntidad(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = otCoreBusiness.countEntidad(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaotEntidadApi> list = otCoreBusiness.findEntriesEntidad(listPageParameter).getData();
			Assert.assertNotNull("findEntriesEntidad", list);
					
			listPageParameter.setFastQuery(false);
			list = otCoreBusiness.findEntriesEntidad(listPageParameter).getData();
			Assert.assertNotNull("findEntriesEntidadFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = otCoreBusiness.findEntriesEntidad(listPageParameter).getData();
			Assert.assertNotNull("findEntriesEntidadFastQueryTrue", list);
			
			
			otCoreBusiness.deleteEntidad(new LongParameter(entidad.getId(), getApiHeader()));	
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
			SmpaotEntidadCreateParameter parameter = new SmpaotEntidadCreateParameter();
			parameter.setHeader(getApiHeader());
			//Agregar parametros para crear entidad
			
			IdResponse r = otCoreBusiness.createEntidad(parameter); 
			if(logger.isDebugEnabled())logger.debug("createEntidad r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en createEntidadTest:" + e);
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
	public void crudTallerTest() {
		if(logger.isDebugEnabled())logger.debug("crudTallerTest:");
		
		try {
			SmpaotTallerApi taller = new SmpaotTallerApi();	
			DataParameter<SmpaotTallerApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(taller);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Taller: ***

			//TODO Completar asigancion campos para pruebas unitarias
			taller.setCodigo("COD1");
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = otCoreBusiness.saveTaller(parameter).getData();	
			Assert.assertNotNull("save taller:", id);
			
			taller = otCoreBusiness.findTaller(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", taller);
			
			//prueba update		
			parameter.setData(taller);	
			otCoreBusiness.saveTaller(parameter);
																
			List<SmpaotTallerApi> listFindAll = otCoreBusiness.findAllTaller(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = otCoreBusiness.countTaller(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaotTallerApi> list = otCoreBusiness.findEntriesTaller(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTaller", list);
					
			listPageParameter.setFastQuery(false);
			list = otCoreBusiness.findEntriesTaller(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTallerFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = otCoreBusiness.findEntriesTaller(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTallerFastQueryTrue", list);
			
			
			otCoreBusiness.deleteTaller(new LongParameter(taller.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud taller:", e);
			Assert.assertTrue("Excepcion en crud taller:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void createTallerTest() {
		if(logger.isDebugEnabled())logger.debug("createTallerTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Taller: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmpaotTallerCreateParameter parameter = new SmpaotTallerCreateParameter();
			parameter.setHeader(getApiHeader());
			//Agregar parametros para crear entidad
			
			IdResponse r = otCoreBusiness.createTaller(parameter); 
			if(logger.isDebugEnabled())logger.debug("createTaller r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en createTallerTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en createTallerTest:", e);
			Assert.fail("Excepcion en createTallerTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudTipoMantenimientoTest() {
		if(logger.isDebugEnabled())logger.debug("crudTipoMantenimientoTest:");
		
		try {
			SmpaotTipoMantenimientoApi tipoMantenimiento = new SmpaotTipoMantenimientoApi();	
			DataParameter<SmpaotTipoMantenimientoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(tipoMantenimiento);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_TipoMantenimiento: ***

			//TODO Completar asigancion campos para pruebas unitarias
			tipoMantenimiento.setCodigo("COD1");
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = otCoreBusiness.saveTipoMantenimiento(parameter).getData();	
			Assert.assertNotNull("save tipoMantenimiento:", id);
			
			tipoMantenimiento = otCoreBusiness.findTipoMantenimiento(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", tipoMantenimiento);
			
			//prueba update		
			parameter.setData(tipoMantenimiento);	
			otCoreBusiness.saveTipoMantenimiento(parameter);
																
			List<SmpaotTipoMantenimientoApi> listFindAll = otCoreBusiness.findAllTipoMantenimiento(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = otCoreBusiness.countTipoMantenimiento(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaotTipoMantenimientoApi> list = otCoreBusiness.findEntriesTipoMantenimiento(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTipoMantenimiento", list);
					
			listPageParameter.setFastQuery(false);
			list = otCoreBusiness.findEntriesTipoMantenimiento(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTipoMantenimientoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = otCoreBusiness.findEntriesTipoMantenimiento(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTipoMantenimientoFastQueryTrue", list);
			
			
			otCoreBusiness.deleteTipoMantenimiento(new LongParameter(tipoMantenimiento.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_TipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud tipoMantenimiento:", e);
			Assert.assertTrue("Excepcion en crud tipoMantenimiento:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesTrazabilidadOtTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesTrazabilidadOtTest:");
		
		try {
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = otCoreBusiness.countTrazabilidadOt(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaotTrazabilidadOtApi> list = otCoreBusiness.findEntriesTrazabilidadOt(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTrazabilidadOt", list);
					
			listPageParameter.setFastQuery(false);
			list = otCoreBusiness.findEntriesTrazabilidadOt(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTrazabilidadOtFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = otCoreBusiness.findEntriesTrazabilidadOt(listPageParameter).getData();
			Assert.assertNotNull("findEntriesTrazabilidadOtFastQueryTrue", list);
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertTrue("Consultas OK", true);	
		} catch (Exception e) {
			logger.error("SmException findEntriesTrazabilidadOt "+e);
			Assert.assertTrue("Falla findEntriesTrazabilidadOt:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudFormularioIngresoTest() {
		if(logger.isDebugEnabled())logger.debug("crudFormularioIngresoTest:");
		
		try {
			SmpaotFormularioIngresoApi formularioIngreso = new SmpaotFormularioIngresoApi();	
			DataParameter<SmpaotFormularioIngresoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(formularioIngreso);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_FormularioIngreso: ***

			//TODO Completar asigancion campos para pruebas unitarias

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = otCoreBusiness.saveFormularioIngreso(parameter).getData();	
			Assert.assertNotNull("save formularioIngreso:", id);
			
			formularioIngreso = otCoreBusiness.findFormularioIngreso(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", formularioIngreso);
			
			//prueba update		
			parameter.setData(formularioIngreso);	
			otCoreBusiness.saveFormularioIngreso(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = otCoreBusiness.countFormularioIngreso(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaotFormularioIngresoApi> list = otCoreBusiness.findEntriesFormularioIngreso(listPageParameter).getData();
			Assert.assertNotNull("findEntriesFormularioIngreso", list);
					
			listPageParameter.setFastQuery(false);
			list = otCoreBusiness.findEntriesFormularioIngreso(listPageParameter).getData();
			Assert.assertNotNull("findEntriesFormularioIngresoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = otCoreBusiness.findEntriesFormularioIngreso(listPageParameter).getData();
			Assert.assertNotNull("findEntriesFormularioIngresoFastQueryTrue", list);
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_FormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud formularioIngreso:", e);
			Assert.assertTrue("Excepcion en crud formularioIngreso:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudFormularioSalidaTest() {
		if(logger.isDebugEnabled())logger.debug("crudFormularioSalidaTest:");
		
		try {
			SmpaotFormularioSalidaApi formularioSalida = new SmpaotFormularioSalidaApi();	
			DataParameter<SmpaotFormularioSalidaApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(formularioSalida);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_FormularioSalida: ***

			//TODO Completar asigancion campos para pruebas unitarias

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = otCoreBusiness.saveFormularioSalida(parameter).getData();	
			Assert.assertNotNull("save formularioSalida:", id);
			
			formularioSalida = otCoreBusiness.findFormularioSalida(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", formularioSalida);
			
			//prueba update		
			parameter.setData(formularioSalida);	
			otCoreBusiness.saveFormularioSalida(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = otCoreBusiness.countFormularioSalida(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaotFormularioSalidaApi> list = otCoreBusiness.findEntriesFormularioSalida(listPageParameter).getData();
			Assert.assertNotNull("findEntriesFormularioSalida", list);
					
			listPageParameter.setFastQuery(false);
			list = otCoreBusiness.findEntriesFormularioSalida(listPageParameter).getData();
			Assert.assertNotNull("findEntriesFormularioSalidaFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = otCoreBusiness.findEntriesFormularioSalida(listPageParameter).getData();
			Assert.assertNotNull("findEntriesFormularioSalidaFastQueryTrue", list);
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud formularioSalida:", e);
			Assert.assertTrue("Excepcion en crud formularioSalida:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudRepuestosOtTest() {
		if(logger.isDebugEnabled())logger.debug("crudRepuestosOtTest:");
		
		try {
			SmpaotRepuestosOtApi repuestosOt = new SmpaotRepuestosOtApi();	
			DataParameter<SmpaotRepuestosOtApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(repuestosOt);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_RepuestosOt: ***
			
			SmpaotEntidad entidad=new SmpaotEntidad();
			entidad.setCodigo("ENTIDAD1");
			otService.saveEntidad(entidad);	
			
			SmpaotTaller taller=new SmpaotTaller();
			taller.setCodigo("TALLER1");
			otService.saveTaller(taller);			

			SmpaotOrdenTrabajo ordenTrabajo = new SmpaotOrdenTrabajo();
			ordenTrabajo.setPlaca("ABC123");
			ordenTrabajo.setAlias("ABC123");
			ordenTrabajo.setEntidadId(entidad.getId());
			ordenTrabajo.setTallerId(taller.getId());
			otService.saveOrdenTrabajo(ordenTrabajo);	


			repuestosOt.setOtId(ordenTrabajo.getId());
			repuestosOt.setUnidades(1);

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = otCoreBusiness.saveRepuestosOt(parameter).getData();	
			Assert.assertNotNull("save repuestosOt:", id);
			
			repuestosOt = otCoreBusiness.findRepuestosOt(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", repuestosOt);
			
			//prueba update		
			parameter.setData(repuestosOt);	
			otCoreBusiness.saveRepuestosOt(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = otCoreBusiness.countRepuestosOt(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaotRepuestosOtApi> list = otCoreBusiness.findEntriesRepuestosOt(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRepuestosOt", list);
					
			listPageParameter.setFastQuery(false);
			list = otCoreBusiness.findEntriesRepuestosOt(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRepuestosOtFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = otCoreBusiness.findEntriesRepuestosOt(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRepuestosOtFastQueryTrue", list);
			
			
			otCoreBusiness.deleteRepuestosOt(new LongParameter(repuestosOt.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_RepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud repuestosOt:", e);
			Assert.assertTrue("Excepcion en crud repuestosOt:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudServiciosOtTest() {
		if(logger.isDebugEnabled())logger.debug("crudServiciosOtTest:");
		
		try {
			SmpaotServiciosOtApi serviciosOt = new SmpaotServiciosOtApi();	
			DataParameter<SmpaotServiciosOtApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(serviciosOt);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_ServiciosOt: ***
			
			SmpaotEntidad entidad=new SmpaotEntidad();
			entidad.setCodigo("ENTIDAD1");
			otService.saveEntidad(entidad);	
			
			SmpaotTaller taller=new SmpaotTaller();
			taller.setCodigo("TALLER1");
			otService.saveTaller(taller);			

			SmpaotOrdenTrabajo ordenTrabajo = new SmpaotOrdenTrabajo();
			ordenTrabajo.setPlaca("ABC123");
			ordenTrabajo.setAlias("ABC123");
			ordenTrabajo.setEntidadId(entidad.getId());
			ordenTrabajo.setTallerId(taller.getId());
			otService.saveOrdenTrabajo(ordenTrabajo);	
			
			serviciosOt.setOtId(ordenTrabajo.getId());
			serviciosOt.setUnidades(1);


//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = otCoreBusiness.saveServiciosOt(parameter).getData();	
			Assert.assertNotNull("save serviciosOt:", id);
			
			serviciosOt = otCoreBusiness.findServiciosOt(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", serviciosOt);
			
			//prueba update		
			parameter.setData(serviciosOt);	
			otCoreBusiness.saveServiciosOt(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = otCoreBusiness.countServiciosOt(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaotServiciosOtApi> list = otCoreBusiness.findEntriesServiciosOt(listPageParameter).getData();
			Assert.assertNotNull("findEntriesServiciosOt", list);
					
			listPageParameter.setFastQuery(false);
			list = otCoreBusiness.findEntriesServiciosOt(listPageParameter).getData();
			Assert.assertNotNull("findEntriesServiciosOtFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = otCoreBusiness.findEntriesServiciosOt(listPageParameter).getData();
			Assert.assertNotNull("findEntriesServiciosOtFastQueryTrue", list);
			
			
			otCoreBusiness.deleteServiciosOt(new LongParameter(serviciosOt.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud serviciosOt:", e);
			Assert.assertTrue("Excepcion en crud serviciosOt:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudContratoTest() {
		if(logger.isDebugEnabled())logger.debug("crudContratoTest:");
		
		try {
			SmpaotContratoApi contrato = new SmpaotContratoApi();	
			DataParameter<SmpaotContratoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(contrato);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Contrato: ***

			//TODO Completar asigancion campos para pruebas unitarias
			contrato.setCodigo("COD1");
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = otCoreBusiness.saveContrato(parameter).getData();	
			Assert.assertNotNull("save contrato:", id);
			
			contrato = otCoreBusiness.findContrato(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", contrato);
			
			//prueba update		
			parameter.setData(contrato);	
			otCoreBusiness.saveContrato(parameter);
																
			List<SmpaotContratoApi> listFindAll = otCoreBusiness.findAllContrato(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = otCoreBusiness.countContrato(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaotContratoApi> list = otCoreBusiness.findEntriesContrato(listPageParameter).getData();
			Assert.assertNotNull("findEntriesContrato", list);
					
			listPageParameter.setFastQuery(false);
			list = otCoreBusiness.findEntriesContrato(listPageParameter).getData();
			Assert.assertNotNull("findEntriesContratoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = otCoreBusiness.findEntriesContrato(listPageParameter).getData();
			Assert.assertNotNull("findEntriesContratoFastQueryTrue", list);
			
			
			otCoreBusiness.deleteContrato(new LongParameter(contrato.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Contrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud contrato:", e);
			Assert.assertTrue("Excepcion en crud contrato:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudPresupuestoTest() {
		if(logger.isDebugEnabled())logger.debug("crudPresupuestoTest:");
		
		try {
			SmpaotPresupuestoApi presupuesto = new SmpaotPresupuestoApi();	
			DataParameter<SmpaotPresupuestoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(presupuesto);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Presupuesto: ***

			SmpaotContrato contrato=new SmpaotContrato();
			contrato.setCodigo("CONTRATO1");
			otService.saveContrato(contrato);
			SmpaotContratoApi contratoApi=OtModelApiUtil.bindSmpaotContratoDb2Api(contrato);
			
			SmpaotEntidad entidad=new SmpaotEntidad();
			entidad.setCodigo("ENTIDAD1");
			otService.saveEntidad(entidad);	
			SmpaotEntidadApi entidadApi = OtModelApiUtil.bindSmpaotEntidadDb2Api(entidad);
			
			presupuesto.setContrato(contratoApi);
			presupuesto.setCategoria(SmpaotCategoriaPresupuestoApi.ENTIDAD);
			presupuesto.setEntidad(entidadApi);
			

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = otCoreBusiness.savePresupuesto(parameter).getData();	
			Assert.assertNotNull("save presupuesto:", id);
			
			presupuesto = otCoreBusiness.findPresupuesto(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", presupuesto);
			
			//prueba update		
			parameter.setData(presupuesto);	
			otCoreBusiness.savePresupuesto(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = otCoreBusiness.countPresupuesto(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpaotPresupuestoApi> list = otCoreBusiness.findEntriesPresupuesto(listPageParameter).getData();
			Assert.assertNotNull("findEntriesPresupuesto", list);
					
			listPageParameter.setFastQuery(false);
			list = otCoreBusiness.findEntriesPresupuesto(listPageParameter).getData();
			Assert.assertNotNull("findEntriesPresupuestoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = otCoreBusiness.findEntriesPresupuesto(listPageParameter).getData();
			Assert.assertNotNull("findEntriesPresupuestoFastQueryTrue", list);
			
			
			otCoreBusiness.deletePresupuesto(new LongParameter(presupuesto.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Presupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud presupuesto:", e);
			Assert.assertTrue("Excepcion en crud presupuesto:", false);
		}
	}	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_crearOTTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void crearOTTest() {
		if(logger.isDebugEnabled())logger.debug("crearOTTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_crearOTTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			CrearOtParameter parameter = new CrearOtParameter();
			parameter.setHeader(getApiHeader());
			
			CreateItemDataResponse r = otCoreBusiness.crearOT(parameter); 
			if(logger.isDebugEnabled())logger.debug("crearOT r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en crearOTTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en crearOTTest:", e);
			Assert.fail("Excepcion en crearOTTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_editarOtTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void editarOtTest() {
		if(logger.isDebugEnabled())logger.debug("editarOtTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_editarOtTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			EditarOtParameter parameter = new EditarOtParameter();
			parameter.setHeader(getApiHeader());
			
			SmBaseResponse r = otCoreBusiness.editarOt(parameter); 
			if(logger.isDebugEnabled())logger.debug("editarOt r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en editarOtTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en editarOtTest:", e);
			Assert.fail("Excepcion en editarOtTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_actualizarOTTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void actualizarOTTest() {
		if(logger.isDebugEnabled())logger.debug("actualizarOTTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_actualizarOTTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			ActualizarOtParameter parameter = new ActualizarOtParameter();
			parameter.setHeader(getApiHeader());
			
			CreateItemDataResponse r = otCoreBusiness.actualizarOT(parameter); 
			if(logger.isDebugEnabled())logger.debug("actualizarOT r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en actualizarOTTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en actualizarOTTest:", e);
			Assert.fail("Excepcion en actualizarOTTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_crearIngresoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void crearIngresoTest() {
		if(logger.isDebugEnabled())logger.debug("crearIngresoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_crearIngresoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			CrearIngresoParameter parameter = new CrearIngresoParameter();
			parameter.setHeader(getApiHeader());
			
			CreateItemDataResponse r = otCoreBusiness.crearIngreso(parameter); 
			if(logger.isDebugEnabled())logger.debug("crearIngreso r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en crearIngresoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en crearIngresoTest:", e);
			Assert.fail("Excepcion en crearIngresoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_agregarRepuestoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void agregarRepuestoTest() {
		if(logger.isDebugEnabled())logger.debug("agregarRepuestoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_agregarRepuestoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			AgregarRepuestoParameter parameter = new AgregarRepuestoParameter();
			parameter.setHeader(getApiHeader());
			
			CreateItemDataResponse r = otCoreBusiness.agregarRepuesto(parameter); 
			if(logger.isDebugEnabled())logger.debug("agregarRepuesto r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en agregarRepuestoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en agregarRepuestoTest:", e);
			Assert.fail("Excepcion en agregarRepuestoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_agregarServicioTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void agregarServicioTest() {
		if(logger.isDebugEnabled())logger.debug("agregarServicioTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_agregarServicioTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			AgregarServicioParameter parameter = new AgregarServicioParameter();
			parameter.setHeader(getApiHeader());
			
			CreateItemDataResponse r = otCoreBusiness.agregarServicio(parameter); 
			if(logger.isDebugEnabled())logger.debug("agregarServicio r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en agregarServicioTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en agregarServicioTest:", e);
			Assert.fail("Excepcion en agregarServicioTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_crearSalidaTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void crearSalidaTest() {
		if(logger.isDebugEnabled())logger.debug("crearSalidaTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_crearSalidaTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			CrearSalidaParameter parameter = new CrearSalidaParameter();
			parameter.setHeader(getApiHeader());
			
			CreateItemDataResponse r = otCoreBusiness.crearSalida(parameter); 
			if(logger.isDebugEnabled())logger.debug("crearSalida r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en crearSalidaTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en crearSalidaTest:", e);
			Assert.fail("Excepcion en crearSalidaTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getTrazabilidadOtTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getTrazabilidadOtTest() {
		if(logger.isDebugEnabled())logger.debug("getTrazabilidadOtTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getTrazabilidadOtTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			GetTrazabilidadOtParameter parameter = new GetTrazabilidadOtParameter();
			parameter.setHeader(getApiHeader());
			
			SmpaotTrazabilidadOtListResponse r = otCoreBusiness.getTrazabilidadOt(parameter); 
			if(logger.isDebugEnabled())logger.debug("getTrazabilidadOt r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en getTrazabilidadOtTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getTrazabilidadOtTest:", e);
			Assert.fail("Excepcion en getTrazabilidadOtTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getRepuestosOTTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getRepuestosOTTest() {
		if(logger.isDebugEnabled())logger.debug("getRepuestosOTTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getRepuestosOTTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			GetRepuestosOtParameter parameter = new GetRepuestosOtParameter();
			parameter.setHeader(getApiHeader());
			
			SmpaotRepuestosOtListResponse r = otCoreBusiness.getRepuestosOT(parameter); 
			if(logger.isDebugEnabled())logger.debug("getRepuestosOT r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en getRepuestosOTTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getRepuestosOTTest:", e);
			Assert.fail("Excepcion en getRepuestosOTTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getServiciosOTTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getServiciosOTTest() {
		if(logger.isDebugEnabled())logger.debug("getServiciosOTTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getServiciosOTTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			GetServiciosOtParameter parameter = new GetServiciosOtParameter();
			parameter.setHeader(getApiHeader());
			
			SmpaotServiciosOtListResponse r = otCoreBusiness.getServiciosOT(parameter); 
			if(logger.isDebugEnabled())logger.debug("getServiciosOT r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en getServiciosOTTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getServiciosOTTest:", e);
			Assert.fail("Excepcion en getServiciosOTTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getNuevosEstadoValidosTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getNuevosEstadoValidosTest() {
		if(logger.isDebugEnabled())logger.debug("getNuevosEstadoValidosTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getNuevosEstadoValidosTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			LongParameter parameter = new LongParameter();
			parameter.setHeader(getApiHeader());
			
			ComboItemListResponse r = otCoreBusiness.getNuevosEstadoValidos(parameter); 
			if(logger.isDebugEnabled())logger.debug("getNuevosEstadoValidos r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en getNuevosEstadoValidosTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getNuevosEstadoValidosTest:", e);
			Assert.fail("Excepcion en getNuevosEstadoValidosTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getDataTableroControlTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getDataTableroControlTest() {
		if(logger.isDebugEnabled())logger.debug("getDataTableroControlTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getDataTableroControlTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			GetDataTableroControlParameter parameter = new GetDataTableroControlParameter();
			parameter.setHeader(getApiHeader());
			
			SmDashboardDataResponse r = otCoreBusiness.getDataTableroControl(parameter); 
			if(logger.isDebugEnabled())logger.debug("getDataTableroControl r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en getDataTableroControlTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getDataTableroControlTest:", e);
			Assert.fail("Excepcion en getDataTableroControlTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_cargaMasivaFacturasTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void cargaMasivaFacturasTest() {
		if(logger.isDebugEnabled())logger.debug("cargaMasivaFacturasTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_cargaMasivaFacturasTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			CargaMasivaFacturasParameter parameter = new CargaMasivaFacturasParameter();
			parameter.setHeader(getApiHeader());
			
			StringResponse r = otCoreBusiness.cargaMasivaFacturas(parameter); 
			if(logger.isDebugEnabled())logger.debug("cargaMasivaFacturas r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en cargaMasivaFacturasTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en cargaMasivaFacturasTest:", e);
			Assert.fail("Excepcion en cargaMasivaFacturasTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_actualizarDatosVehiculoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void actualizarDatosVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("actualizarDatosVehiculoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_actualizarDatosVehiculoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			ActualizarDatosVehiculoParameter parameter = new ActualizarDatosVehiculoParameter();
			parameter.setHeader(getApiHeader());
			
			SmBaseResponse r = otCoreBusiness.actualizarDatosVehiculo(parameter); 
			if(logger.isDebugEnabled())logger.debug("actualizarDatosVehiculo r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en actualizarDatosVehiculoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en actualizarDatosVehiculoTest:", e);
			Assert.fail("Excepcion en actualizarDatosVehiculoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_consultarContratosTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void consultarContratosTest() {
		if(logger.isDebugEnabled())logger.debug("consultarContratosTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_consultarContratosTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			ConsultarContratosParameter parameter = new ConsultarContratosParameter();
			parameter.setHeader(getApiHeader());
			
			SmpaotContratoListResponse r = otCoreBusiness.consultarContratos(parameter); 
			if(logger.isDebugEnabled())logger.debug("consultarContratos r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en consultarContratosTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en consultarContratosTest:", e);
			Assert.fail("Excepcion en consultarContratosTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_actualizaPresupuestoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void actualizaPresupuestoTest() {
		if(logger.isDebugEnabled())logger.debug("actualizaPresupuestoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_actualizaPresupuestoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			ActualizarPresupuestoParameter parameter = new ActualizarPresupuestoParameter();
			parameter.setHeader(getApiHeader());
			
			SmBaseResponse r = otCoreBusiness.actualizaPresupuesto(parameter); 
			if(logger.isDebugEnabled())logger.debug("actualizaPresupuesto r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.warn("SmExcepcion en actualizaPresupuestoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en actualizaPresupuestoTest:", e);
			Assert.fail("Excepcion en actualizaPresupuestoTest: "+e);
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
			String r = otCoreBusiness.smManagerGet(ManagerGetOptions.CONFIG.name());
			Assert.assertNotNull("Respuesta encontrada", r);
			
			r = otCoreBusiness.smManagerGet(ManagerGetOptions.STATUS.name());
			Assert.assertNotNull("Respuesta encontrada", r);			
		
			ManagerParameter smManagerSetParameter=new ManagerParameter();
			smManagerSetParameter.setAction(ManagerSetOptions.SET_VAL.name());
			Map<String, String> parameters=new HashMap<>();
			smManagerSetParameter.setParameters(parameters);
			otCoreBusiness.smManagerSet(smManagerSetParameter);
			
			StringParameter parameter1=new StringParameter(null, getApiHeader());
			otCoreBusiness.loadInitData(parameter1);
			otCoreBusiness.processTask(parameter1);
			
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
