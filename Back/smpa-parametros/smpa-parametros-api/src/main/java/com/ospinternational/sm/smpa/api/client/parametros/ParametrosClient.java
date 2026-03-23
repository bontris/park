package com.ospinternational.sm.smpa.api.client.parametros;

import java.util.List;
import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.parametros.CalcularAnsParameter;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparFestivosApi;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.client.SmBaseApiClient;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Cliente para ejecutar acciones en el microservicio Parametros
 * @author OSP International
 *
 */
public interface ParametrosClient extends SmBaseApiClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			
	/* **********************************************************************
	 * Metodos CRUD Parametro
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Parametro
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaparParametroApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaparParametroApi findParametro(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Parametro. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countParametro(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Parametro. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaparParametroApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaparParametroApi> findEntriesParametro(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Parametro
	 * @param parameter Parametro API de entrada con la clase POJO Parametro
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveParametro(DataParameter<SmpaparParametroApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Parametro
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteParametro(LongParameter parameter) throws SmException;	
	

	/**
	 * Crea Registro Parametro. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro Parametro 
	 * @return Id del registro creado
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createParametro(SmpaparParametroCreateParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Festivos
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Festivos
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaparFestivosApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaparFestivosApi findFestivos(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Festivos. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countFestivos(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Festivos. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaparFestivosApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaparFestivosApi> findEntriesFestivos(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Festivos
	 * @param parameter Parametro API de entrada con la clase POJO Festivos
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveFestivos(DataParameter<SmpaparFestivosApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Festivos
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteFestivos(LongParameter parameter) throws SmException;	
	

	/**
	 * Obtiene valor  parametro por codigo	
	*/
	public String getValorParametroByCodigo(StringParameter parameter) throws SmException;

	/**
	 * Calcula ANS teniendo en cuenta los festivos	
	*/
	public LocalDateTime calcularAns(CalcularAnsParameter parameter) throws SmException;

}
