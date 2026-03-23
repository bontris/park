package com.ospinternational.sm.smpa.service.bean.impl.entidades;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalDate;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.service.repository.entidades.SmpaentVehiculoRepository;
import com.ospinternational.sm.smpa.service.repository.entidades.SmpaentEntidadRepository;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentVehiculo;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentEntidad;
import com.ospinternational.sm.smpa.service.bean.entidades.EntidadesService;
import com.ospinternational.sm.smpa.service.bean.dao.entidades.SmpaentEntidadesDao;
import com.ospinternational.sm.service.util.common.SmServiceApiUtil;
import com.ospinternational.sm.service.common.SmBaseService;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.util.string.SmStringUtils;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** Service que contiene metodos para entidades del modulo Entidades.
 * {@link EntidadesService}
 * @author OSP International
 */
@Service("entidadesService")
@Transactional("customTransactionManager")
public class EntidadesServiceImpl extends SmBaseService implements EntidadesService {
	@Autowired
	private SmpaentEntidadesDao entidadesDao;
	@Autowired
	private SmpaentEntidadRepository entidadRepository;	
	@Autowired
	private SmpaentVehiculoRepository vehiculoRepository;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */
	
	@Override
	public SmpaentEntidad getEntidadById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getEntidadById:%s",id));
		
		SmpaentEntidad entidad = entidadRepository.findOne(id);
		if(entidad == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_entidades_service.exception.entidad_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return entidad;
	}

	@Override
	public void saveEntidad(SmpaentEntidad entidad) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveEntidad:%s",entidad));
		
		validateEntidad(entidad);	
		entidadRepository.save(entidad);		
	}

	/* **********************************************************************
	 * Metodos para Listar Entidad
	 * ******************************************************************* */

	@Override
	public int countEntidad(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countEntidad:%s", filterList));
		
		return entidadesDao.countEntidad(filterList);
	}	
	
	
	@Override
	public List<SmpaentEntidad> findEntriesEntidad(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesEntidad:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return entidadesDao.findEntriesEntidad(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Vehiculo
	 * ******************************************************************* */
	
	@Override
	public SmpaentVehiculo getVehiculoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getVehiculoById:%s",id));
		
		SmpaentVehiculo vehiculo = vehiculoRepository.findOne(id);
		if(vehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_entidades_service.exception.vehiculo_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Vehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return vehiculo;
	}

	@Override
	public void saveVehiculo(SmpaentVehiculo vehiculo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveVehiculo:%s",vehiculo));
		
		validateVehiculo(vehiculo);	
		vehiculoRepository.save(vehiculo);		
	}

	/* **********************************************************************
	 * Metodos para Listar Vehiculo
	 * ******************************************************************* */

	@Override
	public int countVehiculo(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countVehiculo:%s", filterList));
		
		return entidadesDao.countVehiculo(filterList);
	}	
	
	
	@Override
	public List<SmpaentVehiculo> findEntriesVehiculo(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesVehiculo:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return entidadesDao.findEntriesVehiculo(filterList, pageable);
	}

	/* **********************************************************************
	/* Metodos Validate
	/* ******************************************************************* */

	@Override
	public void validateEntidad(SmpaentEntidad entidad) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateEntidad:%s", entidad));

		if (entidad == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (entidad.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmpaentEntidad entidadCurrent = entidadRepository.findByCodigo(entidad.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (entidadCurrent != null)
			if (entidadCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ entidadCurrent.getCodigo());
			}
			else {
				if ( entidadCurrent.getCodigo().equals(entidad.getCodigo()) &&
					 !entidadCurrent.getId().equals(entidad.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ entidadCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateVehiculo(SmpaentVehiculo vehiculo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateVehiculo:%s", vehiculo));

		if (vehiculo == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Vehiculo: ***
		
		if (vehiculo.getPlaca() != null) {
			String placaProcesada = SmStringUtils.formatStringToCodeFormat(vehiculo.getPlaca());
			placaProcesada = placaProcesada.replace("_", "").replace(".", "");
			vehiculo.setPlaca(placaProcesada);
		}
		
		if (vehiculo.getAlias() != null) {
			String aliasProcesada = SmStringUtils.formatStringToCodeFormat(vehiculo.getAlias());
			aliasProcesada = aliasProcesada.replace("_", "").replace(".", "");
			vehiculo.setAlias(aliasProcesada);
		}	
		
		if (SmStringUtils.isEmpty(vehiculo.getMarca())) {
			throw new SmException(SmExceptionCodes.PARAMETER_MISSING, "Falta la marca");				
		}	
		
		if (SmStringUtils.isEmpty(vehiculo.getSerie())) {
			throw new SmException(SmExceptionCodes.PARAMETER_MISSING, "Falta la serie");				
		}		

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (vehiculo.getPlaca() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": placa");
				
		SmpaentVehiculo vehiculoCurrent = vehiculoRepository.findByPlaca(vehiculo.getPlaca());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (vehiculoCurrent != null)
			if (vehiculoCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ vehiculoCurrent.getPlaca());
			}
			else {
				if ( vehiculoCurrent.getPlaca().equals(vehiculo.getPlaca()) &&
					 !vehiculoCurrent.getId().equals(vehiculo.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ vehiculoCurrent.getPlaca());
					}
			}
					
		if(vehiculo.getCreacion() == null) vehiculo.setCreacion(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	@Override
	public Long createEntidad(
			String codigo
			,String nombre
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createEntidad:");
		
		SmpaentEntidad entidad = new SmpaentEntidad();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Entidad: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		entidad.setCodigo(codigo);
		entidad.setNombre(nombre);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveEntidad(entidad);
		return entidad.getId();
	}	

	/* **********************************************************************
	/* Metodos Delete
	/* ******************************************************************* */

	@Override
	public void deleteEntidad(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteEntidad:%s", id));

		SmpaentEntidad entidad = entidadRepository.findOne(id);
		if (entidad == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_entidades_service.exception.entidad_doesnt_exist"));

		if (!canDeleteEntidad(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		entidad.setDeleted(true);
		entidadRepository.save(entidad);
	}

	@Override
	public void deleteVehiculo(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteVehiculo:%s", id));

		SmpaentVehiculo vehiculo = vehiculoRepository.findOne(id);
		if (vehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_entidades_service.exception.vehiculo_doesnt_exist"));

		if (!canDeleteVehiculo(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		vehiculo.setDeleted(true);
		vehiculoRepository.save(vehiculo);
	}

	/* **********************************************************************
	/* Metodos CanDelete
	/* ******************************************************************* */

	@Override
	public boolean canDeleteEntidad(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteEntidad:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( vehiculoRepository.existsByEntidadId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteVehiculo(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteVehiculo:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Vehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
