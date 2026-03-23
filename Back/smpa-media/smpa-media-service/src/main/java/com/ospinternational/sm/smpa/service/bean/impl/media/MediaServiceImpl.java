package com.ospinternational.sm.smpa.service.bean.impl.media;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.service.repository.media.SmpamedArchivoRepository;
import com.ospinternational.sm.smpa.service.domain.media.SmpamedArchivo;
import com.ospinternational.sm.smpa.service.bean.media.MediaService;
import com.ospinternational.sm.smpa.service.bean.dao.media.SmpamedMediaDao;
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
/** Service que contiene metodos para entidades del modulo Media.
 * {@link MediaService}
 * @author OSP International
 */
@Service("mediaService")
@Transactional("customTransactionManager")
public class MediaServiceImpl extends SmBaseService implements MediaService {
	@Autowired
	private SmpamedMediaDao mediaDao;
	@Autowired
	private SmpamedArchivoRepository archivoRepository;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/* **********************************************************************
	 * Metodos Archivo
	 * ******************************************************************* */
	
	@Override
	public SmpamedArchivo getArchivoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getArchivoById:%s",id));
		
		SmpamedArchivo archivo = archivoRepository.findOne(id);
		if(archivo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_media_service.exception.archivo_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Archivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return archivo;
	}

	@Override
	public void saveArchivo(SmpamedArchivo archivo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveArchivo:%s",archivo));
		
		validateArchivo(archivo);	
		archivoRepository.save(archivo);		
	}

	/* **********************************************************************
	 * Metodos para Listar Archivo
	 * ******************************************************************* */

	@Override
	public int countArchivo(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countArchivo:%s", filterList));
		
		return mediaDao.countArchivo(filterList);
	}	
	
	
	@Override
	public List<SmpamedArchivo> findEntriesArchivo(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesArchivo:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return mediaDao.findEntriesArchivo(filterList, pageable);
	}

	/* **********************************************************************
	/* Metodos Validate
	/* ******************************************************************* */

	@Override
	public void validateArchivo(SmpamedArchivo archivo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateArchivo:%s", archivo));

		if (archivo == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Archivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (archivo.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmpamedArchivo archivoCurrent = archivoRepository.findByCodigo(archivo.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (archivoCurrent != null)
			if (archivoCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ archivoCurrent.getCodigo());
			}
			else {
				if ( archivoCurrent.getCodigo().equals(archivo.getCodigo()) &&
					 !archivoCurrent.getId().equals(archivo.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ archivoCurrent.getCodigo());
					}
			}
					
		if(archivo.getCreacion() == null) archivo.setCreacion(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	@Override
	public Long createArchivo(
			String nombre
			,String codigo
			,String tipo
			,Boolean publico
			,String descripcion
			,String usuario
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createArchivo:");
		
		SmpamedArchivo archivo = new SmpamedArchivo();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Archivo: ***

		if(nombre == null) {
			throw new SmException(SmExceptionCodes.PARAMETER_INVALID, "Nombre no puede ser null");
		}

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmpamedArchivo entityCheck = archivoRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
		if(tipo == null) {
			String nombreLowerCase = nombre.toLowerCase();
			if(nombreLowerCase.endsWith("txt")) tipo = "text/plain";
			else if(nombreLowerCase.endsWith("pdf")) tipo = "application/pdf";
			else if(nombreLowerCase.endsWith("csv")) tipo = "text/csv";
			else if(nombreLowerCase.endsWith("png")) tipo = "image/png";
			else if(nombreLowerCase.endsWith("jpg")) tipo = "image/jpeg";
			else {
				tipo = "application/octet-stream";
			}			
		}
		
		if(publico == null) publico = false;
		
		//Format
		descripcion = SmStringUtils.formatStringToCapitalize(descripcion);
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		archivo.setNombre(nombre);
		archivo.setCodigo(codigo);
		archivo.setTipo(tipo);
		archivo.setPublico(publico);
		archivo.setDescripcion(descripcion);
		archivo.setUsuario(usuario);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Archivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveArchivo(archivo);
		return archivo.getId();
	}	

	/* **********************************************************************
	/* Metodos Delete
	/* ******************************************************************* */

	@Override
	public void deleteArchivo(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteArchivo:%s", id));

		SmpamedArchivo archivo = archivoRepository.findOne(id);
		if (archivo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_media_service.exception.archivo_doesnt_exist"));

		if (!canDeleteArchivo(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		archivoRepository.delete(archivo);
	}

	/* **********************************************************************
	/* Metodos CanDelete
	/* ******************************************************************* */

	@Override
	public boolean canDeleteArchivo(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteArchivo:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Archivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
