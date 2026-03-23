package com.ospinternational.sm.smpa.api.client.seguridad;

import java.util.List;
import java.util.concurrent.Future;

import org.springframework.util.MultiValueMap;

import com.ospinternational.sm.api.client.SmBaseApiClient;
import com.ospinternational.sm.api.exception.SmApiException;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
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
/**
 * Cliente para ejecutar acciones en el microservicio Seguridad
 * @author OSP International
 *
 */
public interface SeguridadClient extends SmBaseApiClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			
	/* **********************************************************************
	 * Metodos CRUD Dominio
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Dominio
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpasegDominioApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpasegDominioApi findDominio(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Dominio. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countDominio(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Dominio. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpasegDominioApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpasegDominioApi> findEntriesDominio(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Dominio
	 * @param parameter Parametro API de entrada con la clase POJO Dominio
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveDominio(DataParameter<SmpasegDominioApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Dominio
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteDominio(LongParameter parameter) throws SmApiException, SmException;	
	

	/**
	 * Crea Registro Dominio. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro Dominio 
	 * @return Id del registro creado
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createDominio(SmpasegDominioCreateParameter parameter) throws SmApiException, SmException;
	/**
	 * Busca  todos los registros de la entidad DominioApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmpasegDominioApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegDominioApi> findAllDominio(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Rol
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Rol
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpasegRolApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpasegRolApi findRol(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Rol. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countRol(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Rol. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpasegRolApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpasegRolApi> findEntriesRol(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Rol
	 * @param parameter Parametro API de entrada con la clase POJO Rol
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveRol(DataParameter<SmpasegRolApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Rol
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteRol(LongParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca  todos los registros de la entidad RolApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmpasegRolApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegRolApi> findAllRol(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Organizacion
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Organizacion
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpasegOrganizacionApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpasegOrganizacionApi findOrganizacion(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Organizacion. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countOrganizacion(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Organizacion. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpasegOrganizacionApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpasegOrganizacionApi> findEntriesOrganizacion(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Organizacion
	 * @param parameter Parametro API de entrada con la clase POJO Organizacion
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveOrganizacion(DataParameter<SmpasegOrganizacionApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Organizacion
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteOrganizacion(LongParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca  todos los registros de la entidad OrganizacionApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmpasegOrganizacionApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegOrganizacionApi> findAllOrganizacion(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Usuario
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Usuario
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpasegUsuarioApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpasegUsuarioApi findUsuario(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Usuario. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countUsuario(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Usuario. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpasegUsuarioApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpasegUsuarioApi> findEntriesUsuario(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Usuario
	 * @param parameter Parametro API de entrada con la clase POJO Usuario
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveUsuario(DataParameter<SmpasegUsuarioApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Usuario
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteUsuario(LongParameter parameter) throws SmApiException, SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD Permiso
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Permiso
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpasegPermisoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpasegPermisoApi findPermiso(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Permiso. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countPermiso(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Permiso. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpasegPermisoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpasegPermisoApi> findEntriesPermiso(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Permiso
	 * @param parameter Parametro API de entrada con la clase POJO Permiso
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long savePermiso(DataParameter<SmpasegPermisoApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Permiso
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deletePermiso(LongParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca  todos los registros de la entidad PermisoApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmpasegPermisoApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegPermisoApi> findAllPermiso(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD PermisoRol
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad PermisoRol
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpasegPermisoRolApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpasegPermisoRolApi findPermisoRol(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad PermisoRol. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countPermisoRol(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad PermisoRol. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpasegPermisoRolApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpasegPermisoRolApi> findEntriesPermisoRol(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad PermisoRol
	 * @param parameter Parametro API de entrada con la clase POJO PermisoRol
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long savePermisoRol(DataParameter<SmpasegPermisoRolApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad PermisoRol
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deletePermisoRol(LongParameter parameter) throws SmApiException, SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD AuditoriaUsuarios
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad AuditoriaUsuarios
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpasegAuditoriaUsuariosApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpasegAuditoriaUsuariosApi findAuditoriaUsuarios(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad AuditoriaUsuarios. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countAuditoriaUsuarios(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad AuditoriaUsuarios. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpasegAuditoriaUsuariosApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpasegAuditoriaUsuariosApi> findEntriesAuditoriaUsuarios(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad AuditoriaUsuarios
	 * @param parameter Parametro API de entrada con la clase POJO AuditoriaUsuarios
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveAuditoriaUsuarios(DataParameter<SmpasegAuditoriaUsuariosApi> parameter) throws SmApiException, SmException;		

	/**
	 * Crea Registro AuditoriaUsuarios. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro AuditoriaUsuarios 
	 * @return Id del registro creado
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmApiException, SmException;

	/**
	 * Crea Registro AuditoriaUsuarios. Modo ASINCRONO. 
	 * @param parameter Parametro API de entrada para creacion del Registro AuditoriaUsuarios 
	 * @return Id del registro creado (Futuro por ser asincrono)
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Future<Long> createAsyncAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmApiException, SmException;	

	/**
	 * Autenticarse en el sistema	
	*/
	public SmpasegUsuarioApi autenticacion(AutenticacionParameter parameter) throws SmApiException, SmException;

	/**
	 * Modificar Password	
	*/
	public void cambiarPassword(CambiarPasswordParameter parameter) throws SmApiException, SmException;

	/**
	 * Reset del password. 	
	*/
	public void resetPassword(ResetPasswordParameter parameter) throws SmApiException, SmException;

	/**
	 * Consulta usuario por diferentes paramettros	
	*/
	public SmpasegUsuarioApi getUsuario(GetUsuarioParameter parameter) throws SmApiException, SmException;

	/**
	 * Consulta Los permisos del Rol	
	*/
	public List<PermisoDto> getPermisosRol(GetPermisosRolParameter parameter) throws SmApiException, SmException;

	/**
	 * Validar Token Aplicación	
	*/
	public DatosToken validarToken(ValidarTokenParameter parameter) throws SmApiException, SmException;

	/**
	 * Configurar Dominio	
	*/
	public String configurarDominio(ConfigurarDominioParameter parameter) throws SmApiException, SmException;

	/**
	 * Consulta Organizacion por Codigo	
	*/
	public SmpasegOrganizacionApi getOrganizacionPorCodigo(StringParameter parameter) throws SmApiException, SmException;

	/**
	 * Consulta registro de permiso por rol por diferentes parametros	
	*/
	public SmpasegPermisoRolApi getPermisoRol(GetRolPermisoParameter parameter) throws SmApiException, SmException;

}
