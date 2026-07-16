package com.ospinternational.sm.smpa.core.config;

import javax.sql.DataSource;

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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.ospinternational.sm.core.config.common.CustomizationBean;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.boot.web.servlet.server.ConfigurableServletWebServerFactory;

import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import com.ospinternational.sm.api.client.SmBaseApiClient;
import com.ospinternational.sm.application.common.AutowireHelper;
import com.ospinternational.sm.application.common.SmReloadableResourceBundleMessageSource;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.core.business.impl.common.SmCoreSecurityBussinesNoneImpl;

import com.ospinternational.sm.smpa.api.client.reportes.ReportesClient;
import com.ospinternational.sm.smpa.api.client.impl.reportes.ReportesClientImpl;
import com.ospinternational.sm.smpa.api.client.impl.reportes.ReportesClientDummyImpl;
import com.ospinternational.sm.api.client.manager.ManagerClient;
import com.ospinternational.sm.api.client.impl.manager.ManagerClientImpl;
import com.ospinternational.sm.api.client.impl.manager.ManagerClientDummyImpl;

import liquibase.integration.spring.SpringLiquibase;

import com.ospinternational.sm.smpa.api.client.impl.seguridad.SeguridadClientDummyImpl;
import com.ospinternational.sm.smpa.api.client.impl.seguridad.SeguridadClientImpl;
import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;

import com.ospinternational.sm.smpa.api.client.impl.media.MediaClientDummyImpl;
import com.ospinternational.sm.smpa.api.client.impl.media.MediaClientImpl;
import com.ospinternational.sm.smpa.api.client.media.MediaClient;

import com.ospinternational.sm.smpa.api.client.impl.parametros.ParametrosClientDummyImpl;
import com.ospinternational.sm.smpa.api.client.impl.parametros.ParametrosClientImpl;
import com.ospinternational.sm.smpa.api.client.parametros.ParametrosClient;

import com.ospinternational.sm.smpa.api.client.impl.repuestos.RepuestosClientDummyImpl;
import com.ospinternational.sm.smpa.api.client.impl.repuestos.RepuestosClientImpl;
import com.ospinternational.sm.smpa.api.client.repuestos.RepuestosClient;

import com.ospinternational.sm.smpa.api.client.impl.entidades.EntidadesClientDummyImpl;
import com.ospinternational.sm.smpa.api.client.impl.entidades.EntidadesClientImpl;
import com.ospinternational.sm.smpa.api.client.entidades.EntidadesClient;

import com.ospinternational.sm.smpa.api.client.impl.ot.OtClientDummyImpl;
import com.ospinternational.sm.smpa.api.client.impl.ot.OtClientImpl;
import com.ospinternational.sm.smpa.api.client.ot.OtClient;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Configuracion de los BEAN del CORE
 * @author OSP International
 *
 */
@Configuration
@Profile("test")
public class ReportesCoreBeanConfigTest {

	protected final transient Logger logger = LoggerFactory.getLogger(getClass());
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:microservice2_bean_seguridad: ***


	/**
	 * Crea seguridadClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public SeguridadClient seguridadClient(){
		SeguridadClient client = new SeguridadClientDummyImpl();
		return client;
	}
	
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:microservice2_bean_media: ***


	/**
	 * Crea mediaClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public MediaClient mediaClient(){
		MediaClient client = new MediaClientDummyImpl();
		return client;
	}
	
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:microservice2_bean_parametros: ***


	/**
	 * Crea parametrosClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public ParametrosClient parametrosClient(){
		ParametrosClient client = new ParametrosClientDummyImpl();
		return client;
	}
	
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:microservice2_bean_repuestos: ***


	/**
	 * Crea repuestosClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public RepuestosClient repuestosClient(){
		RepuestosClient client = new RepuestosClientDummyImpl();
		return client;
	}
	
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:microservice2_bean_entidades: ***


	/**
	 * Crea entidadesClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public EntidadesClient entidadesClient(){
		EntidadesClient client = new EntidadesClientDummyImpl();
		return client;
	}
	
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:microservice2_bean_ot: ***


	/**
	 * Crea otClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public OtClient otClient(){
		OtClient client = new OtClientDummyImpl();
		return client;
	}
	
	
	/** Indica la ruta donde se guardará los archivos CSV para poder exportar las OT */
	@Value("${repo.url_path_export_csv}")
	private String UrlPathExportCsv;
	
	/**
	 * @return the urlPathExportCsv
	 */
	public String getUrlPathExportCsv() {
		return UrlPathExportCsv;
	}

	/**
	 * @param urlPathExportCsv the urlPathExportCsv to set
	 */
	public void setUrlPathExportCsv(String urlPathExportCsv) {
		UrlPathExportCsv = urlPathExportCsv;
	}
	
		
//*** SM-APPBUILDER:USER-CONTENT:END ***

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
		liquibase.setChangeLog("classpath:reportes-liquibase-changeLog.xml");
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
		
		ManagerClient client = new ManagerClientDummyImpl();
		return client;
	}	
	
	/**
	 * Crea reportesClient para peticiones al CORE (REST)
	 * @return Objeto correspondiente al Bean
	 */
	@Bean
	public ReportesClient reportesClient(){
		ReportesClient client = new ReportesClientDummyImpl();
		return client;
	}
	
		
}
