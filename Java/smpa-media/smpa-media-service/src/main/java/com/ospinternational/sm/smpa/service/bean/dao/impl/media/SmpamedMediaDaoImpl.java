package com.ospinternational.sm.smpa.service.bean.dao.impl.media;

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
import com.ospinternational.sm.smpa.service.domain.media.SmpamedArchivo;
import com.ospinternational.sm.smpa.service.bean.dao.media.SmpamedMediaDao;
import com.ospinternational.sm.smpa.api.defaults.enums.media.FilterMediaApi;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Repository("mediaDao")
public class SmpamedMediaDaoImpl extends SmBaseDao implements SmpamedMediaDao{
	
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
	public List<SmpamedArchivo> findEntriesArchivo(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForArchivoCompositeFilter(filterList);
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
	public int countArchivo(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForArchivoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForArchivoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpamedArchivo.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Archivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Archivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterMediaApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Archivo: ***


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
			if (item.getField().equals(FilterMediaApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterMediaApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterMediaApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterMediaApi.FIELD_TIPO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterMediaApi.FIELD_PUBLICO)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterMediaApi.FIELD_DESCRIPCION)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterMediaApi.FIELD_USUARIO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterMediaApi.FIELD_RUTA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterMediaApi.FIELD_CREACION)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
		}
		return criteria;
	}

	

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
