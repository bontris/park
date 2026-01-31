package com.ospinternational.sm.smpa.service.bean.impl.reportes;

import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.service.common.SmBaseService;
import com.ospinternational.sm.service.util.common.SmServiceApiUtil;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.json.common.JsonUtil;
import com.ospinternational.sm.util.string.SmStringUtils;

import com.ospinternational.sm.smpa.service.bean.reportes.ReportesService;
import com.ospinternational.sm.smpa.service.bean.dao.reportes.SmpadataReportesDao;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataTemaRepository;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataSuscripcionTemaRepository;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataMensajeRepository;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataNotificacionRepository;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** Service que contiene metodos para entidades del modulo Reportes.
 * {@link ReportesService}
 * @author OSP International
 */
@Service("reportesService")
@Transactional("customTransactionManager")
public class ReportesServiceImpl extends SmBaseService implements ReportesService {
	@Autowired
	private SmpadataReportesDao reportesDao;
	@Autowired
	private SmpadataTemaRepository temaRepository;	
	@Autowired
	private SmpadataSuscripcionTemaRepository suscripcionTemaRepository;	
	@Autowired
	private SmpadataMensajeRepository mensajeRepository;	
	@Autowired
	private SmpadataNotificacionRepository notificacionRepository;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/* **********************************************************************
	 * Metodos Tema
	 * ******************************************************************* */
	
	@Override
	public SmpadataTema getTemaById(Long id) throws SmException{
		if(isDebug) logger.debug("getTemaById:"+id);
		
		SmpadataTema tema = temaRepository.findOne(id);
		if(tema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_reportes_service.exception.tema_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return tema;
	}

	@Override
	public void saveTema(SmpadataTema tema) throws SmException {
		if(isInfo) logger.info("saveTema:"+tema);
		
		validateTema(tema);	
		temaRepository.save(tema);		
	}

	@Override
	public void loadTemaData(SmpadataTema[] temaArray) throws SmException {
		if(isInfo) logger.info("loadTemaData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Tema
	 * ******************************************************************* */

	@Override
	public int countTema(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countTema:"+filterList);
		
		return reportesDao.countTema(filterList);
	}	
	
	
	@Override
	public List<SmpadataTema> findEntriesTema(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesTema:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return reportesDao.findEntriesTema(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos SuscripcionTema
	 * ******************************************************************* */
	
	@Override
	public SmpadataSuscripcionTema getSuscripcionTemaById(Long id) throws SmException{
		if(isDebug) logger.debug("getSuscripcionTemaById:"+id);
		
		SmpadataSuscripcionTema suscripcionTema = suscripcionTemaRepository.findOne(id);
		if(suscripcionTema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_reportes_service.exception.suscripciontema_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return suscripcionTema;
	}

	@Override
	public void saveSuscripcionTema(SmpadataSuscripcionTema suscripcionTema) throws SmException {
		if(isInfo) logger.info("saveSuscripcionTema:"+suscripcionTema);
		
		validateSuscripcionTema(suscripcionTema);	
		suscripcionTemaRepository.save(suscripcionTema);		
	}

	@Override
	public void loadSuscripcionTemaData(SmpadataSuscripcionTema[] suscripcionTemaArray) throws SmException {
		if(isInfo) logger.info("loadSuscripcionTemaData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar SuscripcionTema
	 * ******************************************************************* */

	@Override
	public int countSuscripcionTema(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countSuscripcionTema:"+filterList);
		
		return reportesDao.countSuscripcionTema(filterList);
	}	
	
	
	@Override
	public List<SmpadataSuscripcionTema> findEntriesSuscripcionTema(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesSuscripcionTema:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return reportesDao.findEntriesSuscripcionTema(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Mensaje
	 * ******************************************************************* */
	
	@Override
	public SmpadataMensaje getMensajeById(Long id) throws SmException{
		if(isDebug) logger.debug("getMensajeById:"+id);
		
		SmpadataMensaje mensaje = mensajeRepository.findOne(id);
		if(mensaje == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_reportes_service.exception.mensaje_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Mensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return mensaje;
	}

	@Override
	public void saveMensaje(SmpadataMensaje mensaje) throws SmException {
		if(isInfo) logger.info("saveMensaje:"+mensaje);
		
		validateMensaje(mensaje);	
		mensajeRepository.save(mensaje);		
	}

	@Override
	public void loadMensajeData(SmpadataMensaje[] mensajeArray) throws SmException {
		if(isInfo) logger.info("loadMensajeData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataMensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Mensaje
	 * ******************************************************************* */

	@Override
	public int countMensaje(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countMensaje:"+filterList);
		
		return reportesDao.countMensaje(filterList);
	}	
	
	
	@Override
	public List<SmpadataMensaje> findEntriesMensaje(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesMensaje:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return reportesDao.findEntriesMensaje(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Notificacion
	 * ******************************************************************* */
	
	@Override
	public SmpadataNotificacion getNotificacionById(Long id) throws SmException{
		if(isDebug) logger.debug("getNotificacionById:"+id);
		
		SmpadataNotificacion notificacion = notificacionRepository.findOne(id);
		if(notificacion == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_reportes_service.exception.notificacion_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return notificacion;
	}

	@Override
	public void saveNotificacion(SmpadataNotificacion notificacion) throws SmException {
		if(isInfo) logger.info("saveNotificacion:"+notificacion);
		
		validateNotificacion(notificacion);	
		notificacionRepository.save(notificacion);		
	}

	@Override
	public void loadNotificacionData(SmpadataNotificacion[] notificacionArray) throws SmException {
		if(isInfo) logger.info("loadNotificacionData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataNotificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Notificacion
	 * ******************************************************************* */

	@Override
	public int countNotificacion(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countNotificacion:"+filterList);
		
		return reportesDao.countNotificacion(filterList);
	}	
	
	
	@Override
	public List<SmpadataNotificacion> findEntriesNotificacion(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesNotificacion:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return reportesDao.findEntriesNotificacion(filterList, pageable);
	}

	/* **********************************************************************
	/* Metodos Validate
	/* ******************************************************************* */

	@Override
	public void validateTema(SmpadataTema tema) throws SmException {
		if (isDebug)
			logger.debug("validateTema:" + tema);

		if (tema == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_reportes_service.exception.tema_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (tema.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_reportes_service.exception.tema_code_null"));
				
		SmpadataTema temaCurrent = temaRepository.findByCodigo(tema.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (temaCurrent != null)
			if (temaCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_reportes_service.exception.tema_code_duplicated")	+ temaCurrent.getCodigo());
			}
			else {
				if (temaCurrent.getCodigo().equals(tema.getCodigo())
				&& !temaCurrent.getId().equals(tema.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_reportes_service.exception.tema_code_duplicated")+ temaCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateTema: ***
		
		if(tema.getCodigo().startsWith("TALLER-") || tema.getCodigo().startsWith("ENTIDAD-")) {
			logger.info("Tema: "+tema.getCodigo()+" Configura todo en falso");
			tema.setHabilitado(true);
			tema.setHabilitadoPerfilAdministrador(false);
			tema.setHabilitadoPerfilSupervisor(false);
			tema.setHabilitadoPerfilEntidad(false);
			tema.setHabilitadoPerfilTaller(false);		
		}
		
		if(tema.getHabilitado()==null) tema.setHabilitado(false);
		if(tema.getHabilitadoPerfilAdministrador()==null) tema.setHabilitadoPerfilAdministrador(false);
		if(tema.getHabilitadoPerfilSupervisor()==null) tema.setHabilitadoPerfilSupervisor(false);
		if(tema.getHabilitadoPerfilEntidad()==null) tema.setHabilitadoPerfilEntidad(false);
		if(tema.getHabilitadoPerfilTaller()==null) tema.setHabilitadoPerfilTaller(false);
		if(tema.getHabilitadoEmail()==null) tema.setHabilitadoEmail(false);

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateSuscripcionTema(SmpadataSuscripcionTema suscripcionTema) throws SmException {
		if (isDebug)
			logger.debug("validateSuscripcionTema:" + suscripcionTema);

		if (suscripcionTema == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_reportes_service.exception.suscripciontema_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateMensaje(SmpadataMensaje mensaje) throws SmException {
		if (isDebug)
			logger.debug("validateMensaje:" + mensaje);

		if (mensaje == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_reportes_service.exception.mensaje_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Mensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(mensaje.getCreacion() == null) mensaje.setCreacion(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateMensaje: ***
		if(mensaje.getFechaEnvio() == null) mensaje.setFechaEnvio(DateTimeUtils.now());
		if(mensaje.getProcesado()== null) mensaje.setProcesado(false);
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateNotificacion(SmpadataNotificacion notificacion) throws SmException {
		if (isDebug)
			logger.debug("validateNotificacion:" + notificacion);

		if (notificacion == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_reportes_service.exception.notificacion_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateNotificacion: ***
		
		if(notificacion.getEntregado()==null)notificacion.setEntregado(false);
		if(notificacion.getLeido()==null)notificacion.setLeido(false);
		if(notificacion.getFecha()==null)notificacion.setFecha(DateTimeUtils.now());

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	@Override
	public Long createTema(
			String codigo
			,String nombre
			,Boolean habilitado
			,Boolean habilitadoPerfilAdministrador
			,Boolean habilitadoPerfilSupervisor
			,Boolean habilitadoPerfilEntidad
			,Boolean habilitadoPerfilTaller
			) throws SmException {
		if(isDebug) logger.debug("createTema:");
		
		SmpadataTema tema = new SmpadataTema();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Tema: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmpadataTema entityCheck = temaRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		tema.setCodigo(codigo);
		tema.setNombre(nombre);
		tema.setHabilitado(habilitado);
		tema.setHabilitadoPerfilAdministrador(habilitadoPerfilAdministrador);
		tema.setHabilitadoPerfilSupervisor(habilitadoPerfilSupervisor);
		tema.setHabilitadoPerfilEntidad(habilitadoPerfilEntidad);
		tema.setHabilitadoPerfilTaller(habilitadoPerfilTaller);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveTema(tema);
		return tema.getId();
	}	

	@Override
	public Long createSuscripcionTema(
			Long temaId
			,Long usuarioId
			) throws SmException {
		if(isDebug) logger.debug("createSuscripcionTema:");
		
		SmpadataSuscripcionTema suscripcionTema = new SmpadataSuscripcionTema();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_SuscripcionTema: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		suscripcionTema.setTemaId(temaId);
		suscripcionTema.setUsuarioId(usuarioId);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveSuscripcionTema(suscripcionTema);
		return suscripcionTema.getId();
	}	

	@Override
	public Long createMensaje(
			String temaCode
			,String asunto
			,String contenido
			,LocalDateTime fechaEnvio
			,String usuarioCreacion
			) throws SmException {
		if(isDebug) logger.debug("createMensaje:");
		
		SmpadataMensaje mensaje = new SmpadataMensaje();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Mensaje: ***

//TODO

		SmpadataTema tema = temaRepository.findByCodigo(temaCode);
		if(tema == null){
			throw new SmException(SmExceptionCodes.DATA_ERROR, "temaCode not found:"+temaCode);
		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		mensaje.setTemaId(tema.getId());
		mensaje.setAsunto(asunto);
		mensaje.setContenido(contenido);
		mensaje.setFechaEnvio(fechaEnvio);
		mensaje.setUsuarioCreacion(usuarioCreacion);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Mensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveMensaje(mensaje);
		return mensaje.getId();
	}	

	@Override
	public Long createNotificacion(
			Long mensajeId
			,Long usuarioId
			) throws SmException {
		if(isDebug) logger.debug("createNotificacion:");
		
		SmpadataNotificacion notificacion = new SmpadataNotificacion();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Notificacion: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		notificacion.setMensajeId(mensajeId);
		notificacion.setUsuarioId(usuarioId);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveNotificacion(notificacion);
		return notificacion.getId();
	}	

	/* **********************************************************************
	/* Metodos Delete
	/* ******************************************************************* */

	@Override
	public void deleteTema(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteTema:" + id);

		SmpadataTema tema = temaRepository.findOne(id);
		if (tema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_reportes_service.exception.tema_doesnt_exist"));

		if (!canDeleteTema(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		temaRepository.delete(tema);
	}

	@Override
	public void deleteSuscripcionTema(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteSuscripcionTema:" + id);

		SmpadataSuscripcionTema suscripcionTema = suscripcionTemaRepository.findOne(id);
		if (suscripcionTema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_reportes_service.exception.suscripciontema_doesnt_exist"));

		if (!canDeleteSuscripcionTema(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		suscripcionTemaRepository.delete(suscripcionTema);
	}

	@Override
	public void deleteMensaje(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteMensaje:" + id);

		SmpadataMensaje mensaje = mensajeRepository.findOne(id);
		if (mensaje == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_reportes_service.exception.mensaje_doesnt_exist"));

		if (!canDeleteMensaje(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		mensajeRepository.delete(mensaje);
	}

	@Override
	public void deleteNotificacion(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteNotificacion:" + id);

		SmpadataNotificacion notificacion = notificacionRepository.findOne(id);
		if (notificacion == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_reportes_service.exception.notificacion_doesnt_exist"));

		if (!canDeleteNotificacion(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		notificacionRepository.delete(notificacion);
	}

	/* **********************************************************************
	/* Metodos CanDelete
	/* ******************************************************************* */

	@Override
	public boolean canDeleteTema(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteTema:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_reportes_service.exception.tema_id_null") + id);
		if( suscripcionTemaRepository.existsByTemaId(id) ) return false;
		if( mensajeRepository.existsByTemaId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteSuscripcionTema(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteSuscripcionTema:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_reportes_service.exception.suscripciontema_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteMensaje(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteMensaje:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_reportes_service.exception.mensaje_id_null") + id);
		if( notificacionRepository.existsByMensajeId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Mensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteNotificacion(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteNotificacion:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_reportes_service.exception.notificacion_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
