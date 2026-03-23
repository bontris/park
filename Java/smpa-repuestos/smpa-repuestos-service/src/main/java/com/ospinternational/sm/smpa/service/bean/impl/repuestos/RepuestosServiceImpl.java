package com.ospinternational.sm.smpa.service.bean.impl.repuestos;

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

import com.ospinternational.sm.smpa.service.bean.repuestos.RepuestosService;
import com.ospinternational.sm.smpa.service.bean.dao.repuestos.SmparepRepuestosDao;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSistema;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSistemaRepository;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSubsistema;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSubsistemaRepository;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoRepuesto;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepTipoRepuestoRepository;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepMarca;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepMarcaRepository;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSerie;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSerieRepository;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoVehiculo;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepTipoVehiculoRepository;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepClaseVehiculo;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepTipoCombustible;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuesto;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepRepuestoRepository;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepUnidades;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuestosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepRepuestosPorTipoVehiculoRepository;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServicio;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepServicioRepository;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServiciosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepServiciosPorTipoVehiculoRepository;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** Service que contiene metodos para entidades del modulo Repuestos.
 * {@link RepuestosService}
 * @author OSP International
 */
@Service("repuestosService")
@Transactional("customTransactionManager")
public class RepuestosServiceImpl extends SmBaseService implements RepuestosService {
	@Autowired
	private SmparepRepuestosDao repuestosDao;
	@Autowired
	private SmparepSistemaRepository sistemaRepository;	
	@Autowired
	private SmparepSubsistemaRepository subsistemaRepository;	
	@Autowired
	private SmparepTipoRepuestoRepository tipoRepuestoRepository;	
	@Autowired
	private SmparepMarcaRepository marcaRepository;	
	@Autowired
	private SmparepSerieRepository serieRepository;	
	@Autowired
	private SmparepTipoVehiculoRepository tipoVehiculoRepository;	
	@Autowired
	private SmparepRepuestoRepository repuestoRepository;	
	@Autowired
	private SmparepRepuestosPorTipoVehiculoRepository repuestosPorTipoVehiculoRepository;	
	@Autowired
	private SmparepServicioRepository servicioRepository;	
	@Autowired
	private SmparepServiciosPorTipoVehiculoRepository serviciosPorTipoVehiculoRepository;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/* **********************************************************************
	 * Metodos Sistema
	 * ******************************************************************* */
	
	@Override
	public SmparepSistema getSistemaById(Long id) throws SmException{
		if(isDebug) logger.debug("getSistemaById:"+id);
		
		SmparepSistema sistema = sistemaRepository.findOne(id);
		if(sistema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.sistema_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Sistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return sistema;
	}

	@Override
	public void saveSistema(SmparepSistema sistema) throws SmException {
		if(isInfo) logger.info("saveSistema:"+sistema);
		
		validateSistema(sistema);	
		sistemaRepository.save(sistema);		
	}

	@Override
	public void loadSistemaData(SmparepSistema[] sistemaArray) throws SmException {
		if(isInfo) logger.info("loadSistemaData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Sistema
	 * ******************************************************************* */

	@Override
	public int countSistema(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countSistema:"+filterList);
		
		return repuestosDao.countSistema(filterList);
	}	
	
	
	@Override
	public List<SmparepSistema> findEntriesSistema(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesSistema:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesSistema(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Subsistema
	 * ******************************************************************* */
	
	@Override
	public SmparepSubsistema getSubsistemaById(Long id) throws SmException{
		if(isDebug) logger.debug("getSubsistemaById:"+id);
		
		SmparepSubsistema subsistema = subsistemaRepository.findOne(id);
		if(subsistema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.subsistema_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Subsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return subsistema;
	}

	@Override
	public void saveSubsistema(SmparepSubsistema subsistema) throws SmException {
		if(isInfo) logger.info("saveSubsistema:"+subsistema);
		
		validateSubsistema(subsistema);	
		subsistemaRepository.save(subsistema);		
	}

	@Override
	public void loadSubsistemaData(SmparepSubsistema[] subsistemaArray) throws SmException {
		if(isInfo) logger.info("loadSubsistemaData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Subsistema
	 * ******************************************************************* */

	@Override
	public int countSubsistema(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countSubsistema:"+filterList);
		
		return repuestosDao.countSubsistema(filterList);
	}	
	
	
	@Override
	public List<SmparepSubsistema> findEntriesSubsistema(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesSubsistema:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesSubsistema(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos TipoRepuesto
	 * ******************************************************************* */
	
	@Override
	public SmparepTipoRepuesto getTipoRepuestoById(Long id) throws SmException{
		if(isDebug) logger.debug("getTipoRepuestoById:"+id);
		
		SmparepTipoRepuesto tipoRepuesto = tipoRepuestoRepository.findOne(id);
		if(tipoRepuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.tiporepuesto_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_TipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return tipoRepuesto;
	}

	@Override
	public void saveTipoRepuesto(SmparepTipoRepuesto tipoRepuesto) throws SmException {
		if(isInfo) logger.info("saveTipoRepuesto:"+tipoRepuesto);
		
		validateTipoRepuesto(tipoRepuesto);	
		tipoRepuestoRepository.save(tipoRepuesto);		
	}

	@Override
	public void loadTipoRepuestoData(SmparepTipoRepuesto[] tipoRepuestoArray) throws SmException {
		if(isInfo) logger.info("loadTipoRepuestoData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar TipoRepuesto
	 * ******************************************************************* */

	@Override
	public int countTipoRepuesto(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countTipoRepuesto:"+filterList);
		
		return repuestosDao.countTipoRepuesto(filterList);
	}	
	
	
	@Override
	public List<SmparepTipoRepuesto> findEntriesTipoRepuesto(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesTipoRepuesto:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesTipoRepuesto(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */
	
	@Override
	public SmparepMarca getMarcaById(Long id) throws SmException{
		if(isDebug) logger.debug("getMarcaById:"+id);
		
		SmparepMarca marca = marcaRepository.findOne(id);
		if(marca == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.marca_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Marca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return marca;
	}

	@Override
	public void saveMarca(SmparepMarca marca) throws SmException {
		if(isInfo) logger.info("saveMarca:"+marca);
		
		validateMarca(marca);	
		marcaRepository.save(marca);		
	}

	@Override
	public void loadMarcaData(SmparepMarca[] marcaArray) throws SmException {
		if(isInfo) logger.info("loadMarcaData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Marca
	 * ******************************************************************* */

	@Override
	public int countMarca(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countMarca:"+filterList);
		
		return repuestosDao.countMarca(filterList);
	}	
	
	
	@Override
	public List<SmparepMarca> findEntriesMarca(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesMarca:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesMarca(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Serie
	 * ******************************************************************* */
	
	@Override
	public SmparepSerie getSerieById(Long id) throws SmException{
		if(isDebug) logger.debug("getSerieById:"+id);
		
		SmparepSerie serie = serieRepository.findOne(id);
		if(serie == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.serie_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Serie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return serie;
	}

	@Override
	public void saveSerie(SmparepSerie serie) throws SmException {
		if(isInfo) logger.info("saveSerie:"+serie);
		
		validateSerie(serie);	
		serieRepository.save(serie);		
	}

	@Override
	public void loadSerieData(SmparepSerie[] serieArray) throws SmException {
		if(isInfo) logger.info("loadSerieData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Serie
	 * ******************************************************************* */

	@Override
	public int countSerie(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countSerie:"+filterList);
		
		return repuestosDao.countSerie(filterList);
	}	
	
	
	@Override
	public List<SmparepSerie> findEntriesSerie(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesSerie:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesSerie(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos TipoVehiculo
	 * ******************************************************************* */
	
	@Override
	public SmparepTipoVehiculo getTipoVehiculoById(Long id) throws SmException{
		if(isDebug) logger.debug("getTipoVehiculoById:"+id);
		
		SmparepTipoVehiculo tipoVehiculo = tipoVehiculoRepository.findOne(id);
		if(tipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.tipovehiculo_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_TipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return tipoVehiculo;
	}

	@Override
	public void saveTipoVehiculo(SmparepTipoVehiculo tipoVehiculo) throws SmException {
		if(isInfo) logger.info("saveTipoVehiculo:"+tipoVehiculo);
		
		validateTipoVehiculo(tipoVehiculo);	
		tipoVehiculoRepository.save(tipoVehiculo);		
	}

	@Override
	public void loadTipoVehiculoData(SmparepTipoVehiculo[] tipoVehiculoArray) throws SmException {
		if(isInfo) logger.info("loadTipoVehiculoData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar TipoVehiculo
	 * ******************************************************************* */

	@Override
	public int countTipoVehiculo(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countTipoVehiculo:"+filterList);
		
		return repuestosDao.countTipoVehiculo(filterList);
	}	
	
	
	@Override
	public List<SmparepTipoVehiculo> findEntriesTipoVehiculo(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesTipoVehiculo:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesTipoVehiculo(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */
	
	@Override
	public SmparepRepuesto getRepuestoById(Long id) throws SmException{
		if(isDebug) logger.debug("getRepuestoById:"+id);
		
		SmparepRepuesto repuesto = repuestoRepository.findOne(id);
		if(repuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.repuesto_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Repuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return repuesto;
	}

	@Override
	public void saveRepuesto(SmparepRepuesto repuesto) throws SmException {
		if(isInfo) logger.info("saveRepuesto:"+repuesto);
		
		validateRepuesto(repuesto);	
		repuestoRepository.save(repuesto);		
	}

	@Override
	public void loadRepuestoData(SmparepRepuesto[] repuestoArray) throws SmException {
		if(isInfo) logger.info("loadRepuestoData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Repuesto
	 * ******************************************************************* */

	@Override
	public int countRepuesto(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countRepuesto:"+filterList);
		
		return repuestosDao.countRepuesto(filterList);
	}	
	
	
	@Override
	public List<SmparepRepuesto> findEntriesRepuesto(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesRepuesto:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesRepuesto(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo
	 * ******************************************************************* */
	
	@Override
	public SmparepRepuestosPorTipoVehiculo getRepuestosPorTipoVehiculoById(Long id) throws SmException{
		if(isDebug) logger.debug("getRepuestosPorTipoVehiculoById:"+id);
		
		SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo = repuestosPorTipoVehiculoRepository.findOne(id);
		if(repuestosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.repuestosportipovehiculo_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_RepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return repuestosPorTipoVehiculo;
	}

	@Override
	public void saveRepuestosPorTipoVehiculo(SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo) throws SmException {
		if(isInfo) logger.info("saveRepuestosPorTipoVehiculo:"+repuestosPorTipoVehiculo);
		
		validateRepuestosPorTipoVehiculo(repuestosPorTipoVehiculo);	
		repuestosPorTipoVehiculoRepository.save(repuestosPorTipoVehiculo);		
	}

	@Override
	public void loadRepuestosPorTipoVehiculoData(SmparepRepuestosPorTipoVehiculo[] repuestosPorTipoVehiculoArray) throws SmException {
		if(isInfo) logger.info("loadRepuestosPorTipoVehiculoData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar RepuestosPorTipoVehiculo
	 * ******************************************************************* */

	@Override
	public int countRepuestosPorTipoVehiculo(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countRepuestosPorTipoVehiculo:"+filterList);
		
		return repuestosDao.countRepuestosPorTipoVehiculo(filterList);
	}	
	
	
	@Override
	public List<SmparepRepuestosPorTipoVehiculo> findEntriesRepuestosPorTipoVehiculo(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesRepuestosPorTipoVehiculo:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesRepuestosPorTipoVehiculo(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Servicio
	 * ******************************************************************* */
	
	@Override
	public SmparepServicio getServicioById(Long id) throws SmException{
		if(isDebug) logger.debug("getServicioById:"+id);
		
		SmparepServicio servicio = servicioRepository.findOne(id);
		if(servicio == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.servicio_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Servicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return servicio;
	}

	@Override
	public void saveServicio(SmparepServicio servicio) throws SmException {
		if(isInfo) logger.info("saveServicio:"+servicio);
		
		validateServicio(servicio);	
		servicioRepository.save(servicio);		
	}

	@Override
	public void loadServicioData(SmparepServicio[] servicioArray) throws SmException {
		if(isInfo) logger.info("loadServicioData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar Servicio
	 * ******************************************************************* */

	@Override
	public int countServicio(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countServicio:"+filterList);
		
		return repuestosDao.countServicio(filterList);
	}	
	
	
	@Override
	public List<SmparepServicio> findEntriesServicio(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesServicio:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesServicio(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo
	 * ******************************************************************* */
	
	@Override
	public SmparepServiciosPorTipoVehiculo getServiciosPorTipoVehiculoById(Long id) throws SmException{
		if(isDebug) logger.debug("getServiciosPorTipoVehiculoById:"+id);
		
		SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo = serviciosPorTipoVehiculoRepository.findOne(id);
		if(serviciosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.serviciosportipovehiculo_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_ServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return serviciosPorTipoVehiculo;
	}

	@Override
	public void saveServiciosPorTipoVehiculo(SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo) throws SmException {
		if(isInfo) logger.info("saveServiciosPorTipoVehiculo:"+serviciosPorTipoVehiculo);
		
		validateServiciosPorTipoVehiculo(serviciosPorTipoVehiculo);	
		serviciosPorTipoVehiculoRepository.save(serviciosPorTipoVehiculo);		
	}

	@Override
	public void loadServiciosPorTipoVehiculoData(SmparepServiciosPorTipoVehiculo[] serviciosPorTipoVehiculoArray) throws SmException {
		if(isInfo) logger.info("loadServiciosPorTipoVehiculoData:");
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadDataServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	/* **********************************************************************
	 * Metodos para Listar ServiciosPorTipoVehiculo
	 * ******************************************************************* */

	@Override
	public int countServiciosPorTipoVehiculo(List<FilterItem> filterList) throws SmException {
		if(isDebug) logger.debug("countServiciosPorTipoVehiculo:"+filterList);
		
		return repuestosDao.countServiciosPorTipoVehiculo(filterList);
	}	
	
	
	@Override
	public List<SmparepServiciosPorTipoVehiculo> findEntriesServiciosPorTipoVehiculo(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(isDebug) logger.debug("findEntriesServiciosPorTipoVehiculo:"+filterList);
			
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesServiciosPorTipoVehiculo(filterList, pageable);
	}

	/* **********************************************************************
	/* Metodos Validate
	/* ******************************************************************* */

	@Override
	public void validateSistema(SmparepSistema sistema) throws SmException {
		if (isDebug)
			logger.debug("validateSistema:" + sistema);

		if (sistema == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.sistema_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Sistema: ***
		if (sistema.getCodigo() == null) {
			sistema.setCodigo(SmStringUtils.formatStringToCodeFormat(sistema.getNombre()));
		}

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (sistema.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.sistema_code_null"));
				
		SmparepSistema sistemaCurrent = sistemaRepository.findByCodigo(sistema.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (sistemaCurrent != null)
			if (sistemaCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_repuestos_service.exception.sistema_code_duplicated")	+ sistemaCurrent.getCodigo());
			}
			else {
				if (sistemaCurrent.getCodigo().equals(sistema.getCodigo())
				&& !sistemaCurrent.getId().equals(sistema.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_repuestos_service.exception.sistema_code_duplicated")+ sistemaCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateSubsistema(SmparepSubsistema subsistema) throws SmException {
		if (isDebug)
			logger.debug("validateSubsistema:" + subsistema);

		if (subsistema == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.subsistema_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Subsistema: ***
		
		if(!SmStringUtils.isEmpty(subsistema.getCodigo())) {
			subsistema.setCodigo(SmStringUtils.formatStringToCodeFormat(subsistema.getCodigo()));
		}
		
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (subsistema.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.subsistema_code_null"));
				
		SmparepSubsistema subsistemaCurrent = subsistemaRepository.findByCodigo(subsistema.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (subsistemaCurrent != null)
			if (subsistemaCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_repuestos_service.exception.subsistema_code_duplicated")	+ subsistemaCurrent.getCodigo());
			}
			else {
				if (subsistemaCurrent.getCodigo().equals(subsistema.getCodigo())
				&& !subsistemaCurrent.getId().equals(subsistema.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_repuestos_service.exception.subsistema_code_duplicated")+ subsistemaCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateTipoRepuesto(SmparepTipoRepuesto tipoRepuesto) throws SmException {
		if (isDebug)
			logger.debug("validateTipoRepuesto:" + tipoRepuesto);

		if (tipoRepuesto == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.tiporepuesto_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1TipoRepuesto: ***
		if (tipoRepuesto.getCodigo() == null || tipoRepuesto.getCodigo().equals("")) {
			tipoRepuesto.setCodigo(SmStringUtils.formatStringToCodeFormat(tipoRepuesto.getNombre()));
		}

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (tipoRepuesto.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.tiporepuesto_code_null"));
				
		SmparepTipoRepuesto tipoRepuestoCurrent = tipoRepuestoRepository.findByCodigo(tipoRepuesto.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (tipoRepuestoCurrent != null)
			if (tipoRepuestoCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_repuestos_service.exception.tiporepuesto_code_duplicated")	+ tipoRepuestoCurrent.getCodigo());
			}
			else {
				if (tipoRepuestoCurrent.getCodigo().equals(tipoRepuesto.getCodigo())
				&& !tipoRepuestoCurrent.getId().equals(tipoRepuesto.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_repuestos_service.exception.tiporepuesto_code_duplicated")+ tipoRepuestoCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateMarca(SmparepMarca marca) throws SmException {
		if (isDebug)
			logger.debug("validateMarca:" + marca);

		if (marca == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.marca_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Marca: ***
	
	if(!SmStringUtils.isEmpty(marca.getCodigo())) {
		marca.setCodigo(SmStringUtils.formatStringToCodeFormat(marca.getCodigo()));
	}else {
		marca.setCodigo(SmStringUtils.formatStringToCodeFormat(marca.getNombre()));
	}
		
		
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (marca.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.marca_code_null"));
				
		SmparepMarca marcaCurrent = marcaRepository.findByCodigo(marca.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (marcaCurrent != null)
			if (marcaCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_repuestos_service.exception.marca_code_duplicated")	+ marcaCurrent.getCodigo());
			}
			else {
				if (marcaCurrent.getCodigo().equals(marca.getCodigo())
				&& !marcaCurrent.getId().equals(marca.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_repuestos_service.exception.marca_code_duplicated")+ marcaCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateSerie(SmparepSerie serie) throws SmException {
		if (isDebug)
			logger.debug("validateSerie:" + serie);

		if (serie == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.serie_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Serie: ***

		
		if(!SmStringUtils.isEmpty(serie.getCodigo())) {
			serie.setCodigo(SmStringUtils.formatStringToCodeFormat(serie.getCodigo()));
		}else {
			serie.setCodigo(SmStringUtils.formatStringToCodeFormat(serie.getNombre()));
		}		

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (serie.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.serie_code_null"));
				
		SmparepSerie serieCurrent = serieRepository.findByCodigo(serie.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (serieCurrent != null)
			if (serieCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_repuestos_service.exception.serie_code_duplicated")	+ serieCurrent.getCodigo());
			}
			else {
				if (serieCurrent.getCodigo().equals(serie.getCodigo())
				&& !serieCurrent.getId().equals(serie.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_repuestos_service.exception.serie_code_duplicated")+ serieCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateTipoVehiculo(SmparepTipoVehiculo tipoVehiculo) throws SmException {
		if (isDebug)
			logger.debug("validateTipoVehiculo:" + tipoVehiculo);

		if (tipoVehiculo == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.tipovehiculo_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1TipoVehiculo: ***
		
		

		if(!SmStringUtils.isEmpty(tipoVehiculo.getCodigo())) {
			tipoVehiculo.setCodigo(SmStringUtils.formatStringToCodeFormat(tipoVehiculo.getCodigo()));
		}else {
			String code = "";
			if(tipoVehiculo.getMarca() != null) code += tipoVehiculo.getMarca().getCodigo()+"-";
			if(tipoVehiculo.getSerie() != null) code += tipoVehiculo.getSerie().getCodigo()+"-";
			if(tipoVehiculo.getClase() != null) code += tipoVehiculo.getClase().name()+"-";
			if(tipoVehiculo.getModelo() != null) code += tipoVehiculo.getModelo();
			
			tipoVehiculo.setCodigo(SmStringUtils.formatStringToCodeFormat(code));
		}		

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (tipoVehiculo.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.tipovehiculo_code_null"));
				
		SmparepTipoVehiculo tipoVehiculoCurrent = tipoVehiculoRepository.findByCodigo(tipoVehiculo.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (tipoVehiculoCurrent != null)
			if (tipoVehiculoCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_repuestos_service.exception.tipovehiculo_code_duplicated")	+ tipoVehiculoCurrent.getCodigo());
			}
			else {
				if (tipoVehiculoCurrent.getCodigo().equals(tipoVehiculo.getCodigo())
				&& !tipoVehiculoCurrent.getId().equals(tipoVehiculo.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_repuestos_service.exception.tipovehiculo_code_duplicated")+ tipoVehiculoCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateRepuesto(SmparepRepuesto repuesto) throws SmException {
		if (isDebug)
			logger.debug("validateRepuesto:" + repuesto);

		if (repuesto == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.repuesto_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Repuesto: ***
		
		if(!SmStringUtils.isEmpty(repuesto.getCodigo())) {
			repuesto.setCodigo(SmStringUtils.formatStringToCodeFormat(repuesto.getCodigo()));
		}		

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (repuesto.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.repuesto_code_null"));
				
		SmparepRepuesto repuestoCurrent = repuestoRepository.findByCodigo(repuesto.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (repuestoCurrent != null)
			if (repuestoCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_repuestos_service.exception.repuesto_code_duplicated")	+ repuestoCurrent.getCodigo());
			}
			else {
				if (repuestoCurrent.getCodigo().equals(repuesto.getCodigo())
				&& !repuestoCurrent.getId().equals(repuesto.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_repuestos_service.exception.repuesto_code_duplicated")+ repuestoCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateRepuestosPorTipoVehiculo(SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo) throws SmException {
		if (isDebug)
			logger.debug("validateRepuestosPorTipoVehiculo:" + repuestosPorTipoVehiculo);

		if (repuestosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.repuestosportipovehiculo_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1RepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateServicio(SmparepServicio servicio) throws SmException {
		if (isDebug)
			logger.debug("validateServicio:" + servicio);

		if (servicio == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.servicio_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Servicio: ***
		
		if(!SmStringUtils.isEmpty(servicio.getCodigo())) {
			servicio.setCodigo(SmStringUtils.formatStringToCodeFormat(servicio.getCodigo()));
		}

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (servicio.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.servicio_code_null"));
				
		SmparepServicio servicioCurrent = servicioRepository.findByCodigo(servicio.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (servicioCurrent != null)
			if (servicioCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED,
						getMessage("smpa_repuestos_service.exception.servicio_code_duplicated")	+ servicioCurrent.getCodigo());
			}
			else {
				if (servicioCurrent.getCodigo().equals(servicio.getCodigo())
				&& !servicioCurrent.getId().equals(servicio.getId())) {
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, 
						getMessage("smpa_repuestos_service.exception.servicio_code_duplicated")+ servicioCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateServiciosPorTipoVehiculo(SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo) throws SmException {
		if (isDebug)
			logger.debug("validateServiciosPorTipoVehiculo:" + serviciosPorTipoVehiculo);

		if (serviciosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.serviciosportipovehiculo_entity_null"));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1ServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	@Override
	public Long createSistema(
			String codigo
			) throws SmException {
		if(isDebug) logger.debug("createSistema:");
		
		SmparepSistema sistema = new SmparepSistema();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Sistema: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmparepSistema entityCheck = sistemaRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		sistema.setCodigo(codigo);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Sistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveSistema(sistema);
		return sistema.getId();
	}	

	@Override
	public Long createSubsistema(
			String codigo
			) throws SmException {
		if(isDebug) logger.debug("createSubsistema:");
		
		SmparepSubsistema subsistema = new SmparepSubsistema();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Subsistema: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmparepSubsistema entityCheck = subsistemaRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		subsistema.setCodigo(codigo);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Subsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveSubsistema(subsistema);
		return subsistema.getId();
	}	

	@Override
	public Long createTipoRepuesto(
			String codigo
			) throws SmException {
		if(isDebug) logger.debug("createTipoRepuesto:");
		
		SmparepTipoRepuesto tipoRepuesto = new SmparepTipoRepuesto();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_TipoRepuesto: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmparepTipoRepuesto entityCheck = tipoRepuestoRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		tipoRepuesto.setCodigo(codigo);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_TipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveTipoRepuesto(tipoRepuesto);
		return tipoRepuesto.getId();
	}	

	@Override
	public Long createMarca(
			String codigo
			) throws SmException {
		if(isDebug) logger.debug("createMarca:");
		
		SmparepMarca marca = new SmparepMarca();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Marca: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmparepMarca entityCheck = marcaRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		marca.setCodigo(codigo);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Marca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveMarca(marca);
		return marca.getId();
	}	

	@Override
	public Long createSerie(
			String codigo
			) throws SmException {
		if(isDebug) logger.debug("createSerie:");
		
		SmparepSerie serie = new SmparepSerie();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Serie: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmparepSerie entityCheck = serieRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		serie.setCodigo(codigo);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Serie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveSerie(serie);
		return serie.getId();
	}	

	@Override
	public Long createTipoVehiculo(
			String codigo
			) throws SmException {
		if(isDebug) logger.debug("createTipoVehiculo:");
		
		SmparepTipoVehiculo tipoVehiculo = new SmparepTipoVehiculo();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_TipoVehiculo: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmparepTipoVehiculo entityCheck = tipoVehiculoRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		tipoVehiculo.setCodigo(codigo);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_TipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveTipoVehiculo(tipoVehiculo);
		return tipoVehiculo.getId();
	}	

	@Override
	public Long createRepuesto(
			String codigo
			) throws SmException {
		if(isDebug) logger.debug("createRepuesto:");
		
		SmparepRepuesto repuesto = new SmparepRepuesto();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Repuesto: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmparepRepuesto entityCheck = repuestoRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		repuesto.setCodigo(codigo);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Repuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveRepuesto(repuesto);
		return repuesto.getId();
	}	

	@Override
	public Long createRepuestosPorTipoVehiculo(
			) throws SmException {
		if(isDebug) logger.debug("createRepuestosPorTipoVehiculo:");
		
		SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo = new SmparepRepuestosPorTipoVehiculo();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_RepuestosPorTipoVehiculo: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_RepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveRepuestosPorTipoVehiculo(repuestosPorTipoVehiculo);
		return repuestosPorTipoVehiculo.getId();
	}	

	@Override
	public Long createServicio(
			String codigo
			) throws SmException {
		if(isDebug) logger.debug("createServicio:");
		
		SmparepServicio servicio = new SmparepServicio();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Servicio: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmparepServicio entityCheck = servicioRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		servicio.setCodigo(codigo);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Servicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveServicio(servicio);
		return servicio.getId();
	}	

	@Override
	public Long createServiciosPorTipoVehiculo(
			) throws SmException {
		if(isDebug) logger.debug("createServiciosPorTipoVehiculo:");
		
		SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo = new SmparepServiciosPorTipoVehiculo();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_ServiciosPorTipoVehiculo: ***

//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_ServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveServiciosPorTipoVehiculo(serviciosPorTipoVehiculo);
		return serviciosPorTipoVehiculo.getId();
	}	

	/* **********************************************************************
	/* Metodos Delete
	/* ******************************************************************* */

	@Override
	public void deleteSistema(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteSistema:" + id);

		SmparepSistema sistema = sistemaRepository.findOne(id);
		if (sistema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.sistema_doesnt_exist"));

		if (!canDeleteSistema(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		sistemaRepository.delete(sistema);
	}

	@Override
	public void deleteSubsistema(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteSubsistema:" + id);

		SmparepSubsistema subsistema = subsistemaRepository.findOne(id);
		if (subsistema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.subsistema_doesnt_exist"));

		if (!canDeleteSubsistema(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		subsistemaRepository.delete(subsistema);
	}

	@Override
	public void deleteTipoRepuesto(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteTipoRepuesto:" + id);

		SmparepTipoRepuesto tipoRepuesto = tipoRepuestoRepository.findOne(id);
		if (tipoRepuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.tiporepuesto_doesnt_exist"));

		if (!canDeleteTipoRepuesto(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		tipoRepuesto.setDeleted(true);
		tipoRepuestoRepository.save(tipoRepuesto);
	}

	@Override
	public void deleteMarca(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteMarca:" + id);

		SmparepMarca marca = marcaRepository.findOne(id);
		if (marca == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.marca_doesnt_exist"));

		if (!canDeleteMarca(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		marca.setDeleted(true);
		marcaRepository.save(marca);
	}

	@Override
	public void deleteSerie(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteSerie:" + id);

		SmparepSerie serie = serieRepository.findOne(id);
		if (serie == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.serie_doesnt_exist"));

		if (!canDeleteSerie(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		serie.setDeleted(true);
		serieRepository.save(serie);
	}

	@Override
	public void deleteTipoVehiculo(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteTipoVehiculo:" + id);

		SmparepTipoVehiculo tipoVehiculo = tipoVehiculoRepository.findOne(id);
		if (tipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.tipovehiculo_doesnt_exist"));

		if (!canDeleteTipoVehiculo(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		tipoVehiculo.setDeleted(true);
		tipoVehiculoRepository.save(tipoVehiculo);
	}

	@Override
	public void deleteRepuesto(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteRepuesto:" + id);

		SmparepRepuesto repuesto = repuestoRepository.findOne(id);
		if (repuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.repuesto_doesnt_exist"));

		if (!canDeleteRepuesto(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		repuesto.setDeleted(true);
		repuestoRepository.save(repuesto);
	}

	@Override
	public void deleteRepuestosPorTipoVehiculo(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteRepuestosPorTipoVehiculo:" + id);

		SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo = repuestosPorTipoVehiculoRepository.findOne(id);
		if (repuestosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.repuestosportipovehiculo_doesnt_exist"));

		if (!canDeleteRepuestosPorTipoVehiculo(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		repuestosPorTipoVehiculoRepository.delete(repuestosPorTipoVehiculo);
	}

	@Override
	public void deleteServicio(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteServicio:" + id);

		SmparepServicio servicio = servicioRepository.findOne(id);
		if (servicio == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.servicio_doesnt_exist"));

		if (!canDeleteServicio(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		servicio.setDeleted(true);
		servicioRepository.save(servicio);
	}

	@Override
	public void deleteServiciosPorTipoVehiculo(Long id) throws SmException {
		if (isInfo)
			logger.info("deleteServiciosPorTipoVehiculo:" + id);

		SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo = serviciosPorTipoVehiculoRepository.findOne(id);
		if (serviciosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND,
					getMessage("smpa_repuestos_service.exception.serviciosportipovehiculo_doesnt_exist"));

		if (!canDeleteServiciosPorTipoVehiculo(id))
			throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		serviciosPorTipoVehiculoRepository.delete(serviciosPorTipoVehiculo);
	}

	/* **********************************************************************
	/* Metodos CanDelete
	/* ******************************************************************* */

	@Override
	public boolean canDeleteSistema(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteSistema:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.sistema_id_null") + id);
		if( subsistemaRepository.existsBySistemaId(id) ) return false;
		if( repuestoRepository.existsBySistemaId(id) ) return false;
		if( servicioRepository.existsBySistemaId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Sistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteSubsistema(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteSubsistema:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.subsistema_id_null") + id);
		if( repuestoRepository.existsBySubsistemaId(id) ) return false;
		if( servicioRepository.existsBySubsistemaId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Subsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteTipoRepuesto(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteTipoRepuesto:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.tiporepuesto_id_null") + id);
		if( repuestoRepository.existsByTipoId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_TipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteMarca(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteMarca:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.marca_id_null") + id);
		if( serieRepository.existsByMarcaId(id) ) return false;
		if( tipoVehiculoRepository.existsByMarcaId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Marca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteSerie(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteSerie:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.serie_id_null") + id);
		if( tipoVehiculoRepository.existsBySerieId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Serie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteTipoVehiculo(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteTipoVehiculo:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.tipovehiculo_id_null") + id);
		if( repuestosPorTipoVehiculoRepository.existsByTipoVehiculoId(id) ) return false;
		if( serviciosPorTipoVehiculoRepository.existsByTipoVehiculoId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_TipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteRepuesto(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteRepuesto:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.repuesto_id_null") + id);
		if( repuestosPorTipoVehiculoRepository.existsByRepuestoId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Repuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteRepuestosPorTipoVehiculo(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteRepuestosPorTipoVehiculo:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.repuestosportipovehiculo_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_RepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteServicio(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteServicio:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.servicio_id_null") + id);
		if( serviciosPorTipoVehiculoRepository.existsByServicioId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Servicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteServiciosPorTipoVehiculo(Long id) throws SmException {
		if (isDebug)
			logger.debug("canDeleteServiciosPorTipoVehiculo:" + id);

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.serviciosportipovehiculo_id_null") + id);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_ServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
