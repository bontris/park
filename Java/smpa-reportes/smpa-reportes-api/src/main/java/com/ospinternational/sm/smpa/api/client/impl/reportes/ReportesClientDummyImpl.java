package com.ospinternational.sm.smpa.api.client.impl.reportes;

import java.util.List;
import java.util.ArrayList;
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
import com.ospinternational.sm.smpa.api.client.reportes.ReportesClient;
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

public class ReportesClientDummyImpl extends SmBaseApiClientDummyImpl  implements ReportesClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Tema
	 * ******************************************************************* */

	private List<SmpadataTemaApi> temaApiList = new ArrayList<SmpadataTemaApi>();

	@Override
	public SmpadataTemaApi findTema(LongParameter parameter) throws SmException {
		logger.info(String.format("findTema: %s", parameter));
		
		return temaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpadataTemaApi> findEntriesTema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesTema: %s", parameter));
		
		List<SmpadataTemaApi> list = temaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesTema: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countTema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countTema: %s", parameter));
		List<SmpadataTemaApi> list = temaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countTema: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveTema(DataParameter<SmpadataTemaApi> parameter) throws SmException {
		logger.info(String.format("saveTema: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (temaApiList.size()+1));
			temaApiList.add(parameter.getData());
		}else{
			temaApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteTema(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteTema: %s", parameter));
		
		temaApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createTema(SmpadataTemaCreateParameter parameter) throws SmException {
		logger.info(String.format("createTema: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Tema: ***

		return null;
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos SuscripcionTema
	 * ******************************************************************* */

	private List<SmpadataSuscripcionTemaApi> suscripcionTemaApiList = new ArrayList<SmpadataSuscripcionTemaApi>();

	@Override
	public SmpadataSuscripcionTemaApi findSuscripcionTema(LongParameter parameter) throws SmException {
		logger.info(String.format("findSuscripcionTema: %s", parameter));
		
		return suscripcionTemaApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpadataSuscripcionTemaApi> findEntriesSuscripcionTema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesSuscripcionTema: %s", parameter));
		
		List<SmpadataSuscripcionTemaApi> list = suscripcionTemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesSuscripcionTema: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countSuscripcionTema(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countSuscripcionTema: %s", parameter));
		List<SmpadataSuscripcionTemaApi> list = suscripcionTemaApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countSuscripcionTema: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Mensaje
	 * ******************************************************************* */

	private List<SmpadataMensajeApi> mensajeApiList = new ArrayList<SmpadataMensajeApi>();

	@Override
	public SmpadataMensajeApi findMensaje(LongParameter parameter) throws SmException {
		logger.info(String.format("findMensaje: %s", parameter));
		
		return mensajeApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpadataMensajeApi> findEntriesMensaje(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesMensaje: %s", parameter));
		
		List<SmpadataMensajeApi> list = mensajeApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesMensaje: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countMensaje(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countMensaje: %s", parameter));
		List<SmpadataMensajeApi> list = mensajeApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countMensaje: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveMensaje(DataParameter<SmpadataMensajeApi> parameter) throws SmException {
		logger.info(String.format("saveMensaje: %s", parameter));
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (mensajeApiList.size()+1));
			mensajeApiList.add(parameter.getData());
		}else{
			mensajeApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteMensaje(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteMensaje: %s", parameter));
		
		mensajeApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createMensaje(SmpadataMensajeCreateParameter parameter) throws SmException {
		logger.info(String.format("createMensaje: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Mensaje: ***

		return null;
	}
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Notificacion
	 * ******************************************************************* */

	private List<SmpadataNotificacionApi> notificacionApiList = new ArrayList<SmpadataNotificacionApi>();

	@Override
	public SmpadataNotificacionApi findNotificacion(LongParameter parameter) throws SmException {
		logger.info(String.format("findNotificacion: %s", parameter));
		
		return notificacionApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpadataNotificacionApi> findEntriesNotificacion(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesNotificacion: %s", parameter));
		
		List<SmpadataNotificacionApi> list = notificacionApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesNotificacion: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countNotificacion(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countNotificacion: %s", parameter));
		List<SmpadataNotificacionApi> list = notificacionApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countNotificacion: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void deleteNotificacion(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteNotificacion: %s", parameter));
		
		notificacionApiList.remove(parameter.getData().intValue());	
	}
	
	/* **********************************************************************
	 * Metodos Reportes
	 * ******************************************************************* */

	private List<SmpadataReportesApi> reportesApiList = new ArrayList<SmpadataReportesApi>();

	@Override
	public SmpadataReportesApi findReportes(LongParameter parameter) throws SmException {
		logger.info(String.format("findReportes: %s", parameter));
		
		return reportesApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpadataReportesApi> findEntriesReportes(ListPageParameter parameter) throws SmException {
		logger.info(String.format("findEntriesReportes: %s", parameter));
		
		List<SmpadataReportesApi> list = reportesApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesReportes: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countReportes(ListPageParameter parameter) throws SmException {
		logger.info(String.format("countReportes: %s", parameter));
		List<SmpadataReportesApi> list = reportesApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countReportes: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void deleteReportes(LongParameter parameter) throws SmException {
		logger.info(String.format("deleteReportes: %s", parameter));
		
		reportesApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public SuscripcionesData consultaSuscripcionesNotificaciones(StringParameter parameter) throws SmException {
		logger.info(String.format("consultaSuscripcionesNotificaciones: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_consultaSuscripcionesNotificaciones: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void actualizarSuscripciones(ActualizarSuscripcionesParameter parameter) throws SmException {
		logger.info(String.format("actualizarSuscripciones: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_actualizarSuscripciones: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public List<SmpadataNotificacionApi> consultarNotificaciones(SmBaseParameter parameter) throws SmException {
		logger.info(String.format("consultarNotificaciones: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_consultarNotificaciones: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void cambiarEstadoNotificaciones(CambiarEstadoNotificacionesParameter parameter) throws SmException {
		logger.info(String.format("cambiarEstadoNotificaciones: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_cambiarEstadoNotificaciones: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public GenerarReporteData generarReporte(GenerarReporteParameter parameter) throws SmException {
		logger.info(String.format("generarReporte: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_generarReporte: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public void enviarNotificacionEmail(EnviarNotificacionEmailParameter parameter) throws SmException {
		logger.info(String.format("enviarNotificacionEmail: %s", parameter));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_enviarNotificacionEmail: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
