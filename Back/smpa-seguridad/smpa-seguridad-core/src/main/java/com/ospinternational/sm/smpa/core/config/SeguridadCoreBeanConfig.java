package com.ospinternational.sm.smpa.core.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.ospinternational.sm.core.config.common.CustomizationBean;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.boot.web.servlet.server.ConfigurableServletWebServerFactory;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Proxy.Type;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.HttpClientBuilder;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import com.ospinternational.sm.api.client.SmBaseApiClient;
import com.ospinternational.sm.application.common.AutowireHelper;
import com.ospinternational.sm.application.common.SmReloadableResourceBundleMessageSource;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.core.business.impl.common.SmCoreSecurityBussinesNoneImpl;
import com.ospinternational.sm.api.client.manager.ManagerClient;
import com.ospinternational.sm.api.client.impl.manager.ManagerClientImpl;
import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;
import com.ospinternational.sm.smpa.api.client.impl.seguridad.SeguridadClientImpl;

import liquibase.integration.spring.SpringLiquibase;

import com.ospinternational.sm.smpa.api.client.impl.ot.OtClientImpl;
import com.ospinternational.sm.smpa.api.client.ot.OtClient;

import com.ospinternational.sm.smpa.api.client.impl.entidades.EntidadesClientImpl;
import com.ospinternational.sm.smpa.api.client.entidades.EntidadesClient;

import com.ospinternational.sm.smpa.api.client.impl.repuestos.RepuestosClientImpl;
import com.ospinternational.sm.smpa.api.client.repuestos.RepuestosClient;

import com.ospinternational.sm.smpa.api.client.impl.reportes.ReportesClientImpl;
import com.ospinternational.sm.smpa.api.client.reportes.ReportesClient;

import com.ospinternational.sm.smpa.api.client.impl.media.MediaClientImpl;
import com.ospinternational.sm.smpa.api.client.media.MediaClient;

import com.ospinternational.sm.smpa.api.client.impl.parametros.ParametrosClientImpl;
import com.ospinternational.sm.smpa.api.client.parametros.ParametrosClient;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Configuracion de los BEAN del CORE
 * @author OSP International
 *
 */
@Configuration
@Profile({ "local", "qa", "preprod", "docker", "production" })
public class SeguridadCoreBeanConfig {

	protected final transient Logger logger = LoggerFactory.getLogger(getClass());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/*
	 * Configuracion Cliente API Ot
	 */
	@Value("${ot_core.client.impl:balanced}")
	private String OT_CLIENT_IMPL;		 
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

	/**
	 * Crea otClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public OtClient otClient(){
		SmBaseApiClient client = null;

		client = new OtClientImpl();

		client.setIp(OT_CORE_IP);
		client.setPort(OT_CORE_PORT);		
		client.setServiceId(OT_CORE_SERVICE_ID);
		client.setPassword(OT_CORE_PWD);
		client.setUser(OT_CORE_USER);
		client.setIsSslEnabled(OT_CORE_SSL_ENABLE);
		return (OtClient)client;
	}
	
		

	/*
	 * Configuracion Cliente API Entidades
	 */
	@Value("${entidades_core.client.impl:balanced}")
	private String ENTIDADES_CLIENT_IMPL;		 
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

	/**
	 * Crea entidadesClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public EntidadesClient entidadesClient(){
		SmBaseApiClient client = null;

		client = new EntidadesClientImpl();

		client.setIp(ENTIDADES_CORE_IP);
		client.setPort(ENTIDADES_CORE_PORT);		
		client.setServiceId(ENTIDADES_CORE_SERVICE_ID);
		client.setPassword(ENTIDADES_CORE_PWD);
		client.setUser(ENTIDADES_CORE_USER);
		client.setIsSslEnabled(ENTIDADES_CORE_SSL_ENABLE);
		return (EntidadesClient)client;
	}
	
		

	/*
	 * Configuracion Cliente API Repuestos
	 */
	@Value("${repuestos_core.client.impl:balanced}")
	private String REPUESTOS_CLIENT_IMPL;		 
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

	/**
	 * Crea repuestosClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public RepuestosClient repuestosClient(){
		SmBaseApiClient client = null;

		client = new RepuestosClientImpl();

		client.setIp(REPUESTOS_CORE_IP);
		client.setPort(REPUESTOS_CORE_PORT);		
		client.setServiceId(REPUESTOS_CORE_SERVICE_ID);
		client.setPassword(REPUESTOS_CORE_PWD);
		client.setUser(REPUESTOS_CORE_USER);
		client.setIsSslEnabled(REPUESTOS_CORE_SSL_ENABLE);
		return (RepuestosClient)client;
	}
	
		

	/*
	 * Configuracion Cliente API Reportes
	 */
	@Value("${reportes_core.client.impl:balanced}")
	private String REPORTES_CLIENT_IMPL;		 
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

	/**
	 * Crea reportesClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public ReportesClient reportesClient(){
		SmBaseApiClient client = null;

		client = new ReportesClientImpl();

		client.setIp(REPORTES_CORE_IP);
		client.setPort(REPORTES_CORE_PORT);		
		client.setServiceId(REPORTES_CORE_SERVICE_ID);
		client.setPassword(REPORTES_CORE_PWD);
		client.setUser(REPORTES_CORE_USER);
		client.setIsSslEnabled(REPORTES_CORE_SSL_ENABLE);
		return (ReportesClient)client;
	}
	
		

	/*
	 * Configuracion Cliente API Media
	 */
	@Value("${media_core.client.impl:balanced}")
	private String MEDIA_CLIENT_IMPL;		 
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

	/**
	 * Crea mediaClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public MediaClient mediaClient(){
		SmBaseApiClient client = null;

		client = new MediaClientImpl();

		client.setIp(MEDIA_CORE_IP);
		client.setPort(MEDIA_CORE_PORT);		
		client.setServiceId(MEDIA_CORE_SERVICE_ID);
		client.setPassword(MEDIA_CORE_PWD);
		client.setUser(MEDIA_CORE_USER);
		client.setIsSslEnabled(MEDIA_CORE_SSL_ENABLE);
		return (MediaClient)client;
	}
	
		

	/*
	 * Configuracion Cliente API Parametros
	 */
	@Value("${parametros_core.client.impl:balanced}")
	private String PARAMETROS_CLIENT_IMPL;		 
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

	/**
	 * Crea parametrosClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public ParametrosClient parametrosClient(){
		SmBaseApiClient client = null;

		client = new ParametrosClientImpl();

		client.setIp(PARAMETROS_CORE_IP);
		client.setPort(PARAMETROS_CORE_PORT);		
		client.setServiceId(PARAMETROS_CORE_SERVICE_ID);
		client.setPassword(PARAMETROS_CORE_PWD);
		client.setUser(PARAMETROS_CORE_USER);
		client.setIsSslEnabled(PARAMETROS_CORE_SSL_ENABLE);
		return (ParametrosClient)client;
	}
	
		
	/*
	 * Configuracion Cliente API Seguridad
	 */
	@Value("${seguridad_core.client.impl:balanced}")
	private String SEGURIDAD_CLIENT_IMPL;		 
	@Value("${seguridad_core.ip}")
	private String SEGURIDAD_CORE_IP;	
	@Value("${seguridad_core.port}")
	private Integer SEGURIDAD_CORE_PORT;		
	@Value("${seguridad_core.user}")
	private String SEGURIDAD_CORE_USER;	
	@Value("${seguridad_core.pwd}")
	private String SEGURIDAD_CORE_PWD;	
	@Value("${seguridad_core.service_id}")
	private String SEGURIDAD_CORE_SERVICE_ID;	
	@Value("${seguridad_core.ssl_enable}")
	private Boolean SEGURIDAD_CORE_SSL_ENABLE;

	//Requerido para el bean de liquibase
	@Autowired
	private DataSource datasource;
	
	/**
	 * Bean para actualizar la base de datos usando liquidbase
	 * @return
	 */
	@Bean
	public SpringLiquibase liquibase() {
		SpringLiquibase liquibase = new SpringLiquibase();
		liquibase.setChangeLog("classpath:seguridad-liquibase-changeLog.xml");
		liquibase.setDataSource(datasource);
		liquibase.setShouldRun(false);
		return liquibase;
	}
	
	
	/**
	 * Bean para lectura de etiquetas del service
	 * @return
	 */
	@Bean(name = "messageSource")
	public SmReloadableResourceBundleMessageSource messageSource() {
		SmReloadableResourceBundleMessageSource smReloadableResourceBundleMessageSource = 
				new SmReloadableResourceBundleMessageSource();
		String[] messagesArray = { "classpath*:/META-INF/messages-service", "classpath*:/META-INF/messages-common" };
		smReloadableResourceBundleMessageSource.setBasenames(messagesArray);
		return smReloadableResourceBundleMessageSource;
	}
	
	/**
	 * Bean con configuracion especifica del core
	 */	
	@Bean
	public WebServerFactoryCustomizer<ConfigurableServletWebServerFactory> embeddedServletCustomizer() {
		return new CustomizationBean();
	}
	
	/**
	 * Bean que controla la seguridad del sistema
	 * @return Nuevo Objeto para el Bean Correspondiente
	 */
	@Bean
	public SmCoreSecurityBusiness smCoreSecurityBusiness(){
		SmCoreSecurityBusiness business = new SmCoreSecurityBussinesNoneImpl();		
		return business;
	}
	

	/**
	 * Bean necesario para el correcto funcionamiento de AuditLog (NO DEBE CAMBIAR).
	 * @return Nuevo Objeto para el Bean Correspondiente
	 */
	@Bean
	public AutowireHelper autowireHelper() {
		return AutowireHelper.getInstance();
	}
	
	/** custom, default, proxy*/
	@Value("${http_client.mode:custom}")
	private String HTTP_CLIENT_MODE;	
	
	@Value("${http_client.timeout:30}")
	private int HTTP_CLIENT_TIMEOUT;
	@Value("${http_client.max_conn_total:500}")
	private int HTTP_CLIENT_MAX_CONN_TOTAL;
	@Value("${http_client.max_conn_per_route:200}")
	private int HTTP_CLIENT_MAX_CONN_PER_ROUTE;
	
	@Value("${http_client.proxy_host:127.0.0.1}")
	private String HTTP_CLIENT_PROXY_HOST;	
	@Value("${http_client.proxy_port:8888}")
	private int HTTP_CLIENT_PROXY_PORT;		
		
	
	@Bean
	public RestTemplate smRestTemplate() {	
		logger.info("HTTP_CLIENT_MODE="+HTTP_CLIENT_MODE);
		
		if(HTTP_CLIENT_MODE.equals("custom")){
			//Para manejar timeout. NO ESTA FUNCIONANDO CON SSL
			
			int timeout = HTTP_CLIENT_TIMEOUT;
			RequestConfig config = RequestConfig.custom()
			  .setConnectTimeout(timeout * 1000)
			  .setConnectionRequestTimeout(timeout * 1000)
			  .setSocketTimeout(timeout * 1000).build();		
			
			HttpClient httpClient = null;
			httpClient = HttpClientBuilder.create()
					.setMaxConnTotal(HTTP_CLIENT_MAX_CONN_TOTAL)
					.setMaxConnPerRoute(HTTP_CLIENT_MAX_CONN_PER_ROUTE)
					.setDefaultRequestConfig(config)
					.build();		
			
		    HttpComponentsClientHttpRequestFactory clientHttpRequestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);
			RestTemplate rt = new RestTemplate(clientHttpRequestFactory);
			return rt;			
			
		}else
		if(HTTP_CLIENT_MODE.equals("proxy")){
			//Para utilizar un PROXY
		    SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
		    Proxy proxy= new Proxy(Type.HTTP, new InetSocketAddress(HTTP_CLIENT_PROXY_HOST, HTTP_CLIENT_PROXY_PORT));
		    requestFactory.setProxy(proxy);	
		    return new RestTemplate(requestFactory);			
		}else
		if(HTTP_CLIENT_MODE.equals("default")){
			//restTemplate basico. timeout infinito
			RestTemplate rt = new RestTemplate();
			return rt;				
		}else {
			logger.error("Conf http_client.mode invalido:"+HTTP_CLIENT_MODE);
			//restTemplate basico. timeout infinito
			RestTemplate rt = new RestTemplate();
			return rt;			
		}		

	}	
	
	
	@Bean
	public ManagerClient selfManagerClient(){
		
		String host = SEGURIDAD_CORE_IP;
		String port = SEGURIDAD_CORE_PORT.toString();
		String user = SEGURIDAD_CORE_USER;
		String encryptedPassword = SEGURIDAD_CORE_PWD;
		Boolean sslEnabled = SEGURIDAD_CORE_SSL_ENABLE;
		ManagerClientImpl client = new ManagerClientImpl(host, port, user, encryptedPassword, sslEnabled);
		return client;
	}	
	/**
	 * Crea seguridadClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public SeguridadClient seguridadClient(){
		SmBaseApiClient client = null;

		client = new SeguridadClientImpl();

		client.setIp(SEGURIDAD_CORE_IP);
		client.setPort(SEGURIDAD_CORE_PORT);		
		client.setServiceId(SEGURIDAD_CORE_SERVICE_ID);
		client.setPassword(SEGURIDAD_CORE_PWD);
		client.setUser(SEGURIDAD_CORE_USER);
		client.setIsSslEnabled(SEGURIDAD_CORE_SSL_ENABLE);
		return (SeguridadClient)client;
	}
	
		
}
