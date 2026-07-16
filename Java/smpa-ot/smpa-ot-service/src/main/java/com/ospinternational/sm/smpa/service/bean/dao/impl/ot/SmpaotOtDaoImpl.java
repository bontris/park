package com.ospinternational.sm.smpa.service.bean.dao.impl.ot;

import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;
import org.hibernate.sql.JoinType;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.MatchMode;
import org.hibernate.Criteria;
import javax.persistence.PersistenceContext;
import javax.persistence.EntityManager;
import java.util.Set;
import java.util.List;
import java.util.HashSet;
import java.util.ArrayList;
import com.ospinternational.sm.util.string.SmStringUtils;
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
import com.ospinternational.sm.smpa.service.bean.dao.ot.SmpaotOtDao;
import com.ospinternational.sm.smpa.api.defaults.enums.ot.FilterOtApi;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Repository("otDao")
public class SmpaotOtDaoImpl extends SmBaseDao implements SmpaotOtDao{
	
	//Constantes para alias de criteria
	private static final String ALIAS_TALLER = "taller";
	private static final String ALIAS_TIPOMANTENIMIENTO = "tipoMantenimiento";
	private static final String ALIAS_ENTIDAD = "entidad";
	private static final String ALIAS_CONTRATO = "contrato";
	private static final String ALIAS_FORMULARIOINGRESO = "formularioIngreso";

	@PersistenceContext(unitName="customEntityManagerFactory")
	/** Necesario por extension del SmBaseDao*/
	private EntityManager entityManager;
	
	@Override
	/** Necesario por extension del SmBaseDao*/
	protected EntityManager getEntityManager() {
		return entityManager;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	@SuppressWarnings("unchecked")
	@Override
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public List<SmpaotOrdenTrabajo> findEntriesOrdenTrabajo(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForOrdenTrabajoCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
	}
	
	@Override
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public int countOrdenTrabajo(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForOrdenTrabajoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForOrdenTrabajoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotOrdenTrabajo.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_OrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_OrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_OrdenTrabajo: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.or(
								Restrictions.eq("id", Long.valueOf(filter)),
								Restrictions.ilike("placa", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("alias", filter, MatchMode.ANYWHERE)
						));
						//return criteria;
					}
					else
					{	
						criteria.add(Restrictions.or(
								Restrictions.ilike("placa", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("alias", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("marca", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("serie", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("claseVehiculo", filter, MatchMode.ANYWHERE)
							));											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_PLACA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_ALIAS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_MARCA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_SERIE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_CLASEVEHICULO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_DATOSEXTRAVEHICULO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_TIPOMANTENIMIENTO)) {
				criteriaSetAlias(ALIAS_TIPOMANTENIMIENTO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_CREACION)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIOCREACION)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_ENTIDAD)) {
				criteriaSetAlias(ALIAS_ENTIDAD, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_PRIORIDAD)) {
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpaotPrioridadOt.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_ESTADO)) {
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpaotEstadoOt.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_DESCRIPCION)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_TALLER)) {
				criteriaSetAlias(ALIAS_TALLER, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_CONTRATO)) {
				criteriaSetAlias(ALIAS_CONTRATO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_FORMULARIOINGRESOID)) {

				addCriteriaForFilterLong(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_FORMULARIOSALIDAID)) {

				addCriteriaForFilterLong(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_CIERRE)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_ALARMA)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_SUBTOTALREPUESTOS)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_SUBTOTALSERVICIOS)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_TOTALCOTIZADO)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_TOTALCERRADO)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_FACTURAREPUESTOS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_FACTURASERVICIOS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_REINCIDENTE)) {

				addCriteriaForFilterInteger(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_FECHAANSESTADO)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_FECHAANSCANCELACION)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
		}
		return criteria;
	}
	@SuppressWarnings("unchecked")
	@Override
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public List<SmpaotEntidad> findEntriesEntidad(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForEntidadCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
	}
	
	@Override
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public int countEntidad(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForEntidadCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForEntidadCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotEntidad.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Entidad: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						//TODO Personalizar DAOIMPL para Filtro general
						/****
						criteria.add(Restrictions.or(
								Restrictions.ilike("code", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("name", filter, MatchMode.ANYWHERE)
							));
						****/											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
		}
		return criteria;
	}
	@SuppressWarnings("unchecked")
	@Override
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public List<SmpaotTaller> findEntriesTaller(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForTallerCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
	}
	
	@Override
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public int countTaller(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForTallerCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForTallerCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotTaller.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Taller: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						//TODO Personalizar DAOIMPL para Filtro general
						/****
						criteria.add(Restrictions.or(
								Restrictions.ilike("code", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("name", filter, MatchMode.ANYWHERE)
							));
						****/											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
		}
		return criteria;
	}
	@SuppressWarnings("unchecked")
	@Override
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public List<SmpaotTipoMantenimiento> findEntriesTipoMantenimiento(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForTipoMantenimientoCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
	}
	
	@Override
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public int countTipoMantenimiento(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForTipoMantenimientoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForTipoMantenimientoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotTipoMantenimiento.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_TipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_TipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_TipoMantenimiento: ***


				if(!SmStringUtils.isEmpty(item.getValue()))
				{
					String filter = item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						//TODO Validar filtro general
						criteria.add(Restrictions.or(
							Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE),
							Restrictions.ilike("codigo", filter, MatchMode.ANYWHERE)

						));										
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_ANSENPROCESO)) {

				addCriteriaForFilterInteger(criteria, item);
				continue;

			}
		}
		return criteria;
	}
	@SuppressWarnings("unchecked")
	@Override
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public List<SmpaotTrazabilidadOt> findEntriesTrazabilidadOt(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForTrazabilidadOtCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
	}
	
	@Override
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public int countTrazabilidadOt(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForTrazabilidadOtCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForTrazabilidadOtCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotTrazabilidadOt.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_TrazabilidadOt: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						//TODO Personalizar DAOIMPL para Filtro general
						/****
						criteria.add(Restrictions.or(
								Restrictions.ilike("code", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("name", filter, MatchMode.ANYWHERE)
							));
						****/											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_OTID)) {

				addCriteriaForFilterLong(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_FECHA)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_FECHAFIN)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_DESCRIPCION)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_FECHALIMITE)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
		}
		return criteria;
	}
	@SuppressWarnings("unchecked")
	@Override
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public List<SmpaotFormularioIngreso> findEntriesFormularioIngreso(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForFormularioIngresoCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
	}
	
	@Override
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public int countFormularioIngreso(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForFormularioIngresoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForFormularioIngresoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotFormularioIngreso.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_FormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_FormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_FormularioIngreso: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						//TODO Personalizar DAOIMPL para Filtro general
						/****
						criteria.add(Restrictions.or(
								Restrictions.ilike("code", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("name", filter, MatchMode.ANYWHERE)
							));
						****/											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_OTID)) {

				addCriteriaForFilterLong(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_FECHA)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_PLACA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_MARCA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_SERIE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_CLASEVEHICULO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_TIPOCOMBUSTIBLE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_RESPONSABLE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_CELULARRESPONSABLE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_EMAILRESPONSABLE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_KILOMETRAJE)) {

				addCriteriaForFilterInteger(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_FOTOPLACA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_FOTOKILOMETRAJE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_FIRMA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_TIENEHERRAMIENTAS)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
		}
		return criteria;
	}
	@SuppressWarnings("unchecked")
	@Override
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public List<SmpaotFormularioSalida> findEntriesFormularioSalida(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForFormularioSalidaCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
	}
	
	@Override
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public int countFormularioSalida(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForFormularioSalidaCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForFormularioSalidaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotFormularioSalida.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_FormularioSalida: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						//TODO Personalizar DAOIMPL para Filtro general
						/****
						criteria.add(Restrictions.or(
								Restrictions.ilike("code", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("name", filter, MatchMode.ANYWHERE)
							));
						****/											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_OTID)) {

				addCriteriaForFilterLong(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_FECHA)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_FORMULARIOINGRESO)) {
				criteriaSetAlias(ALIAS_FORMULARIOINGRESO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_FIRMA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_RECIBEASATISFACCION)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
		}
		return criteria;
	}
	@SuppressWarnings("unchecked")
	@Override
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public List<SmpaotRepuestosOt> findEntriesRepuestosOt(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForRepuestosOtCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
	}
	
	@Override
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public int countRepuestosOt(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForRepuestosOtCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForRepuestosOtCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotRepuestosOt.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_RepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_RepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_RepuestosOt: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						//TODO Personalizar DAOIMPL para Filtro general
						/****
						criteria.add(Restrictions.or(
								Restrictions.ilike("code", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("name", filter, MatchMode.ANYWHERE)
							));
						****/											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_OTID)) {

				addCriteriaForFilterLong(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_FECHA)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_CODIGOREPUESTO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_NOMBREREPUESTO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_UNIDADES)) {

				addCriteriaForFilterInteger(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_VALORSINIVA)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_VALORIVA)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_FECHAFINGARANTIA)) {
				addCriteriaForFilterDate(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_ADICIONAL)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_APROBADO)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_EVIDENCIA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
		}
		return criteria;
	}
	@SuppressWarnings("unchecked")
	@Override
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public List<SmpaotServiciosOt> findEntriesServiciosOt(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForServiciosOtCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
	}
	
	@Override
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public int countServiciosOt(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForServiciosOtCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForServiciosOtCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotServiciosOt.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_ServiciosOt: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						//TODO Personalizar DAOIMPL para Filtro general
						/****
						criteria.add(Restrictions.or(
								Restrictions.ilike("code", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("name", filter, MatchMode.ANYWHERE)
							));
						****/											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_OTID)) {

				addCriteriaForFilterLong(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_FECHA)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_CODIGOSERVICIO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_NOMBRESERVICIO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_VALORSINIVA)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_VALORIVA)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_ADICIONAL)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_APROBADO)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_UNIDADES)) {

				addCriteriaForFilterInteger(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_EVIDENCIA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
		}
		return criteria;
	}
	@SuppressWarnings("unchecked")
	@Override
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public List<SmpaotContrato> findEntriesContrato(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForContratoCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
	}
	
	@Override
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public int countContrato(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForContratoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForContratoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotContrato.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Contrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Contrato: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Contrato: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						//TODO Personalizar DAOIMPL para Filtro general
						/****
						criteria.add(Restrictions.or(
								Restrictions.ilike("code", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("name", filter, MatchMode.ANYWHERE)
							));
						****/											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_DESCRIPCION)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_FECHAINICIO)) {
				addCriteriaForFilterDate(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_FECHAFIN)) {
				addCriteriaForFilterDate(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_ACTIVO)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_CORREOSNOTIFICACION)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
		}
		return criteria;
	}
	@SuppressWarnings("unchecked")
	@Override
	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public List<SmpaotPresupuesto> findEntriesPresupuesto(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForPresupuestoCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
	}
	
	@Override
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param genericFilter
	 * @param pageable
	 * @return
	 */
	public int countPresupuesto(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForPresupuestoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForPresupuestoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotPresupuesto.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Presupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Presupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Presupuesto: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						if(!setAlias.contains("entidad")){
							criteria.createAlias("entidad", "entidad", JoinType.LEFT_OUTER_JOIN);
							setAlias.add("entidad");
						}	
						if(!setAlias.contains("taller")){
							criteria.createAlias("taller", "taller", JoinType.LEFT_OUTER_JOIN);
							setAlias.add("taller");
						}						

						criteria.add(Restrictions.or(
								Restrictions.ilike("taller.codigo", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("taller.nombre", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("entidad.codigo", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("entidad.nombre", filter, MatchMode.ANYWHERE)
							));
										
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_CONTRATO)) {
				criteriaSetAlias(ALIAS_CONTRATO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_CATEGORIA)) {
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpaotCategoriaPresupuesto.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_ENTIDAD)) {
				criteriaSetAlias(ALIAS_ENTIDAD, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_TALLER)) {
				criteriaSetAlias(ALIAS_TALLER, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_VALORPRESUPUESTO)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_ESTADO)) {
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpaotEstadoPresupuesto.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_ULTIMAACTUALIZACION)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_VALORCERRADO)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_VALORRESERVADO)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterOtApi.FIELD_MENSAJESSISTEMA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_ALARMAGENERADA)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
		}
		return criteria;
	}

	

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
