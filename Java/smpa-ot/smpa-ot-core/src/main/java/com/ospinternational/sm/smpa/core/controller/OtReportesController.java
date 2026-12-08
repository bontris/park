package com.ospinternational.sm.smpa.core.controller;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ospinternational.sm.api.response.DataResponse;
import com.ospinternational.sm.api.util.ResponseValues;
import com.ospinternational.sm.core.business.common.SmCoreSecurityBusiness;
import com.ospinternational.sm.core.controller.common.SmBaseController;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.exception.codes.SmExceptionCodes;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotReportesDashboardDto;
import com.ospinternational.sm.smpa.api.parameter.ot.ReportesDashboardParameter;
import com.ospinternational.sm.smpa.core.business.impl.ReportesScopeResolver;
import com.ospinternational.sm.smpa.core.config.OtCoreConfig;

/**
 * Dashboard de reportes (reemplazo del visor Looker): agregados de OTs y presupuestos.
 * Controller dedicado y autocontenido (consultas nativas via EntityManager) para permitir
 * desplegar el endpoint getReportesDashboard sin tocar OtController ni el OtCoreBusiness.
 * El mapeo /getReportesDashboard coincide con el reescrito del apigateway (/api/v1/ot/**).
 */
@RestController
public class OtReportesController extends SmBaseController {

	@Autowired
	private OtCoreConfig otCoreConfig;

	@Autowired
	private SmCoreSecurityBusiness smCoreSecurityBusiness;

	@Autowired
	private ReportesScopeResolver reportesScopeResolver;

	@PersistenceContext(unitName = "customEntityManagerFactory")
	private EntityManager entityManager;

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping(value = "/getReportesDashboard")
	public DataResponse<SmpaotReportesDashboardDto> getReportesDashboard(@RequestBody ReportesDashboardParameter parameter) {
		logger.info("getReportesDashboard:");
		try {
			validateParameterHeader(parameter, otCoreConfig);
			checkCoreEnabled();
			smCoreSecurityBusiness.checkSecurity(otCoreConfig.getCoreName(), "getReportesDashboard", parameter);
			Long[] scopeOrg = reportesScopeResolver.resolve(parameter);
			if (scopeOrg != null) { parameter.setEntidadId(scopeOrg[0]); parameter.setTallerId(scopeOrg[1]); }
			if (parameter.getFechaDesde() != null && parameter.getFechaHasta() != null
					&& parameter.getFechaHasta().before(parameter.getFechaDesde())) {
				throw new SmException(SmExceptionCodes.INTERNAL_ERROR, "Rango de fechas inválido: fechaHasta anterior a fechaDesde");
			}
			return new DataResponse(armarReportesDashboard(parameter), ResponseValues.OK.getCode(), null, null, parameter.getHeader().getApiTraceId());
		} catch (SmException e) {
			logger.warn(String.format(SM_EXCEPTION_STR, parameter, e));
			return new DataResponse(null, ResponseValues.ERROR.getCode(), e.getSmExceptionCode().getCode(), e.getDetail(), parameter.getHeader().getApiTraceId());
		} catch (Exception e) {
			logger.error(String.format(EXCEPTION_STR, parameter), e);
			return new DataResponse(null, ResponseValues.EXCEPTION.getCode(), SmExceptionCodes.INTERNAL_ERROR.getCode(), e.getMessage(), parameter.getHeader().getApiTraceId());
		}
	}

	private SmpaotReportesDashboardDto armarReportesDashboard(ReportesDashboardParameter p) {
		SmpaotReportesDashboardDto dto = new SmpaotReportesDashboardDto();

		String from = " FROM sm.smpaot_ordentrabajo ot"
				+ " LEFT JOIN sm.smpaot_contrato c ON c.n_id = ot.n_contrato_id"
				+ " LEFT JOIN sm.smpaot_entidad ent ON ent.n_id = ot.n_entidad_id ";
		List<Object[]> params = new ArrayList<>();
		String where = buildWhereDashboard(p, params);

		String contrato = "COALESCE(NULLIF(TRIM(c.s_codigo), ''), 'SIN CONTRATO')";
		String entidad = "COALESCE(ent.s_nombre, 'SIN ENTIDAD')";
		String clase = "COALESCE(NULLIF(ot.s_clasevehiculo, ''), 'SIN_CLASE')";
		String cotizado = "COALESCE(SUM(ot.n_totalcotizado), 0)";
		String facturado = "COALESCE(SUM(CASE WHEN ot.e_estado = 'FACTURADA' THEN ot.n_totalcotizado END), 0)";
		String ejecutado = "COALESCE(SUM(CASE WHEN ot.e_estado IN ('FACTURADA','CERRADA') THEN ot.n_totalcotizado END), 0)";

		// Hibernate exige alias únicos por columna en consultas nativas (auto-discovery)
		Object[] tot = (Object[]) queryDashboard("SELECT COUNT(*) AS c1, " + cotizado + " AS c2, " + facturado + " AS c3, COUNT(DISTINCT ot.s_placa) AS c4" + from + where, params).get(0);
		dto.totalOts = toLong(tot[0]);
		dto.totalCotizado = toDouble(tot[1]);
		dto.totalFacturado = toDouble(tot[2]);
		dto.totalVehiculos = toLong(tot[3]);

		for (Object[] r : queryDashboard("SELECT " + contrato + " AS c1, ot.e_estado AS c2, COUNT(*) AS c3, " + cotizado + " AS c4" + from + where + " GROUP BY 1, 2 ORDER BY 4 DESC", params)) {
			dto.porContratoEstado.add(new SmpaotReportesDashboardDto.Fila(toStr(r[0]), toStr(r[1]), null, null, toLong(r[2]), toDouble(r[3]), null, null));
		}
		for (Object[] r : queryDashboard("SELECT " + contrato + " AS c1, COUNT(*) AS c2, " + cotizado + " AS c3, " + facturado + " AS c4" + from + where + " GROUP BY 1 ORDER BY 3 DESC", params)) {
			dto.porContrato.add(new SmpaotReportesDashboardDto.Fila(toStr(r[0]), null, null, null, toLong(r[1]), toDouble(r[2]), toDouble(r[3]), null));
		}
		for (Object[] r : queryDashboard("SELECT ot.e_estado AS c1, COUNT(*) AS c2, " + cotizado + " AS c3" + from + where + " GROUP BY 1 ORDER BY 2 DESC", params)) {
			dto.porEstado.add(new SmpaotReportesDashboardDto.Fila(toStr(r[0]), null, null, null, toLong(r[1]), toDouble(r[2]), null, null));
		}
		for (Object[] r : queryDashboard("SELECT " + clase + " AS c1, COUNT(*) AS c2, " + cotizado + " AS c3" + from + where + " GROUP BY 1 ORDER BY 2 DESC", params)) {
			dto.porClaseVehiculo.add(new SmpaotReportesDashboardDto.Fila(toStr(r[0]), null, null, null, toLong(r[1]), toDouble(r[2]), null, null));
		}
		for (Object[] r : queryDashboard("SELECT to_char(date_trunc('month', ot.d_creacion), 'YYYY-MM') AS c1, COUNT(*) AS c2, " + cotizado + " AS c3, " + facturado + " AS c4" + from + where + " GROUP BY 1 ORDER BY 1", params)) {
			dto.porMes.add(new SmpaotReportesDashboardDto.Fila(toStr(r[0]), null, null, null, toLong(r[1]), toDouble(r[2]), toDouble(r[3]), null));
		}
		for (Object[] r : queryDashboard("SELECT " + entidad + " AS c1, COUNT(*) AS c2, " + cotizado + " AS c3, " + ejecutado + " AS c4" + from + where + " GROUP BY 1 ORDER BY 3 DESC", params)) {
			dto.porEntidad.add(new SmpaotReportesDashboardDto.Fila(toStr(r[0]), null, null, null, toLong(r[1]), toDouble(r[2]), toDouble(r[3]), null));
		}
		for (Object[] r : queryDashboard("SELECT ot.e_estado AS c1, " + clase + " AS c2, " + contrato + " AS c3, " + entidad + " AS c4, COUNT(*) AS c5, " + cotizado + " AS c6" + from + where + " GROUP BY 1, 2, 3, 4 ORDER BY 6 DESC", params)) {
			dto.detalle.add(new SmpaotReportesDashboardDto.Fila(toStr(r[0]), toStr(r[1]), toStr(r[2]), toStr(r[3]), toLong(r[4]), toDouble(r[5]), null, null));
		}

		// Presupuesto: el global de la entidad es categoria ENTIDAD (sin taller); con taller se usa la pareja TALLER_ENTIDAD
		List<Object[]> paramsPre = new ArrayList<>();
		StringBuilder sqlPre = new StringBuilder("SELECT COALESCE(pe.s_nombre, 'SIN ENTIDAD') AS c1, COALESCE(NULLIF(TRIM(pc.s_codigo), ''), 'SIN CONTRATO') AS c2,")
			.append(" COALESCE(SUM(pr.n_valorpresupuesto), 0) AS c3, COALESCE(SUM(pr.n_valorreservado), 0) AS c4, COALESCE(SUM(pr.n_valorcerrado), 0) AS c5")
			.append(" FROM sm.smpaot_presupuesto pr")
			.append(" LEFT JOIN sm.smpaot_entidad pe ON pe.n_id = pr.n_entidad_id")
			.append(" LEFT JOIN sm.smpaot_contrato pc ON pc.n_id = pr.n_contrato_id")
			.append(" WHERE pr.b_deleted = false AND pr.e_estado = 'ACTIVO' AND pr.e_categoria = :cat ");
		paramsPre.add(new Object[]{"cat", p.getTallerId() == null ? "ENTIDAD" : "TALLER_ENTIDAD"});
		if (p.getTallerId() != null) {
			sqlPre.append("AND pr.n_taller_id = :tid ");
			paramsPre.add(new Object[]{"tid", p.getTallerId()});
		}
		if (p.getEntidadId() != null) {
			sqlPre.append("AND pr.n_entidad_id = :eid ");
			paramsPre.add(new Object[]{"eid", p.getEntidadId()});
		}
		if (p.getContratoId() != null) {
			sqlPre.append("AND pr.n_contrato_id = :cid ");
			paramsPre.add(new Object[]{"cid", p.getContratoId()});
		}
		sqlPre.append("GROUP BY 1, 2 ORDER BY 3 DESC");
		for (Object[] r : queryDashboard(sqlPre.toString(), paramsPre)) {
			SmpaotReportesDashboardDto.Fila f = new SmpaotReportesDashboardDto.Fila(toStr(r[0]), toStr(r[1]), null, null, null, toDouble(r[2]), toDouble(r[3]), toDouble(r[4]));
			dto.presupuestoPorEntidad.add(f);
			dto.presupuestoAsignado += f.valor;
			dto.presupuestoReservado += f.valor2;
			dto.presupuestoEjecutado += f.valor3;
		}
		return dto;
	}

	private String buildWhereDashboard(ReportesDashboardParameter p, List<Object[]> paramsList) {
		StringBuilder w = new StringBuilder("WHERE 1 = 1 ");
		if (p.getFechaDesde() != null) {
			w.append("AND ot.d_creacion >= :fdesde ");
			paramsList.add(new Object[]{"fdesde", new Timestamp(p.getFechaDesde().getTime())});
		}
		if (p.getFechaHasta() != null) {
			w.append("AND ot.d_creacion <= :fhasta ");
			paramsList.add(new Object[]{"fhasta", new Timestamp(p.getFechaHasta().getTime())});
		}
		if (p.getEstados() != null && !p.getEstados().isEmpty()) {
			w.append("AND ot.e_estado IN (:estados) ");
			paramsList.add(new Object[]{"estados", p.getEstados()});
		}
		if (p.getContratoId() != null) {
			w.append("AND ot.n_contrato_id = :cid ");
			paramsList.add(new Object[]{"cid", p.getContratoId()});
		}
		if (p.getEntidadId() != null) {
			w.append("AND ot.n_entidad_id = :eid ");
			paramsList.add(new Object[]{"eid", p.getEntidadId()});
		}
		if (p.getTallerId() != null) {
			w.append("AND ot.n_taller_id = :tid ");
			paramsList.add(new Object[]{"tid", p.getTallerId()});
		}
		if (p.getClaseVehiculo() != null && !p.getClaseVehiculo().trim().isEmpty()) {
			w.append("AND UPPER(COALESCE(NULLIF(ot.s_clasevehiculo, ''), 'SIN_CLASE')) = :clase ");
			paramsList.add(new Object[]{"clase", p.getClaseVehiculo().trim().toUpperCase()});
		}
		return w.toString();
	}

	@SuppressWarnings("unchecked")
	private List<Object[]> queryDashboard(String sql, List<Object[]> paramsList) {
		Query q = entityManager.createNativeQuery(sql);
		bindParams(q, paramsList);
		return q.getResultList();
	}

	private void bindParams(Query q, List<Object[]> paramsList) {
		java.util.Set<String> yaBind = new java.util.HashSet<>();
		for (Object[] pv : paramsList) {
			String name = (String) pv[0];
			if (yaBind.contains(name)) continue;
			q.setParameter(name, pv[1]);
			yaBind.add(name);
		}
	}

	private static Long toLong(Object o)    { return o == null ? null : ((Number) o).longValue(); }
	private static Double toDouble(Object o){ return o == null ? null : ((Number) o).doubleValue(); }
	private static String toStr(Object o)   { return o == null ? null : o.toString(); }

	private void checkCoreEnabled() throws SmException {
		if (Boolean.FALSE.equals(otCoreConfig.getCoreEnable())) {
			logger.info("getCoreEnable == false. No ejecuta");
			throw new SmException(SmExceptionCodes.SERVICE_DISABLED);
		}
	}
}
