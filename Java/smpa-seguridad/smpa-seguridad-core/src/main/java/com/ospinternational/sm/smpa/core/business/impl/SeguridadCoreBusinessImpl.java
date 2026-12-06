package com.ospinternational.sm.smpa.core.business.impl;

import org.springframework.stereotype.Component;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.Async;
import org.springframework.beans.factory.annotation.Autowired;
import liquibase.integration.spring.SpringLiquibase;
import liquibase.exception.LiquibaseException;
import java.util.Map;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.smpa.api.defaults.enums.seguridad.FilterSeguridadApi;
import com.ospinternational.sm.smpa.core.config.UserIdentityContext;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegUsuarioRepository;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegRolRepository;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegPermisoRolRepository;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegPermisoRepository;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegOrganizacionRepository;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegDominioRepository;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegCategoriaTallerRepository;
import com.ospinternational.sm.smpa.service.repository.seguridad.SmpasegAuditoriaUsuariosRepository;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegUsuario;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegRol;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermisoRol;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermiso;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegOrganizacion;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegDominio;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegCategoriaTaller;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegAuditoriaUsuarios;
import com.ospinternational.sm.smpa.service.bean.seguridad.SeguridadService;
import com.ospinternational.sm.smpa.core.config.SeguridadCoreConfig;
import com.ospinternational.sm.smpa.core.business.SeguridadCoreBusiness;
import com.ospinternational.sm.smpa.api.util.seguridad.SeguridadModelApiUtil;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegUsuarioResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegRolListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoRolResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegPermisoListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegOrganizacionResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegOrganizacionListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegDominioListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.SmpasegCategoriaTallerListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.PermisoDtoListResponse;
import com.ospinternational.sm.smpa.api.response.seguridad.DatosTokenResponse;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ValidarTokenParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegDominioCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.SmpasegAuditoriaUsuariosCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ResetPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetUsuarioParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetRolPermisoParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.GetPermisosRolParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.ConfigurarDominioParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.CambiarPasswordParameter;
import com.ospinternational.sm.smpa.api.parameter.seguridad.AutenticacionParameter;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegRolApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoRolApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegPermisoApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegOrganizacionApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegDominioApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegCategoriaTallerApi;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegAuditoriaUsuariosApi;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.PermisoDto;
import com.ospinternational.sm.smpa.api.data.pojo.seguridad.DatosToken;
import com.ospinternational.sm.json.common.JsonUtil;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.core.config.multitenant.async.TenantContext;
import com.ospinternational.sm.core.business.common.SmBaseCoreBusiness;
import com.ospinternational.sm.api.util.ResponseValues;
import com.ospinternational.sm.api.response.StringResponse;
import com.ospinternational.sm.api.response.SmBaseResponse;
import com.ospinternational.sm.api.response.IdResponse;
import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.response.DataListResponse;
import com.ospinternational.sm.api.response.CountResponse;
import com.ospinternational.sm.api.parameter.manager.ManagerParameter;
import com.ospinternational.sm.api.parameter.StringParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.parameter.LongParameter;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.DataParameter;
import com.ospinternational.sm.api.enums.manager.ManagerSetOptions;
import com.ospinternational.sm.api.enums.manager.ManagerGetOptions;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################
import com.ospinternational.sm.util.cipher.Cipher;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.string.SmStringUtils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;

import org.springframework.beans.factory.annotation.Value;
import com.ospinternational.sm.api.client.impl.manager.ManagerClientImpl;

import com.ospinternational.sm.core.config.security.token.JwtService;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegAccion;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegCategoriaRol;

import com.ospinternational.sm.aws.ses.AwsEmailInterface;

import com.ospinternational.sm.smpa.api.client.entidades.EntidadesClient;
import com.ospinternational.sm.smpa.api.client.ot.OtClient;
import com.ospinternational.sm.smpa.api.client.reportes.ReportesClient;
import com.ospinternational.sm.smpa.api.client.repuestos.RepuestosClient;

import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotEntidadCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotTallerCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.ActualizarSuscripcionesParameter;
import com.ospinternational.sm.smpa.api.parameter.reportes.SmpadataTemaCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.repuestos.SmparepCategoriaTallerCreateParameter;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionData;
import com.ospinternational.sm.smpa.api.data.pojo.reportes.SuscripcionesData;

import com.ospinternational.sm.api.client.manager.ManagerClient;
import com.ospinternational.sm.api.data.ApiHeader;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Component("seguridadCoreBusiness")
@EnableAsync
public class SeguridadCoreBusinessImpl extends SmBaseCoreBusiness implements SeguridadCoreBusiness {
	
	@Autowired
	private SeguridadService seguridadService;	
	
	@Autowired
	private SeguridadCoreConfig seguridadCoreConfig;	
	
	@Autowired
	private SpringLiquibase liquibase;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	@Autowired
	private JwtService jwtService;	
	
	@Autowired
	private RepuestosClient repuestosClient;	
	
	@Autowired
	private EntidadesClient entidadesClient;	
	
	@Autowired
	private OtClient otClient;	
	
	@Autowired
	private ReportesClient reportesClient;	
	
	
	//Propiedades para el managerClient para manejo MUltitenant
	@Value("${ot_core.ip}")
	private String OT_CORE_IP;	
	@Value("${ot_core.port}")
	private Integer OT_CORE_PORT;		
	@Value("${ot_core.user}")
	private String OT_CORE_USER;	
	@Value("${ot_core.pwd}")
	private String OT_CORE_PWD;	
	@Value("${ot_core.service_id}")
	private String OT_CORE_SERVICE_ID;	
	@Value("${ot_core.ssl_enable}")
	private Boolean OT_CORE_SSL_ENABLE;
	
	@Value("${entidades_core.ip}")
	private String ENTIDADES_CORE_IP;	
	@Value("${entidades_core.port}")
	private Integer ENTIDADES_CORE_PORT;		
	@Value("${entidades_core.user}")
	private String ENTIDADES_CORE_USER;	
	@Value("${entidades_core.pwd}")
	private String ENTIDADES_CORE_PWD;	
	@Value("${entidades_core.service_id}")
	private String ENTIDADES_CORE_SERVICE_ID;	
	@Value("${entidades_core.ssl_enable}")
	private Boolean ENTIDADES_CORE_SSL_ENABLE;
	
	@Value("${repuestos_core.ip}")
	private String REPUESTOS_CORE_IP;	
	@Value("${repuestos_core.port}")
	private Integer REPUESTOS_CORE_PORT;		
	@Value("${repuestos_core.user}")
	private String REPUESTOS_CORE_USER;	
	@Value("${repuestos_core.pwd}")
	private String REPUESTOS_CORE_PWD;	
	@Value("${repuestos_core.service_id}")
	private String REPUESTOS_CORE_SERVICE_ID;	
	@Value("${repuestos_core.ssl_enable}")
	private Boolean REPUESTOS_CORE_SSL_ENABLE;
	
	@Value("${reportes_core.ip}")
	private String REPORTES_CORE_IP;	
	@Value("${reportes_core.port}")
	private Integer REPORTES_CORE_PORT;		
	@Value("${reportes_core.user}")
	private String REPORTES_CORE_USER;	
	@Value("${reportes_core.pwd}")
	private String REPORTES_CORE_PWD;	
	@Value("${reportes_core.service_id}")
	private String REPORTES_CORE_SERVICE_ID;	
	@Value("${reportes_core.ssl_enable}")
	private Boolean REPORTES_CORE_SSL_ENABLE;
	
	@Value("${media_core.ip}")
	private String MEDIA_CORE_IP;	
	@Value("${media_core.port}")
	private Integer MEDIA_CORE_PORT;		
	@Value("${media_core.user}")
	private String MEDIA_CORE_USER;	
	@Value("${media_core.pwd}")
	private String MEDIA_CORE_PWD;	
	@Value("${media_core.service_id}")
	private String MEDIA_CORE_SERVICE_ID;	
	@Value("${media_core.ssl_enable}")
	private Boolean MEDIA_CORE_SSL_ENABLE;
	
	@Value("${parametros_core.ip}")
	private String PARAMETROS_CORE_IP;	
	@Value("${parametros_core.port}")
	private Integer PARAMETROS_CORE_PORT;		
	@Value("${parametros_core.user}")
	private String PARAMETROS_CORE_USER;	
	@Value("${parametros_core.pwd}")
	private String PARAMETROS_CORE_PWD;	
	@Value("${parametros_core.service_id}")
	private String PARAMETROS_CORE_SERVICE_ID;	
	@Value("${parametros_core.ssl_enable}")
	private Boolean PARAMETROS_CORE_SSL_ENABLE;	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***
	
	/* **********************************************************************
	 * Metodos Dominio
	 * ******************************************************************* */

	@Autowired
	private SmpasegDominioRepository dominioRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpasegDominioApi> findDominio(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findDominio: %s", parameter));
		
		SmpasegDominio dominio = seguridadService.getDominioById(parameter.getData());		
		SmpasegDominioApi value = SeguridadModelApiUtil.bindSmpasegDominioDb2Api(dominio);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countDominio(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countDominio: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = seguridadService.countDominio(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpasegDominioApi> findEntriesDominio(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesDominio: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpasegDominio> list = seguridadService.findEntriesDominio(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpasegDominioApi> listApi = new ArrayList<>();
		for (SmpasegDominio itemDb : list) {
			SmpasegDominioApi itemApi = SeguridadModelApiUtil.bindSmpasegDominioDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(seguridadService.canDeleteDominio(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveDominio(DataParameter<SmpasegDominioApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveDominio: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Dominio: ***


		SmpasegDominio dominio = SeguridadModelApiUtil.bindSmpasegDominioApi2Db(parameter.getData());
		seguridadService.saveDominio(dominio);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(dominio.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteDominio(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteDominio: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		seguridadService.deleteDominio(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteDominio: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		

	@Override
	public IdResponse createDominio(SmpasegDominioCreateParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("createDominio: %s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_Dominio: ***

		Long id = seguridadService.createDominio(
			parameter.getNombre()
			, parameter.getCodigo()
		);
		return new IdResponse(id, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}


	@Override
	public SmpasegDominioListResponse findAllDominio(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllDominio: %s", parameter));
		
		List<SmpasegDominioApi> listApi = new ArrayList<>();

		List<SmpasegDominio> list = dominioRepository.findAllByOrderByNombreAsc();
		
		for(SmpasegDominio dominio: list){
			listApi.add(SeguridadModelApiUtil.bindSmpasegDominioDb2Api(dominio));
		}	
		

		return new SmpasegDominioListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos Rol
	 * ******************************************************************* */

	@Autowired
	private SmpasegRolRepository rolRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpasegRolApi> findRol(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findRol: %s", parameter));
		
		SmpasegRol rol = seguridadService.getRolById(parameter.getData());		
		SmpasegRolApi value = SeguridadModelApiUtil.bindSmpasegRolDb2Api(rol);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countRol(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countRol: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = seguridadService.countRol(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpasegRolApi> findEntriesRol(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesRol: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpasegRol> list = seguridadService.findEntriesRol(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpasegRolApi> listApi = new ArrayList<>();
		for (SmpasegRol itemDb : list) {
			SmpasegRolApi itemApi = SeguridadModelApiUtil.bindSmpasegRolDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(seguridadService.canDeleteRol(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveRol(DataParameter<SmpasegRolApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveRol: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Rol: ***
		SmpasegRol rol = SeguridadModelApiUtil.bindSmpasegRolApi2Db(parameter.getData());
		
		boolean isNew = (rol.getId()==null);
		
		SmpasegUsuario usuarioEdita = usuarioRepository.findOne(parameter.getHeader().getUserId());
		
		//*********************************************
		// Validaciones con respecto al usuario que crea/edita el usuario
		if(usuarioEdita.getRol().getNivel() > rol.getNivel()) {
			throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "No se puede editar/crear roles con mayor nivel que el actual");
		}			
		seguridadService.saveRol(rol);			
		
		//Si es nuevo, copia los permisos segun los roles principales
		if(isNew) {
			SmpasegRol rolBase = rolRepository.findByCodigo(rol.getCategoria().name());
			
			if(rolBase != null) {
				logger.info("Crea permisos basado en ROL:"+rolBase);
				List<SmpasegPermisoRol> permisosBase = permisoRolRepository.findByRolId(rolBase.getId());
				for (SmpasegPermisoRol smpasegPermisoRol : permisosBase) {
					seguridadService.createPermisoRol(rol.getCodigo(), smpasegPermisoRol.getPermiso().getCodigo());
				}
			}			
		}
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(rol.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteRol(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteRol: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		seguridadService.deleteRol(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmpasegRolListResponse findAllRol(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllRol: %s", parameter));
		
		List<SmpasegRolApi> listApi = new ArrayList<>();

		List<SmpasegRol> list = rolRepository.findAllByOrderByNombreAsc();
		
		for(SmpasegRol rol: list){
			listApi.add(SeguridadModelApiUtil.bindSmpasegRolDb2Api(rol));
		}	
		

		return new SmpasegRolListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos Organizacion
	 * ******************************************************************* */

	@Autowired
	private SmpasegOrganizacionRepository organizacionRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpasegOrganizacionApi> findOrganizacion(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findOrganizacion: %s", parameter));
		
		SmpasegOrganizacion organizacion = seguridadService.getOrganizacionById(parameter.getData());		
		SmpasegOrganizacionApi value = SeguridadModelApiUtil.bindSmpasegOrganizacionDb2Api(organizacion);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countOrganizacion(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countOrganizacion: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = seguridadService.countOrganizacion(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpasegOrganizacionApi> findEntriesOrganizacion(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesOrganizacion: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpasegOrganizacion> list = seguridadService.findEntriesOrganizacion(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpasegOrganizacionApi> listApi = new ArrayList<>();
		for (SmpasegOrganizacion itemDb : list) {
			SmpasegOrganizacionApi itemApi = SeguridadModelApiUtil.bindSmpasegOrganizacionDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(seguridadService.canDeleteOrganizacion(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveOrganizacion(DataParameter<SmpasegOrganizacionApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveOrganizacion: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Organizacion: ***

		boolean isNew = false;
		
		
		SmpasegOrganizacion organizacion = SeguridadModelApiUtil.bindSmpasegOrganizacionApi2Db(parameter.getData());
		if(organizacion.getId() == null) isNew = true;
		seguridadService.saveOrganizacion(organizacion);
		
		if(isNew) {
			
			if(organizacion.getCategoria().equals(SmpasegCategoriaRol.ENTIDAD)) {
				SmpaentEntidadCreateParameter entidadParameter=new SmpaentEntidadCreateParameter();
				entidadParameter.setHeader(parameter.getHeader());
				entidadParameter.setCodigo(organizacion.getCodigo());
				entidadParameter.setNombre(organizacion.getNombre());
				entidadesClient.createEntidad(entidadParameter);
				
				SmpaotEntidadCreateParameter entidadOtParameter=new SmpaotEntidadCreateParameter();
				entidadOtParameter.setHeader(parameter.getHeader());
				entidadOtParameter.setCodigo(organizacion.getCodigo());
				entidadOtParameter.setNombre(organizacion.getNombre());		
				otClient.createEntidad(entidadOtParameter);	
				
				//Crea canal/tema notificacion
				SmpadataTemaCreateParameter temaParameter = new SmpadataTemaCreateParameter();
				temaParameter.setHeader( parameter.getHeader() );				
				temaParameter.setCodigo( "ENTIDAD-"+organizacion.getCodigo() );
				temaParameter.setNombre("Organismo "+organizacion.getNombre());
				temaParameter.setHabilitado( true );
				temaParameter.setHabilitadoPerfilAdministrador(true); 
				temaParameter.setHabilitadoPerfilEntidad(true);
				temaParameter.setHabilitadoPerfilSupervisor(true);
				temaParameter.setHabilitadoPerfilTaller(false);				
				reportesClient.createTema(temaParameter);		
			}else
			if(organizacion.getCategoria().equals(SmpasegCategoriaRol.TALLER)) {
				
				SmpaotTallerCreateParameter tallerParameter=new SmpaotTallerCreateParameter();
				tallerParameter.setHeader(parameter.getHeader());
				tallerParameter.setCodigo(organizacion.getCodigo());
				tallerParameter.setNombre(organizacion.getNombre());		
				otClient.createTaller(tallerParameter);	
				
				//Crea canal/tema notificacion
				SmpadataTemaCreateParameter temaParameter = new SmpadataTemaCreateParameter();
				temaParameter.setHeader( parameter.getHeader() );				
				temaParameter.setCodigo( "TALLER-"+organizacion.getCodigo() );
				temaParameter.setNombre("Taller "+organizacion.getNombre());
				temaParameter.setHabilitado( true );
				temaParameter.setHabilitadoPerfilAdministrador(true); 
				temaParameter.setHabilitadoPerfilEntidad(false);
				temaParameter.setHabilitadoPerfilSupervisor(false);
				temaParameter.setHabilitadoPerfilTaller(true);				
				reportesClient.createTema(temaParameter);				
			}				
			
			
		}
		

		
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(organizacion.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteOrganizacion(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteOrganizacion: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		seguridadService.deleteOrganizacion(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteOrganizacion: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmpasegOrganizacionListResponse findAllOrganizacion(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllOrganizacion: %s", parameter));
		
		List<SmpasegOrganizacionApi> listApi = new ArrayList<>();

		List<SmpasegOrganizacion> list = organizacionRepository.findAllByOrderByNombreAsc();
		
		for(SmpasegOrganizacion organizacion: list){
			listApi.add(SeguridadModelApiUtil.bindSmpasegOrganizacionDb2Api(organizacion));
		}	
		

		return new SmpasegOrganizacionListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos Usuario
	 * ******************************************************************* */

	@Autowired
	private SmpasegUsuarioRepository usuarioRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpasegUsuarioApi> findUsuario(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findUsuario: %s", parameter));
		
		SmpasegUsuario usuario = seguridadService.getUsuarioById(parameter.getData());		
		SmpasegUsuarioApi value = SeguridadModelApiUtil.bindSmpasegUsuarioDb2Api(usuario);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findUsuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	/**
	 * R-04: fuerza el aislamiento por organizacion en los listados de usuarios.
	 * Deriva la organizacion del USUARIO AUTENTICADO (del token, via UserIdentityContext)
	 * y, para roles de alcance local (organizacion categoria ENTIDAD/TALLER), reemplaza
	 * cualquier filtro de organizacion enviado por el cliente por el de su propia
	 * organizacion. Los roles amplios (ADMIN_DOMINIO/ADMINISTRADOR/SUPERVISOR) no se tocan.
	 * Si no hay identidad (llamada interna core-&gt;core) no se fuerza nada.
	 */
	private static final Set<String> SCOPED_CATEGORIAS =
			new HashSet<>(Arrays.asList("ENTIDAD", "TALLER"));

	private void enforceOrganizacionScope(ListPageParameter parameter) {
		String username = UserIdentityContext.getUsername();
		if (username == null || username.isEmpty()) {
			return;
		}
		SmpasegUsuario caller = usuarioRepository.findByEmail(username);
		if (caller == null || caller.getOrganizacion() == null
				|| caller.getOrganizacion().getCategoria() == null
				|| caller.getOrganizacion().getId() == null) {
			return;
		}
		if (!SCOPED_CATEGORIAS.contains(caller.getOrganizacion().getCategoria().name())) {
			return;
		}
		Long orgId = caller.getOrganizacion().getId();
		List<FilterItem> filterList = new ArrayList<>();
		if (parameter.getFilterList() != null) {
			for (FilterItem fi : parameter.getFilterList()) {
				if (!FilterSeguridadApi.FIELD_ORGANIZACION.equals(fi.getField())) {
					filterList.add(fi);
				}
			}
		}
		filterList.add(FindEntriesUtil.getFilterItemEntityId(
				FilterSeguridadApi.FIELD_ORGANIZACION, orgId, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
		parameter.setFilterList(filterList);
		if (logger.isInfoEnabled()) {
			logger.info("R-04 scope usuarios: org={} rolCat={} user={}", orgId,
					caller.getOrganizacion().getCategoria().name(), username);
		}
	}

	@Override
	public CountResponse countUsuario(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countUsuario: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countUsuario: ***
		enforceOrganizacionScope(parameter);
//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = seguridadService.countUsuario(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpasegUsuarioApi> findEntriesUsuario(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesUsuario: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesUsuario: ***
		enforceOrganizacionScope(parameter);
//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpasegUsuario> list = seguridadService.findEntriesUsuario(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpasegUsuarioApi> listApi = new ArrayList<>();
		for (SmpasegUsuario itemDb : list) {
			SmpasegUsuarioApi itemApi = SeguridadModelApiUtil.bindSmpasegUsuarioDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(seguridadService.canDeleteUsuario(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesUsuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveUsuario(DataParameter<SmpasegUsuarioApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveUsuario: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Usuario: ***
		
		SmpasegUsuario usuario = SeguridadModelApiUtil.bindSmpasegUsuarioApi2Db(parameter.getData());

		//Verifica si es un usuario nuevo
		boolean newUser = (usuario.getId() == null);
		//Consulta al usuario que edita
		SmpasegUsuario usuarioEdita = usuarioRepository.findOne(parameter.getHeader().getUserId());
		//*********************************************
		// Validaciones con respecto al usuario que crea/edita el usuario
		if(usuarioEdita.getRol().getNivel() > usuario.getRol().getNivel()) {
			throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "No se puede editar/crear usuarios con mayor nivel que el actual");
		}
		
		if(newUser) {
			String pwdEncripted = Cipher.encryptSHA256(parameter.getData().getPassword());
			usuario.setPassword(pwdEncripted);
			
			//Asinga dominio (tenant) del usuario creador. si no viene definido
			if(usuario.getDominioId() == null) {
				usuario.setDominioId(usuarioEdita.getDominioId());
			}
		} else {
			// R-03 (seguridad): el API ya no devuelve el hash de contraseña, así que al editar
			// un usuario existente no debe depender del valor enviado por el cliente. Se conserva
			// SIEMPRE la contraseña actual almacenada en BD. El cambio de clave va por change-password.
			SmpasegUsuario usuarioActual = usuarioRepository.findOne(usuario.getId());
			if(usuarioActual != null) {
				usuario.setPassword(usuarioActual.getPassword());
			}
		}
		
		seguridadService.saveUsuario(usuario);		
		
		//Auditoria
		if(newUser) {			
			seguridadService.createAuditoriaUsuarios(SmpasegAccion.NUEVO, usuarioEdita.getEmail(), "Crea usuario "+usuario.getEmail());			
		}else {
			seguridadService.createAuditoriaUsuarios(SmpasegAccion.CAMBIO, usuarioEdita.getEmail(), "Cambio en usuario "+usuario.getEmail());
		}
		
		//****************************************************
		//Notificaciones si es usuario nuevo
		//****************************************************
		if(newUser) {
			SuscripcionesData suscripcionesData = reportesClient.consultaSuscripcionesNotificaciones(new StringParameter(usuario.getRol().getCategoria().name(), parameter.getHeader()));
			
			if(suscripcionesData!=null) {
				for(int i=0; i <  suscripcionesData.getListaSuscripciones().size(); i++) {
					suscripcionesData.getListaSuscripciones().get(i).setActiva(true);
				}
				
				ActualizarSuscripcionesParameter actualizarSuscripcionesParameter = new ActualizarSuscripcionesParameter();
				actualizarSuscripcionesParameter.setHeader(parameter.getHeader());
				actualizarSuscripcionesParameter.setListaSuscripciones(suscripcionesData.getListaSuscripciones());
				reportesClient.actualizarSuscripciones(actualizarSuscripcionesParameter);
				
				logger.debug("actualiza suscripciones:"+suscripcionesData.getListaSuscripciones());
			}
		}
		
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(usuario.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteUsuario(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteUsuario: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteUsuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		seguridadService.deleteUsuario(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteUsuario: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos Permiso
	 * ******************************************************************* */

	@Autowired
	private SmpasegPermisoRepository permisoRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpasegPermisoApi> findPermiso(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findPermiso: %s", parameter));
		
		SmpasegPermiso permiso = seguridadService.getPermisoById(parameter.getData());		
		SmpasegPermisoApi value = SeguridadModelApiUtil.bindSmpasegPermisoDb2Api(permiso);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findPermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countPermiso(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countPermiso: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countPermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = seguridadService.countPermiso(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpasegPermisoApi> findEntriesPermiso(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesPermiso: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesPermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpasegPermiso> list = seguridadService.findEntriesPermiso(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpasegPermisoApi> listApi = new ArrayList<>();
		for (SmpasegPermiso itemDb : list) {
			SmpasegPermisoApi itemApi = SeguridadModelApiUtil.bindSmpasegPermisoDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(seguridadService.canDeletePermiso(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesPermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse savePermiso(DataParameter<SmpasegPermisoApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("savePermiso: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_Permiso: ***


		SmpasegPermiso permiso = SeguridadModelApiUtil.bindSmpasegPermisoApi2Db(parameter.getData());
		seguridadService.savePermiso(permiso);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(permiso.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deletePermiso(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deletePermiso: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deletePermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		seguridadService.deletePermiso(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeletePermiso: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmpasegPermisoListResponse findAllPermiso(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllPermiso: %s", parameter));
		
		List<SmpasegPermisoApi> listApi = new ArrayList<>();

		List<SmpasegPermiso> list = permisoRepository.findAllByOrderByDescripcionAsc();
		
		for(SmpasegPermiso permiso: list){
			listApi.add(SeguridadModelApiUtil.bindSmpasegPermisoDb2Api(permiso));
		}	
		

		return new SmpasegPermisoListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	/* **********************************************************************
	 * Metodos PermisoRol
	 * ******************************************************************* */

	@Autowired
	private SmpasegPermisoRolRepository permisoRolRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpasegPermisoRolApi> findPermisoRol(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findPermisoRol: %s", parameter));
		
		SmpasegPermisoRol permisoRol = seguridadService.getPermisoRolById(parameter.getData());		
		SmpasegPermisoRolApi value = SeguridadModelApiUtil.bindSmpasegPermisoRolDb2Api(permisoRol);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findPermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countPermisoRol(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countPermisoRol: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countPermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = seguridadService.countPermisoRol(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpasegPermisoRolApi> findEntriesPermisoRol(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesPermisoRol: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesPermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpasegPermisoRol> list = seguridadService.findEntriesPermisoRol(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpasegPermisoRolApi> listApi = new ArrayList<>();
		for (SmpasegPermisoRol itemDb : list) {
			SmpasegPermisoRolApi itemApi = SeguridadModelApiUtil.bindSmpasegPermisoRolDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(seguridadService.canDeletePermisoRol(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesPermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse savePermisoRol(DataParameter<SmpasegPermisoRolApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("savePermisoRol: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_PermisoRol: ***


		SmpasegPermisoRol permisoRol = SeguridadModelApiUtil.bindSmpasegPermisoRolApi2Db(parameter.getData());
		seguridadService.savePermisoRol(permisoRol);	
		
		SmpasegUsuario usuario = usuarioRepository.findOne(parameter.getHeader().getUserId());
		seguridadService.createAuditoriaUsuarios(SmpasegAccion.CAMBIO, usuario.getEmail(), "Cambio en Rol "+permisoRol.getRol().getCodigo()+"-"+permisoRol.getPermiso().getCodigo());
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(permisoRol.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deletePermisoRol(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deletePermisoRol: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deletePermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		seguridadService.deletePermisoRol(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeletePermisoRol: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		
	
	/* **********************************************************************
	 * Metodos AuditoriaUsuarios
	 * ******************************************************************* */

	@Autowired
	private SmpasegAuditoriaUsuariosRepository auditoriaUsuariosRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpasegAuditoriaUsuariosApi> findAuditoriaUsuarios(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findAuditoriaUsuarios: %s", parameter));
		
		SmpasegAuditoriaUsuarios auditoriaUsuarios = seguridadService.getAuditoriaUsuariosById(parameter.getData());		
		SmpasegAuditoriaUsuariosApi value = SeguridadModelApiUtil.bindSmpasegAuditoriaUsuariosDb2Api(auditoriaUsuarios);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findAuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countAuditoriaUsuarios(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countAuditoriaUsuarios: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countAuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = seguridadService.countAuditoriaUsuarios(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpasegAuditoriaUsuariosApi> findEntriesAuditoriaUsuarios(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesAuditoriaUsuarios: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesAuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpasegAuditoriaUsuarios> list = seguridadService.findEntriesAuditoriaUsuarios(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpasegAuditoriaUsuariosApi> listApi = new ArrayList<>();
		for (SmpasegAuditoriaUsuarios itemDb : list) {
			SmpasegAuditoriaUsuariosApi itemApi = SeguridadModelApiUtil.bindSmpasegAuditoriaUsuariosDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(seguridadService.canDeleteAuditoriaUsuarios(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesAuditoriaUsuarios: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveAuditoriaUsuarios(DataParameter<SmpasegAuditoriaUsuariosApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveAuditoriaUsuarios: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_AuditoriaUsuarios: ***


		SmpasegAuditoriaUsuarios auditoriaUsuarios = SeguridadModelApiUtil.bindSmpasegAuditoriaUsuariosApi2Db(parameter.getData());
		seguridadService.saveAuditoriaUsuarios(auditoriaUsuarios);			
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(auditoriaUsuarios.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	@Override
	public IdResponse createAuditoriaUsuarios(SmpasegAuditoriaUsuariosCreateParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("createAuditoriaUsuarios: %s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:create_AuditoriaUsuarios: ***
		
		//Si no viene usuario lo busca en el header
		if(SmStringUtils.isEmpty(parameter.getUsuario())) {
			SmpasegUsuario usuario = usuarioRepository.findOne(parameter.getHeader().getUserId());
			if(usuario != null) parameter.setUsuario(usuario.getEmail());
		}

		Long id = seguridadService.createAuditoriaUsuarios(
			SmpasegAccion.valueOf(parameter.getAccion().name())
			, parameter.getUsuario()
			, parameter.getDetalle()
		);
		return new IdResponse(id, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***
	}
	
	/* **********************************************************************
	 * Metodos CategoriaTaller
	 * ******************************************************************* */

	@Autowired
	private SmpasegCategoriaTallerRepository categoriaTallerRepository;		
	
    @SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataResponse<SmpasegCategoriaTallerApi> findCategoriaTaller(LongParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findCategoriaTaller: %s", parameter));
		
		SmpasegCategoriaTaller categoriaTaller = seguridadService.getCategoriaTallerById(parameter.getData());		
		SmpasegCategoriaTallerApi value = SeguridadModelApiUtil.bindSmpasegCategoriaTallerDb2Api(categoriaTaller);		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
	
	@Override
	public CountResponse countCategoriaTaller(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("countCategoriaTaller: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:countCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		Integer count = seguridadService.countCategoriaTaller(parameter.getFilterList());
		return new CountResponse(count, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	

   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public DataListResponse<SmpasegCategoriaTallerApi> findEntriesCategoriaTaller(ListPageParameter parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("findEntriesCategoriaTaller: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:startFindEntriesCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		List<SmpasegCategoriaTaller> list = seguridadService.findEntriesCategoriaTaller(parameter.getFilterList(), parameter.getPagination());
		
		//Agrega canDelete a POJO
		List<SmpasegCategoriaTallerApi> listApi = new ArrayList<>();
		for (SmpasegCategoriaTaller itemDb : list) {
			SmpasegCategoriaTallerApi itemApi = SeguridadModelApiUtil.bindSmpasegCategoriaTallerDb2Api(itemDb);
			if(Boolean.FALSE.equals(parameter.getFastQuery()) && parameter.getPagination().getPageSize() <= 100) {
				itemApi.setCanDelete(seguridadService.canDeleteCategoriaTaller(itemApi.getId()));
			}			
			listApi.add(itemApi);
		}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:findEntriesCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new DataListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	
	
	@Override
	public IdResponse saveCategoriaTaller(DataParameter<SmpasegCategoriaTallerApi> parameter) throws SmException  {
		if(logger.isDebugEnabled())logger.debug(String.format("saveCategoriaTaller: %s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:save_CategoriaTaller: ***
		
		
		boolean isNew = false;
		SmpasegCategoriaTaller categoriaTaller = SeguridadModelApiUtil.bindSmpasegCategoriaTallerApi2Db(parameter.getData());
		if(categoriaTaller.getId() == null) isNew = true;
		seguridadService.saveCategoriaTaller(categoriaTaller);	
		
		if(isNew) {
			SmparepCategoriaTallerCreateParameter createCategoriaTallerParameter=new SmparepCategoriaTallerCreateParameter();
			createCategoriaTallerParameter.setHeader(parameter.getHeader());
			createCategoriaTallerParameter.setCodigo(categoriaTaller.getCodigo());
			createCategoriaTallerParameter.setDescripcion(categoriaTaller.getDescripcion());
			Long id = repuestosClient.createCategoriaTaller(createCategoriaTallerParameter);
			logger.debug(String.format("createCategoriaTaller %s", id));
		}
//*** SM-APPBUILDER:USER-CONTENT:END ***

		return new IdResponse(categoriaTaller.getId(), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
		

	
	@Override
	public SmBaseResponse deleteCategoriaTaller(LongParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("deleteCategoriaTaller: %s", parameter));
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:deleteCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		seguridadService.deleteCategoriaTaller(parameter.getData());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:postDeleteCategoriaTaller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}	
		


	@Override
	public SmpasegCategoriaTallerListResponse findAllCategoriaTaller(SmBaseParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("findAllCategoriaTaller: %s", parameter));
		
		List<SmpasegCategoriaTallerApi> listApi = new ArrayList<>();

		List<SmpasegCategoriaTaller> list = categoriaTallerRepository.findAllByOrderByCodigoAsc();
		
		for(SmpasegCategoriaTaller categoriaTaller: list){
			listApi.add(SeguridadModelApiUtil.bindSmpasegCategoriaTallerDb2Api(categoriaTaller));
		}	
		

		return new SmpasegCategoriaTallerListResponse(listApi, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
	}
	// R-11 (seguridad): bloqueo temporal por intentos fallidos (anti fuerza bruta).
	// Se cuenta por el username ENVIADO (exista o no) para no reintroducir enumeracion (R-10).
	// En memoria, sin cambios de BD. long[]{intentos, ventanaInicioMs, bloqueadoHastaMs}.
	private static final int R11_MAX_INTENTOS = 5;
	private static final long R11_VENTANA_MS = 15L * 60L * 1000L;
	private static final long R11_BLOQUEO_MS = 15L * 60L * 1000L;
	private static final java.util.concurrent.ConcurrentHashMap<String, long[]> r11Intentos = new java.util.concurrent.ConcurrentHashMap<String, long[]>();

	private void r11VerificarBloqueo(String key) throws SmException {
		long now = System.currentTimeMillis();
		long[] st = r11Intentos.get(key);
		if (st != null && st[2] > now) {
			throw new SmException(SmExceptionCodes.AUTHENTICATION_ERROR, "Demasiados intentos fallidos. Intente de nuevo en unos minutos.");
		}
	}

	private void r11RegistrarFallo(final String key) {
		final long now = System.currentTimeMillis();
		r11Intentos.compute(key, (k, st) -> {
			if (st == null || now - st[1] > R11_VENTANA_MS) {
				return new long[]{1L, now, 0L};
			}
			st[0] += 1L;
			if (st[0] >= R11_MAX_INTENTOS) {
				st[2] = now + R11_BLOQUEO_MS;
			}
			return st;
		});
		if (r11Intentos.size() > 10000) {
			r11Intentos.entrySet().removeIf(e -> e.getValue()[2] < now && now - e.getValue()[1] > R11_VENTANA_MS);
		}
	}

	private void r11RegistrarExito(String key) {
		r11Intentos.remove(key);
	}


	@Override
	public SmpasegUsuarioResponse autenticacion(AutenticacionParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("autenticacion:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_autenticacion: ***
		
		if(parameter == null || parameter.getEmail()==null) {
			throw new SmException(SmExceptionCodes.PARAMETER_NULL, "email null");
		}
		
		parameter.setEmail(parameter.getEmail().toLowerCase().trim());

		String r11Key = parameter.getEmail();
		r11VerificarBloqueo(r11Key); // R-11: si esta bloqueado, corta aqui (identico exista o no)
		
		SmpasegUsuario usuario = usuarioRepository.findByEmail(parameter.getEmail());
		
		// R-10 (seguridad): respuesta unificada para usuario inexistente y contraseña incorrecta
		// (evita enumeración de usuarios). Se computa siempre el hash para igualar el tiempo de respuesta.
		String hashEntrante = Cipher.encryptSHA256(parameter.getPassword());
		if(usuario == null || !hashEntrante.equals(usuario.getPassword())) {
			r11RegistrarFallo(r11Key); // R-11
			throw new SmException(SmExceptionCodes.AUTHENTICATION_ERROR, "Usuario o contraseña inválidos");
		}
		
		r11RegistrarExito(r11Key); // R-11: credenciales validas, limpia contador
		// Credenciales correctas: solo ahora se revela el estado de la cuenta.
		if (Boolean.FALSE.equals(usuario.getHabilitar())) {
			throw new SmException(SmExceptionCodes.ACCOUNT_DISABLED);
		}
		
		if(usuario.getExpiraPassword().isBefore(DateTimeUtils.now())) {
			throw new SmException(SmExceptionCodes.PASSWORD_EXPIRED);
		}
		
		
		
		SmpasegUsuarioApi value = SeguridadModelApiUtil.bindSmpasegUsuarioDb2Api(usuario);
		
		seguridadService.createAuditoriaUsuarios(SmpasegAccion.LOGIN, usuario.getEmail(), null);
		
		return new SmpasegUsuarioResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmBaseResponse cambiarPassword(CambiarPasswordParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("cambiarPassword:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_cambiarPassword: ***
		if(SmStringUtils.isEmpty(parameter.getPassword())) {
			throw new SmException(SmExceptionCodes.PARAMETER_INVALID, "Contraseña no puede estar vacio");
		}
		
		SmpasegUsuario usuario = null;
		String pwdEncripted = Cipher.encryptSHA256(parameter.getPassword());
		if (parameter.getToken() == null) {			
			usuario = seguridadService.getUsuarioById(parameter.getUserId());	
			logger.debug(".......> parameter.getRolUsuario() ..:>"+parameter.getRolUsuario());
			if(parameter.getRolUsuario().equals("ADMINISTRADOR")) {	
				logger.debug(".......> parameter.getRolUsuario() ..:>"+parameter.getRolUsuario());
			}else {
				String pwdEncriptedOld = Cipher.encryptSHA256(parameter.getPasswordOld());
				if(!pwdEncriptedOld.equals(usuario.getPassword())) {
					throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "La contraseña actual no es la correcta");
				}
				
				if(pwdEncripted.equals(usuario.getPassword())) {
					throw new SmException(SmExceptionCodes.ACTION_NOT_ALLOWED, "La contraseña no puede ser la misma que la actual");
				}
			}
		} else {
			if( SmStringUtils.isEmpty( parameter.getUserEmail() ) ) {
				throw new SmException(SmExceptionCodes.INVALID_DATA, "El correo está vacio");
			}
			usuario = usuarioRepository.findByEmail(parameter.getUserEmail());
			if ( usuario == null ) {
				throw new SmException(SmExceptionCodes.DATA_NOT_FOUND, "El correo no se encuentra registrado");
			}
		}
		
		usuario.setPassword(pwdEncripted);
		seguridadService.saveUsuario(usuario);
		
		seguridadService.createAuditoriaUsuarios(SmpasegAccion.CAMBIO, usuario.getEmail(), "Cambio Contraseña");

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmBaseResponse resetPassword(ResetPasswordParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("resetPassword:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_resetPassword: ***
		
		SmpasegUsuario usuario = usuarioRepository.findByEmail(parameter.getEmail());
		if(usuario == null) {
			throw new SmException(SmExceptionCodes.USERNAME_NOT_EXIST, "Usuario "+parameter.getEmail()+" no encontrado");
		}
		
		Map<String, Object> claims = new HashMap<>();
		claims.put("profile", usuario.getRol().getCodigo());
		claims.put("tenantId", parameter.getHeader().getTenantId());
		claims.put("userId", usuario.getId());
		
		String token = jwtService.generateApplicationToken(usuario.getEmail(), "123456654321", 1000*60*10, claims);
		
		logger.debug("token="+token);
		
		String title = "Recuperar Contraseña Gestión Parque Automotor ESU";
		String href = seguridadCoreConfig.getUrlEsuRecuperarPassword() + "/change-password?token=" + token;
		String nameUser = usuario.getNombre() + " " + (usuario.getApellidos() != null ? usuario.getApellidos() : "");
		
		String htmlBody= ""
				+ " <h2>" + title + "</h2>\r\n" + 
				"\r\n" + 
				"    <p>\r\n" + 
				"        Estimado <span style=\"font-weight:bold\">" + nameUser + "</span> \r\n" + 
				"        <br>\r\n" + 
				"        <br>\r\n" + 
				"        Para cambiar su contraseña por favor ingrese al siguiente enlace:\r\n" + 
				"        <br>\r\n" + 
				"        <a href=\" " + href + "\">Cambiar Contraseña</a>\r\n" + 
				"        <br>\r\n" + 
				"        <br>\r\n" +
				"		 En caso de no poder dar clic al enlace, ingrese al siguiente link: " + href +		
				"        <br>\r\n" + 
				"        <br>\r\n" +
				"        Si usted no solicito este cambio, por favor ignore este mensaje.\r\n" + 
				"        <br>\r\n" + 
				"        \r\n" + 
				"    </p>";
		
		String textBody= "Para cambiar su contraseña por favor ingrese al siguiente enlace: "+href;		
		
		//TODO PASARLO A PROPERTIES
		AwsEmailInterface awsEmailInterface = new AwsEmailInterface("parqueautomotor@esu.com.co");
		awsEmailInterface.sendEmail(usuario.getEmail(), title, htmlBody, textBody);

		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmpasegUsuarioResponse getUsuario(GetUsuarioParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("getUsuario:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getUsuario: ***
		
		SmpasegUsuario usuario = usuarioRepository.findByEmail(parameter.getEmail());
		SmpasegUsuarioApi value = SeguridadModelApiUtil.bindSmpasegUsuarioDb2Api(usuario);	
		

		return new SmpasegUsuarioResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public PermisoDtoListResponse getPermisosRol(GetPermisosRolParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("getPermisosRol:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getPermisosRol: ***
	
		List<PermisoDto> data = new ArrayList<PermisoDto>();
		PermisoDto permisoR = new PermisoDto();
		permisoR.setRolId(parameter.getRolId());
		
		SmpasegRol rol = rolRepository.findOne(parameter.getRolId());
		permisoR.setRoleCode(rol.getCodigo());
		
		List<SmpasegPermisoRol> listaPermisoRol = permisoRolRepository.findByRolId(parameter.getRolId());
		List<String> listPermiso = new ArrayList<String>();
		permisoR.setPermisos(listPermiso);
		
		for (SmpasegPermisoRol smpasegPermisoRol : listaPermisoRol) {
			listPermiso.add(smpasegPermisoRol.getPermiso().getCodigo());
		}
		data.add(permisoR);

return new PermisoDtoListResponse(data, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public DatosTokenResponse validarToken(ValidarTokenParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("validarToken:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_validarToken: ***
		

		Jws<Claims> claims = jwtService.validateApplicationToken(parameter.getToken(), "123456654321");
		logger.debug("subject="+claims.getBody().getSubject());
		logger.debug("expiration="+claims.getBody().getExpiration());
		
		logger.debug("profile=" + claims.getBody().get("profile", String.class));
		logger.debug("tenantId=" + claims.getBody().get("tenantId", String.class));
		logger.debug("userId=" + claims.getBody().get("userId", Long.class));

		DatosToken datosToken=new DatosToken();
		datosToken.setUsuario(claims.getBody().getSubject());
		return new DatosTokenResponse(datosToken, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public StringResponse configurarDominio(ConfigurarDominioParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("configurarDominio:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_configurarDominio: ***

		ManagerClient managerClientParametros = new ManagerClientImpl(PARAMETROS_CORE_IP, PARAMETROS_CORE_PORT, PARAMETROS_CORE_USER, PARAMETROS_CORE_PWD, PARAMETROS_CORE_SSL_ENABLE);	
		ManagerClient managerClientMedia = new ManagerClientImpl(MEDIA_CORE_IP, MEDIA_CORE_PORT, MEDIA_CORE_USER, MEDIA_CORE_PWD, MEDIA_CORE_SSL_ENABLE);	
		ManagerClient managerClientReportes = new ManagerClientImpl(REPORTES_CORE_IP, REPORTES_CORE_PORT, REPORTES_CORE_USER, REPORTES_CORE_PWD, REPORTES_CORE_SSL_ENABLE);	
		ManagerClient managerClientRepuestos = new ManagerClientImpl(REPUESTOS_CORE_IP, REPUESTOS_CORE_PORT, REPUESTOS_CORE_USER, REPUESTOS_CORE_PWD, REPUESTOS_CORE_SSL_ENABLE);	
		ManagerClient managerClientEntidades = new ManagerClientImpl(ENTIDADES_CORE_IP, ENTIDADES_CORE_PORT, ENTIDADES_CORE_USER, ENTIDADES_CORE_PWD, ENTIDADES_CORE_SSL_ENABLE);	
		ManagerClient managerClientOt = new ManagerClientImpl(OT_CORE_IP, OT_CORE_PORT, OT_CORE_USER, OT_CORE_PWD, OT_CORE_SSL_ENABLE);	
		
			
		if("updateSchema".equals(parameter.getAction())) {
			StringParameter stringParameter = new StringParameter(parameter.getTenantId(), parameter.getHeader());
			stringParameter.getHeader().setTenantId(parameter.getTenantId());
			
			managerClientParametros.updateSchema(stringParameter);
			managerClientMedia.updateSchema(stringParameter);
			managerClientReportes.updateSchema(stringParameter);
			managerClientRepuestos.updateSchema(stringParameter);
			managerClientEntidades.updateSchema(stringParameter);
			managerClientOt.updateSchema(stringParameter);			
		}
		
		if("loadInitData".equals(parameter.getAction())) {
			StringParameter stringParameter = new StringParameter(parameter.getTenantId(), parameter.getHeader());
			stringParameter.getHeader().setTenantId(parameter.getTenantId());
			
			managerClientParametros.loadInitData(stringParameter);
			managerClientMedia.loadInitData(stringParameter);
			managerClientReportes.loadInitData(stringParameter);
			managerClientRepuestos.loadInitData(stringParameter);
			managerClientEntidades.loadInitData(stringParameter);
			managerClientOt.loadInitData(stringParameter);			
		}	
		
		if("processTask".equals(parameter.getAction())) {
			StringParameter stringParameter = new StringParameter(parameter.getTenantId(), parameter.getHeader());
			stringParameter.getHeader().setTenantId(parameter.getTenantId());
			
			managerClientParametros.processTask(stringParameter);
			managerClientMedia.processTask(stringParameter);
			managerClientReportes.processTask(stringParameter);
			managerClientRepuestos.processTask(stringParameter);
			managerClientEntidades.processTask(stringParameter);
			managerClientOt.processTask(stringParameter);			
		}			
		
		return new StringResponse(null, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmpasegOrganizacionResponse getOrganizacionPorCodigo(StringParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("getOrganizacionPorCodigo:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getOrganizacionPorCodigo: ***
		
		SmpasegOrganizacion organizacion = organizacionRepository.findByCodigo(parameter.getData());		
		SmpasegOrganizacionApi value = SeguridadModelApiUtil.bindSmpasegOrganizacionDb2Api(organizacion);		
		

		return new SmpasegOrganizacionResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	
	@Override
	public SmpasegPermisoRolResponse getPermisoRol(GetRolPermisoParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("getPermisoRol:%s", parameter));
		
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:func_getPermisoRol: ***
		
		SmpasegPermisoRol permisoRol = permisoRolRepository.findByRolIdAndPermisoId(parameter.getRolId(), parameter.getPermisoId());
		
		SmpasegPermisoRolApi value = null;		
		if(permisoRol != null) value = SeguridadModelApiUtil.bindSmpasegPermisoRolDb2Api(permisoRol);			

		return new SmpasegPermisoRolResponse(value, ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}
	

	@Async
	@Override
	public SmBaseResponse loadInitData(StringParameter parameter)  throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("loadInitData: %s", parameter));	
		
		if(Boolean.FALSE.equals(seguridadCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:loadInitData: ***
		
		if("INIT-DEF".equals(parameter.getData())){
			loadDefaultDataDb();
		}
		loadPermisosDataDb();
		
		//Crea datopor defecto (para primera vez)
//		List<SmpasegPermiso> listaPermiso = permisoRepository.findByCodigoContains("tipomantenimiento");
//		for (SmpasegPermiso permiso : listaPermiso) seguridadService.createPermisoRol("ADMINISTRADOR", permiso.getCodigo());		
		
				
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Async
	@Override
	public SmBaseResponse processTask(StringParameter parameter) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("processTask: %s", parameter));
				
		if(Boolean.FALSE.equals(seguridadCoreConfig.getTenantSmForced())) TenantContext.setCurrentTenant(parameter.getHeader().getTenantId());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:processTask: ***

		ApiHeader header = parameter.getHeader();
		StringParameter stringParameter = new StringParameter("TASK1", header);	
		List<SmpasegDominio> list = dominioRepository.findByHabilitado(true);
		
		//*********************************************************************
		// TASK1: Tarea cada minuto
		// NOTIFICACIONES
		//*********************************************************************
		if("TASK1".equals(parameter.getData())) {			
			ManagerClient managerClientReportes = new ManagerClientImpl(REPORTES_CORE_IP, REPORTES_CORE_PORT, REPORTES_CORE_USER, REPORTES_CORE_PWD, REPORTES_CORE_SSL_ENABLE);				
			for (SmpasegDominio smpasegDominio : list) {
				stringParameter.getHeader().setTenantId(smpasegDominio.getCodigo());
				managerClientReportes.processTask(stringParameter);
			}							
		}
		
		//*********************************************************************
		// TASK2_ANS: Tarea cada hora
		// OT: ANS
		//*********************************************************************		
		if("TASK2_ANS".equals(parameter.getData())) {		
			ManagerClient managerClientOt = new ManagerClientImpl(OT_CORE_IP, OT_CORE_PORT, OT_CORE_USER, OT_CORE_PWD, OT_CORE_SSL_ENABLE);	
			for (SmpasegDominio smpasegDominio : list) {
				stringParameter.getHeader().setTenantId(smpasegDominio.getCodigo());
				managerClientOt.processTask(stringParameter);
			}			
		}			
		
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
//*** SM-APPBUILDER:USER-CONTENT:END ***

	}

	@Override
	public SmBaseResponse updateSchema(StringParameter parameter) throws SmException{
		if(logger.isDebugEnabled())logger.debug(String.format("updateSchema:%s", parameter));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:updateSchema1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		liquibase.setShouldRun(true);
		try {
			//Se reemplazan las variables
			
			Map<String, String> parameters = new HashMap<>();
			parameters.put("smAuthor", parameter.getHeader().getSource());
			parameters.put("smId", parameter.getHeader().getApiTraceId());
			parameters.put("smSchema", parameter.getHeader().getTenantId()); 
			
			liquibase.setChangeLogParameters(parameters);
			
			liquibase.afterPropertiesSet();
		} catch (LiquibaseException e) {
			logger.error(String.format("Error updateSchema:%s", e));
			String failedSchema = "sm";
			if(parameter.getHeader() != null)
				failedSchema = parameter.getHeader().getTenantId();			
			throw new SmException(SmExceptionCodes.DATA_ERROR, "Fail Update of schema " + failedSchema + ":"+e);
		}
		return new SmBaseResponse(ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());


	}
	@Override
	public String smManagerGet(String option) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("smManagerGet: %s", option));
		
		Map<String, Object> map = new LinkedHashMap<>();
		
		if(ManagerGetOptions.CONFIG.name().equals(option)) {			
			map.put("coreName", seguridadCoreConfig.getCoreName());
			map.put("coreVersion", seguridadCoreConfig.getCoreVersion());
			map.put("loadTestData", seguridadCoreConfig.getLoadTestData());
			map.put("systemUserId", seguridadCoreConfig.getSystemUserId());
			map.put("systemUserName", seguridadCoreConfig.getSystemUserName());
			map.put("multitenantMode", seguridadCoreConfig.getMultiTenantMode());			
			map.put("tenantId", seguridadCoreConfig.getTenantId());
			map.put("tenantSmForced", seguridadCoreConfig.getTenantSmForced());	
		}else
		if(ManagerGetOptions.STATUS.name().equals(option)) {			
			map.put("coreName", seguridadCoreConfig.getCoreName());
			map.put("enable", seguridadCoreConfig.getCoreEnable());
			map.put("dataRepoEnable", seguridadCoreConfig.getDatarepoEnable());	
		}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerGet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		return JsonUtil.mapObjects2Json(map);
	}

	@Override
	public void smManagerSet(ManagerParameter parameter) throws SmException {
		if(logger.isDebugEnabled())logger.debug(String.format("smManagerSet: %s", parameter));

		if(ManagerSetOptions.SET_VAL.name().equals(parameter.getAction())) {				
			seguridadCoreConfig.setMultiTenantMode(Boolean.valueOf(parameter.getParameters().getOrDefault("multiTenantMode", seguridadCoreConfig.getMultiTenantMode().toString())));		
			seguridadCoreConfig.setTenantId(parameter.getParameters().getOrDefault("tenantId", seguridadCoreConfig.getTenantId()));
			seguridadCoreConfig.setTenantSmForced(Boolean.valueOf(parameter.getParameters().getOrDefault("tenantSmForced", seguridadCoreConfig.getTenantSmForced().toString())));
			seguridadCoreConfig.setSystemUserName(parameter.getParameters().getOrDefault("systemUserName", seguridadCoreConfig.getSystemUserName()));
			seguridadCoreConfig.setSystemUserId(Long.valueOf(parameter.getParameters().getOrDefault("systemUserId", seguridadCoreConfig.getSystemUserId().toString())));
		
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:smManagerSet: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		}

	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:endBussinesImpl: ***
	
	private void loadDefaultDataDb() throws SmException {
		logger.debug("loadDefaultDataDb");
		
		SmpasegDominio dominio = dominioRepository.findByCodigo("sm");
		if(dominio == null) {
			seguridadService.createDominio("sm", "sm");
		}	
			
		SmpasegRol rol = rolRepository.findByCodigo("ADMIN_DOMINIO");
		if(rol == null) {
			seguridadService.createRol("ADMIN_DOMINIO", "Administrador Dominio", SmpasegCategoriaRol.ADMIN_DOMINIO, 0);
		}		
		rol = rolRepository.findByCodigo("ADMINISTRADOR");
		if(rol == null) {
			seguridadService.createRol("ADMINISTRADOR", "Administrador", SmpasegCategoriaRol.ADMINISTRADOR, 1);
		}
		rol = rolRepository.findByCodigo("SUPERVISOR");
		if(rol == null) {
			seguridadService.createRol("SUPERVISOR", "Supervisor", SmpasegCategoriaRol.SUPERVISOR, 10);
		}
		rol = rolRepository.findByCodigo("ENTIDAD");
		if(rol == null) {
			seguridadService.createRol("ENTIDAD", "Entidad", SmpasegCategoriaRol.ENTIDAD, 20);
		}
		rol = rolRepository.findByCodigo("TALLER");
		if(rol == null) {
			seguridadService.createRol("TALLER", "Taller", SmpasegCategoriaRol.TALLER, 30);
		}	
		
		SmpasegOrganizacion organizacion = organizacionRepository.findByCodigo("ESU");
		if(organizacion == null){
			seguridadService.createOrganizacion("ESU", "ESU", SmpasegCategoriaRol.ADMINISTRADOR);
		}				
		
		SmpasegUsuario usuario = usuarioRepository.findByEmail("admindominio@ospinternational.com");
		if(usuario == null) {			
			seguridadService.createUsuario("admindominio@ospinternational.com", "ADMIN_DOMINIO", "ESU", "Administrador Dominio", "SMPA", null, DateTimeUtils.now().plusMonths(6));
		}		
			
		usuario = usuarioRepository.findByEmail("admin@ospinternational.com");
		if(usuario == null) {			
			seguridadService.createUsuario("admin@ospinternational.com", "ADMINISTRADOR", "ESU", "Administrador", "SMPA", null, DateTimeUtils.now().plusMonths(6));
		}
		
		loadPermisosDataDb();
	
		List<SmpasegPermiso> listaPermiso = permisoRepository.findAll();
		for(int i=0;i<listaPermiso.size();i++) {
			SmpasegPermiso permiso1 = (SmpasegPermiso) listaPermiso.get(i);
			
			//Permisos ADMIN_DOMINIO
			if(	permiso1.getCodigo().startsWith("/dominio") ||
				permiso1.getCodigo().startsWith("/usuario")	||	
				permiso1.getCodigo().startsWith("/organizacion")	||	
				permiso1.getCodigo().startsWith("/rol")	||	
				permiso1.getCodigo().startsWith("/permiso")	||	
				permiso1.getCodigo().startsWith("/auditoriausuarios") ||
				permiso1.getCodigo().startsWith("/notificacion/notificacion")
				) {
				seguridadService.createPermisoRol("ADMIN_DOMINIO", permiso1.getCodigo());
			}
			
			//Permisos ADMINISTRADOR
			if(	! permiso1.getCodigo().startsWith("/dominio/dominio")) {
				seguridadService.createPermisoRol("ADMINISTRADOR", permiso1.getCodigo());
			}
			
			seguridadService.createPermiso("/usuario/usuario/change-password","Usuario Password");
			seguridadService.createPermiso("/usuario/usuario/perfilusuario","Perfil Usuario");
			seguridadService.createPermiso("/ordentrabajohistorico","Historico Orden Trabajo");
			seguridadService.createPermiso("/forgot-password","Recuperar contraseña");				
			
			//Permisos SUPERVISOR					
			if(		permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajo/show") ||
					permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajoasignadas") ||
					permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajoproceso") ||
					permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajonuevas") ||
					permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajoaprobado") ||
					permiso1.getCodigo().startsWith("/ordentrabajo/facturas") ||
					permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajopendienteaprobrar") ||
					permiso1.getCodigo().startsWith("ordentrabajo/ordentrabajopendienteaprobrarentidad") ||
					permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajolistaentrega") ||
					permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajodiagnostico") ||
					//permiso1.getCodigo().startsWith("/dashboard") ||
					permiso1.getCodigo().startsWith("/vehiculo/vehiculo") ||
					permiso1.getCodigo().startsWith("/repuesto/repuesto") ||
					permiso1.getCodigo().startsWith("/servicio/servicio") ||
					permiso1.getCodigo().startsWith("/presupuesto/presupuesto") ||
					permiso1.getCodigo().startsWith("/notificacion/notificacion") ||
					permiso1.getCodigo().startsWith("/usuario/usuario/perfilusuario")||
					permiso1.getCodigo().startsWith("/usuario/usuario/change-password") ||
					permiso1.getCodigo().equals("/forgot-password") ||
					permiso1.getCodigo().startsWith("/parametrouser/parametrouser") ||
					permiso1.getCodigo().startsWith("/ordentrabajohistorico") ||
					permiso1.getCodigo().startsWith("/cotizacionrepuesto/cotizacionrepuesto") ||
					permiso1.getCodigo().startsWith("/cotizacionservicio/cotizacionservicio")
					) {
				seguridadService.createPermisoRol("SUPERVISOR", permiso1.getCodigo());
			}
			
			//Permisos ENTIDAD					
			if(		//permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajo/show") ||
					(permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajonuevas") )||
					(permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajodiagnostico") && !(permiso1.getCodigo().contains("edit") || permiso1.getCodigo().contains("actualizarot"))) ||
					(permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajoproceso") && !(permiso1.getCodigo().contains("edit") || permiso1.getCodigo().contains("actualizarot"))) ||
					(permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajopendienteaprobrar") && !(permiso1.getCodigo().contains("edit") || (permiso1.getCodigo().contains("actualizarot")) ) || permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajopendienteaprobrarentidad")&& !(permiso1.getCodigo().contains("edit") || permiso1.getCodigo().contains("actualizarot")))  ||
					(permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajoasignadas") && !(permiso1.getCodigo().contains("actualizarot"))) ||
					(permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajolistaentrega") && !(permiso1.getCodigo().contains("edit") || permiso1.getCodigo().contains("actualizarot") || permiso1.getCodigo().contains("salida_formulario"))) ||
					permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajoaprobado") ||
					//permiso1.getCodigo().startsWith("/dashboard") ||
					permiso1.getCodigo().startsWith("/vehiculo/vehiculo")  ||
					permiso1.getCodigo().startsWith("/notificacion/notificacion") ||
					permiso1.getCodigo().startsWith("/usuario/usuario/perfilusuario") ||
					permiso1.getCodigo().startsWith("/usuario/usuario/change-password") ||
					permiso1.getCodigo().equals("/forgot-password") ||
					permiso1.getCodigo().startsWith("/ordentrabajohistorico")					
					) {
				
				seguridadService.createPermisoRol("ENTIDAD", permiso1.getCodigo());
			}
			
			//Permisos TALLER					
			if(		//permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajo/show") ||
					permiso1.getCodigo().contains("formulario") ||					
					permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajoproceso") ||
					(permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajopendienteaprobrar") && !(permiso1.getCodigo().contains("edit") || permiso1.getCodigo().contains("actualizarot") )) ||
					(permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajolistaentrega") && !(permiso1.getCodigo().contains("edit") )) ||
					permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajoasignadas") ||
					(permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajodiagnostico") && !(permiso1.getCodigo().contains("edit_description_ot") ) ) ||
					permiso1.getCodigo().startsWith("/ordentrabajo/ordentrabajoaprobado") ||
					(permiso1.getCodigo().startsWith("ordentrabajo/ordentrabajopendienteaprobrarentidad") && !(permiso1.getCodigo().contains("edit") || permiso1.getCodigo().contains("actualizarot") ))||
					permiso1.getCodigo().startsWith("/dashboard") ||
					(permiso1.getCodigo().startsWith("/repuesto/repuesto") && !(permiso1.getCodigo().contains("edit")  || permiso1.getCodigo().contains("add")) ) ||
					(permiso1.getCodigo().startsWith("/servicio/servicio") && !(permiso1.getCodigo().contains("edit") )) || 
					(permiso1.getCodigo().startsWith("/tipovehiculo/tipovehiculo") && !(permiso1.getCodigo().contains("edit") )) || 
					(permiso1.getCodigo().startsWith("/repuestosportipovehiculo/repuestosportipovehiculo") && !(permiso1.getCodigo().contains("edit") )) || 
					(permiso1.getCodigo().startsWith("/serviciosportipovehiculo/serviciosportipovehiculo") && !(permiso1.getCodigo().contains("edit") )) || 
					permiso1.getCodigo().startsWith("/notificacion/notificacion")||
					permiso1.getCodigo().startsWith("/usuario/usuario/perfilusuario") ||
					permiso1.getCodigo().startsWith("/usuario/usuario/change-password") ||
					permiso1.getCodigo().equals("/forgot-password") ||
					permiso1.getCodigo().startsWith("/parametrouser/parametrouser") ||
					permiso1.getCodigo().startsWith("/ordentrabajohistorico") ||
					permiso1.getCodigo().startsWith("/cotizacionrepuesto/cotizacionrepuesto") ||
					permiso1.getCodigo().startsWith("/cotizacionservicio/cotizacionservicio")
					) { 
				seguridadService.createPermisoRol("TALLER", permiso1.getCodigo());
			}
			
			logger.info("Datos Cargados");
		}
	}	
	
	private void loadPermisosDataDb() throws SmException {
		logger.debug("loadPermisosDataDb");
		
		seguridadService.createPermiso("/usuario/usuario","Usuario List");
		seguridadService.createPermiso("/usuario/usuario/show","Usuario Show");
		seguridadService.createPermiso("/usuario/usuario/add","Usuario Add");
		seguridadService.createPermiso("/usuario/usuario/edit","Usuario Edit");
		
		seguridadService.createPermiso("/usuario/usuario/change-password","Usuario Password");
		seguridadService.createPermiso("/usuario/usuario/perfilusuario","Perfil Usuario");
		seguridadService.createPermiso("/ordentrabajohistorico","Historico Orden Trabajo");
		seguridadService.createPermiso("/forgot-password","Recuperar contraseña");		
				
		seguridadService.createPermiso("/rol/rol","Rol List");
		seguridadService.createPermiso("/rol/rol/add","Rol Add");
		seguridadService.createPermiso("/rol/rol/edit","Rol	Edit");
		seguridadService.createPermiso("/rol/rol/show","Rol	Show");
		seguridadService.createPermiso("/entidad/entidad","Entidad List");
		seguridadService.createPermiso("/entidad/entidad/add","Entidad Add");
		seguridadService.createPermiso("/entidad/entidad/edit","Entidad	Edit");
		seguridadService.createPermiso("/entidad/entidad/show","Entidad	Show");
		seguridadService.createPermiso("/vehiculo/vehiculo","VehiculoList");
		seguridadService.createPermiso("/vehiculo/vehiculo/add","Vehiculo Add");
		seguridadService.createPermiso("/vehiculo/vehiculo/edit","Vehiculo Edit");
		seguridadService.createPermiso("/vehiculo/vehiculo/show","Vehiculo Show");
		seguridadService.createPermiso("/marca/marca","Marca List");
		seguridadService.createPermiso("/marca/marca/add","Marca Add");
		seguridadService.createPermiso("/marca/marca/edit","Marca Edit");
		seguridadService.createPermiso("/marca/marca/show","Marca Show");
		seguridadService.createPermiso("/serie/serie","Serie List");
		seguridadService.createPermiso("/serie/serie/add","Serie Add");
		seguridadService.createPermiso("/serie/serie/edit","Serie Edit");
		seguridadService.createPermiso("/serie/serie/show","Serie Show");
		seguridadService.createPermiso("/tipovehiculo/tipovehiculo","Tipo Vehiculo List");
		seguridadService.createPermiso("/tipovehiculo/tipovehiculo/add","Tipo Vehiculo Add");
		seguridadService.createPermiso("/tipovehiculo/tipovehiculo/edit","Tipo Vehiculo	Edit");
		seguridadService.createPermiso("/tipovehiculo/tipovehiculo/show","Tipo Vehiculo	Show");
		seguridadService.createPermiso("/repuesto/repuesto","Repuesto List");
		seguridadService.createPermiso("/repuesto/repuesto/add","Repuesto Add");
		seguridadService.createPermiso("/repuesto/repuesto/edit","Repuesto Edit");
		seguridadService.createPermiso("/repuesto/repuesto/show","Repuesto Show");
		seguridadService.createPermiso("/tiporepuesto/tiporepuesto","Tipo Repuesto List");
		seguridadService.createPermiso("/tiporepuesto/tiporepuesto/add","Tipo Repuesto Add");
		seguridadService.createPermiso("/tiporepuesto/tiporepuesto/edit","Tipo Repuesto	Edit");
		seguridadService.createPermiso("/tiporepuesto/tiporepuesto/show","Tipo Repuesto	Show");
		seguridadService.createPermiso("/repuestosportipovehiculo/repuestosportipovehiculo","Repuestos por Tipo Vehiculo List");
		seguridadService.createPermiso("/repuestosportipovehiculo/repuestosportipovehiculo/add","Repuestos por Tipo Vehiculo Add");
		seguridadService.createPermiso("/repuestosportipovehiculo/repuestosportipovehiculo/edit","Repuestos por Tipo Vehiculo Edit");
		seguridadService.createPermiso("/repuestosportipovehiculo/repuestosportipovehiculo/show","Repuestos por Tipo Vehiculo Show");
		seguridadService.createPermiso("/sistema/sistema","Sistema List");
		seguridadService.createPermiso("/sistema/sistema/add","Sistema Add");
		seguridadService.createPermiso("/sistema/sistema/edit","Sistema	Edit");
		seguridadService.createPermiso("/sistema/sistema/show","Sistema	Show");
		seguridadService.createPermiso("/subsistema/subsistema","Subsistema	List");
		seguridadService.createPermiso("/subsistema/subsistema/add","Subsistema	Add");
		seguridadService.createPermiso("/subsistema/subsistema/edit","Subsistema Edit");
		seguridadService.createPermiso("/subsistema/subsistema/show","Subsistema Show");
		seguridadService.createPermiso("/auditoriausuarios/auditoriausuarios","Auditoria Usuarios List");
		seguridadService.createPermiso("/auditoriausuarios/auditoriausuarios/show","Auditoria Usuarios Show");
		//seguridadService.createPermiso("/auditoriausuarios/auditoriausuarios/add","Auditoria Usuarios Add");
		//seguridadService.createPermiso("/auditoriausuarios/auditoriausuarios/edit","Auditoria Usuarios Edit");
		seguridadService.createPermiso("/permiso/permiso","Permiso List");
		seguridadService.createPermiso("/permiso/permiso/add","Permiso Add");
		seguridadService.createPermiso("/permiso/permiso/edit","Permiso	Edit");
		seguridadService.createPermiso("/permiso/permiso/show","Permiso Show");
		seguridadService.createPermiso("/servicio/servicio","Servicio List");
		seguridadService.createPermiso("/servicio/servicio/add","Servicio Add");
		seguridadService.createPermiso("/servicio/servicio/edit","Servicio Edit");
		seguridadService.createPermiso("/servicio/servicio/show","Servicio Show");
		seguridadService.createPermiso("/serviciosportipovehiculo/serviciosportipovehiculo","Servicio por Tipo Vehiculo	List");
		seguridadService.createPermiso("/serviciosportipovehiculo/serviciosportipovehiculo/add","Servicio por Tipo Vehiculo	Add");
		seguridadService.createPermiso("/serviciosportipovehiculo/serviciosportipovehiculo/edit","Servicio por Tipo Vehiculo Edit");
		seguridadService.createPermiso("/serviciosportipovehiculo/serviciosportipovehiculo/show","Servicio por Tipo Vehiculo Show");
		seguridadService.createPermiso("/dominio/dominio","Dominio List");
		seguridadService.createPermiso("/dominio/dominio/add","Dominio Add");
		seguridadService.createPermiso("/dominio/dominio/edit","Dominio	Edit");
		seguridadService.createPermiso("/dominio/dominio/show","Dominio	Show");
		seguridadService.createPermiso("/organizacion/organizacion","Organización List");
		seguridadService.createPermiso("/organizacion/organizacion/add","Organización Add");
		seguridadService.createPermiso("/organizacion/organizacion/edit","Organización Edit");
		seguridadService.createPermiso("/organizacion/organizacion/show","Organización Show");
		seguridadService.createPermiso("/parametro/parametro","Parametro List");
		seguridadService.createPermiso("/parametro/parametro/add","Parametro Add");
		seguridadService.createPermiso("/parametro/parametro/edit","Parametro Edit");
		seguridadService.createPermiso("/parametro/parametro/show","Parametro Show");
		seguridadService.createPermiso("/entidadot/entidadot","Entidadot List");
		seguridadService.createPermiso("/entidadot/entidadot/add","Entidadot Add");
		seguridadService.createPermiso("/entidadot/entidadot/edit","Entidadot Edit");
		seguridadService.createPermiso("/entidadot/entidadot/show","Entidadot Show");
		seguridadService.createPermiso("/tallerot/tallerot","Tallerot List");
		seguridadService.createPermiso("/tallerot/tallerot/add","Tallerot Add");
		seguridadService.createPermiso("/tallerot/tallerot/edit","Tallerot Edit");
		seguridadService.createPermiso("/tallerot/tallerot/show","Tallerot Show");
		seguridadService.createPermiso("/parametrouser/parametrouser","Parametrouser List");
		seguridadService.createPermiso("/parametrouser/parametrouser/show","Parametrouser Show");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajo","Ordentrabajo List");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajo/add","Ordentrabajo Add");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajo/edit","Ordentrabajo Edit");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajo/show","Ordentrabajo Show");		
		seguridadService.createPermiso("/archivo/archivo","Archivo List");	
		seguridadService.createPermiso("/archivo/archivo/add","Archivo Add");
		seguridadService.createPermiso("/archivo/archivo/edit","Archivo Edit");
		seguridadService.createPermiso("/archivo/archivo/show","Archivo Show");
		
		seguridadService.createPermiso("/ordentrabajo/ordentrabajo/ingreso_formulario", "Orden trabajo ingreso formulario");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajo/actualizarot", "Orden trabajo Actualizar OT");		
		seguridadService.createPermiso("/ordentrabajo/ordentrabajo/salida_formulario","Orden Trabajo Formulario Salida");			
		seguridadService.createPermiso("/ordentrabajo/facturas", "Carga masiva de facturas");
		
		//TODO verificar que tengan guard
		seguridadService.createPermiso("/ordentrabajo/ordentrabajo/detail_formulario", "Detalle formulario ingreso");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajo/detail_formulario_salida", "Detalle formulario salida");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajo/edit_description_ot", "Editar Descripción Orden Trabajo");

			
		seguridadService.createPermiso("/ordentrabajo/ordentrabajonuevas/add","Orden Trabajo Nueva Add");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajonuevas/actualizarot", "Orden Trabajo Nuevas Actualizar");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajonuevas", "Orden Trabajo Nuevas");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajonuevas/show","Orden Trabajo Nuevas Show");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajonuevas/edit", "Editar Orden Trabajo");
		

		seguridadService.createPermiso("/ordentrabajo/ordentrabajoasignadas/actualizarot", "Orden Trabajo Asignadas Actualizar");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoasignadas", "Orden Trabajo Asignadas");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoasignadas/ingreso_formulario", "Orden Trabajo Asignadas Ingreso Formulario");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoasignadas/show","Orden Trabajo Asignadas Show");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoasignadas/detail_formulario", "Detalle Formulario Orden Trabajo Asignadas Ingreso");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoasignadas/edit", "Editar Orden Trabajo");

		
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoproceso/actualizarot", "Orden Trabajo Proceso Actualizar");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoproceso", "Orden Trabajo Proceso");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoproceso/edit", "Editar Orden Trabajo");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoproceso/show","Orden Trabajo Proceso Show");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoproceso/detail_formulario", "Detalle Formulario Orden Trabajo Proceso Ingreso");


		seguridadService.createPermiso("/ordentrabajo/ordentrabajopendienteaprobrar/actualizarot", "Orden Trabajo Pendiente a Aprobar Actualizar");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajopendienteaprobrar", "Orden Trabajo Pendiente a Aprobar");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajopendienteaprobrar/edit", "Editar Orden Trabajo");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajopendienteaprobrar/show","Orden Trabajo Pendiente Aprobar Show");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajopendienteaprobrar/detail_formulario", "Detalle Formulario Orden Trabajo Pendiente Aprobar Ingreso");

		
		seguridadService.createPermiso("/ordentrabajo/ordentrabajolistaentrega/actualizarot", "Orden Trabajo Lista Entrega Actualizar");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajolistaentrega", "Orden Trabajo Lista Entrega");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajolistaentrega/salida_formulario", "Orden Trabajo Proceso Lista Entrega Formulario Salida");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajolistaentrega/show","Orden Trabajo Lista Entrega Show");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajolistaentrega/detail_formulario", "Detalle Formulario Orden Trabajo Lista Entrega Ingreso");

		//seguridadService.createPermiso("/ordentrabajo/ordentrabajolistaentrega/edit", "Editar Orden Trabajo");
		
		seguridadService.createPermiso("/ordentrabajoaprobado/ordentrabajodiagnostico","Orden Trabajo Diagnostico List");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajodiagnostico/actualizarot", "Orden Trabajo Diagnostico Actualizar");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajodiagnostico/edit", "Editar Orden Trabajo");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajodiagnostico", "Orden Trabajo Diagnostico");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajodiagnostico/show","Orden Trabajo Diagnostico Show");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajodiagnostico/detail_formulario", "Detalle Formulario Orden Trabajo Diagnostico Ingreso");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajodiagnostico/edit_description_ot", "Editar Descripción Orden Trabajo Diagnostico Ingreso");


		seguridadService.createPermiso("/ordentrabajoaprobado/ordentrabajoaprobado","Orden Trabajo Aprobado List");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoaprobado/actualizarot", "Orden Trabajo Lista Aprobado Actualizar");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoaprobado/edit", "Editar Orden Trabajo");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoaprobado", "Orden Trabajo Lista Aprobado");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoaprobado/show","Orden Trabajo Aprobado Show");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajoaprobado/detail_formulario", "Detalle Formulario Orden Trabajo Aprobado Ingreso");


		
		seguridadService.createPermiso("/dashboard","Ver Dashboard");
		seguridadService.createPermiso("/presupuesto/presupuesto","Listar Presupuestos");
		seguridadService.createPermiso("/presupuesto/presupuesto/add","Agregar Presupuesto");
		seguridadService.createPermiso("/presupuesto/presupuesto/edit","Editar Presupuesto");
		seguridadService.createPermiso("/presupuesto/presupuesto/show","Detalle Presupuesto");
				
		seguridadService.createPermiso("/mensaje/mensaje","Mensaje List");
		seguridadService.createPermiso("/mensaje/mensaje/show","Mensaje Show");
		seguridadService.createPermiso("/mensaje/mensaje/add","Mensaje Add");
		seguridadService.createPermiso("/mensaje/mensaje/edit","Mensaje Edit");
		
		seguridadService.createPermiso("/notificacion/notificacion","Notificacion List");
		seguridadService.createPermiso("/notificacion/notificacion/show","Notificacion Show");
		//seguridadService.createPermiso("/notificacion/notificacion/add","Notificacion Add");
		//seguridadService.createPermiso("/notificacion/notificacion/edit","Notificacion Edit");
		
		seguridadService.createPermiso("/tema/tema","Tema List");
		seguridadService.createPermiso("/tema/tema/show","Tema Show");
		seguridadService.createPermiso("/tema/tema/add","Tema Add");
		seguridadService.createPermiso("/tema/tema/edit","Tema Edit");
		
		seguridadService.createPermiso("/cotizacionrepuesto/cotizacionrepuesto","Cotizacion Repuesto List");
		seguridadService.createPermiso("/cotizacionrepuesto/cotizacionrepuesto/show","Cotizacion Repuesto Show");
		seguridadService.createPermiso("/cotizacionrepuesto/cotizacionrepuesto/add","Cotizacion Repuesto Add");
		seguridadService.createPermiso("/cotizacionrepuesto/cotizacionrepuesto/edit","Cotizacion Repuesto Edit");
		
		seguridadService.createPermiso("/cotizacionservicio/cotizacionservicio","Cotizacion Servicios List");
		seguridadService.createPermiso("/cotizacionservicio/cotizacionservicio/show","Cotizacion Servicios Show");
		seguridadService.createPermiso("/cotizacionservicio/cotizacionservicio/add","Cotizacion Servicios Add");
		seguridadService.createPermiso("/cotizacionservicio/cotizacionservicio/edit","Cotizacion Servicios Edit");
	
		seguridadService.createPermiso("/categoriataller/categoriataller","Categoria Taller List");
		seguridadService.createPermiso("/categoriataller/categoriataller/show","Categoria Taller Show");
		seguridadService.createPermiso("/categoriataller/categoriataller/add","Categoria Taller Add");
		seguridadService.createPermiso("/categoriataller/categoriataller/edit","Categoria Taller Edit");
		
		seguridadService.createPermiso("/categoriatallerrep/categoriatallerrep","Categoria Taller repuestos y servicios List");
		seguridadService.createPermiso("/categoriatallerrep/categoriatallerrep/show","Categoria Taller repuestos y servicios Show");
		seguridadService.createPermiso("/categoriatallerrep/categoriatallerrep/add","Categoria Taller repuestos y servicios Add");
		seguridadService.createPermiso("/categoriatallerrep/categoriatallerrep/edit","Categoria Taller repuestos y servicios Edit");
	
		seguridadService.createPermiso("/contratos/contratos","Contratos List");
		seguridadService.createPermiso("/contratos/contratos/show","Contratos Show");
		seguridadService.createPermiso("/contratos/contratos/add","Contratos Add");
		seguridadService.createPermiso("/contratos/contratos/edit","Contratos Edit");
		
		seguridadService.createPermiso("/tipomantenimiento/tipomantenimiento","Tipo Mantenimiento List");
		seguridadService.createPermiso("/tipomantenimiento/tipomantenimiento/show","Tipo Mantenimiento Show");
		seguridadService.createPermiso("/tipomantenimiento/tipomantenimiento/add","Tipo Mantenimiento Add");
		seguridadService.createPermiso("/tipomantenimiento/tipomantenimiento/edit","Tipo Mantenimiento Edit");
	
		seguridadService.createPermiso("/diasfestivos/diasfestivos","Dias festivos List");
		seguridadService.createPermiso("/diasfestivos/diasfestivos/show","Dias festivos Show");
		seguridadService.createPermiso("/diasfestivos/diasfestivos/add","Dias festivos Add");
		seguridadService.createPermiso("/diasfestivos/diasfestivos/edit","Dias festivos Edit");
		
		seguridadService.createPermiso("/ordentrabajo/ordentrabajopendienteaprobrarentidad/actualizarot", "Orden Trabajo Pendiente a Aprobar Entidad Actualizar");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajopendienteaprobrarentidad", "Orden Trabajo Pendiente a Aprobar Entidad");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajopendienteaprobrarentidad/edit", "Editar Orden Trabajo");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajopendienteaprobrarentidad/show","Orden Trabajo Pendiente Aprobar Entidad Show");
		seguridadService.createPermiso("/ordentrabajo/ordentrabajopendienteaprobrarentidad/detail_formulario", "Detalle Formulario Orden Trabajo Pendiente Aprobar Entidad Ingreso");

		logger.info("Datos permisos Cargados");
	}		

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
