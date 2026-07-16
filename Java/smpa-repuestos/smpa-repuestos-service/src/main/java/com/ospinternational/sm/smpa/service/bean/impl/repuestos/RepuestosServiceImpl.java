package com.ospinternational.sm.smpa.service.bean.impl.repuestos;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepTipoVehiculoRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepTipoRepuestoRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSubsistemaRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSistemaRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepServiciosPorTipoVehiculoRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepServicioRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepSerieRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepRepuestosPorTipoVehiculoRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepRepuestoRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepMarcaRepository;
import com.ospinternational.sm.smpa.service.repository.repuestos.SmparepCategoriaTallerRepository;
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
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepUnidades;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepTipoCombustible;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepClaseVehiculo;
import com.ospinternational.sm.smpa.service.bean.repuestos.RepuestosService;
import com.ospinternational.sm.smpa.service.bean.dao.repuestos.SmparepRepuestosDao;
import com.ospinternational.sm.service.util.common.SmServiceApiUtil;
import com.ospinternational.sm.service.common.SmBaseService;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.util.string.SmStringUtils;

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
	private SmparepCategoriaTallerRepository categoriaTallerRepository;	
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
		if(logger.isDebugEnabled())logger.debug(String.format("getSistemaById:%s",id));
		
		SmparepSistema sistema = sistemaRepository.findOne(id);
		if(sistema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.sistema_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Sistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return sistema;
	}

	@Override
	public void saveSistema(SmparepSistema sistema) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveSistema:%s",sistema));
		
		validateSistema(sistema);	
		sistemaRepository.save(sistema);		
	}

	/* **********************************************************************
	 * Metodos para Listar Sistema
	 * ******************************************************************* */

	@Override
	public int countSistema(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countSistema:%s", filterList));
		
		return repuestosDao.countSistema(filterList);
	}	
	
	
	@Override
	public List<SmparepSistema> findEntriesSistema(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesSistema:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesSistema(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Subsistema
	 * ******************************************************************* */
	
	@Override
	public SmparepSubsistema getSubsistemaById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getSubsistemaById:%s",id));
		
		SmparepSubsistema subsistema = subsistemaRepository.findOne(id);
		if(subsistema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.subsistema_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Subsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return subsistema;
	}

	@Override
	public void saveSubsistema(SmparepSubsistema subsistema) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveSubsistema:%s",subsistema));
		
		validateSubsistema(subsistema);	
		subsistemaRepository.save(subsistema);		
	}

	/* **********************************************************************
	 * Metodos para Listar Subsistema
	 * ******************************************************************* */

	@Override
	public int countSubsistema(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countSubsistema:%s", filterList));
		
		return repuestosDao.countSubsistema(filterList);
	}	
	
	
	@Override
	public List<SmparepSubsistema> findEntriesSubsistema(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesSubsistema:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesSubsistema(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos TipoRepuesto
	 * ******************************************************************* */
	
	@Override
	public SmparepTipoRepuesto getTipoRepuestoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getTipoRepuestoById:%s",id));
		
		SmparepTipoRepuesto tipoRepuesto = tipoRepuestoRepository.findOne(id);
		if(tipoRepuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.tiporepuesto_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_TipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return tipoRepuesto;
	}

	@Override
	public void saveTipoRepuesto(SmparepTipoRepuesto tipoRepuesto) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveTipoRepuesto:%s",tipoRepuesto));
		
		validateTipoRepuesto(tipoRepuesto);	
		tipoRepuestoRepository.save(tipoRepuesto);		
	}

	/* **********************************************************************
	 * Metodos para Listar TipoRepuesto
	 * ******************************************************************* */

	@Override
	public int countTipoRepuesto(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countTipoRepuesto:%s", filterList));
		
		return repuestosDao.countTipoRepuesto(filterList);
	}	
	
	
	@Override
	public List<SmparepTipoRepuesto> findEntriesTipoRepuesto(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTipoRepuesto:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesTipoRepuesto(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos CategoriaTaller
	 * ******************************************************************* */
	
	@Override
	public SmparepCategoriaTaller getCategoriaTallerById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getCategoriaTallerById:%s",id));
		
		SmparepCategoriaTaller categoriaTaller = categoriaTallerRepository.findOne(id);
		if(categoriaTaller == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.categoriataller_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_CategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return categoriaTaller;
	}

	@Override
	public void saveCategoriaTaller(SmparepCategoriaTaller categoriaTaller) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveCategoriaTaller:%s",categoriaTaller));
		
		validateCategoriaTaller(categoriaTaller);	
		categoriaTallerRepository.save(categoriaTaller);		
	}

	/* **********************************************************************
	 * Metodos para Listar CategoriaTaller
	 * ******************************************************************* */

	@Override
	public int countCategoriaTaller(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countCategoriaTaller:%s", filterList));
		
		return repuestosDao.countCategoriaTaller(filterList);
	}	
	
	
	@Override
	public List<SmparepCategoriaTaller> findEntriesCategoriaTaller(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesCategoriaTaller:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesCategoriaTaller(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Marca
	 * ******************************************************************* */
	
	@Override
	public SmparepMarca getMarcaById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getMarcaById:%s",id));
		
		SmparepMarca marca = marcaRepository.findOne(id);
		if(marca == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.marca_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Marca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return marca;
	}

	@Override
	public void saveMarca(SmparepMarca marca) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveMarca:%s",marca));
		
		validateMarca(marca);	
		marcaRepository.save(marca);		
	}

	/* **********************************************************************
	 * Metodos para Listar Marca
	 * ******************************************************************* */

	@Override
	public int countMarca(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countMarca:%s", filterList));
		
		return repuestosDao.countMarca(filterList);
	}	
	
	
	@Override
	public List<SmparepMarca> findEntriesMarca(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesMarca:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesMarca(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Serie
	 * ******************************************************************* */
	
	@Override
	public SmparepSerie getSerieById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getSerieById:%s",id));
		
		SmparepSerie serie = serieRepository.findOne(id);
		if(serie == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.serie_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Serie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return serie;
	}

	@Override
	public void saveSerie(SmparepSerie serie) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveSerie:%s",serie));
		
		validateSerie(serie);	
		serieRepository.save(serie);		
	}

	/* **********************************************************************
	 * Metodos para Listar Serie
	 * ******************************************************************* */

	@Override
	public int countSerie(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countSerie:%s", filterList));
		
		return repuestosDao.countSerie(filterList);
	}	
	
	
	@Override
	public List<SmparepSerie> findEntriesSerie(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesSerie:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesSerie(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos TipoVehiculo
	 * ******************************************************************* */
	
	@Override
	public SmparepTipoVehiculo getTipoVehiculoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getTipoVehiculoById:%s",id));
		
		SmparepTipoVehiculo tipoVehiculo = tipoVehiculoRepository.findOne(id);
		if(tipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.tipovehiculo_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_TipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return tipoVehiculo;
	}

	@Override
	public void saveTipoVehiculo(SmparepTipoVehiculo tipoVehiculo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveTipoVehiculo:%s",tipoVehiculo));
		
		validateTipoVehiculo(tipoVehiculo);	
		tipoVehiculoRepository.save(tipoVehiculo);		
	}

	/* **********************************************************************
	 * Metodos para Listar TipoVehiculo
	 * ******************************************************************* */

	@Override
	public int countTipoVehiculo(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countTipoVehiculo:%s", filterList));
		
		return repuestosDao.countTipoVehiculo(filterList);
	}	
	
	
	@Override
	public List<SmparepTipoVehiculo> findEntriesTipoVehiculo(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesTipoVehiculo:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesTipoVehiculo(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Repuesto
	 * ******************************************************************* */
	
	@Override
	public SmparepRepuesto getRepuestoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getRepuestoById:%s",id));
		
		SmparepRepuesto repuesto = repuestoRepository.findOne(id);
		if(repuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.repuesto_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Repuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return repuesto;
	}

	@Override
	public void saveRepuesto(SmparepRepuesto repuesto) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveRepuesto:%s",repuesto));
		
		validateRepuesto(repuesto);	
		repuestoRepository.save(repuesto);		
	}

	/* **********************************************************************
	 * Metodos para Listar Repuesto
	 * ******************************************************************* */

	@Override
	public int countRepuesto(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countRepuesto:%s", filterList));
		
		return repuestosDao.countRepuesto(filterList);
	}	
	
	
	@Override
	public List<SmparepRepuesto> findEntriesRepuesto(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesRepuesto:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesRepuesto(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos RepuestosPorTipoVehiculo
	 * ******************************************************************* */
	
	@Override
	public SmparepRepuestosPorTipoVehiculo getRepuestosPorTipoVehiculoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getRepuestosPorTipoVehiculoById:%s",id));
		
		SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo = repuestosPorTipoVehiculoRepository.findOne(id);
		if(repuestosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.repuestosportipovehiculo_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_RepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return repuestosPorTipoVehiculo;
	}

	@Override
	public void saveRepuestosPorTipoVehiculo(SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveRepuestosPorTipoVehiculo:%s",repuestosPorTipoVehiculo));
		
		validateRepuestosPorTipoVehiculo(repuestosPorTipoVehiculo);	
		repuestosPorTipoVehiculoRepository.save(repuestosPorTipoVehiculo);		
	}

	/* **********************************************************************
	 * Metodos para Listar RepuestosPorTipoVehiculo
	 * ******************************************************************* */

	@Override
	public int countRepuestosPorTipoVehiculo(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countRepuestosPorTipoVehiculo:%s", filterList));
		
		return repuestosDao.countRepuestosPorTipoVehiculo(filterList);
	}	
	
	
	@Override
	public List<SmparepRepuestosPorTipoVehiculo> findEntriesRepuestosPorTipoVehiculo(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesRepuestosPorTipoVehiculo:%s", filterList));
		// Reemplaza campos de ordenamiento para que concidan con alias de criteria
		String[] properties = pagination.getSortField();
		for (int i=0; i < pagination.getSortField().length; i++){
			if(properties[i].startsWith("tipoVehiculo.marca")) properties[i] = properties[i].replace("tipoVehiculo.marca", "tipoVehiculo_marca");
			if(properties[i].startsWith("tipoVehiculo.serie")) properties[i] = properties[i].replace("tipoVehiculo.serie", "tipoVehiculo_serie");
			if(properties[i].startsWith("repuesto.sistema")) properties[i] = properties[i].replace("repuesto.sistema", "repuesto_sistema");
			if(properties[i].startsWith("repuesto.subsistema")) properties[i] = properties[i].replace("repuesto.subsistema", "repuesto_subsistema");
			if(properties[i].startsWith("repuesto.tipo")) properties[i] = properties[i].replace("repuesto.tipo", "repuesto_tipo");
			if(properties[i].startsWith("repuesto.categoriaTaller")) properties[i] = properties[i].replace("repuesto.categoriaTaller", "repuesto_categoriaTaller");

		}
		pagination.setSortField(properties);
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesRepuestosPorTipoVehiculo(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos Servicio
	 * ******************************************************************* */
	
	@Override
	public SmparepServicio getServicioById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getServicioById:%s",id));
		
		SmparepServicio servicio = servicioRepository.findOne(id);
		if(servicio == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.servicio_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_Servicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return servicio;
	}

	@Override
	public void saveServicio(SmparepServicio servicio) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveServicio:%s",servicio));
		
		validateServicio(servicio);	
		servicioRepository.save(servicio);		
	}

	/* **********************************************************************
	 * Metodos para Listar Servicio
	 * ******************************************************************* */

	@Override
	public int countServicio(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countServicio:%s", filterList));
		
		return repuestosDao.countServicio(filterList);
	}	
	
	
	@Override
	public List<SmparepServicio> findEntriesServicio(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesServicio:%s", filterList));
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesServicio(filterList, pageable);
	}

	/* **********************************************************************
	 * Metodos ServiciosPorTipoVehiculo
	 * ******************************************************************* */
	
	@Override
	public SmparepServiciosPorTipoVehiculo getServiciosPorTipoVehiculoById(Long id) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("getServiciosPorTipoVehiculoById:%s",id));
		
		SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo = serviciosPorTipoVehiculoRepository.findOne(id);
		if(serviciosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.serviciosportipovehiculo_entity_null"));

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findById_ServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return serviciosPorTipoVehiculo;
	}

	@Override
	public void saveServiciosPorTipoVehiculo(SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("saveServiciosPorTipoVehiculo:%s",serviciosPorTipoVehiculo));
		
		validateServiciosPorTipoVehiculo(serviciosPorTipoVehiculo);	
		serviciosPorTipoVehiculoRepository.save(serviciosPorTipoVehiculo);		
	}

	/* **********************************************************************
	 * Metodos para Listar ServiciosPorTipoVehiculo
	 * ******************************************************************* */

	@Override
	public int countServiciosPorTipoVehiculo(List<FilterItem> filterList) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("countServiciosPorTipoVehiculo:%s", filterList));
		
		return repuestosDao.countServiciosPorTipoVehiculo(filterList);
	}	
	
	
	@Override
	public List<SmparepServiciosPorTipoVehiculo> findEntriesServiciosPorTipoVehiculo(List<FilterItem> filterList, SmPagination pagination) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesServiciosPorTipoVehiculo:%s", filterList));
		// Reemplaza campos de ordenamiento para que concidan con alias de criteria
		String[] properties = pagination.getSortField();
		for (int i=0; i < pagination.getSortField().length; i++){
			if(properties[i].startsWith("tipoVehiculo.marca")) properties[i] = properties[i].replace("tipoVehiculo.marca", "tipoVehiculo_marca");
			if(properties[i].startsWith("tipoVehiculo.serie")) properties[i] = properties[i].replace("tipoVehiculo.serie", "tipoVehiculo_serie");
			if(properties[i].startsWith("servicio.sistema")) properties[i] = properties[i].replace("servicio.sistema", "servicio_sistema");
			if(properties[i].startsWith("servicio.subsistema")) properties[i] = properties[i].replace("servicio.subsistema", "servicio_subsistema");
			if(properties[i].startsWith("servicio.categoriaTaller")) properties[i] = properties[i].replace("servicio.categoriaTaller", "servicio_categoriaTaller");

		}
		pagination.setSortField(properties);
		Pageable pageable = SmServiceApiUtil.getPageable(pagination);
		return repuestosDao.findEntriesServiciosPorTipoVehiculo(filterList, pageable);
	}

	/* **********************************************************************
	/* Metodos Validate
	/* ******************************************************************* */

	@Override
	public void validateSistema(SmparepSistema sistema) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateSistema:%s", sistema));

		if (sistema == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Sistema: ***
		if (sistema.getCodigo() == null) {
			sistema.setCodigo(SmStringUtils.formatStringToCodeFormat(sistema.getNombre()));
		}

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (sistema.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmparepSistema sistemaCurrent = sistemaRepository.findByCodigo(sistema.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (sistemaCurrent != null)
			if (sistemaCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ sistemaCurrent.getCodigo());
			}
			else {
				if ( sistemaCurrent.getCodigo().equals(sistema.getCodigo()) &&
					 !sistemaCurrent.getId().equals(sistema.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ sistemaCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateSistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateSubsistema(SmparepSubsistema subsistema) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateSubsistema:%s", subsistema));

		if (subsistema == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Subsistema: ***
		
		if(!SmStringUtils.isEmpty(subsistema.getCodigo())) {
			subsistema.setCodigo(SmStringUtils.formatStringToCodeFormat(subsistema.getCodigo()));
		}
		
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (subsistema.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmparepSubsistema subsistemaCurrent = subsistemaRepository.findByCodigo(subsistema.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (subsistemaCurrent != null)
			if (subsistemaCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ subsistemaCurrent.getCodigo());
			}
			else {
				if ( subsistemaCurrent.getCodigo().equals(subsistema.getCodigo()) &&
					 !subsistemaCurrent.getId().equals(subsistema.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ subsistemaCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateSubsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateTipoRepuesto(SmparepTipoRepuesto tipoRepuesto) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateTipoRepuesto:%s", tipoRepuesto));

		if (tipoRepuesto == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1TipoRepuesto: ***
		if (tipoRepuesto.getCodigo() == null || tipoRepuesto.getCodigo().equals("")) {
			tipoRepuesto.setCodigo(SmStringUtils.formatStringToCodeFormat(tipoRepuesto.getNombre()));
		}

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (tipoRepuesto.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmparepTipoRepuesto tipoRepuestoCurrent = tipoRepuestoRepository.findByCodigo(tipoRepuesto.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (tipoRepuestoCurrent != null)
			if (tipoRepuestoCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ tipoRepuestoCurrent.getCodigo());
			}
			else {
				if ( tipoRepuestoCurrent.getCodigo().equals(tipoRepuesto.getCodigo()) &&
					 !tipoRepuestoCurrent.getId().equals(tipoRepuesto.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ tipoRepuestoCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateTipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateCategoriaTaller(SmparepCategoriaTaller categoriaTaller) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateCategoriaTaller:%s", categoriaTaller));

		if (categoriaTaller == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1CategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (categoriaTaller.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmparepCategoriaTaller categoriaTallerCurrent = categoriaTallerRepository.findByCodigo(categoriaTaller.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (categoriaTallerCurrent != null)
			if (categoriaTallerCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ categoriaTallerCurrent.getCodigo());
			}
			else {
				if ( categoriaTallerCurrent.getCodigo().equals(categoriaTaller.getCodigo()) &&
					 !categoriaTallerCurrent.getId().equals(categoriaTaller.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ categoriaTallerCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateMarca(SmparepMarca marca) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateMarca:%s", marca));

		if (marca == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Marca: ***
	
	if(!SmStringUtils.isEmpty(marca.getCodigo())) {
		marca.setCodigo(SmStringUtils.formatStringToCodeFormat(marca.getCodigo()));
	}else {
		marca.setCodigo(SmStringUtils.formatStringToCodeFormat(marca.getNombre()));
	}
		
		
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (marca.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmparepMarca marcaCurrent = marcaRepository.findByCodigo(marca.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (marcaCurrent != null)
			if (marcaCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ marcaCurrent.getCodigo());
			}
			else {
				if ( marcaCurrent.getCodigo().equals(marca.getCodigo()) &&
					 !marcaCurrent.getId().equals(marca.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ marcaCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateMarca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateSerie(SmparepSerie serie) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateSerie:%s", serie));

		if (serie == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Serie: ***

		
		if(!SmStringUtils.isEmpty(serie.getCodigo())) {
			serie.setCodigo(SmStringUtils.formatStringToCodeFormat(serie.getCodigo()));
		}else {
			serie.setCodigo(SmStringUtils.formatStringToCodeFormat(serie.getNombre()));
		}	
		
		//verifica repetido
		if (serie.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL,
					getMessage("smpa_repuestos_service.exception.serie_code_null"));
		
		if (serie.getMarcaId() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, "Marca");		
				
		SmparepSerie serieCurrent = serieRepository.findByCodigoAndMarcaId(serie.getCodigo(), serie.getMarcaId());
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
		

//*** SM-APPBUILDER:USER-CONTENT:END ***
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateSerie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateTipoVehiculo(SmparepTipoVehiculo tipoVehiculo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateTipoVehiculo:%s", tipoVehiculo));

		if (tipoVehiculo == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1TipoVehiculo: ***

		if (tipoVehiculo.getMarcaId()==null) {
			throw new SmException(SmExceptionCodes.PARAMETER_MISSING, "Falta la marca");				
		}			
		if (tipoVehiculo.getSerieId()==null) {
			throw new SmException(SmExceptionCodes.PARAMETER_MISSING, "Falta la serie");				
		}				
		

		if(!SmStringUtils.isEmpty(tipoVehiculo.getCodigo())) {
			tipoVehiculo.setCodigo(SmStringUtils.formatStringToCodeFormat(tipoVehiculo.getCodigo()));
		}else {
			String code = "";
			if(tipoVehiculo.getMarca() != null) code += tipoVehiculo.getMarca().getCodigo();
			if(tipoVehiculo.getSerie() != null) code += "-" + tipoVehiculo.getSerie().getCodigo();
			if(tipoVehiculo.getClase() != null) code += "-" + tipoVehiculo.getClase().name();
			if(tipoVehiculo.getModelo() != null) code += "-" + tipoVehiculo.getModelo();
			
			tipoVehiculo.setCodigo(SmStringUtils.formatStringToCodeFormat(code));
		}		

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (tipoVehiculo.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmparepTipoVehiculo tipoVehiculoCurrent = tipoVehiculoRepository.findByCodigo(tipoVehiculo.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (tipoVehiculoCurrent != null)
			if (tipoVehiculoCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ tipoVehiculoCurrent.getCodigo());
			}
			else {
				if ( tipoVehiculoCurrent.getCodigo().equals(tipoVehiculo.getCodigo()) &&
					 !tipoVehiculoCurrent.getId().equals(tipoVehiculo.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ tipoVehiculoCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateRepuesto(SmparepRepuesto repuesto) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateRepuesto:%s", repuesto));

		if (repuesto == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Repuesto: ***
		
		if(!SmStringUtils.isEmpty(repuesto.getCodigo())) {
			repuesto.setCodigo(SmStringUtils.formatStringToCodeFormat(repuesto.getCodigo()));
		}	
		
		if(repuesto.getPrecioUnidad()==null)repuesto.setPrecioUnidad(0d);
		if(repuesto.getPorcentajeIva()==null)repuesto.setPorcentajeIva(0d);
		if(repuesto.getPeriodoGarantia()==null)repuesto.setPeriodoGarantia(0);
		if(repuesto.getAprobado()==null)repuesto.setAprobado(false);

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (repuesto.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmparepRepuesto repuestoCurrent = repuestoRepository.findByCodigo(repuesto.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (repuestoCurrent != null)
			if (repuestoCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ repuestoCurrent.getCodigo());
			}
			else {
				if ( repuestoCurrent.getCodigo().equals(repuesto.getCodigo()) &&
					 !repuestoCurrent.getId().equals(repuesto.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ repuestoCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateRepuestosPorTipoVehiculo(SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateRepuestosPorTipoVehiculo:%s", repuestosPorTipoVehiculo));

		if (repuestosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1RepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateRepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateServicio(SmparepServicio servicio) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateServicio:%s", servicio));

		if (servicio == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1Servicio: ***
		
		if(!SmStringUtils.isEmpty(servicio.getCodigo())) {
			servicio.setCodigo(SmStringUtils.formatStringToCodeFormat(servicio.getCodigo()));
		}

//*** SM-APPBUILDER:USER-CONTENT:END ***

					
					
		if (servicio.getCodigo() == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())+": codigo");
				
		SmparepServicio servicioCurrent = servicioRepository.findByCodigo(servicio.getCodigo());
		// Revisa si el Maestro existe, y si el codigo esta duplicado
				
		if (servicioCurrent != null)
			if (servicioCurrent.getId() == null){
					throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ servicioCurrent.getCodigo());
			}
			else {
				if ( servicioCurrent.getCodigo().equals(servicio.getCodigo()) &&
					 !servicioCurrent.getId().equals(servicio.getId())) {
						throw new SmException(SmExceptionCodes.CODE_DUPLICATED, getMessage(SmExceptionCodes.CODE_DUPLICATED.getMessageTag())+": "+ servicioCurrent.getCodigo());
					}
			}
					
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateServicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public void validateServiciosPorTipoVehiculo(SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validateServiciosPorTipoVehiculo:%s", serviciosPorTipoVehiculo));

		if (serviciosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag()));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validate1ServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:validateServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	/* **********************************************************************
	/* Metodos Create
	/* ******************************************************************* */

	@Override
	public Long createCategoriaTaller(
			String codigo
			,String descripcion
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createCategoriaTaller:");
		
		SmparepCategoriaTaller categoriaTaller = new SmparepCategoriaTaller();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_CategoriaTaller: ***

//TODO

		//Verifica si el codigo ya existe. Si es asi retorna el Id del registro existente
		SmparepCategoriaTaller entityCheck = categoriaTallerRepository.findByCodigo(codigo);
		if(entityCheck != null){
			return entityCheck.getId();
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		categoriaTaller.setCodigo(codigo);
		categoriaTaller.setDescripcion(descripcion);
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_CategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveCategoriaTaller(categoriaTaller);
		return categoriaTaller.getId();
	}	

	@Override
	public Long createMarca(
			String codigo
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createMarca:");
		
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
			,String marcaCode
			) throws SmException {
		if(logger.isDebugEnabled())logger.debug("createSerie:");
		
		SmparepSerie serie = new SmparepSerie();	
			
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:createValidation_Serie: ***

		SmparepMarca marca = marcaRepository.findByCodigo(marcaCode);
	
//*** SM-APPBUILDER:USER-CONTENT:END ***

		//Set fields	
		serie.setCodigo(codigo);
		serie.setMarcaId(marca.getId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Serie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		saveSerie(serie);
		return serie.getId();
	}	

	/* **********************************************************************
	/* Metodos Delete
	/* ******************************************************************* */

	@Override
	public void deleteSistema(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteSistema:%s", id));

		SmparepSistema sistema = sistemaRepository.findOne(id);
		if (sistema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.sistema_doesnt_exist"));

		if (!canDeleteSistema(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		sistemaRepository.delete(sistema);
	}

	@Override
	public void deleteSubsistema(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteSubsistema:%s", id));

		SmparepSubsistema subsistema = subsistemaRepository.findOne(id);
		if (subsistema == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.subsistema_doesnt_exist"));

		if (!canDeleteSubsistema(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		subsistemaRepository.delete(subsistema);
	}

	@Override
	public void deleteTipoRepuesto(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteTipoRepuesto:%s", id));

		SmparepTipoRepuesto tipoRepuesto = tipoRepuestoRepository.findOne(id);
		if (tipoRepuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.tiporepuesto_doesnt_exist"));

		if (!canDeleteTipoRepuesto(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		tipoRepuesto.setDeleted(true);
		tipoRepuestoRepository.save(tipoRepuesto);
	}

	@Override
	public void deleteCategoriaTaller(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteCategoriaTaller:%s", id));

		SmparepCategoriaTaller categoriaTaller = categoriaTallerRepository.findOne(id);
		if (categoriaTaller == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.categoriataller_doesnt_exist"));

		if (!canDeleteCategoriaTaller(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		categoriaTallerRepository.delete(categoriaTaller);
	}

	@Override
	public void deleteMarca(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteMarca:%s", id));

		SmparepMarca marca = marcaRepository.findOne(id);
		if (marca == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.marca_doesnt_exist"));

		if (!canDeleteMarca(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		marca.setDeleted(true);
		marcaRepository.save(marca);
	}

	@Override
	public void deleteSerie(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteSerie:%s", id));

		SmparepSerie serie = serieRepository.findOne(id);
		if (serie == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.serie_doesnt_exist"));

		if (!canDeleteSerie(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		serie.setDeleted(true);
		serieRepository.save(serie);
	}

	@Override
	public void deleteTipoVehiculo(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteTipoVehiculo:%s", id));

		SmparepTipoVehiculo tipoVehiculo = tipoVehiculoRepository.findOne(id);
		if (tipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.tipovehiculo_doesnt_exist"));

		if (!canDeleteTipoVehiculo(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		tipoVehiculo.setDeleted(true);
		tipoVehiculoRepository.save(tipoVehiculo);
	}

	@Override
	public void deleteRepuesto(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteRepuesto:%s", id));

		SmparepRepuesto repuesto = repuestoRepository.findOne(id);
		if (repuesto == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.repuesto_doesnt_exist"));

		if (!canDeleteRepuesto(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		repuesto.setDeleted(true);
		repuestoRepository.save(repuesto);
	}

	@Override
	public void deleteRepuestosPorTipoVehiculo(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteRepuestosPorTipoVehiculo:%s", id));

		SmparepRepuestosPorTipoVehiculo repuestosPorTipoVehiculo = repuestosPorTipoVehiculoRepository.findOne(id);
		if (repuestosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.repuestosportipovehiculo_doesnt_exist"));

		if (!canDeleteRepuestosPorTipoVehiculo(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		repuestosPorTipoVehiculoRepository.delete(repuestosPorTipoVehiculo);
	}

	@Override
	public void deleteServicio(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteServicio:%s", id));

		SmparepServicio servicio = servicioRepository.findOne(id);
		if (servicio == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.servicio_doesnt_exist"));

		if (!canDeleteServicio(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		servicio.setDeleted(true);
		servicioRepository.save(servicio);
	}

	@Override
	public void deleteServiciosPorTipoVehiculo(Long id) throws SmException {
		if(logger.isInfoEnabled())logger.info(String.format("deleteServiciosPorTipoVehiculo:%s", id));

		SmparepServiciosPorTipoVehiculo serviciosPorTipoVehiculo = serviciosPorTipoVehiculoRepository.findOne(id);
		if (serviciosPorTipoVehiculo == null)
			throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, getMessage("smpa_repuestos_service.exception.serviciosportipovehiculo_doesnt_exist"));

		if (!canDeleteServiciosPorTipoVehiculo(id)) throw new SmException(SmExceptionCodes.DELETE_NOT_PERMITTED);
		serviciosPorTipoVehiculoRepository.delete(serviciosPorTipoVehiculo);
	}

	/* **********************************************************************
	/* Metodos CanDelete
	/* ******************************************************************* */

	@Override
	public boolean canDeleteSistema(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteSistema:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( subsistemaRepository.existsBySistemaId(id) ) return false;
		if( repuestoRepository.existsBySistemaId(id) ) return false;
		if( servicioRepository.existsBySistemaId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Sistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteSubsistema(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteSubsistema:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( repuestoRepository.existsBySubsistemaId(id) ) return false;
		if( servicioRepository.existsBySubsistemaId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Subsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteTipoRepuesto(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteTipoRepuesto:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( repuestoRepository.existsByTipoId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_TipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteCategoriaTaller(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteCategoriaTaller:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( repuestoRepository.existsByCategoriaTallerId(id) ) return false;
		if( servicioRepository.existsByCategoriaTallerId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_CategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteMarca(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteMarca:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( serieRepository.existsByMarcaId(id) ) return false;
		if( tipoVehiculoRepository.existsByMarcaId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Marca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteSerie(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteSerie:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( tipoVehiculoRepository.existsBySerieId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Serie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteTipoVehiculo(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteTipoVehiculo:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( repuestosPorTipoVehiculoRepository.existsByTipoVehiculoId(id) ) return false;
		if( serviciosPorTipoVehiculoRepository.existsByTipoVehiculoId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_TipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteRepuesto(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteRepuesto:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( repuestosPorTipoVehiculoRepository.existsByRepuestoId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Repuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteRepuestosPorTipoVehiculo(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteRepuestosPorTipoVehiculo:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_RepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteServicio(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteServicio:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
		if( serviciosPorTipoVehiculoRepository.existsByServicioId(id) ) return false;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_Servicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

	@Override
	public boolean canDeleteServiciosPorTipoVehiculo(Long id) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("canDeleteServiciosPorTipoVehiculo:%s", id));

		if (id == null)
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, getMessage(getMessage(SmExceptionCodes.PARAMETER_NULL.getMessageTag())));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:canDelete_ServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return true;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:ServiceImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
