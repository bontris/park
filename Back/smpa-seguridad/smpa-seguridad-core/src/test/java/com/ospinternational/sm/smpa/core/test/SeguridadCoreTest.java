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

import com.ospinternational.sm.smpa.core.config.SeguridadCoreConfig;
import com.ospinternational.sm.smpa.core.business.SeguridadCoreBusiness;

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
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegDominioApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegDominioResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegDominioListResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegDominioCreateParameter;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegRolApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegRolResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegRolListResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegOrganizacionApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegOrganizacionResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegOrganizacionListResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegUsuarioResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegUsuarioListResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoListResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoRolApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoRolResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoRolListResponse;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegAuditoriaUsuariosApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegAuditoriaUsuariosResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegAuditoriaUsuariosListResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegAuditoriaUsuariosCreateParameter;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegCategoriaTallerApi;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegCategoriaTallerResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegCategoriaTallerListResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.AutenticacionParameter;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegUsuarioResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.CambiarPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ResetPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetUsuarioParameter;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegUsuarioResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetPermisosRolParameter;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.PermisoDto;
import com.ospinternational.sm.smpa.api.response.seguridad.PermisoDtoListResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ValidarTokenParameter;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.DatosToken;
import com.ospinternational.sm.smpa.api.response.seguridad.DatosTokenResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ConfigurarDominioParameter;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegOrganizacionResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetRolPermisoParameter;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoRolResponse;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegAccionApi;
import com.ospinternational.sm.smpa.api.data.enums.seguridad.SmpasegCategoriaRolApi;

import com.ospinternational.sm.smpa.service.bean.seguridad.SeguridadService;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegCategoriaRol;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegDominio;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegRol;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegUsuario;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Pruebas unitarias del CORE
 * @author OSP International
 *
 */


@RunWith(SpringRunner.class)
@ContextConfiguration(classes={TestContextConfiguration.class})
public class SeguridadCoreTest 
{
		
	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	//Datos para apiHeader
	private Long userId = 1L;	
	private String source="junit";
	private String tenandId="sm";	
	
	@Autowired
	private SeguridadCoreBusiness seguridadCoreBusiness;
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:attributes: ***
	
	@Autowired
	private SeguridadService seguridadService;	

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
		
		try {
			SmpasegDominioApi dominio = new SmpasegDominioApi();	
			DataParameter<SmpasegDominioApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(dominio);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Dominio: ***
			dominio.setCodigo("DOM1");
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = seguridadCoreBusiness.saveDominio(parameter).getData();	
			Assert.assertNotNull("save dominio:", id);
			
			dominio = seguridadCoreBusiness.findDominio(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", dominio);
			
			//prueba update		
			parameter.setData(dominio);	
			seguridadCoreBusiness.saveDominio(parameter);
																
			List<SmpasegDominioApi> listFindAll = seguridadCoreBusiness.findAllDominio(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = seguridadCoreBusiness.countDominio(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpasegDominioApi> list = seguridadCoreBusiness.findEntriesDominio(listPageParameter).getData();
			Assert.assertNotNull("findEntriesDominio", list);
					
			listPageParameter.setFastQuery(false);
			list = seguridadCoreBusiness.findEntriesDominio(listPageParameter).getData();
			Assert.assertNotNull("findEntriesDominioFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = seguridadCoreBusiness.findEntriesDominio(listPageParameter).getData();
			Assert.assertNotNull("findEntriesDominioFastQueryTrue", list);
			
			
			seguridadCoreBusiness.deleteDominio(new LongParameter(dominio.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Dominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud dominio:", e);
			Assert.assertTrue("Excepcion en crud dominio:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void createDominioTest() {
		if(logger.isDebugEnabled())logger.debug("createDominioTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Dominio: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmpasegDominioCreateParameter parameter = new SmpasegDominioCreateParameter();
			parameter.setHeader(getApiHeader());
			//Agregar parametros para crear entidad
			
			IdResponse r = seguridadCoreBusiness.createDominio(parameter); 
			logger.debug("createDominio r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en createDominioTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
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
		
		try {
			SmpasegRolApi rol = new SmpasegRolApi();	
			DataParameter<SmpasegRolApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(rol);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Rol: ***
			
			//crea dominio
			SmpasegDominioApi dominio = new SmpasegDominioApi();	
			DataParameter<SmpasegDominioApi> parameter3 = new DataParameter<SmpasegDominioApi>();
			parameter3.setHeader(getApiHeader());
			parameter3.setData(dominio);	
			dominio.setCodigo("sm");
			Long id3 = seguridadCoreBusiness.saveDominio(parameter3).getData();	
			Assert.assertNotNull("save dominio:", id3);			
			dominio = seguridadCoreBusiness.findDominio(new LongParameter(id3, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", dominio);
			
			//crea rol admin
			SmpasegRol rolAdmin = new SmpasegRol();	
			rolAdmin.setCodigo("ADMINISTRADOR");
			rolAdmin.setNombre("ADMINISTRADOR");
			rolAdmin.setCategoria(SmpasegCategoriaRol.ADMINISTRADOR);
			rolAdmin.setNivel(1);
			seguridadService.saveRol(rolAdmin);	
				
			//Crea usuario admin (por service)
			SmpasegUsuario usuarioAdmin = new SmpasegUsuario();
			usuarioAdmin.setEmail("admin@email.com");
			usuarioAdmin.setRolId(rolAdmin.getId());
			usuarioAdmin.setDominioId(dominio.getId());
			usuarioAdmin.setPassword("1234");
			seguridadService.saveUsuario(usuarioAdmin);			
			
			rol.setCodigo("ROL1");
			rol.setNombre("ROL1");
			rol.setCategoria(SmpasegCategoriaRolApi.SUPERVISOR);
			rol.setNivel(2);
			parameter.getHeader().setUserId(usuarioAdmin.getId());
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = seguridadCoreBusiness.saveRol(parameter).getData();	
			Assert.assertNotNull("save rol:", id);
			
			rol = seguridadCoreBusiness.findRol(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", rol);
			
			//prueba update		
			parameter.setData(rol);	
			seguridadCoreBusiness.saveRol(parameter);
																
			List<SmpasegRolApi> listFindAll = seguridadCoreBusiness.findAllRol(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = seguridadCoreBusiness.countRol(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpasegRolApi> list = seguridadCoreBusiness.findEntriesRol(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRol", list);
					
			listPageParameter.setFastQuery(false);
			list = seguridadCoreBusiness.findEntriesRol(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRolFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = seguridadCoreBusiness.findEntriesRol(listPageParameter).getData();
			Assert.assertNotNull("findEntriesRolFastQueryTrue", list);
			
			
			seguridadCoreBusiness.deleteRol(new LongParameter(rol.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Rol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud rol:", e);
			Assert.assertTrue("Excepcion en crud rol:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudOrganizacionTest() {
		if(logger.isDebugEnabled())logger.debug("crudOrganizacionTest:");
		
		try {
			SmpasegOrganizacionApi organizacion = new SmpasegOrganizacionApi();	
			DataParameter<SmpasegOrganizacionApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(organizacion);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Organizacion: ***
			organizacion.setCodigo("ORG1");
			organizacion.setCategoria(SmpasegCategoriaRolApi.TALLER);
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = seguridadCoreBusiness.saveOrganizacion(parameter).getData();	
			Assert.assertNotNull("save organizacion:", id);
			
			organizacion = seguridadCoreBusiness.findOrganizacion(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", organizacion);
			
			//prueba update		
			parameter.setData(organizacion);	
			seguridadCoreBusiness.saveOrganizacion(parameter);
																
			List<SmpasegOrganizacionApi> listFindAll = seguridadCoreBusiness.findAllOrganizacion(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = seguridadCoreBusiness.countOrganizacion(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpasegOrganizacionApi> list = seguridadCoreBusiness.findEntriesOrganizacion(listPageParameter).getData();
			Assert.assertNotNull("findEntriesOrganizacion", list);
					
			listPageParameter.setFastQuery(false);
			list = seguridadCoreBusiness.findEntriesOrganizacion(listPageParameter).getData();
			Assert.assertNotNull("findEntriesOrganizacionFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = seguridadCoreBusiness.findEntriesOrganizacion(listPageParameter).getData();
			Assert.assertNotNull("findEntriesOrganizacionFastQueryTrue", list);
			
			
			seguridadCoreBusiness.deleteOrganizacion(new LongParameter(organizacion.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Organizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud organizacion:", e);
			Assert.assertTrue("Excepcion en crud organizacion:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudUsuarioTest() {
		if(logger.isDebugEnabled())logger.debug("crudUsuarioTest:");
		
		try {
			SmpasegUsuarioApi usuario = new SmpasegUsuarioApi();	
			DataParameter<SmpasegUsuarioApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(usuario);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Usuario: ***
			
			//crea dominio
			SmpasegDominioApi dominio = new SmpasegDominioApi();	
			DataParameter<SmpasegDominioApi> parameter3 = new DataParameter<SmpasegDominioApi>();
			parameter3.setHeader(getApiHeader());
			parameter3.setData(dominio);	
			dominio.setCodigo("sm");
			Long id3 = seguridadCoreBusiness.saveDominio(parameter3).getData();	
			Assert.assertNotNull("save dominio:", id3);			
			dominio = seguridadCoreBusiness.findDominio(new LongParameter(id3, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", dominio);
			
			//crea rol admin
			SmpasegRol rolAdmin = new SmpasegRol();	
			rolAdmin.setCodigo("ADMINISTRADOR");
			rolAdmin.setNombre("ADMINISTRADOR");
			rolAdmin.setCategoria(SmpasegCategoriaRol.ADMINISTRADOR);
			rolAdmin.setNivel(1);
			seguridadService.saveRol(rolAdmin);	
				
			//Crea usuario admin (por service)
			SmpasegUsuario usuarioAdmin = new SmpasegUsuario();
			usuarioAdmin.setEmail("admin@email.com");
			usuarioAdmin.setRolId(rolAdmin.getId());
			usuarioAdmin.setDominioId(dominio.getId());
			usuarioAdmin.setPassword("1234");
			seguridadService.saveUsuario(usuarioAdmin);
			
			//Crea rol por API							
			SmpasegRolApi rol = new SmpasegRolApi();	
			DataParameter<SmpasegRolApi> parameter2 = new DataParameter<SmpasegRolApi>();
			parameter2.setHeader(getApiHeader());
			parameter2.getHeader().setUserId(usuarioAdmin.getId());
			parameter2.setData(rol);	
			rol.setCodigo("ROL1");
			rol.setNombre("ROL1");
			rol.setNivel(2);
			rol.setCategoria(SmpasegCategoriaRolApi.SUPERVISOR);
			Long id2 = seguridadCoreBusiness.saveRol(parameter2).getData();	
			Assert.assertNotNull("save rol:", id2);
			rol = seguridadCoreBusiness.findRol(new LongParameter(id2, getApiHeader())).getData();				
			
	
			//USUARIO PRUEBA			
			usuario.setEmail("user@email.com");		
			usuario.setRol(rol);
			usuario.setDominio(dominio);
			usuario.setPassword("1234");
			parameter.getHeader().setUserId(usuarioAdmin.getId());
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = seguridadCoreBusiness.saveUsuario(parameter).getData();	
			Assert.assertNotNull("save usuario:", id);
			
			usuario = seguridadCoreBusiness.findUsuario(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", usuario);
			
			//prueba update		
			parameter.setData(usuario);	
			seguridadCoreBusiness.saveUsuario(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = seguridadCoreBusiness.countUsuario(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpasegUsuarioApi> list = seguridadCoreBusiness.findEntriesUsuario(listPageParameter).getData();
			Assert.assertNotNull("findEntriesUsuario", list);
					
			listPageParameter.setFastQuery(false);
			list = seguridadCoreBusiness.findEntriesUsuario(listPageParameter).getData();
			Assert.assertNotNull("findEntriesUsuarioFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = seguridadCoreBusiness.findEntriesUsuario(listPageParameter).getData();
			Assert.assertNotNull("findEntriesUsuarioFastQueryTrue", list);
			
			
			seguridadCoreBusiness.deleteUsuario(new LongParameter(usuario.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Usuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud usuario:", e);
			Assert.assertTrue("Excepcion en crud usuario:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudPermisoTest() {
		if(logger.isDebugEnabled())logger.debug("crudPermisoTest:");
		
		try {
			SmpasegPermisoApi permiso = new SmpasegPermisoApi();	
			DataParameter<SmpasegPermisoApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(permiso);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Permiso: ***
			permiso.setCodigo("PERMISO1");
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = seguridadCoreBusiness.savePermiso(parameter).getData();	
			Assert.assertNotNull("save permiso:", id);
			
			permiso = seguridadCoreBusiness.findPermiso(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", permiso);
			
			//prueba update		
			parameter.setData(permiso);	
			seguridadCoreBusiness.savePermiso(parameter);
																
			List<SmpasegPermisoApi> listFindAll = seguridadCoreBusiness.findAllPermiso(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = seguridadCoreBusiness.countPermiso(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpasegPermisoApi> list = seguridadCoreBusiness.findEntriesPermiso(listPageParameter).getData();
			Assert.assertNotNull("findEntriesPermiso", list);
					
			listPageParameter.setFastQuery(false);
			list = seguridadCoreBusiness.findEntriesPermiso(listPageParameter).getData();
			Assert.assertNotNull("findEntriesPermisoFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = seguridadCoreBusiness.findEntriesPermiso(listPageParameter).getData();
			Assert.assertNotNull("findEntriesPermisoFastQueryTrue", list);
			
			
			seguridadCoreBusiness.deletePermiso(new LongParameter(permiso.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_Permiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud permiso:", e);
			Assert.assertTrue("Excepcion en crud permiso:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudPermisoRolTest() {
		if(logger.isDebugEnabled())logger.debug("crudPermisoRolTest:");
		
		try {
			SmpasegPermisoRolApi permisoRol = new SmpasegPermisoRolApi();	
			DataParameter<SmpasegPermisoRolApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(permisoRol);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_PermisoRol: ***
			
			//crea dominio
			SmpasegDominioApi dominio = new SmpasegDominioApi();	
			DataParameter<SmpasegDominioApi> parameter3 = new DataParameter<SmpasegDominioApi>();
			parameter3.setHeader(getApiHeader());
			parameter3.setData(dominio);	
			dominio.setCodigo("sm");
			Long id3 = seguridadCoreBusiness.saveDominio(parameter3).getData();	
			Assert.assertNotNull("save dominio:", id3);			
			dominio = seguridadCoreBusiness.findDominio(new LongParameter(id3, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", dominio);
			
			//crea rol admin
			SmpasegRol rolAdmin = new SmpasegRol();	
			rolAdmin.setCodigo("ADMINISTRADOR");
			rolAdmin.setNombre("ADMINISTRADOR");
			rolAdmin.setCategoria(SmpasegCategoriaRol.ADMINISTRADOR);
			rolAdmin.setNivel(1);
			seguridadService.saveRol(rolAdmin);	
				
			//Crea usuario admin (por service)
			SmpasegUsuario usuarioAdmin = new SmpasegUsuario();
			usuarioAdmin.setEmail("admin@email.com");
			usuarioAdmin.setRolId(rolAdmin.getId());
			usuarioAdmin.setDominioId(dominio.getId());
			usuarioAdmin.setPassword("1234");
			seguridadService.saveUsuario(usuarioAdmin);			
						
			//crea permiso
			SmpasegPermisoApi permiso = new SmpasegPermisoApi();	
			DataParameter<SmpasegPermisoApi> parameter2 = new DataParameter<SmpasegPermisoApi>();
			parameter2.setHeader(getApiHeader());
			parameter2.setData(permiso);	
			permiso.setCodigo("PERMISO1");
			Long id2 = seguridadCoreBusiness.savePermiso(parameter2).getData();	
			Assert.assertNotNull("save permiso:", id2);			
			permiso = seguridadCoreBusiness.findPermiso(new LongParameter(id2, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", permiso);	
			
			//crea rol
			SmpasegRolApi rol = new SmpasegRolApi();	
			DataParameter<SmpasegRolApi> parameter4 = new DataParameter<SmpasegRolApi>();
			parameter4.setHeader(getApiHeader());
			parameter4.setData(rol);	
			parameter4.getHeader().setUserId(usuarioAdmin.getId());
			rol.setCodigo("ROL1");
			rol.setNombre("ROL1");
			rol.setCategoria(SmpasegCategoriaRolApi.SUPERVISOR);
			rol.setNivel(2);
			Long id4 = seguridadCoreBusiness.saveRol(parameter4).getData();	
			Assert.assertNotNull("save rol:", id4);			
			rol = seguridadCoreBusiness.findRol(new LongParameter(id4, getApiHeader())).getData();	
		
			
			permisoRol.setPermiso(permiso);
			permisoRol.setRol(rol);
			parameter.getHeader().setUserId(usuarioAdmin.getId());

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = seguridadCoreBusiness.savePermisoRol(parameter).getData();	
			Assert.assertNotNull("save permisoRol:", id);
			
			permisoRol = seguridadCoreBusiness.findPermisoRol(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", permisoRol);
			
			//prueba update		
			parameter.setData(permisoRol);	
			seguridadCoreBusiness.savePermisoRol(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = seguridadCoreBusiness.countPermisoRol(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpasegPermisoRolApi> list = seguridadCoreBusiness.findEntriesPermisoRol(listPageParameter).getData();
			Assert.assertNotNull("findEntriesPermisoRol", list);
					
			listPageParameter.setFastQuery(false);
			list = seguridadCoreBusiness.findEntriesPermisoRol(listPageParameter).getData();
			Assert.assertNotNull("findEntriesPermisoRolFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = seguridadCoreBusiness.findEntriesPermisoRol(listPageParameter).getData();
			Assert.assertNotNull("findEntriesPermisoRolFastQueryTrue", list);
			
			
			seguridadCoreBusiness.deletePermisoRol(new LongParameter(permisoRol.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_PermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud permisoRol:", e);
			Assert.assertTrue("Excepcion en crud permisoRol:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void crudAuditoriaUsuariosTest() {
		if(logger.isDebugEnabled())logger.debug("crudAuditoriaUsuariosTest:");
		
		try {
			SmpasegAuditoriaUsuariosApi auditoriaUsuarios = new SmpasegAuditoriaUsuariosApi();	
			DataParameter<SmpasegAuditoriaUsuariosApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(auditoriaUsuarios);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_AuditoriaUsuarios: ***
			auditoriaUsuarios.setAccion(SmpasegAccionApi.CAMBIO);
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = seguridadCoreBusiness.saveAuditoriaUsuarios(parameter).getData();	
			Assert.assertNotNull("save auditoriaUsuarios:", id);
			
			auditoriaUsuarios = seguridadCoreBusiness.findAuditoriaUsuarios(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", auditoriaUsuarios);
			
			//prueba update		
			parameter.setData(auditoriaUsuarios);	
			seguridadCoreBusiness.saveAuditoriaUsuarios(parameter);
																

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = seguridadCoreBusiness.countAuditoriaUsuarios(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpasegAuditoriaUsuariosApi> list = seguridadCoreBusiness.findEntriesAuditoriaUsuarios(listPageParameter).getData();
			Assert.assertNotNull("findEntriesAuditoriaUsuarios", list);
					
			listPageParameter.setFastQuery(false);
			list = seguridadCoreBusiness.findEntriesAuditoriaUsuarios(listPageParameter).getData();
			Assert.assertNotNull("findEntriesAuditoriaUsuariosFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = seguridadCoreBusiness.findEntriesAuditoriaUsuarios(listPageParameter).getData();
			Assert.assertNotNull("findEntriesAuditoriaUsuariosFastQueryTrue", list);
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_AuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud auditoriaUsuarios:", e);
			Assert.assertTrue("Excepcion en crud auditoriaUsuarios:", false);
		}
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void createAuditoriaUsuariosTest() {
		if(logger.isDebugEnabled())logger.debug("createAuditoriaUsuariosTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_AuditoriaUsuarios: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			SmpasegAuditoriaUsuariosCreateParameter parameter = new SmpasegAuditoriaUsuariosCreateParameter();
			parameter.setHeader(getApiHeader());
			//Agregar parametros para crear entidad
			
			IdResponse r = seguridadCoreBusiness.createAuditoriaUsuarios(parameter); 
			logger.debug("createAuditoriaUsuarios r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en createAuditoriaUsuariosTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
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
		
		try {
			SmpasegCategoriaTallerApi categoriaTaller = new SmpasegCategoriaTallerApi();	
			DataParameter<SmpasegCategoriaTallerApi> parameter = new DataParameter<>();
			parameter.setHeader(getApiHeader());
			parameter.setData(categoriaTaller);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_CategoriaTaller: ***
			categoriaTaller.setCodigo("CAT1");
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			Long id = seguridadCoreBusiness.saveCategoriaTaller(parameter).getData();	
			Assert.assertNotNull("save categoriaTaller:", id);
			
			categoriaTaller = seguridadCoreBusiness.findCategoriaTaller(new LongParameter(id, getApiHeader())).getData();
			Assert.assertNotNull("Consulta por Id:", categoriaTaller);
			
			//prueba update		
			parameter.setData(categoriaTaller);	
			seguridadCoreBusiness.saveCategoriaTaller(parameter);
																
			List<SmpasegCategoriaTallerApi> listFindAll = seguridadCoreBusiness.findAllCategoriaTaller(new SmBaseParameter(getApiHeader())).getData();	
			Assert.assertNotNull("findAll OK", listFindAll);	
			

			//findEntries
			ListPageParameter listPageParameter = new ListPageParameter(FindEntriesUtil.getPagination(1), getApiHeader());
			List<FilterItem> filterList=new ArrayList<>();
			listPageParameter.setFilterList(filterList);
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Test datos de filtro"));
			
			Integer count = seguridadCoreBusiness.countCategoriaTaller(listPageParameter).getData();
			Assert.assertNotNull("Count", count);
			
			List<SmpasegCategoriaTallerApi> list = seguridadCoreBusiness.findEntriesCategoriaTaller(listPageParameter).getData();
			Assert.assertNotNull("findEntriesCategoriaTaller", list);
					
			listPageParameter.setFastQuery(false);
			list = seguridadCoreBusiness.findEntriesCategoriaTaller(listPageParameter).getData();
			Assert.assertNotNull("findEntriesCategoriaTallerFastQueryFalse", list);	
			
			listPageParameter.setFastQuery(true);
			list = seguridadCoreBusiness.findEntriesCategoriaTaller(listPageParameter).getData();
			Assert.assertNotNull("findEntriesCategoriaTallerFastQueryTrue", list);
			
			
			seguridadCoreBusiness.deleteCategoriaTaller(new LongParameter(categoriaTaller.getId(), getApiHeader()));	
			Assert.assertTrue("Borrado OK", true);	
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_val_CategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch (Exception e) {
			logger.error("Error en pruebas crud categoriaTaller:", e);
			Assert.assertTrue("Excepcion en crud categoriaTaller:", false);
		}
	}	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_autenticacionTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void autenticacionTest() {
		if(logger.isDebugEnabled())logger.debug("autenticacionTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_autenticacionTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			AutenticacionParameter parameter = new AutenticacionParameter();
			parameter.setHeader(getApiHeader());
			
			SmpasegUsuarioResponse r = seguridadCoreBusiness.autenticacion(parameter); 
			logger.debug("autenticacion r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en autenticacionTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en autenticacionTest:", e);
			Assert.fail("Excepcion en autenticacionTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_cambiarPasswordTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void cambiarPasswordTest() {
		if(logger.isDebugEnabled())logger.debug("cambiarPasswordTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_cambiarPasswordTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			CambiarPasswordParameter parameter = new CambiarPasswordParameter();
			parameter.setHeader(getApiHeader());
			
			SmBaseResponse r = seguridadCoreBusiness.cambiarPassword(parameter); 
			logger.debug("cambiarPassword r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en cambiarPasswordTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en cambiarPasswordTest:", e);
			Assert.fail("Excepcion en cambiarPasswordTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_resetPasswordTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void resetPasswordTest() {
		if(logger.isDebugEnabled())logger.debug("resetPasswordTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_resetPasswordTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			ResetPasswordParameter parameter = new ResetPasswordParameter();
			parameter.setHeader(getApiHeader());
			
			SmBaseResponse r = seguridadCoreBusiness.resetPassword(parameter); 
			logger.debug("resetPassword r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en resetPasswordTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en resetPasswordTest:", e);
			Assert.fail("Excepcion en resetPasswordTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getUsuarioTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getUsuarioTest() {
		if(logger.isDebugEnabled())logger.debug("getUsuarioTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getUsuarioTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			GetUsuarioParameter parameter = new GetUsuarioParameter();
			parameter.setHeader(getApiHeader());
			
			SmpasegUsuarioResponse r = seguridadCoreBusiness.getUsuario(parameter); 
			logger.debug("getUsuario r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en getUsuarioTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getUsuarioTest:", e);
			Assert.fail("Excepcion en getUsuarioTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getPermisosRolTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getPermisosRolTest() {
		if(logger.isDebugEnabled())logger.debug("getPermisosRolTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getPermisosRolTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			GetPermisosRolParameter parameter = new GetPermisosRolParameter();
			parameter.setHeader(getApiHeader());
			
			PermisoDtoListResponse r = seguridadCoreBusiness.getPermisosRol(parameter); 
			logger.debug("getPermisosRol r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en getPermisosRolTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getPermisosRolTest:", e);
			Assert.fail("Excepcion en getPermisosRolTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_validarTokenTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void validarTokenTest() {
		if(logger.isDebugEnabled())logger.debug("validarTokenTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_validarTokenTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			ValidarTokenParameter parameter = new ValidarTokenParameter();
			parameter.setHeader(getApiHeader());
			
			DatosTokenResponse r = seguridadCoreBusiness.validarToken(parameter); 
			logger.debug("validarToken r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en validarTokenTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en validarTokenTest:", e);
			Assert.fail("Excepcion en validarTokenTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_configurarDominioTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void configurarDominioTest() {
		if(logger.isDebugEnabled())logger.debug("configurarDominioTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_configurarDominioTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			ConfigurarDominioParameter parameter = new ConfigurarDominioParameter();
			parameter.setHeader(getApiHeader());
			
			StringResponse r = seguridadCoreBusiness.configurarDominio(parameter); 
			logger.debug("configurarDominio r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en configurarDominioTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en configurarDominioTest:", e);
			Assert.fail("Excepcion en configurarDominioTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getOrganizacionPorCodigoTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getOrganizacionPorCodigoTest() {
		if(logger.isDebugEnabled())logger.debug("getOrganizacionPorCodigoTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getOrganizacionPorCodigoTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			StringParameter parameter = new StringParameter();
			parameter.setHeader(getApiHeader());
			
			SmpasegOrganizacionResponse r = seguridadCoreBusiness.getOrganizacionPorCodigo(parameter); 
			logger.debug("getOrganizacionPorCodigo r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en getOrganizacionPorCodigoTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getOrganizacionPorCodigoTest:", e);
			Assert.fail("Excepcion en getOrganizacionPorCodigoTest: "+e);
		}
	}
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_getPermisoRolTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void getPermisoRolTest() {
		if(logger.isDebugEnabled())logger.debug("getPermisoRolTest:");
		
		try{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_function_getPermisoRolTest: ***


			//TODO Implementar Prueba Unitaria
			Assert.assertTrue(true);
			/****************************************************
			GetRolPermisoParameter parameter = new GetRolPermisoParameter();
			parameter.setHeader(getApiHeader());
			
			SmpasegPermisoRolResponse r = seguridadCoreBusiness.getPermisoRol(parameter); 
			logger.debug("getPermisoRol r="+r);
			Assert.assertNotNull("Respuesta encontrada", r);
			
		} catch(SmException e){
			logger.debug("SmExcepcion en getPermisoRolTest:" + e);
		***************************************************/		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		} catch(Exception e){
			logger.error("Excepcion en getPermisoRolTest:", e);
			Assert.fail("Excepcion en getPermisoRolTest: "+e);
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
			String r = seguridadCoreBusiness.smManagerGet(ManagerGetOptions.CONFIG.name());
			Assert.assertNotNull("Respuesta encontrada", r);
			
			r = seguridadCoreBusiness.smManagerGet(ManagerGetOptions.STATUS.name());
			Assert.assertNotNull("Respuesta encontrada", r);			
		
			ManagerParameter smManagerSetParameter=new ManagerParameter();
			smManagerSetParameter.setAction(ManagerSetOptions.SET_VAL.name());
			Map<String, String> parameters=new HashMap<>();
			smManagerSetParameter.setParameters(parameters);
			seguridadCoreBusiness.smManagerSet(smManagerSetParameter);
			
			StringParameter parameter1=new StringParameter(null, getApiHeader());
			seguridadCoreBusiness.loadInitData(parameter1);
			seguridadCoreBusiness.processTask(parameter1);
			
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
