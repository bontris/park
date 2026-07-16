package com.ospinternational.sm.smpa.service.bean.dao.impl.reportes;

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
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataReportes;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;
import com.ospinternational.sm.smpa.service.domain.enums.reportes.SmpadataTipoNotificacion;
import com.ospinternational.sm.smpa.service.bean.dao.reportes.SmpadataReportesDao;
import com.ospinternational.sm.smpa.api.defaults.enums.reportes.FilterReportesApi;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Repository("reportesDao")
public class SmpadataReportesDaoImpl extends SmBaseDao implements SmpadataReportesDao{
	
	//Constantes para alias de criteria
	private static final String ALIAS_TEMA = "tema";
	private static final String ALIAS_MENSAJE = "mensaje";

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
	public List<SmpadataTema> findEntriesTema(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForTemaCompositeFilter(filterList);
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
	public int countTema(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForTemaCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForTemaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpadataTema.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterReportesApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Tema: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						criteria.add(Restrictions.or(
								Restrictions.ilike("codigo", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE)
							));											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterReportesApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterReportesApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADO)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADOPERFILADMINISTRADOR)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADOPERFILSUPERVISOR)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADOPERFILENTIDAD)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADOPERFILTALLER)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADOEMAIL)) {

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
	public List<SmpadataSuscripcionTema> findEntriesSuscripcionTema(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForSuscripcionTemaCompositeFilter(filterList);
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
	public int countSuscripcionTema(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForSuscripcionTemaCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForSuscripcionTemaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpadataSuscripcionTema.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterReportesApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_SuscripcionTema: ***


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
			if (item.getField().equals(FilterReportesApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterReportesApi.FIELD_TEMA)) {
				criteriaSetAlias(ALIAS_TEMA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterReportesApi.FIELD_USUARIOID)) {

				addCriteriaForFilterLong(criteria, item);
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
	public List<SmpadataMensaje> findEntriesMensaje(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForMensajeCompositeFilter(filterList);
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
	public int countMensaje(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForMensajeCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForMensajeCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpadataMensaje.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Mensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Mensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterReportesApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Mensaje: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						criteria.add(Restrictions.or(
								Restrictions.ilike("asunto", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("contenido", filter, MatchMode.ANYWHERE)
							));										
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterReportesApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterReportesApi.FIELD_TEMA)) {
				criteriaSetAlias(ALIAS_TEMA, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterReportesApi.FIELD_ASUNTO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_CONTENIDO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_FECHAENVIO)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterReportesApi.FIELD_CREACION)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterReportesApi.FIELD_USUARIOCREACION)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_PROCESADO)) {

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
	public List<SmpadataNotificacion> findEntriesNotificacion(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForNotificacionCompositeFilter(filterList);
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
	public int countNotificacion(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForNotificacionCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForNotificacionCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpadataNotificacion.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterReportesApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Notificacion: ***


				if(!SmStringUtils.isEmpty((String)item.getValue()))
				{
					String filter = (String) item.getValue();
								
					if(SmStringUtils.isNumeric(filter)){
						criteria.add(Restrictions.eq("id", Long.valueOf(filter)));
						return criteria;
					}
					else
					{	
						if(!setAlias.contains("mensaje")){
							criteria.createAlias("mensaje", "mensaje", JoinType.LEFT_OUTER_JOIN);
							setAlias.add("mensaje");
						}
						
						criteria.add(Restrictions.or(
								Restrictions.ilike("mensaje.asunto", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("mensaje.contenido", filter, MatchMode.ANYWHERE)
							));											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterReportesApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterReportesApi.FIELD_MENSAJE)) {
				criteriaSetAlias(ALIAS_MENSAJE, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterReportesApi.FIELD_TIPONOTIFICACION)) {
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpadataTipoNotificacion.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterReportesApi.FIELD_USUARIOID)) {

				addCriteriaForFilterLong(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterReportesApi.FIELD_CORREO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_FECHA)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterReportesApi.FIELD_ENTREGADO)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterReportesApi.FIELD_FECHAENTREGADO)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterReportesApi.FIELD_LEIDO)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterReportesApi.FIELD_FECHALEIDO)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterReportesApi.FIELD_LOG)) {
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
	public List<SmpadataReportes> findEntriesReportes(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForReportesCompositeFilter(filterList);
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
	public int countReportes(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForReportesCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForReportesCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpadataReportes.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Reportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Reportes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterReportesApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Reportes: ***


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
			if (item.getField().equals(FilterReportesApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterReportesApi.FIELD_TIPO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_PARAMETROS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_CREACION)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterReportesApi.FIELD_AVANCE)) {

				addCriteriaForFilterInteger(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterReportesApi.FIELD_CODIGOMEDIA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_ERROR)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
		}
		return criteria;
	}

	

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
