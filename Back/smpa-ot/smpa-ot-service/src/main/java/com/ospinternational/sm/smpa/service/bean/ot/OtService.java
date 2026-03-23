package com.ospinternational.sm.smpa.service.bean.ot;

import java.util.List;
import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTrazabilidadOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTipoMantenimiento;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTaller;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotServiciosOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotRepuestosOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotPresupuesto;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotOrdenTrabajo;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioSalida;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioIngreso;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotEntidad;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotContrato;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Servicio Transaccional para manejar Entidad Ot
 * @author OSP International
 *
 */
public interface OtService {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	public void actualizarTotalesOt(Long otId) throws SmException;
	
	public boolean validaPresupuesto(Long id, double d) throws SmException;

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
	/* **********************************************************************
	 * Metodos OrdenTrabajo
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad OrdenTrabajo buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaotOrdenTrabajo getOrdenTrabajoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param ordenTrabajo {@link SmpaotOrdenTrabajo}
	 * @throws SmException {@link SmException}
	 */
	public void validateOrdenTrabajo(SmpaotOrdenTrabajo ordenTrabajo) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param ordenTrabajo {@link SmpaotOrdenTrabajo}
	 * @throws SmException {@link SmException}
	 */
	public void saveOrdenTrabajo(SmpaotOrdenTrabajo ordenTrabajo) throws SmException;
	
	/**
	 * Puede borrar registro OrdenTrabajo
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteOrdenTrabajo(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaotOrdenTrabajo#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteOrdenTrabajo(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar OrdenTrabajo
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countOrdenTrabajo(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotOrdenTrabajo> findEntriesOrdenTrabajo(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Entidad buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaotEntidad getEntidadById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param entidad {@link SmpaotEntidad}
	 * @throws SmException {@link SmException}
	 */
	public void validateEntidad(SmpaotEntidad entidad) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param entidad {@link SmpaotEntidad}
	 * @throws SmException {@link SmException}
	 */
	public void saveEntidad(SmpaotEntidad entidad) throws SmException;
	
	/**
	 * Puede borrar registro Entidad
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteEntidad(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaotEntidad#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteEntidad(Long id) throws SmException;	
	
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
	public List<SmpaotEntidad> findEntriesEntidad(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Taller
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Taller buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaotTaller getTallerById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param taller {@link SmpaotTaller}
	 * @throws SmException {@link SmException}
	 */
	public void validateTaller(SmpaotTaller taller) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param taller {@link SmpaotTaller}
	 * @throws SmException {@link SmException}
	 */
	public void saveTaller(SmpaotTaller taller) throws SmException;
	
	/**
	 * Puede borrar registro Taller
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteTaller(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaotTaller#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteTaller(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Taller
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countTaller(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotTaller> findEntriesTaller(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos TipoMantenimiento
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad TipoMantenimiento buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaotTipoMantenimiento getTipoMantenimientoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param tipoMantenimiento {@link SmpaotTipoMantenimiento}
	 * @throws SmException {@link SmException}
	 */
	public void validateTipoMantenimiento(SmpaotTipoMantenimiento tipoMantenimiento) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param tipoMantenimiento {@link SmpaotTipoMantenimiento}
	 * @throws SmException {@link SmException}
	 */
	public void saveTipoMantenimiento(SmpaotTipoMantenimiento tipoMantenimiento) throws SmException;
	
	/**
	 * Puede borrar registro TipoMantenimiento
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteTipoMantenimiento(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaotTipoMantenimiento#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteTipoMantenimiento(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar TipoMantenimiento
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countTipoMantenimiento(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotTipoMantenimiento> findEntriesTipoMantenimiento(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad TrazabilidadOt buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaotTrazabilidadOt getTrazabilidadOtById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param trazabilidadOt {@link SmpaotTrazabilidadOt}
	 * @throws SmException {@link SmException}
	 */
	public void validateTrazabilidadOt(SmpaotTrazabilidadOt trazabilidadOt) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param trazabilidadOt {@link SmpaotTrazabilidadOt}
	 * @throws SmException {@link SmException}
	 */
	public void saveTrazabilidadOt(SmpaotTrazabilidadOt trazabilidadOt) throws SmException;
	
	/**
	 * Puede borrar registro TrazabilidadOt
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteTrazabilidadOt(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaotTrazabilidadOt#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteTrazabilidadOt(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar TrazabilidadOt
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countTrazabilidadOt(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotTrazabilidadOt> findEntriesTrazabilidadOt(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos FormularioIngreso
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad FormularioIngreso buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaotFormularioIngreso getFormularioIngresoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param formularioIngreso {@link SmpaotFormularioIngreso}
	 * @throws SmException {@link SmException}
	 */
	public void validateFormularioIngreso(SmpaotFormularioIngreso formularioIngreso) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param formularioIngreso {@link SmpaotFormularioIngreso}
	 * @throws SmException {@link SmException}
	 */
	public void saveFormularioIngreso(SmpaotFormularioIngreso formularioIngreso) throws SmException;
	
	/**
	 * Puede borrar registro FormularioIngreso
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteFormularioIngreso(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaotFormularioIngreso#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteFormularioIngreso(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar FormularioIngreso
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countFormularioIngreso(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotFormularioIngreso> findEntriesFormularioIngreso(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos FormularioSalida
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad FormularioSalida buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaotFormularioSalida getFormularioSalidaById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param formularioSalida {@link SmpaotFormularioSalida}
	 * @throws SmException {@link SmException}
	 */
	public void validateFormularioSalida(SmpaotFormularioSalida formularioSalida) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param formularioSalida {@link SmpaotFormularioSalida}
	 * @throws SmException {@link SmException}
	 */
	public void saveFormularioSalida(SmpaotFormularioSalida formularioSalida) throws SmException;
	
	/**
	 * Puede borrar registro FormularioSalida
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteFormularioSalida(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaotFormularioSalida#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteFormularioSalida(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar FormularioSalida
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countFormularioSalida(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotFormularioSalida> findEntriesFormularioSalida(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos RepuestosOt
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad RepuestosOt buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaotRepuestosOt getRepuestosOtById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param repuestosOt {@link SmpaotRepuestosOt}
	 * @throws SmException {@link SmException}
	 */
	public void validateRepuestosOt(SmpaotRepuestosOt repuestosOt) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param repuestosOt {@link SmpaotRepuestosOt}
	 * @throws SmException {@link SmException}
	 */
	public void saveRepuestosOt(SmpaotRepuestosOt repuestosOt) throws SmException;
	
	/**
	 * Puede borrar registro RepuestosOt
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteRepuestosOt(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaotRepuestosOt#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteRepuestosOt(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar RepuestosOt
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countRepuestosOt(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotRepuestosOt> findEntriesRepuestosOt(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos ServiciosOt
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad ServiciosOt buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaotServiciosOt getServiciosOtById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param serviciosOt {@link SmpaotServiciosOt}
	 * @throws SmException {@link SmException}
	 */
	public void validateServiciosOt(SmpaotServiciosOt serviciosOt) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param serviciosOt {@link SmpaotServiciosOt}
	 * @throws SmException {@link SmException}
	 */
	public void saveServiciosOt(SmpaotServiciosOt serviciosOt) throws SmException;
	
	/**
	 * Puede borrar registro ServiciosOt
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteServiciosOt(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaotServiciosOt#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteServiciosOt(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar ServiciosOt
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countServiciosOt(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotServiciosOt> findEntriesServiciosOt(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Contrato
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Contrato buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaotContrato getContratoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param contrato {@link SmpaotContrato}
	 * @throws SmException {@link SmException}
	 */
	public void validateContrato(SmpaotContrato contrato) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param contrato {@link SmpaotContrato}
	 * @throws SmException {@link SmException}
	 */
	public void saveContrato(SmpaotContrato contrato) throws SmException;
	
	/**
	 * Puede borrar registro Contrato
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeleteContrato(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaotContrato#id}
	 * @throws SmException {@link SmException}
	 */
	public void deleteContrato(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Contrato
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countContrato(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotContrato> findEntriesContrato(List<FilterItem> filterList, SmPagination pagination) throws SmException;
		
	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */
	
	/**
	 * Consulta Entidad Presupuesto buscando por el Id
	 * @param id Id del registro
	 * @return Registro encontrado. Si no encontro retorna NULL
	 */
	public SmpaotPresupuesto getPresupuestoById(Long id) throws SmException;
	
	/**
	 * Valida las reglas de negocio para poder guardar la entidad
	 * @param presupuesto {@link SmpaotPresupuesto}
	 * @throws SmException {@link SmException}
	 */
	public void validatePresupuesto(SmpaotPresupuesto presupuesto) throws SmException;	
	
	/**
	 * Guarda o actualiza en BD la entidad 
	 * @param presupuesto {@link SmpaotPresupuesto}
	 * @throws SmException {@link SmException}
	 */
	public void savePresupuesto(SmpaotPresupuesto presupuesto) throws SmException;
	
	/**
	 * Puede borrar registro Presupuesto
	 * @param id id de la entidad master que sera borrada
	 * @return true si puede borrar.
	 * @throws SmException arroja excepcion en caso de que el registro no pueda ser borrado
	 */
	public boolean canDeletePresupuesto(Long id) throws SmException;	
	
	/**
	 * Borrado logico del registro
	 * @param id {@link SmpaotPresupuesto#id}
	 * @throws SmException {@link SmException}
	 */
	public void deletePresupuesto(Long id) throws SmException;	
	
	/* **********************************************************************
	 * Metodos para Listar Presupuesto
	 * ******************************************************************* */
	
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a hacer el conteo.
	 * @return Conteo de los Maestros segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public int countPresupuesto(List<FilterItem> filterList) throws SmException;		
	
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList Lista de los parametros por los que se va a filtrar el maestro
	 * @param pagination Clase que permite la paginacion, mapea el pageable 
	 * @return Lista de la entidad Maestro segun los filtros aplicados
	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotPresupuesto> findEntriesPresupuesto(List<FilterItem> filterList, SmPagination pagination) throws SmException;
	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpaotEntidad
	 * @param codigo {@link SmpaotEntidad#codigo}
	 * @param nombre {@link SmpaotEntidad#nombre}
	 * @return {@link SmpaotEntidad#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createEntidad(
			String codigo
			,String nombre
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpaotTaller
	 * @param codigo {@link SmpaotTaller#codigo}
	 * @param nombre {@link SmpaotTaller#nombre}
	 * @return {@link SmpaotTaller#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createTaller(
			String codigo
			,String nombre
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpaotTipoMantenimiento
	 * @param codigo {@link SmpaotTipoMantenimiento#codigo}
	 * @param nombre {@link SmpaotTipoMantenimiento#nombre}
	 * @return {@link SmpaotTipoMantenimiento#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createTipoMantenimiento(
			String codigo
			,String nombre
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpaotTrazabilidadOt
	 * @param otId {@link SmpaotTrazabilidadOt#otId}
	 * @param usuario {@link SmpaotTrazabilidadOt#usuario}
	 * @param descripcion {@link SmpaotTrazabilidadOt#descripcion}
	 * @param notas {@link SmpaotTrazabilidadOt#notas}
	 * @param fechaLimite {@link SmpaotTrazabilidadOt#fechaLimite}
	 * @return {@link SmpaotTrazabilidadOt#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createTrazabilidadOt(
			Long otId
			,String usuario
			,String descripcion
			,String notas
			,LocalDateTime fechaLimite
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpaotFormularioSalida
	 * @param otId {@link SmpaotFormularioSalida#otId}
	 * @param usuario {@link SmpaotFormularioSalida#usuario}
	 * @param formularioIngresoId {@link SmpaotFormularioSalida#formularioIngreso}
	 * @return {@link SmpaotFormularioSalida#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createFormularioSalida(
			Long otId
			,String usuario
			,Long formularioIngresoId
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpaotRepuestosOt
	 * @param otId {@link SmpaotRepuestosOt#otId}
	 * @param usuario {@link SmpaotRepuestosOt#usuario}
	 * @param codigoRepuesto {@link SmpaotRepuestosOt#codigoRepuesto}
	 * @param nombreRepuesto {@link SmpaotRepuestosOt#nombreRepuesto}
	 * @param unidades {@link SmpaotRepuestosOt#unidades}
	 * @param valorSinIva {@link SmpaotRepuestosOt#valorSinIva}
	 * @param valorIva {@link SmpaotRepuestosOt#valorIva}
	 * @param notas {@link SmpaotRepuestosOt#notas}
	 * @param adicional {@link SmpaotRepuestosOt#adicional}
	 * @return {@link SmpaotRepuestosOt#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createRepuestosOt(
			Long otId
			,String usuario
			,String codigoRepuesto
			,String nombreRepuesto
			,Integer unidades
			,Double valorSinIva
			,Double valorIva
			,String notas
			,Boolean adicional
	) throws SmException;

	/**
	 * Crea un registro nuevo en la BD de la entidad SmpaotServiciosOt
	 * @param otId {@link SmpaotServiciosOt#otId}
	 * @param usuario {@link SmpaotServiciosOt#usuario}
	 * @param codigoServicio {@link SmpaotServiciosOt#codigoServicio}
	 * @param nombreServicio {@link SmpaotServiciosOt#nombreServicio}
	 * @param valorSinIva {@link SmpaotServiciosOt#valorSinIva}
	 * @param valorIva {@link SmpaotServiciosOt#valorIva}
	 * @param notas {@link SmpaotServiciosOt#notas}
	 * @param adicional {@link SmpaotServiciosOt#adicional}
	 * @param unidades {@link SmpaotServiciosOt#unidades}
	 * @return {@link SmpaotServiciosOt#id}
	 * @throws SmException {@link SmException}
	 */
	public Long createServiciosOt(
			Long otId
			,String usuario
			,String codigoServicio
			,String nombreServicio
			,Double valorSinIva
			,Double valorIva
			,String notas
			,Boolean adicional
			,Integer unidades
	) throws SmException;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
