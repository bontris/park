package com.ospinternational.sm.smpa.service.bean.impl.parametros;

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

import com.ospinternational.sm.smpa.service.bean.parametros.ParametrosService;
import com.ospinternational.sm.smpa.service.bean.dao.parametros.SmpaparParametrosDao;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparParametro;
import com.ospinternational.sm.smpa.service.repository.parametros.SmpaparParametroRepository;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** Service que contiene metodos para entidades del modulo Parametros.
 * {@link ParametrosService}
 * @author OSP International
 */
@Service("parametrosService")
@Transactional("customTransactionManager")
public class ParametrosServiceImpl extends SmBaseService implements ParametrosService {
	@Autowired
	private SmpaparParametrosDao parametrosDao;
	@Autowired
	private SmpaparParametroRepository parametroRepository;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/* **********************************************************************
	 * Metodos Parametro
	 * ******************************************************************* */
	
	@Override
	public SmpaparParametro getParametroById(Long id) throws SmException{
		if(isDebug) logger.debug("getParametroById:"+id);
		
		SmpaparParametro parametro = parametroRepository.findOne(id);
		if(parametro == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_parametros_service.exception.parametro_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Parametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return parametro;
	}

	@Override
	public void saveParametro(SmpaparParametro parametro) throws SmException {
		if(isInfo) logger.info("saveParametro:"+parametro);
		
		validateParametro(parametro);	
		parametroRepository.save(parametro);		
	}

	@Override
	public void loadParametroData(SmpaparParametro[] parametroArray) throws SmException {
		if(isInfo) logger.info("loadParametroData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Parametro
	 * ******************************************************************* */

	@Override
	public int countParametro(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countParametro:"+filterList);
		
		return parametrosDao.countParametro(filterList);
	}	
	
	
	@Override
	public List<SmpaparParametro> findEntriesParametro(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesParametro:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return parametrosDao.findEntriesParametro(filterList, pageable);
	}

	/* **********************************************************************
	/* Metodos Validate
	/* ******************************************************************* */

	@Override
	public void validateParametro(SmpaparParametro parametro) throws SmException {
		if (isDebug)
			logger.debug("validateParametro:" + parametro);

		if (parametro == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_parametros_service.exception.parametro_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Parametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (parametro.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_parametros_service.exception.parametro_code_null"));
				
		SmpaparParametro parametroCurrent = parametroRepository.findByCodigo(parametro.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (parametroCurrent != null)
			if (parametroCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_parametros_service.exception.parametro_code_duplicated")	+ parametroCurrent.getCodigo());
			}
			else {
				if (parametroCurrent.getCodigo().equals(parametro.getCodigo())
				&& !parametroCurrent.getId().equals(parametro.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_parametros_service.exception.parametro_code_duplicated")+ parametroCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	@Override
	public Long createParametro(
			String codigo
			,String valor
			,String descripcion
			) throws SmException {
		if(isDebug) logger.debug("createParametro:");
		
		SmpaparParametro parametro = new SmpaparParametro();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Parametro: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmpaparParametro entityCheck = parametroRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		parametro.setCodigo(codigo);
		parametro.setValor(valor);
		parametro.setDescripcion(descripcion);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Parametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveParametro(parametro);
		return parametro.getId();
	}	

	/* **********************************************************************
	/* Metodos Delete
	/* ******************************************************************* */

	@Override
	public void deleteParametro(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteParametro:" + id);

		SmpaparParametro parametro = parametroRepository.findOne(id);
		if (parametro == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_parametros_service.exception.parametro_doesnt_exist"));

		if (!canDeleteParametro(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		parametroRepository.delete(parametro);
	}

	/* **********************************************************************
	/* Metodos CanDelete
	/* ******************************************************************* */

	@Override
	public boolean canDeleteParametro(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteParametro:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_parametros_service.exception.parametro_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Parametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
