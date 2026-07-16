-- ============================================================================
-- VISTA GENERAL PARA LOOKER STUDIO
-- Una sola consulta plana con todas las uniones necesarias
-- para filtrar libremente desde Looker Studio
-- ============================================================================

SELECT
    -- === ORDEN DE TRABAJO ===
    ot.n_id                                 AS ot_id,
    ot.s_codigounico                        AS ot_codigo,
    ot.e_estado                             AS ot_estado,
    ot.e_prioridad                          AS ot_prioridad,
    ot.d_creacion                           AS ot_fecha_creacion,
    ot.d_cierre                             AS ot_fecha_cierre,
    ot.d_fechaansestado                     AS ot_fecha_ans_estado,
    ot.d_fechaanscancelacion                AS ot_fecha_cancelacion,
    ot.s_descripcion                        AS ot_descripcion,
    ot.s_usuariocreacion                    AS ot_usuario_creacion,
    ot.n_reincidente                        AS ot_reincidente,

    -- === VALORES OT ===
    COALESCE(ot.n_totalcotizado, 0)                     AS ot_total_cotizado,
    COALESCE(ot.n_totalcerrado, 0)                      AS ot_total_cerrado,
    COALESCE(ot.n_subtotalservicios, 0)                 AS ot_subtotal_servicios,
    COALESCE(ot.n_subtotalrepuestos, 0)                 AS ot_subtotal_repuestos,
    COALESCE(ot.n_totalsumadoapresupuesto, 0)           AS ot_total_sumado_presupuesto,
    COALESCE(ot.n_totalsumadoapresupuestocerrado, 0)    AS ot_total_sumado_presupuesto_cerrado,

    -- === FACTURA ===
    ot.s_facturaservicios                   AS ot_factura_servicios,
    ot.s_facturarepuestos                   AS ot_factura_repuestos,

    -- === VEHÍCULO ===
    ot.s_placa                              AS vehiculo_placa,
    ot.s_marca                              AS vehiculo_marca,
    ot.s_serie                              AS vehiculo_serie,
    ot.s_clasevehiculo                      AS vehiculo_clase,
    ot.n_modelo                             AS vehiculo_modelo,
    ot.s_datosextravehiculo                 AS vehiculo_datos_extra,

    -- === ENTIDAD (ORGANISMO) ===
    e.n_id                                  AS entidad_id,
    e.s_codigo                              AS entidad_codigo,
    e.s_nombre                              AS entidad_nombre,

    -- === TALLER ===
    t.n_id                                  AS taller_id,
    t.s_codigo                              AS taller_codigo,
    t.s_nombre                              AS taller_nombre,

    -- === CONTRATO ===
    c.n_id                                  AS contrato_id,
    c.s_codigo                              AS contrato_codigo,
    c.s_descripcion                         AS contrato_descripcion,
    c.b_activo                              AS contrato_activo,
    c.d_fechainicio                         AS contrato_fecha_inicio,
    c.d_fechafin                            AS contrato_fecha_fin,

    -- === TIPO MANTENIMIENTO ===
    tm.n_id                                 AS tipo_mantenimiento_id,
    tm.s_nombre                             AS tipo_mantenimiento,

    -- === PRESUPUESTO (del par entidad-taller-contrato) ===
    p.n_id                                  AS presupuesto_id,
    p.e_categoria                           AS presupuesto_categoria,
    p.e_estado                              AS presupuesto_estado,
    COALESCE(p.n_valorpresupuesto, 0)       AS presupuesto_asignado,
    COALESCE(p.n_valorcerrado, 0)           AS presupuesto_ejecutado,
    COALESCE(p.n_valorreservado, 0)         AS presupuesto_comprometido,
    COALESCE(p.n_valorpresupuesto - p.n_valorreservado, 0) AS presupuesto_disponible,
    CASE
        WHEN p.n_valorpresupuesto > 0
        THEN ROUND((p.n_valorreservado / p.n_valorpresupuesto * 100)::numeric, 2)
        ELSE 0
    END                                     AS presupuesto_porcentaje_ejecucion,

    -- === FORMULARIO INGRESO ===
    fi.d_fecha                              AS ingreso_fecha,
    fi.n_kilometraje                        AS ingreso_kilometraje,
    fi.s_responsable                        AS ingreso_responsable,
    fi.s_tipocombustible                    AS ingreso_tipo_combustible,
    fi.s_clasevehiculo                      AS ingreso_clase_vehiculo,

    -- === FORMULARIO SALIDA ===
    fs.d_fecha                              AS salida_fecha,
    fs.b_recibeasatisfaccion                AS salida_recibe_a_satisfaccion,

    -- === SERVICIOS AGREGADOS ===
    svc_agg.cantidad_servicios              AS cantidad_servicios,
    svc_agg.total_servicios_sin_iva         AS total_servicios_sin_iva,
    svc_agg.total_servicios_iva             AS total_servicios_iva,
    svc_agg.servicios_adicionales           AS servicios_adicionales,

    -- === REPUESTOS AGREGADOS ===
    rep_agg.cantidad_repuestos              AS cantidad_repuestos,
    rep_agg.total_repuestos_sin_iva         AS total_repuestos_sin_iva,
    rep_agg.total_repuestos_iva             AS total_repuestos_iva,
    rep_agg.repuestos_adicionales           AS repuestos_adicionales,

    -- === CAMPOS CALCULADOS PARA LOOKER ===
    CASE
        WHEN ot.e_estado IN ('FACTURADA', 'CERRADA') THEN 'Finalizada'
        WHEN ot.e_estado = 'CANCELADA' THEN 'Cancelada'
        ELSE 'En ejecución'
    END                                     AS ot_estado_agrupado,

    CASE
        WHEN ot.d_cierre IS NOT NULL AND ot.d_creacion IS NOT NULL
        THEN EXTRACT(DAY FROM (ot.d_cierre - ot.d_creacion))
        ELSE NULL
    END                                     AS dias_en_taller,

    DATE_TRUNC('month', ot.d_creacion)      AS ot_mes_creacion,
    DATE_TRUNC('year', ot.d_creacion)       AS ot_anio_creacion

FROM sm.smpaot_ordentrabajo ot

-- Entidad (organismo)
JOIN sm.smpaot_entidad e
    ON ot.n_entidad_id = e.n_id

-- Taller
JOIN sm.smpaot_taller t
    ON ot.n_taller_id = t.n_id

-- Contrato
LEFT JOIN sm.smpaot_contrato c
    ON ot.n_contrato_id = c.n_id

-- Tipo de mantenimiento
LEFT JOIN sm.smpaot_tipomantenimiento tm
    ON ot.n_tipomantenimiento_id = tm.n_id

-- Presupuesto (match por entidad + taller + contrato)
LEFT JOIN sm.smpaot_presupuesto p
    ON p.n_entidad_id = e.n_id
    AND p.n_taller_id = t.n_id
    AND (p.n_contrato_id = c.n_id OR (p.n_contrato_id IS NULL AND c.n_id IS NULL))
    AND p.e_estado = 'ACTIVO'

-- Formulario de ingreso
LEFT JOIN sm.smpaot_formularioingreso fi
    ON fi.n_otid = ot.n_id

-- Formulario de salida
LEFT JOIN sm.smpaot_formulariosalida fs
    ON fs.n_otid = ot.n_id

-- Servicios agregados por OT
LEFT JOIN (
    SELECT
        n_otid,
        COUNT(*)                                            AS cantidad_servicios,
        COALESCE(SUM(n_valorsiniva), 0)                     AS total_servicios_sin_iva,
        COALESCE(SUM(n_valoriva), 0)                        AS total_servicios_iva,
        COUNT(*) FILTER (WHERE b_adicional = true)          AS servicios_adicionales
    FROM sm.smpaot_serviciosot
    WHERE b_deleted = false OR b_deleted IS NULL
    GROUP BY n_otid
) svc_agg ON svc_agg.n_otid = ot.n_id

-- Repuestos agregados por OT
LEFT JOIN (
    SELECT
        n_otid,
        COUNT(*)                                            AS cantidad_repuestos,
        COALESCE(SUM(n_valorsiniva), 0)                     AS total_repuestos_sin_iva,
        COALESCE(SUM(n_valoriva), 0)                        AS total_repuestos_iva,
        COUNT(*) FILTER (WHERE b_adicional = true)          AS repuestos_adicionales
    FROM sm.smpaot_repuestosot
    WHERE b_deleted = false OR b_deleted IS NULL
    GROUP BY n_otid
) rep_agg ON rep_agg.n_otid = ot.n_id

ORDER BY ot.d_creacion DESC;
