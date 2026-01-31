package com.ospinternational.sm.smpa.core.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Profile;

@ConfigurationProperties
@Profile({ "local", "docker" })
public class RoutesConfiguration {
	//*********************************
	// tenantId
	//*********************************	
	
	@Value("${api.tenant.sm:sm}")
	private String tenantSm = "sm";		
	
	@Value("${api.tenant.esu:esu}")
	private String tenantEsu = "esu";	
	
	@Value("${api.tenant.app1:app1}")
	private String tenantApp1 = "app1";	
	
	@Value("${api.tenant.app2:app2}")
	private String tenantApp2 = "app2";	
	
	@Value("${api.tenant.app3:app3}")
	private String tenantApp3 = "app3";	
	
	//*********************************
	// Core seguridad
	//*********************************		
	
	@Value("${api.core.url.seguridad}")
	private String seguridadUrl;
	
	@Value("${api.core.user.seguridad}")
    private String seguridadUser;
	
	@Value("${api.core.pwd.seguridad}")
    private String seguridadPwd;	
	
	//*********************************
	// Core parametros
	//*********************************		
	
	@Value("${api.core.url.parametros}")
	private String parametrosUrl;
	
	@Value("${api.core.user.parametros}")
    private String parametrosUser;
	
	@Value("${api.core.pwd.parametros}")
    private String parametrosPwd;	
	
	//*********************************
	// Core media
	//*********************************		
	
	@Value("${api.core.url.media}")
	private String mediaUrl;
	
	@Value("${api.core.user.media}")
    private String mediaUser;
	
	@Value("${api.core.pwd.media}")
    private String mediaPwd;		
	
	//*********************************
	// Core entidades
	//*********************************		
	
	@Value("${api.core.url.entidades}")
	private String entidadesUrl;
	
	@Value("${api.core.user.entidades}")
    private String entidadesUser;
	
	@Value("${api.core.pwd.entidades}")
    private String entidadesPwd;
	
	//*********************************
	// Core repuestos
	//*********************************		
	
	@Value("${api.core.url.repuestos}")
	private String repuestosUrl;
	
	@Value("${api.core.user.repuestos}")
    private String repuestosUser;
	
	@Value("${api.core.pwd.repuestos}")
    private String repuestosPwd;	
	
	//*********************************
	// Core OT
	//*********************************		
	
	@Value("${api.core.url.ot}")
	private String otUrl;
	
	@Value("${api.core.user.ot}")
    private String otUser;
	
	@Value("${api.core.pwd.ot}")
    private String otPwd;
	
	//*********************************
	// Core repuestos
	//*********************************		
	
	@Value("${api.core.url.reportes}")
	private String reportesUrl;
	
	@Value("${api.core.user.reportes}")
    private String reportesUser;
	
	@Value("${api.core.pwd.reportes}")
    private String reportesPwd;	
	
	//*********************************
	// Core pyserver
	//*********************************		
    
	@Value("${api.core.url.pyserver}")
	private String pyserverUrl;
	
	@Value("${api.core.user.pyserver}")
    private String pyserverUser;
	
	@Value("${api.core.pwd.pyserver}")
    private String pyserverPwd;

	public String getTenantEsu() {
		return tenantEsu;
	}  		
	public String getTenantApp1() {
		return tenantApp1;
	}
	public String getTenantApp2() {
		return tenantApp2;
	}
	public String getTenantApp3() {
		return tenantApp3;
	}   

	public String getTenantSm() {
		return tenantSm;
	}

	public String getSeguridadUrl() {
		return seguridadUrl;
	}

	public String getSeguridadUser() {
		return seguridadUser;
	}

	public String getSeguridadPwd() {
		return seguridadPwd;
	}

	public String getPyserverUrl() {
		return pyserverUrl;
	}

	public String getPyserverUser() {
		return pyserverUser;
	}

	public String getPyserverPwd() {
		return pyserverPwd;
	}

	public String getEntidadesUrl() {
		return entidadesUrl;
	}

	public String getEntidadesUser() {
		return entidadesUser;
	}

	public String getEntidadesPwd() {
		return entidadesPwd;
	}

	public String getRepuestosUrl() {
		return repuestosUrl;
	}

	public String getRepuestosUser() {
		return repuestosUser;
	}

	public String getRepuestosPwd() {
		return repuestosPwd;
	}

	public String getParametrosUrl() {
		return parametrosUrl;
	}

	public String getParametrosUser() {
		return parametrosUser;
	}

	public String getParametrosPwd() {
		return parametrosPwd;
	}

	public String getMediaUrl() {
		return mediaUrl;
	}

	public String getMediaUser() {
		return mediaUser;
	}

	public String getMediaPwd() {
		return mediaPwd;
	}

	public String getOtUrl() {
		return otUrl;
	}

	public String getOtUser() {
		return otUser;
	}

	public String getOtPwd() {
		return otPwd;
	}

	public String getReportesUrl() {
		return reportesUrl;
	}

	public String getReportesUser() {
		return reportesUser;
	}

	public String getReportesPwd() {
		return reportesPwd;
	}
}
