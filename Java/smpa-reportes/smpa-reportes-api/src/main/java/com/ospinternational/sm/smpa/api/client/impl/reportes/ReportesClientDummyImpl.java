package com.ospinternational.sm.smpa.api.client.impl.reportes;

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
import com.ospinternational.sm.smpa.api.client.reportes.ReportesClient;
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

public class ReportesClientDummyImpl extends SmBaseApiClientDummyImpl  implements ReportesClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Tema
	 * ******************************************************************* */

	private List<SmpadataTemaApi> temaApiList = new ArrayList<SmpadataTemaApi>();

	@Override
	public SmpadataTemaApi findTema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findTema:"+parameter);
		
		return temaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpadataTemaApi> findEntriesTema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesTema:"+parameter);
		
		List<SmpadataTemaApi> list = temaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTema: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countTema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countTema:"+parameter);
		List<SmpadataTemaApi> list = temaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTema: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveTema(DataParameter<SmpadataTemaApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveTema:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (temaApiList.size()+1));
			temaApiList.add(parameter.getData());
		}else{
			temaApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteTema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteTema:"+parameter);
		
		temaApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createTema(SmpadataTemaCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createTema:"+parameter);
		return null;
	}
	
	
	/* **********************************************************************
	 * Metodos SuscripcionTema
	 * ******************************************************************* */

	private List<SmpadataSuscripcionTemaApi> suscripcionTemaApiList = new ArrayList<SmpadataSuscripcionTemaApi>();

	@Override
	public SmpadataSuscripcionTemaApi findSuscripcionTema(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findSuscripcionTema:"+parameter);
		
		return suscripcionTemaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesSuscripcionTema:"+parameter);
		
		List<SmpadataSuscripcionTemaApi> list = suscripcionTemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSuscripcionTema: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countSuscripcionTema(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countSuscripcionTema:"+parameter);
		List<SmpadataSuscripcionTemaApi> list = suscripcionTemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSuscripcionTema: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Mensaje
	 * ******************************************************************* */

	private List<SmpadataMensajeApi> mensajeApiList = new ArrayList<SmpadataMensajeApi>();

	@Override
	public SmpadataMensajeApi findMensaje(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findMensaje:"+parameter);
		
		return mensajeApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpadataMensajeApi> findEntriesMensaje(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesMensaje:"+parameter);
		
		List<SmpadataMensajeApi> list = mensajeApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesMensaje: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countMensaje(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countMensaje:"+parameter);
		List<SmpadataMensajeApi> list = mensajeApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countMensaje: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveMensaje(DataParameter<SmpadataMensajeApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveMensaje:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (mensajeApiList.size()+1));
			mensajeApiList.add(parameter.getData());
		}else{
			mensajeApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteMensaje(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteMensaje:"+parameter);
		
		mensajeApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createMensaje(SmpadataMensajeCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createMensaje:"+parameter);
		return null;
	}
	
	
	/* **********************************************************************
	 * Metodos Notificacion
	 * ******************************************************************* */

	private List<SmpadataNotificacionApi> notificacionApiList = new ArrayList<SmpadataNotificacionApi>();

	@Override
	public SmpadataNotificacionApi findNotificacion(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findNotificacion:"+parameter);
		
		return notificacionApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpadataNotificacionApi> findEntriesNotificacion(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesNotificacion:"+parameter);
		
		List<SmpadataNotificacionApi> list = notificacionApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesNotificacion: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countNotificacion(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countNotificacion:"+parameter);
		List<SmpadataNotificacionApi> list = notificacionApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countNotificacion: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void deleteNotificacion(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteNotificacion:"+parameter);
		
		notificacionApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public SuscripcionesData consultaSuscripcionesNotificaciones(StringParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("consultaSuscripcionesNotificaciones:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_consultaSuscripcionesNotificaciones: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void actualizarSuscripciones(ActualizarSuscripcionesParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("actualizarSuscripciones:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_actualizarSuscripciones: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpadataNotificacionApi> consultarNotificaciones(SmBaseParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("consultarNotificaciones:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_consultarNotificaciones: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void cambiarEstadoNotificaciones(CambiarEstadoNotificacionesParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("cambiarEstadoNotificaciones:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_cambiarEstadoNotificaciones: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
