package com.ospinternational.sm.smpa.core.config;

import java.util.Map;

import org.springframework.boot.web.servlet.error.DefaultErrorAttributes;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.WebRequest;

/**
 * R-09 (seguridad): respuesta de error genérica. Evita exponer traza, nombres de clase
 * y mensajes internos de excepción en las respuestas de error de Spring (SEG-05).
 */
@Component
public class SafeErrorAttributes extends DefaultErrorAttributes {

	@Override
	public Map<String, Object> getErrorAttributes(WebRequest webRequest, boolean includeStackTrace) {
		Map<String, Object> attrs = super.getErrorAttributes(webRequest, false);
		attrs.remove("exception");
		attrs.remove("trace");
		attrs.remove("errors");
		attrs.put("message", "Solicitud no válida");
		return attrs;
	}
}
