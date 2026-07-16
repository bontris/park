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
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataReportes;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;
import com.ospinternational.sm.smpa.service.domain.enums.reportes.SmpadataTipoNotificacion;
import com.ospinternational.sm.smpa.service.bean.reportes.ReportesService;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;
import com.ospinternational.sm.smpa.api.defaults.enums.reportes.FilterReportesApi;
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

import java.time.LocalDateTime;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Pruebas Unitarias
 * @author OSP International
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
@EnableAsync
@ContextConfiguration(classes={SmpadataReportesTestConfig.class})
@Rollback(true) //Si true no guarda datos en db
public class SmpadataReportesServiceTest 
{

	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private ReportesService reportesService;
	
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
		
		SmpadataTema tema1 = new SmpadataTema();
		SmpadataTema tema2 = new SmpadataTema();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;
			Boolean habilitado=null;
			Boolean habilitadoPerfilAdministrador=null;
			Boolean habilitadoPerfilSupervisor=null;
			Boolean habilitadoPerfilEntidad=null;
			Boolean habilitadoPerfilTaller=null;
			Boolean habilitadoEmail=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Tema: ***
			codigo="TEMA1";
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			tema1.setCodigo(codigo);
			tema1.setNombre(nombre);
			tema1.setHabilitado(habilitado);
			tema1.setHabilitadoPerfilAdministrador(habilitadoPerfilAdministrador);
			tema1.setHabilitadoPerfilSupervisor(habilitadoPerfilSupervisor);
			tema1.setHabilitadoPerfilEntidad(habilitadoPerfilEntidad);
			tema1.setHabilitadoPerfilTaller(habilitadoPerfilTaller);
			tema1.setHabilitadoEmail(habilitadoEmail);

			tema2.setCodigo(codigo);
			tema2.setNombre(nombre);
			tema2.setHabilitado(habilitado);
			tema2.setHabilitadoPerfilAdministrador(habilitadoPerfilAdministrador);
			tema2.setHabilitadoPerfilSupervisor(habilitadoPerfilSupervisor);
			tema2.setHabilitadoPerfilEntidad(habilitadoPerfilEntidad);
			tema2.setHabilitadoPerfilTaller(habilitadoPerfilTaller);
			tema2.setHabilitadoEmail(habilitadoEmail);

			reportesService.saveTema(tema1);
			Assert.assertNotNull("save tema1:", tema1.getId());
			
			//Prueba update
			reportesService.saveTema(tema1);
								
			tema1 = reportesService.getTemaById(tema1.getId());
			Assert.assertNotNull("Consulta por Id1:", tema1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			reportesService.saveTema(tema2);
			Assert.assertNotNull("save tema2:", tema2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			reportesService.deleteTema(tema1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			reportesService.deleteTema(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			reportesService.canDeleteTema(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			reportesService.getTemaById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesTemaTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesTemaTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = reportesService.countTema(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpadataTema> list = reportesService.findEntriesTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTema", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterReportesApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = reportesService.findEntriesTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTema", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTema", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTema", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_HABILITADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_HABILITADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = reportesService.findEntriesTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTema", list);
			

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_HABILITADOPERFILADMINISTRADOR, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_HABILITADOPERFILADMINISTRADOR, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADOPERFILADMINISTRADOR, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADOPERFILADMINISTRADOR, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = reportesService.findEntriesTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTema", list);
			

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_HABILITADOPERFILSUPERVISOR, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_HABILITADOPERFILSUPERVISOR, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADOPERFILSUPERVISOR, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADOPERFILSUPERVISOR, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = reportesService.findEntriesTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTema", list);
			

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_HABILITADOPERFILENTIDAD, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_HABILITADOPERFILENTIDAD, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADOPERFILENTIDAD, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADOPERFILENTIDAD, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = reportesService.findEntriesTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTema", list);
			

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_HABILITADOPERFILTALLER, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_HABILITADOPERFILTALLER, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADOPERFILTALLER, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADOPERFILTALLER, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = reportesService.findEntriesTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTema", list);
			

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_HABILITADOEMAIL, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_HABILITADOEMAIL, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADOEMAIL, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_HABILITADOEMAIL, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = reportesService.findEntriesTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTema", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesTema "+e);
			Assert.assertTrue("Falla findEntriesTema:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createTemaTest() {
		if(logger.isDebugEnabled())logger.debug("createTemaTest:");
		
		try{
			Long id = null;
			String codigo=null;
			String nombre=null;
			Boolean habilitado=null;
			Boolean habilitadoPerfilAdministrador=null;
			Boolean habilitadoPerfilSupervisor=null;
			Boolean habilitadoPerfilEntidad=null;
			Boolean habilitadoPerfilTaller=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Tema: ***
			
			codigo = "TEMA1";
			nombre="tema prueba";

			String p1 = codigo;
			String p2 = nombre;
			Boolean p3 = habilitado;
			Boolean p4 = habilitadoPerfilAdministrador;
			Boolean p5 = habilitadoPerfilSupervisor;
			Boolean p6 = habilitadoPerfilEntidad;
			Boolean p7 = habilitadoPerfilTaller;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = reportesService.createTema(
			p1 //codigo
			,p2 //nombre
			,p3 //habilitado
			,p4 //habilitadoPerfilAdministrador
			,p5 //habilitadoPerfilSupervisor
			,p6 //habilitadoPerfilEntidad
			,p7 //habilitadoPerfilTaller
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createTemaTest:", e);
			Assert.fail("Excepcion en createTemaTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudSuscripcionTemaTest() {
		if(logger.isDebugEnabled())logger.debug("crudSuscripcionTemaTest:");
		
		SmpadataSuscripcionTema suscripcionTema1 = new SmpadataSuscripcionTema();
		SmpadataSuscripcionTema suscripcionTema2 = new SmpadataSuscripcionTema();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			SmpadataTema tema=null;
			Long temaId=null;
			Long usuarioId=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_SuscripcionTema: ***
			temaId = reportesService.createTema("TEMA1", null, true, true, false, false, false);
			usuarioId=1L;
//*** SM-APPBUILDER:USER-CONTENT:END ***
			suscripcionTema1.setTema(tema);
			suscripcionTema1.setTemaId(temaId);
			suscripcionTema1.setUsuarioId(usuarioId);

			suscripcionTema2.setTema(tema);
			suscripcionTema2.setTemaId(temaId);
			suscripcionTema2.setUsuarioId(usuarioId);

			reportesService.saveSuscripcionTema(suscripcionTema1);
			Assert.assertNotNull("save suscripcionTema1:", suscripcionTema1.getId());
			
			//Prueba update
			reportesService.saveSuscripcionTema(suscripcionTema1);
								
			suscripcionTema1 = reportesService.getSuscripcionTemaById(suscripcionTema1.getId());
			Assert.assertNotNull("Consulta por Id1:", suscripcionTema1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			reportesService.deleteSuscripcionTema(suscripcionTema1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			reportesService.deleteSuscripcionTema(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			reportesService.canDeleteSuscripcionTema(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			reportesService.getSuscripcionTemaById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesSuscripcionTemaTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesSuscripcionTemaTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = reportesService.countSuscripcionTema(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpadataSuscripcionTema> list = reportesService.findEntriesSuscripcionTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSuscripcionTema", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterReportesApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = reportesService.findEntriesSuscripcionTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSuscripcionTema", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_TEMA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_TEMA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterReportesApi.FIELD_TEMA, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterReportesApi.FIELD_TEMA, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = reportesService.findEntriesSuscripcionTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSuscripcionTema", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_USUARIOID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_USUARIOID, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_USUARIOID, 1L, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_USUARIOID, 1L, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_USUARIOID, 1L, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_USUARIOID, 1L, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = reportesService.findEntriesSuscripcionTema(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesSuscripcionTema", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesSuscripcionTema "+e);
			Assert.assertTrue("Falla findEntriesSuscripcionTema:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createSuscripcionTemaTest() {
		if(logger.isDebugEnabled())logger.debug("createSuscripcionTemaTest:");
		
		try{
			Long id = null;
			SmpadataTema tema=null;
			Long usuarioId=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_SuscripcionTema: ***
			
			id = reportesService.createTema("TEMA1", null, true, true, false, false, false);
			tema = reportesService.getTemaById(id);
			
			usuarioId = 2L;

			Long p1 = tema.getId();
			Long p2 = usuarioId;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = reportesService.createSuscripcionTema(
			p1 //tema
			,p2 //usuarioId
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createSuscripcionTemaTest:", e);
			Assert.fail("Excepcion en createSuscripcionTemaTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudMensajeTest() {
		if(logger.isDebugEnabled())logger.debug("crudMensajeTest:");
		
		SmpadataMensaje mensaje1 = new SmpadataMensaje();
		SmpadataMensaje mensaje2 = new SmpadataMensaje();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			SmpadataTema tema=null;
			Long temaId=null;
			String asunto=null;
			String contenido=null;
			LocalDateTime fechaEnvio=null;
			LocalDateTime creacion=null;
			String usuarioCreacion=null;
			Boolean procesado=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Mensaje: ***
			temaId = reportesService.createTema("TEMA1", null, true, true, false, false, false);
			
			asunto="Asunto";
			contenido="contenido";
			
//*** SM-APPBUILDER:USER-CONTENT:END ***
			mensaje1.setTema(tema);
			mensaje1.setTemaId(temaId);
			mensaje1.setAsunto(asunto);
			mensaje1.setContenido(contenido);
			mensaje1.setFechaEnvio(fechaEnvio);
			mensaje1.setCreacion(creacion);
			mensaje1.setUsuarioCreacion(usuarioCreacion);
			mensaje1.setProcesado(procesado);

			mensaje2.setTema(tema);
			mensaje2.setTemaId(temaId);
			mensaje2.setAsunto(asunto);
			mensaje2.setContenido(contenido);
			mensaje2.setFechaEnvio(fechaEnvio);
			mensaje2.setCreacion(creacion);
			mensaje2.setUsuarioCreacion(usuarioCreacion);
			mensaje2.setProcesado(procesado);

			reportesService.saveMensaje(mensaje1);
			Assert.assertNotNull("save mensaje1:", mensaje1.getId());
			
			//Prueba update
			reportesService.saveMensaje(mensaje1);
								
			mensaje1 = reportesService.getMensajeById(mensaje1.getId());
			Assert.assertNotNull("Consulta por Id1:", mensaje1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			reportesService.deleteMensaje(mensaje1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			reportesService.deleteMensaje(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			reportesService.canDeleteMensaje(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			reportesService.getMensajeById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesMensajeTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesMensajeTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = reportesService.countMensaje(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpadataMensaje> list = reportesService.findEntriesMensaje(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMensaje", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterReportesApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = reportesService.findEntriesMensaje(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMensaje", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_TEMA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_TEMA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterReportesApi.FIELD_TEMA, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterReportesApi.FIELD_TEMA, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = reportesService.findEntriesMensaje(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMensaje", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_ASUNTO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_ASUNTO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_ASUNTO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_ASUNTO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_ASUNTO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesMensaje(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMensaje", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_CONTENIDO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CONTENIDO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CONTENIDO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CONTENIDO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CONTENIDO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesMensaje(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMensaje", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_FECHAENVIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterReportesApi.FIELD_FECHAENVIO, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENVIO, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENVIO, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENVIO, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENVIO, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENVIO, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENVIO, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENVIO, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENVIO, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENVIO, FilterConditionWithoutValues.NONE));
			list = reportesService.findEntriesMensaje(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMensaje", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_CREACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterReportesApi.FIELD_CREACION, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.NONE));
			list = reportesService.findEntriesMensaje(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMensaje", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_USUARIOCREACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_USUARIOCREACION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_USUARIOCREACION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_USUARIOCREACION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_USUARIOCREACION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesMensaje(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMensaje", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_PROCESADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_PROCESADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_PROCESADO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_PROCESADO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = reportesService.findEntriesMensaje(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesMensaje", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesMensaje "+e);
			Assert.assertTrue("Falla findEntriesMensaje:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createMensajeTest() {
		if(logger.isDebugEnabled())logger.debug("createMensajeTest:");
		
		try{
			Long id = null;
			SmpadataTema tema=null;
			String asunto=null;
			String contenido=null;
			LocalDateTime fechaEnvio=null;
			String usuarioCreacion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Mensaje: ***
			
			Long temaId = reportesService.createTema("TEMA1", null, true, true, false, false, false);
			tema = reportesService.getTemaById(temaId);	
			
			asunto="Asunto";
			contenido="Contenido";

			String p1 = tema.getCodigo();
			String p2 = asunto;
			String p3 = contenido;
			LocalDateTime p4 = fechaEnvio;
			String p5 = usuarioCreacion;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = reportesService.createMensaje(
			p1 //tema
			,p2 //asunto
			,p3 //contenido
			,p4 //fechaEnvio
			,p5 //usuarioCreacion
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Mensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createMensajeTest:", e);
			Assert.fail("Excepcion en createMensajeTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudNotificacionTest() {
		if(logger.isDebugEnabled())logger.debug("crudNotificacionTest:");
		
		SmpadataNotificacion notificacion1 = new SmpadataNotificacion();
		SmpadataNotificacion notificacion2 = new SmpadataNotificacion();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			SmpadataMensaje mensaje=null;
			Long mensajeId=null;
			SmpadataTipoNotificacion tipoNotificacion=null;
			Long usuarioId=null;
			String correo=null;
			LocalDateTime fecha=null;
			Boolean entregado=null;
			LocalDateTime fechaEntregado=null;
			Boolean leido=null;
			LocalDateTime fechaLeido=null;
			String log=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Notificacion: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			notificacion1.setMensaje(mensaje);
			notificacion1.setMensajeId(mensajeId);
			notificacion1.setTipoNotificacion(tipoNotificacion);
			notificacion1.setUsuarioId(usuarioId);
			notificacion1.setCorreo(correo);
			notificacion1.setFecha(fecha);
			notificacion1.setEntregado(entregado);
			notificacion1.setFechaEntregado(fechaEntregado);
			notificacion1.setLeido(leido);
			notificacion1.setFechaLeido(fechaLeido);
			notificacion1.setLog(log);

			notificacion2.setMensaje(mensaje);
			notificacion2.setMensajeId(mensajeId);
			notificacion2.setTipoNotificacion(tipoNotificacion);
			notificacion2.setUsuarioId(usuarioId);
			notificacion2.setCorreo(correo);
			notificacion2.setFecha(fecha);
			notificacion2.setEntregado(entregado);
			notificacion2.setFechaEntregado(fechaEntregado);
			notificacion2.setLeido(leido);
			notificacion2.setFechaLeido(fechaLeido);
			notificacion2.setLog(log);

			reportesService.saveNotificacion(notificacion1);
			Assert.assertNotNull("save notificacion1:", notificacion1.getId());
			
			//Prueba update
			reportesService.saveNotificacion(notificacion1);
								
			notificacion1 = reportesService.getNotificacionById(notificacion1.getId());
			Assert.assertNotNull("Consulta por Id1:", notificacion1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			reportesService.deleteNotificacion(notificacion1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			reportesService.deleteNotificacion(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			reportesService.canDeleteNotificacion(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			reportesService.getNotificacionById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesNotificacionTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesNotificacionTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = reportesService.countNotificacion(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpadataNotificacion> list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterReportesApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_MENSAJE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_MENSAJE, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterReportesApi.FIELD_MENSAJE, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterReportesApi.FIELD_MENSAJE, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);
			

			//Filtro ENUM
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_TIPONOTIFICACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_TIPONOTIFICACION, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterReportesApi.FIELD_TIPONOTIFICACION, "WEB", FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterReportesApi.FIELD_TIPONOTIFICACION, "WEB", FilterConditionEnumTypeEnum.FIRST_NOT_EQUALS));					
			list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_USUARIOID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_USUARIOID, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_USUARIOID, 1L, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_USUARIOID, 1L, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_USUARIOID, 1L, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_USUARIOID, 1L, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_CORREO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CORREO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CORREO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CORREO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CORREO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_FECHA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterReportesApi.FIELD_FECHA, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHA, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHA, FilterConditionWithoutValues.NONE));
			list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);
			

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_ENTREGADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_ENTREGADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_ENTREGADO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_ENTREGADO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_FECHAENTREGADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterReportesApi.FIELD_FECHAENTREGADO, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENTREGADO, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENTREGADO, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENTREGADO, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENTREGADO, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENTREGADO, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENTREGADO, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENTREGADO, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENTREGADO, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHAENTREGADO, FilterConditionWithoutValues.NONE));
			list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);
			

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_LEIDO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_LEIDO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_LEIDO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterReportesApi.FIELD_LEIDO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_FECHALEIDO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterReportesApi.FIELD_FECHALEIDO, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHALEIDO, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHALEIDO, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHALEIDO, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHALEIDO, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHALEIDO, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHALEIDO, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHALEIDO, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHALEIDO, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_FECHALEIDO, FilterConditionWithoutValues.NONE));
			list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_LOG, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_LOG, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_LOG, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_LOG, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_LOG, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesNotificacion(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesNotificacion", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesNotificacion "+e);
			Assert.assertTrue("Falla findEntriesNotificacion:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createNotificacionTest() {
		if(logger.isDebugEnabled())logger.debug("createNotificacionTest:");
		
		try{
			Long id = null;
			SmpadataMensaje mensaje=null;
			SmpadataTipoNotificacion tipoNotificacion=null;
			Long usuarioId=null;
			String correo=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Notificacion: ***
			
			Long temaId = reportesService.createTema("TEMA1", null, true, true, false, false, false);
			SmpadataTema tema = reportesService.getTemaById(temaId);	
			Long mensajeId = reportesService.createMensaje(tema.getCodigo(), "Asunto", "Contenido", null, null);
		
			usuarioId=1L;

			Long p1 = mensajeId;
			SmpadataTipoNotificacion p2= SmpadataTipoNotificacion.WEB;
			Long p3 = usuarioId;
			String p4=correo;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = reportesService.createNotificacion(
			p1 //mensaje
			,p2 //tipoNotificacion
			,p3 //usuarioId
			,p4 //correo
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createNotificacionTest:", e);
			Assert.fail("Excepcion en createNotificacionTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudReportesTest() {
		if(logger.isDebugEnabled())logger.debug("crudReportesTest:");
		
		SmpadataReportes reportes1 = new SmpadataReportes();
		SmpadataReportes reportes2 = new SmpadataReportes();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String tipo=null;
			String parametros=null;
			String codigo=null;
			LocalDateTime creacion=null;
			Integer avance=null;
			String codigoMedia=null;
			String error=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Reportes: ***
			codigo="REP1";
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			reportes1.setTipo(tipo);
			reportes1.setParametros(parametros);
			reportes1.setCodigo(codigo);
			reportes1.setCreacion(creacion);
			reportes1.setAvance(avance);
			reportes1.setCodigoMedia(codigoMedia);
			reportes1.setError(error);

			reportes2.setTipo(tipo);
			reportes2.setParametros(parametros);
			reportes2.setCodigo(codigo);
			reportes2.setCreacion(creacion);
			reportes2.setAvance(avance);
			reportes2.setCodigoMedia(codigoMedia);
			reportes2.setError(error);

			reportesService.saveReportes(reportes1);
			Assert.assertNotNull("save reportes1:", reportes1.getId());
			
			//Prueba update
			reportesService.saveReportes(reportes1);
								
			reportes1 = reportesService.getReportesById(reportes1.getId());
			Assert.assertNotNull("Consulta por Id1:", reportes1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			reportesService.saveReportes(reportes2);
			Assert.assertNotNull("save reportes2:", reportes2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			reportesService.deleteReportes(reportes1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			reportesService.deleteReportes(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			reportesService.canDeleteReportes(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			reportesService.getReportesById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesReportesTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesReportesTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = reportesService.countReportes(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpadataReportes> list = reportesService.findEntriesReportes(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesReportes", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterReportesApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = reportesService.findEntriesReportes(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesReportes", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_TIPO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_TIPO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_TIPO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_TIPO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_TIPO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesReportes(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesReportes", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_PARAMETROS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_PARAMETROS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_PARAMETROS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_PARAMETROS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_PARAMETROS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesReportes(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesReportes", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesReportes(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesReportes", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_CREACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterReportesApi.FIELD_CREACION, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_CREACION, FilterConditionWithoutValues.NONE));
			list = reportesService.findEntriesReportes(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesReportes", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_AVANCE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterReportesApi.FIELD_AVANCE, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_AVANCE, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_AVANCE, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_AVANCE, 1, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterReportesApi.FIELD_AVANCE, 1, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = reportesService.findEntriesReportes(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesReportes", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_CODIGOMEDIA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGOMEDIA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGOMEDIA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGOMEDIA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_CODIGOMEDIA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesReportes(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesReportes", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterReportesApi.FIELD_ERROR, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_ERROR, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_ERROR, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_ERROR, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterReportesApi.FIELD_ERROR, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = reportesService.findEntriesReportes(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesReportes", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesReportes "+e);
			Assert.assertTrue("Falla findEntriesReportes:", false);
		}
	}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:customJunitMethods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
