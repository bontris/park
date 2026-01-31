package com.ospinternational.sm.smpa.api.client.entidades;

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
import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.api.parameter.StringParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Cliente para ejecutar acciones en el microservicio Entidades
 * @author OSP International
 *
 */
public interface EntidadesClient extends SmBaseApiClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			
	/* **********************************************************************
	 * Metodos CRUD Entidad
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Entidad
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaentEntidadApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaentEntidadApi findEntidad(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Entidad. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countEntidad(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Entidad. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaentEntidadApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaentEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Entidad
	 * @param parameter Parametro API de entrada con la clase POJO Entidad
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveEntidad(DataParameter<SmpaentEntidadApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Entidad
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteEntidad(LongParameter parameter) throws SmApiException, SmException;	
	

	/**
	 * Crea Registro Entidad. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro Entidad 
	 * @return Id del registro creado
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createEntidad(SmpaentEntidadCreateParameter parameter) throws SmApiException, SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Vehiculo
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Vehiculo
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaentVehiculoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaentVehiculoApi findVehiculo(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Vehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countVehiculo(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Vehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaentVehiculoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaentVehiculoApi> findEntriesVehiculo(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Vehiculo
	 * @param parameter Parametro API de entrada con la clase POJO Vehiculo
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveVehiculo(DataParameter<SmpaentVehiculoApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Vehiculo
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteVehiculo(LongParameter parameter) throws SmApiException, SmException;	
	

	/**
	 * Consultar Vehiculo por placa	
	*/
	public SmpaentVehiculoApi getVehiculoPorPlaca(StringParameter parameter) throws SmApiException, SmException;

}
