package com.ospinternational.sm.smpa.core.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import com.ospinternational.sm.core.config.common.SmBaseCoreConfig;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Configuracion Particular del reportes-core
 * @author OSP International
 *
 */
@Configuration
public class ReportesCoreConfig implements SmBaseCoreConfig {

	/** Codigo unico de la instancia del CORE */
	@Value("${core.coreName}")
	private String coreName;
	
	/** Si true significa que maneja mutitenant, es decir, utiliza account*/
	@Value("${core.multitenat_mode}")
	private Boolean multiTenantMode;
	
	/** Si true cambia tenant a SM. Se utiliza con profile nomultitenant */
	@Value("${core.tenantSmForced:false}")
	private Boolean tenantSmForced;		
	
	/** TenantId por defecto. Afecta tareas automaticas */
	@Value("${core.tenant_id:sm}")
	private String tenantId;		
	
	/** Indica si debe cargar datos de prueba */
	@Value("${core.loadTestData}")
	private Boolean loadTestData;	
	
	/** Core Habilitado para recibir peticiones. Por defecto inicia deshabilitado */
	private Boolean coreEnable = false;
	
	/** UserName para usuario del sistema */
	@Value("${core.systemUserName}")
	private String systemUserName;	
	
	/** User Id para usuario del sistema */
	@Value("${core.systemUserId:1}")
	private Long systemUserId = 1L;	
	
	/** Si true significa que maneja */
	@Value("${core.datarepo_enable:false}")
	private Boolean datarepoEnable;
	
	/** SLF4j */
	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	/** Indica la ruta donde se guardará los archivos CSV para poder exportar las OT */
	@Value("${repo.url_path_export_csv:/sm/files/reportes/smpautomotor/}")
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

	/**
	 * ********************************************************************************************
	 * Default functions
	 * ********************************************************************************************
	 */	
	
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("ReportesCoreConfig [")
				.append("coreName=").append(coreName)
				.append("coreEnable=").append(coreEnable)
				.append("loadTestData=").append(loadTestData)
				.append("]");
		return builder.toString();
	}
	
	private static final String CORE_PROPERTIES="/core.properties";
	
	/**
	 * @return Version del proyecto en pom.xml
	 */
	public String getCoreVersion(){
		String path = CORE_PROPERTIES;
	    InputStream stream = this.getClass().getResourceAsStream(path);
	    if (stream == null)
	        return "UNKNOWN";
	    Properties props = new Properties();
	    try {
	        props.load(stream);
	        stream.close();
	        return (String) props.get("core.version");
	    } catch (IOException e) {
	    	logger.error(String.format("Error en getCoreVersion:%s", e));
	    	return "UNKNOWN";
	    }
	}
	
	/**
	 * ********************************************************************************************
	 * Getter and setters
	 * ********************************************************************************************
	 */		

	/**
	 * 
	 * @return {@link ReportesCoreConfig#coreName}
	 */
	public String getCoreName() {
		return coreName;
	}
	
	/**
	 * 
	 * @param coreName {@link ReportesCoreConfig#coreName}
	 */
	public void setCoreName(String coreName) {
		this.coreName = coreName;
	}
	
	/**
	 * @return {@link ReportesCoreConfig#multiTenantMode}
	 */
	public Boolean getMultiTenantMode() {
		return multiTenantMode;
	}	
	
	/**
	 * @return {@link ReportesCoreConfig#datarepoEnable}
	 */
	public Boolean getDatarepoEnable() {
		return datarepoEnable;
	}	
  
	/**
	 * 
	 * @return {@link ReportesCoreConfig#coreEnable}
	 */
	public Boolean getCoreEnable() {
		return coreEnable;
	}

	/**
	 * 
	 * @param coreEnable {@link ReportesCoreConfig#coreEnable}
	 */
	public void setCoreEnable(Boolean coreEnable) {
		this.coreEnable = coreEnable;
	}

	/**
	 * @return {@link ReportesCoreConfig#loadTestData}
	 */
	public Boolean getLoadTestData() {
		return loadTestData;
	}

	/**
	 * @param loadTestData {@link ReportesCoreConfig#loadTestData}
	 */
	public void setLoadTestData(Boolean loadTestData) {
		this.loadTestData = loadTestData;
	}

	/**
	 * @return {@link ReportesCoreConfig#systemUserName}
	 */
	public String getSystemUserName() {
		return systemUserName;
	}

	/**
	 * @return {@link ReportesCoreConfig#systemUserId}
	 */
	public Long getSystemUserId() {
		return systemUserId;
	}	
	
	/**
	 * @return {@link ReportesCoreConfig#tenantSmForced}
	 */	
	public Boolean getTenantSmForced() {
		return tenantSmForced;
	}
	
	/**
	 * @return {@link ReportesCoreConfig#tenantId}
	 */	
	public String getTenantId() {
		return tenantId;
	}
	
	/**
	 * @param multiTenantMode {@link ReportesCoreConfig#multiTenantMode}
	 */	
	public void setMultiTenantMode(Boolean multiTenantMode) {
		this.multiTenantMode = multiTenantMode;
	}

	/**
	 * @param tenantSmForced {@link ReportesCoreConfig#tenantSmForced}
	 */
	public void setTenantSmForced(Boolean tenantSmForced) {
		this.tenantSmForced = tenantSmForced;
	}

	/**
	 * @param tenantId {@link ReportesCoreConfig#tenantId}
	 */
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * @param systemUserName {@link ReportesCoreConfig#systemUserName}
	 */
	public void setSystemUserName(String systemUserName) {
		this.systemUserName = systemUserName;
	}

	/**
	 * @param systemUserId {@link ReportesCoreConfig#systemUserId}
	 */
	public void setSystemUserId(Long systemUserId) {
		this.systemUserId = systemUserId;
	}

	/**
	 * @param datarepoEnable {@link ReportesCoreConfig#datarepoEnable}
	 */
	public void setDatarepoEnable(Boolean datarepoEnable) {
		this.datarepoEnable = datarepoEnable;
	}

}
