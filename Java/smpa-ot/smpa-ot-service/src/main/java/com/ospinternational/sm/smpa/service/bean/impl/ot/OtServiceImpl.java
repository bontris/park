package com.ospinternational.sm.smpa.service.bean.impl.ot;

import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.service.common.SmBaseService;
import com.ospinternational.sm.service.util.common.SmServiceApiUtil;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.json.common.JsonUtil;
import com.ospinternational.sm.util.string.SmStringUtils;

import com.ospinternational.sm.smpa.service.bean.ot.OtService;
import com.ospinternational.sm.smpa.service.bean.dao.ot.SmpaotOtDao;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotOrdenTrabajo;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotOrdenTrabajoRepository;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotPrioridadOt;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotEntidad;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotEntidadRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTaller;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotTallerRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTrazabilidadOt;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotTrazabilidadOtRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioIngreso;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotFormularioIngresoRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioSalida;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotFormularioSalidaRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotRepuestosOt;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotRepuestosOtRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotServiciosOt;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotServiciosOtRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotPresupuesto;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotPresupuestoRepository;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotCategoriaPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoPresupuesto;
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
	private SmpaotPresupuestoRepository presupuestoRepository;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	public void actualizarTotalesOt(Long otId) throws SmException{
		logger.debug("actualizarTotalesOt:"+otId);
		
		Double subtotalRepuestos = 0.0;
		Double subtotalServicios = 0.0;
		Double totalCotizado = 0.0;
		Double totalCerrado = 0.0;  
		SmpaotOrdenTrabajo ot = getOrdenTrabajoById(otId);
		
		Double valorAnteriorCotizado = ot.getTotalCotizado();
		Double valorAnteriorCerrado = ot.getTotalCerrado();
		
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
		
		SmpaotPresupuesto presupuesto = presupuestoRepository.findByTallerIdAndEstado(ot.getTallerId(), SmpaotEstadoPresupuesto.ACTIVO); 
		if(presupuesto != null) {
			try {
				presupuesto.setValorReservado(presupuesto.getValorReservado()-valorAnteriorCotizado+ot.getTotalCotizado());
				presupuesto.setValorCerrado(presupuesto.getValorCerrado()-valorAnteriorCerrado+ot.getTotalCerrado());
				presupuesto.setMensajesSistema("Ultima actualizacion: ot:"+ot.getId());
				savePresupuesto(presupuesto);		
			}catch(Exception e) {
				logger.error("Error calculando presupuesto taller"+e);
			}
		}

		
		SmpaotPresupuesto presupuesto2 = presupuestoRepository.findByEntidadIdAndEstado(ot.getEntidadId(), SmpaotEstadoPresupuesto.ACTIVO); 
		if(presupuesto2 != null) {
			try {
				presupuesto2.setValorReservado(presupuesto2.getValorReservado()-valorAnteriorCotizado+ot.getTotalCotizado());
				presupuesto2.setValorCerrado(presupuesto2.getValorCerrado()-valorAnteriorCerrado+ot.getTotalCerrado());
				presupuesto2.setMensajesSistema("Ultima actualizacion: ot:"+ot.getId());
				savePresupuesto(presupuesto2);	
			}catch(Exception e) {
				logger.error("Error calculando presupuesto taller"+e);
			}			
		}
	}

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/* **********************************************************************
	 * Metodos OrdenTrabajo
	 * ******************************************************************* */
	
	@Override
	public SmpaotOrdenTrabajo getOrdenTrabajoById(Long id) throws SmException{
		if(isDebug) logger.debug("getOrdenTrabajoById:"+id);
		
		SmpaotOrdenTrabajo ordenTrabajo = ordenTrabajoRepository.findOne(id);
		if(ordenTrabajo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.ordentrabajo_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_OrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return ordenTrabajo;
	}

	@Override
	public void saveOrdenTrabajo(SmpaotOrdenTrabajo ordenTrabajo) throws SmException {
		if(isInfo) logger.info("saveOrdenTrabajo:"+ordenTrabajo);
		
		validateOrdenTrabajo(ordenTrabajo);	
		ordenTrabajoRepository.save(ordenTrabajo);		
	}

	@Override
	public void loadOrdenTrabajoData(SmpaotOrdenTrabajo[] ordenTrabajoArray) throws SmException {
		if(isInfo) logger.info("loadOrdenTrabajoData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataOrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar OrdenTrabajo
	 * ******************************************************************* */

	@Override
	public int countOrdenTrabajo(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countOrdenTrabajo:"+filterList);
		
		return otDao.countOrdenTrabajo(filterList);
	}	
	
	
	@Override
	public List<SmpaotOrdenTrabajo> findEntriesOrdenTrabajo(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesOrdenTrabajo:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesOrdenTrabajo(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Entidad
	 * ******************************************************************* */
	
	@Override
	public SmpaotEntidad getEntidadById(Long id) throws SmException{
		if(isDebug) logger.debug("getEntidadById:"+id);
		
		SmpaotEntidad entidad = entidadRepository.findOne(id);
		if(entidad == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.entidad_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return entidad;
	}

	@Override
	public void saveEntidad(SmpaotEntidad entidad) throws SmException {
		if(isInfo) logger.info("saveEntidad:"+entidad);
		
		validateEntidad(entidad);	
		entidadRepository.save(entidad);		
	}

	@Override
	public void loadEntidadData(SmpaotEntidad[] entidadArray) throws SmException {
		if(isInfo) logger.info("loadEntidadData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Entidad
	 * ******************************************************************* */

	@Override
	public int countEntidad(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countEntidad:"+filterList);
		
		return otDao.countEntidad(filterList);
	}	
	
	
	@Override
	public List<SmpaotEntidad> findEntriesEntidad(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesEntidad:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesEntidad(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Taller
	 * ******************************************************************* */
	
	@Override
	public SmpaotTaller getTallerById(Long id) throws SmException{
		if(isDebug) logger.debug("getTallerById:"+id);
		
		SmpaotTaller taller = tallerRepository.findOne(id);
		if(taller == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.taller_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return taller;
	}

	@Override
	public void saveTaller(SmpaotTaller taller) throws SmException {
		if(isInfo) logger.info("saveTaller:"+taller);
		
		validateTaller(taller);	
		tallerRepository.save(taller);		
	}

	@Override
	public void loadTallerData(SmpaotTaller[] tallerArray) throws SmException {
		if(isInfo) logger.info("loadTallerData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Taller
	 * ******************************************************************* */

	@Override
	public int countTaller(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countTaller:"+filterList);
		
		return otDao.countTaller(filterList);
	}	
	
	
	@Override
	public List<SmpaotTaller> findEntriesTaller(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesTaller:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesTaller(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos TrazabilidadOt
	 * ******************************************************************* */
	
	@Override
	public SmpaotTrazabilidadOt getTrazabilidadOtById(Long id) throws SmException{
		if(isDebug) logger.debug("getTrazabilidadOtById:"+id);
		
		SmpaotTrazabilidadOt trazabilidadOt = trazabilidadOtRepository.findOne(id);
		if(trazabilidadOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.trazabilidadot_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return trazabilidadOt;
	}

	@Override
	public void saveTrazabilidadOt(SmpaotTrazabilidadOt trazabilidadOt) throws SmException {
		if(isInfo) logger.info("saveTrazabilidadOt:"+trazabilidadOt);
		
		validateTrazabilidadOt(trazabilidadOt);	
		trazabilidadOtRepository.save(trazabilidadOt);		
	}

	@Override
	public void loadTrazabilidadOtData(SmpaotTrazabilidadOt[] trazabilidadOtArray) throws SmException {
		if(isInfo) logger.info("loadTrazabilidadOtData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar TrazabilidadOt
	 * ******************************************************************* */

	@Override
	public int countTrazabilidadOt(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countTrazabilidadOt:"+filterList);
		
		return otDao.countTrazabilidadOt(filterList);
	}	
	
	
	@Override
	public List<SmpaotTrazabilidadOt> findEntriesTrazabilidadOt(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesTrazabilidadOt:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesTrazabilidadOt(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos FormularioIngreso
	 * ******************************************************************* */
	
	@Override
	public SmpaotFormularioIngreso getFormularioIngresoById(Long id) throws SmException{
		if(isDebug) logger.debug("getFormularioIngresoById:"+id);
		
		SmpaotFormularioIngreso formularioIngreso = formularioIngresoRepository.findOne(id);
		if(formularioIngreso == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.formularioingreso_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_FormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return formularioIngreso;
	}

	@Override
	public void saveFormularioIngreso(SmpaotFormularioIngreso formularioIngreso) throws SmException {
		if(isInfo) logger.info("saveFormularioIngreso:"+formularioIngreso);
		
		validateFormularioIngreso(formularioIngreso);	
		formularioIngresoRepository.save(formularioIngreso);		
	}

	@Override
	public void loadFormularioIngresoData(SmpaotFormularioIngreso[] formularioIngresoArray) throws SmException {
		if(isInfo) logger.info("loadFormularioIngresoData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar FormularioIngreso
	 * ******************************************************************* */

	@Override
	public int countFormularioIngreso(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countFormularioIngreso:"+filterList);
		
		return otDao.countFormularioIngreso(filterList);
	}	
	
	
	@Override
	public List<SmpaotFormularioIngreso> findEntriesFormularioIngreso(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesFormularioIngreso:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesFormularioIngreso(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos FormularioSalida
	 * ******************************************************************* */
	
	@Override
	public SmpaotFormularioSalida getFormularioSalidaById(Long id) throws SmException{
		if(isDebug) logger.debug("getFormularioSalidaById:"+id);
		
		SmpaotFormularioSalida formularioSalida = formularioSalidaRepository.findOne(id);
		if(formularioSalida == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.formulariosalida_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return formularioSalida;
	}

	@Override
	public void saveFormularioSalida(SmpaotFormularioSalida formularioSalida) throws SmException {
		if(isInfo) logger.info("saveFormularioSalida:"+formularioSalida);
		
		validateFormularioSalida(formularioSalida);	
		formularioSalidaRepository.save(formularioSalida);		
	}

	@Override
	public void loadFormularioSalidaData(SmpaotFormularioSalida[] formularioSalidaArray) throws SmException {
		if(isInfo) logger.info("loadFormularioSalidaData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar FormularioSalida
	 * ******************************************************************* */

	@Override
	public int countFormularioSalida(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countFormularioSalida:"+filterList);
		
		return otDao.countFormularioSalida(filterList);
	}	
	
	
	@Override
	public List<SmpaotFormularioSalida> findEntriesFormularioSalida(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesFormularioSalida:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesFormularioSalida(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos RepuestosOt
	 * ******************************************************************* */
	
	@Override
	public SmpaotRepuestosOt getRepuestosOtById(Long id) throws SmException{
		if(isDebug) logger.debug("getRepuestosOtById:"+id);
		
		SmpaotRepuestosOt repuestosOt = repuestosOtRepository.findOne(id);
		if(repuestosOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.repuestosot_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_RepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return repuestosOt;
	}

	@Override
	public void saveRepuestosOt(SmpaotRepuestosOt repuestosOt) throws SmException {
		if(isInfo) logger.info("saveRepuestosOt:"+repuestosOt);
		
		validateRepuestosOt(repuestosOt);	
		repuestosOtRepository.save(repuestosOt);		
	}

	@Override
	public void loadRepuestosOtData(SmpaotRepuestosOt[] repuestosOtArray) throws SmException {
		if(isInfo) logger.info("loadRepuestosOtData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataRepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar RepuestosOt
	 * ******************************************************************* */

	@Override
	public int countRepuestosOt(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countRepuestosOt:"+filterList);
		
		return otDao.countRepuestosOt(filterList);
	}	
	
	
	@Override
	public List<SmpaotRepuestosOt> findEntriesRepuestosOt(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesRepuestosOt:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesRepuestosOt(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos ServiciosOt
	 * ******************************************************************* */
	
	@Override
	public SmpaotServiciosOt getServiciosOtById(Long id) throws SmException{
		if(isDebug) logger.debug("getServiciosOtById:"+id);
		
		SmpaotServiciosOt serviciosOt = serviciosOtRepository.findOne(id);
		if(serviciosOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.serviciosot_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return serviciosOt;
	}

	@Override
	public void saveServiciosOt(SmpaotServiciosOt serviciosOt) throws SmException {
		if(isInfo) logger.info("saveServiciosOt:"+serviciosOt);
		
		validateServiciosOt(serviciosOt);	
		serviciosOtRepository.save(serviciosOt);		
	}

	@Override
	public void loadServiciosOtData(SmpaotServiciosOt[] serviciosOtArray) throws SmException {
		if(isInfo) logger.info("loadServiciosOtData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar ServiciosOt
	 * ******************************************************************* */

	@Override
	public int countServiciosOt(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countServiciosOt:"+filterList);
		
		return otDao.countServiciosOt(filterList);
	}	
	
	
	@Override
	public List<SmpaotServiciosOt> findEntriesServiciosOt(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesServiciosOt:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesServiciosOt(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Presupuesto
	 * ******************************************************************* */
	
	@Override
	public SmpaotPresupuesto getPresupuestoById(Long id) throws SmException{
		if(isDebug) logger.debug("getPresupuestoById:"+id);
		
		SmpaotPresupuesto presupuesto = presupuestoRepository.findOne(id);
		if(presupuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.presupuesto_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Presupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return presupuesto;
	}

	@Override
	public void savePresupuesto(SmpaotPresupuesto presupuesto) throws SmException {
		if(isInfo) logger.info("savePresupuesto:"+presupuesto);
		
		validatePresupuesto(presupuesto);	
		presupuestoRepository.save(presupuesto);		
	}

	@Override
	public void loadPresupuestoData(SmpaotPresupuesto[] presupuestoArray) throws SmException {
		if(isInfo) logger.info("loadPresupuestoData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataPresupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Presupuesto
	 * ******************************************************************* */

	@Override
	public int countPresupuesto(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countPresupuesto:"+filterList);
		
		return otDao.countPresupuesto(filterList);
	}	
	
	
	@Override
	public List<SmpaotPresupuesto> findEntriesPresupuesto(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesPresupuesto:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return otDao.findEntriesPresupuesto(filterList, pageable);
	}

	/* **********************************************************************
	/* Metodos Validate
	/* ******************************************************************* */

	@Override
	public void validateOrdenTrabajo(SmpaotOrdenTrabajo ordenTrabajo) throws SmException {
		if (isDebug)
			logger.debug("validateOrdenTrabajo:" + ordenTrabajo);

		if (ordenTrabajo == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.ordentrabajo_entity_null"));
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
			List<SmpaotOrdenTrabajo> list = ordenTrabajoRepository.findByPlacaAndCierreIsNull(ordenTrabajo.getPlaca());		
			if(list.size() > 0) {
				throw new SmException(SmExceptionCodes.CODE_DUPLICATED, "Ya existe una orden de trabajo para esa placa");
			}
			
			if(ordenTrabajo.getEstado()==null) ordenTrabajo.setEstado(SmpaotEstadoOt.CREACION);		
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
		
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateEntidad(SmpaotEntidad entidad) throws SmException {
		if (isDebug)
			logger.debug("validateEntidad:" + entidad);

		if (entidad == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.entidad_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (entidad.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.entidad_code_null"));
				
		SmpaotEntidad entidadCurrent = entidadRepository.findByCodigo(entidad.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (entidadCurrent != null)
			if (entidadCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_ot_service.exception.entidad_code_duplicated")	+ entidadCurrent.getCodigo());
			}
			else {
				if (entidadCurrent.getCodigo().equals(entidad.getCodigo())
				&& !entidadCurrent.getId().equals(entidad.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_ot_service.exception.entidad_code_duplicated")+ entidadCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateEntidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateTaller(SmpaotTaller taller) throws SmException {
		if (isDebug)
			logger.debug("validateTaller:" + taller);

		if (taller == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.taller_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (taller.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.taller_code_null"));
				
		SmpaotTaller tallerCurrent = tallerRepository.findByCodigo(taller.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (tallerCurrent != null)
			if (tallerCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_ot_service.exception.taller_code_duplicated")	+ tallerCurrent.getCodigo());
			}
			else {
				if (tallerCurrent.getCodigo().equals(taller.getCodigo())
				&& !tallerCurrent.getId().equals(taller.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_ot_service.exception.taller_code_duplicated")+ tallerCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateTrazabilidadOt(SmpaotTrazabilidadOt trazabilidadOt) throws SmException {
		if (isDebug)
			logger.debug("validateTrazabilidadOt:" + trazabilidadOt);

		if (trazabilidadOt == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.trazabilidadot_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		if(trazabilidadOt.getFecha() == null) trazabilidadOt.setFecha(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateTrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateFormularioIngreso(SmpaotFormularioIngreso formularioIngreso) throws SmException {
		if (isDebug)
			logger.debug("validateFormularioIngreso:" + formularioIngreso);

		if (formularioIngreso == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.formularioingreso_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1FormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		formularioIngreso.setFecha(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateFormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateFormularioSalida(SmpaotFormularioSalida formularioSalida) throws SmException {
		if (isDebug)
			logger.debug("validateFormularioSalida:" + formularioSalida);

		if (formularioSalida == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.formulariosalida_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		formularioSalida.setFecha(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateFormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateRepuestosOt(SmpaotRepuestosOt repuestosOt) throws SmException {
		if (isDebug)
			logger.debug("validateRepuestosOt:" + repuestosOt);

		if (repuestosOt == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.repuestosot_entity_null"));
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
		if (isDebug)
			logger.debug("validateServiciosOt:" + serviciosOt);

		if (serviciosOt == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.serviciosot_entity_null"));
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
	public void validatePresupuesto(SmpaotPresupuesto presupuesto) throws SmException {
		if (isDebug)
			logger.debug("validatePresupuesto:" + presupuesto);

		if (presupuesto == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.presupuesto_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Presupuesto: ***
		
		if(presupuesto.getCategoria() == null) throw new SmException(SmExceptionCodes.PARAMETER_NULL,"Categoria");
		
		if(presupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.ENTIDAD)) {
			if(presupuesto.getEntidadId() == null)  throw new SmException(SmExceptionCodes.PARAMETER_NULL,"Entidad no puede ser null");
			
			if(presupuesto.getEstado().equals(SmpaotEstadoPresupuesto.ACTIVO)) {
				SmpaotPresupuesto check = presupuestoRepository.findByEntidadIdAndEstado(presupuesto.getEntidadId(), SmpaotEstadoPresupuesto.ACTIVO);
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

		}
		
		if(presupuesto.getCategoria().equals(SmpaotCategoriaPresupuesto.TALLER)) {
			if(presupuesto.getTallerId() == null)  throw new SmException(SmExceptionCodes.PARAMETER_NULL,"Taller no puede ser null");
			
			if(presupuesto.getEstado().equals(SmpaotEstadoPresupuesto.ACTIVO)) {
				SmpaotPresupuesto check = presupuestoRepository.findByTallerIdAndEstado(presupuesto.getTallerId(), SmpaotEstadoPresupuesto.ACTIVO);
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
		}		
		
		

//*** SM-APPBUILDER:USER-CONTENT:END ***
		presupuesto.setUltimaActualizacion(DateTimeUtils.now());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validatePresupuesto: ***
		if(presupuesto.getValorCerrado()== null) presupuesto.setValorCerrado(0.0);
		if(presupuesto.getValorReservado()== null) presupuesto.setValorReservado(0.0);
		if(presupuesto.getValorPresupuesto()== null) presupuesto.setValorPresupuesto(0.0);
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	@Override
	public Long createOrdenTrabajo(
			String placa
			,String alias
			,String tallerCode
			) throws SmException {
		if(isDebug) logger.debug("createOrdenTrabajo:");
		
		SmpaotOrdenTrabajo ordenTrabajo = new SmpaotOrdenTrabajo();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_OrdenTrabajo: ***

//TODO

		SmpaotTaller taller = tallerRepository.findByCodigo(tallerCode);
		if(taller == null){
			throw new SmException(SmExceptionCodes.DATA_ERROR, "tallerCode not found:"+tallerCode);
		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		ordenTrabajo.setPlaca(placa);
		ordenTrabajo.setAlias(alias);
		ordenTrabajo.setTallerId(taller.getId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_OrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveOrdenTrabajo(ordenTrabajo);
		return ordenTrabajo.getId();
	}	

	@Override
	public Long createEntidad(
			String codigo
			,String nombre
			) throws SmException {
		if(isDebug) logger.debug("createEntidad:");
		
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
		if(isDebug) logger.debug("createTaller:");
		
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
	public Long createTrazabilidadOt(
			Long otId
			,String usuario
			,String descripcion
			,String notas
			,LocalDateTime fechaLimite
			) throws SmException {
		if(isDebug) logger.debug("createTrazabilidadOt:");
		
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
	public Long createFormularioIngreso(
			Long otId
			,String usuario
			,String placa
			) throws SmException {
		if(isDebug) logger.debug("createFormularioIngreso:");
		
		SmpaotFormularioIngreso formularioIngreso = new SmpaotFormularioIngreso();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_FormularioIngreso: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		formularioIngreso.setOtId(otId);
		formularioIngreso.setUsuario(usuario);
		formularioIngreso.setPlaca(placa);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_FormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveFormularioIngreso(formularioIngreso);
		return formularioIngreso.getId();
	}	

	@Override
	public Long createFormularioSalida(
			Long otId
			,String usuario
			,Long formularioIngresoId
			) throws SmException {
		if(isDebug) logger.debug("createFormularioSalida:");
		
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
		if(isDebug) logger.debug("createRepuestosOt:");
		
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
			) throws SmException {
		if(isDebug) logger.debug("createServiciosOt:");
		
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
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveServiciosOt(serviciosOt);
		return serviciosOt.getId();
	}	

	@Override
	public Long createPresupuesto(
			) throws SmException {
		if(isDebug) logger.debug("createPresupuesto:");
		
		SmpaotPresupuesto presupuesto = new SmpaotPresupuesto();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Presupuesto: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Presupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		savePresupuesto(presupuesto);
		return presupuesto.getId();
	}	

	/* **********************************************************************
	/* Metodos Delete
	/* ******************************************************************* */

	@Override
	public void deleteOrdenTrabajo(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteOrdenTrabajo:" + id);

		SmpaotOrdenTrabajo ordenTrabajo = ordenTrabajoRepository.findOne(id);
		if (ordenTrabajo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.ordentrabajo_doesnt_exist"));

		if (!canDeleteOrdenTrabajo(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		ordenTrabajoRepository.delete(ordenTrabajo);
	}

	@Override
	public void deleteEntidad(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteEntidad:" + id);

		SmpaotEntidad entidad = entidadRepository.findOne(id);
		if (entidad == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.entidad_doesnt_exist"));

		if (!canDeleteEntidad(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		entidad.setDeleted(true);
		entidadRepository.save(entidad);
	}

	@Override
	public void deleteTaller(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteTaller:" + id);

		SmpaotTaller taller = tallerRepository.findOne(id);
		if (taller == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.taller_doesnt_exist"));

		if (!canDeleteTaller(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		taller.setDeleted(true);
		tallerRepository.save(taller);
	}

	@Override
	public void deleteTrazabilidadOt(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteTrazabilidadOt:" + id);

		SmpaotTrazabilidadOt trazabilidadOt = trazabilidadOtRepository.findOne(id);
		if (trazabilidadOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.trazabilidadot_doesnt_exist"));

		if (!canDeleteTrazabilidadOt(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		trazabilidadOtRepository.delete(trazabilidadOt);
	}

	@Override
	public void deleteFormularioIngreso(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteFormularioIngreso:" + id);

		SmpaotFormularioIngreso formularioIngreso = formularioIngresoRepository.findOne(id);
		if (formularioIngreso == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.formularioingreso_doesnt_exist"));

		if (!canDeleteFormularioIngreso(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		formularioIngresoRepository.delete(formularioIngreso);
	}

	@Override
	public void deleteFormularioSalida(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteFormularioSalida:" + id);

		SmpaotFormularioSalida formularioSalida = formularioSalidaRepository.findOne(id);
		if (formularioSalida == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.formulariosalida_doesnt_exist"));

		if (!canDeleteFormularioSalida(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		formularioSalidaRepository.delete(formularioSalida);
	}

	@Override
	public void deleteRepuestosOt(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteRepuestosOt:" + id);

		SmpaotRepuestosOt repuestosOt = repuestosOtRepository.findOne(id);
		if (repuestosOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.repuestosot_doesnt_exist"));

		if (!canDeleteRepuestosOt(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		repuestosOt.setDeleted(true);
		repuestosOtRepository.save(repuestosOt);
	}

	@Override
	public void deleteServiciosOt(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteServiciosOt:" + id);

		SmpaotServiciosOt serviciosOt = serviciosOtRepository.findOne(id);
		if (serviciosOt == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.serviciosot_doesnt_exist"));

		if (!canDeleteServiciosOt(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		serviciosOt.setDeleted(true);
		serviciosOtRepository.save(serviciosOt);
	}

	@Override
	public void deletePresupuesto(Long id) throws SmException {
		if (isInfo)
			logger.info("deletePresupuesto:" + id);

		SmpaotPresupuesto presupuesto = presupuestoRepository.findOne(id);
		if (presupuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_ot_service.exception.presupuesto_doesnt_exist"));

		if (!canDeletePresupuesto(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		presupuesto.setDeleted(true);
		presupuestoRepository.save(presupuesto);
	}

	/* **********************************************************************
	/* Metodos CanDelete
	/* ******************************************************************* */

	@Override
	public boolean canDeleteOrdenTrabajo(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteOrdenTrabajo:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.ordentrabajo_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_OrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteEntidad(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteEntidad:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.entidad_id_null") + id);
		if( ordenTrabajoRepository.existsByEntidadId(id) ) return false;
		if( presupuestoRepository.existsByEntidadId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteTaller(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteTaller:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.taller_id_null") + id);
		if( ordenTrabajoRepository.existsByTallerId(id) ) return false;
		if( presupuestoRepository.existsByTallerId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteTrazabilidadOt(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteTrazabilidadOt:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.trazabilidadot_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteFormularioIngreso(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteFormularioIngreso:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.formularioingreso_id_null") + id);
		if( formularioSalidaRepository.existsByFormularioIngresoId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_FormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteFormularioSalida(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteFormularioSalida:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.formulariosalida_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteRepuestosOt(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteRepuestosOt:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.repuestosot_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_RepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteServiciosOt(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteServiciosOt:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.serviciosot_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeletePresupuesto(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeletePresupuesto:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_ot_service.exception.presupuesto_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Presupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
