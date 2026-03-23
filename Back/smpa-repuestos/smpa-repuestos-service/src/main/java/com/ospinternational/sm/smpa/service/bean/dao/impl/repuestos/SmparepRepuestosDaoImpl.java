package com.ospinternational.sm.smpa.service.bean.dao.impl.repuestos;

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
import com.ospinternational.sm.smpa.service.bean.dao.repuestos.SmparepRepuestosDao;
import com.ospinternational.sm.smpa.api.defaults.enums.repuestos.FilterRepuestosApi;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Repository("repuestosDao")
public class SmparepRepuestosDaoImpl extends SmBaseDao implements SmparepRepuestosDao{
	
	//Constantes para alias de criteria
	private static final String ALIAS_TIPO = "tipo";
	private static final String ALIAS_SERVICIO = "servicio";
	private static final String ALIAS_SERVICIO_CATEGORIATALLER = "servicio.categoriaTaller";
	private static final String ALIAS_REPUESTO_SISTEMA = "repuesto.sistema";
	private static final String ALIAS_SISTEMA = "sistema";
	private static final String ALIAS_CATEGORIATALLER = "categoriaTaller";
	private static final String ALIAS_TIPOVEHICULO_SERIE = "tipoVehiculo.serie";
	private static final String ALIAS_REPUESTO_CATEGORIATALLER = "repuesto.categoriaTaller";
	private static final String ALIAS_SERVICIO_SUBSISTEMA = "servicio.subsistema";
	private static final String ALIAS_MARCA = "marca";
	private static final String ALIAS_REPUESTO_TIPO = "repuesto.tipo";
	private static final String ALIAS_TIPOVEHICULO_MARCA = "tipoVehiculo.marca";
	private static final String ALIAS_SERIE = "serie";
	private static final String ALIAS_REPUESTO_SUBSISTEMA = "repuesto.subsistema";
	private static final String ALIAS_TIPOVEHICULO = "tipoVehiculo";
	private static final String ALIAS_REPUESTO = "repuesto";
	private static final String ALIAS_SUBSISTEMA = "subsistema";
	private static final String ALIAS_SERVICIO_SISTEMA = "servicio.sistema";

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
	public List<SmparepSistema> findEntriesSistema(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForSistemaCompositeFilter(filterList);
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
	public int countSistema(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForSistemaCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForSistemaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepSistema.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Sistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Sistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterRepuestosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Sistema: ***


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
						
						criteria.add(Restrictions.or(
								Restrictions.ilike("codigo", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE)
							));
																
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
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
	public List<SmparepSubsistema> findEntriesSubsistema(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForSubsistemaCompositeFilter(filterList);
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
	public int countSubsistema(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForSubsistemaCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForSubsistemaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepSubsistema.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Subsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Subsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterRepuestosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Subsistema: ***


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
					
						criteria.add(Restrictions.or(
								Restrictions.ilike("codigo", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE)
							));
																
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_SISTEMA)) {
				criteriaSetAlias(ALIAS_SISTEMA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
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
	public List<SmparepTipoRepuesto> findEntriesTipoRepuesto(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForTipoRepuestoCompositeFilter(filterList);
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
	public int countTipoRepuesto(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForTipoRepuestoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForTipoRepuestoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepTipoRepuesto.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_TipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_TipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterRepuestosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_TipoRepuesto: ***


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
						
						criteria.add(Restrictions.or(
								Restrictions.ilike("codigo", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE)
							));
																	
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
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
	public List<SmparepCategoriaTaller> findEntriesCategoriaTaller(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForCategoriaTallerCompositeFilter(filterList);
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
	public int countCategoriaTaller(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForCategoriaTallerCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForCategoriaTallerCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepCategoriaTaller.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_CategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_CategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterRepuestosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_CategoriaTaller: ***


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
			if (item.getField().equals(FilterRepuestosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_DESCRIPCION)) {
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
	public List<SmparepMarca> findEntriesMarca(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForMarcaCompositeFilter(filterList);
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
	public int countMarca(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForMarcaCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForMarcaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepMarca.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Marca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Marca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterRepuestosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Marca: ***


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
						
						criteria.add(Restrictions.or(
								Restrictions.ilike("codigo", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE)
							));
														
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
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
	public List<SmparepSerie> findEntriesSerie(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForSerieCompositeFilter(filterList);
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
	public int countSerie(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForSerieCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForSerieCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepSerie.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Serie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Serie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterRepuestosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Serie: ***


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
						criteria.add(Restrictions.or(
								Restrictions.ilike("codigo", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE)
							));										
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_MARCA)) {
				criteriaSetAlias(ALIAS_MARCA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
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
	public List<SmparepTipoVehiculo> findEntriesTipoVehiculo(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForTipoVehiculoCompositeFilter(filterList);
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
	public int countTipoVehiculo(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForTipoVehiculoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForTipoVehiculoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepTipoVehiculo.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_TipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_TipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterRepuestosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_TipoVehiculo: ***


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
						
						criteria.add(Restrictions.or(
								Restrictions.ilike("codigo", filter, MatchMode.ANYWHERE)
								//Restrictions.ilike("modelo", filter, MatchMode.ANYWHERE)
								
								));
																	
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_MARCA)) {
				criteriaSetAlias(ALIAS_MARCA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERIE)) {
				criteriaSetAlias(ALIAS_SERIE, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CLASE)) {
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepClaseVehiculo.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOCOMBUSTIBLE)) {
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepTipoCombustible.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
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
	public List<SmparepRepuesto> findEntriesRepuesto(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForRepuestoCompositeFilter(filterList);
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
	public int countRepuesto(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForRepuestoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForRepuestoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepRepuesto.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Repuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Repuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterRepuestosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Repuesto: ***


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
						
						criteria.add(Restrictions.or(
								Restrictions.ilike("codigo", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE)
							));
																	
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_SISTEMA)) {
				criteriaSetAlias(ALIAS_SISTEMA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_SUBSISTEMA)) {
				criteriaSetAlias(ALIAS_SUBSISTEMA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPO)) {
				criteriaSetAlias(ALIAS_TIPO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CATEGORIATALLER)) {
				criteriaSetAlias(ALIAS_CATEGORIATALLER, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_UNIDAD)) {
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepUnidades.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_PRECIOUNIDAD)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_PORCENTAJEIVA)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_PERIODOGARANTIA)) {

				addCriteriaForFilterInteger(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOTAS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_APROBADO)) {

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
	public List<SmparepRepuestosPorTipoVehiculo> findEntriesRepuestosPorTipoVehiculo(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForRepuestosPorTipoVehiculoCompositeFilter(filterList);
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
	public int countRepuestosPorTipoVehiculo(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForRepuestosPorTipoVehiculoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForRepuestosPorTipoVehiculoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepRepuestosPorTipoVehiculo.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_RepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_RepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterRepuestosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_RepuestosPorTipoVehiculo: ***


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
						
						/*criteria.add(Restrictions.or(
								Restrictions.ilike("repuesto", filter, MatchMode.ANYWHERE)
								Restrictions.ilike("clase", filter, MatchMode.ANYWHERE)
							));
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
						setAlias.add("tipoVehiculo");
						criteria.add(Restrictions.ilike("tipoVehiculo.codigo", filter, MatchMode.ANYWHERE));
						criteria.createAlias("repuesto", "repuesto", JoinType.LEFT_OUTER_JOIN);
						setAlias.add("repuesto");
						criteria.add(Restrictions.ilike("repuesto.nombre",filter, MatchMode.ANYWHERE));	*/
						if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
						setAlias.add("tipoVehiculo");}
						if(!setAlias.contains("repuesto")){
						criteria.createAlias("repuesto", "repuesto", JoinType.LEFT_OUTER_JOIN);
						setAlias.add("repuesto1");}
						criteria.add(Restrictions.or(
														Restrictions.ilike("repuesto.nombre",filter, MatchMode.ANYWHERE),
														Restrictions.ilike("tipoVehiculo.codigo", filter, MatchMode.ANYWHERE)
													));
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_ID)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);

				addCriteriaForFilterLong(criteria, item);
				continue;

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_CODIGO)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_MARCA)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				criteriaSetAlias(ALIAS_TIPOVEHICULO_MARCA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_SERIE)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				criteriaSetAlias(ALIAS_TIPOVEHICULO_SERIE, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_CLASE)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepClaseVehiculo.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_TIPOCOMBUSTIBLE)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepTipoCombustible.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_ID)) {
				criteriaSetAlias(ALIAS_REPUESTO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);

				addCriteriaForFilterLong(criteria, item);
				continue;

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_CODIGO)) {
				criteriaSetAlias(ALIAS_REPUESTO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_NOMBRE)) {
				criteriaSetAlias(ALIAS_REPUESTO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_SISTEMA)) {
				criteriaSetAlias(ALIAS_REPUESTO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				criteriaSetAlias(ALIAS_REPUESTO_SISTEMA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_SUBSISTEMA)) {
				criteriaSetAlias(ALIAS_REPUESTO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				criteriaSetAlias(ALIAS_REPUESTO_SUBSISTEMA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_TIPO)) {
				criteriaSetAlias(ALIAS_REPUESTO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				criteriaSetAlias(ALIAS_REPUESTO_TIPO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_APROBADO)) {
				criteriaSetAlias(ALIAS_REPUESTO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);

				addCriteriaForFilterBoolean(criteria, item);
				continue;

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_CATEGORIATALLER)) {
				criteriaSetAlias(ALIAS_REPUESTO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				criteriaSetAlias(ALIAS_REPUESTO_CATEGORIATALLER, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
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
	public List<SmparepServicio> findEntriesServicio(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForServicioCompositeFilter(filterList);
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
	public int countServicio(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForServicioCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForServicioCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepServicio.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Servicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Servicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterRepuestosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Servicio: ***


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
						
						criteria.add(Restrictions.or(
								Restrictions.ilike("codigo", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE)
							));
																	
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_SISTEMA)) {
				criteriaSetAlias(ALIAS_SISTEMA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_SUBSISTEMA)) {
				criteriaSetAlias(ALIAS_SUBSISTEMA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CATEGORIATALLER)) {
				criteriaSetAlias(ALIAS_CATEGORIATALLER, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_PRECIO)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_PORCENTAJEIVA)) {

				addCriteriaForFilterDouble(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOTAS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_APROBADO)) {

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
	public List<SmparepServiciosPorTipoVehiculo> findEntriesServiciosPorTipoVehiculo(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForServiciosPorTipoVehiculoCompositeFilter(filterList);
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
	public int countServiciosPorTipoVehiculo(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForServiciosPorTipoVehiculoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForServiciosPorTipoVehiculoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepServiciosPorTipoVehiculo.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_ServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_ServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterRepuestosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_ServiciosPorTipoVehiculo: ***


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
						if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
						setAlias.add("tipoVehiculo");}
						if(!setAlias.contains("servicio")){
						criteria.createAlias("servicio", "servicio", JoinType.LEFT_OUTER_JOIN);
						setAlias.add("servicio");}
						criteria.add(Restrictions.or(
														Restrictions.ilike("servicio.nombre",filter, MatchMode.ANYWHERE),
														Restrictions.ilike("tipoVehiculo.codigo", filter, MatchMode.ANYWHERE)
													));	
						
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_ID)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);

				addCriteriaForFilterLong(criteria, item);
				continue;

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_CODIGO)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_MARCA)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				criteriaSetAlias(ALIAS_TIPOVEHICULO_MARCA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_SERIE)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				criteriaSetAlias(ALIAS_TIPOVEHICULO_SERIE, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_CLASE)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepClaseVehiculo.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_TIPOCOMBUSTIBLE)) {
				criteriaSetAlias(ALIAS_TIPOVEHICULO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepTipoCombustible.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_ID)) {
				criteriaSetAlias(ALIAS_SERVICIO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);

				addCriteriaForFilterLong(criteria, item);
				continue;

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_CODIGO)) {
				criteriaSetAlias(ALIAS_SERVICIO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_NOMBRE)) {
				criteriaSetAlias(ALIAS_SERVICIO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_SISTEMA)) {
				criteriaSetAlias(ALIAS_SERVICIO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				criteriaSetAlias(ALIAS_SERVICIO_SISTEMA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_SUBSISTEMA)) {
				criteriaSetAlias(ALIAS_SERVICIO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				criteriaSetAlias(ALIAS_SERVICIO_SUBSISTEMA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_APROBADO)) {
				criteriaSetAlias(ALIAS_SERVICIO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);

				addCriteriaForFilterBoolean(criteria, item);
				continue;

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_CATEGORIATALLER)) {
				criteriaSetAlias(ALIAS_SERVICIO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				criteriaSetAlias(ALIAS_SERVICIO_CATEGORIATALLER, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
		}
		return criteria;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
