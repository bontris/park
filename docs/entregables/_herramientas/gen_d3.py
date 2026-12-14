"""Genera D3 - Métricas de Calidad y Desempeño (metodología, línea base y pruebas de carga).

Uso: python3 gen_d3.py <dir_plantilla_descomprimida> <dir_diagramas> <salida.docx>
Datos: CloudWatch (27/09–27/10/2026: ALB, Route 53 health check) y revisión del código.
"""
import os, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from docx_lib import *

init(*sys.argv[1:4])

# ---- Portada ----
for _ in range(2):
    p("")
p("MÉTRICAS DE CALIDAD Y DESEMPEÑO", jc="center", after=200, b=True, sz=34, color=AZUL)
p("SMPAutomotor", jc="center", after=60, b=True, sz=30)
p("Sistema de Mantenimiento del Parque Automotor", jc="center", after=600, sz=24)
table(["Campo", "Valor"], [
    ["Cliente", "ESU – Empresa para la Seguridad y Soluciones Urbanas"],
    ["Contrato", "Componente 3: Remediación y Actualización de Aplicativos – Parque Automotor"],
    ["Entregable", "D3 – Métricas de calidad y desempeño, metodología de pruebas de carga y línea base"],
    ["Versión", "1.1"],
    ["Fecha", "27 de octubre de 2026"],
    ["Elaborado por", "ZetaWifi S.A.S."],
    ["Documentos relacionados", "D1 Arquitectura v2.0 · D2 Plan de escalabilidad · D4 Acuerdo de niveles de servicio · D14 Monitoreo · D17 Reportes mensuales"],
    ["Clasificación", "Uso interno – Información confidencial"],
], [1, 3])
page_break()

h1("Control de cambios")
table(["Fecha", "Versión", "Descripción", "Autor"], [
    ["27/10/2026", "1.0", "Versión inicial: catálogo de métricas, transacciones críticas, línea base medida, metodología y scripts de pruebas de carga. Las pruebas se ejecutarán contra producción en ventana nocturna, después de la actualización a PostgreSQL 17 (sección 6.4).", "ZetaWifi S.A.S."],
    ["14/12/2026", "1.1", "Se añade la optimización puntual de la transacción T4 (catálogo de repuestos) desplegada en producción el 08/12/2026 (índices GIN pg_trgm + reescritura a subconsulta IN, conteo ≈ ×10), en la sección 4.2 (REN-03/SC-03).", "ZetaWifi S.A.S."],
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
p("El contrato exige establecer métricas de calidad y desempeño, entre ellas un \"tiempo máximo de respuesta en transacciones críticas (<2 segundos), concurrencia mínima soportada y una disponibilidad del servicio no inferior al 99,9 %\". Este documento define esas métricas de forma medible: qué se mide, cómo se calcula, con qué herramienta, con qué frecuencia y cuál es la meta.")
h2("1.2 Alcance de esta versión")
bullets([
    "Catálogo de métricas con fórmula, fuente y meta (sección 2).",
    "Transacciones críticas de SMPAutomotor, identificadas en el código del front y de los microservicios (sección 3).",
    "Línea base **medida** en producción entre el 27/09/2026 y el 27/10/2026 con Amazon CloudWatch (sección 4).",
    "Propuesta de concurrencia mínima (sección 5).",
    "Metodología completa de pruebas de carga y scripts listos para ejecutar (secciones 6 y 7).",
    "**Pendiente:** la ejecución de las pruebas de carga y el informe de resultados. Se ejecutarán contra producción en ventana nocturna, después de la actualización a PostgreSQL 17 y con autorización escrita de la ESU (sección 6.4). El resultado se incorporará como versión 1.1 de este documento.",
])

# ---- 2 ----
page_break()
h1("2. Catálogo de métricas")
h2("2.1 Métricas de desempeño y disponibilidad")
table(["Métrica", "Definición y fórmula", "Meta", "Fuente / herramienta", "Frecuencia"], [
    ["M1 Disponibilidad del servicio", "(Minutos del periodo − minutos de indisponibilidad no programada) ÷ minutos del periodo × 100. Un minuto es indisponible si la verificación sintética del inicio de sesión o del API falla desde dos o más ubicaciones.", "≥ 99,9 % mensual (≤ 43,8 min)", "CloudWatch Synthetics + Route 53 health checks", "Continua; reporte mensual"],
    ["M2 Tiempo de respuesta de transacciones críticas", "Percentil 95 del tiempo total de respuesta (balanceador + aplicación) de cada transacción crítica.", "p95 < 2 s por transacción", "Registros de acceso del ALB + Athena; k6 en pruebas", "Mensual; en cada prueba de carga"],
    ["M3 Tiempo de respuesta general", "Percentil 99 de todas las solicitudes al API.", "p99 < 3 s", "CloudWatch (TargetResponseTime)", "Diaria"],
    ["M4 Tasa de errores", "Solicitudes con respuesta 5XX ÷ solicitudes totales × 100.", "< 0,5 % mensual; < 1 % en pruebas de carga", "CloudWatch (HTTPCode_ELB_5XX, HTTPCode_Target_5XX)", "Continua"],
    ["M5 Concurrencia mínima soportada", "Número de usuarios simultáneos, con el recorrido típico, que el sistema atiende cumpliendo M2 y M4.", "≥ 150 usuarios concurrentes (propuesta, sección 5)", "Prueba de carga (k6)", "Antes de cada cambio mayor y al menos semestral"],
    ["M6 Capacidad máxima", "Solicitudes por minuto sostenidas antes de incumplir M2 o M4 (punto de quiebre).", "Se documenta; debe superar 3 veces el pico observado", "Prueba de estrés (k6)", "Semestral"],
    ["M7 Uso de recursos en carga nominal", "CPU y memoria de servidores y base de datos durante la prueba de carga.", "CPU < 70 %, memoria < 80 %", "CloudWatch + agente", "En cada prueba de carga"],
    ["M8 Tiempo de recuperación", "Minutos desde la detección de una caída hasta que el servicio vuelve a estar disponible.", "Según el SLA (D4)", "Alarmas e incidentes", "Por incidente"],
], [1.3, 2.4, 1.2, 1.3, 1], sz=14)
h2("2.2 Métricas de calidad del software")
table(["Métrica", "Definición", "Meta", "Entregable donde se mide"], [
    ["Q1 Cobertura de pruebas automatizadas", "Porcentaje de líneas cubiertas por pruebas unitarias y de integración, por módulo.", "Se fija en el plan de pruebas (D10)", "D10"],
    ["Q2 Defectos escapados a producción", "Defectos reportados en producción por mes, por severidad.", "0 críticos; tendencia decreciente", "D17 Reportes mensuales"],
    ["Q3 Vulnerabilidades críticas y altas abiertas", "Hallazgos SAST, DAST y pentest sin corregir.", "0 críticas", "D7, D9"],
    ["Q4 Éxito de despliegues", "Despliegues sin reversión ÷ despliegues totales.", "≥ 95 %", "D11 CI/CD"],
    ["Q5 Deuda técnica", "Elementos registrados en el plan de deuda técnica, abiertos y cerrados por periodo.", "Tendencia decreciente", "D6"],
], [1.7, 2.6, 1.4, 1.3], sz=15)

# ---- 3 ----
page_break()
h1("3. Transacciones críticas")
p("Se consideran críticas las operaciones de mayor uso o que bloquean el trabajo diario de funcionarios ESU, entidades y talleres. Cada transacción agrupa las llamadas al API que el front hace para completarla:")
table(["ID", "Transacción", "Llamadas al API", "Tipo", "Meta p95"], [
    ["T1", "Inicio de sesión", "/api/v2/seg/tokauth", "Lectura", "< 2 s"],
    ["T2", "Bandeja de órdenes de trabajo", "/api/v1/ot/findEntriesOrdenTrabajo", "Lectura", "< 2 s"],
    ["T3", "Consulta del detalle de una OT", "/api/v1/ot/findOrdenTrabajo, findEntriesRepuestosOt, findEntriesServiciosOt, findEntriesTrazabilidadOt", "Lectura", "< 2 s cada llamada"],
    ["T4", "Búsqueda en el catálogo de repuestos", "/api/v1/rep/findEntriesRepuestosPorTipoVehiculo (178.000 repuestos)", "Lectura", "< 2 s"],
    ["T5", "Consulta de vehículos", "/api/v1/ent/findEntriesVehiculo", "Lectura", "< 2 s"],
    ["T6", "Tablero de control e indicadores", "/api/v1/ot/getDataTableroControl, getReportesDashboard", "Lectura", "< 2 s"],
    ["T7", "Registro de repuestos y servicios en una OT", "/api/v1/ot/saveRepuestosOt, saveServiciosOt", "Escritura", "< 2 s"],
    ["T8", "Exportación de reportes CSV", "/api/v1/repo/generarReporte (asíncrono, con consulta periódica del estado)", "Asíncrona", "Solicitud < 2 s; archivo listo < 5 min"],
], [0.4, 1.6, 2.8, 0.8, 1.1], sz=15)
p("T1 a T6 se incluyen en el script de carga. T7 y T8 modifican datos o generan archivos y se validan con pruebas funcionales en el ambiente de pruebas; en producción se miden con los registros de acceso del balanceador (sección 7.2).")

# ---- 4 ----
page_break()
h1("4. Línea base medida (27/09/2026 – 27/10/2026)")
h2("4.1 Disponibilidad")
table(["Verificación", "Qué comprueba", "Minutos con falla", "Disponibilidad"], [
    ["Health check de Route 53 (4 regiones, cada 30 s)", "Que el front entregue un archivo estático (logo) por HTTPS.", "25", "99,94 %"],
    ["Instancias saludables del API en el balanceador", "Que el API Gateway responda al health check del ALB.", "12", "99,97 %"],
], [2, 2.4, 1.2, 1.2], sz=15)
p("La única indisponibilidad del periodo ocurrió la noche del 16 al 17 de octubre de 2026 (23:10–00:30), durante la migración de la plataforma de EKS a EC2. Fuera de ese evento no hubo minutos con falla. El periodo **cumple la meta del 99,9 %**.")
p("**Limitación de la medición actual:** las dos verificaciones solo comprueban que el servidor web y el gateway respondan. No ejecutan una transacción de negocio. Por eso no registraron como indisponibilidad los 580 errores 5XX que el balanceador devolvió el 21/10/2026 entre las 13:00 y las 16:00. La métrica M1 exige una verificación sintética que inicie sesión y consulte el API (sección 7.1).")
h2("4.2 Tiempo de respuesta")
image("g3-p95-diario.png", "Figura 1. Tiempo de respuesta p95 del API por día.", 3.0)
table(["Periodo", "Plataforma", "p50", "p95 diario", "p99 diario"], [
    ["27/09 – 16/10/2026", "EKS (anterior)", "≈ 15 ms", "0,05 – 1,19 s", "0,09 – 2,33 s"],
    ["17/10 – 27/10/2026", "EC2 (actual)", "≈ 10 ms", "0,03 – 0,33 s", "0,06 – 0,84 s"],
], [1.8, 1.4, 1, 1.4, 1.4])
p("Desde la migración, el 95 % de las solicitudes se atiende en menos de 0,33 s y el 99 % en menos de 0,84 s. **El agregado del API cumple con holgura la meta de 2 s.** El dato es agregado: CloudWatch no separa el tiempo por transacción, por lo que M2 se medirá con los registros de acceso del balanceador (sección 7.2) y con las pruebas de carga.")
p("**Optimización puntual (T4, catálogo de repuestos).** La transacción de búsqueda en el catálogo de repuestos por tipo de vehículo (T4, sobre 2,7 M de filas) tenía un p95 cercano a 4 s por un filtro de texto que recorría toda la tabla. El 08/12/2026 se desplegó en producción la optimización (índices GIN pg_trgm + reescritura del filtro a subconsulta IN, más el índice faltante de smpaot_trazabilidadot): el conteo de paginación bajó de 4.377 ms a ~432 ms (≈ ×10) usando Bitmap Index Scan, con los mismos resultados. La transacción queda dentro de la meta de 2 s (REN-03/SC-03; detalle en el D7 y el D6).")
h2("4.3 Errores y demanda")
table(["Indicador", "Valor del periodo"], [
    ["Solicitudes atendidas", "1.418.780 (promedio 45.767 por día)"],
    ["Pico por minuto", "865 solicitudes (21/10/2026, 14:30)"],
    ["Errores 5XX del balanceador", "1.118 (0,08 % del total); 1.087 concentrados el 17/10 y el 21/10"],
    ["Errores 5XX de la aplicación", "76 (0,005 % del total)"],
], [2.5, 4.5])

# ---- 5 ----
h1("5. Concurrencia mínima propuesta")
p("Hoy no se mide el número de usuarios simultáneos. Para estimarlo se usa el pico de 865 solicitudes por minuto y el comportamiento del front: un usuario activo genera entre 6 y 12 solicitudes por minuto entre llamadas al API y recursos estáticos. Con esos valores, el pico observado corresponde a **entre 70 y 145 usuarios activos al mismo tiempo**.")
p("Se propone fijar la **concurrencia mínima soportada en 150 usuarios concurrentes** que ejecutan el recorrido típico (sección 6.3), cumpliendo p95 < 2 s por transacción y menos de 1 % de errores. Ese valor cubre el pico observado con margen. La capacidad máxima (M6) se estimará con el uso de recursos medido en la carga nominal; la prueba de estrés hasta el punto de quiebre se ejecuta solo en un ambiente aislado de producción. El valor debe ser aprobado por la ESU y quedará en el SLA (D4).")

# ---- 6 ----
page_break()
h1("6. Metodología de pruebas de carga")
h2("6.1 Herramienta")
p("Se usa **k6** (Grafana Labs, código abierto). Los escenarios se escriben como scripts versionados en el repositorio, se ejecutan desde la línea de comandos o desde el pipeline de CI/CD (D11) y generan un resumen JSON con percentiles por transacción. Los criterios de aceptación están definidos en el propio script: si no se cumplen, la ejecución termina con error.")
h2("6.2 Perfiles de prueba")
table(["Perfil", "Usuarios virtuales", "Duración", "Objetivo", "Criterio de aceptación"], [
    ["Humo", "1", "1 min", "Verificar el script, el ambiente y las credenciales.", "0 errores."],
    ["Carga nominal", "0 → 150 en 5 min; 150 sostenidos 20 min", "27 min", "Validar M2, M4, M5 y M7 con la concurrencia mínima.", "p95 < 2 s por transacción; errores < 1 %; CPU < 70 %; memoria < 80 %."],
    ["Estrés", "100 → 400 en escalones de 100 cada 10 min", "43 min", "Encontrar el punto de quiebre (M6) y el recurso que se agota primero.", "Se documenta el escalón en que se incumple M2 o M4."],
    ["Picos", "20 → 300 en 30 s; 3 min sostenidos; vuelta a 20", "10 min", "Comportamiento ante un salto brusco (inicio de jornada, cierre de mes).", "Sin caídas; recuperación de p95 < 2 s en menos de 2 min tras el pico."],
    ["Resistencia", "105 (70 % de la meta) sostenidos", "2 h", "Detectar fugas de memoria o de conexiones a la base de datos.", "Sin crecimiento sostenido de memoria ni de conexiones; p95 estable."],
], [1, 1.6, 0.7, 2, 2], sz=14)
p("En producción se ejecutan los perfiles ajustados de la sección 6.4: sin estrés, picos hasta 150 usuarios y resistencia de 1 hora.")
h2("6.3 Recorrido del usuario virtual")
p("Cada usuario virtual inicia sesión (T1) y luego repite el siguiente recorrido, con una pausa aleatoria de 3 a 8 segundos entre acciones, que representa el tiempo de lectura de un usuario real:")
bullets([
    "Abre la bandeja de órdenes de trabajo (T2).",
    "Consulta el detalle de la primera OT de la bandeja: datos, repuestos, servicios y trazabilidad (T3).",
    "Busca un repuesto en el catálogo (T4).",
    "Consulta la lista de vehículos (T5).",
    "Una de cada tres iteraciones consulta el tablero de control con los últimos 90 días (T6).",
    "Renueva la sesión cada 30 iteraciones.",
])
p("El script solo consulta información: no crea, modifica ni elimina registros.")
h2("6.4 Ambiente de ejecución")
p("Las pruebas se ejecutan **contra producción en una ventana nocturna**, con autorización escrita de la ESU, **después de la actualización a PostgreSQL 17** (fase F0 del D5). Así la línea base queda medida sobre la versión de la base de datos que seguirá en uso y sirve además como validación de esa actualización.")
table(["Elemento", "Configuración"], [
    ["Ventana", "De 23:00 a 03:00, dentro de la ventana de mantenimiento del D4 (19:00–06:00), con aviso de 3 días hábiles. Entre las 23:00 y las 04:00 el tráfico real promedia ≈ 1.150 solicitudes por hora, frente a ≈ 3.800 a las 9:00 (CloudWatch, mayo–octubre de 2026)."],
    ["Fecha", "Después de la fase F0 del D5; se estima para diciembre de 2026."],
    ["Perfiles", "Humo (1 usuario); carga nominal (150 usuarios, 27 min); picos de 20 a 150 usuarios (10 min); resistencia con 105 usuarios durante 1 hora. **El perfil de estrés no se ejecuta en producción.**"],
    ["Detención automática", "k6 detiene la prueba si durante 1 minuto el p95 de cualquier transacción supera 3 s o los errores superan el 2 %."],
    ["Detención manual", "El operador detiene la prueba si la CPU de la base de datos supera el 80 % o la del servidor el 85 %, si un usuario reporta fallas o si alguna alarma se activa."],
    ["Datos", "El script solo consulta: no crea, modifica ni elimina registros. Usa un usuario técnico creado para la prueba, que se desactiva al terminar. Solo se generan los registros de inicio de sesión."],
    ["Generador de carga", "k6 en una instancia temporal de la misma región, para que la red no distorsione los tiempos (< USD 2 por campaña)."],
    ["Indicadores del SLA", "La ventana se registra como mantenimiento programado y el tráfico de la prueba se excluye de los indicadores del mes (D17)."],
], [1.6, 5])
p("**Limitaciones:** en producción no se busca el punto de quiebre (M6) ni se prueba el pico de 300 usuarios; la capacidad máxima se estima a partir del uso de recursos durante la carga nominal. Esas pruebas se harán cuando exista el ambiente de pruebas independiente de producción (D16). Si la ESU prefiere no cargar producción, la alternativa es una réplica temporal aislada (imagen del servidor y restauración de la base), con un costo menor a USD 10 por campaña.")
h2("6.5 Procedimiento")
for paso in [
    "1. Autorización escrita de la ESU de la fecha, la ventana y la concurrencia meta.",
    "2. Aviso del mantenimiento según el D4 y creación del usuario técnico de prueba.",
    "3. Verificación previa: servicios saludables, snapshot reciente de la base de datos y tablero de CloudWatch abierto durante toda la prueba.",
    "4. Perfil de humo.",
    "5. Perfiles de carga nominal y picos, en ese orden, con 10 minutos de reposo entre ellos.",
    "6. Perfil de resistencia (1 hora).",
    "7. Recolección de los resúmenes de k6 y de las métricas de CloudWatch del servidor y de la base de datos.",
    "8. Desactivación del usuario técnico y verificación del funcionamiento normal antes de cerrar la ventana.",
    "9. Informe de resultados (sección 9) e incorporación al D3 versión 1.1.",
]:
    p(paso, after=60)

# ---- 7 ----
page_break()
h1("7. Medición continua en producción")
h2("7.1 Disponibilidad (M1)")
bullets([
    "**Verificación sintética del API:** un canario de CloudWatch Synthetics que, cada 5 minutos, inicie sesión con un usuario técnico y consulte la bandeja de órdenes de trabajo. Mide la disponibilidad real del negocio, no solo del servidor web.",
    "**Health check de Route 53:** se mantiene, y se agrega uno sobre el endpoint de salud del API.",
    "**Cálculo mensual:** minutos en que la verificación sintética falla en dos ejecuciones consecutivas, descontando las ventanas de mantenimiento programado acordadas en el SLA (D4).",
    "**Alarmas:** notificación al equipo de soporte ante dos fallas consecutivas (D14).",
])
h2("7.2 Tiempo de respuesta por transacción (M2)")
p("Se activan los registros de acceso del balanceador hacia Amazon S3 y se consultan con Amazon Athena. Cada registro contiene la ruta y el tiempo de cada solicitud, lo que permite calcular el p95 de cada transacción crítica. La consulta queda en el repositorio (pruebas-carga/consulta-athena-p95.sql) y su resultado se incluye en el reporte mensual (D17). Costo estimado: menos de USD 5 al mes con el volumen actual.")
h2("7.3 Tablero")
p("Un tablero de CloudWatch reúne M1, M3, M4 y M7 en tiempo real. M2 se actualiza con la consulta de Athena del mes.")

# ---- 8 ----
h1("8. Estado y pendientes")
table(["Elemento", "Estado"], [
    ["Catálogo de métricas y metas", "Definido (este documento)."],
    ["Transacciones críticas", "Identificadas (T1–T8)."],
    ["Línea base de disponibilidad, tiempo de respuesta y errores", "Medida en producción (sección 4)."],
    ["Scripts de carga (T1–T6)", "Listos y verificados en sintaxis; no ejecutados."],
    ["Consulta de p95 por transacción", "Lista; requiere activar los registros de acceso del ALB."],
    ["Concurrencia mínima", "Propuesta: 150 usuarios. Pendiente de aprobación de la ESU."],
    ["Ambiente de ejecución", "Producción en ventana nocturna, después de la actualización a PostgreSQL 17. Pendiente de autorización escrita de la ESU (sección 6.4)."],
    ["Ejecución e informe de resultados", "Pendiente; se incorpora como versión 1.1."],
    ["Verificación sintética y tablero", "Pendiente; se implementa con el D14 (monitoreo)."],
], [3, 4])

# ---- 9 ----
page_break()
h1("9. Formato del informe de resultados")
p("Al ejecutar las pruebas se diligencian las siguientes tablas por cada perfil:")
table(["Transacción", "Solicitudes", "p50 (ms)", "p95 (ms)", "p99 (ms)", "Errores (%)", "Cumple"], [
    ["T1 Inicio de sesión", "", "", "", "", "", ""],
    ["T2 Bandeja de OT", "", "", "", "", "", ""],
    ["T3 Detalle de OT", "", "", "", "", "", ""],
    ["T4 Catálogo de repuestos", "", "", "", "", "", ""],
    ["T5 Vehículos", "", "", "", "", "", ""],
    ["T6 Tablero de control", "", "", "", "", "", ""],
], [2, 1, 0.8, 0.8, 0.8, 0.9, 0.8], sz=15)
table(["Recurso", "CPU prom. / máx.", "Memoria máx.", "Conexiones BD máx.", "Observación"], [
    ["Servidor de aplicaciones", "", "", "—", ""],
    ["Base de datos", "", "", "", ""],
], [1.8, 1.3, 1.2, 1.3, 1.8], sz=15)
h2("9.1 Archivos de soporte")
table(["Archivo", "Contenido"], [
    ["pruebas-carga/smpa-carga.js", "Script de k6 con los perfiles, el recorrido y los criterios de aceptación."],
    ["pruebas-carga/README.md", "Instrucciones de ejecución y variables."],
    ["pruebas-carga/consulta-athena-p95.sql", "Consulta del p95 y de errores por transacción en producción."],
    ["metricas-linea-base-20261027.txt", "Datos de CloudWatch usados en la sección 4."],
], [2.6, 4])
p("")
p("")

finish("Métricas de Calidad y Desempeño v1.1 - SMPAutomotor")
