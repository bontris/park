package com.ospinternational.sm.smpa.core.config;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ospinternational.sm.core.config.security.token.JwtService;

/**
 * R-01 (SEG-10): exige un JWT de usuario valido para el trafico que entra por el gateway.
 *
 * Contexto: el gateway reemplaza el header "Authorization" por el Basic de servicio y
 * reenvia el JWT del usuario en el header "Authenticate". El filtro de la libreria comun
 * solo valida el Basic, por lo que /api/v1/** respondia sin token de usuario valido.
 *
 * Este filtro valida el JWT del header "Authenticate" (firma + vigencia) reutilizando el
 * bean JwtService de la libreria. Solo lo exige cuando la peticion trae el marcador que
 * agrega el gateway (trafico de usuario); las llamadas internas core->core (Basic, sin
 * marcador) pasan sin cambios para no romper la comunicacion entre microservicios.
 */
@Component
@Order(Ordered.LOWEST_PRECEDENCE - 20)
public class AuthenticateTokenFilter extends OncePerRequestFilter {

	private static final Logger logger = LoggerFactory.getLogger(AuthenticateTokenFilter.class);

	/** Marcador que agrega el gateway a todo trafico de usuario. */
	public static final String GW_MARKER = "X-Smpa-Gw";
	/** Header donde el front/gateway transportan el JWT del usuario. */
	public static final String USER_TOKEN_HEADER = "Authenticate";

	@Autowired
	private ApplicationContext applicationContext;

	private volatile JwtService jwtService;

	private JwtService jwtService() {
		JwtService local = this.jwtService;
		if (local == null) {
			synchronized (this) {
				local = this.jwtService;
				if (local == null) {
					local = applicationContext.getBean(JwtService.class);
					this.jwtService = local;
				}
			}
		}
		return local;
	}

	private boolean isOpenPath(String uri) {
		if (uri == null) {
			return false;
		}
		// Endpoints pre-autenticacion (login, refresh y flujo de recuperacion de clave)
		// y rutas de infraestructura. No exigen JWT de usuario; cada uno valida su propio
		// token/credencial cuando corresponde.
		return uri.equals("/tokauth")
				|| uri.equals("/refreshtoken")
				|| uri.equals("/autenticacion")
				|| uri.equals("/resetPassword")
				|| uri.equals("/validarToken")
				|| uri.equals("/cambiarPassword")
				|| uri.equals("/error")
				|| uri.startsWith("/public")
				|| uri.startsWith("/smmng");
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {

		String uri = request.getRequestURI();

		// Preflight y rutas abiertas: no se exige token de usuario.
		if ("OPTIONS".equalsIgnoreCase(request.getMethod()) || isOpenPath(uri)) {
			chain.doFilter(request, response);
			return;
		}

		// Solo se exige el JWT de usuario al trafico que entra por el gateway.
		// Las llamadas internas core->core (Basic, sin marcador) continuan sin cambios.
		if (!"1".equals(request.getHeader(GW_MARKER))) {
			chain.doFilter(request, response);
			return;
		}

		String header = request.getHeader(USER_TOKEN_HEADER);
		String token = null;
		if (header != null && header.length() > 7 && header.regionMatches(true, 0, "Bearer ", 0, 7)) {
			token = header.substring(7).trim();
		}

		if (token == null || token.isEmpty()) {
			deny(response);
			return;
		}

		try {
			jwtService().validateToken(token);
		} catch (Exception e) {
			if (logger.isInfoEnabled()) {
				logger.info("R-01 token de usuario rechazado en {}: {}", uri, e.getClass().getSimpleName());
			}
			deny(response);
			return;
		}

		// R-02/R-04: publica la identidad del usuario (del token ya validado) para el scoping server-side.
		UserIdentityContext.setUsername(jwtService().getUsernameFromToken(token));
		try {
			chain.doFilter(request, response);
		} finally {
			UserIdentityContext.clear();
		}
	}

	private void deny(HttpServletResponse response) throws IOException {
		if (response.isCommitted()) {
			return;
		}
		response.reset();
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.setContentType("application/json;charset=UTF-8");
		response.getWriter().write(
				"{\"response\":\"ERROR\",\"errorCode\":\"UNAUTHORIZED\",\"errordescription\":\"Token de usuario requerido o invalido\"}");
		response.getWriter().flush();
	}
}
