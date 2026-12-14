"""Genera D0 - Acta de Alcance y Estado del Contrato (Componente 3, Parque Automotor).

Uso: python3 gen_d0.py <dir_plantilla_descomprimida> <dir_salida> <salida.docx>
Estado de los entregables D1–D18 al 27/10/2026. Los datos entre corchetes los completa la ESU.
"""
import os, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from docx_lib import *

init(*sys.argv[1:4])

# ---- Portada ----
for _ in range(2):
    p("")
p("ACTA DE ALCANCE Y ESTADO DEL CONTRATO", jc="center", after=200, b=True, sz=34, color=AZUL)
p("SMPAutomotor", jc="center", after=60, b=True, sz=30)
p("Sistema de Mantenimiento del Parque Automotor", jc="center", after=600, sz=24)
table(["Campo", "Valor"], [
    ["Cliente", "ESU – Empresa para la Seguridad y Soluciones Urbanas"],
    ["Contrato", "Componente 3 – Remediación y actualización del aplicativo Parque Automotor"],
    ["Entregable", "D0 – Acta de alcance y estado de los entregables"],
    ["Versión", "1.2"],
    ["Fecha", "8 de diciembre de 2026"],
    ["Elaborado por", "ZetaWifi S.A.S."],
    ["Clasificación", "Uso interno – Información confidencial"],
], [1, 3])
page_break()

h1("Control de cambios")
table(["Fecha", "Versión", "Descripción", "Autor"], [
    ["27/10/2026", "1.0", "Alcance vigente del Componente 3, matriz de trazabilidad entre el contrato y los entregables D1–D18, estado de cumplimiento y decisiones pendientes de la ESU.", "ZetaWifi S.A.S."],
    ["08/12/2026", "1.1", "Actualización del estado de ejecución: PostgreSQL 17 en producción (08/11/2026) y remediación de seguridad en producción (olas 1–2: R-01 a R-14, incluido R-12 fases 1/2/3 de dependencias); hotfix funcional de OT (marca/serie) y optimización de desempeño REN-03/T4. Matrices de trazabilidad y criterios de cumplimiento actualizados; nueva categoría de estado “En ejecución / Desplegado”; pendientes de la ESU al día. Se añade el apartado 2.4 con el resumen de la remediación desplegada.", "ZetaWifi S.A.S."],
    ["14/12/2026", "1.2", "Incorporación de la ola 3 (09–10/12/2026): cierre del acceso público a la base de datos (SC-35), Actuator=health (#34), rotación de secretos y clave JWT (SC-08), BCrypt y auditoría de fallos (SC-16), auditoría de OT (SC-13), escaneo OSV (SC-15), validación de archivos (SC-19), pruebas automatizadas (SC-12) y REN-03/T4 en producción (08/12). Se ejecutó el pentest (D9). Apartado 2.4, matrices de trazabilidad, criterios de cumplimiento y lista de pendientes de la ESU actualizados: ya no quedan pendientes críticos de exposición.", "ZetaWifi S.A.S."],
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
h1("1. Objeto")
p("Esta acta deja constancia del alcance vigente del Componente 3 del contrato, que se ejecuta sobre la plataforma Parque Automotor (SMPAutomotor), y relaciona cada obligación del componente con el documento que la respalda y su estado al 8 de diciembre de 2026. Sirve como índice de la documentación entregada (D1 a D18) y como registro de las decisiones que dependen de la ESU.")

# ---- 2 ----
h1("2. Antecedentes y alcance")
h2("2.1 Componente 3 del contrato")
p("El Componente 3 incluye, para la plataforma Parque Automotor, documentación arquitectónica, escalabilidad, cumplimiento de ISO 27001 y de la Ley 1581 de 2012, métricas de calidad y desempeño, gestión de deuda técnica, entrega del código en repositorios institucionales, infraestructura como código, pruebas avanzadas de seguridad, ambiente de pruebas, SLA, soporte, actualización tecnológica, pruebas automatizadas, CI/CD, monitoreo y reportes mensuales.")
h2("2.2 Alcance vigente")
table(["Incluido", "Excluido"], [
    ["Plataforma SMPAutomotor: frontend Angular, API Gateway, 7 microservicios (Entidades, Media, OT, Parámetros, Reportes, Repuestos, Seguridad) y su base de datos PostgreSQL.", "Otros aplicativos y sistemas de la ESU, salvo sus integraciones con SMPAutomotor."],
    ["Infraestructura de AWS del aplicativo en la cuenta de la ESU (EC2, balanceador, RDS, almacenamiento, DNS y monitoreo del aplicativo).", "Gobierno de la cuenta de AWS a cargo de terceros (Control Tower y políticas corporativas administradas por Tigo/Millicom)."],
    ["Ambientes de producción y de pruebas del aplicativo.", "Equipos, redes y navegadores de los usuarios."],
    ["Soporte correctivo, preventivo y evolutivo; acompañamiento técnico; reportes mensuales.", ""],
], [3.5, 3.5], sz=15)
h2("2.3 Situación al 10/12/2026")
bullets([
    "Desde el 17/10/2026 producción corre en un servidor EC2 con Ubuntu detrás del balanceador de carga, con la base de datos database-freetier-new (D1). El clúster EKS anterior quedó sin tráfico.",
    "El 08/11/2026 producción se actualizó a PostgreSQL 17.11 (aprobación de la ESU, ventana nocturna), con snapshot de reversión y verificación funcional (D5).",
    "Entre el 06 y el 07/12/2026 se desplegó en producción la remediación de seguridad de las olas 1 y 2 (hallazgos R-01 a R-14, incluida la actualización de dependencias R-12 fases 1/2/3), con respaldo y reversión por cambio y sin tocar el balanceador, que quedó healthy en ambos grupos de destino (ver 2.4).",
    "Entre el 09 y el 10/12/2026 se desplegó en producción la ola 3: cierre del acceso público a la base de datos (SC-35), Actuator=health (#34), rotación de secretos y clave JWT (SC-08), hash BCrypt de contraseñas con límite por IP y auditoría de fallos (SC-16), auditoría de acceso de OT (SC-13), cambio de librerías por el escaneo OSV (SC-15), validación de archivos y fotos (SC-19) y pruebas automatizadas (309 pruebas, SC-12); además se ejecutó la prueba de penetración (D9) (ver 2.4).",
    "Se atendieron en producción un hotfix funcional de órdenes de trabajo (validación de marca/serie al agregar repuestos) y la optimización de desempeño del catálogo de repuestos (REN-03/T4), esta última desplegada en producción el 08/12/2026 (conteo ×10).",
    "Se han entregado reportes mensuales de actividades de mayo a octubre de 2026 (carpeta Informes).",
    "Disponibilidad medida de mayo a octubre: 100 % de mayo a septiembre y 99,94 % en octubre (D17).",
])
h2("2.4 Remediación de seguridad desplegada en producción")
p("Las olas 1, 2 y 3 del plan de remediación (D7) están desplegadas y verificadas en producción. El detalle técnico, las evidencias y los respaldos de reversión están en el Plan de Remediación, en la carpeta Evidencias-20261206 y en el D7 v1.3. Resumen:")
bullets([
    "**Aislamiento por organización (OWASP A01):** el API ya exige un token válido y la consulta se confina a la organización del token en órdenes de trabajo, usuarios y entidades (R-01, R-02, R-04), con auditoría de acceso y tablero acotado (SC-13 #24). La prueba de penetración (D9, 10/12) confirmó el aislamiento salvo el hallazgo PT-H1 (BFLA en seg); el bloqueo general espera la decisión de la ESU sobre organizaciones duplicadas.",
    "**Exposición y endurecimiento:** rutas de gestión y documentación del API bloqueadas en Apache y flota ligada a loopback (R-05), con exposure.include=health aplicado (#34); cabeceras de seguridad y ocultación de la versión del servidor (R-07); errores sin detalle interno (R-09); sin enumeración de usuarios (R-10); la lista de usuarios ya no devuelve el hash (R-03); confinamiento de rutas en Media contra path traversal (R-13).",
    "**Autenticación (OWASP A07):** contraseñas con hash BCrypt (#27), límite de intentos por IP (#28) y auditoría de fallos de inicio de sesión (#29), sobre el bloqueo temporal ya existente (R-11); la cuenta osp quedó deshabilitada.",
    "**Base de datos (cerrado):** la base de datos de producción dejó de ser accesible desde Internet el 10/12/2026 (SC-35): PubliclyAccessible=false y grupo de seguridad 5432 solo para el peering; el acceso administrativo es por túnel SSH. Era el pendiente crítico y queda resuelto.",
    "**Dependencias (OWASP A06):** Tomcat 9.0.124, log4j 2.24.3, snakeyaml 1.33 y el driver de PostgreSQL en los 7 microservicios, y Spring Boot 3.3.13 en el API Gateway (R-12 fases 1/2/3); el 10/12 se cambiaron 3 librerías más por el escaneo OSV (SC-15) y se actualizaron las del front (0 críticas, SC-06). Quedan residuales que solo se cierran con el salto de framework mayor.",
    "**Secretos:** .gitignore y des-trackeo de artefactos sensibles (R-14); el 09/12 se rotaron la clave JWT, la clave de servicio y la clave de base de datos, externalizadas como ${...} en smpa.env (SC-08). Resta limpiar el historial del repositorio y pasar a un gestor de secretos gestionado (D13).",
    "**Archivos y pruebas:** lista blanca de tipo de archivo en la carga de facturas y corrección de las fotos de vehículo (SC-19); suite de pruebas automatizadas en todos los subproyectos (309 pruebas, cobertura ≈ 44 %, SC-12).",
])

# ---- 3 ----
h1("3. Matriz de trazabilidad")
p("Estado: **Documentado** (describe lo existente con evidencia), **En ejecución / Desplegado** (hay cambios ejecutados y verificados en producción), **Plan** (diseño o plan entregado; la ejecución está pendiente), **Pendiente ESU** (requiere una decisión o insumo de la ESU para avanzar).")
h2("3.1 Obligaciones generales")
table(["Obligación del contrato", "Documento", "Estado"], [
    ["Documentación arquitectónica: componentes, dependencias y despliegue en AWS", "D1", "Documentado"],
    ["Plan de escalabilidad horizontal y vertical", "D2", "Plan"],
    ["Cumplimiento de ISO 27001 y de la Ley 1581 de 2012", "D8", "Plan (matriz de brechas)"],
    ["Métricas: < 2 s en transacciones críticas, concurrencia mínima, disponibilidad ≥ 99,9 %", "D3, D17", "Metodología y línea base; optimización REN-03/T4 en producción (08/12/2026, conteo ×10); pruebas de carga pendientes"],
    ["Plan de gestión de deuda técnica", "D6", "Plan con registro de ítems; varios cerrados/desplegados"],
    ["Código, librerías, configuraciones y artefactos en repositorios institucionales", "D18", "Pendiente ESU (organización GitHub)"],
    ["Infraestructura como código (Terraform o CloudFormation) y trazabilidad en AWS", "D12", "Plan"],
    ["Pentesting y análisis SAST/DAST", "D9", "Ejecutado el 10/12/2026 sobre la réplica; informe entregado (D9): 1 Alta (PT-H1), 2 Medias"],
], [4, 1, 2], sz=15)
h2("3.2 Requerimientos funcionales")
table(["Requerimiento", "Documento", "Estado"], [
    ["Operación continua y estable en producción", "D1, D15, D17", "Documentado; disponibilidad medida ≥ 99,9 %"],
    ["Mecanismos de control y pruebas", "D10, D11", "Plan"],
    ["Ambiente de pruebas en AWS", "D16", "Plan; contención urgente del servidor de pruebas pendiente de aprobación"],
    ["SLA de disponibilidad, soporte y tiempos de respuesta", "D4", "Pendiente ESU (aprobación del SLA)"],
    ["Soporte correctivo, preventivo y evolutivo", "D4, D15, D17", "En ejecución; registro de casos desde 01/11/2026"],
    ["Acompañamiento en transición, evolución y gestión de cambios", "D4, D5, D11", "En ejecución"],
], [4, 1.2, 1.8], sz=15)
h2("3.3 Requerimientos técnicos")
table(["Requerimiento", "Documento", "Estado"], [
    ["Cerrar vulnerabilidades críticas de los diagnósticos 202400136, 202400137 y 202400138", "D7", "En ejecución: olas 1–3 desplegadas en producción (D7 v1.3); base de datos pública cerrada (SC-35) y pentest ejecutado (D9). Residuales por el salto de framework mayor"],
    ["Buenas prácticas de seguridad en desarrollo y despliegue", "D7, D9, D11", "Plan"],
    ["Gestión centralizada de credenciales y secretos", "D13", "Plan"],
    ["Autenticación, autorización, trazabilidad y monitoreo", "D8, D13, D14", "Plan"],
    ["Migrar a versiones vigentes (Java, Angular, PostgreSQL)", "D5", "En ejecución: PostgreSQL 17.11 en producción (08/11/2026) y Spring Boot 3.3.13 en el API Gateway (R-12); Java y Angular pendientes del salto de framework (D5)"],
    ["Sustituir librerías privadas u obsoletas (framework SM)", "D5, D6", "Plan; dependencias de los microservicios actualizadas dentro de la línea actual (R-12 fases 1/2/3 en producción)"],
    ["Compatibilidad y estabilidad tras las mejoras", "D10, D16", "Plan"],
    ["Plan de pruebas automatizadas y mejora de cobertura", "D10", "Plan"],
    ["Pipeline CI/CD con controles de seguridad y capacitación", "D11", "Plan; requiere el repositorio institucional (D18)"],
    ["Mantenimiento correctivo, preventivo y evolutivo", "D4, D15", "En ejecución"],
    ["Monitoreo y alertamiento", "D14", "Plan"],
    ["Reportes mensuales de estado, incidencias, mejoras y disponibilidad", "D17", "Plantilla v2 entregada; primer reporte v2 en diciembre de 2026"],
], [4, 1.2, 1.8], sz=15)
h2("3.4 Entregables del contrato")
table(["Entregable", "Documento", "Estado"], [
    ["Informe de remediación de vulnerabilidades y validación posterior", "D7", "En ejecución: olas 1–3 desplegadas en producción (D7 v1.3); pentest ejecutado (D9)"],
    ["Plan de actualización tecnológica con documentación de cambios", "D5", "Plan entregado; F0 (PostgreSQL 17) ejecutada en producción"],
    ["Pipeline de CI/CD implementado y funcional", "D11", "Estrategia entregada; workflows de GitHub Actions en el repositorio (ejecución supeditada a habilitar Actions en la cuenta)"],
    ["Pruebas automatizadas con evidencias de cobertura", "D10", "En ejecución: 309 pruebas en todos los subproyectos, cobertura ≈ 44 % (SC-12); E2E con Playwright en el plan"],
    ["Documentación técnica y manuales de administración y soporte", "D1–D18, D15", "Entregado; pendiente de validación de la ESU"],
    ["Reportes mensuales de SLA e incidencias", "D17", "Plantilla y actualización mayo–octubre entregadas"],
], [3.6, 1.2, 2.2], sz=15)

# ---- 4 ----
h1("4. Criterios de cumplimiento")
table(["Criterio del contrato", "Situación actual", "Cómo se cierra"], [
    ["Aplicaciones en versiones actualizadas, seguras y soportadas", "Parcial: PostgreSQL 17.11 (soporte hasta 2030) y API Gateway en Spring Boot 3.3.13. Los 7 microservicios siguen en Java 8 y Spring Boot 2.1 y el front en Angular 13, fuera de soporte.", "Salto de framework mayor (fases del D5)."],
    ["Eliminación o mitigación de vulnerabilidades críticas", "En ejecución: olas 1–3 desplegadas en producción (aislamiento por organización, Actuator cerrado, base de datos no pública (SC-35), contraseñas con BCrypt, secretos rotados, dependencias R-12/OSV). El pentest del D9 (10/12) dejó 1 Alta (PT-H1) y 2 Medias; sin pendientes críticos de exposición.", "Corregir PT-H1 (autorización en seg), gestor de secretos (D13) y salto de framework (D5)."],
    ["Mecanismos de despliegue y pruebas automatizadas", "No disponibles; despliegue manual (con respaldo y reversión por cambio).", "D10, D11 y D18."],
    ["Cumplimiento de SLA en disponibilidad y tiempos de respuesta", "Disponibilidad medida ≥ 99,9 % en mayo–octubre; tiempos de atención registrados desde el 01/11/2026.", "Aprobación del D4 y registro de casos (D17)."],
    ["Documentación completa y validada por la ESU", "D0–D18 entregados; varios actualizados a 1.1/1.2 con evidencia de ejecución.", "Revisión y firma de la ESU."],
], [2.2, 2.7, 2.1], sz=15)

# ---- 5 ----
h1("5. Estado de los entregables")
table(["Doc.", "Título", "Versión", "Tipo"], [
    ["D0", "Acta de alcance y estado del contrato", "1.2", "Acta"],
    ["D1", "Documento de arquitectura", "2.1", "Documentado"],
    ["D2", "Plan de escalabilidad horizontal y vertical", "1.0", "Plan"],
    ["D3", "Métricas de calidad y desempeño", "1.1", "Metodología y línea base; T4/SC-03 en producción"],
    ["D4", "Acuerdo de niveles de servicio (SLA)", "1.0", "Propuesta para aprobación"],
    ["D5", "Plan de actualización tecnológica", "1.1", "Plan; F0 (PostgreSQL 17) ejecutada"],
    ["D6", "Plan de gestión de deuda técnica", "1.3", "Plan y registro"],
    ["D7", "Informe de remediación de vulnerabilidades", "1.3", "Diagnóstico, plan y estado de ejecución (olas 1–3 en producción)"],
    ["D8", "Cumplimiento ISO 27001 y Ley 1581", "1.2", "Matriz de brechas y reevaluación tras olas 1–3"],
    ["D9", "Pruebas de seguridad (pentest, SAST, DAST)", "1.0", "Plan + informe de resultados del pentest (10/12/2026)"],
    ["D10", "Plan de pruebas automatizadas", "1.1", "Plan; 309 pruebas ejecutándose (SC-12)"],
    ["D11", "Estrategia de CI/CD", "1.0", "Estrategia"],
    ["D12", "Infraestructura como código", "1.0", "Diseño"],
    ["D13", "Gestión de secretos y credenciales", "1.0", "Diseño"],
    ["D14", "Monitoreo y alertamiento", "1.0", "Diseño"],
    ["D15", "Manual de administración y soporte", "1.0", "Documentado"],
    ["D16", "Ambiente de pruebas en AWS", "1.0", "Diagnóstico y diseño"],
    ["D17", "Reporte mensual de servicio v2", "1.0", "Plantilla y actualización"],
    ["D18", "Entrega del código al repositorio institucional", "1.0", "Inventario y procedimiento"],
], [0.6, 4, 0.8, 1.6], sz=15)
p("D1 (2.1), D5 (1.1), D6 (1.3), D7 (1.3), D8 (1.2) y esta acta (1.2) ya recogen evidencia de ejecución; los documentos que hoy siguen siendo planes o diseños se actualizarán a su versión 1.1 a medida que se ejecuten.")

# ---- 6 ----
h1("6. Decisiones e insumos pendientes de la ESU")
p("Nota: el cierre del acceso público a la base de datos (antes el principal pendiente crítico) y la aplicación en producción de la optimización REN-03/T4 ya se ejecutaron (SC-35 el 10/12 y T4 el 08/12); salen de esta lista. Los secretos expuestos ya se rotaron (SC-08, 09/12).")
table(["N°", "Pendiente", "Documento", "Urgencia"], [
    ["1", "Hacer privado el repositorio actual github.com/bontris/park, habilitar GitHub Actions en la cuenta (hoy deshabilitado a nivel de cuenta) y limpiar el historial del repositorio (los secretos ya se rotaron).", "D18, D11, D13", "Inmediata"],
    ["2", "Aprobar el cambio de configuración del servidor de pruebas, que hoy apunta a la base de producción.", "D16", "Inmediata"],
    ["3", "Decidir sobre las organizaciones duplicadas para habilitar el bloqueo general de acceso entre organizaciones (SC-13/PT-H1); hoy hay auditoría y tablero acotado desplegados.", "D7, D9", "Alta"],
    ["4", "Crear la organización de GitHub y dar acceso a ZetaWifi.", "D18, D11", "Alta"],
    ["5", "Aprobar el SLA y designar el supervisor y los contactos de escalamiento.", "D4", "Alta"],
    ["6", "Confirmar si la migración del 16/10/2026 contó con aviso y aprobación.", "D17", "Media"],
    ["7", "Definir el presupuesto mensual de AWS para alta disponibilidad, ambiente de pruebas y monitoreo.", "D2, D14, D16", "Media"],
    ["8", "Revisar y validar los documentos D0–D18.", "Todos", "Media"],
], [0.4, 4.1, 1.2, 1.3], sz=15)

# ---- 7 ----
h1("7. Firmas")
p("Las partes dejan constancia del alcance vigente del Componente 3 y del estado de los entregables descrito en esta acta.")
table(["", "Por la ESU", "Por ZetaWifi S.A.S."], [
    ["Nombre", "", "Jhon Barrera"],
    ["Cargo", "", "Representante legal"],
    ["Firma", "", ""],
    ["Fecha", "", ""],
], [1, 3, 3])

finish("Acta de Alcance y Estado del Contrato v1.2 - SMPAutomotor")
