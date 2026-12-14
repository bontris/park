"""Genera D6 - Plan de Gestión de Deuda Técnica y el registro en CSV.

Uso: python3 gen_d6.py <dir_plantilla_descomprimida> <dir_salida> <salida.docx>
El registro (REGISTRO) es la fuente única: se imprime en el Word y se exporta a
<dir_salida>/registro-deuda-tecnica.csv (separador ';', UTF-8 con BOM para Excel).
Indicadores medidos sobre el código el 27/10/2026.
"""
import csv, os, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from docx_lib import *

init(*sys.argv[1:4])
SALIDA = sys.argv[2]
FECHA = "27/10/2026"

# ID, categoría, descripción, evidencia, impacto, prioridad, estrategia, se atiende en, estado
REGISTRO = [
    ["DT-01", "Dependencias", "Framework SM de OSP International en binario, sin código fuente.", "15 JAR, ≈236 clases Java 8; 360 de 476 archivos Java lo usan; contiene la seguridad y el filtro JWT.", "Bloquea la actualización a Java 21 y Spring Boot 4; el código no es 100 % propiedad de la ESU.", "Crítica", "Reemplazo por smpa-commons con las mismas firmas, validado con pruebas de caracterización.", "D5 – F3", "Planificada"],
    ["DT-02", "Dependencias", "PostgreSQL 11 en soporte extendido de pago.", "RDS 11.22; fin del soporte extendido 31/03/2027; ≈ USD 292/mes por instancia.", "Actualización forzada por AWS y sobrecosto.", "Crítica", "Actualización mayor a PostgreSQL 17 con ensayo previo. Ensayo el 02/11/2026 y actualización de producción a 17.11 el 08/11/2026 sin diferencias (D5 v1.1, secciones 6.3 y 6.4).", "D5 – F0", "Cerrada", "", "08/11/2026"],
    ["DT-03", "Seguridad", "Credenciales en texto plano en el código y la configuración.", "23 archivos .properties con db.password y api.core.pwd.*; credenciales del API Gateway en environment.prod.ts del front.", "Exposición de credenciales a quien acceda al repositorio o al bundle web.", "Crítica", "Gestión centralizada de secretos y rotación de todas las credenciales. R-14 (06/12/2026) dejó una mitigación parcial en el repositorio y el 09/12/2026 se rotaron la clave JWT, la clave de servicio y la clave de base de datos, externalizadas como ${...} en smpa.env (SC-08). Faltan la limpieza del historial y el gestor de secretos gestionado.", "D13", "En curso: secretos rotados y externalizados (SC-08, 09/12/2026); falta limpiar historial y gestor gestionado"],
    ["DT-04", "Proceso", "Cambios en producción sin confirmar en el repositorio y binarios versionados.", "≈ 33 archivos modificados y archivos nuevos sin commit en la rama fix/reportes-y-ans-20260716; JAR en Park/; el remoto tuvo un force-push.", "El repositorio no refleja lo que corre en producción; riesgo de pérdida de cambios.", "Crítica", "Integrar y etiquetar la versión de producción; publicar en el repositorio institucional; retirar binarios del repositorio.", "D18, D11", "Planificada"],
    ["DT-05", "Dependencias", "Java 8, Spring Boot 2.1, Spring 5.1 y Hibernate 5.4 sin soporte.", "JAR desplegados de los 7 microservicios.", "Vulnerabilidades sin parche y librerías incompatibles con versiones vigentes.", "Alta", "Migración por microservicio a Java 21 y Spring Boot 4.", "D5 – F4", "Planificada"],
    ["DT-06", "Dependencias", "Librerías del back end con vulnerabilidades conocidas.", "jackson-databind 2.9.9, snakeyaml 1.18, postgresql 42.2.19, tomcat 9.0.39.", "Superficie de ataque conocida.", "Alta", "Parches dentro de la línea actual y luego migración. Fases 1/2/3 (R-12) desplegadas en producción: tomcat-embed 9.0.124, log4j 2.24.3, snakeyaml 1.33 y driver PostgreSQL en los 7 microservicios, y Spring Boot 3.3.13 en el API Gateway. El 10/12/2026 se cambiaron 3 librerías más por el escaneo OSV (SC-15) y se actualizaron las del front (0 críticas, SC-06). Los residuales (spring 5.1.x, hibernate 5.4 en los cores; rama SB 3.4/3.5 en el gateway) solo se cierran con el salto de framework mayor.", "D5 – F1, D7", "En curso: R-12 fases 1/2/3 + escaneo OSV (SC-15) en producción; residuales pendientes"],
    ["DT-07", "Dependencias", "Angular 13 y Node.js 16 sin soporte; librerías del front vulnerables.", "Angular 13.1.1; crypto-js 3.3.0; xlsx 0.18 (npm).", "Vulnerabilidades y dificultad para incorporar mejoras.", "Alta", "Actualización incremental a Angular 22; retirar xlsx y actualizar crypto-js.", "D5 – F1/F5", "Planificada"],
    ["DT-08", "Seguridad", "Registro de información sensible en la consola del navegador.", "1.289 console.log en el front; auth.service.ts imprime la respuesta completa del inicio de sesión (incluye el token).", "Fuga de tokens y datos en equipos compartidos.", "Alta", "Eliminar console.log del código de producción; logger con niveles desactivado en producción; regla de lint que lo impida.", "D7", "En curso: corrección lista sin desplegar (02/11/2026)"],
    ["DT-09", "Seguridad", "Credenciales fijas y cifrado TripleDES entre microservicios.", "Autenticación básica con usuario y clave fijos por servicio; utilidad Cipher del framework SM (23 usos).", "Algoritmo débil y credenciales compartidas sin rotación.", "Alta", "Credenciales desde el gestor de secretos; token de servicio o autenticación mutua.", "D13, D5 – F3", "Planificada"],
    ["DT-10", "Pruebas", "Las pruebas existentes no se ejecutan y no hay pruebas E2E.", "210 pruebas generadas omitidas con -DskipTests; 83 specs del front, 58 solo verifican que el componente se crea.", "Sin red de seguridad para cambios y migraciones.", "Alta", "Suite de regresión de transacciones críticas, pruebas de contrato del API y E2E.", "D10", "Planificada"],
    ["DT-11", "Arquitectura", "Tareas programadas disparadas desde el microservicio Seguridad.", "Cron cada minuto (notificaciones) y cada hora (ANS).", "Impide ejecutar varias instancias sin duplicar tareas.", "Alta", "Nodo líder en la Etapa 1; programador externo o bloqueo distribuido en la Etapa 2.", "D2", "Planificada"],
    ["DT-12", "Arquitectura", "Archivos en disco local del servidor.", "/sm/files en un volumen EBS de una sola instancia, sin snapshots programados.", "Impide escalar horizontalmente; riesgo de pérdida de adjuntos.", "Alta", "EFS en la Etapa 1, S3 en la Etapa 2; respaldo programado inmediato.", "D2, D15", "Planificada"],
    ["DT-13", "Infraestructura", "Infraestructura creada a mano y despliegue manual.", "Sin Terraform ni pipeline; despliegue por copia de JAR y reinicio.", "Entornos no replicables; errores y cortes en despliegues.", "Alta", "Terraform y pipeline de CI/CD con despliegue gradual.", "D11, D12", "Planificada"],
    ["DT-14", "Infraestructura", "Monitoreo desalineado con la plataforma actual.", "Alarmas sobre una instancia inexistente y la base anterior; health check sobre un archivo estático.", "Las fallas del API no se detectan.", "Alta", "Alarmas sobre los recursos actuales y verificación sintética del API.", "D14", "Planificada"],
    ["DT-15", "Datos", "Datos de vehículos fuera de catálogo y placas duplicadas.", "2.306 vehículos con marca o serie fuera del catálogo; 392 con clase inválida; placas activas duplicadas.", "Errores al asignar repuestos e inconsistencias en reportes.", "Alta", "Homologación de datos con la ESU y validaciones en el registro de vehículos.", "Mantenimiento evolutivo", "En curso"],
    ["DT-16", "Código", "Regla de negocio retirada en caliente.", "Validación de marca y serie entre el repuesto y la OT retirada el 19/10/2026 y de nuevo el 07/12/2026 (hotfix en producción: el bloqueo reapareció e impedía agregar repuestos a una OT).", "La regla deseada por el negocio no se aplica.", "Media", "Reintroducir con comparación tolerante después de la homologación de datos (DT-15), de modo que no vuelva a bloquear casos legítimos.", "Mantenimiento evolutivo", "Pendiente de decisión ESU"],
    ["DT-17", "Código", "Clases de gran tamaño con múltiples responsabilidades.", "18 clases de más de 1.000 líneas; OtCoreBusinessImpl 3.638, OtController 2.264, RepuestosController 2.128, RepuestosCoreBusinessImpl 2.067, SeguridadCoreBusinessImpl 2.050.", "Difícil de probar y de modificar sin efectos colaterales.", "Media", "Extraer servicios por caso de uso con pruebas previas (refactorización incremental).", "D5 – F4", "Identificada"],
    ["DT-18", "Código", "Manejo genérico de excepciones.", "623 bloques catch (Exception/Throwable) en el back end.", "Errores ocultos y diagnósticos pobres.", "Media", "Excepciones específicas y manejador global de errores al migrar cada servicio.", "D5 – F4", "Identificada"],
    ["DT-19", "Código", "Código generado por una herramienta que ya no está disponible.", "377 archivos con marcadores SM-APPBUILDER que mezclan código generado y manual.", "No se puede regenerar; los marcadores confunden el mantenimiento.", "Media", "Tratar todo el código como manual; retirar marcadores durante la migración.", "D5 – F3/F4", "Identificada"],
    ["DT-20", "Arquitectura", "Acoplamiento síncrono y dependencias cíclicas entre microservicios.", "Seguridad, OT y Reportes se invocan entre sí (D1, sección 4.1).", "Fallas en cascada y orden de arranque obligatorio.", "Media", "Tiempos máximos, reintentos y cortacircuitos; eventos para notificaciones.", "D5 – F4, D2", "Identificada"],
    ["DT-21", "Código", "Código de demostración de la plantilla Fuse en producción.", "mock-api con 45 archivos y 28.090 líneas registrado en el módulo principal; módulos demo (academy, chat, contacts, mailbox, etc.).", "Peso del bundle y comportamiento inesperado si una ruta coincide con un mock.", "Media", "Retirar mock-api y módulos no usados.", "D5 – F5", "Identificada"],
    ["DT-22", "Código", "Vistas duplicadas de listas de OT.", "12 componentes de listas de órdenes de trabajo con lógica similar.", "Cada cambio se repite en 12 lugares.", "Media", "Componente de lista genérico parametrizado por estado y rol.", "D5 – F5", "Identificada"],
    ["DT-23", "Código", "Suscripciones RxJS sin liberar.", "803 subscribe frente a 115 unsubscribe/takeUntil en el front.", "Posibles fugas de memoria en sesiones largas.", "Media", "Patrón takeUntil/async pipe al migrar cada módulo.", "D5 – F5", "Identificada"],
    ["DT-24", "Datos", "Configuración sin interfaz de administración.", "Asociación contrato-organización y alta de contratos solo por SQL o script.", "Dependencia del proveedor para tareas operativas.", "Media", "Pantallas de administración de contratos y asociaciones.", "Mantenimiento evolutivo", "Identificada"],
    ["DT-25", "Infraestructura", "Recursos heredados y ambientes desactualizados.", "EKS, NAT Gateway y database-freetier encendidos sin uso; EC2 de pruebas detenido; ambiente antiguo con RDS pública en otra cuenta, sin los últimos cambios.", "Costo, superficie de ataque y confusión de ambientes.", "Media", "Retiro con snapshot final y aprobación de la ESU.", "D2 – Etapa 0", "Planificada"],
    ["DT-26", "Código", "Tipado débil en el front.", "437 usos de any en TypeScript.", "Errores que el compilador no detecta.", "Baja", "Tipar al tocar cada archivo (regla del boy scout); regla de lint para código nuevo.", "Continuo", "Identificada"],
    ["DT-27", "Código", "Comentarios pendientes y código comentado.", "TODO/FIXME: 74 en el back y 396 en el front; código comentado: 71 líneas en el back y 1.129 en el front.", "Ruido y decisiones sin cerrar.", "Baja", "Revisar: convertir en elementos del registro o eliminar.", "Continuo", "Identificada"],
    ["DT-28", "Documentación", "Documentación técnica desactualizada.", "Arquitectura de 2022 (actualizada en D1); READMEs generados; sin manual de operación vigente.", "Dependencia de conocimiento tácito.", "Baja", "Actualizar con cada entregable y con cada cambio (D5, sección 8).", "D1, D15", "En curso"],
    ["DT-29", "Datos", "Bases de datos de prueba dentro de la instancia de producción.", "La RDS de producción aloja 7 bases *_test (≈ 5,5 millones de filas, ≈ 880 MB) junto a las 7 de producción; detectado en el ensayo de PostgreSQL 17.", "Datos de prueba mezclados con producción, más superficie de exposición de datos personales y más costo.", "Media", "Trasladar las bases *_test al ambiente de pruebas independiente con datos anonimizados y retirarlas de producción.", "D16", "Identificada", "02/11/2026"],
    ["DT-30", "Infraestructura", "Protección contra borrado desactivada en la base de producción.", "database-freetier-new tiene DeletionProtection desactivado; detectado en el ensayo de PostgreSQL 17.", "Un error humano o de automatización puede eliminar la base de producción.", "Alta", "Activar la protección contra borrado y mantenerla en el código de infraestructura (D12).", "D5 – F0 (paso 7), D12", "Planificada", "02/11/2026"],
    ["DT-31", "Datos", "Índices faltantes y consultas sin filtro en el tablero y en conteos generales.", "Diagnóstico de SoftCaribbean (octubre de 2024): índices faltantes en tablas de OT, reportes, repuestos y seguridad (severidad alta) y consultas abiertas en el dashboard (media).", "Tiempos de respuesta que crecen con el volumen de datos.", "Media", "Optimización del catálogo de repuestos por tipo de vehículo (consulta T4, 2,7 M de filas): índices GIN pg_trgm y reescritura a subconsulta IN; desplegada en producción el 08/12/2026 (conteo ×10 con Bitmap Index Scan). Además se creó el índice faltante de smpaot_trazabilidadot por FK n_otid (EXPLAIN ~x660). Queda como mejora limitar por fechas o precalcular los conteos del tablero.", "Mantenimiento evolutivo", "En curso: REN-03/T4 e índices en producción (08/12/2026); límite/precálculo de conteos del tablero pendiente", "11/10/2024"],
    ["DT-32", "Datos", "Campos no utilizados y llaves foráneas faltantes.", "Diagnóstico de SoftCaribbean: campos sin uso en smparep_repuesto y smparep_serie; llaves foráneas faltantes en smpaot_ordentrabajo.", "Integridad de datos sin garantía en la base y modelo más difícil de mantener.", "Baja", "Depurar los campos tras verificar que no se usan y crear las llaves foráneas después de corregir los datos huérfanos.", "Mantenimiento evolutivo", "Identificada", "11/10/2024"],
    ["DT-33", "Código", "Defectos detectados por SonarQube en el back end.", "277 llamadas encadenadas a getBody() sin validar nulos; 4 flujos de archivo sin try-with-resources (Reportes y Media); comparaciones entre String y envolventes; excepciones declaradas sin uso (SoftCaribbean).", "Errores en tiempo de ejecución y fugas de recursos.", "Media", "Corregir con el análisis estático del pipeline (D11) y durante la migración de cada servicio.", "D5 – F3/F4, D11", "Identificada", "11/10/2024"],
    ["DT-34", "Código", "Problemas de usabilidad del front.", "Diagnóstico de SoftCaribbean: sin diseño responsive, menú de maestros desordenado, búsqueda avanzada y validaciones inconsistentes, carga de facturas sin validar el tipo de archivo, imágenes que no se muestran y colores de gráficas poco distinguibles.", "Errores de captura y uso limitado en dispositivos móviles.", "Media", "Atender en la migración del front (F5) y priorizar con la ESU las correcciones funcionales.", "D5 – F5, mantenimiento evolutivo", "Identificada", "11/10/2024"],
]

PRIO_ORD = {"Crítica": 0, "Alta": 1, "Media": 2, "Baja": 3}

# ---- Portada ----
for _ in range(2):
    p("")
p("PLAN DE GESTIÓN DE DEUDA TÉCNICA", jc="center", after=200, b=True, sz=34, color=AZUL)
p("SMPAutomotor", jc="center", after=60, b=True, sz=30)
p("Sistema de Mantenimiento del Parque Automotor", jc="center", after=600, sz=24)
table(["Campo", "Valor"], [
    ["Cliente", "ESU – Empresa para la Seguridad y Soluciones Urbanas"],
    ["Contrato", "Componente 3: Remediación y Actualización de Aplicativos – Parque Automotor"],
    ["Entregable", "D6 – Plan de gestión de deuda técnica: registro de código obsoleto, tareas pendientes y estrategia de refactorización"],
    ["Versión", "1.3"],
    ["Fecha", "8 de diciembre de 2026"],
    ["Elaborado por", "ZetaWifi S.A.S."],
    ["Anexo", "registro-deuda-tecnica.csv (registro editable)"],
    ["Clasificación", "Uso interno – Información confidencial"],
], [1, 3])
page_break()

h1("Control de cambios")
table(["Fecha", "Versión", "Descripción", "Autor"], [
    [FECHA, "1.0", "Versión inicial: método de gestión, indicadores de línea base y registro inicial con 28 elementos.", "ZetaWifi S.A.S."],
    ["08/11/2026", "1.1", "DT-02 se cierra con la actualización de producción a PostgreSQL 17.11 (08/11/2026). Se agregan DT-29 y DT-30 (hallazgos del ensayo de PostgreSQL 17) y DT-31 a DT-34 (diagnóstico de SoftCaribbean de octubre de 2024, incorporado al D7). DT-08 pasa a En curso con la corrección lista sin desplegar.", "ZetaWifi S.A.S."],
    ["08/12/2026", "1.2", "Avance de ejecución: DT-06 (dependencias del back end) pasa a En curso con las fases 1/2/3 de R-12 desplegadas en producción (06–07/12/2026); DT-16 (regla marca/serie) recoge el hotfix de producción del 07/12/2026; DT-31 (índices y consultas) pasa a En curso con la optimización REN-03/T4 validada en la réplica; DT-03 refleja la mitigación parcial de R-14 en el repositorio.", "ZetaWifi S.A.S."],
    ["14/12/2026", "1.3", "Avance de la ola 3: DT-31 recoge la optimización REN-03/T4 y los índices desplegados en producción (08/12/2026, conteo ×10); DT-03 pasa a En curso con la rotación y externalización de secretos (SC-08, 09/12); DT-06 suma el cambio de librerías por el escaneo OSV (SC-15) y la actualización del front (SC-06) del 10/12.", "ZetaWifi S.A.S."],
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
p("El contrato exige \"un plan de gestión de deuda técnica que registre código obsoleto durante la ejecución del contrato, tareas pendientes y la estrategia de refactorización asociada\". Este documento define cómo se identifica, registra, prioriza, atiende y reporta la deuda técnica de SMPAutomotor, y presenta el registro inicial levantado sobre el código y la infraestructura actuales.")
h2("1.2 Definiciones")
table(["Término", "Definición"], [
    ["Deuda técnica", "Decisión, atajo o desactualización del software o de la plataforma que hoy funciona, pero que aumenta el costo o el riesgo de los cambios futuros."],
    ["Código obsoleto", "Código, librería, framework o componente sin soporte vigente, sin uso, duplicado o que depende de una herramienta ya no disponible."],
    ["Interés de la deuda", "Costo adicional que se paga mientras la deuda no se resuelve: tiempo de cada cambio, incidentes, vulnerabilidades, sobrecostos."],
    ["Refactorización", "Cambio de la estructura interna del código que no altera su comportamiento externo, respaldado por pruebas."],
], [1.6, 5])

# ---- 2 ----
h1("2. Ciclo de gestión")
h2("2.1 Identificación")
table(["Fuente", "Cómo se detecta"], [
    ["Revisión de código", "Cada cambio se revisa antes de integrarse; lo que se acepta como atajo se registra."],
    ["Análisis estático y de dependencias", "En cada ejecución del pipeline (D11): reglas de calidad, duplicación, complejidad y librerías vulnerables u obsoletas."],
    ["Incidentes y soporte", "Cada análisis de causa raíz (D4) indica si la causa es una deuda técnica."],
    ["Pruebas", "Fallas recurrentes, áreas sin pruebas y pruebas frágiles."],
    ["Revisión de plataforma", "Revisión mensual de versiones, fechas de soporte y recursos de AWS (D4, mantenimiento preventivo)."],
], [2, 5])
h2("2.2 Clasificación")
table(["Categoría", "Ejemplos"], [
    ["Dependencias", "Frameworks, librerías, bases de datos o runtimes sin soporte o vulnerables."],
    ["Código", "Clases demasiado grandes, duplicación, manejo de errores, código muerto o comentado."],
    ["Arquitectura", "Acoplamiento, componentes que impiden escalar o desplegar de forma independiente."],
    ["Pruebas", "Ausencia de pruebas automatizadas o pruebas que no se ejecutan."],
    ["Seguridad", "Prácticas inseguras en el código o la configuración."],
    ["Infraestructura", "Recursos manuales, sin respaldo, sin monitoreo o sin uso."],
    ["Datos", "Datos inconsistentes o configuración que solo se puede cambiar por SQL."],
    ["Proceso y documentación", "Control de versiones, despliegues y documentación desactualizada."],
], [1.6, 5])
h2("2.3 Priorización")
table(["Prioridad", "Criterio", "Plazo objetivo"], [
    ["Crítica", "Riesgo de seguridad o de continuidad del servicio, fecha límite externa, o bloqueo de otros entregables.", "Plan en curso en el mes siguiente; resolución en el trimestre."],
    ["Alta", "Afecta la estabilidad, la seguridad o el costo, o hace lento cada cambio en un área de uso frecuente.", "Planificada en el semestre."],
    ["Media", "Afecta la mantenibilidad de áreas específicas.", "Se atiende junto con cambios en el área o en la migración."],
    ["Baja", "Impacto menor, sin riesgo operativo.", "Mejora continua (regla del boy scout)."],
], [1, 3.8, 2.2])
p("La prioridad se calcula con el impacto (en la operación, la seguridad o el costo) y la urgencia (fechas límite, frecuencia de cambios en el área). Se revisa mensualmente con la ESU.")
h2("2.4 Registro")
p("Cada deuda se registra con: identificador, categoría, descripción, evidencia, impacto, prioridad, estrategia, entregable o fase en que se atiende, estado, fecha de detección, responsable y fecha de cierre. El registro vive en el repositorio (registro-deuda-tecnica.csv) y se puede abrir y editar en Excel.")
h2("2.5 Estados")
table(["Estado", "Significado"], [
    ["Identificada", "Registrada y priorizada, sin fecha de atención."],
    ["Planificada", "Asignada a un entregable, fase o iteración con fecha."],
    ["En curso", "En ejecución."],
    ["Pendiente de decisión ESU", "Requiere una definición funcional o una aprobación de la ESU."],
    ["Resuelta", "Corregida, desplegada y verificada; se documenta la evidencia."],
    ["Aceptada", "La ESU decide convivir con ella; se documenta el motivo y se revisa cada semestre."],
], [2, 5])
h2("2.6 Gobierno y capacidad")
bullets([
    "**Revisión mensual** del registro en la reunión de seguimiento del contrato; los cambios de estado se reportan en el informe mensual (D17).",
    "**Capacidad reservada:** al menos el 20 % del esfuerzo de mantenimiento evolutivo de cada mes se dedica a deuda técnica, empezando por las prioridades Crítica y Alta.",
    "**No crear deuda nueva sin registrarla:** si por urgencia se acepta un atajo, se registra antes de cerrar el cambio.",
    "**Regla del boy scout:** al modificar un archivo se corrige la deuda de prioridad Baja que esté en él (tipado, comentarios, logs).",
])

# ---- 3 ----
page_break()
h1("3. Indicadores de línea base (27/10/2026)")
p("Medidos directamente sobre el código fuente y los artefactos desplegados. Se recalculan cada mes con el análisis estático del pipeline (D11) para mostrar la tendencia:")
table(["Indicador", "Back end (Java)", "Front end (Angular)"], [
    ["Tamaño del código de la aplicación", "440 archivos, ≈ 100.750 líneas", "486 archivos TypeScript, ≈ 86.400 líneas (sin mock-api)"],
    ["Dependencia de componentes sin soporte", "Java 8, Spring Boot 2.1, framework SM binario", "Angular 13, Node.js 16"],
    ["Archivos que dependen del framework SM", "360 de 476 (76 %)", "—"],
    ["Clases o componentes de más de 1.000 líneas", "18", "1 (ordentrabajo-editar, 1.136 líneas)"],
    ["Bloques catch genéricos", "623", "—"],
    ["Comentarios TODO / FIXME", "74", "396"],
    ["Líneas de código comentado", "71", "1.129"],
    ["Instrucciones de log a consola", "0", "1.289 (console.log)"],
    ["Usos de tipo any", "—", "437"],
    ["Código de plantilla sin uso", "—", "45 archivos, 28.090 líneas (mock-api)"],
    ["Pruebas automatizadas que se ejecutan", "0 (210 omitidas)", "83 specs; 58 solo verifican la creación del componente"],
    ["Credenciales en texto plano", "23 archivos de configuración", "Credenciales del API Gateway en el bundle"],
], [2.2, 2.3, 2.5], sz=15)

# ---- 4 ----
page_break()
h1("4. Registro inicial de deuda técnica")
crit = sum(1 for r in REGISTRO if r[5] == "Crítica")
alta = sum(1 for r in REGISTRO if r[5] == "Alta")
media = sum(1 for r in REGISTRO if r[5] == "Media")
baja = sum(1 for r in REGISTRO if r[5] == "Baja")
p(f"El registro inicial tiene **{len(REGISTRO)} elementos**: {crit} de prioridad Crítica, {alta} Alta, {media} Media y {baja} Baja. La versión completa, con la evidencia y el impacto de cada uno, está en el archivo registro-deuda-tecnica.csv y en el anexo A.")
table(["ID", "Categoría", "Deuda técnica", "Prioridad", "Se atiende en", "Estado"],
      [[r[0], r[1], r[2], r[5], r[7], r[8]] for r in sorted(REGISTRO, key=lambda r: (PRIO_ORD[r[5]], r[0]))],
      [0.6, 1.35, 2.85, 0.8, 1.1, 1.05], sz=14)

# ---- 5 ----
page_break()
h1("5. Estrategia de refactorización")
h2("5.1 Principios")
bullets([
    "**Primero las pruebas:** ninguna refactorización de código de negocio se hace sin pruebas que fijen el comportamiento actual (D10). En el código heredado se usan pruebas de caracterización: registran lo que el sistema hace hoy, aunque no esté documentado.",
    "**Pasos pequeños y desplegables:** cada refactorización se integra y se despliega por separado de los cambios funcionales, para que una falla se pueda aislar y revertir.",
    "**Por microservicio:** la migración y la refactorización avanzan un servicio a la vez (D5, sección 3.5).",
    "**Automatizar lo mecánico:** los cambios repetitivos (javax a jakarta, APIs de Spring, formato) se hacen con herramientas de reescritura como OpenRewrite, no a mano.",
    "**Medir:** el análisis estático del pipeline muestra si la deuda baja; la meta es que ningún cambio agregue problemas críticos nuevos.",
])
h2("5.2 Estrategia por tipo de deuda")
table(["Tipo", "Estrategia", "Elementos"], [
    ["Framework privado", "Reemplazo compatible (mismas clases y firmas) en un módulo propio, validado con pruebas de caracterización, antes de cambiar de plataforma.", "DT-01, DT-09, DT-19"],
    ["Plataforma obsoleta", "Actualización por fases con versiones objetivo y reversión definidas (D5).", "DT-02, DT-05, DT-06, DT-07"],
    ["Clases grandes", "Extraer servicios por caso de uso (crear OT, ingreso, salida, presupuesto, garantías, facturación) detrás de la misma interfaz del controlador.", "DT-17"],
    ["Manejo de errores", "Excepciones de dominio específicas y un manejador global por servicio; los catch genéricos se reemplazan al migrar cada servicio.", "DT-18"],
    ["Duplicación en el front", "Componente genérico de lista de OT parametrizado por estado, columnas y acciones por rol.", "DT-22"],
    ["Código muerto o de plantilla", "Eliminación respaldada por análisis de uso y pruebas E2E.", "DT-21, DT-27"],
    ["Seguridad en el código", "Corrección inmediata y regla del pipeline que impida su reaparición (por ejemplo, prohibir console.log y secretos en el código).", "DT-03, DT-08"],
    ["Arquitectura", "Patrones de resiliencia y desacoplamiento progresivo según el plan de escalabilidad (D2).", "DT-11, DT-12, DT-20"],
    ["Datos", "Corrección acordada con la ESU, más validaciones que impidan nuevos datos inconsistentes.", "DT-15, DT-16, DT-24"],
], [1.5, 4, 1.3], sz=15)
h2("5.3 Prevención de nueva deuda")
table(["Control", "Aplicación"], [
    ["Puerta de calidad en el pipeline", "Análisis estático (por ejemplo, SonarQube): sin problemas críticos nuevos ni secretos en el código, y cobertura mínima en el código nuevo (D10, D11)."],
    ["Análisis de dependencias", "Alerta automática de librerías con vulnerabilidades o sin soporte."],
    ["Lista de revisión de código", "Pruebas incluidas, sin logs de datos sensibles, sin credenciales, manejo de errores, sin código comentado, registro de atajos aceptados."],
    ["Definición de terminado", "Un cambio está terminado cuando tiene pruebas, documentación actualizada y la deuda que generó está registrada."],
], [2, 5])

# ---- 6 ----
h1("6. Plan de atención")
table(["Periodo", "Elementos", "Resultado esperado"], [
    ["Noviembre – diciembre de 2026", "DT-02, DT-03, DT-04, DT-06, DT-07 (librerías del front), DT-08, DT-14, DT-25, DT-30", "Base de datos vigente, credenciales fuera del código, repositorio al día, logs sensibles eliminados, monitoreo correcto, recursos heredados retirados."],
    ["Primer trimestre de 2027", "DT-10, DT-11, DT-12, DT-13, DT-15, DT-29, DT-31, DT-32", "Suite de regresión, alta disponibilidad (D2), infraestructura como código y pipeline, datos homologados."],
    ["Segundo trimestre de 2027", "DT-01, DT-09, DT-19, DT-05 (inicio), DT-17, DT-18, DT-20, DT-33", "Framework propio y primeros microservicios en Java 21."],
    ["Segundo semestre de 2027", "DT-05 (fin), DT-07 (Angular), DT-21, DT-22, DT-23, DT-16, DT-24, DT-34", "Plataforma actualizada completa y front refactorizado."],
    ["Continuo", "DT-26, DT-27, DT-28", "Mejora continua en cada cambio."],
], [1.6, 2.4, 3])
p("Las fechas se ajustan a la duración del contrato y a la priorización mensual con la ESU. El avance se reporta con los indicadores de la sección 3 y el estado del registro.")

# ---- Anexo A ----
page_break()
h1("Anexo A. Registro detallado")
for r in REGISTRO:
    p(f"**{r[0]} · {r[2]}**", jc="left", after=60, keep=True)
    table(["Campo", "Detalle"], [
        ["Categoría / prioridad", f"{r[1]} / {r[5]}"],
        ["Evidencia", r[3]],
        ["Impacto", r[4]],
        ["Estrategia", r[6]],
        ["Se atiende en / estado", f"{r[7]} / {r[8]}"],
    ], [1.6, 5.4], sz=15)
p("")
p("")

finish("Plan de Gestión de Deuda Técnica v1.3 - SMPAutomotor")

# ---- CSV ----
with open(os.path.join(SALIDA, "registro-deuda-tecnica.csv"), "w", encoding="utf-8-sig", newline="") as fh:
    w = csv.writer(fh, delimiter=";")
    w.writerow(["ID", "Categoría", "Descripción", "Evidencia", "Impacto", "Prioridad", "Estrategia", "Se atiende en", "Estado", "Fecha de detección", "Responsable", "Fecha de cierre"])
    for r in REGISTRO:
        w.writerow(r[:9] + [r[9] if len(r) > 9 and r[9] else FECHA, "ZetaWifi S.A.S.", r[10] if len(r) > 10 else ""])
print("csv ok")
