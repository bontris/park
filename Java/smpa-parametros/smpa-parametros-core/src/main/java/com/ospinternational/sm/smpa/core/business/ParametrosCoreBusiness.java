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



import com.ospinternational.sm.smpa.api.data.parametros.SmpaparParametroApi;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparParametroResponse;
import com.ospinternational.sm.smpa.api.response.parametros.SmpaparParametroListResponse;
import com.ospinternational.sm.smpa.api.parameter.parametros.SmpaparParametroCreateParameter;

import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.response.StringResponse;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase que implementa la logica para realizar la funcionalidad del CORE
 * @author OSP International
 *
 */
public interface ParametrosCoreBusiness {



//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos Parametro
	 * ******************************************************************* */
	
	public DataResponse<SmpaparParametroApi> findParametro(LongParameter parameter) throws SmException ;	
	
	public CountResponse countParametro(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaparParametroApi> findEntriesParametro(ListPageParameter parameter) throws SmException ;

	public IdResponse saveParametro(DataParameter<SmpaparParametroApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteParametro(LongParameter parameter) throws SmException;

	public IdResponse createParametro(SmpaparParametroCreateParameter parameter) throws SmException;
	

	/**
	 * Obtiene valor  parametro por codigo	
	*/
	public StringResponse getValorParametroByCodigo(StringParameter parameter) throws SmException;
	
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
