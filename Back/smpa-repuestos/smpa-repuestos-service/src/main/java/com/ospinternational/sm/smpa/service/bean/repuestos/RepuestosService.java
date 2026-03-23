package com.ospinternational.sm.smpa.service.bean.repuestos;

import java.util.List;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoRepuesto;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSubsistema;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSistema;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServiciosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServicio;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSerie;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuestosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuesto;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepMarca;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepCategoriaTaller;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Servicio Transaccional para manejar Entidad Repuestos
 * @author OSP International
 *
 */
public interface RepuestosService {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
	/* **********************************************************************
	 * Metodos Sistema
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Sistema buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmparepSistema getSistemaById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param sistema {@link SmparepSistema}
	 * @throws SmException {@link SmException}
	 */
	public void validateSistema(SmparepSistema sistema) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param sistema {@link SmparepSistema}
	 * @throws SmException {@link SmException}
	 */
	public void saveSistema(SmparepSistema sistema) throws SmException;
	
	/**
	 * Puede borrar registro Sistema
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteSistema(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmparepSistema#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteSistema(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Sistema
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countSistema(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmparepSistema> findEntriesSistema(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Subsistema
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Subsistema buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmparepSubsistema getSubsistemaById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param subsistema {@link SmparepSubsistema}
	 * @throws SmException {@link SmException}
	 */
	public void validateSubsistema(SmparepSubsistema subsistema) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param subsistema {@link SmparepSubsistema}
	 * @throws SmException {@link SmException}
	 */
	public void saveSubsistema(SmparepSubsistema subsistema) throws SmException;
	
	/**
	 * Puede borrar registro Subsistema
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteSubsistema(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmparepSubsistema#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteSubsistema(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Subsistema
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countSubsistema(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmparepSubsistema> findEntriesSubsistema(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos TipoRepuesto
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad TipoRepuesto buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmparepTipoRepuesto getTipoRepuestoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param tipoRepuesto {@link SmparepTipoRepuesto}
	 * @throws SmException {@link SmException}
	 */
	public void validateTipoRepuesto(SmparepTipoRepuesto tipoRepuesto) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param tipoRepuesto {@link SmparepTipoRepuesto}
	 * @throws SmException {@link SmException}
	 */
	public void saveTipoRepuesto(SmparepTipoRepuesto tipoRepuesto) throws SmException;
	
	/**
	 * Puede borrar registro TipoRepuesto
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteTipoRepuesto(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmparepTipoRepuesto#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteTipoRepuesto(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar TipoRepuesto
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countTipoRepuesto(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmparepTipoRepuesto> findEntriesTipoRepuesto(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos CategoriaTaller
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad CategoriaTaller buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmparepCategoriaTaller getCategoriaTallerById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param categoriaTaller {@link SmparepCategoriaTaller}
	 * @throws SmException {@link SmException}
	 */
	public void validateCategoriaTaller(SmparepCategoriaTaller categoriaTaller) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param categoriaTaller {@link SmparepCategoriaTaller}
	 * @throws SmException {@link SmException}
	 */
	public void saveCategoriaTaller(SmparepCategoriaTaller categoriaTaller) throws SmException;
	
	/**
	 * Puede borrar registro CategoriaTaller
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteCategoriaTaller(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmparepCategoriaTaller#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteCategoriaTaller(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar CategoriaTaller
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countCategoriaTaller(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmparepCategoriaTaller> findEntriesCategoriaTaller(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Marca buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmparepMarca getMarcaById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param marca {@link SmparepMarca}
	 * @throws SmException {@link SmException}
	 */
	public void validateMarca(SmparepMarca marca) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param marca {@link SmparepMarca}
	 * @throws SmException {@link SmException}
	 */
	public void saveMarca(SmparepMarca marca) throws SmException;
	
	/**
	 * Puede borrar registro Marca
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteMarca(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmparepMarca#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteMarca(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Marca
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countMarca(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmparepMarca> findEntriesMarca(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Serie
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Serie buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmparepSerie getSerieById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param serie {@link SmparepSerie}
	 * @throws SmException {@link SmException}
	 */
	public void validateSerie(SmparepSerie serie) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param serie {@link SmparepSerie}
	 * @throws SmException {@link SmException}
	 */
	public void saveSerie(SmparepSerie serie) throws SmException;
	
	/**
	 * Puede borrar registro Serie
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteSerie(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmparepSerie#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteSerie(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Serie
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countSerie(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmparepSerie> findEntriesSerie(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos TipoVehiculo
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad TipoVehiculo buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmparepTipoVehiculo getTipoVehiculoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param tipoVehiculo {@link SmparepTipoVehiculo}
	 * @throws SmException {@link SmException}
	 */
	public void validateTipoVehiculo(SmparepTipoVehiculo tipoVehiculo) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param tipoVehiculo {@link SmparepTipoVehiculo}
	 * @throws SmException {@link SmException}
	 */
	public void saveTipoVehiculo(SmparepTipoVehiculo tipoVehiculo) throws SmException;
	
	/**
	 * Puede borrar registro TipoVehiculo
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteTipoVehiculo(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmparepTipoVehiculo#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteTipoVehiculo(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar TipoVehiculo
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countTipoVehiculo(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmparepTipoVehiculo> findEntriesTipoVehiculo(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Repuesto buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmparepRepuesto getRepuestoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param repuesto {@link SmparepRepuesto}
	 * @throws SmException {@link SmException}
	 */
	public void validateRepuesto(SmparepRepuesto repuesto) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param repuesto {@link SmparepRepuesto}
	 * @throws SmException {@link SmException}
	 */
	public void saveRepuesto(SmparepRepuesto repuesto) throws SmException;
	
	/**
	 * Puede borrar registro Repuesto
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteRepuesto(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmparepRepuesto#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteRepuesto(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Repuesto
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countRepuesto(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmparepRepuesto> findEntriesRepuesto(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad RepuestosPorTipoVehiculo buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmparepRepuestosPorTipoVehiculo getRepuestosPorTipoVehiculoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param repuestosPorTipoVehiculo {@link SmparepRepuestosPorTipoVehiculo}
	 * @throws SmException {@link SmException}
	 */
	public void validateRepuestosPorTipoVehiculo(SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param repuestosPorTipoVehiculo {@link SmparepRepuestosPorTipoVehiculo}
	 * @throws SmException {@link SmException}
	 */
	public void saveRepuestosPorTipoVehiculo(SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo) throws SmException;
	
	/**
	 * Puede borrar registro RepuestosPorTipoVehiculo
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteRepuestosPorTipoVehiculo(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmparepRepuestosPorTipoVehiculo#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteRepuestosPorTipoVehiculo(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar RepuestosPorTipoVehiculo
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countRepuestosPorTipoVehiculo(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmparepRepuestosPorTipoVehiculo> findEntriesRepuestosPorTipoVehiculo(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Servicio
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Servicio buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmparepServicio getServicioById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param servicio {@link SmparepServicio}
	 * @throws SmException {@link SmException}
	 */
	public void validateServicio(SmparepServicio servicio) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param servicio {@link SmparepServicio}
	 * @throws SmException {@link SmException}
	 */
	public void saveServicio(SmparepServicio servicio) throws SmException;
	
	/**
	 * Puede borrar registro Servicio
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteServicio(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmparepServicio#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteServicio(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Servicio
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countServicio(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmparepServicio> findEntriesServicio(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad ServiciosPorTipoVehiculo buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmparepServiciosPorTipoVehiculo getServiciosPorTipoVehiculoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param serviciosPorTipoVehiculo {@link SmparepServiciosPorTipoVehiculo}
	 * @throws SmException {@link SmException}
	 */
	public void validateServiciosPorTipoVehiculo(SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param serviciosPorTipoVehiculo {@link SmparepServiciosPorTipoVehiculo}
	 * @throws SmException {@link SmException}
	 */
	public void saveServiciosPorTipoVehiculo(SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo) throws SmException;
	
	/**
	 * Puede borrar registro ServiciosPorTipoVehiculo
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteServiciosPorTipoVehiculo(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmparepServiciosPorTipoVehiculo#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteServiciosPorTipoVehiculo(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar ServiciosPorTipoVehiculo
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countServiciosPorTipoVehiculo(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmparepServiciosPorTipoVehiculo> findEntriesServiciosPorTipoVehiculo(List<FilterItem> filterList, SmPagination pagination) throws SmException;
	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	/**
	 * Crea un registro nuevo en la BD de la entidad SmparepCategoriaTaller
	 * @param codigo {@link SmparepCategoriaTaller#codigo}
	 * @param descripcion {@link SmparepCategoriaTaller#descripcion}
	 * @return {@link SmparepCategoriaTaller#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createCategoriaTaller(
			String codigo
			,String descripcion
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmparepMarca
	 * @param codigo {@link SmparepMarca#codigo}
	 * @return {@link SmparepMarca#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createMarca(
			String codigo
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmparepSerie
	 * @param codigo {@link SmparepSerie#codigo}
	 * @param marcaCode {@link SmparepSerie#marca}
	 * @return {@link SmparepSerie#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createSerie(
			String codigo
			,String marcaCode
	) throws SmException;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
