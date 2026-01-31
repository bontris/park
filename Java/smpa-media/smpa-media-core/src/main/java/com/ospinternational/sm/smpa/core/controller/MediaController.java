package com.ospinternational.sm.smpa.core.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.multipart.MultipartFile;
import com.ospinternational.sm.api.data.ApiHeader;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.SmFileSystemMng;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.io.File;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import com.ospinternational.sm.api.enums.manager.ManagerGetOptions;
import com.ospinternational.sm.api.enums.manager.ManagerSetOptions;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.data.list.FilterCondition;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.manager.ManagerParameter;
import com.ospinternational.sm.api.response.IntegerResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.response.DataListResponse;
import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.parameter.manager.SmDataSetParameter;
import com.ospinternational.sm.api.response.manager.SmDataSetResponse;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.response.ValidationFieldResponse;
import com.ospinternational.sm.api.util.ResponseValues;
import com.ospinternational.sm.smpa.core.business.MediaCoreBusiness;
import com.ospinternational.sm.smpa.api.util.media.MediaModelApiUtil;
import com.ospinternational.sm.smpa.core.config.MediaCoreConfig;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.smpa.api.defaults.enums.media.FilterMediaApi;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionBooleanEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEnumTypeEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionNumberEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionWithoutValues;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;
import com.ospinternational.sm.smpa.api.response.media.SmpamedArchivoResponse;
import com.ospinternational.sm.smpa.api.response.media.SmpamedArchivoListResponse;
import com.ospinternational.sm.smpa.api.parameter.media.SmpamedArchivoCreateParameter;

import com.ospinternational.sm.smpa.api.parameter.media.CrearArchivoParameter;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.api.parameter.SmUploadFileParameter;
import com.ospinternational.sm.api.parameter.SmDownloadFileParameter;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.api.response.SmFileDataResponse;
import com.ospinternational.sm.api.parameter.SmDownloadFileParameter;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.api.response.SmFileDataResponse;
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
	@RequestMapping("/findArchivo")
    public DataResponse<SmpamedArchivoApi> findArchivo(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("findArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "findArchivo", parameter);
			return mediaCoreBusiness.findArchivo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @RequestMapping("/countArchivo")
    public CountResponse countArchivo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("countArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "countArchivo", parameter);
			return mediaCoreBusiness.countArchivo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CountResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CountResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }    
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @RequestMapping("/findEntriesArchivo")
    public DataListResponse<SmpamedArchivoApi> findEntriesArchivo(@RequestBody ListPageParameter parameter) {
    	if(isInfo) logger.info("findEntriesArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "findEntriesArchivo", parameter);
			return mediaCoreBusiness.findEntriesArchivo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new DataListResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new DataListResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }

    @RequestMapping("/saveArchivo")
    public IdResponse saveArchivo(@RequestBody DataParameter<SmpamedArchivoApi> parameter) {
    	if(isInfo) logger.info("saveArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "create", parameter);
			return mediaCoreBusiness.saveArchivo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    

    @RequestMapping("/deleteArchivo")
    public SmBaseResponse deleteArchivo(@RequestBody LongParameter parameter) {
    	if(isInfo) logger.info("deleteArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "deleteArchivo", parameter);
			return mediaCoreBusiness.deleteArchivo(parameter);
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 

    /**
     * Crea registro Archivo
     * @param parameter Parametros para realizar el metodo
     * @return Respuesta API que incluye la respuesta mas los datos de error
     */
    @RequestMapping("/createArchivo")
    public IdResponse createArchivo(@RequestBody SmpamedArchivoCreateParameter parameter) {
    	if(isInfo) logger.info("createArchivo:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "createArchivo", parameter);
			return mediaCoreBusiness.createArchivo(parameter);
		} catch (SmException e) {
			logger.warn("SmException: " + parameter + e);
			return new IdResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception: " + parameter, e);
			return new IdResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/crearArchivo")
    public CreateItemDataResponse crearArchivo(@RequestBody CrearArchivoParameter parameter) {
    	if(isInfo) logger.info("crearArchivo:");
    	
		try {

			validateParameterHeader(parameter, mediaCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "crearArchivo", parameter);
			return mediaCoreBusiness.crearArchivo(parameter);	
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new CreateItemDataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new CreateItemDataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
	@RequestMapping("/cargaArchivo")
    public SmBaseResponse cargaArchivo(@RequestParam("uploadingFiles") MultipartFile[] uploadingFiles,
    		@RequestParam(value = "option", required = false) String option,
    		@RequestParam(value = "id", required = false) String id,
    		@RequestParam(value = "path", required = false) String path,  
    		@RequestParam(value = "source", required = false) String source,
    		@RequestParam(value = "userId", required = false) Long userId,
    		@RequestParam(value = "tenantId", required = false) String tenantId,
    		@RequestParam(value = "apiTraceId", required = false) String apiTraceId
    		) {
    	if(isInfo) logger.info("cargaArchivo:"+option+":"+id);
    	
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
			
			List<SmFileData> fileList = new ArrayList<SmFileData>();
	        for(MultipartFile uploadedFile : uploadingFiles) {        	
	        	SmFileData smFileData = mediaCoreBusiness.getSmFileData(uploadedFile, parameter);     		            
				File file = new File(smFileData.getFilePath());
	            uploadedFile.transferTo(file);
	            fileList.add(smFileData);
	        }		
	        parameter.setFileList(fileList);			
			return mediaCoreBusiness.cargaArchivo(parameter);
								
		} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
	
    @RequestMapping("/descargaArchivo/{option}/{id}")
    public ResponseEntity<Resource> descargaArchivo(HttpServletRequest request,
    		@PathVariable(name = "option", required = false) String option,
    		@PathVariable(name = "id", required = false) String id,
    		@RequestParam(value = "path", required = false) String path,  
    		@RequestParam(value = "tenantId", required = false) String tenantId,    		
    		@RequestParam(value = "source", required = false) String source,
    		@RequestParam(value = "userId", required = false) Long userId,
    		@RequestParam(value = "apiTraceId", required = false) String apiTraceId    		    		
    	) {
    	if(isInfo) logger.info("descargaArchivo:"+option+":"+id);
    	  	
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
			
			smFileData = mediaCoreBusiness.descargaArchivo(parameter).getData();
			logger.debug("smFileData="+smFileData);
	    	SmFileSystemMng smFileSystemMng = new SmFileSystemMng();	    	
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
				logger.error("La fuente del archivo se no encuentra. resource " + resource);
				return ResponseEntity.notFound()
						.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
						.build();
			}
    				

    	} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return ResponseEntity.notFound()
					.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
					.build();
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return ResponseEntity.notFound()
					.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
					.build();
		}
    	
		return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + smFileData.getFileNameOriginal() + "\"")
				.body(resource);    	
    }     
	
    @RequestMapping("/public/descargaArchivoPublico/{option}/{id}")
    public ResponseEntity<Resource> descargaArchivoPublico(HttpServletRequest request,
    		@PathVariable(name = "option", required = false) String option,
    		@PathVariable(name = "id", required = false) String id,
    		@RequestParam(value = "path", required = false) String path,  
    		@RequestParam(value = "tenantId", required = false) String tenantId,    		
    		@RequestParam(value = "source", required = false) String source,
    		@RequestParam(value = "userId", required = false) Long userId,
    		@RequestParam(value = "apiTraceId", required = false) String apiTraceId    		    		
    	) {
    	if(isInfo) logger.info("descargaArchivoPublico:"+option+":"+id);
    	  	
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
			
			smFileData = mediaCoreBusiness.descargaArchivoPublico(parameter).getData();
			logger.debug("smFileData="+smFileData);
	    	SmFileSystemMng smFileSystemMng = new SmFileSystemMng();	    	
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
				logger.error("La fuente del archivo se no encuentra. resource " + resource);
				return ResponseEntity.notFound()
						.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
						.build();
			}
    				

    	} catch (SmException e) {
			logger.warn("SmException:" + parameter + ":" + e);
			return ResponseEntity.notFound()
					.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
					.build();
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return ResponseEntity.notFound()
					.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource + "\"")
					.build();
		}
    	
		return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + smFileData.getFileNameOriginal() + "\"")
				.body(resource);    	
    }     
	

    /**
     * Consulta RestFULL de entidades (findEntries) para cualquier entidad
     */
    @RequestMapping(value="/query", method= {RequestMethod.POST, RequestMethod.GET})  
    public Object query(
    		@RequestParam(required=true) String entity, 
    		@RequestParam(required=false, defaultValue="0") Integer page,
    		@RequestParam(required=false, defaultValue="100") Integer pageSize,
    		@RequestParam(required=false, defaultValue="id") String sort,
    		@RequestParam(required=false, defaultValue="ASC") String sortOrder,
			@RequestParam(required=false) String descripcion,
			@RequestParam(required=false) String codigo,
			@RequestParam(required=false) String tipo,
			@RequestParam(required=false) String ruta,
			@RequestParam(required=false) String creacion,
			@RequestParam(required=false) String usuario,
			@RequestParam(required=false) String nombre,
			@RequestParam(required=false) String publico,
    		@RequestParam(required=false, defaultValue="sm") String tenantId
    		) {
    		if(isInfo) logger.info("query:"+entity);
    		
    		ApiHeader header= new ApiHeader(mediaCoreConfig.getCoreName(), mediaCoreConfig.getSystemUserId(), tenantId);
    		
    		String sortField[] = new String[1]; 
    		sortField[0] = sort;   		
    		int offset=pageSize*page;
    		if(!sortOrder.equals("ASC")) sortOrder = "DESC"; //Controla envio de valor invalido
			SmPagination pagination=new SmPagination(offset, pageSize, page, sortField, sortOrder);
			ListPageParameter parameter= new ListPageParameter(pagination, header);
			parameter.setFastQuery(true);
			List<FilterItem> filterList = new ArrayList<FilterItem>();
			parameter.setFilterList(filterList);
			
			try {
		if(entity.equals("Archivo")){
			 if(nombre != null) {
				 if(nombre.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.ARCHIVO_NOMBRE, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.ARCHIVO_NOMBRE, nombre, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(codigo != null) {
				 if(codigo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.ARCHIVO_CODIGO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.ARCHIVO_CODIGO, codigo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(tipo != null) {
				 if(tipo.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.ARCHIVO_TIPO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.ARCHIVO_TIPO, tipo, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(publico != null) {
				 if(publico.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.ARCHIVO_PUBLICO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterMediaApi.ARCHIVO_PUBLICO, Boolean.valueOf(publico), FilterConditionBooleanEnum.FIRST_EQUAL));
			} 
			 if(descripcion != null) {
				 if(descripcion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.ARCHIVO_DESCRIPCION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.ARCHIVO_DESCRIPCION, descripcion, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(usuario != null) {
				 if(usuario.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.ARCHIVO_USUARIO, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.ARCHIVO_USUARIO, usuario, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(ruta != null) {
				 if(ruta.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.ARCHIVO_RUTA, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemString(FilterMediaApi.ARCHIVO_RUTA, ruta, FilterConditionStringEnum.FIRST_EQUAL));
			} 
			 if(creacion != null) {
				 String[] dates = creacion.split("-");
				 if(creacion.equals(NULL_FILTER)) filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterMediaApi.ARCHIVO_CREACION, FilterConditionWithoutValues.NONE));
				 else filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterMediaApi.ARCHIVO_CREACION, DateTimeUtils.parse(dates[0], DateTimeUtils.DATE_TIME_MIN_PATTERN), DateTimeUtils.parse(dates[1], DateTimeUtils.DATE_TIME_MIN_PATTERN)));
			} 
			return mediaCoreBusiness.findEntriesArchivo(parameter).getData();
		} else
				{
					logger.warn("Entity no valida:"+entity);				
				}
			} catch (SmException e) {
				logger.error("Error query findEntries:"+entity+":"+e);
			}			

    	return null;
    }

    /**
     * Consulta RestFULL de entidad por id (find) para cualquier entidad
     */
    @RequestMapping(value="/get", method= {RequestMethod.GET})  
    public ResponseEntity<Object> get(
    		@RequestParam(required=true) String entity, 
    		@RequestParam(required=false) Long id,
    		@RequestParam(required=false) String code, 
    		@RequestParam(required=false, defaultValue="false") Boolean getEmpty,       		
    		@RequestParam(required=false, defaultValue="sm") String tenantId
    		) {
    		if(isInfo) logger.info("query:"+entity);
    		
    		
    		if(getEmpty) {
    		
	
				if(entity.equals("Archivo")){
					return ResponseEntity.status(HttpStatus.OK).body(new SmpamedArchivoApi());
				} else
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Entity invalid:"+entity);
    		}
    		
    		try {
    			ApiHeader header= new ApiHeader(mediaCoreConfig.getCoreName(), mediaCoreConfig.getSystemUserId(), tenantId);
				LongParameter parameter=new LongParameter(id, header);
	
				if(entity.equals("Archivo")){
					if(code != null){
						ListPageParameter  listPageParameter= FindEntriesUtil.getDefaultListPageParameter(1, header);
						listPageParameter.getFilterList().add(FindEntriesUtil.getFilterItemString(FilterMediaApi.ARCHIVO_CODIGO, code, FilterConditionStringEnum.FIRST_EQUAL));
						DataListResponse<SmpamedArchivoApi> lr = mediaCoreBusiness.findEntriesArchivo(listPageParameter);
						if(lr.getData().size() > 0) return ResponseEntity.status(HttpStatus.OK).body(lr.getData().get(0));
						else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Code not found:"+code);
					}
					return ResponseEntity.status(HttpStatus.OK).body(mediaCoreBusiness.findArchivo(parameter).getData());
				} else
				{
					logger.warn("Entity no valido:"+entity);
					return ResponseEntity.status(HttpStatus.NOT_FOUND).body("invalid entity:"+entity);				
				}
			} catch (Exception e) {
				if(code != null) logger.error("Error query get code:"+code+":"+e);
				else logger.error("Error query get id:"+id+":"+e);
				
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("ERROR:"+e.getMessage());
			}			
	}    		

    /**
     * Guardado (save) RestFULL de entidad para cualquier entidad
     */
	@RequestMapping(value="/save")  
    public ResponseEntity<String> save(
    		@RequestBody Map<String, Object> map, 
    		@RequestParam(required=true) String entity,
    		@RequestParam(required=true) Long userId,
    		@RequestParam(required=false, defaultValue="sm") String tenantId
    		) {
    	if(isInfo) logger.info("save:"+entity);
    	

		try {
			ApiHeader header= new ApiHeader(mediaCoreConfig.getCoreName(), userId, tenantId);
    		
				if(entity.equals("Archivo")){
					SmpamedArchivoApi archivo = MediaModelApiUtil.bindSmpamedArchivoMap2Api(map);
					DataParameter<SmpamedArchivoApi> parameter = new DataParameter<SmpamedArchivoApi>();
					parameter.setHeader(header);
					parameter.setData(archivo);
					mediaCoreBusiness.saveArchivo(parameter);
				} else
				{
					return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Save OK");
				}
				
		} catch (Exception e) {
			logger.error("Error save entity:"+entity+":",e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error:"+e.getMessage());
		}			

    	return ResponseEntity.status(HttpStatus.OK).body("Save OK");
    }
	/**
	 * Consulta informacion de gestion del Microservicio
	 * @param option OPcion o comando de gestion. Es un parametro GET
	 * @return Respuesta tipo String. No esta limitado a una respuesta especifica
	 */
    @RequestMapping("/smManagerGet")
    public String smManagerGet(@RequestParam(value="option", defaultValue="INFO") String option) {
    	if(isInfo) logger.info("smManagerGet:");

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
			logger.error("Error smManagerGet:"+e);
			return "ERROR:"+e.getMessage();
		}       	 	
    }
    
    /**
     * Url publica que sirve de health check del microservicio
     * @param option cambia la informacion retornada d=(default), detail
     * @return
     */
    @RequestMapping("/public/smhealth")
    public Map<String, Object> smhealth(@RequestParam(value="option", defaultValue="d") String option) {
    	Map<String, Object> map = new HashMap<String, Object>();
    	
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
     * Ejecuta acciones de gestion del Microservicio
     * @param parameter
     * @return Json de respuesta tipo API
     */
    @RequestMapping("/smManagerSet")
    public SmBaseResponse smManagerSet(@RequestBody ManagerParameter parameter) {
    	if(isInfo) logger.info("smManagerSet:");
    	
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
			logger.warn("SmException:" + parameter + ":" + e);
			return new SmBaseResponse(ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception:" + parameter, e);
			return new SmBaseResponse(ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    } 
    
    
    /**
     * Crea y actualiza un esquema en base de datos por demanda.
     * @param parameter
     * @return
     */
    @RequestMapping("/updateSchema")  
    public SmBaseResponse updateSchema(@RequestBody StringParameter parameter) {
    	if(isInfo) logger.info("updateSchema:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "updateSchema", parameter);
			return mediaCoreBusiness.updateSchema(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmBaseResponse( ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }  
    
    /**
     * Crea datos iniciales o por defecto
     * @param parameter
     * @return
     */
    @RequestMapping("/loadInitData")  
    public SmBaseResponse loadInitData(@RequestBody StringParameter parameter) {
    	if(isInfo) logger.info("loadInitData:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "loadInitData", parameter);
			mediaCoreBusiness.loadInitData(parameter);
			return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmBaseResponse( ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }       
    
    
    /**
     * Recibe un set de datos. Usado para cargas masivas
     * @param parameter
     * @return
     */    
    @RequestMapping("/saveEtlData")
    public SmDataSetResponse saveEtlData(@RequestBody SmDataSetParameter parameter) {
    	if(isInfo) logger.info("saveEtlData:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "saveEtlData", parameter);
			return mediaCoreBusiness.saveEtlData(parameter);
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmDataSetResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
			return new SmDataSetResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
    }
    
    /**
     * Proceso o tarea automatica. El metodo se ejecuta de manera asincrona
     * @param parameter
     * @return
     */
    @RequestMapping("/processTask")  
    public SmBaseResponse processTask(@RequestBody StringParameter parameter) {
    	if(isInfo) logger.info("processTask:");
    	
		try {
			validateParameterHeader(parameter, mediaCoreConfig);
			//checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(mediaCoreConfig.getCoreName(), "processTask", parameter);
			mediaCoreBusiness.processTask(parameter);
			return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		} catch (SmException e) {
			logger.warn("SmException" + e);
			return new SmBaseResponse( ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error("Exception", e);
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
    	if(mediaCoreConfig.getCoreEnable()==false){
    		if(isInfo) logger.info("getCoreEnable == false. No ejecuta");
    		throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
    	}    	
    }
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:user-methods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
