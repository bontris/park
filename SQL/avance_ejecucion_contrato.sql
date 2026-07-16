-- ============================================================================
-- AVANCE DE EJECUCIÓN POR CONTRATO INTERADMINISTRATIVO
-- Según estados de las órdenes de trabajo
-- ============================================================================

SELECT
    c.s_codigo                              AS contrato,
    c.b_activo                              AS activo,

    -- Conteo por estado
    COUNT(ot.n_id)                                                                          AS total_ots,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'CREACION')                                  AS creacion,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'DIAGNOSTICO')                               AS diagnostico,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'PENDIENTE_APROBAR')                         AS pendiente_aprobar,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'PENDIENTE_APROBAR_ENTIDAD')                 AS pendiente_entidad,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'APROBADO')                                  AS aprobado,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'LISTO_PARA_ENTREGA')                        AS listo_entrega,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'CERRADA')                                   AS cerrada,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'FACTURADA')                                 AS facturada,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'CANCELADA')                                 AS cancelada,

    -- Agrupados
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado NOT IN ('CANCELADA','FACTURADA','CERRADA'))     AS en_ejecucion,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado IN ('FACTURADA','CERRADA'))                     AS finalizadas,

    -- Porcentaje avance (finalizadas / total sin canceladas)
    CASE
        WHEN COUNT(ot.n_id) FILTER (WHERE ot.e_estado != 'CANCELADA') > 0
        THEN ROUND(
            COUNT(ot.n_id) FILTER (WHERE ot.e_estado IN ('FACTURADA','CERRADA'))::numeric
            / COUNT(ot.n_id) FILTER (WHERE ot.e_estado != 'CANCELADA')::numeric * 100, 2)
        ELSE 0
    END                                     AS porcentaje_avance,

    -- Valores de OTs
    COALESCE(SUM(ot.n_totalcotizado), 0)                                                        AS valor_total_cotizado,
    COALESCE(SUM(ot.n_totalcerrado) FILTER (WHERE ot.e_estado IN ('FACTURADA','CERRADA')), 0)   AS valor_ejecutado,
    COALESCE(SUM(ot.n_totalcotizado) FILTER (WHERE ot.e_estado NOT IN ('CANCELADA','FACTURADA','CERRADA')), 0) AS valor_en_ejecucion,

    -- Presupuesto total del contrato
    pres.total_presupuestado,
    pres.total_comprometido,
    (pres.total_presupuestado - pres.total_comprometido)    AS presupuesto_disponible,
    CASE
        WHEN pres.total_presupuestado > 0
        THEN ROUND((pres.total_comprometido / pres.total_presupuestado * 100)::numeric, 2)
        ELSE 0
    END                                     AS porcentaje_ejecucion_presupuestal

FROM sm.smpaot_ordentrabajo ot
LEFT JOIN sm.smpaot_contrato c ON ot.n_contrato_id = c.n_id
LEFT JOIN (
    SELECT
        n_contrato_id,
        SUM(n_valorpresupuesto)  AS total_presupuestado,
        SUM(n_valorreservado)    AS total_comprometido
    FROM sm.smpaot_presupuesto
    WHERE e_estado = 'ACTIVO'
    GROUP BY n_contrato_id
) pres ON pres.n_contrato_id = c.n_id
GROUP BY c.s_codigo, c.b_activo, pres.total_presupuestado, pres.total_comprometido
ORDER BY c.s_codigo;
