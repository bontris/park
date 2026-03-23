package com.ospinternational.sm.smpa.api.client.impl.seguridad;
import com.ospinternational.sm.api.parameter.SmBaseParameter;

import org.springframework.web.client.RestTemplate;
import org.springframework.stereotype.Component;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.scheduling.annotation.Async;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.concurrent.Future;
import java.util.List;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ValidarTokenParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegDominioCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegAuditoriaUsuariosCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ResetPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetUsuarioParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetRolPermisoParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetPermisosRolParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ConfigurarDominioParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.CambiarPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.AutenticacionParameter;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegRolApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoRolApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegOrganizacionApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegDominioApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegCategoriaTallerApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegAuditoriaUsuariosApi;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.PermisoDto;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.DatosToken;
import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.util.ApiValidationUtil;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.client.impl.SmBaseApiClientRestImpl;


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
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Dominio 
	 * ******************************************************************* */
	
	@Override
	public SmpasegDominioApi findDominio(LongParameter parameter) throws SmException {
		logger.info(String.format("findDominio:%s", parameter));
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
	public Integer countDominio(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countDominio:%s", parameter));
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
	public List<SmpasegDominioApi> findEntriesDominio(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesDominio:"+parameter);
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
	public Long saveDominio(DataParameter<SmpasegDominioApi> parameter) throws SmException {
		logger.info(String.format("saveDominio:%s", parameter));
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
	public void deleteDominio(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteDominio:%s", parameter));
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
	public Long createDominio(SmpasegDominioCreateParameter parameter) throws SmException {
		logger.info(String.format("createDominio:%s", parameter));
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
		logger.info(String.format("findAllDominio:%s", parameter));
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
	public SmpasegRolApi findRol(LongParameter parameter) throws SmException {
		logger.info(String.format("findRol:%s", parameter));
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
	public Integer countRol(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countRol:%s", parameter));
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
	public List<SmpasegRolApi> findEntriesRol(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesRol:"+parameter);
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
	public Long saveRol(DataParameter<SmpasegRolApi> parameter) throws SmException {
		logger.info(String.format("saveRol:%s", parameter));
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
	public void deleteRol(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteRol:%s", parameter));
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
		logger.info(String.format("findAllRol:%s", parameter));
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
	public SmpasegOrganizacionApi findOrganizacion(LongParameter parameter) throws SmException {
		logger.info(String.format("findOrganizacion:%s", parameter));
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
	public Integer countOrganizacion(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countOrganizacion:%s", parameter));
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
	public List<SmpasegOrganizacionApi> findEntriesOrganizacion(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesOrganizacion:"+parameter);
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
	public Long saveOrganizacion(DataParameter<SmpasegOrganizacionApi> parameter) throws SmException {
		logger.info(String.format("saveOrganizacion:%s", parameter));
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
	public void deleteOrganizacion(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteOrganizacion:%s", parameter));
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
		logger.info(String.format("findAllOrganizacion:%s", parameter));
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
	public SmpasegUsuarioApi findUsuario(LongParameter parameter) throws SmException {
		logger.info(String.format("findUsuario:%s", parameter));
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
	public Integer countUsuario(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countUsuario:%s", parameter));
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
	public List<SmpasegUsuarioApi> findEntriesUsuario(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesUsuario:"+parameter);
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
	public Long saveUsuario(DataParameter<SmpasegUsuarioApi> parameter) throws SmException {
		logger.info(String.format("saveUsuario:%s", parameter));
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
	public void deleteUsuario(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteUsuario:%s", parameter));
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
	public SmpasegPermisoApi findPermiso(LongParameter parameter) throws SmException {
		logger.info(String.format("findPermiso:%s", parameter));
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
	public Integer countPermiso(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countPermiso:%s", parameter));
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
	public List<SmpasegPermisoApi> findEntriesPermiso(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesPermiso:"+parameter);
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
	public Long savePermiso(DataParameter<SmpasegPermisoApi> parameter) throws SmException {
		logger.info(String.format("savePermiso:%s", parameter));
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
	public void deletePermiso(LongParameter parameter) throws SmException {
		logger.info(String.format("deletePermiso:%s", parameter));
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
		logger.info(String.format("findAllPermiso:%s", parameter));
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
	public SmpasegPermisoRolApi findPermisoRol(LongParameter parameter) throws SmException {
		logger.info(String.format("findPermisoRol:%s", parameter));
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
	public Integer countPermisoRol(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countPermisoRol:%s", parameter));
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
	public List<SmpasegPermisoRolApi> findEntriesPermisoRol(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesPermisoRol:"+parameter);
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
	public Long savePermisoRol(DataParameter<SmpasegPermisoRolApi> parameter) throws SmException {
		logger.info(String.format("savePermisoRol:%s", parameter));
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
	public void deletePermisoRol(LongParameter parameter) throws SmException {
		logger.info(String.format("deletePermisoRol:%s", parameter));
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
	public SmpasegAuditoriaUsuariosApi findAuditoriaUsuarios(LongParameter parameter) throws SmException {
		logger.info(String.format("findAuditoriaUsuarios:%s", parameter));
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
	public Integer countAuditoriaUsuarios(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countAuditoriaUsuarios:%s", parameter));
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
	public List<SmpasegAuditoriaUsuariosApi> findEntriesAuditoriaUsuarios(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesAuditoriaUsuarios:"+parameter);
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
	public Long saveAuditoriaUsuarios(DataParameter<SmpasegAuditoriaUsuariosApi> parameter) throws SmException {
		logger.info(String.format("saveAuditoriaUsuarios:%s", parameter));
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
	public Long createAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmException {
		logger.info(String.format("createAuditoriaUsuarios:%s", parameter));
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
	public Future<Long> createAsyncAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmException {
		logger.info(String.format("createAsyncAuditoriaUsuarios:%s",parameter));
		try {
			return new AsyncResult<Long>(SeguridadClientImplCommon.createAuditoriaUsuarios(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter));
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
	
	/* **********************************************************************
	 * Metodos CategoriaTaller 
	 * ******************************************************************* */
	
	@Override
	public SmpasegCategoriaTallerApi findCategoriaTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("findCategoriaTaller:%s", parameter));
		try {
			return SeguridadClientImplCommon.findCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	
		
	@Override
	public Integer countCategoriaTaller(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countCategoriaTaller:%s", parameter));
		try {
			return SeguridadClientImplCommon.countCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}

	@Override
	public List<SmpasegCategoriaTallerApi> findEntriesCategoriaTaller(ListPageParameter parameter) throws SmException {
		logger.info("findEntriesCategoriaTaller:"+parameter);
		try {
			return SeguridadClientImplCommon.findEntriesCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
		

	@Override
	public Long saveCategoriaTaller(DataParameter<SmpasegCategoriaTallerApi> parameter) throws SmException {
		logger.info(String.format("saveCategoriaTaller:%s", parameter));
		try {
			return SeguridadClientImplCommon.saveCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}
	

	@Override
	public void deleteCategoriaTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteCategoriaTaller:%s", parameter));
		try {
			SeguridadClientImplCommon.deleteCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	
	@Override
	public List<SmpasegCategoriaTallerApi> findAllCategoriaTaller(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllCategoriaTaller:%s", parameter));
		try {
			return SeguridadClientImplCommon.findAllCategoriaTaller(getRestTemplate(), isSslEnabled, ip, port, user, password, urlPathPref, parameter);
		} catch (SmException e) {
			throw e;
		} catch (Exception e) {
			String[] exceptionData = {serviceId, ip, port.toString()};
			throw ApiValidationUtil.requestExceptionToSmApiException(e, exceptionData);
		}	
	}	
	@Override
	public SmpasegUsuarioApi autenticacion(AutenticacionParameter parameter) throws SmException {
		logger.info(String.format("autenticacion:%s", parameter));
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
	public void cambiarPassword(CambiarPasswordParameter parameter) throws SmException {
		logger.info(String.format("cambiarPassword:%s", parameter));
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
	public void resetPassword(ResetPasswordParameter parameter) throws SmException {
		logger.info(String.format("resetPassword:%s", parameter));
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
	public SmpasegUsuarioApi getUsuario(GetUsuarioParameter parameter) throws SmException {
		logger.info(String.format("getUsuario:%s", parameter));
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
	public List<PermisoDto> getPermisosRol(GetPermisosRolParameter parameter) throws SmException {
		logger.info(String.format("getPermisosRol:%s", parameter));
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
	public DatosToken validarToken(ValidarTokenParameter parameter) throws SmException {
		logger.info(String.format("validarToken:%s", parameter));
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
	public String configurarDominio(ConfigurarDominioParameter parameter) throws SmException {
		logger.info(String.format("configurarDominio:%s", parameter));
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
	public SmpasegOrganizacionApi getOrganizacionPorCodigo(StringParameter parameter) throws SmException {
		logger.info(String.format("getOrganizacionPorCodigo:%s", parameter));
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
	public SmpasegPermisoRolApi getPermisoRol(GetRolPermisoParameter parameter) throws SmException {
		logger.info(String.format("getPermisoRol:%s", parameter));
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
