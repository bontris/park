package com.ospinternational.sm.smpa.api.client.repuestos;

import java.util.List;
import com.ospinternational.sm.smpa.api.parameter.repuestos.SmparepCategoriaTallerCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarSubsistemaPorSistemaParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarSeriesPorMarcaParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepCategoriaTallerApi;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.client.SmBaseApiClient;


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
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepSistemaApi findSistema(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Sistema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countSistema(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Sistema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepSistemaApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepSistemaApi> findEntriesSistema(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Sistema
	 * @param parameter Parametro API de entrada con la clase POJO Sistema
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveSistema(DataParameter<SmparepSistemaApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Sistema
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteSistema(LongParameter parameter) throws SmException;	
	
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
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepSubsistemaApi findSubsistema(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Subsistema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countSubsistema(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Subsistema. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepSubsistemaApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepSubsistemaApi> findEntriesSubsistema(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Subsistema
	 * @param parameter Parametro API de entrada con la clase POJO Subsistema
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveSubsistema(DataParameter<SmparepSubsistemaApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Subsistema
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteSubsistema(LongParameter parameter) throws SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD TipoRepuesto
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad TipoRepuesto
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepTipoRepuestoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepTipoRepuestoApi findTipoRepuesto(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad TipoRepuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countTipoRepuesto(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad TipoRepuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepTipoRepuestoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad TipoRepuesto
	 * @param parameter Parametro API de entrada con la clase POJO TipoRepuesto
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveTipoRepuesto(DataParameter<SmparepTipoRepuestoApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad TipoRepuesto
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteTipoRepuesto(LongParameter parameter) throws SmException;	
	
	/**
	 * Busca  todos los registros de la entidad TipoRepuestoApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmparepTipoRepuestoApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmparepTipoRepuestoApi> findAllTipoRepuesto(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD CategoriaTaller
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad CategoriaTaller
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepCategoriaTallerApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepCategoriaTallerApi findCategoriaTaller(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad CategoriaTaller. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countCategoriaTaller(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad CategoriaTaller. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepCategoriaTallerApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepCategoriaTallerApi> findEntriesCategoriaTaller(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad CategoriaTaller
	 * @param parameter Parametro API de entrada con la clase POJO CategoriaTaller
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveCategoriaTaller(DataParameter<SmparepCategoriaTallerApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad CategoriaTaller
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteCategoriaTaller(LongParameter parameter) throws SmException;	
	

	/**
	 * Crea Registro CategoriaTaller. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro CategoriaTaller 
	 * @return Id del registro creado
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createCategoriaTaller(SmparepCategoriaTallerCreateParameter parameter) throws SmException;
	/**
	 * Busca  todos los registros de la entidad CategoriaTallerApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmparepCategoriaTallerApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmparepCategoriaTallerApi> findAllCategoriaTaller(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Marca
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Marca
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepMarcaApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepMarcaApi findMarca(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Marca. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countMarca(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Marca. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepMarcaApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepMarcaApi> findEntriesMarca(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Marca
	 * @param parameter Parametro API de entrada con la clase POJO Marca
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveMarca(DataParameter<SmparepMarcaApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Marca
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteMarca(LongParameter parameter) throws SmException;	
	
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
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepSerieApi findSerie(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Serie. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countSerie(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Serie. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepSerieApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepSerieApi> findEntriesSerie(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Serie
	 * @param parameter Parametro API de entrada con la clase POJO Serie
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveSerie(DataParameter<SmparepSerieApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Serie
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteSerie(LongParameter parameter) throws SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD TipoVehiculo
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad TipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepTipoVehiculoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepTipoVehiculoApi findTipoVehiculo(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad TipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countTipoVehiculo(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad TipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepTipoVehiculoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad TipoVehiculo
	 * @param parameter Parametro API de entrada con la clase POJO TipoVehiculo
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveTipoVehiculo(DataParameter<SmparepTipoVehiculoApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad TipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteTipoVehiculo(LongParameter parameter) throws SmException;	
	
	/**
	 * Busca  todos los registros de la entidad TipoVehiculoApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmparepTipoVehiculoApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmparepTipoVehiculoApi> findAllTipoVehiculo(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Repuesto
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Repuesto
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepRepuestoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepRepuestoApi findRepuesto(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Repuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countRepuesto(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Repuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepRepuestoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepRepuestoApi> findEntriesRepuesto(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Repuesto
	 * @param parameter Parametro API de entrada con la clase POJO Repuesto
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveRepuesto(DataParameter<SmparepRepuestoApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Repuesto
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteRepuesto(LongParameter parameter) throws SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD RepuestosPorTipoVehiculo
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad RepuestosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepRepuestosPorTipoVehiculoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepRepuestosPorTipoVehiculoApi findRepuestosPorTipoVehiculo(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad RepuestosPorTipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad RepuestosPorTipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepRepuestosPorTipoVehiculoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad RepuestosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con la clase POJO RepuestosPorTipoVehiculo
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveRepuestosPorTipoVehiculo(DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad RepuestosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteRepuestosPorTipoVehiculo(LongParameter parameter) throws SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD Servicio
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Servicio
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepServicioApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepServicioApi findServicio(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Servicio. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countServicio(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Servicio. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepServicioApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepServicioApi> findEntriesServicio(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Servicio
	 * @param parameter Parametro API de entrada con la clase POJO Servicio
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveServicio(DataParameter<SmparepServicioApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Servicio
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteServicio(LongParameter parameter) throws SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD ServiciosPorTipoVehiculo
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad ServiciosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmparepServiciosPorTipoVehiculoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmparepServiciosPorTipoVehiculoApi findServiciosPorTipoVehiculo(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad ServiciosPorTipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad ServiciosPorTipoVehiculo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmparepServiciosPorTipoVehiculoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad ServiciosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con la clase POJO ServiciosPorTipoVehiculo
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveServiciosPorTipoVehiculo(DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad ServiciosPorTipoVehiculo
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteServiciosPorTipoVehiculo(LongParameter parameter) throws SmException;	
	

	/**
	 * Buscar Repuestos	
	*/
	public List<SmparepRepuestoApi> buscarRepuesto(BuscarRepuestoParameter parameter) throws SmException;

	/**
	 * Retorna numero total de registros para consulta buscarRepuesto	
	*/
	public Integer countBuscarRepuesto(BuscarRepuestoParameter parameter) throws SmException;

	/**
	 * Buscar Servicio	
	*/
	public List<SmparepServicioApi> buscarServicio(BuscarServicioParameter parameter) throws SmException;

	/**
	 * Retorna numero total de registros para consulta buscarServicio	
	*/
	public Integer countBuscarServicio(BuscarServicioParameter parameter) throws SmException;

	/**
	 * Obtiene registro de servicio por codigo	
	*/
	public SmparepServicioApi getServicioPorCodigo(StringParameter parameter) throws SmException;

	/**
	 * Consulta las series por marca	
	*/
	public List<SmparepSerieApi> buscarSeriesPorMarca(BuscarSeriesPorMarcaParameter parameter) throws SmException;

	/**
	 * Consulta subsistemas por el sistema	
	*/
	public List<SmparepSubsistemaApi> buscarSubsistemaPorSistema(BuscarSubsistemaPorSistemaParameter parameter) throws SmException;

	/**
	 * Obtiene registro de repuesto por codigo	
	*/
	public SmparepRepuestoApi getRepuestoPorCodigo(StringParameter parameter) throws SmException;

}
