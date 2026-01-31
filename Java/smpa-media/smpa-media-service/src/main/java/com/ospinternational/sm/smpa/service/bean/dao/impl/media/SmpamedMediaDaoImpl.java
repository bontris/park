package com.ospinternational.sm.smpa.service.bean.dao.impl.media;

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
import com.ospinternational.sm.smpa.api.defaults.enums.media.FilterMediaApi;
import com.ospinternational.sm.smpa.service.bean.dao.media.SmpamedMediaDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.util.string.SmStringUtils;
import com.ospinternational.sm.smpa.service.domain.media.SmpamedArchivo;
import org.hibernate.criterion.MatchMode;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;
import com.ospinternational.sm.util.date.DateTimeUtils;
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
		return (List<SmpamedArchivo>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForArchivoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpamedArchivo.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Archivo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForArchivoCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_media_service.exception.media_numeric_id"));
				}
			}
			if (item.getField().equals(FilterMediaApi.FIELD_NOMBRE)) {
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
			
			if (item.getField().equals(FilterMediaApi.FIELD_CODIGO)) {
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
			
			if (item.getField().equals(FilterMediaApi.FIELD_TIPO)) {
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
			
			if (item.getField().equals(FilterMediaApi.FIELD_PUBLICO)) {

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
			if (item.getField().equals(FilterMediaApi.FIELD_DESCRIPCION)) {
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
			
			if (item.getField().equals(FilterMediaApi.FIELD_USUARIO)) {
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
			
			if (item.getField().equals(FilterMediaApi.FIELD_RUTA)) {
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
			
			if (item.getField().equals(FilterMediaApi.FIELD_CREACION)) {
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
					logger.error("getCriteriaForArchivoCompositeFilter" + e.getMessage());
				}
			}
				
			
		}
		return criteria;
	}
	private String[] convertStringJsonToStringArray(String value) throws SmException {

		if (value == null)
			return new String[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterMediaApi.FILTER);
		if (genericArray.length() > 0) {
			String[] response = new String[((JSONArray) genericArray.get(0)).length()];
			for (int i = 0; i < ((JSONArray) genericArray.get(0)).length(); i++) {
				response[i] = (String) ((JSONArray) genericArray.get(0)).getString(i);
			}
			return response;
		}
		throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
				getMessage("smpa_media_service.exception.media_parameters_null"));
	}

	
	private Object[] convertJsonStringToObjectArray(String value) throws SmException {

		if (value == null)
			return new Object[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterMediaApi.FILTER);
		if (genericArray.length() > 0) {
			Object[] response = new Object[genericArray.length()];
			for (int i = 0; i < genericArray.length(); i++) {
				response[i] = (genericArray.get(i));
			}
			return response;
		}
		throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
				getMessage("smpa_media_service.exception.media_parameters_null"));
	}
	
	
	private Date[] convertJsonStringToDateArray(String value) throws SmException {
		if (value == null)
			return new Date[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterMediaApi.FILTER);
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
