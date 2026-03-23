package com.ospinternational.sm.smpa.api.client.media;

import org.springframework.util.MultiValueMap;
import java.util.List;
import com.ospinternational.sm.smpa.api.parameter.media.SmpamedArchivoCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.media.CrearArchivoParameter;
import com.ospinternational.sm.smpa.api.data.media.SmpamedArchivoApi;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.SmUploadFileParameter;
import com.ospinternational.sm.api.parameter.SmDownloadFileParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.data.SmFileData;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.client.SmBaseApiClient;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Cliente para ejecutar acciones en el microservicio Media
 * @author OSP International
 *
 */
public interface MediaClient extends SmBaseApiClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			
	/* **********************************************************************
	 * Metodos CRUD Archivo
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Archivo
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpamedArchivoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpamedArchivoApi findArchivo(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Archivo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countArchivo(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Archivo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpamedArchivoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpamedArchivoApi> findEntriesArchivo(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Archivo
	 * @param parameter Parametro API de entrada con la clase POJO Archivo
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveArchivo(DataParameter<SmpamedArchivoApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Archivo
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteArchivo(LongParameter parameter) throws SmException;	
	

	/**
	 * Crea Registro Archivo. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro Archivo 
	 * @return Id del registro creado
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createArchivo(SmpamedArchivoCreateParameter parameter) throws SmException;

	/**
	 * Crea un registro de un archivo	
	*/
	public CreateItemData crearArchivo(CrearArchivoParameter parameter) throws SmException;

	/**
	 * Carga un archivo en el sistema	
	*/
	public void cargaArchivo(SmUploadFileParameter parameter, MultiValueMap<String, Object> files) throws SmException;

	/**
	 * descarga archivo	
	*/
	public SmFileData descargaArchivo(SmDownloadFileParameter parameter) throws SmException;

	/**
	 * Descarga archivo sin requerir autenticacion	
	*/
	public SmFileData descargaArchivoPublico(SmDownloadFileParameter parameter) throws SmException;

}
