package com.ospinternational.sm.smpa.core.business;

import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.response.IntegerResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.response.DataListResponse;
import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.parameter.manager.ManagerParameter;
import com.ospinternational.sm.api.parameter.manager.SmDataSetParameter;
import com.ospinternational.sm.api.response.manager.SmDataSetResponse;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.response.ValidationFieldResponse;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import org.springframework.web.multipart.MultipartFile;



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
 * Clase que implementa la logica para realizar la funcionalidad del CORE
 * @author OSP International
 *
 */
public interface SeguridadCoreBusiness {



//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Dominio
	 * ******************************************************************* */
	
	public DataResponse<SmpasegDominioApi> findDominio(LongParameter parameter) throws SmException ;	
	
	public CountResponse countDominio(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpasegDominioApi> findEntriesDominio(ListPageParameter parameter) throws SmException ;

	public IdResponse saveDominio(DataParameter<SmpasegDominioApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteDominio(LongParameter parameter) throws SmException;

	public IdResponse createDominio(SmpasegDominioCreateParameter parameter) throws SmException;
	

	public SmpasegDominioListResponse findAllDominio(SmBaseParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos Rol
	 * ******************************************************************* */
	
	public DataResponse<SmpasegRolApi> findRol(LongParameter parameter) throws SmException ;	
	
	public CountResponse countRol(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpasegRolApi> findEntriesRol(ListPageParameter parameter) throws SmException ;

	public IdResponse saveRol(DataParameter<SmpasegRolApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteRol(LongParameter parameter) throws SmException;

	public SmpasegRolListResponse findAllRol(SmBaseParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos Organizacion
	 * ******************************************************************* */
	
	public DataResponse<SmpasegOrganizacionApi> findOrganizacion(LongParameter parameter) throws SmException ;	
	
	public CountResponse countOrganizacion(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpasegOrganizacionApi> findEntriesOrganizacion(ListPageParameter parameter) throws SmException ;

	public IdResponse saveOrganizacion(DataParameter<SmpasegOrganizacionApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteOrganizacion(LongParameter parameter) throws SmException;

	public SmpasegOrganizacionListResponse findAllOrganizacion(SmBaseParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos Usuario
	 * ******************************************************************* */
	
	public DataResponse<SmpasegUsuarioApi> findUsuario(LongParameter parameter) throws SmException ;	
	
	public CountResponse countUsuario(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpasegUsuarioApi> findEntriesUsuario(ListPageParameter parameter) throws SmException ;

	public IdResponse saveUsuario(DataParameter<SmpasegUsuarioApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteUsuario(LongParameter parameter) throws SmException;

	/* **********************************************************************
	 * Metodos Permiso
	 * ******************************************************************* */
	
	public DataResponse<SmpasegPermisoApi> findPermiso(LongParameter parameter) throws SmException ;	
	
	public CountResponse countPermiso(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpasegPermisoApi> findEntriesPermiso(ListPageParameter parameter) throws SmException ;

	public IdResponse savePermiso(DataParameter<SmpasegPermisoApi> parameter) throws SmException ;
	

	public SmBaseResponse deletePermiso(LongParameter parameter) throws SmException;

	public SmpasegPermisoListResponse findAllPermiso(SmBaseParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos PermisoRol
	 * ******************************************************************* */
	
	public DataResponse<SmpasegPermisoRolApi> findPermisoRol(LongParameter parameter) throws SmException ;	
	
	public CountResponse countPermisoRol(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpasegPermisoRolApi> findEntriesPermisoRol(ListPageParameter parameter) throws SmException ;

	public IdResponse savePermisoRol(DataParameter<SmpasegPermisoRolApi> parameter) throws SmException ;
	

	public SmBaseResponse deletePermisoRol(LongParameter parameter) throws SmException;

	/* **********************************************************************
	 * Metodos AuditoriaUsuarios
	 * ******************************************************************* */
	
	public DataResponse<SmpasegAuditoriaUsuariosApi> findAuditoriaUsuarios(LongParameter parameter) throws SmException ;	
	
	public CountResponse countAuditoriaUsuarios(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpasegAuditoriaUsuariosApi> findEntriesAuditoriaUsuarios(ListPageParameter parameter) throws SmException ;

	public IdResponse saveAuditoriaUsuarios(DataParameter<SmpasegAuditoriaUsuariosApi> parameter) throws SmException ;
	

	public IdResponse createAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmException;
	

	/**
	 * Autenticarse en el sistema	
	*/
	public SmpasegUsuarioResponse autenticacion(AutenticacionParameter parameter) throws SmException;
	

	/**
	 * Modificar Password	
	*/
	public SmBaseResponse cambiarPassword(CambiarPasswordParameter parameter) throws SmException;
	

	/**
	 * Reset del password. 	
	*/
	public SmBaseResponse resetPassword(ResetPasswordParameter parameter) throws SmException;
	

	/**
	 * Consulta usuario por diferentes paramettros	
	*/
	public SmpasegUsuarioResponse getUsuario(GetUsuarioParameter parameter) throws SmException;
	

	/**
	 * Consulta Los permisos del Rol	
	*/
	public PermisoDtoListResponse getPermisosRol(GetPermisosRolParameter parameter) throws SmException;
	

	/**
	 * Validar Token Aplicación	
	*/
	public DatosTokenResponse validarToken(ValidarTokenParameter parameter) throws SmException;
	

	/**
	 * Configurar Dominio	
	*/
	public StringResponse configurarDominio(ConfigurarDominioParameter parameter) throws SmException;
	

	/**
	 * Consulta Organizacion por Codigo	
	*/
	public SmpasegOrganizacionResponse getOrganizacionPorCodigo(StringParameter parameter) throws SmException;
	

	/**
	 * Consulta registro de permiso por rol por diferentes parametros	
	*/
	public SmpasegPermisoRolResponse getPermisoRol(GetRolPermisoParameter parameter) throws SmException;
	
	/**
	 * Retorna información de estado del microservicio: configuración, estado
	 * @param option tipo de datos a retornar
	 * @return
	 */
	public String smManagerGet(String option) throws SmException;
	
	/**
	 * Cambia configuración o estado del microservicio
	 * @param parameter parametros 
	 */
	public void smManagerSet(ManagerParameter parameter) throws SmException, Exception;
	
	/**
	 * Carga datos iniciales o por defecto
	 * @param parameter
	 * @return
	 * @throws SmException
	 * @throws Exception
	 */
	public SmBaseResponse loadInitData(StringParameter parameter) throws SmException, Exception;	
	
	
	/**
	 * Proceso o tarea automatica. El metodo se ejecuta de manera asincrona
	 * @param parameter
	 * @return
	 * @throws SmException
	 * @throws Exception
	 */
	public SmBaseResponse processTask(StringParameter parameter) throws SmException, Exception;	
	
	/**
	 * Guarda datos envisdos desde el componente ETL
	 * @param parameter
	 * @return
	 * @throws SmException
	 * @throws Exception
	 */
	public SmDataSetResponse saveEtlData(SmDataSetParameter parameter) throws SmException, Exception;
	
	/**
	 * Metodo que ejecuta script sql por demanda
	 * @param parameter
	 * @return
	 * @throws SmException
	 * @throws Exception
	 */
	public SmBaseResponse updateSchema(StringParameter parameter) throws SmException, Exception;
			
}
