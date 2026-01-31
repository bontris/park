package com.ospinternational.sm.smpa.service.bean.media;

import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;
import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.smpa.service.domain.media.SmpamedArchivo;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Servicio Transaccional para manejar Entidad Media Siplex Management
 * @author OSP International
 *
 */
public interface MediaService {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
	/* **********************************************************************
	 * Metodos Archivo
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Archivo buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpamedArchivo getArchivoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param archivo {@link SmpamedArchivo}
	 * @throws SmException {@link SmException}
	 */
	public void validateArchivo(SmpamedArchivo archivo) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param archivo {@link SmpamedArchivo}
	 * @throws SmException {@link SmException}
	 */
	public void saveArchivo(SmpamedArchivo archivo) throws SmException;
	
	/**
	 * Puede borrar registro Archivo
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteArchivo(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpamedArchivo#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteArchivo(Long id) throws SmException;	
		
	/**
	 * Crea Archivo a partir de una lista de datos. 
	 * @param archivoArray arreglo de entidades para realizar el filtro
	 * @throws SmException {@link SmException}
	 */
	public void loadArchivoData(SmpamedArchivo[] archivoArray) throws SmException;
	
	/* **********************************************************************
	 * Metodos para Listar Archivo
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countArchivo(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpamedArchivo> findEntriesArchivo(List<FilterItem> filterList, SmPagination pagination) throws SmException;
	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpamedArchivo
	 * @param nombre {@link SmpamedArchivo#nombre}
	 * @param codigo {@link SmpamedArchivo#codigo}
	 * @param tipo {@link SmpamedArchivo#tipo}
	 * @param publico {@link SmpamedArchivo#publico}
	 * @param descripcion {@link SmpamedArchivo#descripcion}
	 * @param usuario {@link SmpamedArchivo#usuario}
	 * @return {@link SmpamedArchivo#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createArchivo(
			String nombre
			,String codigo
			,String tipo
			,Boolean publico
			,String descripcion
			,String usuario
	) throws SmException;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
