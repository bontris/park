package com.ospinternational.sm.smpa.service.test;

import javax.persistence.EntityManagerFactory;

import org.apache.tomcat.jdbc.pool.DataSource;
import org.apache.tomcat.jdbc.pool.PoolProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.ospinternational.sm.application.common.AutowireHelper;
import com.ospinternational.sm.application.common.SmReloadableResourceBundleMessageSource;
import com.ospinternational.sm.util.cipher.Cipher;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Clase que permite la configuracion global del sistema. entre las anotaciones de las clases,
 * EnableJpaRepository realiza el escaneo de las entidades del repository y ComponentScan se encarga
 * de establecer la ruta hacia los Services y ServicesImpl del sistema.
 * @author OSP International
 */
@Configuration
@ComponentScan(basePackages = { "com.ospinternational.sm" })
@EnableTransactionManagement
@PropertySource("classpath:/sm-test.properties")
@EnableJpaRepositories(
		basePackages = {"com.ospinternational.sm.service.repository","com.ospinternational.sm.smpa.service.repository"},
        entityManagerFactoryRef = "customEntityManagerFactory",
        transactionManagerRef = "customTransactionManager")
public class SmpaparParametrosTestConfig {
	
	@Bean
	public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
		return new PropertySourcesPlaceholderConfigurer();	
	}	
	
	@Bean(name = "messageSource")
	public SmReloadableResourceBundleMessageSource messageSource() {
		SmReloadableResourceBundleMessageSource smReloadableResourceBundleMessageSource = new SmReloadableResourceBundleMessageSource();
		String[] messagesArray = {
				"classpath*:/META-INF/messages-service"}; 
		smReloadableResourceBundleMessageSource.setBasenames(messagesArray);
		return smReloadableResourceBundleMessageSource;
	}

  @Value("${db.driver}")
  private String DB_DRIVER;
  
  @Value("${db.password}")
  private String DB_PASSWORD;
  
  @Value("${db.url}")
  private String DB_URL;
  
  @Value("${db.username}")
  private String DB_USERNAME;
  
  @Value("${db.initialSize}")
  private Integer INITIAL_SIZE;
  
  @Value("${db.maxActive}")
  private Integer MAX_ACTIVE;
  
  @Value("${db.minIdle}")
  private Integer MIN_IDLE; 
  
  @Value("${db.maxIdle}")
  private Integer MAX_IDLE;   
  
  @Value("${db.maxWait}")
  private Integer MAX_WAIT; 
  
  @Value("${db.removeAbandonedTimeout}")
  private Integer REMOVE_ABANDONED_TIMEOUT;   
   
  @Value("${db.show_sql}")
  private Boolean SHOW_SQL; 
  
  @Value("${test.moduleName}")
  private String MODULE_NAME;  
 
  
  @Bean(name = "dataSource")
  public DataSource dataSource() {
    PoolProperties poolProperties = new PoolProperties();
    poolProperties.setUrl(DB_URL);
    poolProperties.setDriverClassName(DB_DRIVER);
    poolProperties.setUsername(DB_USERNAME);
    poolProperties.setPassword(Cipher.decrypt(DB_PASSWORD));
    poolProperties.setTestWhileIdle(false);
    poolProperties.setTestOnBorrow(true);
    poolProperties.setValidationQuery("SELECT 1");
    poolProperties.setTestOnReturn(false);
    poolProperties.setValidationInterval(30000);
    poolProperties.setTimeBetweenEvictionRunsMillis(30000);
    poolProperties.setMaxActive(MAX_ACTIVE);
    poolProperties.setInitialSize(INITIAL_SIZE);
    poolProperties.setMinIdle(MIN_IDLE);
    poolProperties.setMaxIdle(MAX_IDLE);    
    poolProperties.setMaxWait(MAX_WAIT);
    poolProperties.setRemoveAbandonedTimeout(REMOVE_ABANDONED_TIMEOUT);
    poolProperties.setMinEvictableIdleTimeMillis(60000);
    poolProperties.setLogAbandoned(true);
    poolProperties.setRemoveAbandoned(true);
    poolProperties.setJdbcInterceptors(
      "org.apache.tomcat.jdbc.pool.interceptor.ConnectionState;"+
      "org.apache.tomcat.jdbc.pool.interceptor.StatementFinalizer");
    poolProperties.setInitSQL("SET application_name TO '" + MODULE_NAME +"'");
    DataSource dataSource = new DataSource();
    dataSource.setPoolProperties(poolProperties);
    return dataSource;
  }	


	/**
	 * Bean necesario para el correcto funcionamiento de AuditLog (NO DEBE CAMBIAR).
	 */
	@Bean
	public AutowireHelper autowireHelper() {
		return AutowireHelper.getInstance();
	}
	
	/**
	 * Bean que permite la declaracion de todos las entidades necesarias por el sistema.
	 */
	@Bean
	public EntityManagerFactory customEntityManagerFactory() {

		HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
		vendorAdapter.setGenerateDdl(true);
		vendorAdapter.setDatabasePlatform("com.ospinternational.sm.jsonb.common.JsonPostgreSQLDialect");
		vendorAdapter.setShowSql(SHOW_SQL);
		
		LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
		factory.setJpaVendorAdapter(vendorAdapter);
		factory.setPackagesToScan(new String[]{"com.ospinternational.sm"});
		factory.setDataSource(dataSource());
		factory.afterPropertiesSet();
		return factory.getObject();
	}

	/**
	 * Bean necesario para la declaracion del uso de SpringJpa (NO DEBE CAMBIAR).
	 */
	@Bean
	public PlatformTransactionManager customTransactionManager() {
		JpaTransactionManager txManager = new JpaTransactionManager();
		txManager.setEntityManagerFactory(customEntityManagerFactory());
		return txManager;
	}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:custom: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
