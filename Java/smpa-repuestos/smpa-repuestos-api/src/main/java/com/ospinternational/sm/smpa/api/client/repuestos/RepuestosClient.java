package com.ospinternational.sm.smpa.api.client.repuestos;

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
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Cliente para ejecutar acciones en el microservicio Repuestos
 * @author OSP International
 *
 */
public interface RepuestosClient extends SmBaseApiClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			
	/* **********************************************************************
	 * Metodos CRUD Sistema
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Sistema
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepSistemaApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepSistemaApi findSistema(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Sistema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countSistema(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Sistema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepSistemaApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepSistemaApi> findEntriesSistema(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Sistema
	 * @param parameter Parametro API de entrada con la clase POJO Sistema
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveSistema(DataParameter<SmparepSistemaApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Sistema
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteSistema(LongParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca  todos los registros de la entidad SistemaApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmparepSistemaApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmparepSistemaApi> findAllSistema(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Subsistema
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Subsistema
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepSubsistemaApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepSubsistemaApi findSubsistema(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Subsistema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countSubsistema(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Subsistema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepSubsistemaApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepSubsistemaApi> findEntriesSubsistema(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Subsistema
	 * @param parameter Parametro API de entrada con la clase POJO Subsistema
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveSubsistema(DataParameter<SmparepSubsistemaApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Subsistema
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteSubsistema(LongParameter parameter) throws SmApiException, SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD TipoRepuesto
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad TipoRepuesto
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepTipoRepuestoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepTipoRepuestoApi findTipoRepuesto(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad TipoRepuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countTipoRepuesto(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad TipoRepuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepTipoRepuestoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad TipoRepuesto
	 * @param parameter Parametro API de entrada con la clase POJO TipoRepuesto
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveTipoRepuesto(DataParameter<SmparepTipoRepuestoApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad TipoRepuesto
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteTipoRepuesto(LongParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca  todos los registros de la entidad TipoRepuestoApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmparepTipoRepuestoApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmparepTipoRepuestoApi> findAllTipoRepuesto(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Marca
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Marca
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepMarcaApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepMarcaApi findMarca(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Marca. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countMarca(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Marca. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepMarcaApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepMarcaApi> findEntriesMarca(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Marca
	 * @param parameter Parametro API de entrada con la clase POJO Marca
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveMarca(DataParameter<SmparepMarcaApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Marca
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteMarca(LongParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca  todos los registros de la entidad MarcaApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmparepMarcaApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmparepMarcaApi> findAllMarca(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Serie
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Serie
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepSerieApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepSerieApi findSerie(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Serie. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countSerie(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Serie. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepSerieApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepSerieApi> findEntriesSerie(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Serie
	 * @param parameter Parametro API de entrada con la clase POJO Serie
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveSerie(DataParameter<SmparepSerieApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Serie
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteSerie(LongParameter parameter) throws SmApiException, SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD TipoVehiculo
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad TipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepTipoVehiculoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepTipoVehiculoApi findTipoVehiculo(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad TipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad TipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepTipoVehiculoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad TipoVehiculo
	 * @param parameter Parametro API de entrada con la clase POJO TipoVehiculo
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveTipoVehiculo(DataParameter<SmparepTipoVehiculoApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad TipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteTipoVehiculo(LongParameter parameter) throws SmApiException, SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD Repuesto
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Repuesto
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepRepuestoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepRepuestoApi findRepuesto(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Repuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countRepuesto(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Repuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepRepuestoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepRepuestoApi> findEntriesRepuesto(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Repuesto
	 * @param parameter Parametro API de entrada con la clase POJO Repuesto
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveRepuesto(DataParameter<SmparepRepuestoApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Repuesto
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteRepuesto(LongParameter parameter) throws SmApiException, SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD RepuestosPorTipoVehiculo
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad RepuestosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepRepuestosPorTipoVehiculoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepRepuestosPorTipoVehiculoApi findRepuestosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad RepuestosPorTipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad RepuestosPorTipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepRepuestosPorTipoVehiculoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad RepuestosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con la clase POJO RepuestosPorTipoVehiculo
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveRepuestosPorTipoVehiculo(DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad RepuestosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteRepuestosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD Servicio
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Servicio
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepServicioApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepServicioApi findServicio(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Servicio. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countServicio(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Servicio. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepServicioApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepServicioApi> findEntriesServicio(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Servicio
	 * @param parameter Parametro API de entrada con la clase POJO Servicio
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveServicio(DataParameter<SmparepServicioApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Servicio
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteServicio(LongParameter parameter) throws SmApiException, SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD ServiciosPorTipoVehiculo
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad ServiciosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepServiciosPorTipoVehiculoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepServiciosPorTipoVehiculoApi findServiciosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad ServiciosPorTipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad ServiciosPorTipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepServiciosPorTipoVehiculoApi}
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmApiException, SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad ServiciosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con la clase POJO ServiciosPorTipoVehiculo
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveServiciosPorTipoVehiculo(DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) throws SmApiException, SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad ServiciosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmApiException Excepcion de Comunicacion
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteServiciosPorTipoVehiculo(LongParameter parameter) throws SmApiException, SmException;	
	

	/**
	 * Buscar Repuestos	
	*/
	public List<SmparepRepuestoApi> buscarRepuesto(BuscarRepuestoParameter parameter) throws SmApiException, SmException;

	/**
	 * Buscar Servicio	
	*/
	public List<SmparepServicioApi> buscarServicio(BuscarServicioParameter parameter) throws SmApiException, SmException;

	/**
	 * Obtiene registro de repuesto por codigo	
	*/
	public SmparepRepuestoApi getRepuestoPorCodigo(StringParameter parameter) throws SmApiException, SmException;

	/**
	 * Obtiene registro de servicio por codigo	
	*/
	public SmparepServicioApi getServicioPorCodigo(StringParameter parameter) throws SmApiException, SmException;

}
