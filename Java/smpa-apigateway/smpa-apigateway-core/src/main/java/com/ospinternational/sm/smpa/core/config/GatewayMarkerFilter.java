package com.ospinternational.sm.smpa.core.config;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

/**
 * R-01 (SEG-10): marca todo el trafico que sale del gateway con un header fijo
 * ("X-Smpa-Gw: 1"). Los cores exigen JWT de usuario solo cuando este marcador esta
 * presente (trafico de usuario). Las llamadas internas core->core no lo llevan y por
 * tanto no se ven afectadas. Se reemplaza cualquier valor entrante para que el cliente
 * no pueda falsificarlo.
 */
@Component
public class GatewayMarkerFilter implements GlobalFilter, Ordered {

	public static final String GW_MARKER = "X-Smpa-Gw";

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		ServerHttpRequest request = exchange.getRequest().mutate()
				.headers(h -> h.set(GW_MARKER, "1"))
				.build();
		return chain.filter(exchange.mutate().request(request).build());
	}

	@Override
	public int getOrder() {
		return -1;
	}
}
