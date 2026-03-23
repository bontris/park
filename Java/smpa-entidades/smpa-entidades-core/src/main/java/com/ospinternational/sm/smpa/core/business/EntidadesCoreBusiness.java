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



import com.ospinternational.sm.smpa.api.data.entidades.SmpaentEntidadApi;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentEntidadResponse;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentEntidadListResponse;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;

import com.ospinternational.sm.smpa.api.data.entidades.SmpaentVehiculoApi;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoResponse;
import com.ospinternational.sm.smpa.api.response.entidades.SmpaentVehiculoListResponse;
import com.ospinternational.sm.api.parameter.StringParameter;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase que implementa la logica para realizar la funcionalidad del CORE
 * @author OSP International
 *
 */
public interface EntidadesCoreBusiness {



//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */
	
	public DataResponse<SmpaentEntidadApi> findEntidad(LongParameter parameter) throws SmException ;	
	
	public CountResponse countEntidad(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaentEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmException ;

	public IdResponse saveEntidad(DataParameter<SmpaentEntidadApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteEntidad(LongParameter parameter) throws SmException;

	public IdResponse createEntidad(SmpaentEntidadCreateParameter parameter) throws SmException;
	

	/* **********************************************************************
	 * Metodos Vehiculo
	 * ******************************************************************* */
	
	public DataResponse<SmpaentVehiculoApi> findVehiculo(LongParameter parameter) throws SmException ;	
	
	public CountResponse countVehiculo(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaentVehiculoApi> findEntriesVehiculo(ListPageParameter parameter) throws SmException ;

	public IdResponse saveVehiculo(DataParameter<SmpaentVehiculoApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteVehiculo(LongParameter parameter) throws SmException;

	/**
	 * Consultar Vehiculo por placa	
	*/
	public SmpaentVehiculoResponse getVehiculoPorPlaca(StringParameter parameter) throws SmException;
	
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
