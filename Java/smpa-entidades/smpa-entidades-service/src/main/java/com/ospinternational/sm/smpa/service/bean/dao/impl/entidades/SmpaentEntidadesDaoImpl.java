package com.ospinternational.sm.smpa.service.bean.dao.impl.entidades;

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
import com.ospinternational.sm.smpa.api.defaults.enums.entidades.FilterEntidadesApi;
import com.ospinternational.sm.smpa.service.bean.dao.entidades.SmpaentEntidadesDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.util.string.SmStringUtils;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentEntidad;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentVehiculo;
import org.hibernate.criterion.MatchMode;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;
import com.ospinternational.sm.util.date.DateTimeUtils;
import java.time.LocalDate;
import com.ospinternational.sm.util.date.DateUtils;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Repository("entidadesDao")
public class SmpaentEntidadesDaoImpl extends SmBaseDao implements SmpaentEntidadesDao{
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
		return (List<SmpaentEntidad>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForEntidadCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaentEntidad.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForEntidadCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_entidades_service.exception.entidades_numeric_id"));
				}
			}
			if (item.getField().equals(FilterEntidadesApi.FIELD_CODIGO)) {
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
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_NOMBRE)) {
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
		return (List<SmpaentVehiculo>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForVehiculoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaentVehiculo.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Vehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Vehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterEntidadesApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Vehiculo: ***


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
					logger.error("getCriteriaForVehiculoCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_entidades_service.exception.entidades_numeric_id"));
				}
			}
			if (item.getField().equals(FilterEntidadesApi.FIELD_PLACA)) {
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
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_ENTIDAD)) {
				if(!setAlias.contains("entidad")){
					criteria.createAlias("entidad", "entidad", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("entidad");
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
			if (item.getField().equals(FilterEntidadesApi.FIELD_ALIAS)) {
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
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_MARCA)) {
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
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_SERIE)) {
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
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_MODELO)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						
					
					Integer initValue = null;
					Integer endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterEntidadesApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
					
						initValue = Integer.parseInt((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
					
						if(array.length > 1)
							endValue = Integer.parseInt((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
					logger.error("getCriteriaForVehiculoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_entidades_service.exception.vehiculo_numeric_id"));
				}

				}
			if (item.getField().equals(FilterEntidadesApi.FIELD_CLASEVEHICULO)) {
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
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_TIPOCOMBUSTIBLE)) {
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
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_ACTIVO)) {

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
			if (item.getField().equals(FilterEntidadesApi.FIELD_CREACION)) {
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
					logger.error("getCriteriaForVehiculoCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_INICIOSERVICIO)) {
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
								(LocalDate) DateUtils.date2LocalDate(dateArray[0]),
								(LocalDate) DateUtils.date2LocalDate((dateArray[1]))));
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
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;

					case FilterCondition.FIRST_YESTERDAY:
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;

					case FilterCondition.THIS_WEEK:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;
						
					case FilterCondition.FIRST_LAST_WEEK:
						calendar.add(Calendar.DATE, -7);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;	
						
					case FilterCondition.LAST_TWO_WEEKS:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -15);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;
						
					case FilterCondition.THIS_MONTH:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						int today = calendar.get(Calendar.DATE);
						calendar.add(Calendar.DAY_OF_MONTH,-today);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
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
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;
						
					case FilterCondition.THIS_YEAR:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.set(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;

					}
				} catch (ParseException e) {
					logger.error("getCriteriaForVehiculoCompositeFilter" + e.getMessage());
				}
			}
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_FINSERVICIO)) {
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
								(LocalDate) DateUtils.date2LocalDate(dateArray[0]),
								(LocalDate) DateUtils.date2LocalDate((dateArray[1]))));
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
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;

					case FilterCondition.FIRST_YESTERDAY:
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;

					case FilterCondition.THIS_WEEK:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;
						
					case FilterCondition.FIRST_LAST_WEEK:
						calendar.add(Calendar.DATE, -7);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -7);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;	
						
					case FilterCondition.LAST_TWO_WEEKS:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.add(Calendar.DATE, -15);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;
						
					case FilterCondition.THIS_MONTH:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						int today = calendar.get(Calendar.DATE);
						calendar.add(Calendar.DAY_OF_MONTH,-today);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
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
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;
						
					case FilterCondition.THIS_YEAR:
						calendar.add(Calendar.DATE, +1);
						end = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						calendar.set(Calendar.MONTH, 0);
						calendar.set(Calendar.DATE, 1);
						initial = (dateFormat.parse(dateFormat.format(calendar.getTime())));
						criteria.add(Restrictions.between(item.getField(),
								(LocalDate) DateUtils.date2LocalDate(initial),
								(LocalDate) DateUtils.date2LocalDate(end)));
						break;
						
					case FilterCondition.NONE:
						criteria.add(Restrictions.isNull(item.getField()));
						break;

					}
				} catch (ParseException e) {
					logger.error("getCriteriaForVehiculoCompositeFilter" + e.getMessage());
				}
			}
			
			if (item.getField().equals(FilterEntidadesApi.FIELD_OBSERVACIONES)) {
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
			
		}
		return criteria;
	}
	private String[] convertStringJsonToStringArray(String value) throws SmException {

		if (value == null)
			return new String[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterEntidadesApi.FILTER);
		if (genericArray.length() > 0) {
			String[] response = new String[((JSONArray) genericArray.get(0)).length()];
			for (int i = 0; i < ((JSONArray) genericArray.get(0)).length(); i++) {
				response[i] = (String) ((JSONArray) genericArray.get(0)).getString(i);
			}
			return response;
		}
		throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
				getMessage("smpa_entidades_service.exception.entidades_parameters_null"));
	}

	
	private Object[] convertJsonStringToObjectArray(String value) throws SmException {

		if (value == null)
			return new Object[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterEntidadesApi.FILTER);
		if (genericArray.length() > 0) {
			Object[] response = new Object[genericArray.length()];
			for (int i = 0; i < genericArray.length(); i++) {
				response[i] = (genericArray.get(i));
			}
			return response;
		}
		throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
				getMessage("smpa_entidades_service.exception.entidades_parameters_null"));
	}
	
	
	private Date[] convertJsonStringToDateArray(String value) throws SmException {
		if (value == null)
			return new Date[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterEntidadesApi.FILTER);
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
