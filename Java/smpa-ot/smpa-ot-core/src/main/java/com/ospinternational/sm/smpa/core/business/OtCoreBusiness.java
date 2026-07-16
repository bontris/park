package com.ospinternational.sm.smpa.core.business;

import com.ospinternational.sm.smpa.api.response.ot.SmpaotTrazabilidadOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTipoMantenimientoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotTallerListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotServiciosOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotRepuestosOtListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotEntidadListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotContratoListResponse;
import com.ospinternational.sm.smpa.api.response.ot.SmpaotContratoSlaListResponse;
import com.ospinternational.sm.smpa.api.parameter.ot.SaveSlaListParameter;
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
import com.ospinternational.sm.api.response.ValidationFieldResponse;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.api.response.SmDashboardDataResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.response.DataListResponse;
import com.ospinternational.sm.api.response.CreateItemDataResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.response.ComboItemListResponse;
import com.ospinternational.sm.api.parameter.manager.ManagerParameter;
import com.ospinternational.sm.api.parameter.ValidateFieldParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.data.ValidationField;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase que implementa la logica para realizar la funcionalidad del CORE
 * @author OSP International
 *
 */
public interface OtCoreBusiness {



//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	 * Metodos OrdenTrabajo
	 * ******************************************************************* */
	
	public DataResponse<SmpaotOrdenTrabajoApi> findOrdenTrabajo(LongParameter parameter) throws SmException ;	
	
	public CountResponse countOrdenTrabajo(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaotOrdenTrabajoApi> findEntriesOrdenTrabajo(ListPageParameter parameter) throws SmException ;

	public ValidationFieldResponse validateFieldOrdenTrabajo(ValidateFieldParameter parameter) throws SmException ;
	

	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */
	
	public DataResponse<SmpaotEntidadApi> findEntidad(LongParameter parameter) throws SmException ;	
	
	public CountResponse countEntidad(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaotEntidadApi> findEntriesEntidad(ListPageParameter parameter) throws SmException ;

	public IdResponse saveEntidad(DataParameter<SmpaotEntidadApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteEntidad(LongParameter parameter) throws SmException;

	public IdResponse createEntidad(SmpaotEntidadCreateParameter parameter) throws SmException;
	

	public SmpaotEntidadListResponse findAllEntidad(SmBaseParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos Taller
	 * ******************************************************************* */
	
	public DataResponse<SmpaotTallerApi> findTaller(LongParameter parameter) throws SmException ;	
	
	public CountResponse countTaller(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaotTallerApi> findEntriesTaller(ListPageParameter parameter) throws SmException ;

	public IdResponse saveTaller(DataParameter<SmpaotTallerApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteTaller(LongParameter parameter) throws SmException;

	public IdResponse createTaller(SmpaotTallerCreateParameter parameter) throws SmException;
	

	public SmpaotTallerListResponse findAllTaller(SmBaseParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos TipoMantenimiento
	 * ******************************************************************* */
	
	public DataResponse<SmpaotTipoMantenimientoApi> findTipoMantenimiento(LongParameter parameter) throws SmException ;	
	
	public CountResponse countTipoMantenimiento(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaotTipoMantenimientoApi> findEntriesTipoMantenimiento(ListPageParameter parameter) throws SmException ;

	public IdResponse saveTipoMantenimiento(DataParameter<SmpaotTipoMantenimientoApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteTipoMantenimiento(LongParameter parameter) throws SmException;

	public SmpaotTipoMantenimientoListResponse findAllTipoMantenimiento(SmBaseParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */
	
	public DataResponse<SmpaotTrazabilidadOtApi> findTrazabilidadOt(LongParameter parameter) throws SmException ;	
	
	public CountResponse countTrazabilidadOt(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaotTrazabilidadOtApi> findEntriesTrazabilidadOt(ListPageParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos FormularioIngreso
	 * ******************************************************************* */
	
	public DataResponse<SmpaotFormularioIngresoApi> findFormularioIngreso(LongParameter parameter) throws SmException ;	
	
	public CountResponse countFormularioIngreso(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaotFormularioIngresoApi> findEntriesFormularioIngreso(ListPageParameter parameter) throws SmException ;

	public IdResponse saveFormularioIngreso(DataParameter<SmpaotFormularioIngresoApi> parameter) throws SmException ;
	

	/* **********************************************************************
	 * Metodos FormularioSalida
	 * ******************************************************************* */
	
	public DataResponse<SmpaotFormularioSalidaApi> findFormularioSalida(LongParameter parameter) throws SmException ;	
	
	public CountResponse countFormularioSalida(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaotFormularioSalidaApi> findEntriesFormularioSalida(ListPageParameter parameter) throws SmException ;

	public IdResponse saveFormularioSalida(DataParameter<SmpaotFormularioSalidaApi> parameter) throws SmException ;
	

	/* **********************************************************************
	 * Metodos RepuestosOt
	 * ******************************************************************* */
	
	public DataResponse<SmpaotRepuestosOtApi> findRepuestosOt(LongParameter parameter) throws SmException ;	
	
	public CountResponse countRepuestosOt(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaotRepuestosOtApi> findEntriesRepuestosOt(ListPageParameter parameter) throws SmException ;

	public IdResponse saveRepuestosOt(DataParameter<SmpaotRepuestosOtApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteRepuestosOt(LongParameter parameter) throws SmException;

	/* **********************************************************************
	 * Metodos ServiciosOt
	 * ******************************************************************* */
	
	public DataResponse<SmpaotServiciosOtApi> findServiciosOt(LongParameter parameter) throws SmException ;	
	
	public CountResponse countServiciosOt(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaotServiciosOtApi> findEntriesServiciosOt(ListPageParameter parameter) throws SmException ;

	public IdResponse saveServiciosOt(DataParameter<SmpaotServiciosOtApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteServiciosOt(LongParameter parameter) throws SmException;

	/* **********************************************************************
	 * Metodos Contrato
	 * ******************************************************************* */
	
	public DataResponse<SmpaotContratoApi> findContrato(LongParameter parameter) throws SmException ;	
	
	public CountResponse countContrato(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaotContratoApi> findEntriesContrato(ListPageParameter parameter) throws SmException ;

	public IdResponse saveContrato(DataParameter<SmpaotContratoApi> parameter) throws SmException ;
	

	public SmBaseResponse deleteContrato(LongParameter parameter) throws SmException;

	public SmpaotContratoListResponse findAllContrato(SmBaseParameter parameter) throws SmException ;

	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */
	
	public DataResponse<SmpaotPresupuestoApi> findPresupuesto(LongParameter parameter) throws SmException ;	
	
	public CountResponse countPresupuesto(ListPageParameter parameter) throws SmException ;
	
	public DataListResponse<SmpaotPresupuestoApi> findEntriesPresupuesto(ListPageParameter parameter) throws SmException ;

	public IdResponse savePresupuesto(DataParameter<SmpaotPresupuestoApi> parameter) throws SmException ;
	

	public SmBaseResponse deletePresupuesto(LongParameter parameter) throws SmException;

	/**
	 * Crear Orden de Trabajo	
	*/
	public CreateItemDataResponse crearOT(CrearOtParameter parameter) throws SmException;
	

	/**
	 * Editar descripción de la OT	
	*/
	public SmBaseResponse editarOt(EditarOtParameter parameter) throws SmException;
	

	/**
	 * Actualizar Orden de Trabajo	
	*/
	public CreateItemDataResponse actualizarOT(ActualizarOtParameter parameter) throws SmException;
	

	/**
	 * Crea Formulario Ingreso Vehiculo	
	*/
	public CreateItemDataResponse crearIngreso(CrearIngresoParameter parameter) throws SmException;
	

	/**
	 * Agrega respuesto a una OT	
	*/
	public CreateItemDataResponse agregarRepuesto(AgregarRepuestoParameter parameter) throws SmException;
	

	/**
	 * Agregar Servicio	
	*/
	public CreateItemDataResponse agregarServicio(AgregarServicioParameter parameter) throws SmException;
	

	/**
	 * Crea formulario de salida	
	*/
	public CreateItemDataResponse crearSalida(CrearSalidaParameter parameter) throws SmException;
	

	/**
	 * Consulta registros trazabilidad de una OT	
	*/
	public SmpaotTrazabilidadOtListResponse getTrazabilidadOt(GetTrazabilidadOtParameter parameter) throws SmException;
	

	/**
	 * Consulta lista repuestos de la  OT	
	*/
	public SmpaotRepuestosOtListResponse getRepuestosOT(GetRepuestosOtParameter parameter) throws SmException;
	

	/**
	 * Consulta lista servicios de la  OT	
	*/
	public SmpaotServiciosOtListResponse getServiciosOT(GetServiciosOtParameter parameter) throws SmException;
	

	/**
	 * Consulta posibles estados de una OT	
	*/
	public ComboItemListResponse getNuevosEstadoValidos(LongParameter parameter) throws SmException;
	

	/**
	 * Consulta datos para diferentes partes del tablero de control	
	*/
	public SmDashboardDataResponse getDataTableroControl(GetDataTableroControlParameter parameter) throws SmException;
	

	/**
	 * Carga masivamente facturas a partir de un archivo CSV	
	*/
	public StringResponse cargaMasivaFacturas(CargaMasivaFacturasParameter parameter) throws SmException;
	

	/**
	 * actualiza los datos de vehiculo en las OT abiertas	
	*/
	public SmBaseResponse actualizarDatosVehiculo(ActualizarDatosVehiculoParameter parameter) throws SmException;
	

	/**
	 * Consulta contratos activos	
	*/
	public SmpaotContratoListResponse consultarContratos(ConsultarContratosParameter parameter) throws SmException;
	

	/**
	 * Actualiza los valores de presupuestos	
	*/
	public SmBaseResponse actualizaPresupuesto(ActualizarPresupuestoParameter parameter) throws SmException;
	
	
	/**
	 * Metodo que ejecuta script sql por demanda
	 * @param parameter
	 * @return
	 * @throws SmException
	 */
	public SmBaseResponse updateSchema(StringParameter parameter) throws SmException;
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
	public void smManagerSet(ManagerParameter parameter) throws SmException;
	
	/**
	 * Carga datos iniciales o por defecto
	 * @param parameter
	 * @return
	 * @throws SmException
	 */
	public SmBaseResponse loadInitData(StringParameter parameter) throws SmException;	
	
	
	/**
	 * Proceso o tarea automatica. El metodo se ejecuta de manera asincrona
	 * @param parameter
	 * @return
	 * @throws SmException
	 */
	public SmBaseResponse processTask(StringParameter parameter) throws SmException;

	/* **********************************************************************
	 * Metodos ContratoSla
	 * ******************************************************************* */

	/**
	 * Lista los SLAs de un contrato. parameter.data = contratoId
	 */
	public SmpaotContratoSlaListResponse findSlaByContrato(LongParameter parameter) throws SmException;

	/**
	 * Guarda (upsert) la lista de SLAs de un contrato
	 */
	public SmBaseResponse saveSlaList(SaveSlaListParameter parameter) throws SmException;
}
