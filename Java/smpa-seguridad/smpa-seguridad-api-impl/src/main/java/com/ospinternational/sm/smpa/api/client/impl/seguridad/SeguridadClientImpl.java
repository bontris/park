package com.ospinternational.sm.smpa.api.client.impl.seguridad;

import java.util.List;
import java.util.concurrent.Future;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.AsyncRestTemplate;
import org.springframework.web.client.RestTemplate;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import org.springframework.util.MultiValueMap;

import com.ospinternational.sm.api.client.impl.SmBaseApiClientRestImpl;
import com.ospinternational.sm.api.exception.SmApiException;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;


import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegDominioApi;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegDominioCreateParameter;

import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegRolApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegOrganizacionApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoRolApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegAuditoriaUsuariosApi;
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
 * Implementacion simple de la interfaz API para SeguridadClient
 * @author OSP International
 *
 */
 @Component
public class SeguridadClientImpl extends SmBaseApiClientRestImpl  implements  SeguridadClient{

    @Autowired
    private RestTemplate smRestTemplate;

	/**
	 * Obtiene la instancia del RestTemplate para realizar peticiones Web-Service tipo REST
	 * @return
	 */
	private RestTemplate getRestTemplate(){
	    return smRestTemplate;				
	}
	
	/**
	 * Setea la instancia del RestTemplate para realizar peticiones Web-Service tipo REST
	 * Normalmente restTemplate es un bean y no requiere ser seteado
	 * Este metodo se utiliza cuando no se tiene el bean de Spring inicializado
	 */
	public void setSmRestTemplate(RestTemplate restTemplate){
	    this.smRestTemplate = restTemplate;				
	}	
	
	private AsyncRestTemplate getAsyncRestTemplate(){		
	    return new AsyncRestTemplate();				
	}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Dominio 
	 * ******************************************************************* */
	
	@Override
	public SmpasegDominioApi findDominio(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findDominio:"+parameter);
		try {
			return SeguridadClientImplCommon.findDominio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countDominio(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countDominio"+parameter);
		try {
			return SeguridadClientImplCommon.countDominio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpasegDominioApi> findEntriesDominio(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesDominio:"+parameter);
		try {
			return SeguridadClientImplCommon.findEntriesDominio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveDominio(DataParameter<SmpasegDominioApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveDominio:"+parameter);
		try {
			return SeguridadClientImplCommon.saveDominio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteDominio(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteDominio:"+parameter);
		try {
			SeguridadClientImplCommon.deleteDominio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	

	@Override
	public Long createDominio(SmpasegDominioCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createDominio:"+parameter);
		try {
			return SeguridadClientImplCommon.createDominio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	
	@Override
	public List<SmpasegDominioApi> findAllDominio(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllDominio:"+parameter);
		try {
			return SeguridadClientImplCommon.findAllDominio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Rol 
	 * ******************************************************************* */
	
	@Override
	public SmpasegRolApi findRol(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findRol:"+parameter);
		try {
			return SeguridadClientImplCommon.findRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countRol(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countRol"+parameter);
		try {
			return SeguridadClientImplCommon.countRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpasegRolApi> findEntriesRol(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesRol:"+parameter);
		try {
			return SeguridadClientImplCommon.findEntriesRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveRol(DataParameter<SmpasegRolApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveRol:"+parameter);
		try {
			return SeguridadClientImplCommon.saveRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteRol(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteRol:"+parameter);
		try {
			SeguridadClientImplCommon.deleteRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	@Override
	public List<SmpasegRolApi> findAllRol(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllRol:"+parameter);
		try {
			return SeguridadClientImplCommon.findAllRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Organizacion 
	 * ******************************************************************* */
	
	@Override
	public SmpasegOrganizacionApi findOrganizacion(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findOrganizacion:"+parameter);
		try {
			return SeguridadClientImplCommon.findOrganizacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countOrganizacion(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countOrganizacion"+parameter);
		try {
			return SeguridadClientImplCommon.countOrganizacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpasegOrganizacionApi> findEntriesOrganizacion(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesOrganizacion:"+parameter);
		try {
			return SeguridadClientImplCommon.findEntriesOrganizacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveOrganizacion(DataParameter<SmpasegOrganizacionApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveOrganizacion:"+parameter);
		try {
			return SeguridadClientImplCommon.saveOrganizacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteOrganizacion(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteOrganizacion:"+parameter);
		try {
			SeguridadClientImplCommon.deleteOrganizacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	@Override
	public List<SmpasegOrganizacionApi> findAllOrganizacion(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllOrganizacion:"+parameter);
		try {
			return SeguridadClientImplCommon.findAllOrganizacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Usuario 
	 * ******************************************************************* */
	
	@Override
	public SmpasegUsuarioApi findUsuario(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findUsuario:"+parameter);
		try {
			return SeguridadClientImplCommon.findUsuario(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countUsuario(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countUsuario"+parameter);
		try {
			return SeguridadClientImplCommon.countUsuario(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpasegUsuarioApi> findEntriesUsuario(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesUsuario:"+parameter);
		try {
			return SeguridadClientImplCommon.findEntriesUsuario(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveUsuario(DataParameter<SmpasegUsuarioApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveUsuario:"+parameter);
		try {
			return SeguridadClientImplCommon.saveUsuario(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteUsuario(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteUsuario:"+parameter);
		try {
			SeguridadClientImplCommon.deleteUsuario(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos Permiso 
	 * ******************************************************************* */
	
	@Override
	public SmpasegPermisoApi findPermiso(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findPermiso:"+parameter);
		try {
			return SeguridadClientImplCommon.findPermiso(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countPermiso(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countPermiso"+parameter);
		try {
			return SeguridadClientImplCommon.countPermiso(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpasegPermisoApi> findEntriesPermiso(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesPermiso:"+parameter);
		try {
			return SeguridadClientImplCommon.findEntriesPermiso(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long savePermiso(DataParameter<SmpasegPermisoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("savePermiso:"+parameter);
		try {
			return SeguridadClientImplCommon.savePermiso(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deletePermiso(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deletePermiso:"+parameter);
		try {
			SeguridadClientImplCommon.deletePermiso(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	@Override
	public List<SmpasegPermisoApi> findAllPermiso(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllPermiso:"+parameter);
		try {
			return SeguridadClientImplCommon.findAllPermiso(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos PermisoRol 
	 * ******************************************************************* */
	
	@Override
	public SmpasegPermisoRolApi findPermisoRol(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findPermisoRol:"+parameter);
		try {
			return SeguridadClientImplCommon.findPermisoRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countPermisoRol(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countPermisoRol"+parameter);
		try {
			return SeguridadClientImplCommon.countPermisoRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpasegPermisoRolApi> findEntriesPermisoRol(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesPermisoRol:"+parameter);
		try {
			return SeguridadClientImplCommon.findEntriesPermisoRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long savePermisoRol(DataParameter<SmpasegPermisoRolApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("savePermisoRol:"+parameter);
		try {
			return SeguridadClientImplCommon.savePermisoRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deletePermisoRol(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deletePermisoRol:"+parameter);
		try {
			SeguridadClientImplCommon.deletePermisoRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	/* **********************************************************************
	 * Metodos AuditoriaUsuarios 
	 * ******************************************************************* */
	
	@Override
	public SmpasegAuditoriaUsuariosApi findAuditoriaUsuarios(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findAuditoriaUsuarios:"+parameter);
		try {
			return SeguridadClientImplCommon.findAuditoriaUsuarios(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countAuditoriaUsuarios(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countAuditoriaUsuarios"+parameter);
		try {
			return SeguridadClientImplCommon.countAuditoriaUsuarios(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpasegAuditoriaUsuariosApi> findEntriesAuditoriaUsuarios(ListPageParameter parameter)
			throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesAuditoriaUsuarios:"+parameter);
		try {
			return SeguridadClientImplCommon.findEntriesAuditoriaUsuarios(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveAuditoriaUsuarios(DataParameter<SmpasegAuditoriaUsuariosApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveAuditoriaUsuarios:"+parameter);
		try {
			return SeguridadClientImplCommon.saveAuditoriaUsuarios(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public Long createAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createAuditoriaUsuarios:"+parameter);
		try {
			return SeguridadClientImplCommon.createAuditoriaUsuarios(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Async
	@Override
	public Future<Long> createAsyncAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createAsyncAuditoriaUsuarios:"+parameter);
		try {
			return new AsyncResult<Long>(SeguridadClientImplCommon.createAuditoriaUsuarios(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter));
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public SmpasegUsuarioApi autenticacion(AutenticacionParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("autenticacion:"+parameter);
		try {
			return  SeguridadClientImplCommon.autenticacion(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public void cambiarPassword(CambiarPasswordParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("cambiarPassword:"+parameter);
		try {
			SeguridadClientImplCommon.cambiarPassword(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public void resetPassword(ResetPasswordParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("resetPassword:"+parameter);
		try {
			SeguridadClientImplCommon.resetPassword(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public SmpasegUsuarioApi getUsuario(GetUsuarioParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getUsuario:"+parameter);
		try {
			return  SeguridadClientImplCommon.getUsuario(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public List<PermisoDto> getPermisosRol(GetPermisosRolParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getPermisosRol:"+parameter);
		try {
			return  SeguridadClientImplCommon.getPermisosRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public DatosToken validarToken(ValidarTokenParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("validarToken:"+parameter);
		try {
			return  SeguridadClientImplCommon.validarToken(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public String configurarDominio(ConfigurarDominioParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("configurarDominio:"+parameter);
		try {
			return  SeguridadClientImplCommon.configurarDominio(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public SmpasegOrganizacionApi getOrganizacionPorCodigo(StringParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getOrganizacionPorCodigo:"+parameter);
		try {
			return  SeguridadClientImplCommon.getOrganizacionPorCodigo(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	@Override
	public SmpasegPermisoRolApi getPermisoRol(GetRolPermisoParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getPermisoRol:"+parameter);
		try {
			return  SeguridadClientImplCommon.getPermisoRol(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

}
