package com.ospinternational.sm.smpa.api.client.impl.seguridad;

import java.util.concurrent.Future;
import java.util.List;
import java.util.ArrayList;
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
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.client.SmBaseApiClientDummyImpl;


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
	public SmpasegDominioApi findDominio(LongParameter parameter) throws SmException {
		logger.info(String.format("findDominio: %s", parameter));
		
		return dominioApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegDominioApi> findEntriesDominio(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesDominio: %s", parameter));
		
		List<SmpasegDominioApi> list = dominioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesDominio: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countDominio(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countDominio: %s", parameter));
		List<SmpasegDominioApi> list = dominioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countDominio: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveDominio(DataParameter<SmpasegDominioApi> parameter) throws SmException {
		logger.info(String.format("saveDominio: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (dominioApiList.size()+1));
			dominioApiList.add(parameter.getData());
		}else{
			dominioApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteDominio(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteDominio: %s", parameter));
		
		dominioApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createDominio(SmpasegDominioCreateParameter parameter) throws SmException {
		logger.info(String.format("createDominio: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Dominio: ***

		return null;
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpasegDominioApi> findAllDominio(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllDominio: %s", parameter));
		return dominioApiList;
	}

	
	/* **********************************************************************
	 * Metodos Rol
	 * ******************************************************************* */

	private List<SmpasegRolApi> rolApiList = new ArrayList<SmpasegRolApi>();

	@Override
	public SmpasegRolApi findRol(LongParameter parameter) throws SmException {
		logger.info(String.format("findRol: %s", parameter));
		
		return rolApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegRolApi> findEntriesRol(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesRol: %s", parameter));
		
		List<SmpasegRolApi> list = rolApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRol: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countRol(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countRol: %s", parameter));
		List<SmpasegRolApi> list = rolApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRol: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveRol(DataParameter<SmpasegRolApi> parameter) throws SmException {
		logger.info(String.format("saveRol: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (rolApiList.size()+1));
			rolApiList.add(parameter.getData());
		}else{
			rolApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteRol(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteRol: %s", parameter));
		
		rolApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmpasegRolApi> findAllRol(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllRol: %s", parameter));
		return rolApiList;
	}

	
	/* **********************************************************************
	 * Metodos Organizacion
	 * ******************************************************************* */

	private List<SmpasegOrganizacionApi> organizacionApiList = new ArrayList<SmpasegOrganizacionApi>();

	@Override
	public SmpasegOrganizacionApi findOrganizacion(LongParameter parameter) throws SmException {
		logger.info(String.format("findOrganizacion: %s", parameter));
		
		return organizacionApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegOrganizacionApi> findEntriesOrganizacion(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesOrganizacion: %s", parameter));
		
		List<SmpasegOrganizacionApi> list = organizacionApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesOrganizacion: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countOrganizacion(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countOrganizacion: %s", parameter));
		List<SmpasegOrganizacionApi> list = organizacionApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countOrganizacion: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveOrganizacion(DataParameter<SmpasegOrganizacionApi> parameter) throws SmException {
		logger.info(String.format("saveOrganizacion: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (organizacionApiList.size()+1));
			organizacionApiList.add(parameter.getData());
		}else{
			organizacionApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteOrganizacion(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteOrganizacion: %s", parameter));
		
		organizacionApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmpasegOrganizacionApi> findAllOrganizacion(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllOrganizacion: %s", parameter));
		return organizacionApiList;
	}

	
	/* **********************************************************************
	 * Metodos Usuario
	 * ******************************************************************* */

	private List<SmpasegUsuarioApi> usuarioApiList = new ArrayList<SmpasegUsuarioApi>();

	@Override
	public SmpasegUsuarioApi findUsuario(LongParameter parameter) throws SmException {
		logger.info(String.format("findUsuario: %s", parameter));
		
		return usuarioApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegUsuarioApi> findEntriesUsuario(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesUsuario: %s", parameter));
		
		List<SmpasegUsuarioApi> list = usuarioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesUsuario: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countUsuario(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countUsuario: %s", parameter));
		List<SmpasegUsuarioApi> list = usuarioApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countUsuario: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveUsuario(DataParameter<SmpasegUsuarioApi> parameter) throws SmException {
		logger.info(String.format("saveUsuario: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (usuarioApiList.size()+1));
			usuarioApiList.add(parameter.getData());
		}else{
			usuarioApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteUsuario(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteUsuario: %s", parameter));
		
		usuarioApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos Permiso
	 * ******************************************************************* */

	private List<SmpasegPermisoApi> permisoApiList = new ArrayList<SmpasegPermisoApi>();

	@Override
	public SmpasegPermisoApi findPermiso(LongParameter parameter) throws SmException {
		logger.info(String.format("findPermiso: %s", parameter));
		
		return permisoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegPermisoApi> findEntriesPermiso(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesPermiso: %s", parameter));
		
		List<SmpasegPermisoApi> list = permisoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesPermiso: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countPermiso(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countPermiso: %s", parameter));
		List<SmpasegPermisoApi> list = permisoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countPermiso: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long savePermiso(DataParameter<SmpasegPermisoApi> parameter) throws SmException {
		logger.info(String.format("savePermiso: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (permisoApiList.size()+1));
			permisoApiList.add(parameter.getData());
		}else{
			permisoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deletePermiso(LongParameter parameter) throws SmException {
		logger.info(String.format("deletePermiso: %s", parameter));
		
		permisoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmpasegPermisoApi> findAllPermiso(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllPermiso: %s", parameter));
		return permisoApiList;
	}

	
	/* **********************************************************************
	 * Metodos PermisoRol
	 * ******************************************************************* */

	private List<SmpasegPermisoRolApi> permisoRolApiList = new ArrayList<SmpasegPermisoRolApi>();

	@Override
	public SmpasegPermisoRolApi findPermisoRol(LongParameter parameter) throws SmException {
		logger.info(String.format("findPermisoRol: %s", parameter));
		
		return permisoRolApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegPermisoRolApi> findEntriesPermisoRol(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesPermisoRol: %s", parameter));
		
		List<SmpasegPermisoRolApi> list = permisoRolApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesPermisoRol: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countPermisoRol(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countPermisoRol: %s", parameter));
		List<SmpasegPermisoRolApi> list = permisoRolApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countPermisoRol: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long savePermisoRol(DataParameter<SmpasegPermisoRolApi> parameter) throws SmException {
		logger.info(String.format("savePermisoRol: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (permisoRolApiList.size()+1));
			permisoRolApiList.add(parameter.getData());
		}else{
			permisoRolApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deletePermisoRol(LongParameter parameter) throws SmException {
		logger.info(String.format("deletePermisoRol: %s", parameter));
		
		permisoRolApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos AuditoriaUsuarios
	 * ******************************************************************* */

	private List<SmpasegAuditoriaUsuariosApi> auditoriaUsuariosApiList = new ArrayList<SmpasegAuditoriaUsuariosApi>();

	@Override
	public SmpasegAuditoriaUsuariosApi findAuditoriaUsuarios(LongParameter parameter) throws SmException {
		logger.info(String.format("findAuditoriaUsuarios: %s", parameter));
		
		return auditoriaUsuariosApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegAuditoriaUsuariosApi> findEntriesAuditoriaUsuarios(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesAuditoriaUsuarios: %s", parameter));
		
		List<SmpasegAuditoriaUsuariosApi> list = auditoriaUsuariosApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesAuditoriaUsuarios: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countAuditoriaUsuarios(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countAuditoriaUsuarios: %s", parameter));
		List<SmpasegAuditoriaUsuariosApi> list = auditoriaUsuariosApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countAuditoriaUsuarios: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveAuditoriaUsuarios(DataParameter<SmpasegAuditoriaUsuariosApi> parameter) throws SmException {
		logger.info(String.format("saveAuditoriaUsuarios: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (auditoriaUsuariosApiList.size()+1));
			auditoriaUsuariosApiList.add(parameter.getData());
		}else{
			auditoriaUsuariosApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public Long createAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmException {
		logger.info(String.format("createAuditoriaUsuarios: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_AuditoriaUsuarios: ***

		return null;
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Future<Long> createAsyncAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmException {
		logger.info(String.format("createAsyncAuditoriaUsuarios: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createAsync_AuditoriaUsuarios: ***

		return null;
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos CategoriaTaller
	 * ******************************************************************* */

	private List<SmpasegCategoriaTallerApi> categoriaTallerApiList = new ArrayList<SmpasegCategoriaTallerApi>();

	@Override
	public SmpasegCategoriaTallerApi findCategoriaTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("findCategoriaTaller: %s", parameter));
		
		return categoriaTallerApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpasegCategoriaTallerApi> findEntriesCategoriaTaller(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesCategoriaTaller: %s", parameter));
		
		List<SmpasegCategoriaTallerApi> list = categoriaTallerApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesCategoriaTaller: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countCategoriaTaller(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countCategoriaTaller: %s", parameter));
		List<SmpasegCategoriaTallerApi> list = categoriaTallerApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countCategoriaTaller: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveCategoriaTaller(DataParameter<SmpasegCategoriaTallerApi> parameter) throws SmException {
		logger.info(String.format("saveCategoriaTaller: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (categoriaTallerApiList.size()+1));
			categoriaTallerApiList.add(parameter.getData());
		}else{
			categoriaTallerApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteCategoriaTaller(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteCategoriaTaller: %s", parameter));
		
		categoriaTallerApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public List<SmpasegCategoriaTallerApi> findAllCategoriaTaller(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("findAllCategoriaTaller: %s", parameter));
		return categoriaTallerApiList;
	}


	@Override
	public SmpasegUsuarioApi autenticacion(AutenticacionParameter parameter) throws SmException {
		logger.info(String.format("autenticacion: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_autenticacion: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void cambiarPassword(CambiarPasswordParameter parameter) throws SmException {
		logger.info(String.format("cambiarPassword: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_cambiarPassword: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void resetPassword(ResetPasswordParameter parameter) throws SmException {
		logger.info(String.format("resetPassword: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_resetPassword: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmpasegUsuarioApi getUsuario(GetUsuarioParameter parameter) throws SmException {
		logger.info(String.format("getUsuario: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getUsuario: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<PermisoDto> getPermisosRol(GetPermisosRolParameter parameter) throws SmException {
		logger.info(String.format("getPermisosRol: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getPermisosRol: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public DatosToken validarToken(ValidarTokenParameter parameter) throws SmException {
		logger.info(String.format("validarToken: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_validarToken: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public String configurarDominio(ConfigurarDominioParameter parameter) throws SmException {
		logger.info(String.format("configurarDominio: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_configurarDominio: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmpasegOrganizacionApi getOrganizacionPorCodigo(StringParameter parameter) throws SmException {
		logger.info(String.format("getOrganizacionPorCodigo: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getOrganizacionPorCodigo: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmpasegPermisoRolApi getPermisoRol(GetRolPermisoParameter parameter) throws SmException {
		logger.info(String.format("getPermisoRol: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_getPermisoRol: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
