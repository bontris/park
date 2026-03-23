package com.ospinternational.sm.smpa.service.bean.parametros;

import java.util.List;
import java.time.LocalDate;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparParametro;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparFestivos;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Servicio Transaccional para manejar Entidad Parametros
 * @author OSP International
 *
 */
public interface ParametrosService {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
	/* **********************************************************************
	 * Metodos Parametro
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Parametro buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaparParametro getParametroById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param parametro {@link SmpaparParametro}
	 * @throws SmException {@link SmException}
	 */
	public void validateParametro(SmpaparParametro parametro) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param parametro {@link SmpaparParametro}
	 * @throws SmException {@link SmException}
	 */
	public void saveParametro(SmpaparParametro parametro) throws SmException;
	
	/**
	 * Puede borrar registro Parametro
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteParametro(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaparParametro#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteParametro(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Parametro
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countParametro(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaparParametro> findEntriesParametro(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Festivos
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Festivos buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaparFestivos getFestivosById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param festivos {@link SmpaparFestivos}
	 * @throws SmException {@link SmException}
	 */
	public void validateFestivos(SmpaparFestivos festivos) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param festivos {@link SmpaparFestivos}
	 * @throws SmException {@link SmException}
	 */
	public void saveFestivos(SmpaparFestivos festivos) throws SmException;
	
	/**
	 * Puede borrar registro Festivos
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteFestivos(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaparFestivos#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteFestivos(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Festivos
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countFestivos(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaparFestivos> findEntriesFestivos(List<FilterItem> filterList, SmPagination pagination) throws SmException;
	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpaparParametro
	 * @param codigo {@link SmpaparParametro#codigo}
	 * @param valor {@link SmpaparParametro#valor}
	 * @param descripcion {@link SmpaparParametro#descripcion}
	 * @return {@link SmpaparParametro#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createParametro(
			String codigo
			,String valor
			,String descripcion
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpaparFestivos
	 * @param fecha {@link SmpaparFestivos#fecha}
	 * @param descripcion {@link SmpaparFestivos#descripcion}
	 * @return {@link SmpaparFestivos#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createFestivos(
			LocalDate fecha
			,String descripcion
	) throws SmException;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
