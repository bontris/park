package com.ospinternational.sm.smpa.api.client.impl.seguridad;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

import org.springframework.util.MultiValueMap;

import com.ospinternational.sm.api.client.SmBaseApiClientDummyImpl;
import com.ospinternational.sm.api.exception.SmApiException;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.ReorderParameter;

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

public class SeguridadClientDummyImpl extends SmBaseApiClientDummyImpl  implements SeguridadClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Dominio
	 * ******************************************************************* */

	private List<SmpasegDominioApi> dominioApiList = new ArrayList<SmpasegDominioApi>();

	@Override
	public SmpasegDominioApi findDominio(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findDominio:"+parameter);
		
		return dominioApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegDominioApi> findEntriesDominio(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesDominio:"+parameter);
		
		List<SmpasegDominioApi> list = dominioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesDominio: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countDominio(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countDominio:"+parameter);
		List<SmpasegDominioApi> list = dominioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countDominio: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveDominio(DataParameter<SmpasegDominioApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveDominio:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (dominioApiList.size()+1));
			dominioApiList.add(parameter.getData());
		}else{
			dominioApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteDominio(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteDominio:"+parameter);
		
		dominioApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createDominio(SmpasegDominioCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createDominio:"+parameter);
		return null;
	}
	

	@Override
	public List<SmpasegDominioApi> findAllDominio(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllDominio:"+parameter);
		return dominioApiList;
	}

	
	/* **********************************************************************
	 * Metodos Rol
	 * ******************************************************************* */

	private List<SmpasegRolApi> rolApiList = new ArrayList<SmpasegRolApi>();

	@Override
	public SmpasegRolApi findRol(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findRol:"+parameter);
		
		return rolApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegRolApi> findEntriesRol(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesRol:"+parameter);
		
		List<SmpasegRolApi> list = rolApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRol: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countRol(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countRol:"+parameter);
		List<SmpasegRolApi> list = rolApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRol: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveRol(DataParameter<SmpasegRolApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveRol:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (rolApiList.size()+1));
			rolApiList.add(parameter.getData());
		}else{
			rolApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteRol(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteRol:"+parameter);
		
		rolApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmpasegRolApi> findAllRol(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllRol:"+parameter);
		return rolApiList;
	}

	
	/* **********************************************************************
	 * Metodos Organizacion
	 * ******************************************************************* */

	private List<SmpasegOrganizacionApi> organizacionApiList = new ArrayList<SmpasegOrganizacionApi>();

	@Override
	public SmpasegOrganizacionApi findOrganizacion(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findOrganizacion:"+parameter);
		
		return organizacionApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegOrganizacionApi> findEntriesOrganizacion(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesOrganizacion:"+parameter);
		
		List<SmpasegOrganizacionApi> list = organizacionApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesOrganizacion: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countOrganizacion(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countOrganizacion:"+parameter);
		List<SmpasegOrganizacionApi> list = organizacionApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countOrganizacion: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveOrganizacion(DataParameter<SmpasegOrganizacionApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveOrganizacion:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (organizacionApiList.size()+1));
			organizacionApiList.add(parameter.getData());
		}else{
			organizacionApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteOrganizacion(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteOrganizacion:"+parameter);
		
		organizacionApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmpasegOrganizacionApi> findAllOrganizacion(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllOrganizacion:"+parameter);
		return organizacionApiList;
	}

	
	/* **********************************************************************
	 * Metodos Usuario
	 * ******************************************************************* */

	private List<SmpasegUsuarioApi> usuarioApiList = new ArrayList<SmpasegUsuarioApi>();

	@Override
	public SmpasegUsuarioApi findUsuario(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findUsuario:"+parameter);
		
		return usuarioApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegUsuarioApi> findEntriesUsuario(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesUsuario:"+parameter);
		
		List<SmpasegUsuarioApi> list = usuarioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesUsuario: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countUsuario(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countUsuario:"+parameter);
		List<SmpasegUsuarioApi> list = usuarioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countUsuario: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveUsuario(DataParameter<SmpasegUsuarioApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveUsuario:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (usuarioApiList.size()+1));
			usuarioApiList.add(parameter.getData());
		}else{
			usuarioApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteUsuario(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteUsuario:"+parameter);
		
		usuarioApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos Permiso
	 * ******************************************************************* */

	private List<SmpasegPermisoApi> permisoApiList = new ArrayList<SmpasegPermisoApi>();

	@Override
	public SmpasegPermisoApi findPermiso(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findPermiso:"+parameter);
		
		return permisoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegPermisoApi> findEntriesPermiso(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesPermiso:"+parameter);
		
		List<SmpasegPermisoApi> list = permisoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesPermiso: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countPermiso(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countPermiso:"+parameter);
		List<SmpasegPermisoApi> list = permisoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countPermiso: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long savePermiso(DataParameter<SmpasegPermisoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("savePermiso:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (permisoApiList.size()+1));
			permisoApiList.add(parameter.getData());
		}else{
			permisoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deletePermiso(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deletePermiso:"+parameter);
		
		permisoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmpasegPermisoApi> findAllPermiso(SmBaseParameter parameter) throws SmException {
		if(isInfo)logger.info("findAllPermiso:"+parameter);
		return permisoApiList;
	}

	
	/* **********************************************************************
	 * Metodos PermisoRol
	 * ******************************************************************* */

	private List<SmpasegPermisoRolApi> permisoRolApiList = new ArrayList<SmpasegPermisoRolApi>();

	@Override
	public SmpasegPermisoRolApi findPermisoRol(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findPermisoRol:"+parameter);
		
		return permisoRolApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegPermisoRolApi> findEntriesPermisoRol(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesPermisoRol:"+parameter);
		
		List<SmpasegPermisoRolApi> list = permisoRolApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesPermisoRol: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countPermisoRol(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countPermisoRol:"+parameter);
		List<SmpasegPermisoRolApi> list = permisoRolApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countPermisoRol: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long savePermisoRol(DataParameter<SmpasegPermisoRolApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("savePermisoRol:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (permisoRolApiList.size()+1));
			permisoRolApiList.add(parameter.getData());
		}else{
			permisoRolApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deletePermisoRol(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deletePermisoRol:"+parameter);
		
		permisoRolApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos AuditoriaUsuarios
	 * ******************************************************************* */

	private List<SmpasegAuditoriaUsuariosApi> auditoriaUsuariosApiList = new ArrayList<SmpasegAuditoriaUsuariosApi>();

	@Override
	public SmpasegAuditoriaUsuariosApi findAuditoriaUsuarios(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findAuditoriaUsuarios:"+parameter);
		
		return auditoriaUsuariosApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegAuditoriaUsuariosApi> findEntriesAuditoriaUsuarios(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesAuditoriaUsuarios:"+parameter);
		
		List<SmpasegAuditoriaUsuariosApi> list = auditoriaUsuariosApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesAuditoriaUsuarios: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countAuditoriaUsuarios(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countAuditoriaUsuarios:"+parameter);
		List<SmpasegAuditoriaUsuariosApi> list = auditoriaUsuariosApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countAuditoriaUsuarios: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveAuditoriaUsuarios(DataParameter<SmpasegAuditoriaUsuariosApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveAuditoriaUsuarios:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (auditoriaUsuariosApiList.size()+1));
			auditoriaUsuariosApiList.add(parameter.getData());
		}else{
			auditoriaUsuariosApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public Long createAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createAuditoriaUsuarios:"+parameter);
		return null;
	}
	

	@Override
	public Future<Long> createAsyncAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createAsyncAuditoriaUsuarios:"+parameter);
		return null;
	}

	@Override
	public SmpasegUsuarioApi autenticacion(AutenticacionParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("autenticacion:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_autenticacion: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void cambiarPassword(CambiarPasswordParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("cambiarPassword:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_cambiarPassword: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void resetPassword(ResetPasswordParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("resetPassword:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_resetPassword: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmpasegUsuarioApi getUsuario(GetUsuarioParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getUsuario:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getUsuario: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<PermisoDto> getPermisosRol(GetPermisosRolParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getPermisosRol:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getPermisosRol: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public DatosToken validarToken(ValidarTokenParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("validarToken:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_validarToken: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public String configurarDominio(ConfigurarDominioParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("configurarDominio:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_configurarDominio: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmpasegOrganizacionApi getOrganizacionPorCodigo(StringParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getOrganizacionPorCodigo:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getOrganizacionPorCodigo: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmpasegPermisoRolApi getPermisoRol(GetRolPermisoParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("getPermisoRol:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getPermisoRol: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
