package com.ospinternational.sm.smpa.service.bean.dao.impl.ot;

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
import com.ospinternational.sm.smpa.api.defaults.enums.ot.FilterOtApi;
import com.ospinternational.sm.smpa.service.bean.dao.ot.SmpaotOtDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.util.string.SmStringUtils;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotOrdenTrabajo;
import org.hibernate.criterion.MatchMode;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotPrioridadOt;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotEntidad;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTaller;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTrazabilidadOt;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;
import com.ospinternational.sm.util.date.DateTimeUtils;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioIngreso;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;
import com.ospinternational.sm.util.date.DateTimeUtils;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioSalida;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;
import com.ospinternational.sm.util.date.DateTimeUtils;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotRepuestosOt;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;
import com.ospinternational.sm.util.date.DateTimeUtils;
import org.hibernate.criterion.MatchMode;
import java.time.LocalDate;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotServiciosOt;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;
import com.ospinternational.sm.util.date.DateTimeUtils;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotCategoriaPresupuesto;
import java.time.LocalDate;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoPresupuesto;
import org.hibernate.criterion.MatchMode;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Calendar;
import com.ospinternational.sm.util.date.DateTimeUtils;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Repository("otDao")
public class SmpaotOtDaoImpl extends SmBaseDao implements SmpaotOtDao{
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
		return (List<SmpaotOrdenTrabajo>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForOrdenTrabajoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotOrdenTrabajo.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_OrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_OrdenTrabajo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterOtApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_OrdenTrabajo: ***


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
								Restrictions.ilike("serie", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("claseVehiculo", filter, MatchMode.ANYWHERE)								
							));											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterOtApi.FIELD_ID)) {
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
					logger.error("getCriteriaForOrdenTrabajoCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ot_numeric_id"));
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_PLACA)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_ALIAS)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_MARCA)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_SERIE)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_CLASEVEHICULO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_DATOSEXTRAVEHICULO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_CREACION)) {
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
					logger.error("getCriteriaForOrdenTrabajoCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIOCREACION)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_ENTIDAD)) {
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
			if (item.getField().equals(FilterOtApi.FIELD_PRIORIDAD)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
				String[] tagCodes = convertStringJsonToStringArray((String) item.getValue());
				List<Enum> tagList = new ArrayList<Enum>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpaotPrioridadOt.valueOf(tagCodes[i]));
				}
				
				switch ((String) item.getCondition()) {

				case FilterCondition.FIRST_ONE_OR_MORE:
					criteria.add(Restrictions.in(item.getField(), tagList));
					break;

				case FilterCondition.FIRST_NOT_EQUALS:
					criteria.add(Restrictions.not(Restrictions.in(item.getField(), tagList)));
					break;
					
				case FilterCondition.NONE:
					criteria.add(Restrictions.isNull(item.getField()));
					break;
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_ESTADO)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
				String[] tagCodes = convertStringJsonToStringArray((String) item.getValue());
				List<Enum> tagList = new ArrayList<Enum>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpaotEstadoOt.valueOf(tagCodes[i]));
				}
				
				switch ((String) item.getCondition()) {

				case FilterCondition.FIRST_ONE_OR_MORE:
					criteria.add(Restrictions.in(item.getField(), tagList));
					break;

				case FilterCondition.FIRST_NOT_EQUALS:
					criteria.add(Restrictions.not(Restrictions.in(item.getField(), tagList)));
					break;
					
				case FilterCondition.NONE:
					criteria.add(Restrictions.isNull(item.getField()));
					break;
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_DESCRIPCION)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_TALLER)) {
				if(!setAlias.contains("taller")){
					criteria.createAlias("taller", "taller", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("taller");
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
			if (item.getField().equals(FilterOtApi.FIELD_FORMULARIOINGRESOID)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);
					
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
					logger.error("getCriteriaForOrdenTrabajoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ordentrabajo_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_FORMULARIOSALIDAID)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);
					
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
					logger.error("getCriteriaForOrdenTrabajoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ordentrabajo_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_CIERRE)) {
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
					logger.error("getCriteriaForOrdenTrabajoCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_ALARMA)) {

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
			if (item.getField().equals(FilterOtApi.FIELD_SUBTOTALREPUESTOS)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						

					Double initValue = null;
					Double endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						
						initValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
							
					}
				} catch (Exception e) {
					logger.error("getCriteriaForOrdenTrabajoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ordentrabajo_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_SUBTOTALSERVICIOS)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						

					Double initValue = null;
					Double endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						
						initValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
							
					}
				} catch (Exception e) {
					logger.error("getCriteriaForOrdenTrabajoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ordentrabajo_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_TOTALCOTIZADO)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						

					Double initValue = null;
					Double endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						
						initValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
							
					}
				} catch (Exception e) {
					logger.error("getCriteriaForOrdenTrabajoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ordentrabajo_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_TOTALCERRADO)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						

					Double initValue = null;
					Double endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						
						initValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
							
					}
				} catch (Exception e) {
					logger.error("getCriteriaForOrdenTrabajoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ordentrabajo_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_FACTURAREPUESTOS)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_FACTURASERVICIOS)) {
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
	public List<SmpaotEntidad> findEntriesEntidad(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForEntidadCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmpaotEntidad>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
		
		Criteria criteria = createCriteria(SmpaotEntidad.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
							getMessage("smpa_ot_service.exception.ot_numeric_id"));
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_CODIGO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_NOMBRE)) {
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
	public List<SmpaotTaller> findEntriesTaller(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForTallerCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmpaotTaller>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForTallerCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotTaller.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForTallerCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ot_numeric_id"));
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_CODIGO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_NOMBRE)) {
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
	public List<SmpaotTrazabilidadOt> findEntriesTrazabilidadOt(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForTrazabilidadOtCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmpaotTrazabilidadOt>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForTrazabilidadOtCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotTrazabilidadOt.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForTrazabilidadOtCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ot_numeric_id"));
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_OTID)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);
					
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
					logger.error("getCriteriaForTrazabilidadOtCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.trazabilidadot_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_FECHA)) {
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
					logger.error("getCriteriaForTrazabilidadOtCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_FECHAFIN)) {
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
					logger.error("getCriteriaForTrazabilidadOtCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_DESCRIPCION)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_FECHALIMITE)) {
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
					logger.error("getCriteriaForTrazabilidadOtCompositeFilter" + e.getMessage());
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
	public List<SmpaotFormularioIngreso> findEntriesFormularioIngreso(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForFormularioIngresoCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmpaotFormularioIngreso>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForFormularioIngresoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotFormularioIngreso.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_FormularioIngreso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForFormularioIngresoCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ot_numeric_id"));
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_OTID)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);
					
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
					logger.error("getCriteriaForFormularioIngresoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.formularioingreso_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_FECHA)) {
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
					logger.error("getCriteriaForFormularioIngresoCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_PLACA)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_MARCA)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_SERIE)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_CLASEVEHICULO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_TIPOCOMBUSTIBLE)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_RESPONSABLE)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_CELULARRESPONSABLE)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_EMAILRESPONSABLE)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_KILOMETRAJE)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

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
					logger.error("getCriteriaForFormularioIngresoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.formularioingreso_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_FOTOPLACA)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_FOTOKILOMETRAJE)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_FIRMA)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_TIENEHERRAMIENTAS)) {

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
	public List<SmpaotFormularioSalida> findEntriesFormularioSalida(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForFormularioSalidaCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmpaotFormularioSalida>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForFormularioSalidaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotFormularioSalida.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForFormularioSalidaCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ot_numeric_id"));
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_OTID)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);
					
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
					logger.error("getCriteriaForFormularioSalidaCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.formulariosalida_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_FECHA)) {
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
					logger.error("getCriteriaForFormularioSalidaCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_FORMULARIOINGRESO)) {
				if(!setAlias.contains("formularioIngreso")){
					criteria.createAlias("formularioIngreso", "formularioIngreso", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("formularioIngreso");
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
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_FIRMA)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_RECIBEASATISFACCION)) {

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
	public List<SmpaotRepuestosOt> findEntriesRepuestosOt(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForRepuestosOtCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmpaotRepuestosOt>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForRepuestosOtCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotRepuestosOt.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_RepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForRepuestosOtCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ot_numeric_id"));
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_OTID)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);
					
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
					logger.error("getCriteriaForRepuestosOtCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.repuestosot_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_FECHA)) {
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
					logger.error("getCriteriaForRepuestosOtCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_CODIGOREPUESTO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_NOMBREREPUESTO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_UNIDADES)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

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
					logger.error("getCriteriaForRepuestosOtCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.repuestosot_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_VALORSINIVA)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						

					Double initValue = null;
					Double endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						
						initValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
							
					}
				} catch (Exception e) {
					logger.error("getCriteriaForRepuestosOtCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.repuestosot_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_VALORIVA)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						

					Double initValue = null;
					Double endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						
						initValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
							
					}
				} catch (Exception e) {
					logger.error("getCriteriaForRepuestosOtCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.repuestosot_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_FECHAFINGARANTIA)) {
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
					logger.error("getCriteriaForRepuestosOtCompositeFilter" + e.getMessage());
				}
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_ADICIONAL)) {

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
			if (item.getField().equals(FilterOtApi.FIELD_APROBADO)) {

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
			if (item.getField().equals(FilterOtApi.FIELD_EVIDENCIA)) {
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
	public List<SmpaotServiciosOt> findEntriesServiciosOt(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForServiciosOtCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmpaotServiciosOt>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForServiciosOtCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotServiciosOt.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForServiciosOtCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ot_numeric_id"));
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_OTID)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);
					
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
					logger.error("getCriteriaForServiciosOtCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.serviciosot_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_FECHA)) {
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
					logger.error("getCriteriaForServiciosOtCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_USUARIO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_CODIGOSERVICIO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_NOMBRESERVICIO)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_VALORSINIVA)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						

					Double initValue = null;
					Double endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						
						initValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
							
					}
				} catch (Exception e) {
					logger.error("getCriteriaForServiciosOtCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.serviciosot_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_VALORIVA)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						

					Double initValue = null;
					Double endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						
						initValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
							
					}
				} catch (Exception e) {
					logger.error("getCriteriaForServiciosOtCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.serviciosot_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_ADICIONAL)) {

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
			if (item.getField().equals(FilterOtApi.FIELD_APROBADO)) {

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
			if (item.getField().equals(FilterOtApi.FIELD_EVIDENCIA)) {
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
	public List<SmpaotPresupuesto> findEntriesPresupuesto(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForPresupuestoCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmpaotPresupuesto>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForPresupuestoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpaotPresupuesto.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Presupuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForPresupuestoCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.ot_numeric_id"));
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_CATEGORIA)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
				String[] tagCodes = convertStringJsonToStringArray((String) item.getValue());
				List<Enum> tagList = new ArrayList<Enum>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpaotCategoriaPresupuesto.valueOf(tagCodes[i]));
				}
				
				switch ((String) item.getCondition()) {

				case FilterCondition.FIRST_ONE_OR_MORE:
					criteria.add(Restrictions.in(item.getField(), tagList));
					break;

				case FilterCondition.FIRST_NOT_EQUALS:
					criteria.add(Restrictions.not(Restrictions.in(item.getField(), tagList)));
					break;
					
				case FilterCondition.NONE:
					criteria.add(Restrictions.isNull(item.getField()));
					break;
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_ENTIDAD)) {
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
			if (item.getField().equals(FilterOtApi.FIELD_TALLER)) {
				if(!setAlias.contains("taller")){
					criteria.createAlias("taller", "taller", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("taller");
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
			if (item.getField().equals(FilterOtApi.FIELD_VALORPRESUPUESTO)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						

					Double initValue = null;
					Double endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						
						initValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
							
					}
				} catch (Exception e) {
					logger.error("getCriteriaForPresupuestoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.presupuesto_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_FECHAINICIO)) {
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
					logger.error("getCriteriaForPresupuestoCompositeFilter" + e.getMessage());
				}
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_FECHAFIN)) {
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
					logger.error("getCriteriaForPresupuestoCompositeFilter" + e.getMessage());
				}
			}
			
			if (item.getField().equals(FilterOtApi.FIELD_ESTADO)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
				String[] tagCodes = convertStringJsonToStringArray((String) item.getValue());
				List<Enum> tagList = new ArrayList<Enum>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpaotEstadoPresupuesto.valueOf(tagCodes[i]));
				}
				
				switch ((String) item.getCondition()) {

				case FilterCondition.FIRST_ONE_OR_MORE:
					criteria.add(Restrictions.in(item.getField(), tagList));
					break;

				case FilterCondition.FIRST_NOT_EQUALS:
					criteria.add(Restrictions.not(Restrictions.in(item.getField(), tagList)));
					break;
					
				case FilterCondition.NONE:
					criteria.add(Restrictions.isNull(item.getField()));
					break;
				}
			}
			if (item.getField().equals(FilterOtApi.FIELD_NOTAS)) {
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
			
			if (item.getField().equals(FilterOtApi.FIELD_ULTIMAACTUALIZACION)) {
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
					logger.error("getCriteriaForPresupuestoCompositeFilter" + e.getMessage());
				}
			}
				
			
			if (item.getField().equals(FilterOtApi.FIELD_VALORCERRADO)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						

					Double initValue = null;
					Double endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						
						initValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
							
					}
				} catch (Exception e) {
					logger.error("getCriteriaForPresupuestoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.presupuesto_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_VALORRESERVADO)) {

				try {
					if (item.getCondition() == null)
						continue;
					if(FilterCondition.NONE.equals(item.getCondition())) {
						criteria.add(Restrictions.isNull(item.getField()));
						continue;
					}						

					Double initValue = null;
					Double endValue = null;
					
					JSONObject jsonObject = new JSONObject((String) item.getValue());
					JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);

					if(genericArray.length() != 0)
					{
						Object[] array = convertJsonStringToObjectArray((String) item.getValue());
						
						initValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[0]);
						
						if(array.length > 1)
							endValue = Double.parseDouble((String) convertJsonStringToObjectArray((String) item.getValue())[1]);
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
							
					}
				} catch (Exception e) {
					logger.error("getCriteriaForPresupuestoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_ot_service.exception.presupuesto_numeric_id"));
				}

				}
			if (item.getField().equals(FilterOtApi.FIELD_MENSAJESSISTEMA)) {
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

		JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);
		if (genericArray.length() > 0) {
			String[] response = new String[((JSONArray) genericArray.get(0)).length()];
			for (int i = 0; i < ((JSONArray) genericArray.get(0)).length(); i++) {
				response[i] = (String) ((JSONArray) genericArray.get(0)).getString(i);
			}
			return response;
		}
		throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
				getMessage("smpa_ot_service.exception.ot_parameters_null"));
	}

	
	private Object[] convertJsonStringToObjectArray(String value) throws SmException {

		if (value == null)
			return new Object[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);
		if (genericArray.length() > 0) {
			Object[] response = new Object[genericArray.length()];
			for (int i = 0; i < genericArray.length(); i++) {
				response[i] = (genericArray.get(i));
			}
			return response;
		}
		throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
				getMessage("smpa_ot_service.exception.ot_parameters_null"));
	}
	
	
	private Date[] convertJsonStringToDateArray(String value) throws SmException {
		if (value == null)
			return new Date[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterOtApi.FILTER);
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
