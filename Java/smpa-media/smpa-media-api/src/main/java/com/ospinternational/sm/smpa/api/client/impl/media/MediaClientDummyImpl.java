package com.ospinternational.sm.smpa.api.client.impl.media;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

import org.springframework.util.MultiValueMap;

import com.ospinternational.sm.api.client.SmBaseApiClientDummyImpl;
import com.ospinternational.sm.api.exception.SmApiException;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.smpa.api.client.media.MediaClient;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;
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


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

public class MediaClientDummyImpl extends SmBaseApiClientDummyImpl  implements MediaClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Archivo
	 * ******************************************************************* */

	private List<SmpamedArchivoApi> archivoApiList = new ArrayList<SmpamedArchivoApi>();

	@Override
	public SmpamedArchivoApi findArchivo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findArchivo:"+parameter);
		
		return archivoApiList.get(parameter.getData().intValue()-1);
	}

	@Override
	public List<SmpamedArchivoApi> findEntriesArchivo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("findEntriesArchivo:"+parameter);
		
		List<SmpamedArchivoApi> list = archivoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesArchivo: ***

		return list; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public Integer countArchivo(ListPageParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("countArchivo:"+parameter);
		List<SmpamedArchivoApi> list = archivoApiList; //falta filtrar y paginar
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countArchivo: ***

		return list.size(); }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public Long saveArchivo(DataParameter<SmpamedArchivoApi> parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("saveArchivo:"+parameter);
		
		if(parameter.getData().getId() == null){
			parameter.getData().setId((long) (archivoApiList.size()+1));
			archivoApiList.add(parameter.getData());
		}else{
			archivoApiList.set(parameter.getData().getId().intValue()-1, parameter.getData());
		}
		return parameter.getData().getId();
	}
	

	@Override
	public void deleteArchivo(LongParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("deleteArchivo:"+parameter);
		
		archivoApiList.remove(parameter.getData().intValue());	
	}

	@Override
	public Long createArchivo(SmpamedArchivoCreateParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("createArchivo:"+parameter);
		return null;
	}
	

	@Override
	public CreateItemData crearArchivo(CrearArchivoParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("crearArchivo:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_crearArchivo: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	@Override
	public void cargaArchivo(SmUploadFileParameter parameter, MultiValueMap<String, Object> files) throws SmApiException, SmException {
		if(isInfo)logger.info("cargaArchivo:"+parameter);
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_cargaArchivo: ***

		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmFileData descargaArchivo(SmDownloadFileParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("descargaArchivo:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_descargaArchivo: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

	@Override
	public SmFileData descargaArchivoPublico(SmDownloadFileParameter parameter) throws SmApiException, SmException {
		if(isInfo)logger.info("descargaArchivoPublico:"+parameter);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:fun_descargaArchivoPublico: ***

		return null; }
//*** SM-APPBUILDER:USER-CONTENT:END ***

}
