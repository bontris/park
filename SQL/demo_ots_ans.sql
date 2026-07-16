-- ===========================================================
-- OTs DEMO para probar el semáforo ANS
-- ===========================================================
-- Contratos con SLA:
--   10 = 4600105032 DE 2025  (HORAS_HABILES)
--      DIAGNOSTICO        4 / 16
--      COTIZACION         8 / 8
--      REPARACION_MENOR   2 / 4
--      REPARACION_MEDIANA 5 / 15
--      REPARACION_MAYOR   16 / 48
--   11 = 4600106137 DE 2025  (DIAS_HABILES)
--
-- Conversión cliente: HORAS_HABILES = 1:1 horas reales
-- Semáforo: <50% verde, 50-80% amarillo, 80-100% naranja, >100% rojo
-- ===========================================================

BEGIN;

-- IDs de soporte
-- entidad: 1=POLICIA, 2=EJERCITO
-- taller:  2 (Mecaires)
-- tipoMantenimiento: 1=PREVENTIVO, 2=CORRECTIVO, 3=SOSTENIBILIDAD, 4=PREDICTIVO

-- Función para evitar repetir n_id (usa la secuencia)
-- Cada INSERT usa nextval()

-- ----------------------------------------------------------
-- CASO 1: VERDE - DIAGNOSTICO reciente (creado hace 1h, 6% del max)
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO01',
 NOW() - INTERVAL '1 hour', 'DIAGNOSTICO',
 10, 4, 1, 2, 'TOYOTA', 'AUTOMOVIL', 'DEMO-VERDE-DIAG', 'DEMO: Verde - Diagnóstico reciente', 'demo');

-- ----------------------------------------------------------
-- CASO 2: AMARILLO - DIAGNOSTICO 10h transcurridas (62%)
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO02',
 NOW() - INTERVAL '10 hours', 'DIAGNOSTICO',
 10, 4, 1, 2, 'CHEVROLET', 'AUTOMOVIL', 'DEMO-AMARILLO-DIAG', 'DEMO: Amarillo - Diagnóstico al 62%', 'demo');

-- ----------------------------------------------------------
-- CASO 3: NARANJA - DIAGNOSTICO 14h transcurridas (87%)
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO03',
 NOW() - INTERVAL '14 hours', 'DIAGNOSTICO',
 10, 4, 1, 2, 'NISSAN', 'AUTOMOVIL', 'DEMO-NARANJA-DIAG', 'DEMO: Naranja - Diagnóstico al 87%', 'demo');

-- ----------------------------------------------------------
-- CASO 4: ROJO - DIAGNOSTICO 20h transcurridas (125%, INCUMPLIDO)
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO04',
 NOW() - INTERVAL '20 hours', 'DIAGNOSTICO',
 10, 4, 1, 2, 'MAZDA', 'AUTOMOVIL', 'DEMO-ROJO-DIAG', 'DEMO: Rojo - Diagnóstico vencido', 'demo');

-- ----------------------------------------------------------
-- CASO 5: VERDE - COTIZACION reciente (1h de 8h = 12%)
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO05',
 NOW() - INTERVAL '1 hour', 'PENDIENTE_APROBAR',
 10, 1, 2, 2, 'FORD', 'CAMIONETA', 'DEMO-VERDE-COTI', 'DEMO: Verde - Cotización reciente', 'demo');

-- ----------------------------------------------------------
-- CASO 6: ROJO - COTIZACION vencida (12h de 8h = 150%)
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO06',
 NOW() - INTERVAL '12 hours', 'PENDIENTE_APROBAR',
 10, 1, 2, 2, 'KIA', 'CAMIONETA', 'DEMO-ROJO-COTI', 'DEMO: Rojo - Cotización vencida', 'demo');

-- ----------------------------------------------------------
-- CASO 7: VERDE - REPARACION_MENOR (PREVENTIVO) 1h de 4h = 25%
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO07',
 NOW() - INTERVAL '1 hour', 'EN_PROCESO',
 10, 1, 1, 2, 'TOYOTA', 'AUTOMOVIL', 'DEMO-VERDE-RM', 'DEMO: Verde - Rep. Menor (PREVENTIVO)', 'demo');

-- ----------------------------------------------------------
-- CASO 8: NARANJA - REPARACION_MEDIANA (SOSTENIBILIDAD) 13h de 15h = 86%
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO08',
 NOW() - INTERVAL '13 hours', 'EN_PROCESO',
 10, 3, 1, 2, 'SUZUKI', 'MOTOCICLETA', 'DEMO-NARANJA-RMD', 'DEMO: Naranja - Rep. Mediana (SOSTENIBILIDAD)', 'demo');

-- ----------------------------------------------------------
-- CASO 9: ROJO - REPARACION_MAYOR (CORRECTIVO) 60h de 48h = 125%
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO09',
 NOW() - INTERVAL '60 hours', 'EN_PROCESO',
 10, 2, 2, 2, 'VOLVO', 'CAMION', 'DEMO-ROJO-RMY', 'DEMO: Rojo - Rep. Mayor vencida (CORRECTIVO)', 'demo');

-- ----------------------------------------------------------
-- CASO 10: GRIS CLARO - CREACION (sin actividad)
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO10',
 NOW() - INTERVAL '30 minutes', 'CREACION',
 10, 4, 1, 2, 'HONDA', 'MOTOCICLETA', 'DEMO-GRIS-NUEVA', 'DEMO: Gris - OT recién creada', 'demo');

-- ----------------------------------------------------------
-- CASO 11: GRIS OSCURO - FACTURADA (finalizada)
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado, d_cierre,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO11',
 NOW() - INTERVAL '5 days', 'FACTURADA', NOW() - INTERVAL '1 day',
 10, 1, 1, 2, 'BMW', 'AUTOMOVIL', 'DEMO-FINALIZADA', 'DEMO: Finalizada - Facturada', 'demo');

-- ----------------------------------------------------------
-- CASO 12: ROJO FIJO - CANCELADA
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado, d_cierre,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO12',
 NOW() - INTERVAL '3 days', 'CANCELADA', NOW() - INTERVAL '1 day',
 10, 2, 2, 2, 'AUDI', 'AUTOMOVIL', 'DEMO-CANCELADA', 'DEMO: Cancelada', 'demo');

-- ----------------------------------------------------------
-- CASO 13: GRIS - SIN ANS configurado (contrato 9 = CI 008 sin SLAs)
-- ----------------------------------------------------------
INSERT INTO sm.smpaot_ordentrabajo
(n_id, b_alarma, s_placa, d_creacion, e_estado,
 n_contrato_id, n_tipomantenimiento_id, n_entidad_id, n_taller_id,
 s_marca, s_clasevehiculo, s_alias, s_descripcion, s_usuariocreacion)
VALUES
(nextval('sm.smpaot_ordentrabajo_seq'), false, 'DEMO13',
 NOW() - INTERVAL '5 hours', 'EN_PROCESO',
 9, 1, 1, 2, 'RENAULT', 'AUTOMOVIL', 'DEMO-SIN-ANS', 'DEMO: Sin ANS - Contrato sin SLA configurado', 'demo');

COMMIT;

-- Resumen
SELECT n_id, s_placa, e_estado, s_alias, d_creacion,
       ROUND(EXTRACT(EPOCH FROM (NOW() - d_creacion))/3600, 1) AS horas_transcurridas
FROM sm.smpaot_ordentrabajo
WHERE s_placa LIKE 'DEMO%'
ORDER BY n_id;
