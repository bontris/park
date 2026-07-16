-- ============================================================================
-- TABLERO: VALOR ASIGNADO POR ORGANISMO → TALLER
-- Muestra para cada organismo (entidad): el valor asignado por taller,
-- estado de las OTs y valores comprometidos (en ejecución)
-- ============================================================================

-- FILTROS (modificar según necesidad):
-- @contrato_id: NULL = todos, o ID específico del contrato
-- @entidad_id:  NULL = todas, o ID específico del organismo
-- @taller_id:   NULL = todos, o ID específico del taller

-- ============================================================================
-- 1. VISTA ORGANISMO: Presupuesto asignado por taller
-- ============================================================================
SELECT
    e.s_nombre                          AS organismo,
    t.s_nombre                          AS taller,
    c.s_codigo                          AS contrato,
    p.n_valorpresupuesto                AS valor_asignado,
    p.n_valorcerrado                    AS valor_ejecutado,
    p.n_valorreservado                  AS valor_comprometido,
    (p.n_valorpresupuesto - p.n_valorreservado) AS valor_disponible,
    CASE
        WHEN p.n_valorpresupuesto > 0
        THEN ROUND((p.n_valorreservado / p.n_valorpresupuesto * 100)::numeric, 2)
        ELSE 0
    END                                 AS porcentaje_ejecucion,
    p.e_estado                          AS estado_presupuesto
FROM sm.smpaot_presupuesto p
JOIN sm.smpaot_entidad e ON p.n_entidad_id = e.n_id
JOIN sm.smpaot_taller t ON p.n_taller_id = t.n_id
LEFT JOIN sm.smpaot_contrato c ON p.n_contrato_id = c.n_id
WHERE p.e_estado = 'ACTIVO'
    AND (NULL IS NULL OR c.n_id = NULL)         -- Filtro contrato
    AND (NULL IS NULL OR e.n_id = NULL)         -- Filtro entidad
    AND (NULL IS NULL OR t.n_id = NULL)         -- Filtro taller
ORDER BY e.s_nombre, t.s_nombre;


-- ============================================================================
-- 2. VISTA ORGANISMO: Estado de OTs por taller
-- ============================================================================
SELECT
    e.s_nombre                          AS organismo,
    t.s_nombre                          AS taller,
    c.s_codigo                          AS contrato,
    ot.e_estado                         AS estado_ot,
    COUNT(ot.n_id)                      AS cantidad_ots,
    COALESCE(SUM(ot.n_totalcotizado), 0)            AS total_cotizado,
    COALESCE(SUM(ot.n_totalsumadoapresupuesto), 0)  AS total_sumado_presupuesto,
    COALESCE(SUM(ot.n_totalcerrado), 0)             AS total_cerrado
FROM sm.smpaot_ordentrabajo ot
JOIN sm.smpaot_entidad e ON ot.n_entidad_id = e.n_id
JOIN sm.smpaot_taller t ON ot.n_taller_id = t.n_id
LEFT JOIN sm.smpaot_contrato c ON ot.n_contrato_id = c.n_id
WHERE (NULL IS NULL OR c.n_id = NULL)           -- Filtro contrato
    AND (NULL IS NULL OR e.n_id = NULL)         -- Filtro entidad
    AND (NULL IS NULL OR t.n_id = NULL)         -- Filtro taller
GROUP BY e.s_nombre, t.s_nombre, c.s_codigo, ot.e_estado
ORDER BY e.s_nombre, t.s_nombre, ot.e_estado;


-- ============================================================================
-- 3. VISTA ORGANISMO: Resumen consolidado por taller
-- ============================================================================
SELECT
    e.s_nombre                          AS organismo,
    t.s_nombre                          AS taller,
    c.s_codigo                          AS contrato,
    p.n_valorpresupuesto                AS presupuesto_asignado,
    p.n_valorcerrado                    AS valor_ejecutado,
    p.n_valorreservado                  AS valor_comprometido,
    (p.n_valorpresupuesto - p.n_valorreservado) AS valor_disponible,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado NOT IN ('CANCELADA', 'FACTURADA', 'CERRADA'))  AS ots_en_ejecucion,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'FACTURADA')     AS ots_facturadas,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'CERRADA')       AS ots_cerradas,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado = 'CANCELADA')     AS ots_canceladas,
    COUNT(ot.n_id)                      AS total_ots,
    COALESCE(SUM(ot.n_totalcotizado) FILTER (WHERE ot.e_estado NOT IN ('CANCELADA', 'FACTURADA', 'CERRADA')), 0)  AS valor_en_ejecucion,
    COALESCE(SUM(ot.n_totalcerrado) FILTER (WHERE ot.e_estado IN ('FACTURADA', 'CERRADA')), 0)                    AS valor_facturado_cerrado
FROM sm.smpaot_presupuesto p
JOIN sm.smpaot_entidad e ON p.n_entidad_id = e.n_id
JOIN sm.smpaot_taller t ON p.n_taller_id = t.n_id
LEFT JOIN sm.smpaot_contrato c ON p.n_contrato_id = c.n_id
LEFT JOIN sm.smpaot_ordentrabajo ot
    ON ot.n_entidad_id = e.n_id
    AND ot.n_taller_id = t.n_id
    AND (ot.n_contrato_id = c.n_id OR (ot.n_contrato_id IS NULL AND c.n_id IS NULL))
WHERE p.e_estado = 'ACTIVO'
    AND (NULL IS NULL OR c.n_id = NULL)         -- Filtro contrato
    AND (NULL IS NULL OR e.n_id = NULL)         -- Filtro entidad
    AND (NULL IS NULL OR t.n_id = NULL)         -- Filtro taller
GROUP BY e.s_nombre, t.s_nombre, c.s_codigo, p.n_valorpresupuesto, p.n_valorcerrado, p.n_valorreservado
ORDER BY e.s_nombre, t.s_nombre;


-- ============================================================================
-- 4. VISTA TALLER: Dinero por organismo
-- ============================================================================
SELECT
    t.s_nombre                          AS taller,
    e.s_nombre                          AS organismo,
    c.s_codigo                          AS contrato,
    p.n_valorpresupuesto                AS presupuesto_asignado,
    p.n_valorcerrado                    AS valor_ejecutado,
    p.n_valorreservado                  AS valor_comprometido,
    (p.n_valorpresupuesto - p.n_valorreservado) AS valor_disponible,
    CASE
        WHEN p.n_valorpresupuesto > 0
        THEN ROUND((p.n_valorreservado / p.n_valorpresupuesto * 100)::numeric, 2)
        ELSE 0
    END                                 AS porcentaje_ejecucion,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado NOT IN ('CANCELADA', 'FACTURADA', 'CERRADA'))  AS ots_en_ejecucion,
    COUNT(ot.n_id) FILTER (WHERE ot.e_estado IN ('FACTURADA', 'CERRADA'))                   AS ots_finalizadas,
    COUNT(ot.n_id)                      AS total_ots
FROM sm.smpaot_presupuesto p
JOIN sm.smpaot_taller t ON p.n_taller_id = t.n_id
JOIN sm.smpaot_entidad e ON p.n_entidad_id = e.n_id
LEFT JOIN sm.smpaot_contrato c ON p.n_contrato_id = c.n_id
LEFT JOIN sm.smpaot_ordentrabajo ot
    ON ot.n_entidad_id = e.n_id
    AND ot.n_taller_id = t.n_id
    AND (ot.n_contrato_id = c.n_id OR (ot.n_contrato_id IS NULL AND c.n_id IS NULL))
WHERE p.e_estado = 'ACTIVO'
    AND (NULL IS NULL OR c.n_id = NULL)         -- Filtro contrato
    AND (NULL IS NULL OR t.n_id = NULL)         -- Filtro taller
    AND (NULL IS NULL OR e.n_id = NULL)         -- Filtro entidad
GROUP BY t.s_nombre, e.s_nombre, c.s_codigo, p.n_valorpresupuesto, p.n_valorcerrado, p.n_valorreservado
ORDER BY t.s_nombre, e.s_nombre;


-- ============================================================================
-- 5. RESUMEN GENERAL: Totales por contrato
-- ============================================================================
SELECT
    c.s_codigo                          AS contrato,
    c.b_activo                          AS contrato_activo,
    SUM(p.n_valorpresupuesto)           AS total_presupuestado,
    SUM(p.n_valorcerrado)               AS total_ejecutado,
    SUM(p.n_valorreservado)             AS total_comprometido,
    SUM(p.n_valorpresupuesto - p.n_valorreservado) AS total_disponible,
    CASE
        WHEN SUM(p.n_valorpresupuesto) > 0
        THEN ROUND((SUM(p.n_valorreservado) / SUM(p.n_valorpresupuesto) * 100)::numeric, 2)
        ELSE 0
    END                                 AS porcentaje_ejecucion_global,
    COUNT(DISTINCT e.n_id)              AS num_organismos,
    COUNT(DISTINCT t.n_id)              AS num_talleres
FROM sm.smpaot_presupuesto p
JOIN sm.smpaot_entidad e ON p.n_entidad_id = e.n_id
JOIN sm.smpaot_taller t ON p.n_taller_id = t.n_id
LEFT JOIN sm.smpaot_contrato c ON p.n_contrato_id = c.n_id
WHERE p.e_estado = 'ACTIVO'
GROUP BY c.s_codigo, c.b_activo
ORDER BY c.s_codigo;
