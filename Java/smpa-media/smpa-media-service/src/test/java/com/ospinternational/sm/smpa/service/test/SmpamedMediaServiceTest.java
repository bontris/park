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
import java.time.LocalDateTime;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.service.domain.media.SmpamedArchivo;
import com.ospinternational.sm.smpa.service.bean.media.MediaService;
import com.ospinternational.sm.smpa.api.parameter.media.SmpamedArchivoCreateParameter;
import com.ospinternational.sm.smpa.api.defaults.enums.media.FilterMediaApi;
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
@ContextConfiguration(classes={SmpamedMediaTestConfig.class})
@Rollback(true) //Si true no guarda datos en db
public class SmpamedMediaServiceTest 
{

	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private MediaService mediaService;
	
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
		
		SmpamedArchivo archivo1 = new SmpamedArchivo();
		SmpamedArchivo archivo2 = new SmpamedArchivo();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String nombre=null;
			String codigo=null;
			String tipo=null;
			Boolean publico=null;
			String descripcion=null;
			String usuario=null;
			String ruta=null;
			LocalDateTime creacion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Archivo: ***
			codigo="ARCH1";
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			archivo1.setNombre(nombre);
			archivo1.setCodigo(codigo);
			archivo1.setTipo(tipo);
			archivo1.setPublico(publico);
			archivo1.setDescripcion(descripcion);
			archivo1.setUsuario(usuario);
			archivo1.setRuta(ruta);
			archivo1.setCreacion(creacion);

			archivo2.setNombre(nombre);
			archivo2.setCodigo(codigo);
			archivo2.setTipo(tipo);
			archivo2.setPublico(publico);
			archivo2.setDescripcion(descripcion);
			archivo2.setUsuario(usuario);
			archivo2.setRuta(ruta);
			archivo2.setCreacion(creacion);

			mediaService.saveArchivo(archivo1);
			Assert.assertNotNull("save archivo1:", archivo1.getId());
			
			//Prueba update
			mediaService.saveArchivo(archivo1);
								
			archivo1 = mediaService.getArchivoById(archivo1.getId());
			Assert.assertNotNull("Consulta por Id1:", archivo1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			mediaService.saveArchivo(archivo2);
			Assert.assertNotNull("save archivo2:", archivo2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			mediaService.deleteArchivo(archivo1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			mediaService.deleteArchivo(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			mediaService.canDeleteArchivo(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			mediaService.getArchivoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesArchivoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesArchivoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = mediaService.countArchivo(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpamedArchivo> list = mediaService.findEntriesArchivo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesArchivo", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterMediaApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterMediaApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterMediaApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterMediaApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = mediaService.findEntriesArchivo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesArchivo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterMediaApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = mediaService.findEntriesArchivo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesArchivo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterMediaApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = mediaService.findEntriesArchivo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesArchivo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterMediaApi.FIELD_TIPO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_TIPO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_TIPO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_TIPO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_TIPO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = mediaService.findEntriesArchivo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesArchivo", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterMediaApi.FIELD_PUBLICO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.FIELD_PUBLICO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterMediaApi.FIELD_PUBLICO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterMediaApi.FIELD_PUBLICO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = mediaService.findEntriesArchivo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesArchivo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterMediaApi.FIELD_DESCRIPCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = mediaService.findEntriesArchivo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesArchivo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterMediaApi.FIELD_USUARIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_USUARIO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = mediaService.findEntriesArchivo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesArchivo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterMediaApi.FIELD_RUTA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_RUTA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_RUTA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_RUTA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.FIELD_RUTA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = mediaService.findEntriesArchivo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesArchivo", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterMediaApi.FIELD_CREACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterMediaApi.FIELD_CREACION, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.FIELD_CREACION, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.FIELD_CREACION, FilterConditionWithoutValues.NONE));
			list = mediaService.findEntriesArchivo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesArchivo", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesArchivo "+e);
			Assert.assertTrue("Falla findEntriesArchivo:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createArchivoTest() {
		if(logger.isDebugEnabled())logger.debug("createArchivoTest:");
		
		try{
			Long id = null;
			String nombre=null;
			String codigo=null;
			String tipo=null;
			Boolean publico=null;
			String descripcion=null;
			String usuario=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Archivo: ***
			
			codigo="ARC1";
			nombre="archivo.txt";
			publico=true;

			String p1 = nombre;
			String p2 = codigo;
			String p3 = tipo;
			Boolean p4 = publico;
			String p5 = descripcion;
			String p6 = usuario;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = mediaService.createArchivo(
			p1 //nombre
			,p2 //codigo
			,p3 //tipo
			,p4 //publico
			,p5 //descripcion
			,p6 //usuario
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Archivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createArchivoTest:", e);
			Assert.fail("Excepcion en createArchivoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:customJunitMethods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
