package com.ospinternational.sm.smpa;

import reactor.core.publisher.Mono;

import org.apache.commons.codec.binary.Base64;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ospinternational.sm.smpa.core.config.RoutesConfiguration;

// tag::code[]
@SpringBootApplication
@EnableConfigurationProperties(RoutesConfiguration.class)
@RestController
public class ApigatewayCoreMain {

	public static void main(String[] args) {
		SpringApplication.run(ApigatewayCoreMain.class, args);
	}

	// tag::route-locator[]
	@Bean
	public RouteLocator myRoutes(RouteLocatorBuilder builder, RoutesConfiguration uriConfiguration) {

		return builder.routes()
        	//****************************************************************************************	
        	// seguridad	
            //****************************************************************************************          		
            .route(p -> p
                    .path("/api/v2/seg/**")
                    .filters(f -> f.rewritePath("/api/v2/seg/(?<method>.*)", "/${method}")
                    				.removeRequestHeader("Authorization")
                    				.addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getSeguridadUser(), uriConfiguration.getSeguridadPwd()))
                    				.addRequestHeader("tenantId", uriConfiguration.getTenantSm()))
                        .uri(uriConfiguration.getSeguridadUrl()))  
                
            .route(p -> p
                    .path("/api/v1/seg/**")
                    .filters(f -> f.rewritePath("/api/v1/seg/(?<method>.*)", "/${method}")
                    				.removeRequestHeader("Authorization")
                    				.addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getSeguridadUser(), uriConfiguration.getSeguridadPwd()))
                    				.addRequestHeader("tenantId", uriConfiguration.getTenantSm()))
                        .uri(uriConfiguration.getSeguridadUrl())) 
            
        	//****************************************************************************************	
        	// parametros	
            //****************************************************************************************          		               
            .route(p -> p
                    .path("/api/v1/par/**")
                    .filters(f -> f.rewritePath("/api/v1/par/(?<method>.*)", "/${method}")
					               .removeRequestHeader("Authorization")
                    			   .addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getParametrosUser(), uriConfiguration.getParametrosPwd()))
                    			   .addRequestHeader("tenantId", uriConfiguration.getTenantSm())
                    		)
                    .uri(uriConfiguration.getParametrosUrl()))  
            
        	//****************************************************************************************	
        	// media	
            //****************************************************************************************          		               
            .route(p -> p
                    .path("/api/v1/media/**")
                    .filters(f -> f.rewritePath("/api/v1/media/(?<method>.*)", "/${method}")
					               .removeRequestHeader("Authorization")
                    			   .addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getMediaUser(), uriConfiguration.getMediaPwd()))
                    			   .addRequestHeader("tenantId", uriConfiguration.getTenantSm())
                    		)
                    .uri(uriConfiguration.getMediaUrl())) 
            
            //Ruta para archivos sin autenticacion. Solo funciona para tenant SM
            .route(p -> p
                    .path("/api/v1/storage/**")
                    .filters(f -> f.rewritePath("/api/v1/storage/(?<method>.*)", "/public/descargaArchivoPublico/${method}")
								   .removeRequestHeader("Authorization")
                    			   .addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getMediaUser(), uriConfiguration.getMediaPwd()))
                    			   .addRequestHeader("tenantId", uriConfiguration.getTenantSm())
                    		//.addRequestHeader("tenantId", uriConfiguration.getTenantSm())
                    		)
                    .uri(uriConfiguration.getMediaUrl()))            

        	//****************************************************************************************	
        	// entidades	
            //****************************************************************************************          	              
            .route(p -> p
                    .path("/api/v1/ent/**")
                    .filters(f -> f.rewritePath("/api/v1/ent/(?<method>.*)", "/${method}")
								   .removeRequestHeader("Authorization")
                    			   .addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getEntidadesUser(), uriConfiguration.getEntidadesPwd()))
                    			   .addRequestHeader("tenantId", uriConfiguration.getTenantSm())
                    		)
                    .uri(uriConfiguration.getEntidadesUrl()))  
            
        	//****************************************************************************************	
        	// repuestos	
            //****************************************************************************************          		               
            .route(p -> p
                    .path("/api/v1/rep/**")
                    .filters(f -> f.rewritePath("/api/v1/rep/(?<method>.*)", "/${method}")
					               .removeRequestHeader("Authorization")
                    			   .addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getRepuestosUser(), uriConfiguration.getRepuestosPwd()))
                    			   .addRequestHeader("tenantId", uriConfiguration.getTenantSm())
                    		)
                    .uri(uriConfiguration.getRepuestosUrl()))  
            
        	//****************************************************************************************	
        	// ot	
            //****************************************************************************************          		               
            .route(p -> p
                    .path("/api/v1/ot/**")
                    .filters(f -> f.rewritePath("/api/v1/ot/(?<method>.*)", "/${method}")
					               .removeRequestHeader("Authorization")
                    			   .addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getOtUser(), uriConfiguration.getOtPwd()))
								   .addRequestHeader("tenantId", uriConfiguration.getTenantSm())
                    		)
                    .uri(uriConfiguration.getOtUrl()))  
            
        	//****************************************************************************************	
        	// reportes	
            //****************************************************************************************     
            .route(p -> p
                    .path("/api/v2/repo/**")
                    .filters(f -> f.rewritePath("/api/v2/repo/(?<method>.*)", "/${method}")
                    				.removeRequestHeader("Authorization")
                    				.addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getReportesUser(), uriConfiguration.getReportesPwd()))
                    				.addRequestHeader("tenantId", uriConfiguration.getTenantSm()))
                        .uri(uriConfiguration.getReportesUrl()))  
            
            .route(p -> p
                    .path("/api/v1/repo/**")
                    .filters(f -> f.rewritePath("/api/v1/repo/(?<method>.*)", "/${method}")
								   .removeRequestHeader("Authorization")
                    			   .addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getReportesUser(), uriConfiguration.getReportesPwd()))
                    			   .addRequestHeader("tenantId", uriConfiguration.getTenantSm())
                    		)
                    .uri(uriConfiguration.getReportesUrl()))              
 
                       
 
            
        	//****************************************************************************************	
        	// archiver	
            //**************************************************************************************** 
            
            //NO FUNCIONA CON MULTITENANT!!!!!   PARA QUE ESTA FUNCIONE SE DEBE HACER CAMBIO EN ARCHIVER!!!!! Requiere TenantId EN HEADER
//            .route(p -> p
//                    .path("/api/v1/files/**") // RUTA PARA ARCHIVOS PUBLICOS. NO TIENE AUTENTICACION
//                    .filters(f -> f.rewritePath("/api/v1/files/(?<method>.*)", "/public/downloadPublicFile/${method}")
//                    				//.removeRequestHeader("Authorization")
//                    				//.addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getArchiverUser(), uriConfiguration.getArchiverPwd()))
//                    				//.addRequestHeader("tenantId", uriConfiguration.getTenantSmosp())
//                    				)
//                    .uri(uriConfiguration.getArchiverUrl()))  
//            
//            //ESTA RUTA NO REQUIERE QUE VENGA EL PARAMETRO tenantId
//            .route(p -> p
//                    .path("/api/v1/smosp/files/**") // RUTA PARA ARCHIVOS PUBLICOS. NO TIENE AUTENTICACION
//                    .filters(f -> f.rewritePath("/api/v1/smosp/files/(?<method>.*)", "/public/downloadPublicFile/${method}?tenantId="+uriConfiguration.getTenantSmosp())
//                    				//.removeRequestHeader("Authorization")
//                    				//.addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getArchiverUser(), uriConfiguration.getArchiverPwd()))
//                    				.addRequestHeader("tenantId", uriConfiguration.getTenantSmosp())
//                    				)
//                    .uri(uriConfiguration.getArchiverUrl()))                 
//                       
//            
//            .route(p -> p
//                    .path("/api/v2/archiver/smosp/**")
//                    .filters(f -> f.rewritePath("/api/v2/archiver/smosp/(?<method>.*)", "/${method}")
//                    				.removeRequestHeader("Authorization")
//                    				.addRequestHeader("Authorization", createHttpHeaderAuth(uriConfiguration.getArchiverUser(), uriConfiguration.getArchiverPwd()))
//                    				.addRequestHeader("tenantId", uriConfiguration.getTenantSmosp())
//                    				)
//                    .uri(uriConfiguration.getArchiverUrl()))  
            
            
            
        	//****************************************************************************************	
        	// parameter	
            //****************************************************************************************           
            
        
            
        	//****************************************************************************************	
        	// 	
            //****************************************************************************************            
            
//            .route(p -> p
//                .host("*.hystrix.com")
//                .filters(f -> f
//                    .hystrix(config -> config
//                        .setName("mycmd")
//                        .setFallbackUri("forward:/fallback")))
//                .uri(httpUri))
            .build();
	}
	// end::route-locator[]

	// tag::fallback[]
	@RequestMapping("/fallback")
	public Mono<String> fallback() {
		return Mono.just("fallback");
	}
	// end::fallback[]

	private String createHttpHeaderAuth(String username, String password) {
		String plainCreds = username+":"+password;
		byte[] plainCredsBytes = plainCreds.getBytes();
		byte[] base64CredsBytes = Base64.encodeBase64(plainCredsBytes);
		String base64Creds = new String(base64CredsBytes);       
        String headerAuth = "Basic " + base64Creds;
        return headerAuth;
	}
}

// end::uri-configuration[]
// end::code[]