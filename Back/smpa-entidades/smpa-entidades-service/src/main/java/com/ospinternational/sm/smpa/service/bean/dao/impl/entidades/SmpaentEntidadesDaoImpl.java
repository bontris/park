package com.ospinternational.sm.smpa.service.bean.dao.impl.entidades;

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
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentVehiculo;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentEntidad;
import com.ospinternational.sm.smpa.service.bean.dao.entidades.SmpaentEntidadesDao;
import com.ospinternational.sm.smpa.api.defaults.enums.entidades.FilterEntidadesApi;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Repository("entidadesDao")
public class SmpaentEntidadesDaoImpl extends SmBaseDao implements SmpaentEntidadesDao{
	
	//Constantes para alias de criteria
	private static final String ALIAS_ENTIDAD = "entidad";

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
	public List<SmpaentEntidad> findEntriesEntidad(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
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
		
		Criteria criteria = createCriteria(SmpaentEntidad.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterEntidadesApi.FILTER)) {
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
						
						criteria.add(Restrictions.or(
								Restrictions.ilike("codigo", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE)
							));
																
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterEntidadesApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterEntidadesApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_NOMBRE)) {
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
	public List<SmpaentVehiculo> findEntriesVehiculo(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForVehiculoCompositeFilter(filterList);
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
	public int countVehiculo(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForVehiculoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForVehiculoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaentVehiculo.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Vehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Vehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterEntidadesApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Vehiculo: ***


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
								Restrictions.ilike("serie", filter, MatchMode.ANYWHERE)
							));
																	
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterEntidadesApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterEntidadesApi.FIELD_PLACA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_ENTIDAD)) {
				criteriaSetAlias(ALIAS_ENTIDAD, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterEntidadesApi.FIELD_ALIAS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_MARCA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_SERIE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_MODELO)) {

				addCriteriaForFilterInteger(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterEntidadesApi.FIELD_CLASEVEHICULO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_TIPOCOMBUSTIBLE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_ACTIVO)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterEntidadesApi.FIELD_CREACION)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_INICIOSERVICIO)) {
				addCriteriaForFilterDate(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_FINSERVICIO)) {
				addCriteriaForFilterDate(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_OBSERVACIONES)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
		}
		return criteria;
	}

	

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
