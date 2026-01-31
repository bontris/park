package com.ospinternational.sm.smpa.api.client.parametros;

import java.util.List;
import java.util.concurrent.Future;

import org.springframework.util.MultiValueMap;

import com.ospinternational.sm.api.client.SmBaseApiClient;
import com.ospinternational.sm.api.exception.SmApiException;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.ReorderParameter;
import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;

import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.response.StringResponse;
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
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaparParametroApi findParametro(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Parametro. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countParametro(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Parametro. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaparParametroApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaparParametroApi> findEntriesParametro(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Parametro
	 * @param parameter Parametro API de entrada con la clase POJO Parametro
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveParametro(DataParameter<SmpaparParametroApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Parametro
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteParametro(LongParameter parameter) throws SmApiException, SmException;	
	

	/**
	 * Crea Registro Parametro. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro Parametro 
	 * @return Id del registro creado
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createParametro(SmpaparParametroCreateParameter parameter) throws SmApiException, SmException;

	/**
	 * Obtiene valor  parametro por codigo	
	*/
	public String getValorParametroByCodigo(StringParameter parameter) throws SmApiException, SmException;

}
