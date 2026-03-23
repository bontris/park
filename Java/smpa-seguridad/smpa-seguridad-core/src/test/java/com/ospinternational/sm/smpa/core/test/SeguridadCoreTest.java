package com.ospinternational.sm.smpa.core.test;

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
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import com.ospinternational.sm.smpa.core.config.SeguridadCoreConfig;
import com.ospinternational.sm.smpa.core.business.SeguridadCoreBusiness;
import com.ospinternational.sm.application.security.common.SecurityUtil;

import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.exception.SmException;

import com.ospinternational.sm.smpa.core.business.SeguridadCoreBusiness;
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

import com.ospinternational.sm.smpa.api.parameter.seguridad.AutenticacionParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.CambiarPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ResetPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetUsuarioParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetPermisosRolParameter;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.PermisoDto;
import com.ospinternational.sm.smpa.api.response.seguridad.PermisoDtoListResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ValidarTokenParameter;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.DatosToken;
import com.ospinternational.sm.smpa.api.response.seguridad.DatosTokenResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ConfigurarDominioParameter;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetRolPermisoParameter;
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
public class SeguridadCoreTest 
{
		
	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	
	@Autowired
	private SeguridadCoreBusiness seguridadCoreBusiness;
	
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
	public void createDominioTest() {
		logger.debug("createDominioTest:");
		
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
	public void createAuditoriaUsuariosTest() {
		logger.debug("createAuditoriaUsuariosTest:");
		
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
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_anotations_autenticacionTest: ***


	@Test
	@Transactional
	@Rollback(true)
	//@Sql("script-test.sql") //archivo SQL en la misma carpeta	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public void autenticacionTest() {
		logger.debug("autenticacionTest:");
		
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
		logger.debug("cambiarPasswordTest:");
		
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
		logger.debug("resetPasswordTest:");
		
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
		logger.debug("getUsuarioTest:");
		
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
		logger.debug("getPermisosRolTest:");
		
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
		logger.debug("validarTokenTest:");
		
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
		logger.debug("configurarDominioTest:");
		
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
		logger.debug("getOrganizacionPorCodigoTest:");
		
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
		logger.debug("getPermisoRolTest:");
		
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
	// Metodos base de pruebas unitarias
	/* *******************************************************************/
	
	@Test
	public void testDummy() {
		Assert.assertTrue(true);
	}	
	
	private ApiHeader getApiHeader() {
		String source="junit";
		Long userId=1L;
		String tenandId="sm";
		return new ApiHeader(source, userId, tenandId);
	}
	
}
