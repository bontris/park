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



import com.ospinternational.sm.smpa.api.data.reportes.SmpadataTemaApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataTemaResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataTemaListResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataSuscripcionTemaApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataSuscripcionTemaResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataSuscripcionTemaListResponse;
import com.ospinternational.sm.smpa.api.data.reportes.SmpadataMensajeApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataMensajeResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataMensajeListResponse;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataMensajeCreateParameter;

import com.ospinternational.sm.smpa.api.data.reportes.SmpadataNotificacionApi;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionResponse;
import com.ospinternational.sm.smpa.api.response.reportes.SmpadataNotificacionListResponse;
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
 * Clase que implementa la logica para realizar la funcionalidad del CORE
 * @author OSP International
 *
 */
public interface ReportesCoreBusiness {



//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Tema
	 * ******************************************************************* */
	
	public DataResponse<SmpadataTemaApi> findTema(LongParameter parameter) throws SmException ;	
	
	public CountResponse countTema(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpadataTemaApi> findEntriesTema(ListPageParameter parameter) throws SmException ;

	public IdResponse saveTema(DataParameter<SmpadataTemaApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteTema(LongParameter parameter) throws SmException;

	public IdResponse createTema(SmpadataTemaCreateParameter parameter) throws SmException;
	

	/* **********************************************************************
	 * Metodos SuscripcionTema
	 * ******************************************************************* */
	
	public DataResponse<SmpadataSuscripcionTemaApi> findSuscripcionTema(LongParameter parameter) throws SmException ;	
	
	public CountResponse countSuscripcionTema(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(ListPageParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos Mensaje
	 * ******************************************************************* */
	
	public DataResponse<SmpadataMensajeApi> findMensaje(LongParameter parameter) throws SmException ;	
	
	public CountResponse countMensaje(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpadataMensajeApi> findEntriesMensaje(ListPageParameter parameter) throws SmException ;

	public IdResponse saveMensaje(DataParameter<SmpadataMensajeApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteMensaje(LongParameter parameter) throws SmException;

	public IdResponse createMensaje(SmpadataMensajeCreateParameter parameter) throws SmException;
	

	/* **********************************************************************
	 * Metodos Notificacion
	 * ******************************************************************* */
	
	public DataResponse<SmpadataNotificacionApi> findNotificacion(LongParameter parameter) throws SmException ;	
	
	public CountResponse countNotificacion(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpadataNotificacionApi> findEntriesNotificacion(ListPageParameter parameter) throws SmException ;

	public SmBaseResponse deleteNotificacion(LongParameter parameter) throws SmException;

	/**
	 * Consulta Suscripciones Notificaciones	
	*/
	public SuscripcionesDataResponse consultaSuscripcionesNotificaciones(StringParameter parameter) throws SmException;
	

	/**
	 * Cambia configuracion d elas suscripciones	
	*/
	public SmBaseResponse actualizarSuscripciones(ActualizarSuscripcionesParameter parameter) throws SmException;
	

	/**
	 * Consulta notificaciones Nuevas para mensajes PUSH	
	*/
	public SmpadataNotificacionListResponse consultarNotificaciones(SmBaseParameter parameter) throws SmException;
	

	/**
	 * Cambiar el estado de notificaciones	
	*/
	public SmBaseResponse cambiarEstadoNotificaciones(CambiarEstadoNotificacionesParameter parameter) throws SmException;
	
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
