"""Genera D10 - Plan de Pruebas Automatizadas (unitarias, integración y end-to-end).

Uso: python3 gen_d10.py <dir_plantilla_descomprimida> <dir_salida> <salida.docx>
Versión de planificación: las pruebas existentes no se ejecutaron (decisión del 27/10/2026);
la línea base proviene de la revisión estática del código.
"""
import os, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from docx_lib import *

init(*sys.argv[1:4])

# ---- Portada ----
for _ in range(2):
    p("")
p("PLAN DE PRUEBAS AUTOMATIZADAS", jc="center", after=120, b=True, sz=34, color=AZUL)
p("Unitarias, de integración y end-to-end", jc="center", after=200, b=True, sz=24, color=AZUL)
p("SMPAutomotor", jc="center", after=60, b=True, sz=30)
p("Sistema de Mantenimiento del Parque Automotor", jc="center", after=600, sz=24)
table(["Campo", "Valor"], [
    ["Cliente", "ESU – Empresa para la Seguridad y Soluciones Urbanas"],
    ["Contrato", "Componente 3: Remediación y Actualización de Aplicativos – Parque Automotor"],
    ["Entregable", "D10 – Plan de pruebas automatizadas y evidencias de cobertura"],
    ["Versión", "1.1 – Planificación con primeras evidencias de ejecución"],
    ["Fecha", "27 de octubre de 2026"],
    ["Elaborado por", "ZetaWifi S.A.S."],
    ["Clasificación", "Uso interno – Información confidencial"],
], [1, 3])
page_break()

h1("Control de cambios")
table(["Fecha", "Versión", "Descripción", "Autor"], [
    ["27/10/2026", "1.0", "Plan de pruebas: línea base, estrategia, herramientas, casos priorizados, metas de cobertura, integración continua y formato de evidencias. Las evidencias de ejecución y cobertura se incorporan en la versión 1.1.", "ZetaWifi S.A.S."],
    ["14/12/2026", "1.1", "Primeras evidencias de ejecución (SC-12, 09–10/12/2026): todos los subproyectos del back end tienen pruebas que corren en la compilación; la suite supera las 300 pruebas y pasa en verde (0 fallidas), con cobertura agregada ≈ 44 %. Se actualizan la línea base (sección 2) y las evidencias (sección 8). Pendientes: E2E con Playwright y elevar la cobertura.", "ZetaWifi S.A.S."],
], [1.2, 0.8, 4.5, 1.8])
h2("Revisión y aprobación")
table(["Rol", "Nombre", "Firma", "Fecha"], [
    ["Elaboró (contratista)", "Jhon Barrera – ZetaWifi S.A.S.", "", ""],
    ["Revisó (ESU)", "", "", ""],
    ["Aprobó (ESU)", "", "", ""],
], [1.6, 2.6, 1.6, 1.2])
page_break()
p("Contenido", jc="left", after=160, b=True, sz=28, color=AZUL)
toc()
page_break()

# ---- 1 ----
h1("1. Introducción")
h2("1.1 Propósito")
p("El contrato exige \"diseñar e implementar un plan de pruebas automatizadas (unitarias, de integración y end-to-end)\", \"mejorar la cobertura de pruebas para reducir riesgos de regresiones y fallos en producción\" y entregar un \"conjunto de pruebas automatizadas con evidencias de cobertura\". Este documento define la estrategia, las herramientas, los casos prioritarios, las metas de cobertura y la forma en que se generan y entregan las evidencias.")
h2("1.2 Estado de esta versión")
bullets([
    "Versión de planificación. La línea base de la sección 2 proviene de la revisión del código; las pruebas existentes no se ejecutaron en esta versión.",
    "Las evidencias de ejecución y cobertura (reportes de JaCoCo, del front y de las pruebas E2E) se generan al implementar el plan y se incorporan en la versión 1.1.",
    "Este plan es requisito previo de la migración tecnológica (D5, fase F2): sin pruebas de regresión no es posible validar el reemplazo del framework SM ni el cambio a Java 21.",
])

# ---- 2 ----
h1("2. Línea base")
table(["Aspecto", "Back end (Java)", "Front end (Angular)"], [
    ["Pruebas existentes", "210 pruebas en 15 clases (JUnit 4), generadas por la herramienta AppBuilder.", "83 archivos spec (Karma/Jasmine)."],
    ["Tipo", "Pruebas de servicio y de controlador que levantan el contexto de Spring y requieren una base PostgreSQL local llamada test; usan @Transactional y @Rollback.", "58 de los 83 specs solo verifican que el componente se crea."],
    ["Ejecución", "Las pruebas se ejecutan en la compilación (09–10/12/2026, SC-12): todos los subproyectos del back end tienen pruebas; la suite supera las 300 pruebas y pasa en verde (0 fallidas).", "Specs ejecutándose; E2E con Playwright en el plan."],
    ["Medición de cobertura", "JaCoCo configurado; cobertura agregada ≈ 44 % (SC-12).", "Reporte lcov del runner."],
    ["Pruebas de integración entre servicios", "No existen.", "—"],
    ["Pruebas end-to-end", "No existen.", "No existen."],
    ["Integración continua", "No existe (D11).", "No existe (D11)."],
], [1.6, 2.8, 2.6], sz=15)
p("**Conclusión:** la línea base de octubre de 2026 partía de cobertura efectiva cero (ninguna prueba se ejecutaba). Con la ejecución de la ola 3 (SC-12, 09–10/12/2026) todos los subproyectos del back end tienen pruebas que corren en la compilación: la suite supera las 300 pruebas y pasa en verde (0 fallidas), con cobertura agregada ≈ 44 %. Quedan por automatizar los flujos end-to-end (Playwright) y elevar la cobertura durante la migración (D5).")

# ---- 3 ----
page_break()
h1("3. Estrategia")
h2("3.1 Pirámide de pruebas")
table(["Nivel", "Qué valida", "Proporción objetivo", "Frecuencia"], [
    ["Unitarias", "Reglas de negocio aisladas: transiciones de estado, validaciones, cálculos de ANS y presupuestos, permisos por rol.", "≈ 70 %", "En cada cambio"],
    ["Integración", "Repositorios contra PostgreSQL real (contenedor), contratos del API de cada microservicio, clientes REST entre servicios simulados.", "≈ 20 %", "En cada solicitud de integración (pull request)"],
    ["End-to-end", "Flujos completos de usuario por rol en el navegador, contra el ambiente de pruebas.", "≈ 10 %", "Diaria y antes de cada despliegue"],
    ["No funcionales", "Carga (D3) y seguridad (D9).", "—", "Según D3 y D9; base en el pipeline"],
], [1.2, 3.4, 1.2, 1.2], sz=15)
h2("3.2 Principios")
bullets([
    "**Pruebas de caracterización primero:** antes de modificar código heredado se escriben pruebas que fijan su comportamiento actual, aunque no esté documentado. Son la red de seguridad para el reemplazo del framework SM (D5, F3).",
    "**Prioridad por riesgo:** primero las transacciones críticas del D3 y las reglas de negocio que han tenido incidentes.",
    "**Toda corrección trae su prueba:** cada defecto corregido incluye una prueba que lo reproduce, para que no vuelva a aparecer.",
    "**Datos de prueba propios:** las pruebas usan datos sintéticos o anonimizados, nunca datos personales reales (D8, control 8.33).",
    "**Independencia del ambiente:** las pruebas unitarias y de integración se ejecutan en el pipeline sin depender de bases de datos compartidas.",
])

# ---- 4 ----
h1("4. Herramientas")
table(["Uso", "Back end", "Front end"], [
    ["Pruebas unitarias", "JUnit 5 (JUnit Vintage mientras se migran las de JUnit 4), Mockito, AssertJ", "Runner de pruebas de la versión vigente de Angular (Karma/Jasmine hoy; el recomendado por Angular al migrar)"],
    ["Integración con base de datos", "Testcontainers con PostgreSQL de la misma versión que producción", "—"],
    ["Contratos del API", "Spring MockMvc o REST Assured, validados contra la especificación OpenAPI", "—"],
    ["Servicios dependientes", "WireMock para simular las respuestas de otros microservicios", "Simulación de HTTP del framework de pruebas de Angular"],
    ["End-to-end", "—", "Playwright (Chromium, Firefox y WebKit), con capturas y video en las fallas"],
    ["Cobertura", "JaCoCo (líneas y ramas)", "Reporte lcov del runner de pruebas"],
    ["Consolidación", "SonarQube: cobertura, puerta de calidad e historial (D11)", "SonarQube"],
], [1.6, 2.7, 2.7], sz=15)

# ---- 5 ----
page_break()
h1("5. Casos de prueba prioritarios")
p("Los casos se derivan de las transacciones críticas (D3), de las reglas de negocio implementadas durante el contrato y de los incidentes registrados (D5, anexo A). Nivel: U = unitaria, I = integración, E = end-to-end.")
table(["ID", "Funcionalidad", "Caso", "Nivel", "Origen"], [
    ["AT-01", "Inicio de sesión y roles", "Credenciales válidas e inválidas, contraseña vencida, token emitido con rol y organización correctos.", "I, E", "T1"],
    ["AT-02", "Visibilidad por organización", "ENTIDAD ve solo sus OT, vehículos y contratos (contrato_organizacion); TALLER solo los organismos asignados.", "I, E", "Requisito de QA (05/10/2026)"],
    ["AT-03", "Transiciones de estado de la OT", "Matriz completa estado × rol: transiciones permitidas y rechazadas en el back end.", "U", "Reglas movidas al back end (05/10/2026)"],
    ["AT-04", "Límite de OT abiertas", "Máximo 2 OT abiertas por placa; las garantías no cuentan.", "U, I", "Regla del 24/08/2026"],
    ["AT-05", "Creación de ingreso", "Placas duplicadas activas no generan error (findByPlaca devuelve lista).", "I", "Incidente corregido el 29/09/2026"],
    ["AT-06", "Repuestos en OT", "Agregar repuestos con clases de vehículo no reconocidas; filtro por tipo de vehículo y contrato.", "U, I", "Incidente del 19/10/2026"],
    ["AT-07", "Validación de marca y serie", "Comportamiento acordado con la ESU cuando se reintroduzca la regla (comparación tolerante).", "U", "Hotfix del 19/10/2026 (D6, DT-16)"],
    ["AT-08", "Garantías", "Solicitud, resolución por TALLER, reincidencias.", "U, I", "Funcionalidad del 24/08/2026"],
    ["AT-09", "Facturación", "Carga masiva de facturas (CSV de 5 columnas) deja la OT en FACTURADA; edición del número de factura solo por ADMINISTRADOR.", "I", "Correcciones de QA"],
    ["AT-10", "ANS por contrato", "Cálculo horario de ANS; tareas programadas sin duplicación.", "U", "Tarea programada (D2, L1)"],
    ["AT-11", "Reportes CSV", "Generación asíncrona, consulta del estado, mensajes informativos durante la espera, sobrescritura.", "I", "Incidentes de julio y agosto de 2026"],
    ["AT-12", "Tableros", "Indicadores y filtros por entidad y taller; consistencia con los datos de la OT.", "I", "Funcionalidad de septiembre de 2026"],
    ["AT-13", "Permisos", "Cada pantalla y acción se muestra o se oculta según los permisos del rol.", "E", "Permisos 206–217"],
    ["AT-14", "Flujo completo de mantenimiento", "Ingreso → presupuesto → aprobación de la entidad → ejecución → salida → facturación, con usuarios de cada rol.", "E", "Proceso central"],
    ["AT-15", "Hoja de vida del vehículo", "Registro de los 14 campos, fotos y descarga en Excel.", "I, E", "Funcionalidad del 24/08/2026"],
    ["AT-16", "Contratos del API", "Cada endpoint responde según su especificación OpenAPI (estructura, códigos y errores).", "I", "Requisito de la migración (D5)"],
], [0.6, 1.4, 3.2, 0.6, 1.4], sz=14)

# ---- 6 ----
page_break()
h1("6. Metas de cobertura")
table(["Ámbito", "Meta", "Momento"], [
    ["Código nuevo o modificado (back y front)", "≥ 80 % de líneas", "Desde que el pipeline esté activo (D11), como puerta de calidad"],
    ["Capa de negocio de Órdenes de Trabajo, Repuestos y Seguridad", "≥ 70 % de líneas y ≥ 60 % de ramas", "Antes de iniciar el reemplazo del framework SM (D5, F3)"],
    ["Back end global", "≥ 50 % de líneas", "Al finalizar la migración (D5, F4)"],
    ["Componentes críticos del front (OT, ingreso, repuestos, tableros)", "≥ 60 % de líneas", "Al finalizar la migración del front (D5, F5)"],
    ["Flujos críticos end-to-end (AT-01, AT-02, AT-13, AT-14)", "100 % automatizados", "Antes de la migración del front"],
    ["Contratos del API (AT-16)", "100 % de los endpoints usados por el front", "Antes de migrar cada microservicio"],
], [2.8, 2.2, 2], sz=15)
p("La cobertura es un indicador, no un fin: una prueba sin aserciones relevantes no cuenta. Las revisiones de código verifican que las pruebas validen el comportamiento esperado.")

# ---- 7 ----
h1("7. Integración en el pipeline (D11)")
table(["Etapa", "Pruebas", "Bloquea"], [
    ["Cada cambio (push)", "Unitarias del módulo modificado y análisis estático.", "La integración del cambio si fallan."],
    ["Solicitud de integración", "Unitarias e integración completas, cobertura de código nuevo, contratos del API.", "La integración si fallan o si la cobertura de código nuevo es menor al 80 %."],
    ["Despliegue al ambiente de pruebas", "End-to-end de los flujos críticos y DAST base (D9).", "La promoción a producción."],
    ["Diaria (nocturna)", "Suite end-to-end completa.", "— (genera alerta)"],
], [1.8, 3.2, 2])

# ---- 8 ----
h1("8. Evidencias de cobertura")
p("Cada versión desplegada deja las siguientes evidencias, conservadas en el pipeline y resumidas en el informe mensual (D17):")
table(["Evidencia", "Formato"], [
    ["Resultado de ejecución por módulo", "Reportes JUnit (XML) y resumen en el pipeline"],
    ["Cobertura del back end", "Reporte HTML y XML de JaCoCo por microservicio"],
    ["Cobertura del front end", "Reporte lcov y HTML"],
    ["Pruebas end-to-end", "Reporte HTML de Playwright con capturas y video de las fallas"],
    ["Tendencia", "Panel de SonarQube con la evolución de cobertura y defectos"],
], [3, 4])
h2("8.1 Formato de resumen por versión")
table(["Módulo", "Pruebas", "Exitosas", "Fallidas", "Cobertura líneas", "Cobertura ramas"], [
    ["Seguridad", "", "", "", "", ""], ["Parámetros", "", "", "", "", ""], ["Media", "", "", "", "", ""],
    ["Entidades", "", "", "", "", ""], ["Repuestos", "", "", "", "", ""], ["Órdenes de Trabajo", "", "", "", "", ""],
    ["Reportes", "", "", "", "", ""], ["API Gateway", "", "", "", "", ""], ["Front end", "", "", "", "", ""],
    ["End-to-end", "", "", "", "—", "—"],
], [1.8, 1, 1, 1, 1.2, 1.2], sz=15)
h2("8.2 Primeras evidencias al 10/12/2026")
p("Con la ola 3 (SC-12) todos los subproyectos del back end incorporaron y ejecutan pruebas en la compilación. La suite agregada supera las 300 pruebas y se ejecuta en verde (0 fallidas, 0 errores, 0 omitidas) con cobertura agregada ≈ 44 %. Es la primera medición real de cobertura, sobre la línea base de octubre (efectiva cero). El desglose por módulo con el formato de 8.1 y las pruebas end-to-end (Playwright) se incorporan a medida que avanza la implementación.")

# ---- 9 ----
page_break()
h1("9. Plan de implementación")
table(["Semana", "Actividades", "Resultado"], [
    ["1", "Configurar JaCoCo y Testcontainers; recuperar las 210 pruebas existentes (corregir o retirar las que no aplican); job de pruebas en el pipeline.", "Primera medición real de cobertura (línea base ejecutada)."],
    ["2–3", "Pruebas de caracterización de las reglas críticas (AT-03 a AT-12) y contratos del API (AT-16) de OT, Repuestos y Seguridad.", "Meta de la capa de negocio en módulos críticos."],
    ["3–4", "Playwright con usuarios por rol; flujos AT-01, AT-02, AT-13 y AT-14 contra el ambiente de pruebas.", "Flujos críticos E2E automatizados."],
    ["Continuo", "Prueba por cada defecto corregido; cobertura de código nuevo ≥ 80 %; ampliación durante la migración (D5).", "Tendencia creciente reportada en el D17."],
], [0.8, 4, 2.2])
p("El plan corresponde a la fase F2 del D5 (3 a 4 semanas). Requiere el pipeline de CI/CD (D11) y, para las pruebas E2E, el ambiente de pruebas independiente (D16).")
h2("9.1 Riesgos")
table(["Riesgo", "Mitigación"], [
    ["Las pruebas generadas no funcionan o no validan nada útil.", "Evaluarlas en la semana 1; conservar solo las que aporten y reemplazar el resto por pruebas de caracterización."],
    ["Comportamiento del framework SM difícil de aislar en pruebas unitarias.", "Pruebas de integración con el contexto real y Testcontainers."],
    ["Pruebas E2E inestables.", "Datos de prueba controlados, esperas explícitas y reintentos limitados; revisión de pruebas inestables cada semana."],
    ["Falta de ambiente de pruebas.", "Ejecutar E2E contra una instancia efímera levantada en el pipeline hasta que exista el D16."],
], [3, 4])
p("")
p("")

finish("Plan de Pruebas Automatizadas v1.1 - SMPAutomotor")
