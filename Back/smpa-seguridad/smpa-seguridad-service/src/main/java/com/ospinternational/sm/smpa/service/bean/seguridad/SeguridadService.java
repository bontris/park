package com.ospinternational.sm.smpa.service.bean.seguridad;

import java.util.List;
import java.time.LocalDateTime;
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
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Servicio Transaccional para manejar Entidad Seguridad
 * @author OSP International
 *
 */
public interface SeguridadService {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
	/* **********************************************************************
	 * Metodos Dominio
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Dominio buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpasegDominio getDominioById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param dominio {@link SmpasegDominio}
	 * @throws SmException {@link SmException}
	 */
	public void validateDominio(SmpasegDominio dominio) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param dominio {@link SmpasegDominio}
	 * @throws SmException {@link SmException}
	 */
	public void saveDominio(SmpasegDominio dominio) throws SmException;
	
	/**
	 * Puede borrar registro Dominio
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteDominio(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpasegDominio#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteDominio(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Dominio
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countDominio(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegDominio> findEntriesDominio(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Rol
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Rol buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpasegRol getRolById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param rol {@link SmpasegRol}
	 * @throws SmException {@link SmException}
	 */
	public void validateRol(SmpasegRol rol) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param rol {@link SmpasegRol}
	 * @throws SmException {@link SmException}
	 */
	public void saveRol(SmpasegRol rol) throws SmException;
	
	/**
	 * Puede borrar registro Rol
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteRol(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpasegRol#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteRol(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Rol
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countRol(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegRol> findEntriesRol(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Organizacion
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Organizacion buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpasegOrganizacion getOrganizacionById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param organizacion {@link SmpasegOrganizacion}
	 * @throws SmException {@link SmException}
	 */
	public void validateOrganizacion(SmpasegOrganizacion organizacion) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param organizacion {@link SmpasegOrganizacion}
	 * @throws SmException {@link SmException}
	 */
	public void saveOrganizacion(SmpasegOrganizacion organizacion) throws SmException;
	
	/**
	 * Puede borrar registro Organizacion
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteOrganizacion(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpasegOrganizacion#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteOrganizacion(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Organizacion
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countOrganizacion(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegOrganizacion> findEntriesOrganizacion(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Usuario
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Usuario buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpasegUsuario getUsuarioById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param usuario {@link SmpasegUsuario}
	 * @throws SmException {@link SmException}
	 */
	public void validateUsuario(SmpasegUsuario usuario) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param usuario {@link SmpasegUsuario}
	 * @throws SmException {@link SmException}
	 */
	public void saveUsuario(SmpasegUsuario usuario) throws SmException;
	
	/**
	 * Puede borrar registro Usuario
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteUsuario(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpasegUsuario#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteUsuario(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Usuario
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countUsuario(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegUsuario> findEntriesUsuario(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Permiso
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Permiso buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpasegPermiso getPermisoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param permiso {@link SmpasegPermiso}
	 * @throws SmException {@link SmException}
	 */
	public void validatePermiso(SmpasegPermiso permiso) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param permiso {@link SmpasegPermiso}
	 * @throws SmException {@link SmException}
	 */
	public void savePermiso(SmpasegPermiso permiso) throws SmException;
	
	/**
	 * Puede borrar registro Permiso
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeletePermiso(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpasegPermiso#id}
	 * @throws SmException {@link SmException}
	 */
	public void deletePermiso(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Permiso
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countPermiso(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegPermiso> findEntriesPermiso(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos PermisoRol
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad PermisoRol buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpasegPermisoRol getPermisoRolById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param permisoRol {@link SmpasegPermisoRol}
	 * @throws SmException {@link SmException}
	 */
	public void validatePermisoRol(SmpasegPermisoRol permisoRol) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param permisoRol {@link SmpasegPermisoRol}
	 * @throws SmException {@link SmException}
	 */
	public void savePermisoRol(SmpasegPermisoRol permisoRol) throws SmException;
	
	/**
	 * Puede borrar registro PermisoRol
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeletePermisoRol(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpasegPermisoRol#id}
	 * @throws SmException {@link SmException}
	 */
	public void deletePermisoRol(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar PermisoRol
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countPermisoRol(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegPermisoRol> findEntriesPermisoRol(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos AuditoriaUsuarios
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad AuditoriaUsuarios buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpasegAuditoriaUsuarios getAuditoriaUsuariosById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param auditoriaUsuarios {@link SmpasegAuditoriaUsuarios}
	 * @throws SmException {@link SmException}
	 */
	public void validateAuditoriaUsuarios(SmpasegAuditoriaUsuarios auditoriaUsuarios) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param auditoriaUsuarios {@link SmpasegAuditoriaUsuarios}
	 * @throws SmException {@link SmException}
	 */
	public void saveAuditoriaUsuarios(SmpasegAuditoriaUsuarios auditoriaUsuarios) throws SmException;
	
	/**
	 * Puede borrar registro AuditoriaUsuarios
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteAuditoriaUsuarios(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpasegAuditoriaUsuarios#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteAuditoriaUsuarios(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar AuditoriaUsuarios
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countAuditoriaUsuarios(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegAuditoriaUsuarios> findEntriesAuditoriaUsuarios(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos CategoriaTaller
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad CategoriaTaller buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpasegCategoriaTaller getCategoriaTallerById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param categoriaTaller {@link SmpasegCategoriaTaller}
	 * @throws SmException {@link SmException}
	 */
	public void validateCategoriaTaller(SmpasegCategoriaTaller categoriaTaller) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param categoriaTaller {@link SmpasegCategoriaTaller}
	 * @throws SmException {@link SmException}
	 */
	public void saveCategoriaTaller(SmpasegCategoriaTaller categoriaTaller) throws SmException;
	
	/**
	 * Puede borrar registro CategoriaTaller
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteCategoriaTaller(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpasegCategoriaTaller#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteCategoriaTaller(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar CategoriaTaller
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countCategoriaTaller(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpasegCategoriaTaller> findEntriesCategoriaTaller(List<FilterItem> filterList, SmPagination pagination) throws SmException;
	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpasegDominio
	 * @param nombre {@link SmpasegDominio#nombre}
	 * @param codigo {@link SmpasegDominio#codigo}
	 * @return {@link SmpasegDominio#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createDominio(
			String nombre
			,String codigo
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpasegRol
	 * @param codigo {@link SmpasegRol#codigo}
	 * @param nombre {@link SmpasegRol#nombre}
	 * @param categoria {@link SmpasegRol#categoria}
	 * @param nivel {@link SmpasegRol#nivel}
	 * @return {@link SmpasegRol#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createRol(
			String codigo
			,String nombre
			,SmpasegCategoriaRol categoria
			,Integer nivel
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpasegOrganizacion
	 * @param codigo {@link SmpasegOrganizacion#codigo}
	 * @param nombre {@link SmpasegOrganizacion#nombre}
	 * @param categoria {@link SmpasegOrganizacion#categoria}
	 * @return {@link SmpasegOrganizacion#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createOrganizacion(
			String codigo
			,String nombre
			,SmpasegCategoriaRol categoria
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpasegUsuario
	 * @param email {@link SmpasegUsuario#email}
	 * @param rolCode {@link SmpasegUsuario#rol}
	 * @param organizacionCode {@link SmpasegUsuario#organizacion}
	 * @param nombre {@link SmpasegUsuario#nombre}
	 * @param apellidos {@link SmpasegUsuario#apellidos}
	 * @param celular {@link SmpasegUsuario#celular}
	 * @param expiraPassword {@link SmpasegUsuario#expiraPassword}
	 * @return {@link SmpasegUsuario#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createUsuario(
			String email
			,String rolCode
			,String organizacionCode
			,String nombre
			,String apellidos
			,String celular
			,LocalDateTime expiraPassword
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpasegPermiso
	 * @param codigo {@link SmpasegPermiso#codigo}
	 * @param descripcion {@link SmpasegPermiso#descripcion}
	 * @return {@link SmpasegPermiso#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createPermiso(
			String codigo
			,String descripcion
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpasegPermisoRol
	 * @param rolCode {@link SmpasegPermisoRol#rol}
	 * @param permisoCode {@link SmpasegPermisoRol#permiso}
	 * @return {@link SmpasegPermisoRol#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createPermisoRol(
			String rolCode
			,String permisoCode
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpasegAuditoriaUsuarios
	 * @param accion {@link SmpasegAuditoriaUsuarios#accion}
	 * @param usuarioCode {@link SmpasegAuditoriaUsuarios#usuario}
	 * @param detalle {@link SmpasegAuditoriaUsuarios#detalle}
	 * @return {@link SmpasegAuditoriaUsuarios#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createAuditoriaUsuarios(
			SmpasegAccion accion
			,String usuarioCode
			,String detalle
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpasegCategoriaTaller
	 * @param codigo {@link SmpasegCategoriaTaller#codigo}
	 * @param descripcion {@link SmpasegCategoriaTaller#descripcion}
	 * @return {@link SmpasegCategoriaTaller#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createCategoriaTaller(
			String codigo
			,String descripcion
	) throws SmException;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
