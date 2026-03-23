package com.ospinternational.sm.smpa.service.bean.impl.seguridad;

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

import com.ospinternational.sm.smpa.service.bean.seguridad.SeguridadService;
import com.ospinternational.sm.smpa.service.bean.dao.seguridad.SmpasegSeguridadDao;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegDominio;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegDominioRepository;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegRol;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegRolRepository;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegCategoriaRol;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegOrganizacion;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegOrganizacionRepository;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegCategoriaRol;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegUsuario;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegUsuarioRepository;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermiso;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegPermisoRepository;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermisoRol;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegPermisoRolRepository;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegAuditoriaUsuarios;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegAuditoriaUsuariosRepository;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegAccion;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.util.cipher.Cipher;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** Service que contiene metodos para entidades del modulo Seguridad.
 * {@link SeguridadService}
 * @author OSP International
 */
@Service("seguridadService")
@Transactional("customTransactionManager")
public class SeguridadServiceImpl extends SmBaseService implements SeguridadService {
	@Autowired
	private SmpasegSeguridadDao seguridadDao;
	@Autowired
	private SmpasegDominioRepository dominioRepository;	
	@Autowired
	private SmpasegRolRepository rolRepository;	
	@Autowired
	private SmpasegOrganizacionRepository organizacionRepository;	
	@Autowired
	private SmpasegUsuarioRepository usuarioRepository;	
	@Autowired
	private SmpasegPermisoRepository permisoRepository;	
	@Autowired
	private SmpasegPermisoRolRepository permisoRolRepository;	
	@Autowired
	private SmpasegAuditoriaUsuariosRepository auditoriaUsuariosRepository;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/* **********************************************************************
	 * Metodos Dominio
	 * ******************************************************************* */
	
	@Override
	public SmpasegDominio getDominioById(Long id) throws SmException{
		if(isDebug) logger.debug("getDominioById:"+id);
		
		SmpasegDominio dominio = dominioRepository.findOne(id);
		if(dominio == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.dominio_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Dominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return dominio;
	}

	@Override
	public void saveDominio(SmpasegDominio dominio) throws SmException {
		if(isInfo) logger.info("saveDominio:"+dominio);
		
		validateDominio(dominio);	
		dominioRepository.save(dominio);		
	}

	@Override
	public void loadDominioData(SmpasegDominio[] dominioArray) throws SmException {
		if(isInfo) logger.info("loadDominioData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Dominio
	 * ******************************************************************* */

	@Override
	public int countDominio(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countDominio:"+filterList);
		
		return seguridadDao.countDominio(filterList);
	}	
	
	
	@Override
	public List<SmpasegDominio> findEntriesDominio(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesDominio:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return seguridadDao.findEntriesDominio(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Rol
	 * ******************************************************************* */
	
	@Override
	public SmpasegRol getRolById(Long id) throws SmException{
		if(isDebug) logger.debug("getRolById:"+id);
		
		SmpasegRol rol = rolRepository.findOne(id);
		if(rol == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.rol_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Rol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return rol;
	}

	@Override
	public void saveRol(SmpasegRol rol) throws SmException {
		if(isInfo) logger.info("saveRol:"+rol);
		
		validateRol(rol);	
		rolRepository.save(rol);		
	}

	@Override
	public void loadRolData(SmpasegRol[] rolArray) throws SmException {
		if(isInfo) logger.info("loadRolData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Rol
	 * ******************************************************************* */

	@Override
	public int countRol(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countRol:"+filterList);
		
		return seguridadDao.countRol(filterList);
	}	
	
	
	@Override
	public List<SmpasegRol> findEntriesRol(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesRol:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return seguridadDao.findEntriesRol(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Organizacion
	 * ******************************************************************* */
	
	@Override
	public SmpasegOrganizacion getOrganizacionById(Long id) throws SmException{
		if(isDebug) logger.debug("getOrganizacionById:"+id);
		
		SmpasegOrganizacion organizacion = organizacionRepository.findOne(id);
		if(organizacion == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.organizacion_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Organizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return organizacion;
	}

	@Override
	public void saveOrganizacion(SmpasegOrganizacion organizacion) throws SmException {
		if(isInfo) logger.info("saveOrganizacion:"+organizacion);
		
		validateOrganizacion(organizacion);	
		organizacionRepository.save(organizacion);		
	}

	@Override
	public void loadOrganizacionData(SmpasegOrganizacion[] organizacionArray) throws SmException {
		if(isInfo) logger.info("loadOrganizacionData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Organizacion
	 * ******************************************************************* */

	@Override
	public int countOrganizacion(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countOrganizacion:"+filterList);
		
		return seguridadDao.countOrganizacion(filterList);
	}	
	
	
	@Override
	public List<SmpasegOrganizacion> findEntriesOrganizacion(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesOrganizacion:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return seguridadDao.findEntriesOrganizacion(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Usuario
	 * ******************************************************************* */
	
	@Override
	public SmpasegUsuario getUsuarioById(Long id) throws SmException{
		if(isDebug) logger.debug("getUsuarioById:"+id);
		
		SmpasegUsuario usuario = usuarioRepository.findOne(id);
		if(usuario == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.usuario_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Usuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return usuario;
	}

	@Override
	public void saveUsuario(SmpasegUsuario usuario) throws SmException {
		if(isInfo) logger.info("saveUsuario:"+usuario);
		
		validateUsuario(usuario);	
		usuarioRepository.save(usuario);		
	}

	@Override
	public void loadUsuarioData(SmpasegUsuario[] usuarioArray) throws SmException {
		if(isInfo) logger.info("loadUsuarioData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataUsuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Usuario
	 * ******************************************************************* */

	@Override
	public int countUsuario(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countUsuario:"+filterList);
		
		return seguridadDao.countUsuario(filterList);
	}	
	
	
	@Override
	public List<SmpasegUsuario> findEntriesUsuario(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesUsuario:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return seguridadDao.findEntriesUsuario(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Permiso
	 * ******************************************************************* */
	
	@Override
	public SmpasegPermiso getPermisoById(Long id) throws SmException{
		if(isDebug) logger.debug("getPermisoById:"+id);
		
		SmpasegPermiso permiso = permisoRepository.findOne(id);
		if(permiso == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.permiso_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Permiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return permiso;
	}

	@Override
	public void savePermiso(SmpasegPermiso permiso) throws SmException {
		if(isInfo) logger.info("savePermiso:"+permiso);
		
		validatePermiso(permiso);	
		permisoRepository.save(permiso);		
	}

	@Override
	public void loadPermisoData(SmpasegPermiso[] permisoArray) throws SmException {
		if(isInfo) logger.info("loadPermisoData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataPermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Permiso
	 * ******************************************************************* */

	@Override
	public int countPermiso(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countPermiso:"+filterList);
		
		return seguridadDao.countPermiso(filterList);
	}	
	
	
	@Override
	public List<SmpasegPermiso> findEntriesPermiso(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesPermiso:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return seguridadDao.findEntriesPermiso(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos PermisoRol
	 * ******************************************************************* */
	
	@Override
	public SmpasegPermisoRol getPermisoRolById(Long id) throws SmException{
		if(isDebug) logger.debug("getPermisoRolById:"+id);
		
		SmpasegPermisoRol permisoRol = permisoRolRepository.findOne(id);
		if(permisoRol == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.permisorol_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_PermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return permisoRol;
	}

	@Override
	public void savePermisoRol(SmpasegPermisoRol permisoRol) throws SmException {
		if(isInfo) logger.info("savePermisoRol:"+permisoRol);
		
		validatePermisoRol(permisoRol);	
		permisoRolRepository.save(permisoRol);		
	}

	@Override
	public void loadPermisoRolData(SmpasegPermisoRol[] permisoRolArray) throws SmException {
		if(isInfo) logger.info("loadPermisoRolData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataPermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar PermisoRol
	 * ******************************************************************* */

	@Override
	public int countPermisoRol(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countPermisoRol:"+filterList);
		
		return seguridadDao.countPermisoRol(filterList);
	}	
	
	
	@Override
	public List<SmpasegPermisoRol> findEntriesPermisoRol(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesPermisoRol:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return seguridadDao.findEntriesPermisoRol(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos AuditoriaUsuarios
	 * ******************************************************************* */
	
	@Override
	public SmpasegAuditoriaUsuarios getAuditoriaUsuariosById(Long id) throws SmException{
		if(isDebug) logger.debug("getAuditoriaUsuariosById:"+id);
		
		SmpasegAuditoriaUsuarios auditoriaUsuarios = auditoriaUsuariosRepository.findOne(id);
		if(auditoriaUsuarios == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.auditoriausuarios_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_AuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return auditoriaUsuarios;
	}

	@Override
	public void saveAuditoriaUsuarios(SmpasegAuditoriaUsuarios auditoriaUsuarios) throws SmException {
		if(isInfo) logger.info("saveAuditoriaUsuarios:"+auditoriaUsuarios);
		
		validateAuditoriaUsuarios(auditoriaUsuarios);	
		auditoriaUsuariosRepository.save(auditoriaUsuarios);		
	}

	@Override
	public void loadAuditoriaUsuariosData(SmpasegAuditoriaUsuarios[] auditoriaUsuariosArray) throws SmException {
		if(isInfo) logger.info("loadAuditoriaUsuariosData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataAuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar AuditoriaUsuarios
	 * ******************************************************************* */

	@Override
	public int countAuditoriaUsuarios(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countAuditoriaUsuarios:"+filterList);
		
		return seguridadDao.countAuditoriaUsuarios(filterList);
	}	
	
	
	@Override
	public List<SmpasegAuditoriaUsuarios> findEntriesAuditoriaUsuarios(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesAuditoriaUsuarios:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return seguridadDao.findEntriesAuditoriaUsuarios(filterList, pageable);
	}

	/* **********************************************************************
	/* Metodos Validate
	/* ******************************************************************* */

	@Override
	public void validateDominio(SmpasegDominio dominio) throws SmException {
		if (isDebug)
			logger.debug("validateDominio:" + dominio);

		if (dominio == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.dominio_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Dominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (dominio.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.dominio_code_null"));
				
		SmpasegDominio dominioCurrent = dominioRepository.findByCodigo(dominio.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (dominioCurrent != null)
			if (dominioCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_seguridad_service.exception.dominio_code_duplicated")	+ dominioCurrent.getCodigo());
			}
			else {
				if (dominioCurrent.getCodigo().equals(dominio.getCodigo())
				&& !dominioCurrent.getId().equals(dominio.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_seguridad_service.exception.dominio_code_duplicated")+ dominioCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateRol(SmpasegRol rol) throws SmException {
		if (isDebug)
			logger.debug("validateRol:" + rol);

		if (rol == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.rol_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Rol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (rol.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.rol_code_null"));
				
		SmpasegRol rolCurrent = rolRepository.findByCodigo(rol.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (rolCurrent != null)
			if (rolCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_seguridad_service.exception.rol_code_duplicated")	+ rolCurrent.getCodigo());
			}
			else {
				if (rolCurrent.getCodigo().equals(rol.getCodigo())
				&& !rolCurrent.getId().equals(rol.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_seguridad_service.exception.rol_code_duplicated")+ rolCurrent.getCodigo());
					}
			}
					
		if(rol.getCreacion() == null) rol.setCreacion(DateTimeUtils.now());
		rol.setUltimoCambio(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateOrganizacion(SmpasegOrganizacion organizacion) throws SmException {
		if (isDebug)
			logger.debug("validateOrganizacion:" + organizacion);

		if (organizacion == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.organizacion_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Organizacion: ***
		
		if(organizacion.getCategoria() == null) throw new SmException(SmExceptionCodes.PARAMETER_INVALID, "Falta Categoria");

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (organizacion.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.organizacion_code_null"));
				
		SmpasegOrganizacion organizacionCurrent = organizacionRepository.findByCodigo(organizacion.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (organizacionCurrent != null)
			if (organizacionCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_seguridad_service.exception.organizacion_code_duplicated")	+ organizacionCurrent.getCodigo());
			}
			else {
				if (organizacionCurrent.getCodigo().equals(organizacion.getCodigo())
				&& !organizacionCurrent.getId().equals(organizacion.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_seguridad_service.exception.organizacion_code_duplicated")+ organizacionCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateUsuario(SmpasegUsuario usuario) throws SmException {
		if (isDebug)
			logger.debug("validateUsuario:" + usuario);

		if (usuario == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.usuario_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Usuario: ***
		
		//para TALLER O ENTIDAD,la categoria del rol de usuario debe coincidir con la de la organizacion
		if(usuario.getOrganizacionId() != null && usuario.getOrganizacion() == null) usuario.setOrganizacion(organizacionRepository.findOne(usuario.getOrganizacionId()));
		if(usuario.getRolId() != null && usuario.getRol() == null) usuario.setRol(rolRepository.findOne(usuario.getRolId()));
		if(usuario.getOrganizacion() != null) {
			if(usuario.getOrganizacion().getCategoria().equals(SmpasegCategoriaRol.ENTIDAD) || usuario.getOrganizacion().getCategoria().equals(SmpasegCategoriaRol.TALLER)) {
				if(!usuario.getRol().getCategoria().equals(usuario.getOrganizacion().getCategoria())) {
					throw new SmException(SmExceptionCodes.PARAMETER_NULL, "Categoria del rol no coincide con la de la Organizacion");				
				}				
			}
		}else {
			if(usuario.getRol().getCategoria().equals(SmpasegCategoriaRol.ENTIDAD) || usuario.getRol().getCategoria().equals(SmpasegCategoriaRol.TALLER)) {
				throw new SmException(SmExceptionCodes.PARAMETER_NULL, "usuarios de categoria Rol o Entidad ");
			}
		}

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (usuario.getEmail() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.usuario_code_null"));
				
		SmpasegUsuario usuarioCurrent = usuarioRepository.findByEmail(usuario.getEmail());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (usuarioCurrent != null)
			if (usuarioCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_seguridad_service.exception.usuario_code_duplicated")	+ usuarioCurrent.getEmail());
			}
			else {
				if (usuarioCurrent.getEmail().equals(usuario.getEmail())
				&& !usuarioCurrent.getId().equals(usuario.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_seguridad_service.exception.usuario_code_duplicated")+ usuarioCurrent.getEmail());
					}
			}
					
		if(usuario.getFechaCreacion() == null) usuario.setFechaCreacion(DateTimeUtils.now());
		usuario.setFechaActualizacion(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateUsuario: ***
		
		if(usuario.getDominioId() == null) {
			SmpasegDominio dominio = dominioRepository.findByCodigo("sm");
			usuario.setDominioId(dominio.getId());
		}

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validatePermiso(SmpasegPermiso permiso) throws SmException {
		if (isDebug)
			logger.debug("validatePermiso:" + permiso);

		if (permiso == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.permiso_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Permiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (permiso.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.permiso_code_null"));
				
		SmpasegPermiso permisoCurrent = permisoRepository.findByCodigo(permiso.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (permisoCurrent != null)
			if (permisoCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_seguridad_service.exception.permiso_code_duplicated")	+ permisoCurrent.getCodigo());
			}
			else {
				if (permisoCurrent.getCodigo().equals(permiso.getCodigo())
				&& !permisoCurrent.getId().equals(permiso.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_seguridad_service.exception.permiso_code_duplicated")+ permisoCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validatePermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validatePermisoRol(SmpasegPermisoRol permisoRol) throws SmException {
		if (isDebug)
			logger.debug("validatePermisoRol:" + permisoRol);

		if (permisoRol == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.permisorol_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1PermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(permisoRol.getFechaCreacion() == null) permisoRol.setFechaCreacion(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validatePermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateAuditoriaUsuarios(SmpasegAuditoriaUsuarios auditoriaUsuarios) throws SmException {
		if (isDebug)
			logger.debug("validateAuditoriaUsuarios:" + auditoriaUsuarios);

		if (auditoriaUsuarios == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.auditoriausuarios_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1AuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(auditoriaUsuarios.getFecha() == null) auditoriaUsuarios.setFecha(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateAuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	@Override
	public Long createDominio(
			String nombre
			,String codigo
			) throws SmException {
		if(isDebug) logger.debug("createDominio:");
		
		SmpasegDominio dominio = new SmpasegDominio();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Dominio: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmpasegDominio entityCheck = dominioRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		dominio.setNombre(nombre);
		dominio.setCodigo(codigo);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Dominio: ***
		dominio.setHabilitado(true);

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveDominio(dominio);
		return dominio.getId();
	}	

	@Override
	public Long createRol(
			String codigo
			,String nombre
			,SmpasegCategoriaRol categoria
			,Integer nivel
			) throws SmException {
		if(isDebug) logger.debug("createRol:");
		
		SmpasegRol rol = new SmpasegRol();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Rol: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmpasegRol entityCheck = rolRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		rol.setCodigo(codigo);
		rol.setNombre(nombre);
		rol.setCategoria(categoria);
		rol.setNivel(nivel);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Rol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveRol(rol);
		return rol.getId();
	}	

	@Override
	public Long createOrganizacion(
			String codigo
			,String nombre
			,SmpasegCategoriaRol categoria
			) throws SmException {
		if(isDebug) logger.debug("createOrganizacion:");
		
		SmpasegOrganizacion organizacion = new SmpasegOrganizacion();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Organizacion: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmpasegOrganizacion entityCheck = organizacionRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		organizacion.setCodigo(codigo);
		organizacion.setNombre(nombre);
		organizacion.setCategoria(categoria);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Organizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveOrganizacion(organizacion);
		return organizacion.getId();
	}	

	@Override
	public Long createUsuario(
			String email
			,String rolCode
			,String organizacionCode
			,String nombre
			,String apellidos
			,String celular
			,LocalDateTime expiraPassword
			) throws SmException {
		if(isDebug) logger.debug("createUsuario:");
		
		SmpasegUsuario usuario = new SmpasegUsuario();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Usuario: ***


		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmpasegUsuario entityCheck = usuarioRepository.findByEmail(email);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
		SmpasegRol rol = rolRepository.findByCodigo(rolCode);
		if(rol == null){
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Rol no encontrado");
		}	
		
		SmpasegOrganizacion organizacion = organizacionRepository.findByCodigo(organizacionCode);
		if(organizacion == null){
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Organizacion no encontrada");
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		usuario.setEmail(email);
		usuario.setRolId(rol.getId());
		usuario.setOrganizacionId(organizacion.getId());
		usuario.setNombre(nombre);
		usuario.setApellidos(apellidos);
		usuario.setCelular(celular);
		usuario.setExpiraPassword(expiraPassword);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Usuario: ***
		
		usuario.setHabilitar(true);
		usuario.setPassword(Cipher.encryptSHA256("ospAdmin20"));

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveUsuario(usuario);
		return usuario.getId();
	}	

	@Override
	public Long createPermiso(
			String codigo
			,String descripcion
			) throws SmException {
		if(isDebug) logger.debug("createPermiso:");
		
		SmpasegPermiso permiso = new SmpasegPermiso();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Permiso: ***
		if(permisoRepository.findByCodigo(codigo) != null) {
			return null;
		}
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		permiso.setCodigo(codigo);
		permiso.setDescripcion(descripcion);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Permiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		savePermiso(permiso);
		return permiso.getId();
	}	

	@Override
	public Long createPermisoRol(
			String rolCode
			,String permisoCode
			) throws SmException {
		if(isDebug) logger.debug("createPermisoRol:");
		
		SmpasegPermisoRol permisoRol = new SmpasegPermisoRol();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_PermisoRol: ***
		SmpasegRol rol = rolRepository.findByCodigo(rolCode);
		if(rol == null){
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Rol no encontrado");
		}
		
		SmpasegPermiso permiso = permisoRepository.findByCodigo(permisoCode);
		if(permiso == null){
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Permiso no encontrado");
		}
		
		SmpasegPermisoRol permisoRolCheck = permisoRolRepository.findByRolIdAndPermisoId(rol.getId(), permiso.getId());
		if(permisoRolCheck != null) {
			return permisoRolCheck.getId();
		}
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		permisoRol.setRolId(rol.getId());
		permisoRol.setPermisoId(permiso.getId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_PermisoRol: ***
		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		savePermisoRol(permisoRol);
		return permisoRol.getId();
	}	

	@Override
	public Long createAuditoriaUsuarios(
			SmpasegAccion accion
			,String usuarioCode
			,String detalle
			) throws SmException {
		if(isDebug) logger.debug("createAuditoriaUsuarios:");
		
		SmpasegAuditoriaUsuarios auditoriaUsuarios = new SmpasegAuditoriaUsuarios();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_AuditoriaUsuarios: ***

		SmpasegUsuario usuario = usuarioRepository.findByEmail(usuarioCode);
		if(usuario == null) {
			new SmException(SmExceptionCodes.DATA_NOT_FOUND, "Usuario no encontrado");
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		auditoriaUsuarios.setAccion(accion);
		auditoriaUsuarios.setUsuarioId(usuario.getId());
		auditoriaUsuarios.setDetalle(detalle);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_AuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveAuditoriaUsuarios(auditoriaUsuarios);
		return auditoriaUsuarios.getId();
	}	

	/* **********************************************************************
	/* Metodos Delete
	/* ******************************************************************* */

	@Override
	public void deleteDominio(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteDominio:" + id);

		SmpasegDominio dominio = dominioRepository.findOne(id);
		if (dominio == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.dominio_doesnt_exist"));

		if (!canDeleteDominio(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		dominioRepository.delete(dominio);
	}

	@Override
	public void deleteRol(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteRol:" + id);

		SmpasegRol rol = rolRepository.findOne(id);
		if (rol == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.rol_doesnt_exist"));

		if (!canDeleteRol(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		rol.setDeleted(true);
		rolRepository.save(rol);
	}

	@Override
	public void deleteOrganizacion(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteOrganizacion:" + id);

		SmpasegOrganizacion organizacion = organizacionRepository.findOne(id);
		if (organizacion == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.organizacion_doesnt_exist"));

		if (!canDeleteOrganizacion(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		organizacion.setDeleted(true);
		organizacionRepository.save(organizacion);
	}

	@Override
	public void deleteUsuario(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteUsuario:" + id);

		SmpasegUsuario usuario = usuarioRepository.findOne(id);
		if (usuario == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.usuario_doesnt_exist"));

		if (!canDeleteUsuario(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		usuario.setDeleted(true);
		usuarioRepository.save(usuario);
	}

	@Override
	public void deletePermiso(Long id) throws SmException {
		if (isInfo)
			logger.info("deletePermiso:" + id);

		SmpasegPermiso permiso = permisoRepository.findOne(id);
		if (permiso == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.permiso_doesnt_exist"));

		if (!canDeletePermiso(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		permisoRepository.delete(permiso);
	}

	@Override
	public void deletePermisoRol(Long id) throws SmException {
		if (isInfo)
			logger.info("deletePermisoRol:" + id);

		SmpasegPermisoRol permisoRol = permisoRolRepository.findOne(id);
		if (permisoRol == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.permisorol_doesnt_exist"));

		if (!canDeletePermisoRol(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		permisoRolRepository.delete(permisoRol);
	}

	@Override
	public void deleteAuditoriaUsuarios(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteAuditoriaUsuarios:" + id);

		SmpasegAuditoriaUsuarios auditoriaUsuarios = auditoriaUsuariosRepository.findOne(id);
		if (auditoriaUsuarios == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_seguridad_service.exception.auditoriausuarios_doesnt_exist"));

		if (!canDeleteAuditoriaUsuarios(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		auditoriaUsuarios.setDeleted(true);
		auditoriaUsuariosRepository.save(auditoriaUsuarios);
	}

	/* **********************************************************************
	/* Metodos CanDelete
	/* ******************************************************************* */

	@Override
	public boolean canDeleteDominio(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteDominio:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.dominio_id_null") + id);
		if( usuarioRepository.existsByDominioId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Dominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteRol(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteRol:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.rol_id_null") + id);
		if( usuarioRepository.existsByRolId(id) ) return false;
		if( permisoRolRepository.existsByRolId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Rol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteOrganizacion(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteOrganizacion:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.organizacion_id_null") + id);
		if( usuarioRepository.existsByOrganizacionId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Organizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteUsuario(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteUsuario:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.usuario_id_null") + id);
		if( auditoriaUsuariosRepository.existsByUsuarioId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Usuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeletePermiso(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeletePermiso:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.permiso_id_null") + id);
		if( permisoRolRepository.existsByPermisoId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Permiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeletePermisoRol(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeletePermisoRol:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.permisorol_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_PermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteAuditoriaUsuarios(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteAuditoriaUsuarios:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_seguridad_service.exception.auditoriausuarios_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_AuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
