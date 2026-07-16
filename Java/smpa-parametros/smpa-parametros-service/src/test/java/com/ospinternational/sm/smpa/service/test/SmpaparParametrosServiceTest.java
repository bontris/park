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
import java.time.LocalDate;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparParametro;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparFestivos;
import com.ospinternational.sm.smpa.service.bean.parametros.ParametrosService;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;
import com.ospinternational.sm.smpa.api.defaults.enums.parametros.FilterParametrosApi;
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


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Pruebas Unitarias
 * @author OSP International
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
@EnableAsync
@ContextConfiguration(classes={SmpaparParametrosTestConfig.class})
@Rollback(true) //Si true no guarda datos en db
public class SmpaparParametrosServiceTest 
{

	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private ParametrosService parametrosService;
	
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
		
		SmpaparParametro parametro1 = new SmpaparParametro();
		SmpaparParametro parametro2 = new SmpaparParametro();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String valor=null;
			String descripcion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Parametro: ***

			codigo = "COD1";
//*** SM-APPBUILDER:USER-CONTENT:END ***
			parametro1.setCodigo(codigo);
			parametro1.setValor(valor);
			parametro1.setDescripcion(descripcion);

			parametro2.setCodigo(codigo);
			parametro2.setValor(valor);
			parametro2.setDescripcion(descripcion);

			parametrosService.saveParametro(parametro1);
			Assert.assertNotNull("save parametro1:", parametro1.getId());
			
			//Prueba update
			parametrosService.saveParametro(parametro1);
								
			parametro1 = parametrosService.getParametroById(parametro1.getId());
			Assert.assertNotNull("Consulta por Id1:", parametro1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			parametrosService.saveParametro(parametro2);
			Assert.assertNotNull("save parametro2:", parametro2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			parametrosService.deleteParametro(parametro1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			parametrosService.deleteParametro(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			parametrosService.canDeleteParametro(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			parametrosService.getParametroById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesParametroTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesParametroTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = parametrosService.countParametro(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaparParametro> list = parametrosService.findEntriesParametro(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesParametro", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterParametrosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterParametrosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterParametrosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterParametrosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = parametrosService.findEntriesParametro(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesParametro", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterParametrosApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = parametrosService.findEntriesParametro(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesParametro", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterParametrosApi.FIELD_VALOR, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_VALOR, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_VALOR, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_VALOR, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_VALOR, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = parametrosService.findEntriesParametro(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesParametro", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterParametrosApi.FIELD_DESCRIPCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = parametrosService.findEntriesParametro(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesParametro", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesParametro "+e);
			Assert.assertTrue("Falla findEntriesParametro:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createParametroTest() {
		if(logger.isDebugEnabled())logger.debug("createParametroTest:");
		
		try{
			Long id = null;
			String codigo=null;
			String valor=null;
			String descripcion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Parametro: ***

			//TODO Completar asigancion campos para pruebas unitarias
			codigo = "COD1";			
			String p1 = codigo;
			String p2 = valor;
			String p3 = descripcion;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = parametrosService.createParametro(
			p1 //codigo
			,p2 //valor
			,p3 //descripcion
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Parametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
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
		
		SmpaparFestivos festivos1 = new SmpaparFestivos();
		SmpaparFestivos festivos2 = new SmpaparFestivos();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			LocalDate fecha=null;
			String descripcion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Festivos: ***
			fecha=LocalDate.of(2023, 5, 30);
			descripcion="festivo1";
			codigo="FESTI1-2023";

//*** SM-APPBUILDER:USER-CONTENT:END ***
			festivos1.setCodigo(codigo);
			festivos1.setFecha(fecha);
			festivos1.setDescripcion(descripcion);

			festivos2.setCodigo(codigo);
			festivos2.setFecha(fecha);
			festivos2.setDescripcion(descripcion);

			parametrosService.saveFestivos(festivos1);
			Assert.assertNotNull("save festivos1:", festivos1.getId());
			
			//Prueba update
			parametrosService.saveFestivos(festivos1);
								
			festivos1 = parametrosService.getFestivosById(festivos1.getId());
			Assert.assertNotNull("Consulta por Id1:", festivos1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			parametrosService.saveFestivos(festivos2);
			Assert.assertNotNull("save festivos2:", festivos2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			parametrosService.deleteFestivos(festivos1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			parametrosService.deleteFestivos(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			parametrosService.canDeleteFestivos(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			parametrosService.getFestivosById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesFestivosTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesFestivosTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = parametrosService.countFestivos(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaparFestivos> list = parametrosService.findEntriesFestivos(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFestivos", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterParametrosApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterParametrosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterParametrosApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterParametrosApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = parametrosService.findEntriesFestivos(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFestivos", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterParametrosApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = parametrosService.findEntriesFestivos(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFestivos", list);
			
			//Filtro fecha DATE
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterParametrosApi.FIELD_FECHA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterParametrosApi.FIELD_FECHA, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterParametrosApi.FIELD_FECHA, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterParametrosApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterParametrosApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterParametrosApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterParametrosApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterParametrosApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterParametrosApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterParametrosApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterParametrosApi.FIELD_FECHA, FilterConditionWithoutValues.NONE));
			list = parametrosService.findEntriesFestivos(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFestivos", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterParametrosApi.FIELD_DESCRIPCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterParametrosApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = parametrosService.findEntriesFestivos(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFestivos", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesFestivos "+e);
			Assert.assertTrue("Falla findEntriesFestivos:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createFestivosTest() {
		if(logger.isDebugEnabled())logger.debug("createFestivosTest:");
		
		try{
			Long id = null;
			LocalDate fecha=null;
			String descripcion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Festivos: ***

			fecha=LocalDate.of(2023, 5, 1);
			descripcion="Dia del trabajo";
			LocalDate p1 = fecha;
			String p2 = descripcion;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = parametrosService.createFestivos(
			p1 //fecha
			,p2 //descripcion
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Festivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createFestivosTest:", e);
			Assert.fail("Excepcion en createFestivosTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:customJunitMethods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
