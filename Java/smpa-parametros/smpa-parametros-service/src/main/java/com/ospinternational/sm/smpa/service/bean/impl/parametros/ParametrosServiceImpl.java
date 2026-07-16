package com.ospinternational.sm.smpa.service.bean.impl.parametros;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDate;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.smpa.service.repository.parametros.SmpaparParametroRepository;
import com.ospinternational.sm.smpa.service.repository.parametros.SmpaparFestivosRepository;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparParametro;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparFestivos;
import com.ospinternational.sm.smpa.service.bean.parametros.ParametrosService;
import com.ospinternational.sm.smpa.service.bean.dao.parametros.SmpaparParametrosDao;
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
	@Autowired
	private SmpaparFestivosRepository festivosRepository;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/* **********************************************************************
	 * Metodos Parametro
	 * ******************************************************************* */
	
	@Override
	public SmpaparParametro getParametroById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getParametroById:%s",id));
		
		SmpaparParametro parametro = parametroRepository.findOne(id);
		if(parametro == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_parametros_service.exception.parametro_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Parametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return parametro;
	}

	@Override
	public void saveParametro(SmpaparParametro parametro) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveParametro:%s",parametro));
		
		validateParametro(parametro);	
		parametroRepository.save(parametro);		
	}

	/* **********************************************************************
	 * Metodos para Listar Parametro
	 * ******************************************************************* */

	@Override
	public int countParametro(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countParametro:%s", filterList));
		
		return parametrosDao.countParametro(filterList);
	}	
	
	
	@Override
	public List<SmpaparParametro> findEntriesParametro(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesParametro:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return parametrosDao.findEntriesParametro(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Festivos
	 * ******************************************************************* */
	
	@Override
	public SmpaparFestivos getFestivosById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getFestivosById:%s",id));
		
		SmpaparFestivos festivos = festivosRepository.findOne(id);
		if(festivos == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_parametros_service.exception.festivos_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Festivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return festivos;
	}

	@Override
	public void saveFestivos(SmpaparFestivos festivos) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveFestivos:%s",festivos));
		
		validateFestivos(festivos);	
		festivosRepository.save(festivos);		
	}

	/* **********************************************************************
	 * Metodos para Listar Festivos
	 * ******************************************************************* */

	@Override
	public int countFestivos(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countFestivos:%s", filterList));
		
		return parametrosDao.countFestivos(filterList);
	}	
	
	
	@Override
	public List<SmpaparFestivos> findEntriesFestivos(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesFestivos:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return parametrosDao.findEntriesFestivos(filterList, pageable);
	}

	/* **********************************************************************
	/* Metodos Validate
	/* ******************************************************************* */

	@Override
	public void validateParametro(SmpaparParametro parametro) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateParametro:%s", parametro));

		if (parametro == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Parametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (parametro.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmpaparParametro parametroCurrent = parametroRepository.findByCodigo(parametro.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (parametroCurrent != null)
			if (parametroCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ parametroCurrent.getCodigo());
			}
			else {
				if ( parametroCurrent.getCodigo().equals(parametro.getCodigo()) &&
					 !parametroCurrent.getId().equals(parametro.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ parametroCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateParametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateFestivos(SmpaparFestivos festivos) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateFestivos:%s", festivos));

		if (festivos == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Festivos: ***
		if (festivos.getCodigo() == null || festivos.getCodigo().equals(""));
			festivos.setCodigo(SmStringUtils.formatStringToCodeFormat(festivos.getDescripcion()));
//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (festivos.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmpaparFestivos festivosCurrent = festivosRepository.findByCodigo(festivos.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (festivosCurrent != null)
			if (festivosCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ festivosCurrent.getCodigo());
			}
			else {
				if ( festivosCurrent.getCodigo().equals(festivos.getCodigo()) &&
					 !festivosCurrent.getId().equals(festivos.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ festivosCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateFestivos: ***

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
		if(logger.isDebugEnabled())logger.debug("createParametro:");
		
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

	@Override
	public Long createFestivos(
			LocalDate fecha
			,String descripcion
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createFestivos:");
		
		SmpaparFestivos festivos = new SmpaparFestivos();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Festivos: ***

		//calcula codigo unico. evita repetir
		String codigo=SmStringUtils.extractCodeFromString(descripcion)+"-"+fecha.getYear();

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmpaparFestivos entityCheck = festivosRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		festivos.setCodigo(codigo);
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		festivos.setFecha(fecha);
		festivos.setDescripcion(descripcion);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Festivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveFestivos(festivos);
		return festivos.getId();
	}	

	/* **********************************************************************
	/* Metodos Delete
	/* ******************************************************************* */

	@Override
	public void deleteParametro(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteParametro:%s", id));

		SmpaparParametro parametro = parametroRepository.findOne(id);
		if (parametro == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_parametros_service.exception.parametro_doesnt_exist"));

		if (!canDeleteParametro(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		parametroRepository.delete(parametro);
	}

	@Override
	public void deleteFestivos(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteFestivos:%s", id));

		SmpaparFestivos festivos = festivosRepository.findOne(id);
		if (festivos == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_parametros_service.exception.festivos_doesnt_exist"));

		if (!canDeleteFestivos(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		festivos.setDeleted(true);
		festivosRepository.save(festivos);
	}

	/* **********************************************************************
	/* Metodos CanDelete
	/* ******************************************************************* */

	@Override
	public boolean canDeleteParametro(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteParametro:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Parametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteFestivos(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteFestivos:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Festivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
