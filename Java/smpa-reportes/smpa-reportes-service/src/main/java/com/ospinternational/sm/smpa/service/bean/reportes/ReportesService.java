package com.ospinternational.sm.smpa.service.bean.reportes;

import java.util.List;
import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataReportes;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;
import com.ospinternational.sm.smpa.service.domain.enums.reportes.SmpadataTipoNotificacion;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Servicio Transaccional para manejar Entidad Reportes
 * @author OSP International
 *
 */
public interface ReportesService {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
	/* **********************************************************************
	 * Metodos Tema
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Tema buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpadataTema getTemaById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param tema {@link SmpadataTema}
	 * @throws SmException {@link SmException}
	 */
	public void validateTema(SmpadataTema tema) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param tema {@link SmpadataTema}
	 * @throws SmException {@link SmException}
	 */
	public void saveTema(SmpadataTema tema) throws SmException;
	
	/**
	 * Puede borrar registro Tema
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteTema(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpadataTema#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteTema(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Tema
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countTema(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpadataTema> findEntriesTema(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos SuscripcionTema
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad SuscripcionTema buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpadataSuscripcionTema getSuscripcionTemaById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param suscripcionTema {@link SmpadataSuscripcionTema}
	 * @throws SmException {@link SmException}
	 */
	public void validateSuscripcionTema(SmpadataSuscripcionTema suscripcionTema) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param suscripcionTema {@link SmpadataSuscripcionTema}
	 * @throws SmException {@link SmException}
	 */
	public void saveSuscripcionTema(SmpadataSuscripcionTema suscripcionTema) throws SmException;
	
	/**
	 * Puede borrar registro SuscripcionTema
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteSuscripcionTema(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpadataSuscripcionTema#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteSuscripcionTema(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar SuscripcionTema
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countSuscripcionTema(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpadataSuscripcionTema> findEntriesSuscripcionTema(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Mensaje
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Mensaje buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpadataMensaje getMensajeById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param mensaje {@link SmpadataMensaje}
	 * @throws SmException {@link SmException}
	 */
	public void validateMensaje(SmpadataMensaje mensaje) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param mensaje {@link SmpadataMensaje}
	 * @throws SmException {@link SmException}
	 */
	public void saveMensaje(SmpadataMensaje mensaje) throws SmException;
	
	/**
	 * Puede borrar registro Mensaje
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteMensaje(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpadataMensaje#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteMensaje(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Mensaje
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countMensaje(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpadataMensaje> findEntriesMensaje(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Notificacion
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Notificacion buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpadataNotificacion getNotificacionById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param notificacion {@link SmpadataNotificacion}
	 * @throws SmException {@link SmException}
	 */
	public void validateNotificacion(SmpadataNotificacion notificacion) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param notificacion {@link SmpadataNotificacion}
	 * @throws SmException {@link SmException}
	 */
	public void saveNotificacion(SmpadataNotificacion notificacion) throws SmException;
	
	/**
	 * Puede borrar registro Notificacion
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteNotificacion(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpadataNotificacion#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteNotificacion(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Notificacion
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countNotificacion(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpadataNotificacion> findEntriesNotificacion(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Reportes
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Reportes buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpadataReportes getReportesById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param reportes {@link SmpadataReportes}
	 * @throws SmException {@link SmException}
	 */
	public void validateReportes(SmpadataReportes reportes) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param reportes {@link SmpadataReportes}
	 * @throws SmException {@link SmException}
	 */
	public void saveReportes(SmpadataReportes reportes) throws SmException;
	
	/**
	 * Puede borrar registro Reportes
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteReportes(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpadataReportes#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteReportes(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Reportes
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countReportes(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpadataReportes> findEntriesReportes(List<FilterItem> filterList, SmPagination pagination) throws SmException;
	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpadataTema
	 * @param codigo {@link SmpadataTema#codigo}
	 * @param nombre {@link SmpadataTema#nombre}
	 * @param habilitado {@link SmpadataTema#habilitado}
	 * @param habilitadoPerfilAdministrador {@link SmpadataTema#habilitadoPerfilAdministrador}
	 * @param habilitadoPerfilSupervisor {@link SmpadataTema#habilitadoPerfilSupervisor}
	 * @param habilitadoPerfilEntidad {@link SmpadataTema#habilitadoPerfilEntidad}
	 * @param habilitadoPerfilTaller {@link SmpadataTema#habilitadoPerfilTaller}
	 * @return {@link SmpadataTema#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createTema(
			String codigo
			,String nombre
			,Boolean habilitado
			,Boolean habilitadoPerfilAdministrador
			,Boolean habilitadoPerfilSupervisor
			,Boolean habilitadoPerfilEntidad
			,Boolean habilitadoPerfilTaller
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpadataSuscripcionTema
	 * @param temaId {@link SmpadataSuscripcionTema#tema}
	 * @param usuarioId {@link SmpadataSuscripcionTema#usuarioId}
	 * @return {@link SmpadataSuscripcionTema#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createSuscripcionTema(
			Long temaId
			,Long usuarioId
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpadataMensaje
	 * @param temaCode {@link SmpadataMensaje#tema}
	 * @param asunto {@link SmpadataMensaje#asunto}
	 * @param contenido {@link SmpadataMensaje#contenido}
	 * @param fechaEnvio {@link SmpadataMensaje#fechaEnvio}
	 * @param usuarioCreacion {@link SmpadataMensaje#usuarioCreacion}
	 * @return {@link SmpadataMensaje#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createMensaje(
			String temaCode
			,String asunto
			,String contenido
			,LocalDateTime fechaEnvio
			,String usuarioCreacion
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpadataNotificacion
	 * @param mensajeId {@link SmpadataNotificacion#mensaje}
	 * @param tipoNotificacion {@link SmpadataNotificacion#tipoNotificacion}
	 * @param usuarioId {@link SmpadataNotificacion#usuarioId}
	 * @param correo {@link SmpadataNotificacion#correo}
	 * @return {@link SmpadataNotificacion#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createNotificacion(
			Long mensajeId
			,SmpadataTipoNotificacion tipoNotificacion
			,Long usuarioId
			,String correo
	) throws SmException;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
