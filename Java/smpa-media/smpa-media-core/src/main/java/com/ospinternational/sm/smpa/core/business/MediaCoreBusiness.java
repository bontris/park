package com.ospinternational.sm.smpa.core.business;

import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.response.IntegerResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.response.DataListResponse;
import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.parameter.manager.ManagerParameter;
import com.ospinternational.sm.api.parameter.manager.SmDataSetParameter;
import com.ospinternational.sm.api.response.manager.SmDataSetResponse;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.response.ValidationFieldResponse;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.ReorderParameter;

import org.springframework.web.multipart.MultipartFile;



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


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase que implementa la logica para realizar la funcionalidad del CORE
 * @author OSP International
 *
 */
public interface MediaCoreBusiness {



//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Archivo
	 * ******************************************************************* */
	
	public DataResponse<SmpamedArchivoApi> findArchivo(LongParameter parameter) throws SmException ;	
	
	public CountResponse countArchivo(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpamedArchivoApi> findEntriesArchivo(ListPageParameter parameter) throws SmException ;

	public IdResponse saveArchivo(DataParameter<SmpamedArchivoApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteArchivo(LongParameter parameter) throws SmException;

	public IdResponse createArchivo(SmpamedArchivoCreateParameter parameter) throws SmException;
	

	/**
	 * Crea un registro de un archivo	
	*/
	public CreateItemDataResponse crearArchivo(CrearArchivoParameter parameter) throws SmException;
	

	/**
	 * Carga un archivo en el sistema	
	*/
	public SmBaseResponse cargaArchivo(SmUploadFileParameter parameter) throws SmException;
	

	/**
	 * Retorna los meta-datos de una archivo que se va a cargar en el servicio
	 * Define la ruta para guardar el archivo
	 * @param uploadedFiles
	 * @param parameter
	 * @return
	 * @throws SmException
	 * @throws Exception
	 */
	public SmFileData getSmFileData(MultipartFile uploadedFiles, SmUploadFileParameter parameter) throws SmException, Exception;
	

	/**
	 * descarga archivo	
	*/
	public SmFileDataResponse descargaArchivo(SmDownloadFileParameter parameter) throws SmException;
	

	/**
	 * Descarga archivo sin requerir autenticacion	
	*/
	public SmFileDataResponse descargaArchivoPublico(SmDownloadFileParameter parameter) throws SmException;
	
	/**
	 * Retorna información de estado del microservicio: configuración, estado
	 * @param option tipo de datos a retornar
	 * @return
	 */
	public String smManagerGet(String option) throws SmException;
	
	/**
	 * Cambia configuración o estado del microservicio
	 * @param parameter parametros 
	 */
	public void smManagerSet(ManagerParameter parameter) throws SmException, Exception;
	
	/**
	 * Carga datos iniciales o por defecto
	 * @param parameter
	 * @return
	 * @throws SmException
	 * @throws Exception
	 */
	public SmBaseResponse loadInitData(StringParameter parameter) throws SmException, Exception;	
	
	
	/**
	 * Proceso o tarea automatica. El metodo se ejecuta de manera asincrona
	 * @param parameter
	 * @return
	 * @throws SmException
	 * @throws Exception
	 */
	public SmBaseResponse processTask(StringParameter parameter) throws SmException, Exception;	
	
	/**
	 * Guarda datos envisdos desde el componente ETL
	 * @param parameter
	 * @return
	 * @throws SmException
	 * @throws Exception
	 */
	public SmDataSetResponse saveEtlData(SmDataSetParameter parameter) throws SmException, Exception;
	
	/**
	 * Metodo que ejecuta script sql por demanda
	 * @param parameter
	 * @return
	 * @throws SmException
	 * @throws Exception
	 */
	public SmBaseResponse updateSchema(StringParameter parameter) throws SmException, Exception;
			
}
