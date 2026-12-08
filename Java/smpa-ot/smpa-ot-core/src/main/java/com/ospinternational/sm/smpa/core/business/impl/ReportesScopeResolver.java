package com.ospinternational.sm.smpa.core.business.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.api.data.list.SmPagination;
import com.ospinternational.sm.api.parameter.ListPageParameter;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.smpa.api.client.seguridad.SeguridadClient;
import com.ospinternational.sm.smpa.api.data.seguridad.SmpasegUsuarioApi;
import com.ospinternational.sm.smpa.api.defaults.enums.seguridad.FilterSeguridadApi;
import com.ospinternational.sm.smpa.core.config.UserIdentityContext;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotEntidad;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTaller;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotEntidadRepository;
import com.ospinternational.sm.smpa.service.repository.ot.SmpaotTallerRepository;

/**
 * R-02: resuelve el alcance organizacional (entidad/taller) del usuario autenticado
 * para acotar el dashboard de reportes. Aislado del OtCoreBusiness para permitir
 * despliegue quirurgico del endpoint getReportesDashboard. Fail-open (devuelve null
 * = sin restriccion) ante cualquier error, igual que la logica original.
 */
@Component
public class ReportesScopeResolver {

	private static final Logger logger = LoggerFactory.getLogger(ReportesScopeResolver.class);

	@Autowired
	private SeguridadClient seguridadClient;

	@Autowired
	private SmpaotEntidadRepository entidadRepository;

	@Autowired
	private SmpaotTallerRepository tallerRepository;

	public Long[] resolve(SmBaseParameter parameter) {
		try {
			String username = UserIdentityContext.getUsername();
			if (username == null || username.isEmpty()) {
				return null;
			}
			List<FilterItem> q = new ArrayList<>();
			q.add(FindEntriesUtil.getFilterItemString(FilterSeguridadApi.FIELD_EMAIL, username, FilterConditionStringEnum.FIRST_EQUAL));
			ListPageParameter up = new ListPageParameter(new SmPagination(0, 5, 0), q, parameter.getHeader());
			List<SmpasegUsuarioApi> us = seguridadClient.findEntriesUsuario(up);
			if (us == null || us.isEmpty() || us.get(0).getOrganizacion() == null
					|| us.get(0).getOrganizacion().getCategoria() == null) {
				return null;
			}
			String cat = us.get(0).getOrganizacion().getCategoria().name();
			String codigo = us.get(0).getOrganizacion().getCodigo();
			if ("TALLER".equals(cat)) {
				SmpaotTaller t = tallerRepository.findByCodigo(codigo);
				if (t == null || t.getId() == null) { return null; }
				return new Long[]{null, t.getId()};
			} else if ("ENTIDAD".equals(cat)) {
				SmpaotEntidad e = entidadRepository.findByCodigo(codigo);
				if (e == null || e.getId() == null) { return null; }
				return new Long[]{e.getId(), null};
			}
			return null;
		} catch (Exception ex) {
			if (logger.isWarnEnabled()) {
				logger.warn("R-02 scope reportes: no se pudo resolver organizacion (fail-open): {}", ex.getClass().getSimpleName());
			}
			return null;
		}
	}
}
