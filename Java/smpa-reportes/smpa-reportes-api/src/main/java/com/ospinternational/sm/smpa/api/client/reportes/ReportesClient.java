package com.ospinternational.sm.smpa.api.client.reportes;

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
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionesData;
import com.ospinternational.sm.smpa.api.response.reportes.SuscripcionesDataResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.ActualizarSuscripcionesParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.CambiarEstadoNotificacionesParameter;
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
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpadataTemaApi findTema(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Tema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countTema(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Tema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpadataTemaApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpadataTemaApi> findEntriesTema(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Tema
	 * @param parameter Parametro API de entrada con la clase POJO Tema
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveTema(DataParameter<SmpadataTemaApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Tema
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteTema(LongParameter parameter) throws SmApiException, SmException;	
	

	/**
	 * Crea Registro Tema. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro Tema 
	 * @return Id del registro creado
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createTema(SmpadataTemaCreateParameter parameter) throws SmApiException, SmException;
			
	/* **********************************************************************
	 * Metodos CRUD SuscripcionTema
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad SuscripcionTema
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpadataSuscripcionTemaApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpadataSuscripcionTemaApi findSuscripcionTema(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad SuscripcionTema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countSuscripcionTema(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad SuscripcionTema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpadataSuscripcionTemaApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(ListPageParameter parameter) throws SmApiException, SmException;
	
	
			
	/* **********************************************************************
	 * Metodos CRUD Mensaje
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Mensaje
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpadataMensajeApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpadataMensajeApi findMensaje(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Mensaje. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countMensaje(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Mensaje. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpadataMensajeApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpadataMensajeApi> findEntriesMensaje(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Mensaje
	 * @param parameter Parametro API de entrada con la clase POJO Mensaje
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveMensaje(DataParameter<SmpadataMensajeApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Mensaje
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteMensaje(LongParameter parameter) throws SmApiException, SmException;	
	

	/**
	 * Crea Registro Mensaje. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro Mensaje 
	 * @return Id del registro creado
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createMensaje(SmpadataMensajeCreateParameter parameter) throws SmApiException, SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Notificacion
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Notificacion
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpadataNotificacionApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpadataNotificacionApi findNotificacion(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Notificacion. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countNotificacion(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Notificacion. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpadataNotificacionApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpadataNotificacionApi> findEntriesNotificacion(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Elimina (a traves del API) un registro de la Entidad Notificacion
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteNotificacion(LongParameter parameter) throws SmApiException, SmException;	
	

	/**
	 * Consulta Suscripciones Notificaciones	
	*/
	public SuscripcionesData consultaSuscripcionesNotificaciones(StringParameter parameter) throws SmApiException, SmException;

	/**
	 * Cambia configuracion d elas suscripciones	
	*/
	public void actualizarSuscripciones(ActualizarSuscripcionesParameter parameter) throws SmApiException, SmException;

	/**
	 * Consulta notificaciones Nuevas para mensajes PUSH	
	*/
	public List<SmpadataNotificacionApi> consultarNotificaciones(SmBaseParameter parameter) throws SmApiException, SmException;

	/**
	 * Cambiar el estado de notificaciones	
	*/
	public void cambiarEstadoNotificaciones(CambiarEstadoNotificacionesParameter parameter) throws SmApiException, SmException;

}
