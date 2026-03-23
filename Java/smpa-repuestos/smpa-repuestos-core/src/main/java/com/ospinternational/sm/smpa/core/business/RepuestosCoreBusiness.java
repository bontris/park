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



import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSistemaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSistemaListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSubsistemaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSubsistemaListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoRepuestoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoRepuestoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepMarcaApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepMarcaListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepSerieApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepSerieListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepRepuestosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepRepuestosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServicioApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServicioListResponse;
import com.ospinternational.sm.smpa.api.data.repuestos.SmparepServiciosPorTipoVehiculoApi;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.repuestos.SmparepServiciosPorTipoVehiculoListResponse;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarRepuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.BuscarServicioParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase que implementa la logica para realizar la funcionalidad del CORE
 * @author OSP International
 *
 */
public interface RepuestosCoreBusiness {



//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Sistema
	 * ******************************************************************* */
	
	public DataResponse<SmparepSistemaApi> findSistema(LongParameter parameter) throws SmException ;	
	
	public CountResponse countSistema(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmparepSistemaApi> findEntriesSistema(ListPageParameter parameter) throws SmException ;

	public IdResponse saveSistema(DataParameter<SmparepSistemaApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteSistema(LongParameter parameter) throws SmException;

	public SmparepSistemaListResponse findAllSistema(SmBaseParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos Subsistema
	 * ******************************************************************* */
	
	public DataResponse<SmparepSubsistemaApi> findSubsistema(LongParameter parameter) throws SmException ;	
	
	public CountResponse countSubsistema(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmparepSubsistemaApi> findEntriesSubsistema(ListPageParameter parameter) throws SmException ;

	public IdResponse saveSubsistema(DataParameter<SmparepSubsistemaApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteSubsistema(LongParameter parameter) throws SmException;

	/* **********************************************************************
	 * Metodos TipoRepuesto
	 * ******************************************************************* */
	
	public DataResponse<SmparepTipoRepuestoApi> findTipoRepuesto(LongParameter parameter) throws SmException ;	
	
	public CountResponse countTipoRepuesto(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmparepTipoRepuestoApi> findEntriesTipoRepuesto(ListPageParameter parameter) throws SmException ;

	public IdResponse saveTipoRepuesto(DataParameter<SmparepTipoRepuestoApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteTipoRepuesto(LongParameter parameter) throws SmException;

	public SmparepTipoRepuestoListResponse findAllTipoRepuesto(SmBaseParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */
	
	public DataResponse<SmparepMarcaApi> findMarca(LongParameter parameter) throws SmException ;	
	
	public CountResponse countMarca(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmparepMarcaApi> findEntriesMarca(ListPageParameter parameter) throws SmException ;

	public IdResponse saveMarca(DataParameter<SmparepMarcaApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteMarca(LongParameter parameter) throws SmException;

	public SmparepMarcaListResponse findAllMarca(SmBaseParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos Serie
	 * ******************************************************************* */
	
	public DataResponse<SmparepSerieApi> findSerie(LongParameter parameter) throws SmException ;	
	
	public CountResponse countSerie(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmparepSerieApi> findEntriesSerie(ListPageParameter parameter) throws SmException ;

	public IdResponse saveSerie(DataParameter<SmparepSerieApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteSerie(LongParameter parameter) throws SmException;

	/* **********************************************************************
	 * Metodos TipoVehiculo
	 * ******************************************************************* */
	
	public DataResponse<SmparepTipoVehiculoApi> findTipoVehiculo(LongParameter parameter) throws SmException ;	
	
	public CountResponse countTipoVehiculo(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmparepTipoVehiculoApi> findEntriesTipoVehiculo(ListPageParameter parameter) throws SmException ;

	public IdResponse saveTipoVehiculo(DataParameter<SmparepTipoVehiculoApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteTipoVehiculo(LongParameter parameter) throws SmException;

	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */
	
	public DataResponse<SmparepRepuestoApi> findRepuesto(LongParameter parameter) throws SmException ;	
	
	public CountResponse countRepuesto(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmparepRepuestoApi> findEntriesRepuesto(ListPageParameter parameter) throws SmException ;

	public IdResponse saveRepuesto(DataParameter<SmparepRepuestoApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteRepuesto(LongParameter parameter) throws SmException;

	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo
	 * ******************************************************************* */
	
	public DataResponse<SmparepRepuestosPorTipoVehiculoApi> findRepuestosPorTipoVehiculo(LongParameter parameter) throws SmException ;	
	
	public CountResponse countRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmparepRepuestosPorTipoVehiculoApi> findEntriesRepuestosPorTipoVehiculo(ListPageParameter parameter) throws SmException ;

	public IdResponse saveRepuestosPorTipoVehiculo(DataParameter<SmparepRepuestosPorTipoVehiculoApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteRepuestosPorTipoVehiculo(LongParameter parameter) throws SmException;

	/* **********************************************************************
	 * Metodos Servicio
	 * ******************************************************************* */
	
	public DataResponse<SmparepServicioApi> findServicio(LongParameter parameter) throws SmException ;	
	
	public CountResponse countServicio(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmparepServicioApi> findEntriesServicio(ListPageParameter parameter) throws SmException ;

	public IdResponse saveServicio(DataParameter<SmparepServicioApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteServicio(LongParameter parameter) throws SmException;

	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo
	 * ******************************************************************* */
	
	public DataResponse<SmparepServiciosPorTipoVehiculoApi> findServiciosPorTipoVehiculo(LongParameter parameter) throws SmException ;	
	
	public CountResponse countServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmparepServiciosPorTipoVehiculoApi> findEntriesServiciosPorTipoVehiculo(ListPageParameter parameter) throws SmException ;

	public IdResponse saveServiciosPorTipoVehiculo(DataParameter<SmparepServiciosPorTipoVehiculoApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteServiciosPorTipoVehiculo(LongParameter parameter) throws SmException;

	/**
	 * Buscar Repuestos	
	*/
	public SmparepRepuestoListResponse buscarRepuesto(BuscarRepuestoParameter parameter) throws SmException;
	

	/**
	 * Buscar Servicio	
	*/
	public SmparepServicioListResponse buscarServicio(BuscarServicioParameter parameter) throws SmException;
	

	/**
	 * Obtiene registro de repuesto por codigo	
	*/
	public SmparepRepuestoResponse getRepuestoPorCodigo(StringParameter parameter) throws SmException;
	

	/**
	 * Obtiene registro de servicio por codigo	
	*/
	public SmparepServicioResponse getServicioPorCodigo(StringParameter parameter) throws SmException;
	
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
