package com.ospinternational.sm.smpa.core.controller;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.http.HttpHeaders;
import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import javax.servlet.http.HttpServletRequest;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;
import java.io.IOException;
import java.io.File;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import com.ospinternational.sm.smpa.core.config.MediaCoreConfig;
import com.ospinternational.sm.smpa.core.business.MediaCoreBusiness;
import com.ospinternational.sm.smpa.api.parameter.media.SmpamedArchivoCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.media.CrearArchivoParameter;
import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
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
import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.SmFileSystemMng;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.util.string.SmStringUtils;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Controlador REST del Microservicio
 * @author OSP International
 *
 */
@RestController
@OpenAPIDefinition(info = @Info(title="smpa-media-core", description="Almacenamiento de archivos", version="1.1.0"))
public class MediaController extends SmBaseController {
	
	@Autowired
	private MediaCoreConfig mediaCoreConfig;
	
	@Autowired
	private MediaCoreBusiness mediaCoreBusiness;
	
	@Autowired
	private SmCoreSecurityBusiness smCoreSecurityBusiness;


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Archivo
	 * ******************************************************************* */
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Busca por id registro Archivo")
	@PostMapping(value="/findArchivo")
    public DataResponse<SmpamedArchivoApi> findArchivo(@RequestBody LongParameter parameter) {
    	 logger.info("findArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "findArchivo", parameter);
			return mediaCoreBusiness.findArchivo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @Operation(summary = "Cuenta registros segun filtros de Archivo")
    @PostMapping(value="/countArchivo")
    public CountResponse countArchivo(@RequestBody ListPageParameter parameter) {
    	 logger.info("countArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "countArchivo", parameter);
			return mediaCoreBusiness.countArchivo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Operation(summary = "Consulta registros usando paginacion y lista de filtros Archivo")
    @PostMapping(value="/findEntriesArchivo")
    public DataListResponse<SmpamedArchivoApi> findEntriesArchivo(@RequestBody ListPageParameter parameter) {
    	 logger.info("findEntriesArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "findEntriesArchivo", parameter);
			return mediaCoreBusiness.findEntriesArchivo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

	@Operation(summary = "Crea/actualiza registro Archivo")
    @PostMapping(value="/saveArchivo")
    public IdResponse saveArchivo(@RequestBody DataParameter<SmpamedArchivoApi> parameter) {
    	 logger.info("saveArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "saveArchivo", parameter);
			return mediaCoreBusiness.saveArchivo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

	@Operation(summary = "Elimina registro Archivo")
    @PostMapping(value="/deleteArchivo")
    public SmBaseResponse deleteArchivo(@RequestBody LongParameter parameter) {
    	 logger.info("deleteArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "deleteArchivo", parameter);
			return mediaCoreBusiness.deleteArchivo(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Archivo
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @Operation(summary = "Crea registro Archivo")
    @PostMapping(value="/createArchivo")
    public IdResponse createArchivo(@RequestBody SmpamedArchivoCreateParameter parameter) {
    	 logger.info("createArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "createArchivo", parameter);
			return mediaCoreBusiness.createArchivo(parameter);
		} catch (SmException e) {
						logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
						logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @Operation(summary = "Crea un registro de un archivo")
    @PostMapping(value="/crearArchivo")
    public CreateItemDataResponse crearArchivo(@RequestBody CrearArchivoParameter parameter) {
    	 logger.info("crearArchivo:");
    	
		try {

			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "crearArchivo", parameter);
			return mediaCoreBusiness.crearArchivo(parameter);	
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
	@PostMapping(value="/cargaArchivo")
    public SmBaseResponse cargaArchivo(@RequestParam("uploadingFiles") MultipartFile[] uploadingFiles,
    		@RequestParam(value = "option", required = false) String option,
    		@RequestParam(value = "id", required = false) String id,
    		@RequestParam(value = "path", required = false) String path,  
    		@RequestParam(value = "source", required = false) String source,
    		@RequestParam(value = "userId", required = false) Long userId,
    		@RequestParam(value = "tenantId", required = false) String tenantId,
    		@RequestParam(value = "apiTraceId", required = false) String apiTraceId
    		) {
    	if(logger.isInfoEnabled())logger.info(String.format("cargaArchivo:%s:%s", option, id));
    	
    	SmUploadFileParameter parameter = new SmUploadFileParameter();
		try {		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:function_init_cargaArchivo: ***
			
			option = SmStringUtils.cleanOnlyBasicChars(option);
			id = SmStringUtils.cleanOnlyBasicChars(id);				

//*** SM-APPBUILDER:USER-CONTENT:END ***

			
			ApiHeader header= new ApiHeader(source, userId, tenantId);
			header.setApiTraceId(apiTraceId);
			parameter.setHeader(header);
			parameter.setOption(option);
			parameter.setId(id);

			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "cargaArchivo", parameter);
			
			List<SmFileData> fileList = new ArrayList<>();
	        for(MultipartFile uploadedFile : uploadingFiles) {        	
	        	SmFileData smFileData = mediaCoreBusiness.getSmFileData(uploadedFile, parameter);     		            
				File file = new File(smFileData.getFilePath());
	            uploadedFile.transferTo(file);
	            fileList.add(smFileData);
	        }		
	        parameter.setFileList(fileList);			
			return mediaCoreBusiness.cargaArchivo(parameter);
								
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @GetMapping(value="/descargaArchivo/{option}/{id}")
    public ResponseEntity<Resource> descargaArchivo(HttpServletRequest request,
    		@PathVariable(name = "option", required = false) String option,
    		@PathVariable(name = "id", required = false) String id,
    		@RequestParam(value = "path", required = false) String path,  
    		@RequestParam(value = "tenantId", required = false) String tenantId,    		
    		@RequestParam(value = "source", required = false) String source,
    		@RequestParam(value = "userId", required = false) Long userId,
    		@RequestParam(value = "apiTraceId", required = false) String apiTraceId    		    		
    	) {
    	if(logger.isInfoEnabled())logger.info(String.format("descargaArchivo:%s:%s", option, id));
    	  	
    	Resource resource = null;
    	String contentType = null;
    	SmDownloadFileParameter parameter = new SmDownloadFileParameter();
    	SmFileData smFileData = null;
    	try {		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:function_init_descargaArchivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		
			ApiHeader header= new ApiHeader(source, userId, tenantId);
			header.setApiTraceId(apiTraceId);
			parameter.setHeader(header);
			parameter.setOption(option);
			parameter.setId(id);

			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "descargaArchivo", parameter);
			
			SmFileSystemMng smFileSystemMng = new SmFileSystemMng();	 
			
			smFileData = mediaCoreBusiness.descargaArchivo(parameter).getData();
			if(logger.isDebugEnabled())logger.debug(String.format("smFileData=%s", smFileData));
			    	   	
	    	resource = smFileSystemMng.loadFileAsResource(smFileData.getFilePath());	    	    	
			if (resource != null) {
				// Try to determine file's content type
				try {
					contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
				} catch (IOException ex) {
					logger.warn("Could not determine file type.");
				}

				// Fallback to the default content type if type could not be determined
				if (contentType == null) {
					contentType = "application/octet-stream";
				}
			}else {
				if(logger.isErrorEnabled())logger.error(String.format("La fuente del archivo se no encuentra. resource %s", resource));
				return ResponseEntity.notFound()
						.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
						.build();
			}
    				

    	} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return ResponseEntity.notFound()
					.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
					.build();
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return ResponseEntity.notFound()
					.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
					.build();
		}
    	
		return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + smFileData.getFileNameOriginal() + "\"")
				.body(resource);    	
    }     
	
    @GetMapping(value="/public/descargaArchivoPublico/{option}/{id}")
    public ResponseEntity<Resource> descargaArchivoPublico(HttpServletRequest request,
    		@PathVariable(name = "option", required = false) String option,
    		@PathVariable(name = "id", required = false) String id,
    		@RequestParam(value = "path", required = false) String path,  
    		@RequestParam(value = "tenantId", required = false) String tenantId,    		
    		@RequestParam(value = "source", required = false) String source,
    		@RequestParam(value = "userId", required = false) Long userId,
    		@RequestParam(value = "apiTraceId", required = false) String apiTraceId    		    		
    	) {
    	if(logger.isInfoEnabled())logger.info(String.format("descargaArchivoPublico:%s:%s", option, id));
    	  	
    	Resource resource = null;
    	String contentType = null;
    	SmDownloadFileParameter parameter = new SmDownloadFileParameter();
    	SmFileData smFileData = null;
    	try {		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:function_init_descargaArchivoPublico: ***
    		
    		if(source==null)source = "pub";
    		if(userId==null)userId = 1L;
    		if(tenantId==null)tenantId = "sm";

//*** SM-APPBUILDER:USER-CONTENT:END ***

		
			ApiHeader header= new ApiHeader(source, userId, tenantId);
			header.setApiTraceId(apiTraceId);
			parameter.setHeader(header);
			parameter.setOption(option);
			parameter.setId(id);

			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "descargaArchivoPublico", parameter);
			
			SmFileSystemMng smFileSystemMng = new SmFileSystemMng();	 
			
			smFileData = mediaCoreBusiness.descargaArchivoPublico(parameter).getData();
			if(logger.isDebugEnabled())logger.debug(String.format("smFileData=%s", smFileData));
			    	   	
	    	resource = smFileSystemMng.loadFileAsResource(smFileData.getFilePath());	    	    	
			if (resource != null) {
				// Try to determine file's content type
				try {
					contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
				} catch (IOException ex) {
					logger.warn("Could not determine file type.");
				}

				// Fallback to the default content type if type could not be determined
				if (contentType == null) {
					contentType = "application/octet-stream";
				}
			}else {
				if(logger.isErrorEnabled())logger.error(String.format("La fuente del archivo se no encuentra. resource %s", resource));
				return ResponseEntity.notFound()
						.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
						.build();
			}
    				

    	} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return ResponseEntity.notFound()
					.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
					.build();
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return ResponseEntity.notFound()
					.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
					.build();
		}
    	
		return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + smFileData.getFileNameOriginal() + "\"")
				.body(resource);    	
    }     
	
 
    /**
     * Recibe un set de datos. Usado para cargas masivas
     * @param parameter
     * @return
     */ 
    @Operation(summary = "Recibe un set de datos. Usado para cargas masivas")
    @PostMapping(value="/saveEtlData")
    public SmDataSetResponse saveEtlData(@RequestBody SmDataSetParameter parameter) {
    	 logger.info("saveEtlData:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "saveEtlData", parameter);
			return mediaCoreBusiness.saveEtlData(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmDataSetResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmDataSetResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }
  
    
    /**
     * Crea y actualiza un esquema en base de datos por demanda.
     * @param parameter
     * @return
     */
	@Operation(summary = "Crea y actualiza un esquema en base de datos por demanda.")     
    @PostMapping(value="/updateSchema")  
    public SmBaseResponse updateSchema(@RequestBody StringParameter parameter) {
    	 logger.info("updateSchema:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "updateSchema", parameter);
			return mediaCoreBusiness.updateSchema(parameter);
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse( ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    /**
     * Url publica que sirve de health check del microservicio
     * @param option cambia la informacion retornada d=(default), detail
     * @return
     */
	@Operation(summary = "Url publica que sirve de health check del microservicio")     
    @GetMapping(value="/public/smhealth")
    public Map<String, Object> smhealth(@RequestParam(value="option", defaultValue="d") String option) {
    	Map<String, Object> map = new HashMap<>();
    	
    	if(option.equals("d")) {
    		map.put("enable", mediaCoreConfig.getCoreEnable());
    	}else if(option.equals("detail")) {
        	map.put("name", mediaCoreConfig.getCoreName());
        	map.put("version", mediaCoreConfig.getCoreVersion());
        	map.put("enable", mediaCoreConfig.getCoreEnable());   		
    	}
    	return map;   	
    }   

	/**
	 * Consulta informacion de gestion del Microservicio
	 * @param option OPcion o comando de gestion. Es un parametro GET
	 * @return Respuesta tipo String. No esta limitado a una respuesta especifica
	 */
	@Operation(summary = "Consulta informacion de gestion del Microservicio")
    @GetMapping(value="/smManagerGet")
    public String smManagerGet(@RequestParam(value="option", defaultValue="INFO") String option) {
    	 logger.info("smManagerGet:");

    	try {	    	
	    	if(ManagerGetOptions.INFO.name().equals(option)){
	    		return super.info(mediaCoreConfig.getCoreName(), mediaCoreConfig.getCoreVersion()); 
	    	}else   	
	    	if(ManagerGetOptions.ENABLED.name().equals(option)){
	    		return mediaCoreConfig.getCoreEnable().toString(); 
	    	}else {
	    		return mediaCoreBusiness.smManagerGet(option); 	
	    	}
		} catch (Exception e) {
			logger.error(String.format("Error smManagerGet:%s",e));
			return "ERROR:"+e.getMessage();
		}       	 	
    } 
    
    /**
     * Ejecuta acciones de gestion del Microservicio
     * @param parameter
     * @return Json de respuesta tipo API
     */
	@Operation(summary = "Ejecuta acciones de gestion del Microservicio ENABLE,DISABLE")     
    @PostMapping(value="/smManagerSet")
    public SmBaseResponse smManagerSet(@RequestBody ManagerParameter parameter) {
    	 logger.info("smManagerSet:");
    	
    	try{   
        	if(ManagerSetOptions.ENABLE.name().equals(parameter.getAction())){
        		mediaCoreConfig.setCoreEnable(true);
        	}else
        		if(ManagerSetOptions.DISABLE.name().equals(parameter.getAction())){
        		mediaCoreConfig.setCoreEnable(false);
        	}else { 
        		mediaCoreBusiness.smManagerSet(parameter);
        	}
        	return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    /**
     * Crea datos iniciales o por defecto
     * @param parameter
     * @return
     */
	@Operation(summary = "Crea datos iniciales o por defecto")     
    @PostMapping(value="/loadInitData")  
    public SmBaseResponse loadInitData(@RequestBody StringParameter parameter) {
    	 logger.info("loadInitData:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "loadInitData", parameter);
			mediaCoreBusiness.loadInitData(parameter);
			return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse( ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }       
    
    /**
     * Proceso o tarea automatica. El metodo se ejecuta de manera asincrona
     * @param parameter
     * @return
     */
	@Operation(summary = "Proceso o tarea automatica. El metodo se ejecuta de manera asincrona")     
    @PostMapping(value="/processTask")  
    public SmBaseResponse processTask(@RequestBody StringParameter parameter) {
    	 logger.info("processTask:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "processTask", parameter);
			mediaCoreBusiness.processTask(parameter);
			return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new SmBaseResponse( ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }
    
	/*
	 * ********************************************************************************************
	 * Metodos privados comunes
	 * ********************************************************************************************
	 */	    
    
    /**
     * Verifica que el CORE este habilitado
     * @throws SmException
     */
    private void checkCoreEnabled() throws SmException{
    	if(Boolean.FALSE.equals(mediaCoreConfig.getCoreEnable())){
    		 logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
