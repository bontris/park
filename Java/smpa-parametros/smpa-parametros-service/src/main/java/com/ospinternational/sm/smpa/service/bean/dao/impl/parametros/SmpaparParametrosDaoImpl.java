package com.ospinternational.sm.smpa.service.bean.dao.impl.parametros;

import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.MatchMode;
import org.hibernate.Criteria;
import javax.persistence.PersistenceContext;
import javax.persistence.EntityManager;
import java.util.List;
import java.util.ArrayList;
import com.ospinternational.sm.util.string.SmStringUtils;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparParametro;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparFestivos;
import com.ospinternational.sm.smpa.service.bean.dao.parametros.SmpaparParametrosDao;
import com.ospinternational.sm.smpa.api.defaults.enums.parametros.FilterParametrosApi;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Repository("parametrosDao")
public class SmpaparParametrosDaoImpl extends SmBaseDao implements SmpaparParametrosDao{
	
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
	public List<SmpaparParametro> findEntriesParametro(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForParametroCompositeFilter(filterList);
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
	public int countParametro(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForParametroCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForParametroCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaparParametro.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Parametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Parametro: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterParametrosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Parametro: ***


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
			if (item.getField().equals(FilterParametrosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterParametrosApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterParametrosApi.FIELD_VALOR)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterParametrosApi.FIELD_DESCRIPCION)) {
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
	public List<SmpaparFestivos> findEntriesFestivos(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForFestivosCompositeFilter(filterList);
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
	public int countFestivos(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForFestivosCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForFestivosCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaparFestivos.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Festivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Festivos: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterParametrosApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Festivos: ***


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
							Restrictions.ilike("descripcion", filter, MatchMode.ANYWHERE)

						));										
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterParametrosApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterParametrosApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterParametrosApi.FIELD_FECHA)) {
				addCriteriaForFilterDate(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterParametrosApi.FIELD_DESCRIPCION)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
		}
		return criteria;
	}

	

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
