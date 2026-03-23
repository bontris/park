package com.ospinternational.sm.smpa.service.test;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.annotation.Rollback;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.junit.runner.RunWith;
import org.junit.Test;
import org.junit.Before;
import org.junit.Assert;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoRepuesto;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSubsistema;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSistema;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServiciosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServicio;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSerie;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuestosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuesto;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepMarca;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepCategoriaTaller;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepUnidades;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepTipoCombustible;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepClaseVehiculo;
import com.ospinternational.sm.smpa.service.bean.repuestos.RepuestosService;
import com.ospinternational.sm.smpa.api.parameter.repuestos.SmparepCategoriaTallerCreateParameter;
import com.ospinternational.sm.smpa.api.defaults.enums.repuestos.FilterRepuestosApi;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionWithoutValues;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionNumberEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEnumTypeEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionBooleanEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepClaseVehiculo;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepTipoCombustible;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepUnidades;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Pruebas Unitarias
 * @author OSP International
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
@EnableAsync
@ContextConfiguration(classes={SmparepRepuestosTestConfig.class})
@Rollback(true) //Si true no guarda datos en db
public class SmparepRepuestosServiceTest 
{

	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private RepuestosService repuestosService;
	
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
		
		SmparepSistema sistema1 = new SmparepSistema();
		SmparepSistema sistema2 = new SmparepSistema();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Sistema: ***
			codigo = "SISTEMA1";
			
//*** SM-APPBUILDER:USER-CONTENT:END ***
			sistema1.setCodigo(codigo);
			sistema1.setNombre(nombre);

			sistema2.setCodigo(codigo);
			sistema2.setNombre(nombre);

			repuestosService.saveSistema(sistema1);
			Assert.assertNotNull("save sistema1:", sistema1.getId());
			
			//Prueba update
			repuestosService.saveSistema(sistema1);
								
			sistema1 = repuestosService.getSistemaById(sistema1.getId());
			Assert.assertNotNull("Consulta por Id1:", sistema1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			repuestosService.saveSistema(sistema2);
			Assert.assertNotNull("save sistema2:", sistema2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			repuestosService.deleteSistema(sistema1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			repuestosService.deleteSistema(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			repuestosService.canDeleteSistema(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			repuestosService.getSistemaById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesSistemaTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesSistemaTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = repuestosService.countSistema(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmparepSistema> list = repuestosService.findEntriesSistema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSistema", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterRepuestosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = repuestosService.findEntriesSistema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSistema", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesSistema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSistema", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesSistema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSistema", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesSistema "+e);
			Assert.assertTrue("Falla findEntriesSistema:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudSubsistemaTest() {
		if(logger.isDebugEnabled())logger.debug("crudSubsistemaTest:");
		
		SmparepSubsistema subsistema1 = new SmparepSubsistema();
		SmparepSubsistema subsistema2 = new SmparepSubsistema();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;
			SmparepSistema sistema=null;
			Long sistemaId=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Subsistema: ***
			codigo = "SUBSISTEMA1";
			
//*** SM-APPBUILDER:USER-CONTENT:END ***
			subsistema1.setCodigo(codigo);
			subsistema1.setNombre(nombre);
			subsistema1.setSistema(sistema);
			subsistema1.setSistemaId(sistemaId);

			subsistema2.setCodigo(codigo);
			subsistema2.setNombre(nombre);
			subsistema2.setSistema(sistema);
			subsistema2.setSistemaId(sistemaId);

			repuestosService.saveSubsistema(subsistema1);
			Assert.assertNotNull("save subsistema1:", subsistema1.getId());
			
			//Prueba update
			repuestosService.saveSubsistema(subsistema1);
								
			subsistema1 = repuestosService.getSubsistemaById(subsistema1.getId());
			Assert.assertNotNull("Consulta por Id1:", subsistema1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			repuestosService.saveSubsistema(subsistema2);
			Assert.assertNotNull("save subsistema2:", subsistema2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			repuestosService.deleteSubsistema(subsistema1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			repuestosService.deleteSubsistema(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			repuestosService.canDeleteSubsistema(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			repuestosService.getSubsistemaById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesSubsistemaTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesSubsistemaTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = repuestosService.countSubsistema(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmparepSubsistema> list = repuestosService.findEntriesSubsistema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSubsistema", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterRepuestosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = repuestosService.findEntriesSubsistema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSubsistema", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesSubsistema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSubsistema", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesSubsistema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSubsistema", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_SISTEMA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_SISTEMA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SISTEMA, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SISTEMA, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesSubsistema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSubsistema", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesSubsistema "+e);
			Assert.assertTrue("Falla findEntriesSubsistema:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudTipoRepuestoTest() {
		if(logger.isDebugEnabled())logger.debug("crudTipoRepuestoTest:");
		
		SmparepTipoRepuesto tipoRepuesto1 = new SmparepTipoRepuesto();
		SmparepTipoRepuesto tipoRepuesto2 = new SmparepTipoRepuesto();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_TipoRepuesto: ***
			codigo = "TIPO1";

//*** SM-APPBUILDER:USER-CONTENT:END ***
			tipoRepuesto1.setCodigo(codigo);
			tipoRepuesto1.setNombre(nombre);

			tipoRepuesto2.setCodigo(codigo);
			tipoRepuesto2.setNombre(nombre);

			repuestosService.saveTipoRepuesto(tipoRepuesto1);
			Assert.assertNotNull("save tipoRepuesto1:", tipoRepuesto1.getId());
			
			//Prueba update
			repuestosService.saveTipoRepuesto(tipoRepuesto1);
								
			tipoRepuesto1 = repuestosService.getTipoRepuestoById(tipoRepuesto1.getId());
			Assert.assertNotNull("Consulta por Id1:", tipoRepuesto1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			repuestosService.saveTipoRepuesto(tipoRepuesto2);
			Assert.assertNotNull("save tipoRepuesto2:", tipoRepuesto2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			repuestosService.deleteTipoRepuesto(tipoRepuesto1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			repuestosService.deleteTipoRepuesto(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			repuestosService.canDeleteTipoRepuesto(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			repuestosService.getTipoRepuestoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesTipoRepuestoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesTipoRepuestoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = repuestosService.countTipoRepuesto(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmparepTipoRepuesto> list = repuestosService.findEntriesTipoRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoRepuesto", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterRepuestosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = repuestosService.findEntriesTipoRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoRepuesto", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesTipoRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoRepuesto", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesTipoRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoRepuesto", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesTipoRepuesto "+e);
			Assert.assertTrue("Falla findEntriesTipoRepuesto:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudCategoriaTallerTest() {
		if(logger.isDebugEnabled())logger.debug("crudCategoriaTallerTest:");
		
		SmparepCategoriaTaller categoriaTaller1 = new SmparepCategoriaTaller();
		SmparepCategoriaTaller categoriaTaller2 = new SmparepCategoriaTaller();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String descripcion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_CategoriaTaller: ***
			codigo = "CATTALLER1";
			
//*** SM-APPBUILDER:USER-CONTENT:END ***
			categoriaTaller1.setCodigo(codigo);
			categoriaTaller1.setDescripcion(descripcion);

			categoriaTaller2.setCodigo(codigo);
			categoriaTaller2.setDescripcion(descripcion);

			repuestosService.saveCategoriaTaller(categoriaTaller1);
			Assert.assertNotNull("save categoriaTaller1:", categoriaTaller1.getId());
			
			//Prueba update
			repuestosService.saveCategoriaTaller(categoriaTaller1);
								
			categoriaTaller1 = repuestosService.getCategoriaTallerById(categoriaTaller1.getId());
			Assert.assertNotNull("Consulta por Id1:", categoriaTaller1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			repuestosService.saveCategoriaTaller(categoriaTaller2);
			Assert.assertNotNull("save categoriaTaller2:", categoriaTaller2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			repuestosService.deleteCategoriaTaller(categoriaTaller1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			repuestosService.deleteCategoriaTaller(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			repuestosService.canDeleteCategoriaTaller(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			repuestosService.getCategoriaTallerById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesCategoriaTallerTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesCategoriaTallerTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = repuestosService.countCategoriaTaller(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmparepCategoriaTaller> list = repuestosService.findEntriesCategoriaTaller(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesCategoriaTaller", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterRepuestosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = repuestosService.findEntriesCategoriaTaller(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesCategoriaTaller", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesCategoriaTaller(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesCategoriaTaller", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_DESCRIPCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesCategoriaTaller(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesCategoriaTaller", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesCategoriaTaller "+e);
			Assert.assertTrue("Falla findEntriesCategoriaTaller:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createCategoriaTallerTest() {
		if(logger.isDebugEnabled())logger.debug("createCategoriaTallerTest:");
		
		try{
			Long id = null;
			String codigo=null;
			String descripcion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_CategoriaTaller: ***

			//TODO Completar asigancion campos para pruebas unitarias
			codigo = "COD1";
			String p1 = codigo;
			String p2 = descripcion;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = repuestosService.createCategoriaTaller(
			p1 //codigo
			,p2 //descripcion
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_CategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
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
		
		SmparepMarca marca1 = new SmparepMarca();
		SmparepMarca marca2 = new SmparepMarca();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String nombre=null;
			String codigo=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Marca: ***
			codigo="MARCA1";
			
//*** SM-APPBUILDER:USER-CONTENT:END ***
			marca1.setNombre(nombre);
			marca1.setCodigo(codigo);

			marca2.setNombre(nombre);
			marca2.setCodigo(codigo);

			repuestosService.saveMarca(marca1);
			Assert.assertNotNull("save marca1:", marca1.getId());
			
			//Prueba update
			repuestosService.saveMarca(marca1);
								
			marca1 = repuestosService.getMarcaById(marca1.getId());
			Assert.assertNotNull("Consulta por Id1:", marca1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			repuestosService.saveMarca(marca2);
			Assert.assertNotNull("save marca2:", marca2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			repuestosService.deleteMarca(marca1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			repuestosService.deleteMarca(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			repuestosService.canDeleteMarca(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			repuestosService.getMarcaById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesMarcaTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesMarcaTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = repuestosService.countMarca(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmparepMarca> list = repuestosService.findEntriesMarca(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMarca", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterRepuestosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = repuestosService.findEntriesMarca(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMarca", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesMarca(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMarca", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesMarca(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMarca", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesMarca "+e);
			Assert.assertTrue("Falla findEntriesMarca:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createMarcaTest() {
		if(logger.isDebugEnabled())logger.debug("createMarcaTest:");
		
		try{
			Long id = null;
			String codigo=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Marca: ***
			codigo= "MARCA1";
			String p1 = codigo;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = repuestosService.createMarca(
			p1 //codigo
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Marca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createMarcaTest:", e);
			Assert.fail("Excepcion en createMarcaTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudSerieTest() {
		if(logger.isDebugEnabled())logger.debug("crudSerieTest:");
		
		SmparepSerie serie1 = new SmparepSerie();
		SmparepSerie serie2 = new SmparepSerie();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String nombre=null;
			String codigo=null;
			SmparepMarca marca=null;
			Long marcaId=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Serie: ***
			codigo = "SERIE1";
			marcaId = repuestosService.createMarca("MARCA1");
//*** SM-APPBUILDER:USER-CONTENT:END ***
			serie1.setNombre(nombre);
			serie1.setCodigo(codigo);
			serie1.setMarca(marca);
			serie1.setMarcaId(marcaId);

			serie2.setNombre(nombre);
			serie2.setCodigo(codigo);
			serie2.setMarca(marca);
			serie2.setMarcaId(marcaId);

			repuestosService.saveSerie(serie1);
			Assert.assertNotNull("save serie1:", serie1.getId());
			
			//Prueba update
			repuestosService.saveSerie(serie1);
								
			serie1 = repuestosService.getSerieById(serie1.getId());
			Assert.assertNotNull("Consulta por Id1:", serie1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			repuestosService.deleteSerie(serie1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			repuestosService.deleteSerie(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			repuestosService.canDeleteSerie(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			repuestosService.getSerieById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesSerieTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesSerieTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = repuestosService.countSerie(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmparepSerie> list = repuestosService.findEntriesSerie(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSerie", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterRepuestosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = repuestosService.findEntriesSerie(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSerie", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesSerie(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSerie", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesSerie(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSerie", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_MARCA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_MARCA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_MARCA, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_MARCA, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesSerie(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSerie", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesSerie "+e);
			Assert.assertTrue("Falla findEntriesSerie:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createSerieTest() {
		if(logger.isDebugEnabled())logger.debug("createSerieTest:");
		
		try{
			Long id = null;
			String codigo=null;
			SmparepMarca marca=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Serie: ***
			id = repuestosService.createMarca("MAZDA");
			marca = repuestosService.getMarcaById(id);
			codigo="SERIE1";
			
			String p1 = codigo;
			String p2 = marca.getCodigo();

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = repuestosService.createSerie(
			p1 //codigo
			,p2 //marca
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Serie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createSerieTest:", e);
			Assert.fail("Excepcion en createSerieTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudTipoVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("crudTipoVehiculoTest:");
		
		SmparepTipoVehiculo tipoVehiculo1 = new SmparepTipoVehiculo();
		SmparepTipoVehiculo tipoVehiculo2 = new SmparepTipoVehiculo();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			SmparepMarca marca=null;
			Long marcaId=null;
			SmparepSerie serie=null;
			Long serieId=null;
			Integer modelo=null;
			SmparepClaseVehiculo clase=null;
			SmparepTipoCombustible tipoCombustible=null;
			Integer cilindraje=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_TipoVehiculo: ***		
			marcaId=repuestosService.createMarca("MAZDA");
			marca = repuestosService.getMarcaById(marcaId);
			serieId=repuestosService.createSerie("SERIE1", marca.getCodigo());
			
			codigo = "TIPO1";

			
//*** SM-APPBUILDER:USER-CONTENT:END ***
			tipoVehiculo1.setCodigo(codigo);
			tipoVehiculo1.setMarca(marca);
			tipoVehiculo1.setMarcaId(marcaId);
			tipoVehiculo1.setSerie(serie);
			tipoVehiculo1.setSerieId(serieId);
			tipoVehiculo1.setModelo(modelo);
			tipoVehiculo1.setClase(clase);
			tipoVehiculo1.setTipoCombustible(tipoCombustible);
			tipoVehiculo1.setCilindraje(cilindraje);

			tipoVehiculo2.setCodigo(codigo);
			tipoVehiculo2.setMarca(marca);
			tipoVehiculo2.setMarcaId(marcaId);
			tipoVehiculo2.setSerie(serie);
			tipoVehiculo2.setSerieId(serieId);
			tipoVehiculo2.setModelo(modelo);
			tipoVehiculo2.setClase(clase);
			tipoVehiculo2.setTipoCombustible(tipoCombustible);
			tipoVehiculo2.setCilindraje(cilindraje);

			repuestosService.saveTipoVehiculo(tipoVehiculo1);
			Assert.assertNotNull("save tipoVehiculo1:", tipoVehiculo1.getId());
			
			//Prueba update
			repuestosService.saveTipoVehiculo(tipoVehiculo1);
								
			tipoVehiculo1 = repuestosService.getTipoVehiculoById(tipoVehiculo1.getId());
			Assert.assertNotNull("Consulta por Id1:", tipoVehiculo1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			repuestosService.saveTipoVehiculo(tipoVehiculo2);
			Assert.assertNotNull("save tipoVehiculo2:", tipoVehiculo2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			repuestosService.deleteTipoVehiculo(tipoVehiculo1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			repuestosService.deleteTipoVehiculo(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			repuestosService.canDeleteTipoVehiculo(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			repuestosService.getTipoVehiculoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesTipoVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesTipoVehiculoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = repuestosService.countTipoVehiculo(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmparepTipoVehiculo> list = repuestosService.findEntriesTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoVehiculo", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterRepuestosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = repuestosService.findEntriesTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoVehiculo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoVehiculo", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_MARCA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_MARCA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_MARCA, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_MARCA, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoVehiculo", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_SERIE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_SERIE, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SERIE, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SERIE, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoVehiculo", list);
			

			//Filtro ENUM
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CLASE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_CLASE, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.FIELD_CLASE, "AUTOMOVIL", FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.FIELD_CLASE, "AUTOMOVIL", FilterConditionEnumTypeEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoVehiculo", list);
			

			//Filtro ENUM
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_TIPOCOMBUSTIBLE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_TIPOCOMBUSTIBLE, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.FIELD_TIPOCOMBUSTIBLE, "GASOLINA", FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.FIELD_TIPOCOMBUSTIBLE, "GASOLINA", FilterConditionEnumTypeEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoVehiculo", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesTipoVehiculo "+e);
			Assert.assertTrue("Falla findEntriesTipoVehiculo:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudRepuestoTest() {
		if(logger.isDebugEnabled())logger.debug("crudRepuestoTest:");
		
		SmparepRepuesto repuesto1 = new SmparepRepuesto();
		SmparepRepuesto repuesto2 = new SmparepRepuesto();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;
			SmparepSistema sistema=null;
			Long sistemaId=null;
			SmparepSubsistema subsistema=null;
			Long subsistemaId=null;
			SmparepTipoRepuesto tipo=null;
			Long tipoId=null;
			SmparepCategoriaTaller categoriaTaller=null;
			Long categoriaTallerId=null;
			SmparepUnidades unidad=null;
			Double precioUnidad=null;
			Double porcentajeIva=null;
			Integer periodoGarantia=null;
			String notas=null;
			Boolean aprobado=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Repuesto: ***
			codigo="REPUESTO1";
//*** SM-APPBUILDER:USER-CONTENT:END ***
			repuesto1.setCodigo(codigo);
			repuesto1.setNombre(nombre);
			repuesto1.setSistema(sistema);
			repuesto1.setSistemaId(sistemaId);
			repuesto1.setSubsistema(subsistema);
			repuesto1.setSubsistemaId(subsistemaId);
			repuesto1.setTipo(tipo);
			repuesto1.setTipoId(tipoId);
			repuesto1.setCategoriaTaller(categoriaTaller);
			repuesto1.setCategoriaTallerId(categoriaTallerId);
			repuesto1.setUnidad(unidad);
			repuesto1.setPrecioUnidad(precioUnidad);
			repuesto1.setPorcentajeIva(porcentajeIva);
			repuesto1.setPeriodoGarantia(periodoGarantia);
			repuesto1.setNotas(notas);
			repuesto1.setAprobado(aprobado);

			repuesto2.setCodigo(codigo);
			repuesto2.setNombre(nombre);
			repuesto2.setSistema(sistema);
			repuesto2.setSistemaId(sistemaId);
			repuesto2.setSubsistema(subsistema);
			repuesto2.setSubsistemaId(subsistemaId);
			repuesto2.setTipo(tipo);
			repuesto2.setTipoId(tipoId);
			repuesto2.setCategoriaTaller(categoriaTaller);
			repuesto2.setCategoriaTallerId(categoriaTallerId);
			repuesto2.setUnidad(unidad);
			repuesto2.setPrecioUnidad(precioUnidad);
			repuesto2.setPorcentajeIva(porcentajeIva);
			repuesto2.setPeriodoGarantia(periodoGarantia);
			repuesto2.setNotas(notas);
			repuesto2.setAprobado(aprobado);

			repuestosService.saveRepuesto(repuesto1);
			Assert.assertNotNull("save repuesto1:", repuesto1.getId());
			
			//Prueba update
			repuestosService.saveRepuesto(repuesto1);
								
			repuesto1 = repuestosService.getRepuestoById(repuesto1.getId());
			Assert.assertNotNull("Consulta por Id1:", repuesto1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			repuestosService.saveRepuesto(repuesto2);
			Assert.assertNotNull("save repuesto2:", repuesto2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			repuestosService.deleteRepuesto(repuesto1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			repuestosService.deleteRepuesto(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			repuestosService.canDeleteRepuesto(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			repuestosService.getRepuestoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesRepuestoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesRepuestoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = repuestosService.countRepuesto(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmparepRepuesto> list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterRepuestosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_SISTEMA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_SISTEMA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SISTEMA, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SISTEMA, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_SUBSISTEMA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_SUBSISTEMA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SUBSISTEMA, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SUBSISTEMA, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_TIPO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_TIPO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_TIPO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_TIPO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CATEGORIATALLER, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_CATEGORIATALLER, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_CATEGORIATALLER, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);
			

			//Filtro ENUM
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_UNIDAD, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_UNIDAD, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.FIELD_UNIDAD, "UNIDAD", FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterRepuestosApi.FIELD_UNIDAD, "UNIDAD", FilterConditionEnumTypeEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_PRECIOUNIDAD, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_PRECIOUNIDAD, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PRECIOUNIDAD, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PRECIOUNIDAD, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PRECIOUNIDAD, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PRECIOUNIDAD, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_PORCENTAJEIVA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_PORCENTAJEIVA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PORCENTAJEIVA, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PORCENTAJEIVA, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PORCENTAJEIVA, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PORCENTAJEIVA, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_PERIODOGARANTIA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_PERIODOGARANTIA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PERIODOGARANTIA, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PERIODOGARANTIA, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PERIODOGARANTIA, 1, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PERIODOGARANTIA, 1, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_NOTAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOTAS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_APROBADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_APROBADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.FIELD_APROBADO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.FIELD_APROBADO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = repuestosService.findEntriesRepuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuesto", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesRepuesto "+e);
			Assert.assertTrue("Falla findEntriesRepuesto:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudRepuestosPorTipoVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("crudRepuestosPorTipoVehiculoTest:");
		
		SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo1 = new SmparepRepuestosPorTipoVehiculo();
		SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo2 = new SmparepRepuestosPorTipoVehiculo();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			SmparepTipoVehiculo tipoVehiculo=null;
			Long tipoVehiculoId=null;
			SmparepRepuesto repuesto=null;
			Long repuestoId=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_RepuestosPorTipoVehiculo: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			repuestosPorTipoVehiculo1.setTipoVehiculo(tipoVehiculo);
			repuestosPorTipoVehiculo1.setTipoVehiculoId(tipoVehiculoId);
			repuestosPorTipoVehiculo1.setRepuesto(repuesto);
			repuestosPorTipoVehiculo1.setRepuestoId(repuestoId);

			repuestosPorTipoVehiculo2.setTipoVehiculo(tipoVehiculo);
			repuestosPorTipoVehiculo2.setTipoVehiculoId(tipoVehiculoId);
			repuestosPorTipoVehiculo2.setRepuesto(repuesto);
			repuestosPorTipoVehiculo2.setRepuestoId(repuestoId);

			repuestosService.saveRepuestosPorTipoVehiculo(repuestosPorTipoVehiculo1);
			Assert.assertNotNull("save repuestosPorTipoVehiculo1:", repuestosPorTipoVehiculo1.getId());
			
			//Prueba update
			repuestosService.saveRepuestosPorTipoVehiculo(repuestosPorTipoVehiculo1);
								
			repuestosPorTipoVehiculo1 = repuestosService.getRepuestosPorTipoVehiculoById(repuestosPorTipoVehiculo1.getId());
			Assert.assertNotNull("Consulta por Id1:", repuestosPorTipoVehiculo1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			repuestosService.deleteRepuestosPorTipoVehiculo(repuestosPorTipoVehiculo1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			repuestosService.deleteRepuestosPorTipoVehiculo(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			repuestosService.canDeleteRepuestosPorTipoVehiculo(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			repuestosService.getRepuestosPorTipoVehiculoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesRepuestosPorTipoVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesRepuestosPorTipoVehiculoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = repuestosService.countRepuestosPorTipoVehiculo(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmparepRepuestosPorTipoVehiculo> list = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosPorTipoVehiculo", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterRepuestosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosPorTipoVehiculo", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_TIPOVEHICULO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_TIPOVEHICULO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_TIPOVEHICULO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_TIPOVEHICULO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosPorTipoVehiculo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosPorTipoVehiculo", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_REPUESTO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_REPUESTO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_REPUESTO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_REPUESTO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosPorTipoVehiculo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosPorTipoVehiculo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosPorTipoVehiculo", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_APROBADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_APROBADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_APROBADO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.REPUESTOSPORTIPOVEHICULO_REPUESTO_APROBADO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = repuestosService.findEntriesRepuestosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosPorTipoVehiculo", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesRepuestosPorTipoVehiculo "+e);
			Assert.assertTrue("Falla findEntriesRepuestosPorTipoVehiculo:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudServicioTest() {
		if(logger.isDebugEnabled())logger.debug("crudServicioTest:");
		
		SmparepServicio servicio1 = new SmparepServicio();
		SmparepServicio servicio2 = new SmparepServicio();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;
			SmparepSistema sistema=null;
			Long sistemaId=null;
			SmparepSubsistema subsistema=null;
			Long subsistemaId=null;
			SmparepCategoriaTaller categoriaTaller=null;
			Long categoriaTallerId=null;
			Double precio=null;
			Double porcentajeIva=null;
			String notas=null;
			Boolean aprobado=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Servicio: ***
			codigo="SERVICIO1";
			
//*** SM-APPBUILDER:USER-CONTENT:END ***
			servicio1.setCodigo(codigo);
			servicio1.setNombre(nombre);
			servicio1.setSistema(sistema);
			servicio1.setSistemaId(sistemaId);
			servicio1.setSubsistema(subsistema);
			servicio1.setSubsistemaId(subsistemaId);
			servicio1.setCategoriaTaller(categoriaTaller);
			servicio1.setCategoriaTallerId(categoriaTallerId);
			servicio1.setPrecio(precio);
			servicio1.setPorcentajeIva(porcentajeIva);
			servicio1.setNotas(notas);
			servicio1.setAprobado(aprobado);

			servicio2.setCodigo(codigo);
			servicio2.setNombre(nombre);
			servicio2.setSistema(sistema);
			servicio2.setSistemaId(sistemaId);
			servicio2.setSubsistema(subsistema);
			servicio2.setSubsistemaId(subsistemaId);
			servicio2.setCategoriaTaller(categoriaTaller);
			servicio2.setCategoriaTallerId(categoriaTallerId);
			servicio2.setPrecio(precio);
			servicio2.setPorcentajeIva(porcentajeIva);
			servicio2.setNotas(notas);
			servicio2.setAprobado(aprobado);

			repuestosService.saveServicio(servicio1);
			Assert.assertNotNull("save servicio1:", servicio1.getId());
			
			//Prueba update
			repuestosService.saveServicio(servicio1);
								
			servicio1 = repuestosService.getServicioById(servicio1.getId());
			Assert.assertNotNull("Consulta por Id1:", servicio1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			repuestosService.saveServicio(servicio2);
			Assert.assertNotNull("save servicio2:", servicio2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			repuestosService.deleteServicio(servicio1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			repuestosService.deleteServicio(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			repuestosService.canDeleteServicio(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			repuestosService.getServicioById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesServicioTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesServicioTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = repuestosService.countServicio(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmparepServicio> list = repuestosService.findEntriesServicio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServicio", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterRepuestosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = repuestosService.findEntriesServicio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServicio", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesServicio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServicio", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesServicio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServicio", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_SISTEMA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_SISTEMA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SISTEMA, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SISTEMA, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesServicio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServicio", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_SUBSISTEMA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_SUBSISTEMA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SUBSISTEMA, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SUBSISTEMA, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesServicio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServicio", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_CATEGORIATALLER, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_CATEGORIATALLER, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_CATEGORIATALLER, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesServicio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServicio", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_PRECIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_PRECIO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PRECIO, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PRECIO, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PRECIO, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PRECIO, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = repuestosService.findEntriesServicio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServicio", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_PORCENTAJEIVA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_PORCENTAJEIVA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PORCENTAJEIVA, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PORCENTAJEIVA, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PORCENTAJEIVA, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_PORCENTAJEIVA, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = repuestosService.findEntriesServicio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServicio", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_NOTAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOTAS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesServicio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServicio", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_APROBADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_APROBADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.FIELD_APROBADO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.FIELD_APROBADO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = repuestosService.findEntriesServicio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServicio", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesServicio "+e);
			Assert.assertTrue("Falla findEntriesServicio:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudServiciosPorTipoVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("crudServiciosPorTipoVehiculoTest:");
		
		SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo1 = new SmparepServiciosPorTipoVehiculo();
		SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo2 = new SmparepServiciosPorTipoVehiculo();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			SmparepTipoVehiculo tipoVehiculo=null;
			Long tipoVehiculoId=null;
			SmparepServicio servicio=null;
			Long servicioId=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_ServiciosPorTipoVehiculo: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			serviciosPorTipoVehiculo1.setTipoVehiculo(tipoVehiculo);
			serviciosPorTipoVehiculo1.setTipoVehiculoId(tipoVehiculoId);
			serviciosPorTipoVehiculo1.setServicio(servicio);
			serviciosPorTipoVehiculo1.setServicioId(servicioId);

			serviciosPorTipoVehiculo2.setTipoVehiculo(tipoVehiculo);
			serviciosPorTipoVehiculo2.setTipoVehiculoId(tipoVehiculoId);
			serviciosPorTipoVehiculo2.setServicio(servicio);
			serviciosPorTipoVehiculo2.setServicioId(servicioId);

			repuestosService.saveServiciosPorTipoVehiculo(serviciosPorTipoVehiculo1);
			Assert.assertNotNull("save serviciosPorTipoVehiculo1:", serviciosPorTipoVehiculo1.getId());
			
			//Prueba update
			repuestosService.saveServiciosPorTipoVehiculo(serviciosPorTipoVehiculo1);
								
			serviciosPorTipoVehiculo1 = repuestosService.getServiciosPorTipoVehiculoById(serviciosPorTipoVehiculo1.getId());
			Assert.assertNotNull("Consulta por Id1:", serviciosPorTipoVehiculo1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			repuestosService.deleteServiciosPorTipoVehiculo(serviciosPorTipoVehiculo1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			repuestosService.deleteServiciosPorTipoVehiculo(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			repuestosService.canDeleteServiciosPorTipoVehiculo(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			repuestosService.getServiciosPorTipoVehiculoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesServiciosPorTipoVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesServiciosPorTipoVehiculoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = repuestosService.countServiciosPorTipoVehiculo(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmparepServiciosPorTipoVehiculo> list = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosPorTipoVehiculo", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterRepuestosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterRepuestosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosPorTipoVehiculo", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_TIPOVEHICULO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_TIPOVEHICULO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_TIPOVEHICULO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_TIPOVEHICULO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosPorTipoVehiculo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosPorTipoVehiculo", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.FIELD_SERVICIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.FIELD_SERVICIO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SERVICIO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterRepuestosApi.FIELD_SERVICIO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosPorTipoVehiculo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosPorTipoVehiculo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosPorTipoVehiculo", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_APROBADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_APROBADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_APROBADO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterRepuestosApi.SERVICIOSPORTIPOVEHICULO_SERVICIO_APROBADO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = repuestosService.findEntriesServiciosPorTipoVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosPorTipoVehiculo", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesServiciosPorTipoVehiculo "+e);
			Assert.assertTrue("Falla findEntriesServiciosPorTipoVehiculo:", false);
		}
	}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:customJunitMethods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
