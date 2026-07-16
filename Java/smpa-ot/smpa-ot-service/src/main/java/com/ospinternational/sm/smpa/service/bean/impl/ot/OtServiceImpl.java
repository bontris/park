package com.ospinternational.sm.smpa.service.bean.impl.ot;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalDate;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotTrazabilidadOtRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotTipoMantenimientoRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotTallerRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotServiciosOtRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotRepuestosOtRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotPresupuestoRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotOrdenTrabajoRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotFormularioSalidaRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotFormularioIngresoRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotEntidadRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotContratoRepository;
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
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotPrioridadOt;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoOt;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotCategoriaPresupuesto;
import com.ospinternational.sm.smpa.service.bean.ot.OtService;
import com.ospinternational.sm.smpa.service.bean.dao.ot.SmpaotOtDao;
import com.ospinternational.sm.service.util.common.SmServiceApiUtil;
import com.ospinternational.sm.service.common.SmBaseService;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** Service que contiene metodos para entidades del modulo Ot.
 * {@link OtService}
 * @author OSP International
 */
@Service("otService")
@Transactional("customTransactionManager")
public class OtServiceImpl extends SmBaseService implements OtService {
	@Autowired
	private SmpaotOtDao otDao;
	@Autowired
	private SmpaotOrdenTrabajoRepository ordenTrabajoRepository;	
	@Autowired
	private SmpaotEntidadRepository entidadRepository;	
	@Autowired
	private SmpaotTallerRepository tallerRepository;	
	@Autowired
	private SmpaotTipoMantenimientoRepository tipoMantenimientoRepository;	
	@Autowired
	private SmpaotTrazabilidadOtRepository trazabilidadOtRepository;	
	@Autowired
	private SmpaotFormularioIngresoRepository formularioIngresoRepository;	
	@Autowired
	private SmpaotFormularioSalidaRepository formularioSalidaRepository;	
	@Autowired
	private SmpaotRepuestosOtRepository repuestosOtRepository;	
	@Autowired
	private SmpaotServiciosOtRepository serviciosOtRepository;	
	@Autowired
	private SmpaotContratoRepository contratoRepository;	
	@Autowired
	private SmpaotPresupuestoRepository presupuestoRepository;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	public void actualizarTotalesOt(Long otId) throws SmException{
		logger.debug("actualizarTotalesOt:"+otId);
		
		Double subtotalRepuestos = 0.0;
		Double subtotalServicios = 0.0;
		Double totalCotizado = 0.0;
		Double totalCerrado = 0.0;  
		SmpaotOrdenTrabajo ot = getOrdenTrabajoById(otId);
		
		List<SmpaotRepuestosOt> repuestos = repuestosOtRepository.findByOtIdOrderByFecha(otId);
		for (SmpaotRepuestosOt smpaotRepuestosOt : repuestos) {
			subtotalRepuestos += smpaotRepuestosOt.getValorSinIva()+smpaotRepuestosOt.getValorIva();
			totalCotizado += smpaotRepuestosOt.getValorSinIva()+smpaotRepuestosOt.getValorIva();
			if(smpaotRepuestosOt.getAprobado()) totalCerrado += smpaotRepuestosOt.getValorSinIva()+smpaotRepuestosOt.getValorIva();
		}
		
		List<SmpaotServiciosOt> servicios = serviciosOtRepository.findByOtIdOrderByFecha(otId);
		for (SmpaotServiciosOt smpaotServiciosOt : servicios) {
			subtotalServicios += smpaotServiciosOt.getValorSinIva()+smpaotServiciosOt.getValorIva();
			totalCotizado += smpaotServiciosOt.getValorSinIva()+smpaotServiciosOt.getValorIva();
			if(smpaotServiciosOt.getAprobado()) totalCerrado += smpaotServiciosOt.getValorSinIva()+smpaotServiciosOt.getValorIva();			
		}
			
		ot.setSubtotalRepuestos(subtotalRepuestos);
		ot.setSubtotalServicios(subtotalServicios);
		ot.setTotalCotizado(totalCotizado);		
		if(ot.getEstado().equals(SmpaotEstadoOt.CERRADA)) ot.setTotalCerrado(totalCerrado);
		else ot.setTotalCerrado(0.0);		
		ordenTrabajoRepository.save(ot);
		
		//***********************
		//Actualizar presupuestos
		//***********************	
		
//		if(ot.getContratoId()!=null) {
//			SmpaotPresupuesto presupuesto = presupuestoRepository.findByCategoriaAndTallerIdAndEstadoAndContratoId(SmpaotCategoriaPresupuesto.TALLER, ot.getTallerId(), SmpaotEstadoPresupuesto.ACTIVO, ot.getContratoId()); 
//			if(presupuesto != null) {
//				try {
//					presupuesto.setValorReservado(presupuesto.getValorReservado()+ot.getTotalCotizado()); //-ot.getTotalSumadoAPresupuesto()
//					presupuesto.setValorCerrado(presupuesto.getValorCerrado()+ot.getTotalCerrado()); //-ot.getTotalSumadoAPresupuestoCerrado()
//					presupuesto.setMensajesSistema("Ultima actualizacion: ot:"+DateTimeUtils.now());
//					savePresupuesto(presupuesto);		
//				}catch(Exception e) {
//					logger.error("Error calculando presupuesto taller"+e);
//				}
//			}
//	
//			
//			SmpaotPresupuesto presupuesto2 = presupuestoRepository.findByCategoriaAndEntidadIdAndEstadoAndContratoId(SmpaotCategoriaPresupuesto.ENTIDAD, ot.getEntidadId(), SmpaotEstadoPresupuesto.ACTIVO, ot.getContratoId()); 
//			if(presupuesto2 != null) {
//				try {
//					presupuesto2.setValorReservado(presupuesto2.getValorReservado()+ot.getTotalCotizado()); //-ot.getTotalSumadoAPresupuesto()
//					presupuesto2.setValorCerrado(presupuesto2.getValorCerrado()+ot.getTotalCerrado());//-ot.getTotalSumadoAPresupuestoCerrado()
//					presupuesto2.setMensajesSistema("Ultima actualizacion: ot:"+ot.getId());
//					savePresupuesto(presupuesto2);	
//				}catch(Exception e) {
//					logger.error("Error calculando presupuesto entidad"+e);
//				}			
//			}
//			
//			SmpaotPresupuesto presupuesto3 = presupuestoRepository.findByCategoriaAndTallerIdAndEntidadIdAndEstadoAndContratoId(SmpaotCategoriaPresupuesto.TALLER_ENTIDAD, ot.getTallerId(), ot.getEntidadId(), SmpaotEstadoPresupuesto.ACTIVO, ot.getContratoId()); 
//			if(presupuesto3 != null) {
//				try {
//					presupuesto3.setValorReservado(presupuesto3.getValorReservado()+ot.getTotalCotizado());//-ot.getTotalSumadoAPresupuesto()
//					presupuesto3.setValorCerrado(presupuesto3.getValorCerrado()+ot.getTotalCerrado());//-ot.getTotalSumadoAPresupuestoCerrado()
//					presupuesto3.setMensajesSistema("Ultima actualizacion: ot:"+ot.getId());
//					savePresupuesto(presupuesto3);	
//				}catch(Exception e) {
//					logger.error("Error calculando presupuesto taller-entidad"+e);
//				}			
//			}
//			
//			//Actualiza OT
//			//ot.setTotalSumadoAPresupuesto(ot.getTotalCotizado());
//			//ot.setTotalSumadoAPresupuestoCerrado(ot.getTotalCerrado());
//			//ordenTrabajoRepository.save(ot);			
//		
//		}		
	}
	
	public boolean validaPresupuesto(Long otId, double valorSolicitado) throws SmException{
		logger.debug("validaPresupuesto:"+otId);
		SmpaotOrdenTrabajo ot = getOrdenTrabajoById(otId);
		SmpaotPresupuesto presupuesto = presupuestoRepository.findByCategoriaAndTallerIdAndEntidadIdAndEstadoAndContratoId(SmpaotCategoriaPresupuesto.TALLER_ENTIDAD, ot.getTallerId(), ot.getEntidadId(), SmpaotEstadoPresupuesto.ACTIVO, ot.getContratoId());
		if(presupuesto==null) {
			logger.warn("No hay presupuesto para ot "+otId);
			return true;
		}
		double disponible = presupuesto.getValorPresupuesto()-presupuesto.getValorPresupuesto();
		if( valorSolicitado < disponible) {
			logger.info("validaPresupuesto rechaza valor OT"+otId);
			return false;
		}
		return true;
		
	}

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/* **********************************************************************
	 * Metodos OrdenTrabajo
	 * ******************************************************************* */
	
	@Override
	public SmpaotOrdenTrabajo getOrdenTrabajoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getOrdenTrabajoById:%s",id));
		
		SmpaotOrdenTrabajo ordenTrabajo = ordenTrabajoRepository.findOne(id);
		if(ordenTrabajo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.ordentrabajo_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_OrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return ordenTrabajo;
	}

	@Override
	public void saveOrdenTrabajo(SmpaotOrdenTrabajo ordenTrabajo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveOrdenTrabajo:%s",ordenTrabajo));
		
		validateOrdenTrabajo(ordenTrabajo);	
		ordenTrabajoRepository.save(ordenTrabajo);		
	}

	/* **********************************************************************
	 * Metodos para Listar OrdenTrabajo
	 * ******************************************************************* */

	@Override
	public int countOrdenTrabajo(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countOrdenTrabajo:%s", filterList));
		
		return otDao.countOrdenTrabajo(filterList);
	}	
	
	
	@Override
	public List<SmpaotOrdenTrabajo> findEntriesOrdenTrabajo(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesOrdenTrabajo:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesOrdenTrabajo(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */
	
	@Override
	public SmpaotEntidad getEntidadById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getEntidadById:%s",id));
		
		SmpaotEntidad entidad = entidadRepository.findOne(id);
		if(entidad == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.entidad_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return entidad;
	}

	@Override
	public void saveEntidad(SmpaotEntidad entidad) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveEntidad:%s",entidad));
		
		validateEntidad(entidad);	
		entidadRepository.save(entidad);		
	}

	/* **********************************************************************
	 * Metodos para Listar Entidad
	 * ******************************************************************* */

	@Override
	public int countEntidad(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countEntidad:%s", filterList));
		
		return otDao.countEntidad(filterList);
	}	
	
	
	@Override
	public List<SmpaotEntidad> findEntriesEntidad(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesEntidad:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesEntidad(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Taller
	 * ******************************************************************* */
	
	@Override
	public SmpaotTaller getTallerById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getTallerById:%s",id));
		
		SmpaotTaller taller = tallerRepository.findOne(id);
		if(taller == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.taller_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return taller;
	}

	@Override
	public void saveTaller(SmpaotTaller taller) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveTaller:%s",taller));
		
		validateTaller(taller);	
		tallerRepository.save(taller);		
	}

	/* **********************************************************************
	 * Metodos para Listar Taller
	 * ******************************************************************* */

	@Override
	public int countTaller(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countTaller:%s", filterList));
		
		return otDao.countTaller(filterList);
	}	
	
	
	@Override
	public List<SmpaotTaller> findEntriesTaller(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTaller:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesTaller(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos TipoMantenimiento
	 * ******************************************************************* */
	
	@Override
	public SmpaotTipoMantenimiento getTipoMantenimientoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getTipoMantenimientoById:%s",id));
		
		SmpaotTipoMantenimiento tipoMantenimiento = tipoMantenimientoRepository.findOne(id);
		if(tipoMantenimiento == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.tipomantenimiento_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_TipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return tipoMantenimiento;
	}

	@Override
	public void saveTipoMantenimiento(SmpaotTipoMantenimiento tipoMantenimiento) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveTipoMantenimiento:%s",tipoMantenimiento));
		
		validateTipoMantenimiento(tipoMantenimiento);	
		tipoMantenimientoRepository.save(tipoMantenimiento);		
	}

	/* **********************************************************************
	 * Metodos para Listar TipoMantenimiento
	 * ******************************************************************* */

	@Override
	public int countTipoMantenimiento(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countTipoMantenimiento:%s", filterList));
		
		return otDao.countTipoMantenimiento(filterList);
	}	
	
	
	@Override
	public List<SmpaotTipoMantenimiento> findEntriesTipoMantenimiento(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTipoMantenimiento:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesTipoMantenimiento(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */
	
	@Override
	public SmpaotTrazabilidadOt getTrazabilidadOtById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getTrazabilidadOtById:%s",id));
		
		SmpaotTrazabilidadOt trazabilidadOt = trazabilidadOtRepository.findOne(id);
		if(trazabilidadOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.trazabilidadot_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return trazabilidadOt;
	}

	@Override
	public void saveTrazabilidadOt(SmpaotTrazabilidadOt trazabilidadOt) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveTrazabilidadOt:%s",trazabilidadOt));
		
		validateTrazabilidadOt(trazabilidadOt);	
		trazabilidadOtRepository.save(trazabilidadOt);		
	}

	/* **********************************************************************
	 * Metodos para Listar TrazabilidadOt
	 * ******************************************************************* */

	@Override
	public int countTrazabilidadOt(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countTrazabilidadOt:%s", filterList));
		
		return otDao.countTrazabilidadOt(filterList);
	}	
	
	
	@Override
	public List<SmpaotTrazabilidadOt> findEntriesTrazabilidadOt(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTrazabilidadOt:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesTrazabilidadOt(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos FormularioIngreso
	 * ******************************************************************* */
	
	@Override
	public SmpaotFormularioIngreso getFormularioIngresoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getFormularioIngresoById:%s",id));
		
		SmpaotFormularioIngreso formularioIngreso = formularioIngresoRepository.findOne(id);
		if(formularioIngreso == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.formularioingreso_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_FormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return formularioIngreso;
	}

	@Override
	public void saveFormularioIngreso(SmpaotFormularioIngreso formularioIngreso) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveFormularioIngreso:%s",formularioIngreso));
		
		validateFormularioIngreso(formularioIngreso);	
		formularioIngresoRepository.save(formularioIngreso);		
	}

	/* **********************************************************************
	 * Metodos para Listar FormularioIngreso
	 * ******************************************************************* */

	@Override
	public int countFormularioIngreso(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countFormularioIngreso:%s", filterList));
		
		return otDao.countFormularioIngreso(filterList);
	}	
	
	
	@Override
	public List<SmpaotFormularioIngreso> findEntriesFormularioIngreso(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesFormularioIngreso:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesFormularioIngreso(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos FormularioSalida
	 * ******************************************************************* */
	
	@Override
	public SmpaotFormularioSalida getFormularioSalidaById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getFormularioSalidaById:%s",id));
		
		SmpaotFormularioSalida formularioSalida = formularioSalidaRepository.findOne(id);
		if(formularioSalida == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.formulariosalida_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return formularioSalida;
	}

	@Override
	public void saveFormularioSalida(SmpaotFormularioSalida formularioSalida) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveFormularioSalida:%s",formularioSalida));
		
		validateFormularioSalida(formularioSalida);	
		formularioSalidaRepository.save(formularioSalida);		
	}

	/* **********************************************************************
	 * Metodos para Listar FormularioSalida
	 * ******************************************************************* */

	@Override
	public int countFormularioSalida(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countFormularioSalida:%s", filterList));
		
		return otDao.countFormularioSalida(filterList);
	}	
	
	
	@Override
	public List<SmpaotFormularioSalida> findEntriesFormularioSalida(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesFormularioSalida:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesFormularioSalida(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos RepuestosOt
	 * ******************************************************************* */
	
	@Override
	public SmpaotRepuestosOt getRepuestosOtById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getRepuestosOtById:%s",id));
		
		SmpaotRepuestosOt repuestosOt = repuestosOtRepository.findOne(id);
		if(repuestosOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.repuestosot_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_RepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return repuestosOt;
	}

	@Override
	public void saveRepuestosOt(SmpaotRepuestosOt repuestosOt) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveRepuestosOt:%s",repuestosOt));
		
		validateRepuestosOt(repuestosOt);	
		repuestosOtRepository.save(repuestosOt);		
	}

	/* **********************************************************************
	 * Metodos para Listar RepuestosOt
	 * ******************************************************************* */

	@Override
	public int countRepuestosOt(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countRepuestosOt:%s", filterList));
		
		return otDao.countRepuestosOt(filterList);
	}	
	
	
	@Override
	public List<SmpaotRepuestosOt> findEntriesRepuestosOt(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesRepuestosOt:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesRepuestosOt(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos ServiciosOt
	 * ******************************************************************* */
	
	@Override
	public SmpaotServiciosOt getServiciosOtById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getServiciosOtById:%s",id));
		
		SmpaotServiciosOt serviciosOt = serviciosOtRepository.findOne(id);
		if(serviciosOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.serviciosot_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return serviciosOt;
	}

	@Override
	public void saveServiciosOt(SmpaotServiciosOt serviciosOt) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveServiciosOt:%s",serviciosOt));
		
		validateServiciosOt(serviciosOt);	
		serviciosOtRepository.save(serviciosOt);		
	}

	/* **********************************************************************
	 * Metodos para Listar ServiciosOt
	 * ******************************************************************* */

	@Override
	public int countServiciosOt(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countServiciosOt:%s", filterList));
		
		return otDao.countServiciosOt(filterList);
	}	
	
	
	@Override
	public List<SmpaotServiciosOt> findEntriesServiciosOt(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesServiciosOt:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesServiciosOt(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Contrato
	 * ******************************************************************* */
	
	@Override
	public SmpaotContrato getContratoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getContratoById:%s",id));
		
		SmpaotContrato contrato = contratoRepository.findOne(id);
		if(contrato == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.contrato_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Contrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return contrato;
	}

	@Override
	public void saveContrato(SmpaotContrato contrato) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveContrato:%s",contrato));
		
		validateContrato(contrato);	
		contratoRepository.save(contrato);		
	}

	/* **********************************************************************
	 * Metodos para Listar Contrato
	 * ******************************************************************* */

	@Override
	public int countContrato(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countContrato:%s", filterList));
		
		return otDao.countContrato(filterList);
	}	
	
	
	@Override
	public List<SmpaotContrato> findEntriesContrato(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesContrato:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesContrato(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */
	
	@Override
	public SmpaotPresupuesto getPresupuestoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getPresupuestoById:%s",id));
		
		SmpaotPresupuesto presupuesto = presupuestoRepository.findOne(id);
		if(presupuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.presupuesto_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Presupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return presupuesto;
	}

	@Override
	public void savePresupuesto(SmpaotPresupuesto presupuesto) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("savePresupuesto:%s",presupuesto));
		
		validatePresupuesto(presupuesto);	
		presupuestoRepository.save(presupuesto);		
	}

	/* **********************************************************************
	 * Metodos para Listar Presupuesto
	 * ******************************************************************* */

	@Override
	public int countPresupuesto(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countPresupuesto:%s", filterList));
		
		return otDao.countPresupuesto(filterList);
	}	
	
	
	@Override
	public List<SmpaotPresupuesto> findEntriesPresupuesto(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesPresupuesto:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesPresupuesto(filterList, pageable);
	}

	/* **********************************************************************
	/* Metodos Validate
	/* ******************************************************************* */

	@Override
	public void validateOrdenTrabajo(SmpaotOrdenTrabajo ordenTrabajo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateOrdenTrabajo:%s", ordenTrabajo));

		if (ordenTrabajo == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1OrdenTrabajo: ***
		
		if(ordenTrabajo.getPlaca() == null) {
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, "Placa no puede ser NULL");
		}
		
		//valida si el estado es facturada
		if(!SmpaotEstadoOt.FACTURADA.equals(ordenTrabajo.getEstado())) {
			//No s epuede editar si la OT ya esta cerrada
			if(ordenTrabajo.getCierre() != null) {
				throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "No se puede editar una OT cerrada");
			}
		}
		
		//Valida que no haya ordenes de trabajo abiertas con la misma placa
		if(ordenTrabajo.getId()==null) {	
			/*if(ordenTrabajoRepository.countByPlacaAndCierreIsNull(ordenTrabajo.getPlaca()) > 0) {
				throw new SmException(SmExceptionCodes.CODE_DUPLICATED, "Ya existe una orden de trabajo para esa placa");
			}*/
			
			if(ordenTrabajo.getEstado()==null) ordenTrabajo.setEstado(SmpaotEstadoOt.CREACION);	
			LocalDateTime now = DateTimeUtils.now();
			//Asigna codigo unico con placa y fecha hasta el minuto. Asi, si llegan peticiones simulateas solo permite crear una porque en DB el campo es UNIQUE
			//Para crear otra OT para la misma placa se debe esperar 1 minuto
			ordenTrabajo.setCodigoUnico(ordenTrabajo.getPlaca()+"-"+now.getYear()+"-"+now.getDayOfYear()+":"+now.getHour()+"-"+now.getMinute());
		}	
		
//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(ordenTrabajo.getCreacion() == null) ordenTrabajo.setCreacion(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateOrdenTrabajo: ***
		
		//Si cambia a estado cerrrada o cancelada se setea fecha de cierre que es el campo utilizado para identificar si la OT esta cerrada o abierta
		if(ordenTrabajo.getEstado().equals(SmpaotEstadoOt.CERRADA) || ordenTrabajo.getEstado().equals(SmpaotEstadoOt.CANCELADA)) {
			ordenTrabajo.setCierre(DateTimeUtils.now());
		}
		
		if(ordenTrabajo.getPrioridad() == null) ordenTrabajo.setPrioridad(SmpaotPrioridadOt.NORMAL);
		if(ordenTrabajo.getAlarma()==null) ordenTrabajo.setAlarma(false);
		if(ordenTrabajo.getSubtotalRepuestos()==null) ordenTrabajo.setSubtotalRepuestos(0.0);
		if(ordenTrabajo.getSubtotalServicios()==null) ordenTrabajo.setSubtotalServicios(0.0);
		if(ordenTrabajo.getTotalCotizado() == null) ordenTrabajo.setTotalCotizado(0.0);
		if(ordenTrabajo.getTotalCerrado() == null) ordenTrabajo.setTotalCerrado(0.0);
		if(ordenTrabajo.getTotalSumadoAPresupuesto() == null) ordenTrabajo.setTotalSumadoAPresupuesto(0.0);
		if(ordenTrabajo.getTotalSumadoAPresupuestoCerrado() == null) ordenTrabajo.setTotalSumadoAPresupuestoCerrado(0.0);
		
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateEntidad(SmpaotEntidad entidad) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateEntidad:%s", entidad));

		if (entidad == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (entidad.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmpaotEntidad entidadCurrent = entidadRepository.findByCodigo(entidad.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (entidadCurrent != null)
			if (entidadCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ entidadCurrent.getCodigo());
			}
			else {
				if ( entidadCurrent.getCodigo().equals(entidad.getCodigo()) &&
					 !entidadCurrent.getId().equals(entidad.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ entidadCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateTaller(SmpaotTaller taller) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateTaller:%s", taller));

		if (taller == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (taller.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmpaotTaller tallerCurrent = tallerRepository.findByCodigo(taller.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (tallerCurrent != null)
			if (tallerCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ tallerCurrent.getCodigo());
			}
			else {
				if ( tallerCurrent.getCodigo().equals(taller.getCodigo()) &&
					 !tallerCurrent.getId().equals(taller.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ tallerCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateTipoMantenimiento(SmpaotTipoMantenimiento tipoMantenimiento) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateTipoMantenimiento:%s", tipoMantenimiento));

		if (tipoMantenimiento == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1TipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (tipoMantenimiento.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmpaotTipoMantenimiento tipoMantenimientoCurrent = tipoMantenimientoRepository.findByCodigo(tipoMantenimiento.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (tipoMantenimientoCurrent != null)
			if (tipoMantenimientoCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ tipoMantenimientoCurrent.getCodigo());
			}
			else {
				if ( tipoMantenimientoCurrent.getCodigo().equals(tipoMantenimiento.getCodigo()) &&
					 !tipoMantenimientoCurrent.getId().equals(tipoMantenimiento.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ tipoMantenimientoCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateTipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateTrazabilidadOt(SmpaotTrazabilidadOt trazabilidadOt) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateTrazabilidadOt:%s", trazabilidadOt));

		if (trazabilidadOt == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(trazabilidadOt.getFecha() == null) trazabilidadOt.setFecha(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateFormularioIngreso(SmpaotFormularioIngreso formularioIngreso) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateFormularioIngreso:%s", formularioIngreso));

		if (formularioIngreso == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1FormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		formularioIngreso.setFecha(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateFormularioSalida(SmpaotFormularioSalida formularioSalida) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateFormularioSalida:%s", formularioSalida));

		if (formularioSalida == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		formularioSalida.setFecha(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateRepuestosOt(SmpaotRepuestosOt repuestosOt) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateRepuestosOt:%s", repuestosOt));

		if (repuestosOt == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1RepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(repuestosOt.getFecha() == null) repuestosOt.setFecha(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateRepuestosOt: ***
		
		if(repuestosOt.getValorSinIva()==null) repuestosOt.setValorSinIva(0.0);
		if(repuestosOt.getValorIva()==null) repuestosOt.setValorIva(0.0);
		if(repuestosOt.getUnidades()==null) repuestosOt.setUnidades(0);
		if(repuestosOt.getAprobado()==null) repuestosOt.setAprobado(false);
		if(repuestosOt.getAdicional()==null) repuestosOt.setAdicional(false);		

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateServiciosOt(SmpaotServiciosOt serviciosOt) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateServiciosOt:%s", serviciosOt));

		if (serviciosOt == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(serviciosOt.getFecha() == null) serviciosOt.setFecha(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateServiciosOt: ***
		
		if(serviciosOt.getValorSinIva()==null) serviciosOt.setValorSinIva(0.0);
		if(serviciosOt.getValorIva()==null) serviciosOt.setValorIva(0.0);
		if(serviciosOt.getAprobado()==null) serviciosOt.setAprobado(false);
		if(serviciosOt.getAdicional()==null) serviciosOt.setAdicional(false);

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateContrato(SmpaotContrato contrato) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateContrato:%s", contrato));

		if (contrato == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Contrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (contrato.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmpaotContrato contratoCurrent = contratoRepository.findByCodigo(contrato.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (contratoCurrent != null)
			if (contratoCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ contratoCurrent.getCodigo());
			}
			else {
				if ( contratoCurrent.getCodigo().equals(contrato.getCodigo()) &&
					 !contratoCurrent.getId().equals(contrato.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ contratoCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateContrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validatePresupuesto(SmpaotPresupuesto presupuesto) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validatePresupuesto:%s", presupuesto));

		if (presupuesto == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Presupuesto: ***
		
		if(presupuesto.getCategoria() == null) throw new SmException(SmExceptionCodes.PARAMETER_NULL,"Categoria");
		if(presupuesto.getContratoId() == null) throw new SmException(SmExceptionCodes.PARAMETER_NULL,"Contrato");
		
		//***********************************************
		// Validaciones nuevos registros
		//***********************************************
		if(presupuesto.getId()==null) {
			
			//Calcula total de presupuesto
			List<SmpaotPresupuesto> presupuestos = presupuestoRepository.findByCategoriaAndEstadoAndContratoId(SmpaotCategoriaPresupuesto.ENTIDAD, SmpaotEstadoPresupuesto.ACTIVO, presupuesto.getContratoId());
			double sumTotalPresupuesto = presupuestos.stream().map(SmpaotPresupuesto::getValorPresupuesto).mapToDouble(Double::doubleValue).sum();		
			
			if(presupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.ENTIDAD)) {
				if(presupuesto.getEntidadId() == null)  throw new SmException(SmExceptionCodes.PARAMETER_NULL,"Entidad no puede ser null");
				
					SmpaotPresupuesto check = presupuestoRepository.findByCategoriaAndEntidadIdAndEstadoAndContratoId(SmpaotCategoriaPresupuesto.ENTIDAD, presupuesto.getEntidadId(), SmpaotEstadoPresupuesto.ACTIVO, presupuesto.getContratoId());
					if (check != null) {
						if (presupuesto.getId() == null) {
							throw new SmException(SmExceptionCodes.BUSINESS_LOGIC_ERROR, "Ya existe otro presupuesto vigente");
						}else {
							if ( ! check.getId().equals(presupuesto.getId())) {
								throw new SmException(SmExceptionCodes.BUSINESS_LOGIC_ERROR, "Ya existe otro presupuesto vigente");
							}
						}
					}				
			}
			
			if(presupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.TALLER)) {
				if(presupuesto.getTallerId() == null)  throw new SmException(SmExceptionCodes.PARAMETER_NULL,"Taller no puede ser null");
				
					SmpaotPresupuesto check = presupuestoRepository.findByCategoriaAndTallerIdAndEstadoAndContratoId(SmpaotCategoriaPresupuesto.TALLER, presupuesto.getTallerId(), SmpaotEstadoPresupuesto.ACTIVO, presupuesto.getContratoId());
					if (check != null) {
						if (presupuesto.getId() == null) {
							throw new SmException(SmExceptionCodes.BUSINESS_LOGIC_ERROR, "Ya existe otro presupuesto vigente");
						}else {
							if ( ! check.getId().equals(presupuesto.getId())) {
								throw new SmException(SmExceptionCodes.BUSINESS_LOGIC_ERROR, "Ya existe otro presupuesto vigente");
							}
						}
					}
				
					presupuestos = presupuestoRepository.findByCategoriaAndEstadoAndContratoId(SmpaotCategoriaPresupuesto.TALLER, SmpaotEstadoPresupuesto.ACTIVO, presupuesto.getContratoId());
					double sumTotalPresupuestoTaller = presupuestos.stream().map(SmpaotPresupuesto::getValorPresupuesto).mapToDouble(Double::doubleValue).sum();				
					if(sumTotalPresupuesto < (sumTotalPresupuestoTaller+presupuesto.getValorPresupuesto())) throw new SmException(SmExceptionCodes.BUSINESS_LOGIC_ERROR, "presupuesto excede total:"+sumTotalPresupuesto);
					
			}	
			
			if(presupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.TALLER_ENTIDAD)) {
				if(presupuesto.getTallerId() == null)  throw new SmException(SmExceptionCodes.PARAMETER_NULL,"Taller no puede ser null");
				
					SmpaotPresupuesto check = presupuestoRepository.findByCategoriaAndTallerIdAndEntidadIdAndEstadoAndContratoId(SmpaotCategoriaPresupuesto.TALLER_ENTIDAD, presupuesto.getTallerId(), presupuesto.getEntidadId(), SmpaotEstadoPresupuesto.ACTIVO, presupuesto.getContratoId());
					if (check != null) {
						if (presupuesto.getId() == null) {
							throw new SmException(SmExceptionCodes.BUSINESS_LOGIC_ERROR, "Ya existe otro presupuesto vigente");
						}else {
							if ( ! check.getId().equals(presupuesto.getId())) {
								throw new SmException(SmExceptionCodes.BUSINESS_LOGIC_ERROR, "Ya existe otro presupuesto vigente");
							}
						}
					}
					
					presupuestos = presupuestoRepository.findByCategoriaAndEstadoAndContratoId(SmpaotCategoriaPresupuesto.TALLER_ENTIDAD, SmpaotEstadoPresupuesto.ACTIVO, presupuesto.getContratoId());
					double sumTotalPresupuestoTaller = presupuestos.stream().map(SmpaotPresupuesto::getValorPresupuesto).mapToDouble(Double::doubleValue).sum();				
					if(sumTotalPresupuesto < (sumTotalPresupuestoTaller+presupuesto.getValorPresupuesto())) throw new SmException(SmExceptionCodes.BUSINESS_LOGIC_ERROR, "presupuesto excede total:"+sumTotalPresupuesto);
				
			}
		
		}
			

//*** SM-APPBUILDER:USER-CONTENT:END ***
		presupuesto.setUltimaActualizacion(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validatePresupuesto: ***
		if(presupuesto.getValorCerrado()== null) presupuesto.setValorCerrado(0.0);
		if(presupuesto.getValorReservado()== null) presupuesto.setValorReservado(0.0);
		if(presupuesto.getValorPresupuesto()== null) presupuesto.setValorPresupuesto(0.0);
		if(presupuesto.getAlarmaGenerada()==null) presupuesto.setAlarmaGenerada(false);
		if(presupuesto.getEstado()==null) presupuesto.setEstado(SmpaotEstadoPresupuesto.ACTIVO);
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	@Override
	public Long createEntidad(
			String codigo
			,String nombre
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createEntidad:");
		
		SmpaotEntidad entidad = new SmpaotEntidad();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Entidad: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmpaotEntidad entityCheck = entidadRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		entidad.setCodigo(codigo);
		entidad.setNombre(nombre);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveEntidad(entidad);
		return entidad.getId();
	}	

	@Override
	public Long createTaller(
			String codigo
			,String nombre
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createTaller:");
		
		SmpaotTaller taller = new SmpaotTaller();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Taller: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmpaotTaller entityCheck = tallerRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		taller.setCodigo(codigo);
		taller.setNombre(nombre);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveTaller(taller);
		return taller.getId();
	}	

	@Override
	public Long createTipoMantenimiento(
			String codigo
			,String nombre
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createTipoMantenimiento:");
		
		SmpaotTipoMantenimiento tipoMantenimiento = new SmpaotTipoMantenimiento();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_TipoMantenimiento: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmpaotTipoMantenimiento entityCheck = tipoMantenimientoRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		tipoMantenimiento.setCodigo(codigo);
		tipoMantenimiento.setNombre(nombre);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_TipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveTipoMantenimiento(tipoMantenimiento);
		return tipoMantenimiento.getId();
	}	

	@Override
	public Long createTrazabilidadOt(
			Long otId
			,String usuario
			,String descripcion
			,String notas
			,LocalDateTime fechaLimite
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createTrazabilidadOt:");
		
		SmpaotTrazabilidadOt trazabilidadOt = new SmpaotTrazabilidadOt();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_TrazabilidadOt: ***
		
		//Setea fechaFin de los valore snuevos
		List<SmpaotTrazabilidadOt> cambiosSinCerrar = trazabilidadOtRepository.findByOtIdAndFechaFinNullOrderByFecha(otId);
		for (SmpaotTrazabilidadOt smpaotTrazabilidadOt : cambiosSinCerrar) {
			smpaotTrazabilidadOt.setFechaFin(DateTimeUtils.now());
		}
		trazabilidadOtRepository.saveAll(cambiosSinCerrar);


//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		trazabilidadOt.setOtId(otId);
		trazabilidadOt.setUsuario(usuario);
		trazabilidadOt.setDescripcion(descripcion);
		trazabilidadOt.setNotas(notas);
		trazabilidadOt.setFechaLimite(fechaLimite);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveTrazabilidadOt(trazabilidadOt);
		return trazabilidadOt.getId();
	}	

	@Override
	public Long createFormularioSalida(
			Long otId
			,String usuario
			,Long formularioIngresoId
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createFormularioSalida:");
		
		SmpaotFormularioSalida formularioSalida = new SmpaotFormularioSalida();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_FormularioSalida: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		formularioSalida.setOtId(otId);
		formularioSalida.setUsuario(usuario);
		formularioSalida.setFormularioIngresoId(formularioIngresoId);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveFormularioSalida(formularioSalida);
		return formularioSalida.getId();
	}	

	@Override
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
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createRepuestosOt:");
		
		SmpaotRepuestosOt repuestosOt = new SmpaotRepuestosOt();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_RepuestosOt: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		repuestosOt.setOtId(otId);
		repuestosOt.setUsuario(usuario);
		repuestosOt.setCodigoRepuesto(codigoRepuesto);
		repuestosOt.setNombreRepuesto(nombreRepuesto);
		repuestosOt.setUnidades(unidades);
		repuestosOt.setValorSinIva(valorSinIva);
		repuestosOt.setValorIva(valorIva);
		repuestosOt.setNotas(notas);
		repuestosOt.setAdicional(adicional);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_RepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveRepuestosOt(repuestosOt);
		return repuestosOt.getId();
	}	

	@Override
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
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createServiciosOt:");
		
		SmpaotServiciosOt serviciosOt = new SmpaotServiciosOt();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_ServiciosOt: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		serviciosOt.setOtId(otId);
		serviciosOt.setUsuario(usuario);
		serviciosOt.setCodigoServicio(codigoServicio);
		serviciosOt.setNombreServicio(nombreServicio);
		serviciosOt.setValorSinIva(valorSinIva);
		serviciosOt.setValorIva(valorIva);
		serviciosOt.setNotas(notas);
		serviciosOt.setAdicional(adicional);
		serviciosOt.setUnidades(unidades);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveServiciosOt(serviciosOt);
		return serviciosOt.getId();
	}	

	/* **********************************************************************
	/* Metodos Delete
	/* ******************************************************************* */

	@Override
	public void deleteOrdenTrabajo(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteOrdenTrabajo:%s", id));

		SmpaotOrdenTrabajo ordenTrabajo = ordenTrabajoRepository.findOne(id);
		if (ordenTrabajo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.ordentrabajo_doesnt_exist"));

		if (!canDeleteOrdenTrabajo(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		ordenTrabajoRepository.delete(ordenTrabajo);
	}

	@Override
	public void deleteEntidad(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteEntidad:%s", id));

		SmpaotEntidad entidad = entidadRepository.findOne(id);
		if (entidad == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.entidad_doesnt_exist"));

		if (!canDeleteEntidad(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		entidad.setDeleted(true);
		entidadRepository.save(entidad);
	}

	@Override
	public void deleteTaller(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteTaller:%s", id));

		SmpaotTaller taller = tallerRepository.findOne(id);
		if (taller == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.taller_doesnt_exist"));

		if (!canDeleteTaller(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		taller.setDeleted(true);
		tallerRepository.save(taller);
	}

	@Override
	public void deleteTipoMantenimiento(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteTipoMantenimiento:%s", id));

		SmpaotTipoMantenimiento tipoMantenimiento = tipoMantenimientoRepository.findOne(id);
		if (tipoMantenimiento == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.tipomantenimiento_doesnt_exist"));

		if (!canDeleteTipoMantenimiento(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		tipoMantenimiento.setDeleted(true);
		tipoMantenimientoRepository.save(tipoMantenimiento);
	}

	@Override
	public void deleteTrazabilidadOt(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteTrazabilidadOt:%s", id));

		SmpaotTrazabilidadOt trazabilidadOt = trazabilidadOtRepository.findOne(id);
		if (trazabilidadOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.trazabilidadot_doesnt_exist"));

		if (!canDeleteTrazabilidadOt(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		trazabilidadOtRepository.delete(trazabilidadOt);
	}

	@Override
	public void deleteFormularioIngreso(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteFormularioIngreso:%s", id));

		SmpaotFormularioIngreso formularioIngreso = formularioIngresoRepository.findOne(id);
		if (formularioIngreso == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.formularioingreso_doesnt_exist"));

		if (!canDeleteFormularioIngreso(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		formularioIngresoRepository.delete(formularioIngreso);
	}

	@Override
	public void deleteFormularioSalida(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteFormularioSalida:%s", id));

		SmpaotFormularioSalida formularioSalida = formularioSalidaRepository.findOne(id);
		if (formularioSalida == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.formulariosalida_doesnt_exist"));

		if (!canDeleteFormularioSalida(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		formularioSalidaRepository.delete(formularioSalida);
	}

	@Override
	public void deleteRepuestosOt(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteRepuestosOt:%s", id));

		SmpaotRepuestosOt repuestosOt = repuestosOtRepository.findOne(id);
		if (repuestosOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.repuestosot_doesnt_exist"));

		if (!canDeleteRepuestosOt(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		repuestosOt.setDeleted(true);
		repuestosOtRepository.save(repuestosOt);
	}

	@Override
	public void deleteServiciosOt(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteServiciosOt:%s", id));

		SmpaotServiciosOt serviciosOt = serviciosOtRepository.findOne(id);
		if (serviciosOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.serviciosot_doesnt_exist"));

		if (!canDeleteServiciosOt(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		serviciosOt.setDeleted(true);
		serviciosOtRepository.save(serviciosOt);
	}

	@Override
	public void deleteContrato(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteContrato:%s", id));

		SmpaotContrato contrato = contratoRepository.findOne(id);
		if (contrato == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.contrato_doesnt_exist"));

		if (!canDeleteContrato(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		contrato.setDeleted(true);
		contratoRepository.save(contrato);
	}

	@Override
	public void deletePresupuesto(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deletePresupuesto:%s", id));

		SmpaotPresupuesto presupuesto = presupuestoRepository.findOne(id);
		if (presupuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_ot_service.exception.presupuesto_doesnt_exist"));

		if (!canDeletePresupuesto(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		presupuesto.setDeleted(true);
		presupuestoRepository.save(presupuesto);
	}

	/* **********************************************************************
	/* Metodos CanDelete
	/* ******************************************************************* */

	@Override
	public boolean canDeleteOrdenTrabajo(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteOrdenTrabajo:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_OrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteEntidad(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteEntidad:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( ordenTrabajoRepository.existsByEntidadId(id) ) return false;
		if( presupuestoRepository.existsByEntidadId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteTaller(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteTaller:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( ordenTrabajoRepository.existsByTallerId(id) ) return false;
		if( presupuestoRepository.existsByTallerId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteTipoMantenimiento(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteTipoMantenimiento:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( ordenTrabajoRepository.existsByTipoMantenimientoId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_TipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteTrazabilidadOt(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteTrazabilidadOt:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteFormularioIngreso(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteFormularioIngreso:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( formularioSalidaRepository.existsByFormularioIngresoId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_FormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteFormularioSalida(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteFormularioSalida:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteRepuestosOt(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteRepuestosOt:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_RepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteServiciosOt(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteServiciosOt:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteContrato(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteContrato:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( ordenTrabajoRepository.existsByContratoId(id) ) return false;
		if( presupuestoRepository.existsByContratoId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Contrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeletePresupuesto(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeletePresupuesto:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Presupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
