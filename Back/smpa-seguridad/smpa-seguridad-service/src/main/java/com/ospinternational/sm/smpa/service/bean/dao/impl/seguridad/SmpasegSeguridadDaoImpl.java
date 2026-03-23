package com.ospinternational.sm.smpa.service.bean.dao.impl.seguridad;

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
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegUsuario;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegRol;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermisoRol;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermiso;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegOrganizacion;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegDominio;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegCategoriaTaller;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegAuditoriaUsuarios;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegCategoriaRol;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegAccion;
import com.ospinternational.sm.smpa.service.bean.dao.seguridad.SmpasegSeguridadDao;
import com.ospinternational.sm.smpa.api.defaults.enums.seguridad.FilterSeguridadApi;
import com.ospinternational.sm.service.common.SmBaseDao;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Repository("seguridadDao")
public class SmpasegSeguridadDaoImpl extends SmBaseDao implements SmpasegSeguridadDao{
	
	//Constantes para alias de criteria
	private static final String ALIAS_DOMINIO = "dominio";
	private static final String ALIAS_ORGANIZACION = "organizacion";
	private static final String ALIAS_PERMISO = "permiso";
	private static final String ALIAS_USUARIO = "usuario";
	private static final String ALIAS_CATEGORIATALLER = "categoriaTaller";
	private static final String ALIAS_ROL = "rol";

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
	public List<SmpasegDominio> findEntriesDominio(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForDominioCompositeFilter(filterList);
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
	public int countDominio(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForDominioCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForDominioCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpasegDominio.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Dominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Dominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterSeguridadApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Dominio: ***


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
			if (item.getField().equals(FilterSeguridadApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_HABILITADO)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_CODIGO)) {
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
	public List<SmpasegRol> findEntriesRol(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForRolCompositeFilter(filterList);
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
	public int countRol(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForRolCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForRolCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpasegRol.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Rol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Rol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterSeguridadApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Rol: ***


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
			if (item.getField().equals(FilterSeguridadApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_CATEGORIA)) {
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpasegCategoriaRol.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_NIVEL)) {

				addCriteriaForFilterInteger(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_DESCRIPCION)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_ULTIMOCAMBIO)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_CREACION)) {
				addCriteriaForFilterDateTime(criteria, item);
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
	public List<SmpasegOrganizacion> findEntriesOrganizacion(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForOrganizacionCompositeFilter(filterList);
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
	public int countOrganizacion(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForOrganizacionCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForOrganizacionCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpasegOrganizacion.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Organizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Organizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterSeguridadApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Organizacion: ***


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
								Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("nit", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("observaciones", filter, MatchMode.ANYWHERE)
							));										
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_CATEGORIA)) {
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpasegCategoriaRol.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_CATEGORIATALLER)) {
				criteriaSetAlias(ALIAS_CATEGORIATALLER, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_LOGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_EMAIL)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_DIRECCION)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_NIT)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_OBSERVACIONES)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_CORREOSNOTIFICACION)) {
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
	public List<SmpasegUsuario> findEntriesUsuario(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForUsuarioCompositeFilter(filterList);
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
	public int countUsuario(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForUsuarioCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForUsuarioCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpasegUsuario.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Usuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Usuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterSeguridadApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Usuario: ***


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
								Restrictions.ilike("email", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("nombre", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("apellidos", filter, MatchMode.ANYWHERE),
								Restrictions.ilike("area", filter, MatchMode.ANYWHERE)	
							));											

					}
				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_EMAIL)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_ROL)) {
				criteriaSetAlias(ALIAS_ROL, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_ORGANIZACION)) {
				criteriaSetAlias(ALIAS_ORGANIZACION, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_HABILITAR)) {

				addCriteriaForFilterBoolean(criteria, item);
				continue;

			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_NOMBRE)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_APELLIDOS)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_CELULAR)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_EXPIRAPASSWORD)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_FECHAACTUALIZACION)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_FECHACREACION)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_AREA)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_DOMINIO)) {
				criteriaSetAlias(ALIAS_DOMINIO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_PUSHKEY)) {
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
	public List<SmpasegPermiso> findEntriesPermiso(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForPermisoCompositeFilter(filterList);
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
	public int countPermiso(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForPermisoCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForPermisoCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpasegPermiso.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_Permiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_Permiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterSeguridadApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_Permiso: ***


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
								Restrictions.ilike("descripcion", filter, MatchMode.ANYWHERE)
							));										
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_DESCRIPCION)) {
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
	public List<SmpasegPermisoRol> findEntriesPermisoRol(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForPermisoRolCompositeFilter(filterList);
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
	public int countPermisoRol(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForPermisoRolCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForPermisoRolCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpasegPermisoRol.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_PermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_PermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterSeguridadApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_PermisoRol: ***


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
			if (item.getField().equals(FilterSeguridadApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_ROL)) {
				criteriaSetAlias(ALIAS_ROL, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_PERMISO)) {
				criteriaSetAlias(ALIAS_PERMISO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
				if(addCriteriaForFilterNone(criteria, item)) continue;
				addCriteriaForFilterEntity(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_FECHACREACION)) {
				addCriteriaForFilterDateTime(criteria, item);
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
	public List<SmpasegAuditoriaUsuarios> findEntriesAuditoriaUsuarios(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
		Criteria criteria = getCriteriaForAuditoriaUsuariosCompositeFilter(filterList);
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
	public int countAuditoriaUsuarios(List<FilterItem> filterList) throws SmException{
		Criteria criteria = getCriteriaForAuditoriaUsuariosCompositeFilter(filterList);
		return ((Long) criteria.setProjection(Projections.count("id")).uniqueResult()).intValue();
	}
	
	/**
	 * Metodo en donde se declaran las busquedas avanzadas del filtro generico.
	 * Aqui se encuentran los criterios de busqueda
	 * @param genericFilter
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "java:S3776"}) //Excluye error SONAR de complejidad
	private Criteria getCriteriaForAuditoriaUsuariosCompositeFilter(List<FilterItem> genericFilter) throws SmException{
		
		Criteria criteria = createCriteria(SmpasegAuditoriaUsuarios.class);	
		Set<String> setAlias = new HashSet<>();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_AuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_AuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterSeguridadApi.FILTER)) {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findFilter_AuditoriaUsuarios: ***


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
								Restrictions.ilike("detalle", filter, MatchMode.ANYWHERE)
							));											
					}

				}
//*** SM-APPBUILDER:USER-CONTENT:END ***
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_ACCION)) {
				if(addCriteriaForFilterNone(criteria, item)) continue;	
								
				String[] tagCodes = jsonStringToStringArray(item.getValue());
				List<Enum> tagList = new ArrayList<>();
				for (int i = 0; i < tagCodes.length; i++) {
					tagList.add(SmpasegAccion.valueOf(tagCodes[i]));
				}
				
				addCriteriaForFilterEnum(criteria, item, tagList);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_FECHA)) {
				addCriteriaForFilterDateTime(criteria, item);
				continue;
			}
				
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_USUARIO)) {
				criteriaSetAlias(ALIAS_USUARIO, setAlias, criteria, JoinType.LEFT_OUTER_JOIN);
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
	public List<SmpasegCategoriaTaller> findEntriesCategoriaTaller(List<FilterItem> filterList, Pageable pageable) throws SmException{
	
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
		
		Criteria criteria = createCriteria(SmpasegCategoriaTaller.class);	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteriaStart_CategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		for (FilterItem item : genericFilter) { ////NOSONAR java:S135

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:getCriteria_CategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			if (item.getField().equals(FilterSeguridadApi.FILTER)) {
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
			if (item.getField().equals(FilterSeguridadApi.FIELD_ID)) {
				addCriteriaForFilterId(criteria, item);
				continue;
			}
			if (item.getField().equals(FilterSeguridadApi.FIELD_CODIGO)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
			if (item.getField().equals(FilterSeguridadApi.FIELD_DESCRIPCION)) {
				addCriteriaForFilterString(criteria, item);
				continue;
			}
			
		}
		return criteria;
	}

	

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoImplEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
