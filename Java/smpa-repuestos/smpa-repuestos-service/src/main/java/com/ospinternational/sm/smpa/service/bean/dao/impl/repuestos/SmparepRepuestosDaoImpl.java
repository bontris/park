package com.ospinternational.sm.smpa.service.bean.dao.impl.repuestos;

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
import com.ospinternational.sm.smpa.api.defaults.enums.repuestos.FilterRepuestosApi;
import com.ospinternational.sm.smpa.service.bean.dao.repuestos.SmparepRepuestosDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.util.string.SmStringUtils;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSistema;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSubsistema;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoRepuesto;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepMarca;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSerie;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoVehiculo;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepClaseVehiculo;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepTipoCombustible;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuesto;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepUnidades;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuestosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepClaseVehiculo;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepTipoCombustible;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServicio;
import org.hibernate.criterion.MatchMode;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServiciosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepClaseVehiculo;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepTipoCombustible;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Repository("repuestosDao")
public class SmparepRepuestosDaoImpl extends SmBaseDao implements SmparepRepuestosDao{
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
		return (List<SmparepSistema>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForSistemaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepSistema.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Sistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForSistemaCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestos_numeric_id"));
				}
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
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
	public List<SmparepSubsistema> findEntriesSubsistema(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForSubsistemaCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmparepSubsistema>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForSubsistemaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepSubsistema.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Subsistema: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForSubsistemaCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestos_numeric_id"));
				}
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_SISTEMA)) {
				if(!setAlias.contains("sistema")){
					criteria.createAlias("sistema", "sistema", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("sistema");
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
		return (List<SmparepTipoRepuesto>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForTipoRepuestoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepTipoRepuesto.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_TipoRepuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForTipoRepuestoCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestos_numeric_id"));
				}
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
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
	public List<SmparepMarca> findEntriesMarca(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForMarcaCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmparepMarca>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForMarcaCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepMarca.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Marca: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForMarcaCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestos_numeric_id"));
				}
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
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
	public List<SmparepSerie> findEntriesSerie(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForSerieCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmparepSerie>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForSerieCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepSerie.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Serie: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForSerieCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestos_numeric_id"));
				}
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_MARCA)) {
				if(!setAlias.contains("marca")){
					criteria.createAlias("marca", "marca", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("marca");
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
		return (List<SmparepTipoVehiculo>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForTipoVehiculoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepTipoVehiculo.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_TipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForTipoVehiculoCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestos_numeric_id"));
				}
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_MARCA)) {
				if(!setAlias.contains("marca")){
					criteria.createAlias("marca", "marca", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("marca");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERIE)) {
				if(!setAlias.contains("serie")){
					criteria.createAlias("serie", "serie", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("serie");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_CLASE)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
				String[] tagCodes = convertStringJsonToStringArray((String) item.getValue());
				List<Enum> tagList = new ArrayList<Enum>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepClaseVehiculo.valueOf(tagCodes[i]));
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOCOMBUSTIBLE)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
				String[] tagCodes = convertStringJsonToStringArray((String) item.getValue());
				List<Enum> tagList = new ArrayList<Enum>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepTipoCombustible.valueOf(tagCodes[i]));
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
		return (List<SmparepRepuesto>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForRepuestoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepRepuesto.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Repuesto: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForRepuestoCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestos_numeric_id"));
				}
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_SISTEMA)) {
				if(!setAlias.contains("sistema")){
					criteria.createAlias("sistema", "sistema", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("sistema");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_SUBSISTEMA)) {
				if(!setAlias.contains("subsistema")){
					criteria.createAlias("subsistema", "subsistema", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("subsistema");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPO)) {
				if(!setAlias.contains("tipo")){
					criteria.createAlias("tipo", "tipo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipo");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_UNIDAD)) {
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
				String[] tagCodes = convertStringJsonToStringArray((String) item.getValue());
				List<Enum> tagList = new ArrayList<Enum>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepUnidades.valueOf(tagCodes[i]));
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_PRECIOUNIDAD)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);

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
					logger.error("getCriteriaForRepuestoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuesto_numeric_id"));
				}

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_PORCENTAJEIVA)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);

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
					logger.error("getCriteriaForRepuestoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuesto_numeric_id"));
				}

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_PERIODOGARANTIA)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);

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
					logger.error("getCriteriaForRepuestoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuesto_numeric_id"));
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
	public List<SmparepRepuestosPorTipoVehiculo> findEntriesRepuestosPorTipoVehiculo(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForRepuestosPorTipoVehiculoCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmparepRepuestosPorTipoVehiculo>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForRepuestosPorTipoVehiculoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepRepuestosPorTipoVehiculo.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_RepuestosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForRepuestosPorTipoVehiculoCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestos_numeric_id"));
				}
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_ID)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
				}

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);
					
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
					logger.error("getCriteriaForRepuestosPorTipoVehiculoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestosportipovehiculo_numeric_id"));
				}

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_CODIGO)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
				}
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_MARCA)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_SERIE)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_CLASE)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
				}
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
				String[] tagCodes = convertStringJsonToStringArray((String) item.getValue());
				List<Enum> tagList = new ArrayList<Enum>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepClaseVehiculo.valueOf(tagCodes[i]));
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_TIPOCOMBUSTIBLE)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
				}
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
				String[] tagCodes = convertStringJsonToStringArray((String) item.getValue());
				List<Enum> tagList = new ArrayList<Enum>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepTipoCombustible.valueOf(tagCodes[i]));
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_ID)) {
				if(!setAlias.contains("repuesto")){
						criteria.createAlias("repuesto", "repuesto", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("repuesto");
				}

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);
					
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
					logger.error("getCriteriaForRepuestosPorTipoVehiculoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestosportipovehiculo_numeric_id"));
				}

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_CODIGO)) {
				if(!setAlias.contains("repuesto")){
						criteria.createAlias("repuesto", "repuesto", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("repuesto");
				}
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_NOMBRE)) {
				if(!setAlias.contains("repuesto")){
						criteria.createAlias("repuesto", "repuesto", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("repuesto");
				}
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_SISTEMA)) {
				if(!setAlias.contains("repuesto")){
						criteria.createAlias("repuesto", "repuesto", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("repuesto");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_SUBSISTEMA)) {
				if(!setAlias.contains("repuesto")){
						criteria.createAlias("repuesto", "repuesto", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("repuesto");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_REPUESTO_TIPO)) {
				if(!setAlias.contains("repuesto")){
						criteria.createAlias("repuesto", "repuesto", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("repuesto");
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
		return (List<SmparepServicio>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForServicioCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepServicio.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Servicio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForServicioCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestos_numeric_id"));
				}
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_CODIGO)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_NOMBRE)) {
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_SISTEMA)) {
				if(!setAlias.contains("sistema")){
					criteria.createAlias("sistema", "sistema", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("sistema");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_SUBSISTEMA)) {
				if(!setAlias.contains("subsistema")){
					criteria.createAlias("subsistema", "subsistema", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("subsistema");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_PRECIO)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);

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
					logger.error("getCriteriaForServicioCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.servicio_numeric_id"));
				}

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_PORCENTAJEIVA)) {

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);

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
					logger.error("getCriteriaForServicioCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.servicio_numeric_id"));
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
	public List<SmparepServiciosPorTipoVehiculo> findEntriesServiciosPorTipoVehiculo(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForServiciosPorTipoVehiculoCompositeFilter(filterList);
		getPaginationSortDirection(criteria, pageable);
		return (List<SmparepServiciosPorTipoVehiculo>) criteria.setFirstResult((int)pageable.getOffset()).setMaxResults(pageable.getPageSize()).list();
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
	@SuppressWarnings("rawtypes")
	private Criteria getCriteriaForServiciosPorTipoVehiculoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmparepServiciosPorTipoVehiculo.class);	
		Set<String> setAlias = new HashSet<String>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_ServiciosPorTipoVehiculo: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) {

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
					logger.error("getCriteriaForServiciosPorTipoVehiculoCompositeFilter:" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.repuestos_numeric_id"));
				}
			}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_ID)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
				}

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);
					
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
					logger.error("getCriteriaForServiciosPorTipoVehiculoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.serviciosportipovehiculo_numeric_id"));
				}

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_CODIGO)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
				}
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_MARCA)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_SERIE)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_CLASE)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
				}
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
				String[] tagCodes = convertStringJsonToStringArray((String) item.getValue());
				List<Enum> tagList = new ArrayList<Enum>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepClaseVehiculo.valueOf(tagCodes[i]));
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_TIPOVEHICULO_TIPOCOMBUSTIBLE)) {
				if(!setAlias.contains("tipoVehiculo")){
						criteria.createAlias("tipoVehiculo", "tipoVehiculo", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("tipoVehiculo");
				}
				if (item.getCondition() == null)
					continue;
				if(FilterCondition.NONE.equals(item.getCondition())) {
					criteria.add(Restrictions.isNull(item.getField()));
					continue;
				}					
				String[] tagCodes = convertStringJsonToStringArray((String) item.getValue());
				List<Enum> tagList = new ArrayList<Enum>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmparepTipoCombustible.valueOf(tagCodes[i]));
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_ID)) {
				if(!setAlias.contains("servicio")){
						criteria.createAlias("servicio", "servicio", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("servicio");
				}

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
					JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);
					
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
					logger.error("getCriteriaForServiciosPorTipoVehiculoCompositeFilter" + e.getMessage());
					throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
							getMessage("smpa_repuestos_service.exception.serviciosportipovehiculo_numeric_id"));
				}

				}
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_CODIGO)) {
				if(!setAlias.contains("servicio")){
						criteria.createAlias("servicio", "servicio", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("servicio");
				}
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_NOMBRE)) {
				if(!setAlias.contains("servicio")){
						criteria.createAlias("servicio", "servicio", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("servicio");
				}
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
			
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_SISTEMA)) {
				if(!setAlias.contains("servicio")){
						criteria.createAlias("servicio", "servicio", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("servicio");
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
			if (item.getField().equals(FilterRepuestosApi.FIELD_SERVICIO_SUBSISTEMA)) {
				if(!setAlias.contains("servicio")){
						criteria.createAlias("servicio", "servicio", JoinType.LEFT_OUTER_JOIN);
					setAlias.add("servicio");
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
		}
		return criteria;
	}
	private String[] convertStringJsonToStringArray(String value) throws SmException {

		if (value == null)
			return new String[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);
		if (genericArray.length() > 0) {
			String[] response = new String[((JSONArray) genericArray.get(0)).length()];
			for (int i = 0; i < ((JSONArray) genericArray.get(0)).length(); i++) {
				response[i] = (String) ((JSONArray) genericArray.get(0)).getString(i);
			}
			return response;
		}
		throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
				getMessage("smpa_repuestos_service.exception.repuestos_parameters_null"));
	}

	
	private Object[] convertJsonStringToObjectArray(String value) throws SmException {

		if (value == null)
			return new Object[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);
		if (genericArray.length() > 0) {
			Object[] response = new Object[genericArray.length()];
			for (int i = 0; i < genericArray.length(); i++) {
				response[i] = (genericArray.get(i));
			}
			return response;
		}
		throw new SmException(SmExceptionCodes.PARAMETER_INVALID,
				getMessage("smpa_repuestos_service.exception.repuestos_parameters_null"));
	}
	
	
	private Date[] convertJsonStringToDateArray(String value) throws SmException {
		if (value == null)
			return new Date[0];

		JSONObject jsonObject = new JSONObject(value);

		JSONArray genericArray = jsonObject.getJSONArray(FilterRepuestosApi.FILTER);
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
