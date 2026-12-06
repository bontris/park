package com.ospinternational.sm.smpa.core.business.impl;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.stereotype.Component;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.Async;
import org.springframework.beans.factory.annotation.Autowired;
import liquibase.integration.spring.SpringLiquibase;
import liquibase.exception.LiquibaseException;
import java.util.Map;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.HashMap;
import java.util.ArrayList;
import java.nio.file.Path;
import com.ospinternational.sm.smpa.service.repository.media.SmpamedArchivoRepository;
import com.ospinternational.sm.smpa.service.domain.media.SmpamedArchivo;
import com.ospinternational.sm.smpa.service.bean.media.MediaService;
import com.ospinternational.sm.smpa.core.config.MediaCoreConfig;
import com.ospinternational.sm.smpa.core.business.MediaCoreBusiness;
import com.ospinternational.sm.smpa.api.util.media.MediaModelApiUtil;
import com.ospinternational.sm.smpa.api.parameter.media.SmpamedArchivoCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.media.CrearArchivoParameter;
import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;
import com.ospinternational.sm.json.common.JsonUtil;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.config.multitenant.async.TenantContext;
import com.ospinternational.sm.core.business.common.SmBaseCoreBusiness;
import com.ospinternational.sm.api.util.ResponseValues;
import com.ospinternational.sm.api.response.manager.SmDataSetResponse;
import com.ospinternational.sm.api.response.SmFileDataResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.response.DataListResponse;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.parameter.manager.SmDataSetParameter;
import com.ospinternational.sm.api.parameter.manager.ManagerParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmUploadFileParameter;
import com.ospinternational.sm.api.parameter.SmDownloadFileParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.enums.manager.ManagerSetOptions;
import com.ospinternational.sm.api.enums.manager.ManagerGetOptions;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.SmFileSystemMng;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.io.File;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Component("mediaCoreBusiness")
@EnableAsync
public class MediaCoreBusinessImpl extends SmBaseCoreBusiness implements MediaCoreBusiness {
	
	@Autowired
	private MediaService mediaService;	
	
	@Autowired
	private MediaCoreConfig mediaCoreConfig;	
	
	@Autowired
	private SpringLiquibase liquibase;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private final String FILE_SYSTEM_OPTION = "media";

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Archivo
	 * ******************************************************************* */

	@Autowired
	private SmpamedArchivoRepository archivoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpamedArchivoApi> findArchivo(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findArchivo: %s", parameter));
		
		SmpamedArchivo archivo = mediaService.getArchivoById(parameter.getData());		
		SmpamedArchivoApi value = MediaModelApiUtil.bindSmpamedArchivoDb2Api(archivo);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countArchivo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countArchivo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = mediaService.countArchivo(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpamedArchivoApi> findEntriesArchivo(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesArchivo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpamedArchivo> list = mediaService.findEntriesArchivo(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpamedArchivoApi> listApi = new ArrayList<>();
		for (SmpamedArchivo itemDb : list) {
			SmpamedArchivoApi itemApi = MediaModelApiUtil.bindSmpamedArchivoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(mediaService.canDeleteArchivo(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveArchivo(DataParameter<SmpamedArchivoApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveArchivo: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Archivo: ***


		SmpamedArchivo archivo = MediaModelApiUtil.bindSmpamedArchivoApi2Db(parameter.getData());
		mediaService.saveArchivo(archivo);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(archivo.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteArchivo(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteArchivo: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		mediaService.deleteArchivo(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createArchivo(SmpamedArchivoCreateParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("createArchivo: %s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Archivo: ***

		SmFileSystemMng smFileSystemMng = new SmFileSystemMng(mediaCoreConfig.getRutaBaseArchivos(),FILE_SYSTEM_OPTION, parameter.getHeader().getTenantId());
		
		if(parameter.getCodigo() == null) {
			parameter.setCodigo(smFileSystemMng.getTempKey());
		}

		Long id = mediaService.createArchivo(
			parameter.getNombre()
			, parameter.getCodigo()
			, parameter.getTipo()
			, parameter.getPublico()
			, parameter.getDescripcion()
			, parameter.getUsuario()
		);
		return new IdResponse(id, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}
	@Override
	public CreateItemDataResponse crearArchivo(CrearArchivoParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("crearArchivo:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_crearArchivo: ***
		
		SmFileSystemMng smFileSystemMng = new SmFileSystemMng(mediaCoreConfig.getRutaBaseArchivos(),FILE_SYSTEM_OPTION, parameter.getHeader().getTenantId());
		
		if(parameter.getCodigo() == null) {
			parameter.setCodigo(smFileSystemMng.getTempKey());
		}

		Long id = mediaService.createArchivo(
			parameter.getNombre()
			, parameter.getCodigo()
			, parameter.getTipo()
			, parameter.getPublico()
			, parameter.getDescripcion()
			, parameter.getUsuario()
		);		
		
		SmpamedArchivo archivo = archivoRepository.findOne(id);

		CreateItemData data= new CreateItemData();
		data.setSuccess(true);
		data.setId(archivo.getId());
		data.setCode(archivo.getCodigo());
		data.setMsg(null);
		
		return new CreateItemDataResponse(data, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmBaseResponse cargaArchivo(SmUploadFileParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("cargaArchivo:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_cargaArchivo: ***
		
		SmpamedArchivo archivo = parameter.getOption().equals("id") ? archivoRepository.findOne( Long.valueOf( parameter.getId() ) )
				: archivoRepository.findByCodigo( parameter.getId() );
			

		if(archivo.getNombre()==null) {
			File f = new File(parameter.getFileList().get(0).getFilePath());
			archivo.setRuta(f.getName());
		}
		
		mediaService.saveArchivo(archivo);		

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	// R-13 (seguridad): evita path traversal confinando la ruta resuelta a la base configurada.
	private void validarRutaDentroDeBase(Path objetivo) throws SmException {
		try {
			String base = new File(mediaCoreConfig.getRutaBaseArchivos()).getCanonicalPath();
			String canon = objetivo.toFile().getCanonicalPath();
			if(!canon.equals(base) && !canon.startsWith(base + File.separator)) {
				logger.warn("R-13: ruta fuera de la base rechazada: " + canon);
				throw new SmException(SmExceptionCodes.FILE_PERM_FAIL);
			}
		} catch (java.io.IOException e) {
			throw new SmException(SmExceptionCodes.INTERNAL_ERROR, "Error validando ruta de archivo");
		}
	}
	@Override
	public SmFileData getSmFileData(MultipartFile uploadedFile, SmUploadFileParameter parameter) throws SmException, Exception {
		if(logger.isDebugEnabled())logger.debug(String.format("getSmFileData: %s", parameter));
		
    	SmFileData smFileData = new SmFileData();
    	smFileData.setFileNameOriginal(uploadedFile.getOriginalFilename());
    	smFileData.setContentType(uploadedFile.getContentType());
    	smFileData.setSize(uploadedFile.getSize());	
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getSmFileDatacargaArchivo: ***
    	
		SmpamedArchivo archivo = null;
		if(parameter.getOption().equals("id")) {
			archivo = archivoRepository.findOne(Long.valueOf(parameter.getId().trim()));
		}else if(parameter.getOption().equals("cod")) {
			archivo = archivoRepository.findByCodigo(parameter.getId());
		}else {
			logger.warn("Invalid option:"+parameter.getOption());
		}
    	
    	if(archivo == null) {
    		throw new SmException(SmExceptionCodes.DATA_NOT_FOUND);
    	}  
    	
    	SmFileSystemMng smFileSystemMng = new SmFileSystemMng(mediaCoreConfig.getRutaBaseArchivos(), FILE_SYSTEM_OPTION, parameter.getHeader().getTenantId());
		String internalName=archivo.getCodigo();
		if(internalName==null) {
			internalName = smFileSystemMng.getTempKey();
		}    	
		
		Path dirPath = smFileSystemMng.getSmFinalFilePath(internalName);
		validarRutaDentroDeBase(dirPath);
    	smFileData.setFilePath(dirPath.toString());		        	

		return smFileData;

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}
	@Override
	public SmFileDataResponse descargaArchivo(SmDownloadFileParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("descargaArchivo:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_descargaArchivo: ***

		SmpamedArchivo archivo = null;
		if(parameter.getOption().equals("id")) {
			archivo = archivoRepository.findOne(Long.valueOf(parameter.getId().trim()));
		}else if(parameter.getOption().equals("cod")) {
			archivo = archivoRepository.findByCodigo(parameter.getId());
		}else {
			logger.warn("Invalid option:"+parameter.getOption());
		}
    	
    	if(archivo == null) {
    		throw new SmException(SmExceptionCodes.DATA_NOT_FOUND);
    	}
		
		SmFileSystemMng smFileSystemMng = new SmFileSystemMng(mediaCoreConfig.getRutaBaseArchivos(),FILE_SYSTEM_OPTION, parameter.getHeader().getTenantId());
		Path dirPath = smFileSystemMng.getSmFinalFilePath(archivo.getCodigo());
		validarRutaDentroDeBase(dirPath);
		
    	SmFileData smFileData = new SmFileData();
    	smFileData.setFilePath(dirPath.toString());
    	smFileData.setFileNameOriginal(archivo.getNombre());
	
		return new SmFileDataResponse(smFileData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmFileDataResponse descargaArchivoPublico(SmDownloadFileParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("descargaArchivoPublico:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_descargaArchivoPublico: ***
		
		SmpamedArchivo archivo = null;
		if(parameter.getOption().equals("id")) {
			archivo = archivoRepository.findOne(Long.valueOf(parameter.getId().trim()));
		}else if(parameter.getOption().equals("cod")) {
			archivo = archivoRepository.findByCodigo(parameter.getId());
		}else {
			logger.warn("Invalid option:"+parameter.getOption());
		}
    	
    	if(archivo == null) {
    		throw new SmException(SmExceptionCodes.DATA_NOT_FOUND);
    	}
    	
    	//si no es publico no lo descarga, error
    	if(!archivo.getPublico()) {
    		throw new SmException(SmExceptionCodes.FILE_PERM_FAIL);
    	}    	
		
		SmFileSystemMng smFileSystemMng = new SmFileSystemMng(mediaCoreConfig.getRutaBaseArchivos(),FILE_SYSTEM_OPTION, parameter.getHeader().getTenantId());
		Path dirPath = smFileSystemMng.getSmFinalFilePath(archivo.getCodigo());
		validarRutaDentroDeBase(dirPath);
		
    	SmFileData smFileData = new SmFileData();
    	smFileData.setFilePath(dirPath.toString());
    	smFileData.setFileNameOriginal(archivo.getNombre());
	
		return new SmFileDataResponse(smFileData, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	@Async
	@Override
	public SmBaseResponse loadInitData(StringParameter parameter)  throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("loadInitData: %s", parameter));	
		
		if(Boolean.FALSE.equals(mediaCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadInitData: ***

		//TODO
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Async
	@Override
	public SmBaseResponse processTask(StringParameter parameter) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("processTask: %s", parameter));
				
		if(Boolean.FALSE.equals(mediaCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:processTask: ***

		//TODO
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Override
	public SmDataSetResponse saveEtlData(SmDataSetParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveEtlData: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:sendSmDataSet: ***

		//TODO
		return new SmDataSetResponse(null, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Override
	public SmBaseResponse updateSchema(StringParameter parameter) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("updateSchema:%s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:updateSchema1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		liquibase.setShouldRun(true);
		try {
			//Se reemplazan las variables
			
			Map<String, String> parameters = new HashMap<>();
			parameters.put("smAuthor", parameter.getHeader().getSource());
			parameters.put("smId", parameter.getHeader().getApiTraceId());
			parameters.put("smSchema", parameter.getHeader().getTenantId()); 
			
			liquibase.setChangeLogParameters(parameters);
			
			liquibase.afterPropertiesSet();
		} catch (LiquibaseException e) {
			logger.error(String.format("Error updateSchema:%s", e));
			String failedSchema = "sm";
			if(parameter.getHeader() != null)
				failedSchema = parameter.getHeader().getTenantId();			
			throw new SmException(SmExceptionCodes.DATA_ERROR, "Fail Update of schema " + failedSchema + ":"+e);
		}
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());


	}
	@Override
	public String smManagerGet(String option) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("smManagerGet: %s", option));
		
		Map<String, Object> map = new LinkedHashMap<>();
		
		if(ManagerGetOptions.CONFIG.name().equals(option)) {			
			map.put("coreName", mediaCoreConfig.getCoreName());
			map.put("coreVersion", mediaCoreConfig.getCoreVersion());
			map.put("loadTestData", mediaCoreConfig.getLoadTestData());
			map.put("systemUserId", mediaCoreConfig.getSystemUserId());
			map.put("systemUserName", mediaCoreConfig.getSystemUserName());
			map.put("multitenantMode", mediaCoreConfig.getMultiTenantMode());			
			map.put("tenantId", mediaCoreConfig.getTenantId());
			map.put("tenantSmForced", mediaCoreConfig.getTenantSmForced());	
		}else
		if(ManagerGetOptions.STATUS.name().equals(option)) {			
			map.put("coreName", mediaCoreConfig.getCoreName());
			map.put("enable", mediaCoreConfig.getCoreEnable());
			map.put("dataRepoEnable", mediaCoreConfig.getDatarepoEnable());	
		}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerGet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return JsonUtil.mapObjects2Json(map);
	}

	@Override
	public void smManagerSet(ManagerParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("smManagerSet: %s", parameter));

		if(ManagerSetOptions.SET_VAL.name().equals(parameter.getAction())) {				
			mediaCoreConfig.setMultiTenantMode(Boolean.valueOf(parameter.getParameters().getOrDefault("multiTenantMode", mediaCoreConfig.getMultiTenantMode().toString())));		
			mediaCoreConfig.setTenantId(parameter.getParameters().getOrDefault("tenantId", mediaCoreConfig.getTenantId()));
			mediaCoreConfig.setTenantSmForced(Boolean.valueOf(parameter.getParameters().getOrDefault("tenantSmForced", mediaCoreConfig.getTenantSmForced().toString())));
			mediaCoreConfig.setSystemUserName(parameter.getParameters().getOrDefault("systemUserName", mediaCoreConfig.getSystemUserName()));
			mediaCoreConfig.setSystemUserId(Long.valueOf(parameter.getParameters().getOrDefault("systemUserId", mediaCoreConfig.getSystemUserId().toString())));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerSet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		}

	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:endBussinesImpl: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
