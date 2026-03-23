package com.ospinternational.sm.smpa.service.bean.impl.reportes;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataTemaRepository;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataSuscripcionTemaRepository;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataReportesRepository;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataNotificacionRepository;
import com.ospinternational.sm.smpa.service.repository.reportes.SmpadataMensajeRepository;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataReportes;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;
import com.ospinternational.sm.smpa.service.domain.enums.reportes.SmpadataTipoNotificacion;
import com.ospinternational.sm.smpa.service.bean.reportes.ReportesService;
import com.ospinternational.sm.smpa.service.bean.dao.reportes.SmpadataReportesDao;
import com.ospinternational.sm.service.util.common.SmServiceApiUtil;
import com.ospinternational.sm.service.common.SmBaseService;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.smpa.service.domain.enums.reportes.SmpadataTipoNotificacion;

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
	@Autowired
	private SmpadataReportesRepository reportesRepository;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/* **********************************************************************
	 * Metodos Tema
	 * ******************************************************************* */
	
	@Override
	public SmpadataTema getTemaById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getTemaById:%s",id));
		
		SmpadataTema tema = temaRepository.findOne(id);
		if(tema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_reportes_service.exception.tema_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return tema;
	}

	@Override
	public void saveTema(SmpadataTema tema) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveTema:%s",tema));
		
		validateTema(tema);	
		temaRepository.save(tema);		
	}

	/* **********************************************************************
	 * Metodos para Listar Tema
	 * ******************************************************************* */

	@Override
	public int countTema(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countTema:%s", filterList));
		
		return reportesDao.countTema(filterList);
	}	
	
	
	@Override
	public List<SmpadataTema> findEntriesTema(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTema:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return reportesDao.findEntriesTema(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos SuscripcionTema
	 * ******************************************************************* */
	
	@Override
	public SmpadataSuscripcionTema getSuscripcionTemaById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getSuscripcionTemaById:%s",id));
		
		SmpadataSuscripcionTema suscripcionTema = suscripcionTemaRepository.findOne(id);
		if(suscripcionTema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_reportes_service.exception.suscripciontema_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return suscripcionTema;
	}

	@Override
	public void saveSuscripcionTema(SmpadataSuscripcionTema suscripcionTema) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveSuscripcionTema:%s",suscripcionTema));
		
		validateSuscripcionTema(suscripcionTema);	
		suscripcionTemaRepository.save(suscripcionTema);		
	}

	/* **********************************************************************
	 * Metodos para Listar SuscripcionTema
	 * ******************************************************************* */

	@Override
	public int countSuscripcionTema(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countSuscripcionTema:%s", filterList));
		
		return reportesDao.countSuscripcionTema(filterList);
	}	
	
	
	@Override
	public List<SmpadataSuscripcionTema> findEntriesSuscripcionTema(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesSuscripcionTema:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return reportesDao.findEntriesSuscripcionTema(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Mensaje
	 * ******************************************************************* */
	
	@Override
	public SmpadataMensaje getMensajeById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getMensajeById:%s",id));
		
		SmpadataMensaje mensaje = mensajeRepository.findOne(id);
		if(mensaje == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_reportes_service.exception.mensaje_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Mensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return mensaje;
	}

	@Override
	public void saveMensaje(SmpadataMensaje mensaje) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveMensaje:%s",mensaje));
		
		validateMensaje(mensaje);	
		mensajeRepository.save(mensaje);		
	}

	/* **********************************************************************
	 * Metodos para Listar Mensaje
	 * ******************************************************************* */

	@Override
	public int countMensaje(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countMensaje:%s", filterList));
		
		return reportesDao.countMensaje(filterList);
	}	
	
	
	@Override
	public List<SmpadataMensaje> findEntriesMensaje(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesMensaje:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return reportesDao.findEntriesMensaje(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Notificacion
	 * ******************************************************************* */
	
	@Override
	public SmpadataNotificacion getNotificacionById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getNotificacionById:%s",id));
		
		SmpadataNotificacion notificacion = notificacionRepository.findOne(id);
		if(notificacion == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_reportes_service.exception.notificacion_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return notificacion;
	}

	@Override
	public void saveNotificacion(SmpadataNotificacion notificacion) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveNotificacion:%s",notificacion));
		
		validateNotificacion(notificacion);	
		notificacionRepository.save(notificacion);		
	}

	/* **********************************************************************
	 * Metodos para Listar Notificacion
	 * ******************************************************************* */

	@Override
	public int countNotificacion(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countNotificacion:%s", filterList));
		
		return reportesDao.countNotificacion(filterList);
	}	
	
	
	@Override
	public List<SmpadataNotificacion> findEntriesNotificacion(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesNotificacion:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return reportesDao.findEntriesNotificacion(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Reportes
	 * ******************************************************************* */
	
	@Override
	public SmpadataReportes getReportesById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getReportesById:%s",id));
		
		SmpadataReportes reportes = reportesRepository.findOne(id);
		if(reportes == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_reportes_service.exception.reportes_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Reportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return reportes;
	}

	@Override
	public void saveReportes(SmpadataReportes reportes) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveReportes:%s",reportes));
		
		validateReportes(reportes);	
		reportesRepository.save(reportes);		
	}

	/* **********************************************************************
	 * Metodos para Listar Reportes
	 * ******************************************************************* */

	@Override
	public int countReportes(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countReportes:%s", filterList));
		
		return reportesDao.countReportes(filterList);
	}	
	
	
	@Override
	public List<SmpadataReportes> findEntriesReportes(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesReportes:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return reportesDao.findEntriesReportes(filterList, pageable);
	}

	/* **********************************************************************
	/* Metodos Validate
	/* ******************************************************************* */

	@Override
	public void validateTema(SmpadataTema tema) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateTema:%s", tema));

		if (tema == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (tema.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmpadataTema temaCurrent = temaRepository.findByCodigo(tema.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (temaCurrent != null)
			if (temaCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ temaCurrent.getCodigo());
			}
			else {
				if ( temaCurrent.getCodigo().equals(tema.getCodigo()) &&
					 !temaCurrent.getId().equals(tema.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ temaCurrent.getCodigo());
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
		if(logger.isDebugEnabled())logger.debug(String.format("validateSuscripcionTema:%s", suscripcionTema));

		if (suscripcionTema == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateSuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateMensaje(SmpadataMensaje mensaje) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateMensaje:%s", mensaje));

		if (mensaje == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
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
		if(logger.isDebugEnabled())logger.debug(String.format("validateNotificacion:%s", notificacion));

		if (notificacion == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateNotificacion: ***
		
		if(notificacion.getEntregado()==null)notificacion.setEntregado(false);
		if(notificacion.getLeido()==null)notificacion.setLeido(false);
		if(notificacion.getFecha()==null)notificacion.setFecha(DateTimeUtils.now());
		if(notificacion.getTipoNotificacion()==null)notificacion.setTipoNotificacion(SmpadataTipoNotificacion.WEB);

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateReportes(SmpadataReportes reportes) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateReportes:%s", reportes));

		if (reportes == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Reportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (reportes.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmpadataReportes reportesCurrent = reportesRepository.findByCodigo(reportes.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (reportesCurrent != null)
			if (reportesCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ reportesCurrent.getCodigo());
			}
			else {
				if ( reportesCurrent.getCodigo().equals(reportes.getCodigo()) &&
					 !reportesCurrent.getId().equals(reportes.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ reportesCurrent.getCodigo());
					}
			}
					
		if(reportes.getCreacion() == null) reportes.setCreacion(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateReportes: ***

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
		if(logger.isDebugEnabled())logger.debug("createTema:");
		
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
		if(logger.isDebugEnabled())logger.debug("createSuscripcionTema:");
		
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
		if(logger.isDebugEnabled())logger.debug("createMensaje:");
		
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
			,SmpadataTipoNotificacion tipoNotificacion
			,Long usuarioId
			,String correo
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createNotificacion:");
		
		SmpadataNotificacion notificacion = new SmpadataNotificacion();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Notificacion: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		notificacion.setMensajeId(mensajeId);
		notificacion.setTipoNotificacion(tipoNotificacion);
		notificacion.setUsuarioId(usuarioId);
		notificacion.setCorreo(correo);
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
		if(logger.isInfoEnabled())logger.info(String.format("deleteTema:%s", id));

		SmpadataTema tema = temaRepository.findOne(id);
		if (tema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_reportes_service.exception.tema_doesnt_exist"));

		if (!canDeleteTema(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		temaRepository.delete(tema);
	}

	@Override
	public void deleteSuscripcionTema(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteSuscripcionTema:%s", id));

		SmpadataSuscripcionTema suscripcionTema = suscripcionTemaRepository.findOne(id);
		if (suscripcionTema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_reportes_service.exception.suscripciontema_doesnt_exist"));

		if (!canDeleteSuscripcionTema(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		suscripcionTemaRepository.delete(suscripcionTema);
	}

	@Override
	public void deleteMensaje(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteMensaje:%s", id));

		SmpadataMensaje mensaje = mensajeRepository.findOne(id);
		if (mensaje == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_reportes_service.exception.mensaje_doesnt_exist"));

		if (!canDeleteMensaje(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		mensajeRepository.delete(mensaje);
	}

	@Override
	public void deleteNotificacion(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteNotificacion:%s", id));

		SmpadataNotificacion notificacion = notificacionRepository.findOne(id);
		if (notificacion == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_reportes_service.exception.notificacion_doesnt_exist"));

		if (!canDeleteNotificacion(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		notificacionRepository.delete(notificacion);
	}

	@Override
	public void deleteReportes(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteReportes:%s", id));

		SmpadataReportes reportes = reportesRepository.findOne(id);
		if (reportes == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_reportes_service.exception.reportes_doesnt_exist"));

		if (!canDeleteReportes(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		reportesRepository.delete(reportes);
	}

	/* **********************************************************************
	/* Metodos CanDelete
	/* ******************************************************************* */

	@Override
	public boolean canDeleteTema(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteTema:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( suscripcionTemaRepository.existsByTemaId(id) ) return false;
		if( mensajeRepository.existsByTemaId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteSuscripcionTema(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteSuscripcionTema:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteMensaje(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteMensaje:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( notificacionRepository.existsByMensajeId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Mensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteNotificacion(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteNotificacion:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteReportes(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteReportes:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Reportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
