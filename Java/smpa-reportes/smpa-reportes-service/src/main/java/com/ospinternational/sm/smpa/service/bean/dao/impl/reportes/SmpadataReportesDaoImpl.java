package com.ospinternational.sm.smpa.service.bean.dao.impl.reportes;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Criteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.sql.JoinType;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.ospinternational.sm.api.data.list.FilterCondition;
import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.smpa.api.defaults.enums.reportes.FilterReportesApi;
import com.ospinternational.sm.smpa.service.bean.dao.reportes.SmpadataReportesDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.util.string.SmStringUtils;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;
import org.hibernate.criterion.MatchMode;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;
import com.ospinternational.sm.util.date.DateTimeUtils;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Repository("reportesDao")
public class SmpadataReportesDaoImpl extends SmBaseDao implements SmpadataReportesDao{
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
		return (List<SmpadataTema>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForTemaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpadataTema.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Tema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
				try {
					if (item.getCondition() == null)
						continue;
						
					if( item.getCondition().equals(FilterCondition.IN)) {
						Object[] idArray = convertJsonStringToObjectArray((String) item.getValue());
						List<Long> idContainer = new ArrayList<Long>();
						for (int i = 0; i < idArray.length; i++) {
							idContainer.add(Long.parseLong((String) idArray[i]));
						}
						criteria.add(Restrictions.in(item.getField(), idContainer ));
						continue;
					}						
						
					Long value = Long.parseLong((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
																	
					}
				} catch (NumberFormatException e) {
					logger.error("getCriteriaForTemaCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_reportes_service.exception.reportes_numeric_id"));
				}
			}
			if (item.getField().equals(FilterReportesApi.FIELD_CODIGO)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
					
				String value = (String) convertJsonStringToObjectArray((String) item.getValue())[0];
				
				switch ((String) item.getCondition()) {

				case FilterCondition.FIRST_CONTAINS:
					criteria.add(Restrictions.ilike(item.getField(), String.valueOf(value), MatchMode.ANYWHERE));
					break;
				case FilterCondition.FIRST_NOT_CONTAINS:
					criteria.add(Restrictions.not(Restrictions.ilike(item.getField(), String.valueOf(value), MatchMode.ANYWHERE)));
					break;
					
				case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), String.valueOf(value)));
						break;	
						
				case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
				}
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_NOMBRE)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
					
				String value = (String) convertJsonStringToObjectArray((String) item.getValue())[0];
				
				switch ((String) item.getCondition()) {

				case FilterCondition.FIRST_CONTAINS:
					criteria.add(Restrictions.ilike(item.getField(), String.valueOf(value), MatchMode.ANYWHERE));
					break;
				case FilterCondition.FIRST_NOT_CONTAINS:
					criteria.add(Restrictions.not(Restrictions.ilike(item.getField(), String.valueOf(value), MatchMode.ANYWHERE)));
					break;
					
				case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), String.valueOf(value)));
						break;	
						
				case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
				}
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADO)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Boolean value = Boolean.parseBoolean((String) convertJsonStringToObjectArray((String) item.getValue())[0]);

					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
					}
				} catch (Exception e) {
					logger.error("getCriteriaForSmEntityMasterCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("appcode_smentity_service.exception.smentity_master_numeric_id"));
				}

				}
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADOPERFILADMINISTRADOR)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Boolean value = Boolean.parseBoolean((String) convertJsonStringToObjectArray((String) item.getValue())[0]);

					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
					}
				} catch (Exception e) {
					logger.error("getCriteriaForSmEntityMasterCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("appcode_smentity_service.exception.smentity_master_numeric_id"));
				}

				}
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADOPERFILSUPERVISOR)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Boolean value = Boolean.parseBoolean((String) convertJsonStringToObjectArray((String) item.getValue())[0]);

					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
					}
				} catch (Exception e) {
					logger.error("getCriteriaForSmEntityMasterCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("appcode_smentity_service.exception.smentity_master_numeric_id"));
				}

				}
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADOPERFILENTIDAD)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Boolean value = Boolean.parseBoolean((String) convertJsonStringToObjectArray((String) item.getValue())[0]);

					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
					}
				} catch (Exception e) {
					logger.error("getCriteriaForSmEntityMasterCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("appcode_smentity_service.exception.smentity_master_numeric_id"));
				}

				}
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADOPERFILTALLER)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Boolean value = Boolean.parseBoolean((String) convertJsonStringToObjectArray((String) item.getValue())[0]);

					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
					}
				} catch (Exception e) {
					logger.error("getCriteriaForSmEntityMasterCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("appcode_smentity_service.exception.smentity_master_numeric_id"));
				}

				}
			if (item.getField().equals(FilterReportesApi.FIELD_HABILITADOEMAIL)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Boolean value = Boolean.parseBoolean((String) convertJsonStringToObjectArray((String) item.getValue())[0]);

					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
					}
				} catch (Exception e) {
					logger.error("getCriteriaForSmEntityMasterCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("appcode_smentity_service.exception.smentity_master_numeric_id"));
				}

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
		return (List<SmpadataSuscripcionTema>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForSuscripcionTemaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpadataSuscripcionTema.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_SuscripcionTema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
				try {
					if (item.getCondition() == null)
						continue;
						
					if( item.getCondition().equals(FilterCondition.IN)) {
						Object[] idArray = convertJsonStringToObjectArray((String) item.getValue());
						List<Long> idContainer = new ArrayList<Long>();
						for (int i = 0; i < idArray.length; i++) {
							idContainer.add(Long.parseLong((String) idArray[i]));
						}
						criteria.add(Restrictions.in(item.getField(), idContainer ));
						continue;
					}						
						
					Long value = Long.parseLong((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
																	
					}
				} catch (NumberFormatException e) {
					logger.error("getCriteriaForSuscripcionTemaCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_reportes_service.exception.reportes_numeric_id"));
				}
			}
			if (item.getField().equals(FilterReportesApi.FIELD_TEMA)) {
				if(!setAlias.contains("tema")){
					criteria.createAlias("tema", "tema", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tema");
				}
				if (item.getCondition() == null) continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}
				
				try {
					Object[] idArray = convertJsonStringToObjectArray((String) item.getValue());
					List<Long> idContainer = new ArrayList<Long>();
					JSONArray storeIdJson = (JSONArray) idArray[0];
					for (int i = 0; i < storeIdJson.length(); i++) {
						idContainer.add(Long.parseLong((String) storeIdJson.getString(i)));
					}
				
					switch ((String) item.getCondition()) {
					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), idContainer.get(0)));
						break;					
					case FilterCondition.FIRST_ONE_OR_MORE:
						criteria.add(Restrictions.in(item.getField(), idContainer));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.not(Restrictions.in(item.getField(), idContainer)));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;	
					}
				}
			catch (NumberFormatException e) {/*Not a number*/}
			}
			if (item.getField().equals(FilterReportesApi.FIELD_USUARIOID)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
						
					Long initValue = null;
					Long endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterReportesApi.FILTER);
					
					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						initValue = Long.parseLong((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Long.parseLong((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
					}
										
					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), initValue));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), initValue));
						break;
						
					case FilterCondition.MORE_THAN_OR_EQUAL:
						criteria.add(Restrictions.ge(item.getField(), initValue));
						break;
						
					case FilterCondition.LESS_THAN_OR_EQUAL:
						criteria.add(Restrictions.le(item.getField(), initValue));
						break;
						
					case FilterCondition.FIRST_BETWEEN:
						criteria.add(Restrictions.between(item.getField(), initValue, endValue));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
						
					case FilterCondition.FIRST_ONE_OR_MORE:
						criteria.add(Restrictions.in(item.getField(), initValue));
						break;						
						
					}
				} catch (Exception e) {
					logger.error("getCriteriaForSuscripcionTemaCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_reportes_service.exception.suscripciontema_numeric_id"));
				}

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
		return (List<SmpadataMensaje>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForMensajeCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpadataMensaje.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Mensaje: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
				try {
					if (item.getCondition() == null)
						continue;
						
					if( item.getCondition().equals(FilterCondition.IN)) {
						Object[] idArray = convertJsonStringToObjectArray((String) item.getValue());
						List<Long> idContainer = new ArrayList<Long>();
						for (int i = 0; i < idArray.length; i++) {
							idContainer.add(Long.parseLong((String) idArray[i]));
						}
						criteria.add(Restrictions.in(item.getField(), idContainer ));
						continue;
					}						
						
					Long value = Long.parseLong((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
																	
					}
				} catch (NumberFormatException e) {
					logger.error("getCriteriaForMensajeCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_reportes_service.exception.reportes_numeric_id"));
				}
			}
			if (item.getField().equals(FilterReportesApi.FIELD_TEMA)) {
				if(!setAlias.contains("tema")){
					criteria.createAlias("tema", "tema", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tema");
				}
				if (item.getCondition() == null) continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}
				
				try {
					Object[] idArray = convertJsonStringToObjectArray((String) item.getValue());
					List<Long> idContainer = new ArrayList<Long>();
					JSONArray storeIdJson = (JSONArray) idArray[0];
					for (int i = 0; i < storeIdJson.length(); i++) {
						idContainer.add(Long.parseLong((String) storeIdJson.getString(i)));
					}
				
					switch ((String) item.getCondition()) {
					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), idContainer.get(0)));
						break;					
					case FilterCondition.FIRST_ONE_OR_MORE:
						criteria.add(Restrictions.in(item.getField(), idContainer));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.not(Restrictions.in(item.getField(), idContainer)));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;	
					}
				}
			catch (NumberFormatException e) {/*Not a number*/}
			}
			if (item.getField().equals(FilterReportesApi.FIELD_ASUNTO)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
					
				String value = (String) convertJsonStringToObjectArray((String) item.getValue())[0];
				
				switch ((String) item.getCondition()) {

				case FilterCondition.FIRST_CONTAINS:
					criteria.add(Restrictions.ilike(item.getField(), String.valueOf(value), MatchMode.ANYWHERE));
					break;
				case FilterCondition.FIRST_NOT_CONTAINS:
					criteria.add(Restrictions.not(Restrictions.ilike(item.getField(), String.valueOf(value), MatchMode.ANYWHERE)));
					break;
					
				case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), String.valueOf(value)));
						break;	
						
				case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
				}
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_CONTENIDO)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
					
				String value = (String) convertJsonStringToObjectArray((String) item.getValue())[0];
				
				switch ((String) item.getCondition()) {

				case FilterCondition.FIRST_CONTAINS:
					criteria.add(Restrictions.ilike(item.getField(), String.valueOf(value), MatchMode.ANYWHERE));
					break;
				case FilterCondition.FIRST_NOT_CONTAINS:
					criteria.add(Restrictions.not(Restrictions.ilike(item.getField(), String.valueOf(value), MatchMode.ANYWHERE)));
					break;
					
				case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), String.valueOf(value)));
						break;	
						
				case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
				}
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_FECHAENVIO)) {
				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Calendar calendar = Calendar.getInstance();
					Date initial = new Date();
					Date end = new Date();

					DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH);
					
					switch ((String) item.getCondition()) {
					case FilterCondition.FIRST_BETWEEN:
						Date[] dateArray = convertJsonStringToDateArray((String) item.getValue());
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(dateArray[0]),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime((dateArray[1]))));
						break;
					
					case FilterCondition.FIRST_TODAY:
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, +1);
						calendar.set(Calendar.HOUR_OF_DAY, 23);
					    calendar.set(Calendar.MINUTE, 59);
					    calendar.set(Calendar.SECOND, 59);
					    calendar.set(Calendar.MILLISECOND, 999);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;

					case FilterCondition.FIRST_YESTERDAY:
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;

					case FilterCondition.THIS_WEEK:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.FIRST_LAST_WEEK:
						calendar.add(Calendar.DATE, -7);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;	
						
					case FilterCondition.LAST_TWO_WEEKS:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -15);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.THIS_MONTH:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						int today = calendar.get(Calendar.DATE);
						calendar.add(Calendar.DAY_OF_MONTH,-today);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.LAST_MONTH:
						calendar.add(Calendar.MONTH, -1);
						int maxdays = calendar.getActualMaximum(Calendar.DATE);
						calendar.set(Calendar.DATE, maxdays);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.THIS_YEAR:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.set(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;

					}
				} catch (ParseException e) {
					logger.error("getCriteriaForMensajeCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterReportesApi.FIELD_CREACION)) {
				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Calendar calendar = Calendar.getInstance();
					Date initial = new Date();
					Date end = new Date();

					DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH);
					
					switch ((String) item.getCondition()) {
					case FilterCondition.FIRST_BETWEEN:
						Date[] dateArray = convertJsonStringToDateArray((String) item.getValue());
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(dateArray[0]),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime((dateArray[1]))));
						break;
					
					case FilterCondition.FIRST_TODAY:
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, +1);
						calendar.set(Calendar.HOUR_OF_DAY, 23);
					    calendar.set(Calendar.MINUTE, 59);
					    calendar.set(Calendar.SECOND, 59);
					    calendar.set(Calendar.MILLISECOND, 999);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;

					case FilterCondition.FIRST_YESTERDAY:
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;

					case FilterCondition.THIS_WEEK:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.FIRST_LAST_WEEK:
						calendar.add(Calendar.DATE, -7);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;	
						
					case FilterCondition.LAST_TWO_WEEKS:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -15);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.THIS_MONTH:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						int today = calendar.get(Calendar.DATE);
						calendar.add(Calendar.DAY_OF_MONTH,-today);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.LAST_MONTH:
						calendar.add(Calendar.MONTH, -1);
						int maxdays = calendar.getActualMaximum(Calendar.DATE);
						calendar.set(Calendar.DATE, maxdays);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.THIS_YEAR:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.set(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;

					}
				} catch (ParseException e) {
					logger.error("getCriteriaForMensajeCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterReportesApi.FIELD_USUARIOCREACION)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
					
				String value = (String) convertJsonStringToObjectArray((String) item.getValue())[0];
				
				switch ((String) item.getCondition()) {

				case FilterCondition.FIRST_CONTAINS:
					criteria.add(Restrictions.ilike(item.getField(), String.valueOf(value), MatchMode.ANYWHERE));
					break;
				case FilterCondition.FIRST_NOT_CONTAINS:
					criteria.add(Restrictions.not(Restrictions.ilike(item.getField(), String.valueOf(value), MatchMode.ANYWHERE)));
					break;
					
				case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), String.valueOf(value)));
						break;	
						
				case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
				}
			}
			
			if (item.getField().equals(FilterReportesApi.FIELD_PROCESADO)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Boolean value = Boolean.parseBoolean((String) convertJsonStringToObjectArray((String) item.getValue())[0]);

					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
					}
				} catch (Exception e) {
					logger.error("getCriteriaForSmEntityMasterCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("appcode_smentity_service.exception.smentity_master_numeric_id"));
				}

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
		return (List<SmpadataNotificacion>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForNotificacionCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpadataNotificacion.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Notificacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
				try {
					if (item.getCondition() == null)
						continue;
						
					if( item.getCondition().equals(FilterCondition.IN)) {
						Object[] idArray = convertJsonStringToObjectArray((String) item.getValue());
						List<Long> idContainer = new ArrayList<Long>();
						for (int i = 0; i < idArray.length; i++) {
							idContainer.add(Long.parseLong((String) idArray[i]));
						}
						criteria.add(Restrictions.in(item.getField(), idContainer ));
						continue;
					}						
						
					Long value = Long.parseLong((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
																	
					}
				} catch (NumberFormatException e) {
					logger.error("getCriteriaForNotificacionCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_reportes_service.exception.reportes_numeric_id"));
				}
			}
			if (item.getField().equals(FilterReportesApi.FIELD_MENSAJE)) {
				if(!setAlias.contains("mensaje")){
					criteria.createAlias("mensaje", "mensaje", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("mensaje");
				}
				if (item.getCondition() == null) continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}
				
				try {
					Object[] idArray = convertJsonStringToObjectArray((String) item.getValue());
					List<Long> idContainer = new ArrayList<Long>();
					JSONArray storeIdJson = (JSONArray) idArray[0];
					for (int i = 0; i < storeIdJson.length(); i++) {
						idContainer.add(Long.parseLong((String) storeIdJson.getString(i)));
					}
				
					switch ((String) item.getCondition()) {
					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), idContainer.get(0)));
						break;					
					case FilterCondition.FIRST_ONE_OR_MORE:
						criteria.add(Restrictions.in(item.getField(), idContainer));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.not(Restrictions.in(item.getField(), idContainer)));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;	
					}
				}
			catch (NumberFormatException e) {/*Not a number*/}
			}
			if (item.getField().equals(FilterReportesApi.FIELD_USUARIOID)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
						
					Long initValue = null;
					Long endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterReportesApi.FILTER);
					
					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						initValue = Long.parseLong((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Long.parseLong((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
					}
										
					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), initValue));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), initValue));
						break;
						
					case FilterCondition.MORE_THAN_OR_EQUAL:
						criteria.add(Restrictions.ge(item.getField(), initValue));
						break;
						
					case FilterCondition.LESS_THAN_OR_EQUAL:
						criteria.add(Restrictions.le(item.getField(), initValue));
						break;
						
					case FilterCondition.FIRST_BETWEEN:
						criteria.add(Restrictions.between(item.getField(), initValue, endValue));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
						
					case FilterCondition.FIRST_ONE_OR_MORE:
						criteria.add(Restrictions.in(item.getField(), initValue));
						break;						
						
					}
				} catch (Exception e) {
					logger.error("getCriteriaForNotificacionCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_reportes_service.exception.notificacion_numeric_id"));
				}

				}
			if (item.getField().equals(FilterReportesApi.FIELD_FECHA)) {
				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Calendar calendar = Calendar.getInstance();
					Date initial = new Date();
					Date end = new Date();

					DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH);
					
					switch ((String) item.getCondition()) {
					case FilterCondition.FIRST_BETWEEN:
						Date[] dateArray = convertJsonStringToDateArray((String) item.getValue());
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(dateArray[0]),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime((dateArray[1]))));
						break;
					
					case FilterCondition.FIRST_TODAY:
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, +1);
						calendar.set(Calendar.HOUR_OF_DAY, 23);
					    calendar.set(Calendar.MINUTE, 59);
					    calendar.set(Calendar.SECOND, 59);
					    calendar.set(Calendar.MILLISECOND, 999);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;

					case FilterCondition.FIRST_YESTERDAY:
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;

					case FilterCondition.THIS_WEEK:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.FIRST_LAST_WEEK:
						calendar.add(Calendar.DATE, -7);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;	
						
					case FilterCondition.LAST_TWO_WEEKS:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -15);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.THIS_MONTH:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						int today = calendar.get(Calendar.DATE);
						calendar.add(Calendar.DAY_OF_MONTH,-today);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.LAST_MONTH:
						calendar.add(Calendar.MONTH, -1);
						int maxdays = calendar.getActualMaximum(Calendar.DATE);
						calendar.set(Calendar.DATE, maxdays);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.THIS_YEAR:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.set(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;

					}
				} catch (ParseException e) {
					logger.error("getCriteriaForNotificacionCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterReportesApi.FIELD_ENTREGADO)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Boolean value = Boolean.parseBoolean((String) convertJsonStringToObjectArray((String) item.getValue())[0]);

					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
					}
				} catch (Exception e) {
					logger.error("getCriteriaForSmEntityMasterCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("appcode_smentity_service.exception.smentity_master_numeric_id"));
				}

				}
			if (item.getField().equals(FilterReportesApi.FIELD_FECHAENTREGADO)) {
				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Calendar calendar = Calendar.getInstance();
					Date initial = new Date();
					Date end = new Date();

					DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH);
					
					switch ((String) item.getCondition()) {
					case FilterCondition.FIRST_BETWEEN:
						Date[] dateArray = convertJsonStringToDateArray((String) item.getValue());
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(dateArray[0]),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime((dateArray[1]))));
						break;
					
					case FilterCondition.FIRST_TODAY:
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, +1);
						calendar.set(Calendar.HOUR_OF_DAY, 23);
					    calendar.set(Calendar.MINUTE, 59);
					    calendar.set(Calendar.SECOND, 59);
					    calendar.set(Calendar.MILLISECOND, 999);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;

					case FilterCondition.FIRST_YESTERDAY:
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;

					case FilterCondition.THIS_WEEK:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.FIRST_LAST_WEEK:
						calendar.add(Calendar.DATE, -7);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;	
						
					case FilterCondition.LAST_TWO_WEEKS:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -15);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.THIS_MONTH:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						int today = calendar.get(Calendar.DATE);
						calendar.add(Calendar.DAY_OF_MONTH,-today);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.LAST_MONTH:
						calendar.add(Calendar.MONTH, -1);
						int maxdays = calendar.getActualMaximum(Calendar.DATE);
						calendar.set(Calendar.DATE, maxdays);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.THIS_YEAR:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.set(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;

					}
				} catch (ParseException e) {
					logger.error("getCriteriaForNotificacionCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterReportesApi.FIELD_LEIDO)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Boolean value = Boolean.parseBoolean((String) convertJsonStringToObjectArray((String) item.getValue())[0]);

					switch ((String) item.getCondition()) {

					case FilterCondition.FIRST_EQUAL:
						criteria.add(Restrictions.eq(item.getField(), value));
						break;

					case FilterCondition.FIRST_NOT_EQUALS:
						criteria.add(Restrictions.ne(item.getField(), value));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;
					}
				} catch (Exception e) {
					logger.error("getCriteriaForSmEntityMasterCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("appcode_smentity_service.exception.smentity_master_numeric_id"));
				}

				}
			if (item.getField().equals(FilterReportesApi.FIELD_FECHALEIDO)) {
				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					Calendar calendar = Calendar.getInstance();
					Date initial = new Date();
					Date end = new Date();

					DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH);
					
					switch ((String) item.getCondition()) {
					case FilterCondition.FIRST_BETWEEN:
						Date[] dateArray = convertJsonStringToDateArray((String) item.getValue());
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(dateArray[0]),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime((dateArray[1]))));
						break;
					
					case FilterCondition.FIRST_TODAY:
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, +1);
						calendar.set(Calendar.HOUR_OF_DAY, 23);
					    calendar.set(Calendar.MINUTE, 59);
					    calendar.set(Calendar.SECOND, 59);
					    calendar.set(Calendar.MILLISECOND, 999);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;

					case FilterCondition.FIRST_YESTERDAY:
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;

					case FilterCondition.THIS_WEEK:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.FIRST_LAST_WEEK:
						calendar.add(Calendar.DATE, -7);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;	
						
					case FilterCondition.LAST_TWO_WEEKS:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -15);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.THIS_MONTH:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						int today = calendar.get(Calendar.DATE);
						calendar.add(Calendar.DAY_OF_MONTH,-today);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.LAST_MONTH:
						calendar.add(Calendar.MONTH, -1);
						int maxdays = calendar.getActualMaximum(Calendar.DATE);
						calendar.set(Calendar.DATE, maxdays);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.THIS_YEAR:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.set(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(initial),
								(LocalDateTime) DateTimeUtils.date2LocalDateTime(end)));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;

					}
				} catch (ParseException e) {
					logger.error("getCriteriaForNotificacionCompositeFilter" + e.getMessage());
				}
			}
				
			
		}
		return criteria;
	}
	private String[] convertStringJsonToStringArray(String value) throws SmException {

		if (value == null)
			return new String[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterReportesApi.FILTER);
		if (genericArray.length() > 0) {
			String[] response = new String[((JSONArray) genericArray.get(0)).length()];
			for (int i = 0; i < ((JSONArray) genericArray.get(0)).length(); i++) {
				response[i] = (String) ((JSONArray) genericArray.get(0)).getString(i);
			}
			return response;
		}
		throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
				getMessage("smpa_reportes_service.exception.reportes_parameters_null"));
	}

	
	private Object[] convertJsonStringToObjectArray(String value) throws SmException {

		if (value == null)
			return new Object[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterReportesApi.FILTER);
		if (genericArray.length() > 0) {
			Object[] response = new Object[genericArray.length()];
			for (int i = 0; i < genericArray.length(); i++) {
				response[i] = (genericArray.get(i));
			}
			return response;
		}
		throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
				getMessage("smpa_reportes_service.exception.reportes_parameters_null"));
	}
	
	
	private Date[] convertJsonStringToDateArray(String value) throws SmException {
		if (value == null)
			return new Date[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterReportesApi.FILTER);
		if (genericArray.length() > 0) {
			Date[] response = new Date[genericArray.length()];
			DateFormat df = new SimpleDateFormat("EEE MMM dd kk:mm:ss z yyyy", Locale.ENGLISH);
			for (int i = 0; i < genericArray.length(); i++) {
				try {
					response[i] = (df.parse((String) genericArray.get(i)));
				} catch (Exception e) {
					logger.error("convertJsonStringToDateArray" + e.getMessage());
				}
			}
			return response;
		}
		return new Date[0];
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
