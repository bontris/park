package com.ospinternational.sm.smpa.api.client.reportes;

import java.util.List;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.GenerarReporteParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.EnviarNotificacionEmailParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.CambiarEstadoNotificacionesParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.ActualizarSuscripcionesParameter;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataReportesApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionesData;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.GenerarReporteData;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.client.SmBaseApiClient;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Cliente para ejecutar acciones en el microservicio Reportes
 * @author OSP International
 *
 */
public interface ReportesClient extends SmBaseApiClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			
	/* **********************************************************************
	 * Metodos CRUD Tema
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Tema
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpadataTemaApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpadataTemaApi findTema(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Tema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countTema(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Tema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpadataTemaApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpadataTemaApi> findEntriesTema(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Tema
	 * @param parameter Parametro API de entrada con la clase POJO Tema
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveTema(DataParameter<SmpadataTemaApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Tema
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteTema(LongParameter parameter) throws SmException;	
	

	/**
	 * Crea Registro Tema. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro Tema 
	 * @return Id del registro creado
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createTema(SmpadataTemaCreateParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD SuscripcionTema
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad SuscripcionTema
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpadataSuscripcionTemaApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpadataSuscripcionTemaApi findSuscripcionTema(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad SuscripcionTema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countSuscripcionTema(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad SuscripcionTema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpadataSuscripcionTemaApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(ListPageParameter parameter) throws SmException;
	
	
			
	/* **********************************************************************
	 * Metodos CRUD Mensaje
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Mensaje
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpadataMensajeApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpadataMensajeApi findMensaje(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Mensaje. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countMensaje(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Mensaje. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpadataMensajeApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpadataMensajeApi> findEntriesMensaje(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Mensaje
	 * @param parameter Parametro API de entrada con la clase POJO Mensaje
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveMensaje(DataParameter<SmpadataMensajeApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Mensaje
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteMensaje(LongParameter parameter) throws SmException;	
	

	/**
	 * Crea Registro Mensaje. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro Mensaje 
	 * @return Id del registro creado
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createMensaje(SmpadataMensajeCreateParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Notificacion
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Notificacion
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpadataNotificacionApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpadataNotificacionApi findNotificacion(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Notificacion. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countNotificacion(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Notificacion. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpadataNotificacionApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpadataNotificacionApi> findEntriesNotificacion(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Elimina (a traves del API) un registro de la Entidad Notificacion
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteNotificacion(LongParameter parameter) throws SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD Reportes
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Reportes
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpadataReportesApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpadataReportesApi findReportes(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Reportes. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countReportes(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Reportes. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpadataReportesApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpadataReportesApi> findEntriesReportes(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Elimina (a traves del API) un registro de la Entidad Reportes
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteReportes(LongParameter parameter) throws SmException;	
	

	/**
	 * Consulta Suscripciones Notificaciones	
	*/
	public SuscripcionesData consultaSuscripcionesNotificaciones(StringParameter parameter) throws SmException;

	/**
	 * Cambia configuracion d elas suscripciones	
	*/
	public void actualizarSuscripciones(ActualizarSuscripcionesParameter parameter) throws SmException;

	/**
	 * Consulta notificaciones Nuevas para mensajes PUSH	
	*/
	public List<SmpadataNotificacionApi> consultarNotificaciones(SmBaseParameter parameter) throws SmException;

	/**
	 * Cambiar el estado de notificaciones	
	*/
	public void cambiarEstadoNotificaciones(CambiarEstadoNotificacionesParameter parameter) throws SmException;

	/**
	 * Generar Reporte	
	*/
	public GenerarReporteData generarReporte(GenerarReporteParameter parameter) throws SmException;

	/**
	 * Enviar notificacion email	
	*/
	public void enviarNotificacionEmail(EnviarNotificacionEmailParameter parameter) throws SmException;

}
