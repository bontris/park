package com.ospinternational.sm.smpa.core.test;

import java.util.concurrent.Executor;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.task.SyncTaskExecutor;
import org.springframework.core.task.TaskExecutor;

import org.springframework.beans.factory.annotation.Value;
import com.ospinternational.sm.util.cipher.Cipher;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.apache.tomcat.jdbc.pool.DataSource;
import org.apache.tomcat.jdbc.pool.PoolProperties;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.JpaTransactionManager;
import javax.persistence.EntityManagerFactory;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@EnableAutoConfiguration
@ComponentScan(basePackages = { "com.ospinternational.sm" })
@PropertySource("classpath:/core-test.properties")
@Configuration
public class TestContextConfiguration {
	
	//Reemplaza el taskExecutor para deshabilitar los metodos Async
	@Bean
	@Primary
	public TaskExecutor asyncExecutor() {
	    return new SyncTaskExecutor();
	}
	
	//******************************************************************
	// Configuracion DB
	//******************************************************************
	
	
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
		poolProperties.setJdbcInterceptors("org.apache.tomcat.jdbc.pool.interceptor.ConnectionState;"
				+ "org.apache.tomcat.jdbc.pool.interceptor.StatementFinalizer");
		poolProperties.setInitSQL("SET application_name TO 'test'");
		DataSource dataSource = new DataSource();
		dataSource.setPoolProperties(poolProperties);
		return dataSource;
	}

	@Bean
	public EntityManagerFactory customEntityManagerFactory() {

		HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
		vendorAdapter.setGenerateDdl(true);
		vendorAdapter.setDatabasePlatform("com.ospinternational.sm.jsonb.common.JsonPostgreSQLDialect");
		vendorAdapter.setShowSql(SHOW_SQL);

		LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
		factory.setJpaVendorAdapter(vendorAdapter);
		factory.setPackagesToScan(new String[] { "com.ospinternational.sm" });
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
