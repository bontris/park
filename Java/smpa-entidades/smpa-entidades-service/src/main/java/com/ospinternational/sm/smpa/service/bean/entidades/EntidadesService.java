package com.ospinternational.sm.smpa.service.bean.entidades;

import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;
import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentEntidad;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentVehiculo;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Servicio Transaccional para manejar Entidad Entidades Siplex Management
 * @author OSP International
 *
 */
public interface EntidadesService {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Entidad buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaentEntidad getEntidadById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param entidad {@link SmpaentEntidad}
	 * @throws SmException {@link SmException}
	 */
	public void validateEntidad(SmpaentEntidad entidad) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param entidad {@link SmpaentEntidad}
	 * @throws SmException {@link SmException}
	 */
	public void saveEntidad(SmpaentEntidad entidad) throws SmException;
	
	/**
	 * Puede borrar registro Entidad
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteEntidad(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaentEntidad#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteEntidad(Long id) throws SmException;	
		
	/**
	 * Crea Entidad a partir de una lista de datos. 
	 * @param entidadArray arreglo de entidades para realizar el filtro
	 * @throws SmException {@link SmException}
	 */
	public void loadEntidadData(SmpaentEntidad[] entidadArray) throws SmException;
	
	/* **********************************************************************
	 * Metodos para Listar Entidad
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countEntidad(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaentEntidad> findEntriesEntidad(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Vehiculo
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Vehiculo buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaentVehiculo getVehiculoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param vehiculo {@link SmpaentVehiculo}
	 * @throws SmException {@link SmException}
	 */
	public void validateVehiculo(SmpaentVehiculo vehiculo) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param vehiculo {@link SmpaentVehiculo}
	 * @throws SmException {@link SmException}
	 */
	public void saveVehiculo(SmpaentVehiculo vehiculo) throws SmException;
	
	/**
	 * Puede borrar registro Vehiculo
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteVehiculo(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaentVehiculo#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteVehiculo(Long id) throws SmException;	
		
	/**
	 * Crea Vehiculo a partir de una lista de datos. 
	 * @param vehiculoArray arreglo de entidades para realizar el filtro
	 * @throws SmException {@link SmException}
	 */
	public void loadVehiculoData(SmpaentVehiculo[] vehiculoArray) throws SmException;
	
	/* **********************************************************************
	 * Metodos para Listar Vehiculo
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countVehiculo(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaentVehiculo> findEntriesVehiculo(List<FilterItem> filterList, SmPagination pagination) throws SmException;
	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpaentEntidad
	 * @param codigo {@link SmpaentEntidad#codigo}
	 * @param nombre {@link SmpaentEntidad#nombre}
	 * @return {@link SmpaentEntidad#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createEntidad(
			String codigo
			,String nombre
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpaentVehiculo
	 * @param placa {@link SmpaentVehiculo#placa}
	 * @return {@link SmpaentVehiculo#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createVehiculo(
			String placa
	) throws SmException;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
