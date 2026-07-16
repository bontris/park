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
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegUsuario;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegRol;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermisoRol;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermiso;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegOrganizacion;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegDominio;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegCategoriaTaller;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegAuditoriaUsuarios;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegCategoriaRol;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegAccion;
import com.ospinternational.sm.smpa.service.bean.seguridad.SeguridadService;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegDominioCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegAuditoriaUsuariosCreateParameter;
import com.ospinternational.sm.smpa.api.defaults.enums.seguridad.FilterSeguridadApi;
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

import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegAccion;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegCategoriaRol;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Pruebas Unitarias
 * @author OSP International
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
@EnableAsync
@ContextConfiguration(classes={SmpasegSeguridadTestConfig.class})
@Rollback(true) //Si true no guarda datos en db
public class SmpasegSeguridadServiceTest 
{

	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private SeguridadService seguridadService;
	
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
	public void crudDominioTest() {
		if(logger.isDebugEnabled())logger.debug("crudDominioTest:");
		
		SmpasegDominio dominio1 = new SmpasegDominio();
		SmpasegDominio dominio2 = new SmpasegDominio();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String nombre=null;
			Boolean habilitado=null;
			String codigo=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Dominio: ***
			codigo="sm";

//*** SM-APPBUILDER:USER-CONTENT:END ***
			dominio1.setNombre(nombre);
			dominio1.setHabilitado(habilitado);
			dominio1.setCodigo(codigo);

			dominio2.setNombre(nombre);
			dominio2.setHabilitado(habilitado);
			dominio2.setCodigo(codigo);

			seguridadService.saveDominio(dominio1);
			Assert.assertNotNull("save dominio1:", dominio1.getId());
			
			//Prueba update
			seguridadService.saveDominio(dominio1);
								
			dominio1 = seguridadService.getDominioById(dominio1.getId());
			Assert.assertNotNull("Consulta por Id1:", dominio1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			seguridadService.saveDominio(dominio2);
			Assert.assertNotNull("save dominio2:", dominio2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			seguridadService.deleteDominio(dominio1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			seguridadService.deleteDominio(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			seguridadService.canDeleteDominio(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			seguridadService.getDominioById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesDominioTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesDominioTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = seguridadService.countDominio(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpasegDominio> list = seguridadService.findEntriesDominio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesDominio", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterSeguridadApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = seguridadService.findEntriesDominio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesDominio", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesDominio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesDominio", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_HABILITADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_HABILITADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterSeguridadApi.FIELD_HABILITADO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterSeguridadApi.FIELD_HABILITADO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = seguridadService.findEntriesDominio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesDominio", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesDominio(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesDominio", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesDominio "+e);
			Assert.assertTrue("Falla findEntriesDominio:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createDominioTest() {
		if(logger.isDebugEnabled())logger.debug("createDominioTest:");
		
		try{
			Long id = null;
			String nombre=null;
			String codigo=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Dominio: ***
			
			codigo = "COD1";

			String p1 = nombre;
			String p2 = codigo;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = seguridadService.createDominio(
			p1 //nombre
			,p2 //codigo
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Dominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createDominioTest:", e);
			Assert.fail("Excepcion en createDominioTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudRolTest() {
		if(logger.isDebugEnabled())logger.debug("crudRolTest:");
		
		SmpasegRol rol1 = new SmpasegRol();
		SmpasegRol rol2 = new SmpasegRol();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;
			SmpasegCategoriaRol categoria=null;
			Integer nivel=null;
			String descripcion=null;
			LocalDateTime ultimoCambio=null;
			LocalDateTime creacion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Rol: ***
			codigo="ROL1";
			nombre="Rol1";
			categoria=SmpasegCategoriaRol.SUPERVISOR;
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			rol1.setCodigo(codigo);
			rol1.setNombre(nombre);
			rol1.setCategoria(categoria);
			rol1.setNivel(nivel);
			rol1.setDescripcion(descripcion);
			rol1.setUltimoCambio(ultimoCambio);
			rol1.setCreacion(creacion);

			rol2.setCodigo(codigo);
			rol2.setNombre(nombre);
			rol2.setCategoria(categoria);
			rol2.setNivel(nivel);
			rol2.setDescripcion(descripcion);
			rol2.setUltimoCambio(ultimoCambio);
			rol2.setCreacion(creacion);

			seguridadService.saveRol(rol1);
			Assert.assertNotNull("save rol1:", rol1.getId());
			
			//Prueba update
			seguridadService.saveRol(rol1);
								
			rol1 = seguridadService.getRolById(rol1.getId());
			Assert.assertNotNull("Consulta por Id1:", rol1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			seguridadService.saveRol(rol2);
			Assert.assertNotNull("save rol2:", rol2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			seguridadService.deleteRol(rol1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			seguridadService.deleteRol(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			seguridadService.canDeleteRol(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			seguridadService.getRolById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesRolTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesRolTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = seguridadService.countRol(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpasegRol> list = seguridadService.findEntriesRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRol", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterSeguridadApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = seguridadService.findEntriesRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRol", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRol", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRol", list);

			//Filtro ENUM
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_CATEGORIA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CATEGORIA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterSeguridadApi.FIELD_CATEGORIA, "ADMIN_DOMINIO", FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterSeguridadApi.FIELD_CATEGORIA, "ADMIN_DOMINIO", FilterConditionEnumTypeEnum.FIRST_NOT_EQUALS));					
			list = seguridadService.findEntriesRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRol", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_NIVEL, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_NIVEL, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_NIVEL, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_NIVEL, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_NIVEL, 1, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_NIVEL, 1, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = seguridadService.findEntriesRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRol", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_DESCRIPCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRol", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ULTIMOCAMBIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.FIELD_ULTIMOCAMBIO, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ULTIMOCAMBIO, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ULTIMOCAMBIO, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ULTIMOCAMBIO, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ULTIMOCAMBIO, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ULTIMOCAMBIO, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ULTIMOCAMBIO, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ULTIMOCAMBIO, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ULTIMOCAMBIO, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ULTIMOCAMBIO, FilterConditionWithoutValues.NONE));
			list = seguridadService.findEntriesRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRol", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_CREACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.FIELD_CREACION, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CREACION, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CREACION, FilterConditionWithoutValues.NONE));
			list = seguridadService.findEntriesRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRol", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesRol "+e);
			Assert.assertTrue("Falla findEntriesRol:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createRolTest() {
		if(logger.isDebugEnabled())logger.debug("createRolTest:");
		
		try{
			Long id = null;
			String codigo=null;
			String nombre=null;
			SmpasegCategoriaRol categoria=null;
			Integer nivel=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Rol: ***
			
			codigo = "ROL1";
			categoria=SmpasegCategoriaRol.ADMINISTRADOR;
			nivel=2;

			String p1 = codigo;
			String p2 = nombre;
			SmpasegCategoriaRol p3 = categoria;
			Integer p4 = nivel;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = seguridadService.createRol(
			p1 //codigo
			,p2 //nombre
			,p3 //categoria
			,p4 //nivel
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Rol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createRolTest:", e);
			Assert.fail("Excepcion en createRolTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudOrganizacionTest() {
		if(logger.isDebugEnabled())logger.debug("crudOrganizacionTest:");
		
		SmpasegOrganizacion organizacion1 = new SmpasegOrganizacion();
		SmpasegOrganizacion organizacion2 = new SmpasegOrganizacion();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;
			SmpasegCategoriaRol categoria=null;
			SmpasegCategoriaTaller categoriaTaller=null;
			Long categoriaTallerId=null;
			String logo=null;
			String email=null;
			String direccion=null;
			String nit=null;
			String observaciones=null;
			String correosNotificacion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Organizacion: ***
			codigo="ORG1";
			categoria=SmpasegCategoriaRol.TALLER;
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			organizacion1.setCodigo(codigo);
			organizacion1.setNombre(nombre);
			organizacion1.setCategoria(categoria);
			organizacion1.setCategoriaTaller(categoriaTaller);
			organizacion1.setCategoriaTallerId(categoriaTallerId);
			organizacion1.setLogo(logo);
			organizacion1.setEmail(email);
			organizacion1.setDireccion(direccion);
			organizacion1.setNit(nit);
			organizacion1.setObservaciones(observaciones);
			organizacion1.setCorreosNotificacion(correosNotificacion);

			organizacion2.setCodigo(codigo);
			organizacion2.setNombre(nombre);
			organizacion2.setCategoria(categoria);
			organizacion2.setCategoriaTaller(categoriaTaller);
			organizacion2.setCategoriaTallerId(categoriaTallerId);
			organizacion2.setLogo(logo);
			organizacion2.setEmail(email);
			organizacion2.setDireccion(direccion);
			organizacion2.setNit(nit);
			organizacion2.setObservaciones(observaciones);
			organizacion2.setCorreosNotificacion(correosNotificacion);

			seguridadService.saveOrganizacion(organizacion1);
			Assert.assertNotNull("save organizacion1:", organizacion1.getId());
			
			//Prueba update
			seguridadService.saveOrganizacion(organizacion1);
								
			organizacion1 = seguridadService.getOrganizacionById(organizacion1.getId());
			Assert.assertNotNull("Consulta por Id1:", organizacion1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			seguridadService.saveOrganizacion(organizacion2);
			Assert.assertNotNull("save organizacion2:", organizacion2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			seguridadService.deleteOrganizacion(organizacion1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			seguridadService.deleteOrganizacion(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			seguridadService.canDeleteOrganizacion(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			seguridadService.getOrganizacionById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesOrganizacionTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesOrganizacionTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = seguridadService.countOrganizacion(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpasegOrganizacion> list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterSeguridadApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);

			//Filtro ENUM
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_CATEGORIA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CATEGORIA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterSeguridadApi.FIELD_CATEGORIA, "ADMIN_DOMINIO", FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterSeguridadApi.FIELD_CATEGORIA, "ADMIN_DOMINIO", FilterConditionEnumTypeEnum.FIRST_NOT_EQUALS));					
			list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_CATEGORIATALLER, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_CATEGORIATALLER, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_CATEGORIATALLER, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_CATEGORIATALLER, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_LOGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_LOGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_LOGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_LOGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_LOGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_EMAIL, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_EMAIL, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_EMAIL, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_EMAIL, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_EMAIL, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_DIRECCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DIRECCION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DIRECCION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DIRECCION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DIRECCION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_NIT, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NIT, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NIT, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NIT, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NIT, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_OBSERVACIONES, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_OBSERVACIONES, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_OBSERVACIONES, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_OBSERVACIONES, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_OBSERVACIONES, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_CORREOSNOTIFICACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CORREOSNOTIFICACION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CORREOSNOTIFICACION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CORREOSNOTIFICACION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CORREOSNOTIFICACION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesOrganizacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrganizacion", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesOrganizacion "+e);
			Assert.assertTrue("Falla findEntriesOrganizacion:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createOrganizacionTest() {
		if(logger.isDebugEnabled())logger.debug("createOrganizacionTest:");
		
		try{
			Long id = null;
			String codigo=null;
			String nombre=null;
			SmpasegCategoriaRol categoria=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Organizacion: ***
			
			codigo = "COD1";
			categoria=SmpasegCategoriaRol.SUPERVISOR;
			
			
			String p1 = codigo;
			String p2 = nombre;
			SmpasegCategoriaRol p3 = categoria;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = seguridadService.createOrganizacion(
			p1 //codigo
			,p2 //nombre
			,p3 //categoria
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Organizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createOrganizacionTest:", e);
			Assert.fail("Excepcion en createOrganizacionTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudUsuarioTest() {
		if(logger.isDebugEnabled())logger.debug("crudUsuarioTest:");
		
		SmpasegUsuario usuario1 = new SmpasegUsuario();
		SmpasegUsuario usuario2 = new SmpasegUsuario();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String email=null;
			SmpasegRol rol=null;
			Long rolId=null;
			SmpasegOrganizacion organizacion=null;
			Long organizacionId=null;
			String password=null;
			Boolean habilitar=null;
			String nombre=null;
			String apellidos=null;
			String celular=null;
			LocalDateTime expiraPassword=null;
			LocalDateTime fechaActualizacion=null;
			LocalDateTime fechaCreacion=null;
			String area=null;
			SmpasegDominio dominio=null;
			Long dominioId=null;
			String pushKey=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Usuario: ***
			email="user@email.com";
			
			rol = new SmpasegRol();	
			rol.setCodigo("ROL1");
			rol.setNombre("Rol1");
			rol.setCategoria(SmpasegCategoriaRol.SUPERVISOR);
			seguridadService.saveRol(rol );	
			
			dominio = new SmpasegDominio();	
			dominio.setCodigo("sm");
			seguridadService.saveDominio(dominio );			

			rolId=rol.getId();
			dominioId=dominio.getId();
			password="";
//*** SM-APPBUILDER:USER-CONTENT:END ***
			usuario1.setEmail(email);
			usuario1.setRol(rol);
			usuario1.setRolId(rolId);
			usuario1.setOrganizacion(organizacion);
			usuario1.setOrganizacionId(organizacionId);
			usuario1.setPassword(password);
			usuario1.setHabilitar(habilitar);
			usuario1.setNombre(nombre);
			usuario1.setApellidos(apellidos);
			usuario1.setCelular(celular);
			usuario1.setExpiraPassword(expiraPassword);
			usuario1.setFechaActualizacion(fechaActualizacion);
			usuario1.setFechaCreacion(fechaCreacion);
			usuario1.setArea(area);
			usuario1.setDominio(dominio);
			usuario1.setDominioId(dominioId);
			usuario1.setPushKey(pushKey);

			usuario2.setEmail(email);
			usuario2.setRol(rol);
			usuario2.setRolId(rolId);
			usuario2.setOrganizacion(organizacion);
			usuario2.setOrganizacionId(organizacionId);
			usuario2.setPassword(password);
			usuario2.setHabilitar(habilitar);
			usuario2.setNombre(nombre);
			usuario2.setApellidos(apellidos);
			usuario2.setCelular(celular);
			usuario2.setExpiraPassword(expiraPassword);
			usuario2.setFechaActualizacion(fechaActualizacion);
			usuario2.setFechaCreacion(fechaCreacion);
			usuario2.setArea(area);
			usuario2.setDominio(dominio);
			usuario2.setDominioId(dominioId);
			usuario2.setPushKey(pushKey);

			seguridadService.saveUsuario(usuario1);
			Assert.assertNotNull("save usuario1:", usuario1.getId());
			
			//Prueba update
			seguridadService.saveUsuario(usuario1);
								
			usuario1 = seguridadService.getUsuarioById(usuario1.getId());
			Assert.assertNotNull("Consulta por Id1:", usuario1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			seguridadService.saveUsuario(usuario2);
			Assert.assertNotNull("save usuario2:", usuario2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			seguridadService.deleteUsuario(usuario1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			seguridadService.deleteUsuario(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			seguridadService.canDeleteUsuario(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			seguridadService.getUsuarioById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesUsuarioTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesUsuarioTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = seguridadService.countUsuario(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpasegUsuario> list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterSeguridadApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_EMAIL, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_EMAIL, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_EMAIL, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_EMAIL, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_EMAIL, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ROL, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ROL, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_ROL, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_ROL, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ORGANIZACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ORGANIZACION, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_ORGANIZACION, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_ORGANIZACION, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);
			

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_HABILITAR, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_HABILITAR, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterSeguridadApi.FIELD_HABILITAR, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterSeguridadApi.FIELD_HABILITAR, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_APELLIDOS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_APELLIDOS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_APELLIDOS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_APELLIDOS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_APELLIDOS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_CELULAR, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CELULAR, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CELULAR, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CELULAR, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CELULAR, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_EXPIRAPASSWORD, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.FIELD_EXPIRAPASSWORD, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_EXPIRAPASSWORD, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_EXPIRAPASSWORD, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_EXPIRAPASSWORD, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_EXPIRAPASSWORD, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_EXPIRAPASSWORD, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_EXPIRAPASSWORD, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_EXPIRAPASSWORD, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_EXPIRAPASSWORD, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_EXPIRAPASSWORD, FilterConditionWithoutValues.NONE));
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_FECHAACTUALIZACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.FIELD_FECHAACTUALIZACION, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHAACTUALIZACION, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHAACTUALIZACION, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHAACTUALIZACION, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHAACTUALIZACION, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHAACTUALIZACION, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHAACTUALIZACION, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHAACTUALIZACION, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHAACTUALIZACION, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHAACTUALIZACION, FilterConditionWithoutValues.NONE));
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_FECHACREACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.FIELD_FECHACREACION, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.NONE));
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_AREA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_AREA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_AREA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_AREA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_AREA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_DOMINIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_DOMINIO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_DOMINIO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_DOMINIO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_PUSHKEY, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_PUSHKEY, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_PUSHKEY, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_PUSHKEY, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_PUSHKEY, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesUsuario(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesUsuario", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesUsuario "+e);
			Assert.assertTrue("Falla findEntriesUsuario:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createUsuarioTest() {
		if(logger.isDebugEnabled())logger.debug("createUsuarioTest:");
		
		try{
			Long id = null;
			String email=null;
			SmpasegRol rol=null;
			SmpasegOrganizacion organizacion=null;
			String nombre=null;
			String apellidos=null;
			String celular=null;
			LocalDateTime expiraPassword=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Usuario: ***
			
			seguridadService.createDominio("sm", "sm");
			Long rolId = seguridadService.createRol("ROL1", "ROL1", SmpasegCategoriaRol.ADMINISTRADOR, 3);
			rol=seguridadService.getRolById(rolId);
			Long organizacionId = seguridadService.createOrganizacion("ORG1", "ORG1", SmpasegCategoriaRol.ADMINISTRADOR);
			organizacion=seguridadService.getOrganizacionById(organizacionId);
			
			email="a@b.com";

			String p1 = email;
			String p2 = rol.getCodigo();
			String p3 = organizacion.getCodigo();
			String p4 = nombre;
			String p5 = apellidos;
			String p6 = celular;
			LocalDateTime p7 = expiraPassword;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = seguridadService.createUsuario(
			p1 //email
			,p2 //rol
			,p3 //organizacion
			,p4 //nombre
			,p5 //apellidos
			,p6 //celular
			,p7 //expiraPassword
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Usuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createUsuarioTest:", e);
			Assert.fail("Excepcion en createUsuarioTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudPermisoTest() {
		if(logger.isDebugEnabled())logger.debug("crudPermisoTest:");
		
		SmpasegPermiso permiso1 = new SmpasegPermiso();
		SmpasegPermiso permiso2 = new SmpasegPermiso();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String descripcion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Permiso: ***
			codigo="PERMISO1";
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			permiso1.setCodigo(codigo);
			permiso1.setDescripcion(descripcion);

			permiso2.setCodigo(codigo);
			permiso2.setDescripcion(descripcion);

			seguridadService.savePermiso(permiso1);
			Assert.assertNotNull("save permiso1:", permiso1.getId());
			
			//Prueba update
			seguridadService.savePermiso(permiso1);
								
			permiso1 = seguridadService.getPermisoById(permiso1.getId());
			Assert.assertNotNull("Consulta por Id1:", permiso1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			seguridadService.savePermiso(permiso2);
			Assert.assertNotNull("save permiso2:", permiso2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			seguridadService.deletePermiso(permiso1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			seguridadService.deletePermiso(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			seguridadService.canDeletePermiso(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			seguridadService.getPermisoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesPermisoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesPermisoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = seguridadService.countPermiso(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpasegPermiso> list = seguridadService.findEntriesPermiso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPermiso", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterSeguridadApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = seguridadService.findEntriesPermiso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPermiso", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesPermiso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPermiso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_DESCRIPCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesPermiso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPermiso", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesPermiso "+e);
			Assert.assertTrue("Falla findEntriesPermiso:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createPermisoTest() {
		if(logger.isDebugEnabled())logger.debug("createPermisoTest:");
		
		try{
			Long id = null;
			String codigo=null;
			String descripcion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Permiso: ***
			
			codigo="PERM1";

			String p1 = codigo;
			String p2 = descripcion;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = seguridadService.createPermiso(
			p1 //codigo
			,p2 //descripcion
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Permiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createPermisoTest:", e);
			Assert.fail("Excepcion en createPermisoTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudPermisoRolTest() {
		if(logger.isDebugEnabled())logger.debug("crudPermisoRolTest:");
		
		SmpasegPermisoRol permisoRol1 = new SmpasegPermisoRol();
		SmpasegPermisoRol permisoRol2 = new SmpasegPermisoRol();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			SmpasegRol rol=null;
			Long rolId=null;
			SmpasegPermiso permiso=null;
			Long permisoId=null;
			LocalDateTime fechaCreacion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_PermisoRol: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			permisoRol1.setRol(rol);
			permisoRol1.setRolId(rolId);
			permisoRol1.setPermiso(permiso);
			permisoRol1.setPermisoId(permisoId);
			permisoRol1.setFechaCreacion(fechaCreacion);

			permisoRol2.setRol(rol);
			permisoRol2.setRolId(rolId);
			permisoRol2.setPermiso(permiso);
			permisoRol2.setPermisoId(permisoId);
			permisoRol2.setFechaCreacion(fechaCreacion);

			seguridadService.savePermisoRol(permisoRol1);
			Assert.assertNotNull("save permisoRol1:", permisoRol1.getId());
			
			//Prueba update
			seguridadService.savePermisoRol(permisoRol1);
								
			permisoRol1 = seguridadService.getPermisoRolById(permisoRol1.getId());
			Assert.assertNotNull("Consulta por Id1:", permisoRol1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			seguridadService.deletePermisoRol(permisoRol1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			seguridadService.deletePermisoRol(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			seguridadService.canDeletePermisoRol(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			seguridadService.getPermisoRolById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesPermisoRolTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesPermisoRolTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = seguridadService.countPermisoRol(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpasegPermisoRol> list = seguridadService.findEntriesPermisoRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPermisoRol", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterSeguridadApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = seguridadService.findEntriesPermisoRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPermisoRol", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ROL, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ROL, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_ROL, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_ROL, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = seguridadService.findEntriesPermisoRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPermisoRol", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_PERMISO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_PERMISO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_PERMISO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_PERMISO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = seguridadService.findEntriesPermisoRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPermisoRol", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_FECHACREACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.FIELD_FECHACREACION, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHACREACION, FilterConditionWithoutValues.NONE));
			list = seguridadService.findEntriesPermisoRol(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPermisoRol", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesPermisoRol "+e);
			Assert.assertTrue("Falla findEntriesPermisoRol:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createPermisoRolTest() {
		if(logger.isDebugEnabled())logger.debug("createPermisoRolTest:");
		
		try{
			Long id = null;
			SmpasegRol rol=null;
			SmpasegPermiso permiso=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_PermisoRol: ***
			
			Long rolId = seguridadService.createRol("ROL1", "ROL1", SmpasegCategoriaRol.ADMINISTRADOR, 3);
			rol=seguridadService.getRolById(rolId);
			Long permisoId=seguridadService.createPermiso("PERM1", "");
			permiso=seguridadService.getPermisoById(permisoId);
			

			String p1 = rol.getCodigo();
			String p2 = permiso.getCodigo();

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = seguridadService.createPermisoRol(
			p1 //rol
			,p2 //permiso
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_PermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createPermisoRolTest:", e);
			Assert.fail("Excepcion en createPermisoRolTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudAuditoriaUsuariosTest() {
		if(logger.isDebugEnabled())logger.debug("crudAuditoriaUsuariosTest:");
		
		SmpasegAuditoriaUsuarios auditoriaUsuarios1 = new SmpasegAuditoriaUsuarios();
		SmpasegAuditoriaUsuarios auditoriaUsuarios2 = new SmpasegAuditoriaUsuarios();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			SmpasegAccion accion=null;
			LocalDateTime fecha=null;
			SmpasegUsuario usuario=null;
			Long usuarioId=null;
			String detalle=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_AuditoriaUsuarios: ***
			accion=SmpasegAccion.CAMBIO;
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			auditoriaUsuarios1.setAccion(accion);
			auditoriaUsuarios1.setFecha(fecha);
			auditoriaUsuarios1.setUsuario(usuario);
			auditoriaUsuarios1.setUsuarioId(usuarioId);
			auditoriaUsuarios1.setDetalle(detalle);

			auditoriaUsuarios2.setAccion(accion);
			auditoriaUsuarios2.setFecha(fecha);
			auditoriaUsuarios2.setUsuario(usuario);
			auditoriaUsuarios2.setUsuarioId(usuarioId);
			auditoriaUsuarios2.setDetalle(detalle);

			seguridadService.saveAuditoriaUsuarios(auditoriaUsuarios1);
			Assert.assertNotNull("save auditoriaUsuarios1:", auditoriaUsuarios1.getId());
			
			//Prueba update
			seguridadService.saveAuditoriaUsuarios(auditoriaUsuarios1);
								
			auditoriaUsuarios1 = seguridadService.getAuditoriaUsuariosById(auditoriaUsuarios1.getId());
			Assert.assertNotNull("Consulta por Id1:", auditoriaUsuarios1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			seguridadService.deleteAuditoriaUsuarios(auditoriaUsuarios1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			seguridadService.deleteAuditoriaUsuarios(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			seguridadService.canDeleteAuditoriaUsuarios(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			seguridadService.getAuditoriaUsuariosById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesAuditoriaUsuariosTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesAuditoriaUsuariosTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = seguridadService.countAuditoriaUsuarios(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpasegAuditoriaUsuarios> list = seguridadService.findEntriesAuditoriaUsuarios(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesAuditoriaUsuarios", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterSeguridadApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = seguridadService.findEntriesAuditoriaUsuarios(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesAuditoriaUsuarios", list);
			

			//Filtro ENUM
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ACCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_ACCION, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterSeguridadApi.FIELD_ACCION, "LOGIN", FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterSeguridadApi.FIELD_ACCION, "LOGIN", FilterConditionEnumTypeEnum.FIRST_NOT_EQUALS));					
			list = seguridadService.findEntriesAuditoriaUsuarios(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesAuditoriaUsuarios", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_FECHA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterSeguridadApi.FIELD_FECHA, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHA, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_FECHA, FilterConditionWithoutValues.NONE));
			list = seguridadService.findEntriesAuditoriaUsuarios(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesAuditoriaUsuarios", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_USUARIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterSeguridadApi.FIELD_USUARIO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_USUARIO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterSeguridadApi.FIELD_USUARIO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = seguridadService.findEntriesAuditoriaUsuarios(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesAuditoriaUsuarios", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesAuditoriaUsuarios "+e);
			Assert.assertTrue("Falla findEntriesAuditoriaUsuarios:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createAuditoriaUsuariosTest() {
		if(logger.isDebugEnabled())logger.debug("createAuditoriaUsuariosTest:");
		
		try{
			Long id = null;
			SmpasegAccion accion=null;
			SmpasegUsuario usuario=null;
			String detalle=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_AuditoriaUsuarios: ***
			
			seguridadService.createDominio("sm", "sm");
			Long rolId = seguridadService.createRol("ROL1", "ROL1", SmpasegCategoriaRol.ADMINISTRADOR, 3);
			SmpasegRol rol = seguridadService.getRolById(rolId);
			Long organizacionId = seguridadService.createOrganizacion("ORG1", "ORG1", SmpasegCategoriaRol.ADMINISTRADOR);
			SmpasegOrganizacion organizacion = seguridadService.getOrganizacionById(organizacionId);
			Long usuarioId = seguridadService.createUsuario("a@b.com", rol.getCodigo(), organizacion.getCodigo(), null, null, null, null);
			usuario = seguridadService.getUsuarioById(usuarioId);

			accion=SmpasegAccion.CAMBIO;
			
			SmpasegAccion p1 = accion;
			String p2 = usuario.getEmail();
			String p3 = detalle;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = seguridadService.createAuditoriaUsuarios(
			p1 //accion
			,p2 //usuario
			,p3 //detalle
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_AuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createAuditoriaUsuariosTest:", e);
			Assert.fail("Excepcion en createAuditoriaUsuariosTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudCategoriaTallerTest() {
		if(logger.isDebugEnabled())logger.debug("crudCategoriaTallerTest:");
		
		SmpasegCategoriaTaller categoriaTaller1 = new SmpasegCategoriaTaller();
		SmpasegCategoriaTaller categoriaTaller2 = new SmpasegCategoriaTaller();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String descripcion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_CategoriaTaller: ***
			codigo="CAT1";
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			categoriaTaller1.setCodigo(codigo);
			categoriaTaller1.setDescripcion(descripcion);

			categoriaTaller2.setCodigo(codigo);
			categoriaTaller2.setDescripcion(descripcion);

			seguridadService.saveCategoriaTaller(categoriaTaller1);
			Assert.assertNotNull("save categoriaTaller1:", categoriaTaller1.getId());
			
			//Prueba update
			seguridadService.saveCategoriaTaller(categoriaTaller1);
								
			categoriaTaller1 = seguridadService.getCategoriaTallerById(categoriaTaller1.getId());
			Assert.assertNotNull("Consulta por Id1:", categoriaTaller1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			seguridadService.saveCategoriaTaller(categoriaTaller2);
			Assert.assertNotNull("save categoriaTaller2:", categoriaTaller2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			seguridadService.deleteCategoriaTaller(categoriaTaller1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			seguridadService.deleteCategoriaTaller(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			seguridadService.canDeleteCategoriaTaller(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			seguridadService.getCategoriaTallerById(999999999L);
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
			int count = seguridadService.countCategoriaTaller(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpasegCategoriaTaller> list = seguridadService.findEntriesCategoriaTaller(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesCategoriaTaller", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterSeguridadApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterSeguridadApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = seguridadService.findEntriesCategoriaTaller(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesCategoriaTaller", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesCategoriaTaller(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesCategoriaTaller", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterSeguridadApi.FIELD_DESCRIPCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = seguridadService.findEntriesCategoriaTaller(filterList, FindEntriesUtil.getPagination(10));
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
			
			codigo = "COD1";

			String p1 = codigo;
			String p2 = descripcion;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = seguridadService.createCategoriaTaller(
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
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:customJunitMethods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
