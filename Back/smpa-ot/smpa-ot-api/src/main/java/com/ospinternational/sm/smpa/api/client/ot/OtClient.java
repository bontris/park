package com.ospinternational.sm.smpa.api.client.ot;

import java.util.List;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotTallerCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotEntidadCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetTrazabilidadOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetServiciosOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetRepuestosOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.GetDataTableroControlParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.EditarOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearSalidaParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CrearIngresoParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ConsultarContratosParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.CargaMasivaFacturasParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarServicioParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.AgregarRepuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarPresupuestoParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarOtParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.ActualizarDatosVehiculoParameter;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTrazabilidadOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTipoMantenimientoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotTallerApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotServiciosOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotRepuestosOtApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotPresupuestoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotOrdenTrabajoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioSalidaApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotFormularioIngresoApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotEntidadApi;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotContratoApi;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.data.ValidationField;
import com.ospinternational.sm.api.data.SmDashboardData;
import com.ospinternational.sm.api.data.CreateItemData;
import com.ospinternational.sm.api.data.ComboItem;
import com.ospinternational.sm.api.client.SmBaseApiClient;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Cliente para ejecutar acciones en el microservicio Ot
 * @author OSP International
 *
 */
public interface OtClient extends SmBaseApiClient {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			
	/* **********************************************************************
	 * Metodos CRUD OrdenTrabajo
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad OrdenTrabajo
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaotOrdenTrabajoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaotOrdenTrabajoApi findOrdenTrabajo(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad OrdenTrabajo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countOrdenTrabajo(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad OrdenTrabajo. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaotOrdenTrabajoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Valida (a traves del API) un campo especifico de la entidad OrdenTrabajo
	 * @param parameter Parametro con el nombre del campo y su valor
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public ValidationField validateFieldOrdenTrabajo(ValidateFieldParameter parameter) throws SmException;		
			
	/* **********************************************************************
	 * Metodos CRUD Entidad
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Entidad
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaotEntidadApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaotEntidadApi findEntidad(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Entidad. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countEntidad(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Entidad. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaotEntidadApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaotEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Entidad
	 * @param parameter Parametro API de entrada con la clase POJO Entidad
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveEntidad(DataParameter<SmpaotEntidadApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Entidad
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteEntidad(LongParameter parameter) throws SmException;	
	

	/**
	 * Crea Registro Entidad. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro Entidad 
	 * @return Id del registro creado
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createEntidad(SmpaotEntidadCreateParameter parameter) throws SmException;
	/**
	 * Busca  todos los registros de la entidad EntidadApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmpaotEntidadApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotEntidadApi> findAllEntidad(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Taller
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Taller
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaotTallerApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaotTallerApi findTaller(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Taller. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countTaller(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Taller. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaotTallerApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaotTallerApi> findEntriesTaller(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Taller
	 * @param parameter Parametro API de entrada con la clase POJO Taller
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveTaller(DataParameter<SmpaotTallerApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Taller
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteTaller(LongParameter parameter) throws SmException;	
	

	/**
	 * Crea Registro Taller. Modo SINCRONO. 
	 * @param parameter Parametros de entrada para creacion del Registro Taller 
	 * @return Id del registro creado
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long createTaller(SmpaotTallerCreateParameter parameter) throws SmException;
	/**
	 * Busca  todos los registros de la entidad TallerApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmpaotTallerApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotTallerApi> findAllTaller(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD TipoMantenimiento
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad TipoMantenimiento
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaotTipoMantenimientoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaotTipoMantenimientoApi findTipoMantenimiento(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad TipoMantenimiento. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countTipoMantenimiento(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad TipoMantenimiento. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaotTipoMantenimientoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaotTipoMantenimientoApi> findEntriesTipoMantenimiento(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad TipoMantenimiento
	 * @param parameter Parametro API de entrada con la clase POJO TipoMantenimiento
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveTipoMantenimiento(DataParameter<SmpaotTipoMantenimientoApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad TipoMantenimiento
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteTipoMantenimiento(LongParameter parameter) throws SmException;	
	
	/**
	 * Busca  todos los registros de la entidad TipoMantenimientoApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmpaotTipoMantenimientoApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotTipoMantenimientoApi> findAllTipoMantenimiento(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD TrazabilidadOt
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad TrazabilidadOt
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaotTrazabilidadOtApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaotTrazabilidadOtApi findTrazabilidadOt(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad TrazabilidadOt. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countTrazabilidadOt(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad TrazabilidadOt. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaotTrazabilidadOtApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(ListPageParameter parameter) throws SmException;
	
	
			
	/* **********************************************************************
	 * Metodos CRUD FormularioIngreso
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad FormularioIngreso
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaotFormularioIngresoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaotFormularioIngresoApi findFormularioIngreso(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad FormularioIngreso. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countFormularioIngreso(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad FormularioIngreso. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaotFormularioIngresoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad FormularioIngreso
	 * @param parameter Parametro API de entrada con la clase POJO FormularioIngreso
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveFormularioIngreso(DataParameter<SmpaotFormularioIngresoApi> parameter) throws SmException;		
			
	/* **********************************************************************
	 * Metodos CRUD FormularioSalida
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad FormularioSalida
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaotFormularioSalidaApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaotFormularioSalidaApi findFormularioSalida(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad FormularioSalida. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countFormularioSalida(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad FormularioSalida. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaotFormularioSalidaApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad FormularioSalida
	 * @param parameter Parametro API de entrada con la clase POJO FormularioSalida
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveFormularioSalida(DataParameter<SmpaotFormularioSalidaApi> parameter) throws SmException;		
			
	/* **********************************************************************
	 * Metodos CRUD RepuestosOt
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad RepuestosOt
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaotRepuestosOtApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaotRepuestosOtApi findRepuestosOt(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad RepuestosOt. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countRepuestosOt(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad RepuestosOt. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaotRepuestosOtApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaotRepuestosOtApi> findEntriesRepuestosOt(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad RepuestosOt
	 * @param parameter Parametro API de entrada con la clase POJO RepuestosOt
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveRepuestosOt(DataParameter<SmpaotRepuestosOtApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad RepuestosOt
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteRepuestosOt(LongParameter parameter) throws SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD ServiciosOt
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad ServiciosOt
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaotServiciosOtApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaotServiciosOtApi findServiciosOt(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad ServiciosOt. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countServiciosOt(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad ServiciosOt. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaotServiciosOtApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaotServiciosOtApi> findEntriesServiciosOt(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad ServiciosOt
	 * @param parameter Parametro API de entrada con la clase POJO ServiciosOt
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveServiciosOt(DataParameter<SmpaotServiciosOtApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad ServiciosOt
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteServiciosOt(LongParameter parameter) throws SmException;	
	
			
	/* **********************************************************************
	 * Metodos CRUD Contrato
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Contrato
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaotContratoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaotContratoApi findContrato(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Contrato. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countContrato(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Contrato. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaotContratoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaotContratoApi> findEntriesContrato(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Contrato
	 * @param parameter Parametro API de entrada con la clase POJO Contrato
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long saveContrato(DataParameter<SmpaotContratoApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Contrato
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deleteContrato(LongParameter parameter) throws SmException;	
	
	/**
	 * Busca  todos los registros de la entidad ContratoApi
	 * @param parameter Parametro API basico
	 * @return Lista {@link SmpaotContratoApi}
 	 * @throws SmException {@link SmException}
	 */
	public List<SmpaotContratoApi> findAllContrato(SmBaseParameter parameter) throws SmException;
			
	/* **********************************************************************
	 * Metodos CRUD Presupuesto
	 * ******************************************************************* */		
	
	/**
	 * Busca (a traves del API) un registro de la Entidad Presupuesto
	 * @param parameter Parametro API de entrada con el id del registro a consultar
	 * @return POJO del registro {@link SmpaotPresupuestoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public SmpaotPresupuestoApi findPresupuesto(LongParameter parameter) throws SmException;
	
	/**
	 * Consulta el numero de registros (a traves del API) de una lista de registros de la entidad Presupuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros. Los datos d epaginacion no son necesarios. {@link ListPageParameter}
	 * @return Numero de registros encontrados
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Integer countPresupuesto(ListPageParameter parameter) throws SmException;	
	
	/**
	 * Busca (a traves del API) una lista de registros de la entidad Presupuesto. La lista corresponde a una lista de filtros y a una configuracion de paginacion
	 * @param parameter Parametro API con los filtros y los datos de paginacion necesarios para la consulta{@link ListPageParameter}
	 * @return Lista {@link SmpaotPresupuestoApi}
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public List<SmpaotPresupuestoApi> findEntriesPresupuesto(ListPageParameter parameter) throws SmException;
	
	

	/**
	 * Guarda (a traves del API) un registro de la Entidad Presupuesto
	 * @param parameter Parametro API de entrada con la clase POJO Presupuesto
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public Long savePresupuesto(DataParameter<SmpaotPresupuestoApi> parameter) throws SmException;		

	/**
	 * Elimina (a traves del API) un registro de la Entidad Presupuesto
	 * @param parameter Parametro API de entrada con el id del registro a eliminar
	 * @throws SmException Excepcion generada en el servicio remoto
	 */
	public void deletePresupuesto(LongParameter parameter) throws SmException;	
	

	/**
	 * Crear Orden de Trabajo	
	*/
	public CreateItemData crearOT(CrearOtParameter parameter) throws SmException;

	/**
	 * Editar descripción de la OT	
	*/
	public void editarOt(EditarOtParameter parameter) throws SmException;

	/**
	 * Actualizar Orden de Trabajo	
	*/
	public CreateItemData actualizarOT(ActualizarOtParameter parameter) throws SmException;

	/**
	 * Crea Formulario Ingreso Vehiculo	
	*/
	public CreateItemData crearIngreso(CrearIngresoParameter parameter) throws SmException;

	/**
	 * Agrega respuesto a una OT	
	*/
	public CreateItemData agregarRepuesto(AgregarRepuestoParameter parameter) throws SmException;

	/**
	 * Agregar Servicio	
	*/
	public CreateItemData agregarServicio(AgregarServicioParameter parameter) throws SmException;

	/**
	 * Crea formulario de salida	
	*/
	public CreateItemData crearSalida(CrearSalidaParameter parameter) throws SmException;

	/**
	 * Consulta registros trazabilidad de una OT	
	*/
	public List<SmpaotTrazabilidadOtApi> getTrazabilidadOt(GetTrazabilidadOtParameter parameter) throws SmException;

	/**
	 * Consulta lista repuestos de la  OT	
	*/
	public List<SmpaotRepuestosOtApi> getRepuestosOT(GetRepuestosOtParameter parameter) throws SmException;

	/**
	 * Consulta lista servicios de la  OT	
	*/
	public List<SmpaotServiciosOtApi> getServiciosOT(GetServiciosOtParameter parameter) throws SmException;

	/**
	 * Consulta posibles estados de una OT	
	*/
	public List<ComboItem> getNuevosEstadoValidos(LongParameter parameter) throws SmException;

	/**
	 * Consulta datos para diferentes partes del tablero de control	
	*/
	public SmDashboardData getDataTableroControl(GetDataTableroControlParameter parameter) throws SmException;

	/**
	 * Carga masivamente facturas a partir de un archivo CSV	
	*/
	public String cargaMasivaFacturas(CargaMasivaFacturasParameter parameter) throws SmException;

	/**
	 * actualiza los datos de vehiculo en las OT abiertas	
	*/
	public void actualizarDatosVehiculo(ActualizarDatosVehiculoParameter parameter) throws SmException;

	/**
	 * Consulta contratos activos	
	*/
	public List<SmpaotContratoApi> consultarContratos(ConsultarContratosParameter parameter) throws SmException;

	/**
	 * Actualiza los valores de presupuestos	
	*/
	public void actualizaPresupuesto(ActualizarPresupuestoParameter parameter) throws SmException;

}
